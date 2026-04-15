// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.proxy;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;

public class ClientProxy extends CommonProxy
{
    @Override
    public EntityPlayer getPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
}
