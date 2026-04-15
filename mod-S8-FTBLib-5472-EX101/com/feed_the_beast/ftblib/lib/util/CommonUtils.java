// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

import com.google.common.collect.ImmutableListMultimap;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.LoadController;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.ModContainer;
import com.google.common.collect.ListMultimap;

public class CommonUtils
{
    private static ListMultimap<String, ModContainer> packageOwners;
    
    public static <T> T cast(@Nullable final Object o) {
        return (T)((o == null) ? null : o);
    }
    
    @Nullable
    public static ModContainer getModContainerForClass(final Class clazz) {
        if (CommonUtils.packageOwners == null) {
            try {
                final LoadController instance = (LoadController)ReflectionHelper.getPrivateValue((Class)Loader.class, (Object)Loader.instance(), new String[] { "modController" });
                CommonUtils.packageOwners = (ListMultimap<String, ModContainer>)ReflectionHelper.getPrivateValue((Class)LoadController.class, (Object)instance, new String[] { "packageOwners" });
            }
            catch (final Exception ex) {
                CommonUtils.packageOwners = (ListMultimap<String, ModContainer>)ImmutableListMultimap.of();
            }
        }
        if (CommonUtils.packageOwners.isEmpty()) {
            return null;
        }
        final String pkg = clazz.getName().substring(0, clazz.getName().lastIndexOf(46));
        return CommonUtils.packageOwners.containsKey((Object)pkg) ? CommonUtils.packageOwners.get((Object)pkg).get(0) : null;
    }
    
    static {
        CommonUtils.packageOwners = null;
    }
}
