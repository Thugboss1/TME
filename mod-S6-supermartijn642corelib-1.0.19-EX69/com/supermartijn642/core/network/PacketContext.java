// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.network;

import com.supermartijn642.core.ClientUtils;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import com.supermartijn642.core.CoreSide;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class PacketContext
{
    private MessageContext context;
    
    public PacketContext(final MessageContext context) {
        this.context = context;
    }
    
    public CoreSide getHandlingSide() {
        return (this.context.side == Side.CLIENT) ? CoreSide.CLIENT : CoreSide.SERVER;
    }
    
    public CoreSide getOriginatingSide() {
        return (this.context.side == Side.CLIENT) ? CoreSide.SERVER : CoreSide.CLIENT;
    }
    
    public EntityPlayer getSendingPlayer() {
        return (EntityPlayer)this.context.getServerHandler().field_147369_b;
    }
    
    public World getWorld() {
        return (this.getHandlingSide() == CoreSide.CLIENT) ? ClientUtils.getWorld() : this.getSendingPlayer().field_70170_p;
    }
    
    public void queueTask(final Runnable task) {
        if (this.getHandlingSide() == CoreSide.SERVER) {
            this.context.getServerHandler().field_147369_b.func_184102_h().func_152344_a(task);
        }
        else {
            ClientUtils.queueTask(task);
        }
    }
    
    @Deprecated
    public MessageContext getUnderlyingContext() {
        return this.context;
    }
}
