// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import java.lang.reflect.Field;
import java.util.Set;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.util.Iterator;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;

public class ReflectionHelper extends ObfuscationReflectionHelper
{
    public static Class findClass(final String name) {
        try {
            return Class.forName(name);
        }
        catch (final ClassNotFoundException e) {
            return null;
        }
    }
    
    public static boolean isInstanceOf(final Class clazz, final Class checkClass) {
        for (final Object instanceOf : ClassScraper.getGeneralizations(clazz)) {
            if (instanceOf == checkClass) {
                return true;
            }
        }
        return false;
    }
    
    public static <T> void injectIntoFields(final ASMDataTable asmDataTable, final Class annotation, final Class<T> type, final T instance) {
        final String annotationClassName = annotation.getCanonicalName();
        final Set<ASMDataTable.ASMData> asmDataSet = asmDataTable.getAll(annotationClassName);
        for (final ASMDataTable.ASMData asmData : asmDataSet) {
            try {
                final Class clazz = Class.forName(asmData.getClassName());
                final Field field = clazz.getField(asmData.getObjectName());
                if (field.getType() != type) {
                    continue;
                }
                field.set(null, instance);
            }
            catch (final ClassNotFoundException | NoSuchFieldException | IllegalAccessException e) {
                LogHelper.warn("Failed to set: {}" + asmData.getClassName() + "." + asmData.getObjectName(), new Object[0]);
            }
        }
    }
}
