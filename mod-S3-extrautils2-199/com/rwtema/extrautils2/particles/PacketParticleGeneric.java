// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.particles;

import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import org.apache.commons.lang3.Validate;
import java.util.Arrays;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.RunnableClient;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketServerToClient;

@NetworkHandler.XUPacket
public class PacketParticleGeneric extends XUPacketServerToClient
{
    Type type;
    Object[] params;
    
    public PacketParticleGeneric() {
    }
    
    private PacketParticleGeneric(final Type type, final Object[] params) {
        this.type = type;
        this.params = params;
    }
    
    @Override
    public void writeData() throws Exception {
        for (int i = 0; i < this.type.paramClasses.length; ++i) {
            this.writeTypeUnchecked(this.type.paramClasses[i], this.params[i]);
        }
    }
    
    @Override
    public void readData(final EntityPlayer player) {
        for (int i = 0; i < this.type.paramClasses.length; ++i) {
            this.params[i] = this.readTypeUnchecked(this.type.paramClasses[i]);
        }
    }
    
    @Override
    public Runnable doStuffClient() {
        return new RunnableClient() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                PacketParticleGeneric.this.type.spawnParticle(PacketParticleGeneric.this.params);
            }
        };
    }
    
    public enum Type
    {
        VASHTANERADA(new Class[] { Integer.class, Integer.class }) {
            @SideOnly(Side.CLIENT)
            @Override
            public void spawnParticle(final Object[] params) {
                final Entity entity = Minecraft.func_71410_x().field_71441_e.func_73045_a((int)this.getParam(Integer.class, params, 0));
                if (entity != null) {}
            }
        };
        
        final Class<?>[] paramClasses;
        
        private Type(final Class<?>[] paramClasses) {
            this.paramClasses = paramClasses;
        }
        
        public PacketParticleGeneric createPacket(final Object... objects) {
            for (int i = 0; i < objects.length; ++i) {
                if (!this.paramClasses[i].isInstance(objects[i])) {
                    throw new IllegalArgumentException(Arrays.toString(objects));
                }
            }
            return new PacketParticleGeneric(this, objects, null);
        }
        
        @SideOnly(Side.CLIENT)
        public abstract void spawnParticle(final Object[] p0);
        
        public <T> T getParam(final Class<T> type, final Object[] params, final int i) {
            Validate.isTrue(this.paramClasses[i] == type);
            return (T)params[i];
        }
    }
}
