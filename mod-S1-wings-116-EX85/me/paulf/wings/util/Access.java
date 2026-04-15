// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandle;
import it.unimi.dsi.fastutil.objects.ObjectArrays;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.function.BiFunction;
import java.lang.invoke.MethodHandles;

public final class Access
{
    private static final MethodHandles.Lookup LOOKUP;
    
    private Access() {
    }
    
    public static <T> NamingVirtualHandleBuilder<T> virtual(final Class<T> refc) {
        return new NamingVirtualHandleBuilder<T>((Class)refc);
    }
    
    public static <T> NamingGetterHandleBuilder<T> getter(final Class<T> refc) {
        return new NamingGetterHandleBuilder<T>((Class)refc);
    }
    
    public static <T extends Throwable> RuntimeException rethrow(final Throwable t) throws T, Throwable {
        throw t;
    }
    
    static {
        LOOKUP = MethodHandles.lookup();
    }
    
    private abstract static class NamingBuilder<T, F>
    {
        private final BiFunction<Class<T>, ObjectArrayList<String>, F> factory;
        private final Class<T> refc;
        
        private NamingBuilder(final BiFunction<Class<T>, ObjectArrayList<String>, F> factory, final Class<T> refc) {
            this.factory = factory;
            this.refc = refc;
        }
        
        F name(final String name, final String... others) {
            final ObjectArrayList<String> names = (ObjectArrayList<String>)ObjectArrayList.wrap((Object[])new String[others.length + 1], 0);
            names.add((Object)name);
            names.addElements(names.size(), (Object[])others);
            return this.factory.apply(this.refc, names);
        }
    }
    
    private abstract static class HandleBuilder<T>
    {
        final Class<T> refc;
        final ObjectArrayList<String> names;
        
        private HandleBuilder(final Class<T> refc, final ObjectArrayList<String> names) {
            this.refc = refc;
            this.names = names;
        }
    }
    
    public static final class NamingVirtualHandleBuilder<T> extends NamingBuilder<T, VirtualHandleBuilder<T>>
    {
        private NamingVirtualHandleBuilder(final Class<T> refc) {
            super((x$0, x$1) -> new VirtualHandleBuilder(x$0, x$1), (Class)refc);
        }
        
        public VirtualHandleBuilder<T> name(final String name, final String... others) {
            return super.name(name, others);
        }
    }
    
    public static final class VirtualHandleBuilder<T> extends HandleBuilder<T>
    {
        private final ObjectArrayList<Class<?>> ptypes;
        
        private VirtualHandleBuilder(final Class<T> refc, final ObjectArrayList<String> names) {
            super((Class)refc, (ObjectArrayList)names);
            this.ptypes = new ObjectArrayList<Class<?>>(new Class[4], false) {
                public void trim() {
                    this.a = ObjectArrays.trim(this.a, this.size);
                }
            };
        }
        
        public VirtualHandleBuilder<T> ptype(final Class<?> ptype) {
            this.ptypes.add((Object)ptype);
            return this;
        }
        
        public VirtualHandleBuilder<T> ptypes(final Class<?>... ptypes) {
            this.ptypes.addElements(this.ptypes.size(), (Object[])ptypes);
            return this;
        }
        
        public <R> MethodHandle rtype(final Class<R> rtype) {
            this.ptypes.trim();
            return find(this.refc, this.names, MethodType.methodType(rtype, (Class<?>[])this.ptypes.elements()));
        }
        
        private static MethodHandle find(final Class<?> refc, final ObjectArrayList<String> names, final MethodType type) {
            final Class<?>[] parameterTypes = type.parameterArray();
            final ObjectListIterator<String> it = (ObjectListIterator<String>)names.iterator();
            while (true) {
                final String name = (String)it.next();
                try {
                    final Method m = refc.getDeclaredMethod(name, parameterTypes);
                    m.setAccessible(true);
                    if (m.getReturnType() != type.returnType()) {
                        throw new NoSuchMethodException();
                    }
                    return Access.LOOKUP.unreflect(m);
                }
                catch (final NoSuchMethodException | IllegalAccessException e) {
                    if (!it.hasNext()) {
                        throw new ReflectionHelper.UnableToFindMethodException((String[])names.elements(), (Exception)e);
                    }
                    continue;
                }
            }
        }
    }
    
    public static final class NamingGetterHandleBuilder<T> extends NamingBuilder<T, GetterHandleBuilder<T>>
    {
        private NamingGetterHandleBuilder(final Class<T> refc) {
            super((x$0, x$1) -> new GetterHandleBuilder(x$0, x$1), (Class)refc);
        }
        
        public GetterHandleBuilder<T> name(final String name, final String... others) {
            return super.name(name, others);
        }
    }
    
    public static final class GetterHandleBuilder<T> extends HandleBuilder<T>
    {
        private GetterHandleBuilder(final Class<T> refc, final ObjectArrayList<String> names) {
            super((Class)refc, (ObjectArrayList)names);
        }
        
        public <R> MethodHandle type(final Class<R> type) {
            return find(this.refc, this.names, MethodType.methodType(type, this.refc));
        }
        
        private static MethodHandle find(final Class<?> refc, final ObjectArrayList<String> names, final MethodType type) {
            final ObjectListIterator<String> it = (ObjectListIterator<String>)names.iterator();
            while (true) {
                final String name = (String)it.next();
                try {
                    final Field f = refc.getDeclaredField(name);
                    f.setAccessible(true);
                    if (f.getType() != type.returnType()) {
                        throw new NoSuchFieldException();
                    }
                    return Access.LOOKUP.unreflectGetter(f);
                }
                catch (final NoSuchFieldException | IllegalAccessException e) {
                    if (!it.hasNext()) {
                        throw new ReflectionHelper.UnableToFindFieldException((String[])names.elements(), (Exception)e);
                    }
                    continue;
                }
            }
        }
    }
}
