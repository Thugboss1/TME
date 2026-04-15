// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraftforge.fml.relauncher.Side;

public class PipelineProxy_Client extends PipelineProxy_Common
{
    @Override
    public Side getGameSide() {
        return Side.CLIENT;
    }
    
    @Override
    public void sendToServer(final Packet packet) {
        final EntityPlayerSP sp = Minecraft.func_71410_x().field_71439_g;
        if (sp != null) {
            sp.field_71174_a.func_147297_a(packet);
        }
    }
    
    @Override
    public void runFromMainThread(final Side side, final Runnable task) {
        if (side == Side.CLIENT) {
            Minecraft.func_71410_x().func_152344_a(task);
        }
        else {
            super.runFromMainThread(side, task);
        }
    }
}
