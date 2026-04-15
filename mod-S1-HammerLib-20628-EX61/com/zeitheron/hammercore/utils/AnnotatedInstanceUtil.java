// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.client.UserModule;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.PerUserModule;
import com.zeitheron.hammercore.annotations.MCFBus;
import java.util.Iterator;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.discovery.ASMDataTable;

public class AnnotatedInstanceUtil
{
    public static <T> List<Class<? extends T>> getTypes(@Nonnull final ASMDataTable asmDataTable, final Class annotationClass, final Class<T> typeClass) {
        final String annotationClassName = annotationClass.getCanonicalName();
        final Set<ASMDataTable.ASMData> asmDatas = asmDataTable.getAll(annotationClassName);
        final List<Class<? extends T>> instances = new ArrayList<Class<? extends T>>();
        for (final ASMDataTable.ASMData asmData : asmDatas) {
            try {
                final Class<?> asmClass = Class.forName(asmData.getClassName());
                if (!typeClass.isAssignableFrom(asmClass)) {
                    continue;
                }
                instances.add(asmClass.asSubclass(typeClass));
            }
            catch (final Throwable t) {}
        }
        return instances;
    }
    
    public static <T> List<T> getInstances(@Nonnull final ASMDataTable asmDataTable, final Class annotationClass, final Class<T> instanceClass) {
        final String annotationClassName = annotationClass.getCanonicalName();
        final Set<ASMDataTable.ASMData> asmDatas = asmDataTable.getAll(annotationClassName);
        final List<T> instances = new ArrayList<T>();
        for (final ASMDataTable.ASMData asmData : asmDatas) {
            try {
                final Class<?> asmClass = Class.forName(asmData.getClassName());
                if (!instanceClass.isAssignableFrom(asmClass)) {
                    continue;
                }
                final Class<? extends T> asmInstanceClass = asmClass.asSubclass(instanceClass);
                final T instance = (T)asmInstanceClass.newInstance();
                instances.add(instance);
            }
            catch (final Throwable t) {}
        }
        return instances;
    }
    
    public static <T> List<T> getMCFBInstances(@Nonnull final ASMDataTable asmDataTable, final EnumSide side, final Class<T> instanceClass) {
        final String annotationClassName = MCFBus.class.getCanonicalName();
        final Set<ASMDataTable.ASMData> asmDatas = asmDataTable.getAll(annotationClassName);
        final List<T> instances = new ArrayList<T>();
        for (final ASMDataTable.ASMData asmData : asmDatas) {
            try {
                final Class<?> asmClass = Class.forName(asmData.getClassName());
                if (!asmClass.getAnnotation(MCFBus.class).side().sideEqual(side)) {
                    continue;
                }
                final Class<? extends T> asmInstanceClass = asmClass.asSubclass(instanceClass);
                final T instance = (T)asmInstanceClass.newInstance();
                instances.add(instance);
            }
            catch (final Throwable t) {}
        }
        return instances;
    }
    
    @SideOnly(Side.CLIENT)
    public static PerUserModule getUserModule(@Nonnull final ASMDataTable asmDataTable) {
        final String username = Minecraft.func_71410_x().func_110432_I().func_111285_a();
        HammerCore.LOG.info("Guessing username.... You are " + username + ", aren't you?");
        final String annotationClassName = UserModule.class.getCanonicalName();
        final Set<ASMDataTable.ASMData> asmDatas = asmDataTable.getAll(annotationClassName);
        for (final ASMDataTable.ASMData asmData : asmDatas) {
            try {
                final Class<?> asmClass = Class.forName(asmData.getClassName());
                if (PerUserModule.class.isAssignableFrom(asmClass) && username.equals(asmClass.getAnnotation(UserModule.class).username())) {
                    return (PerUserModule)asmClass.asSubclass(PerUserModule.class).getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
                }
                continue;
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
        return new PerUserModule();
    }
}
