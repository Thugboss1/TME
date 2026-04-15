// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.network;

import java.util.Random;
import de.teamlapen.lib.VampLib;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.network.AbstractClientMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class SpawnCustomParticlePacket implements IMessage
{
    private NBTTagCompound nbt;
    
    public SpawnCustomParticlePacket() {
    }
    
    public SpawnCustomParticlePacket(final ResourceLocation particle, final double posX, final double posY, final double posZ, final NBTTagCompound param, final int count, final double maxdist) {
        this(particle, posX, posY, posZ, param);
        this.nbt.func_74768_a("count", count);
        this.nbt.func_74780_a("maxdist", maxdist);
    }
    
    public SpawnCustomParticlePacket(final ResourceLocation particle, final double posX, final double posY, final double posZ, final NBTTagCompound param) {
        (this.nbt = new NBTTagCompound()).func_74780_a("x", posX);
        this.nbt.func_74780_a("y", posY);
        this.nbt.func_74780_a("z", posZ);
        this.nbt.func_74778_a("id", particle.toString());
        this.nbt.func_74782_a("data", (NBTBase)param);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.nbt = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeTag(buf, this.nbt);
    }
    
    public static class Handler extends AbstractClientMessageHandler<SpawnCustomParticlePacket>
    {
        @Override
        public IMessage handleClientMessage(final EntityPlayer player, final SpawnCustomParticlePacket message, final MessageContext ctx) {
            final NBTTagCompound nbt = message.nbt;
            final double posX = nbt.func_74769_h("x");
            final double posY = nbt.func_74769_h("y");
            final double posZ = nbt.func_74769_h("z");
            final ResourceLocation particle = new ResourceLocation(nbt.func_74779_i("id"));
            final NBTTagCompound data = nbt.func_74775_l("data");
            if (nbt.func_74764_b("count")) {
                final int count = nbt.func_74762_e("count");
                final double maxDist = nbt.func_74769_h("maxdist");
                final Random random = player.func_70681_au();
                VampLib.proxy.getParticleHandler().spawnParticles(player.func_130014_f_(), particle, posX, posY, posZ, count, maxDist, random, data);
            }
            else {
                VampLib.proxy.getParticleHandler().spawnParticle(player.func_130014_f_(), particle, posX, posY, posZ, data);
            }
            return null;
        }
        
        @Override
        protected boolean handleOnMainThread() {
            return true;
        }
    }
}
