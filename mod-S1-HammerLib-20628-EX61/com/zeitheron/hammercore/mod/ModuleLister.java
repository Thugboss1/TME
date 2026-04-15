// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.mod;

import java.util.Iterator;
import java.util.Objects;
import net.minecraftforge.fml.common.Loader;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.fml.common.discovery.ASMDataTable;

public class ModuleLister
{
    public static <T extends ILoadModule> List<T> createModules(final Class<T> type, final String valtype, final ASMDataTable table) {
        final List<T> list = new ArrayList<T>();
        for (final ASMDataTable.ASMData data : table.getAll(ModuleLoader.class.getCanonicalName())) {
            try {
                final Class<?> asmClass = Class.forName(data.getClassName());
                if (!type.isAssignableFrom(asmClass)) {
                    continue;
                }
                final Class<? extends T> sub = asmClass.asSubclass(type);
                final ModuleLoader ml = sub.getAnnotation(ModuleLoader.class);
                if (ml == null) {
                    continue;
                }
                Loader.instance();
                if (!Loader.isModLoaded(ml.requiredModid()) || (valtype != null && !Objects.equals(ml.value(), valtype))) {
                    continue;
                }
                list.add((T)sub.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]));
            }
            catch (final Throwable t) {}
        }
        return list;
    }
}
