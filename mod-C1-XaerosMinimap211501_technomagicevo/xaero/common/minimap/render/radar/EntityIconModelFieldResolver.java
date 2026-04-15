// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar;

import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.Map;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.client.model.ModelBase;
import java.util.List;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import xaero.common.misc.SeparatedKeysParser;

public class EntityIconModelFieldResolver
{
    public static final SeparatedKeysParser KEYS_PARSER;
    
    public static Object[] handleDeclaredField(final Field f, final Object currentChainNode, final String matchedFilterElement, final Object[] oneResultArray) throws IllegalArgumentException, IllegalAccessException {
        final boolean accessibleBU = f.isAccessible();
        try {
            f.setAccessible(true);
            final Object referencedObject = f.get(currentChainNode);
            if (referencedObject == null) {
                return null;
            }
            final FieldReferenceType<?> referenceType = getReferenceType(referencedObject);
            final Object[] collectionArray = referenceType.getArray(referencedObject, oneResultArray);
            if (collectionArray.length > 0) {
                if (matchedFilterElement != null && matchedFilterElement.endsWith("]")) {
                    final int lastStartBracket = matchedFilterElement.lastIndexOf(91);
                    if (lastStartBracket == -1) {
                        throw new IllegalArgumentException("Field name " + matchedFilterElement + " ends with ] but is missing [!");
                    }
                    try {
                        final String keysString = matchedFilterElement.substring(lastStartBracket + 1, matchedFilterElement.length() - 1);
                        final String[] keys = EntityIconModelFieldResolver.KEYS_PARSER.parseKeys(keysString);
                        final Object[] result = (Object[])((keys.length == 1) ? oneResultArray : Array.newInstance(oneResultArray.getClass().getComponentType(), keys.length));
                        for (int i = 0; i < keys.length; ++i) {
                            final String keyString = keys[i];
                            final Object element = referenceType.getElement(referencedObject, collectionArray, keyString);
                            result[i] = element;
                        }
                        return result;
                    }
                    catch (final Exception nfe) {
                        throw new IllegalArgumentException("Invalid element index/indices in " + matchedFilterElement + "!", nfe);
                    }
                }
                return collectionArray;
            }
            throw new IllegalArgumentException("Empty collection referenced " + matchedFilterElement + "!");
        }
        finally {
            f.setAccessible(accessibleBU);
        }
    }
    
    public static void searchSuperclassFields(final Object currentChainNode, final List<String> filter, final Listener listener, final Object[] oneResultArray) {
        Class<?> nodeClass = currentChainNode.getClass();
        while (nodeClass != ModelBase.class) {
            if (nodeClass == Object.class) {
                break;
            }
            final Field[] declaredModelFields = nodeClass.getDeclaredFields();
            handleFields(currentChainNode, declaredModelFields, filter, listener, oneResultArray);
            if (listener.shouldStop()) {
                break;
            }
            if ((nodeClass = nodeClass.getSuperclass()) == null) {
                break;
            }
        }
    }
    
