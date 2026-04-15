// 
// Decompiled by Procyon v0.6.0
// 

package com.gamerforea.clientfixer.asm;

import com.gamerforea.clientfixer.loader.CoreMod;
import com.google.common.collect.ImmutableMap;

public final class ASMHelper
{
    private static final ImmutableMap<String, String> fields;
    private static final ImmutableMap<String, String> methods;
    
    public static String getField(final String field) {
        return (String)(CoreMod.isObfuscated ? ASMHelper.fields.get((Object)field) : field.substring(field.lastIndexOf(46) + 1));
    }
    
    public static String getMethod(final String method) {
        return (String)(CoreMod.isObfuscated ? ASMHelper.methods.get((Object)method) : method.substring(method.lastIndexOf(46) + 1));
    }
    
    static {
        final ImmutableMap.Builder<String, String> builderFields = (ImmutableMap.Builder<String, String>)ImmutableMap.builder();
        builderFields.put((Object)"net.minecraft.client.resources.Locale.unicode", (Object)"field_135029_d");
        fields = builderFields.build();
        final ImmutableMap.Builder<String, String> builderMethods = (ImmutableMap.Builder<String, String>)ImmutableMap.builder();
        builderMethods.put((Object)"net.minecraft.client.resources.Locale.isUnicode", (Object)"func_135025_a");
        builderMethods.put((Object)"net.minecraft.client.Minecraft.init", (Object)"func_71384_a");
        methods = builderMethods.build();
    }
}
