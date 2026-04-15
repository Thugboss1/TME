// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config;

import com.bloodnbonesgaming.lib.util.FileHelper;

public class DefaultConfigs
{
    public static void printDefaultConfigs() {
        FileHelper.copyDirectoryFromJar((Class)DefaultConfigs.class, "/defaultconfigs/", "./config/triumph/");
    }
}
