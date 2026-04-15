// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketSpawnParticle implements IMessage
{
    private int particleID;
    private double xCoord;
    private double yCoord;
    private double zCoord;
    private double xSpeed;
    private double ySpeed;
    private double zSpeed;
    private double viewRange;
    private int[] args;
    
    public PacketSpawnParticle() {
    }
    
    public PacketSpawnParticle(final int particleID, final double xCoord, final double yCoord, final double zCoord, final double xSpeed, final double ySpeed, final double zSpeed, final double viewRange, final int... args) {
        this.particleID = particleID;
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.zCoord = zCoord;
        this.xSpeed = xSpeed;
        this.ySpeed = ySpeed;
        this.zSpeed = zSpeed;
        this.viewRange = viewRange;
        this.args = args;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.particleID);
        buf.writeDouble(this.xCoord);
        buf.writeDouble(this.yCoord);
        buf.writeDouble(this.zCoord);
        buf.writeDouble(this.xSpeed);
        buf.writeDouble(this.ySpeed);
        buf.writeDouble(this.zSpeed);
        buf.writeDouble(this.viewRange);
        buf.writeByte(this.args.length);
        for (final int i : this.args) {
            buf.writeInt(i);
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.particleID = buf.readInt();
        this.xCoord = buf.readDouble();
        this.yCoord = buf.readDouble();
        this.zCoord = buf.readDouble();
        this.xSpeed = buf.readDouble();
        this.ySpeed = buf.readDouble();
        this.zSpeed = buf.readDouble();
        this.viewRange = buf.readDouble();
        final int argsL = buf.readByte();
        this.args = new int[argsL];
        for (int i = 0; i < argsL; ++i) {
            this.args[i] = buf.readInt();
        }
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketSpawnParticle, IMessage>
    {
        @Override
        public IMessage handleMessage(final PacketSpawnParticle message, final MessageContext ctx) {
            if (ctx.side == Side.CLIENT) {
                BCEffectHandler.spawnFX(message.particleID, BrandonsCore.proxy.getClientWorld(), message.xCoord, message.yCoord, message.zCoord, message.xSpeed, message.ySpeed, message.zSpeed, message.viewRange, message.args);
            }
            return null;
        }
    }
}
