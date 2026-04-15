// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.server.animation.IAnimatedEntity;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;

public class AnimationMessage extends AbstractMessage<AnimationMessage>
{
    private int entityID;
    private int index;
    
    public AnimationMessage() {
    }
    
    public AnimationMessage(final int entityID, final int index) {
        this.entityID = entityID;
        this.index = index;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onClientReceived(final Minecraft client, final AnimationMessage message, final EntityPlayer player, final MessageContext messageContext) {
        final IAnimatedEntity entity = (IAnimatedEntity)player.field_70170_p.func_73045_a(message.entityID);
        if (entity != null) {
            if (message.index == -1) {
                entity.setAnimation(IAnimatedEntity.NO_ANIMATION);
            }
            else {
                entity.setAnimation(entity.getAnimations()[message.index]);
            }
            entity.setAnimationTick(0);
        }
    }
    
    @Override
    public void onServerReceived(final MinecraftServer server, final AnimationMessage message, final EntityPlayer player, final MessageContext messageContext) {
    }
    
    public void fromBytes(final ByteBuf byteBuf) {
        this.entityID = byteBuf.readInt();
        this.index = byteBuf.readInt();
    }
    
    public void toBytes(final ByteBuf byteBuf) {
        byteBuf.writeInt(this.entityID);
        byteBuf.writeInt(this.index);
    }
}
