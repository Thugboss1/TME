// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import net.minecraft.command.ICommandSender;

@FunctionalInterface
public interface IConfigCallback
{
    public static final IConfigCallback DEFAULT = (group, sender) -> {};
    
    void onConfigSaved(final ConfigGroup p0, final ICommandSender p1);
}
