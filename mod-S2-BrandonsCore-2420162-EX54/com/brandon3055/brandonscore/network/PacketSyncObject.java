// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class PacketSyncObject<REQ extends IMessage, REPLY extends IMessage> implements Runnable
{
    public final REQ message;
    public REPLY reply;
    public final MessageContext ctx;
    
    public PacketSyncObject(final REQ message, final MessageContext ctx) {
        this.message = message;
        this.ctx = ctx;
    }
    
    @Override
    public abstract void run();
    
    public void addPacketServer() {
        if (this.ctx.side == Side.CLIENT) {
            LogHelperBC.error((Object)("[SyncPacket#addPacketServer] HAY!!! I caught you this time! WRONG SIDE!!!! - " + this.message.getClass()));
            return;
        }
        this.ctx.getServerHandler().field_147369_b.func_184102_h().func_152344_a((Runnable)this);
    }
    
    public void addPacketClient() {
        if (this.ctx.side == Side.SERVER) {
            LogHelperBC.error((Object)("[SyncPacket#addPacketClient] HAY!!! I caught you this time! WRONG SIDE!!!! - " + this.message.getClass()));
            return;
        }
        Minecraft.func_71410_x().func_152344_a((Runnable)this);
    }
}
