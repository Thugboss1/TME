// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.util.text_components.Notification;
import net.minecraft.util.ResourceLocation;

public class FTBLibNotifications
{
    public static final ResourceLocation RELOAD_SERVER;
    public static final Notification NO_TEAM;
    
    static {
        RELOAD_SERVER = new ResourceLocation("ftblib", "reload_server");
        NO_TEAM = Notification.of(new ResourceLocation("ftblib", "no_team"), (ITextComponent)new TextComponentTranslation("ftblib.lang.team.error.no_team", new Object[0])).setError();
    }
}