    public static void handleFields(final Object currentChainNode, final Field[] declaredModelFields, final List<String> filter, final Listener listener, final Object[] oneResultArray) {
        for (final Field f : declaredModelFields) {
            if (listener.isFieldAllowed(f)) {
                try {
                    final String comparisonName = f.getDeclaringClass().getName() + ";" + f.getName();
                    String matchedFilterElement = null;
                    if (filter == null || (matchedFilterElement = passesFilter(comparisonName, filter)) != null) {
                        final Object[] matchingObjects = handleDeclaredField(f, currentChainNode, matchedFilterElement, oneResultArray);
                        if (matchingObjects != null) {
                            listener.onFieldResolved(matchingObjects, matchedFilterElement);
                        }
                        if (listener.shouldStop()) {
                            break;
                        }
                    }
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    private static String passesFilter(final String entry, final List<String> filter) {
        for (final String f : filter) {
            if (f.equals(entry)) {
                return f;
            }
            final int indexOfBracket = f.lastIndexOf(91);
            if (indexOfBracket != -1 && f.substring(0, indexOfBracket).equals(entry)) {
                return f;
            }
        }
        return null;
    }
    
    private static FieldReferenceType<?> getReferenceType(final Object o) {
        if (o instanceof Object[]) {
            return FieldReferenceType.ARRAY;
        }
        if (o instanceof Collection) {
            return FieldReferenceType.COLLECTION;
        }
        if (o instanceof Map) {
            return FieldReferenceType.MAP;
        }
        return FieldReferenceType.SINGLE;
    }
    
    static {
        KEYS_PARSER = new SeparatedKeysParser(new Predicate<Character>() {
            @Override
            public boolean test(final Character c) {
                return c == ',' || c == ';';
            }
        });
    }
    
    private static class FieldReferenceType<T>
    {
        public static FieldReferenceType<Object> SINGLE;
        public static FieldReferenceType<Object[]> ARRAY;
        public static FieldReferenceType<Collection<?>> COLLECTION;
        public static FieldReferenceType<Map<?, ?>> MAP;
        private FieldReferenceElementGetter<T> elementGetter;
        private BiFunction<T, Object[], Object[]> arrayGetter;
        
        private FieldReferenceType(final FieldReferenceElementGetter<T> elementGetter, final BiFunction<T, Object[], Object[]> arrayGetter) {
            this.elementGetter = elementGetter;
            this.arrayGetter = arrayGetter;
        }
        
        public Object[] getArray(final Object referencedObject, final Object[] oneResultArray) {
            return this.arrayGetter.apply((T)referencedObject, oneResultArray);
        }
        
        public Object getElement(final Object referencedObject, final Object[] array, final String key) {
            return this.elementGetter.get((T)referencedObject, array, key);
        }
        
        static {
            FieldReferenceType.SINGLE = new FieldReferenceType<Object>(new FieldReferenceElementGetter<Object>() {
                @Override
                public Object get(final Object o, final Object[] a, final String k) {
                    throw new RuntimeException(String.format("%s is not an array/collection!", new Object[0]));
                }
            }, new BiFunction<Object, Object[], Object[]>() {
                @Override
                public Object[] apply(final Object o, final Object[] ora) {
                    ora[0] = o;
                    return ora;
                }
            });
            FieldReferenceType.ARRAY = new FieldReferenceType<Object[]>(new FieldReferenceElementGetter<Object[]>() {
                @Override
                public Object get(final Object[] o, final Object[] a, final String k) {
                    return o[Integer.parseInt(k.trim())];
                }
            }, new BiFunction<Object[], Object[], Object[]>() {
                @Override
                public Object[] apply(final Object[] o, final Object[] ora) {
                    return o;
                }
            });
            FieldReferenceType.COLLECTION = new FieldReferenceType<Collection<?>>(new FieldReferenceElementGetter<Collection<?>>() {
                @Override
                public Object get(final Collection<?> o, final Object[] a, final String k) {
                    return a[Integer.parseInt(k.trim())];
                }
            }, new BiFunction<Collection<?>, Object[], Object[]>() {
                @Override
                public Object[] apply(final Collection<?> o, final Object[] ora) {
                    return o.toArray(ora);
                }
            });
            FieldReferenceType.MAP = new FieldReferenceType<Map<?, ?>>(new FieldReferenceElementGetter<Map<?, ?>>() {
                @Override
                public Object get(final Map<?, ?> o, final Object[] a, final String k) {
                    Object result = o.get(k);
                    if (result == null) {
                        try {
                            final int integerAttemptKey = Integer.parseInt(k.trim());
                            result = o.get(integerAttemptKey);
                        }
                        catch (final NumberFormatException ex) {}
                    }
                    return result;
                }
            }, new BiFunction<Map<?, ?>, Object[], Object[]>() {
                @Override
                public Object[] apply(final Map<?, ?> o, final Object[] ora) {
                    return o.values().toArray(ora);
                }
            });
        }
    }
    
    public interface Listener
    {
        boolean isFieldAllowed(final Field p0);
        
        boolean shouldStop();
        
        void onFieldResolved(final Object[] p0, final String p1);
    }
    
    @FunctionalInterface
    private interface FieldReferenceElementGetter<T>
    {
        Object get(final T p0, final Object[] p1, final String p2);
    }
}
