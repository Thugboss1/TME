// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraft.entity.Entity;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.brandonscore.lib.PairKV;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketShieldHit implements IMessage
{
    public int playerID;
    public byte shieldPowerB;
    public float shieldPowerF;
    
    public PacketShieldHit() {
    }
    
    public PacketShieldHit(final EntityPlayer playerHit, final float shieldPower) {
        this.playerID = playerHit.func_145782_y();
        this.shieldPowerB = (byte)(shieldPower * 127.0f);
    }
    
    public void fromBytes(final ByteBuf bytes) {
        this.playerID = bytes.readInt();
        this.shieldPowerB = bytes.readByte();
        this.shieldPowerF = this.shieldPowerB / 127.0f;
    }
    
    public void toBytes(final ByteBuf bytes) {
        bytes.writeInt(this.playerID);
        bytes.writeByte((int)this.shieldPowerB);
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketShieldHit, IMessage>
    {
        public IMessage handleMessage(final PacketShieldHit message, final MessageContext ctx) {
            final Entity entity = BrandonsCore.proxy.getClientWorld().func_73045_a(message.playerID);
            if (entity instanceof EntityPlayer) {
                ClientEventHandler.playerShieldStatus.put((EntityPlayer)entity, (PairKV<Float, Integer>)new PairKV((Object)message.shieldPowerF, (Object)ClientEventHandler.elapsedTicks));
                if (!DEConfig.disableShieldHitSound) {
                    entity.field_70170_p.func_184134_a(entity.field_70165_t + 0.5, entity.field_70163_u + 0.5, entity.field_70161_v + 0.5, DESoundHandler.shieldStrike, SoundCategory.PLAYERS, 0.9f, entity.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.5f + 0.3f * message.shieldPowerF, false);
                }
            }
            return null;
        }
    }
}
