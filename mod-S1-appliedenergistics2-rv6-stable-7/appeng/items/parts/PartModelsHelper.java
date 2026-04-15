// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.parts;

import java.util.Iterator;
import appeng.api.parts.IPartModel;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import appeng.core.AELog;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import java.util.List;

class PartModelsHelper
{
    static List<ResourceLocation> createModels(final Class<?> clazz) {
        final List<ResourceLocation> locations = new ArrayList<ResourceLocation>();
        final Field[] declaredFields;
        final Field[] fields = declaredFields = clazz.getDeclaredFields();
        for (final Field field : declaredFields) {
            Label_0144: {
                if (field.getAnnotation(PartModels.class) != null) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        AELog.error("The @PartModels annotation can only be used on static fields or methods. Was seen on: " + field, new Object[0]);
                    }
                    else {
                        Object value;
                        try {
                            field.setAccessible(true);
                            value = field.get(null);
                        }
                        catch (final IllegalAccessException e) {
                            AELog.error(e, "Cannot access field annotated with @PartModels: " + field);
                            break Label_0144;
                        }
                        convertAndAddLocation(field, value, locations);
                    }
                }
            }
        }
        for (final Method method : clazz.getDeclaredMethods()) {
            Label_0387: {
                if (method.getAnnotation(PartModels.class) != null) {
                    if (!Modifier.isStatic(method.getModifiers())) {
                        AELog.error("The @PartModels annotation can only be used on static fields or methods. Was seen on: " + method, new Object[0]);
                    }
                    else if (method.getParameters().length != 0) {
                        AELog.error("The @PartModels annotation can only be used on static methods without parameters. Was seen on: " + method, new Object[0]);
                    }
                    else {
                        final Class<?> returnType = method.getReturnType();
                        if (!ResourceLocation.class.isAssignableFrom(returnType) && !Collection.class.isAssignableFrom(returnType)) {
                            AELog.error("The @PartModels annotation can only be used on static methods that return a ResourceLocation or Collection of ResourceLocations. Was seen on: " + method, new Object[0]);
                        }
                        else {
                            Object value2 = null;
                            try {
                                method.setAccessible(true);
                                value2 = method.invoke(null, new Object[0]);
                            }
                            catch (final IllegalAccessException | InvocationTargetException e2) {
                                AELog.error(e2, "Failed to invoke the @PartModels annotated method " + method);
                                break Label_0387;
                            }
                            convertAndAddLocation(method, value2, locations);
                        }
                    }
                }
            }
        }
        if (clazz.getSuperclass() != null) {
            locations.addAll(createModels(clazz.getSuperclass()));
        }
        return locations;
    }
    
    private static void convertAndAddLocation(final Object source, final Object value, final List<ResourceLocation> locations) {
        if (value == null) {
            return;
        }
        if (value instanceof ResourceLocation) {
            locations.add((ResourceLocation)value);
        }
        else if (value instanceof IPartModel) {
            locations.addAll(((IPartModel)value).getModels());
        }
        else if (value instanceof Collection) {
            final Collection values = (Collection)value;
            for (final Object candidate : values) {
                if (!(candidate instanceof IPartModel)) {
                    AELog.error("List of locations obtained from {} contains a non resource location: {}", source, candidate);
                }
                else {
                    locations.addAll(((IPartModel)candidate).getModels());
                }
            }
        }
    }
}
