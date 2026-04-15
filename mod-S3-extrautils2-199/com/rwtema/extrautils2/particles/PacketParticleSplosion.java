// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.particles;

import net.minecraft.entity.Entity;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.Particle;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketServerToClient;

@NetworkHandler.XUPacket
public class PacketParticleSplosion extends XUPacketServerToClient
{
    int entityID;
    
    public PacketParticleSplosion() {
    }
    
    public PacketParticleSplosion(final int entityID) {
        this.entityID = entityID;
    }
    
    @Override
    public void writeData() throws Exception {
        this.writeInt(this.entityID);
    }
    
    @Override
    public void readData(final EntityPlayer player) {
        this.entityID = this.readInt();
    }
    
    @Override
    public Runnable doStuffClient() {
        return new Runnable() {
            @Override
            public void run() {
                final WorldClient theWorld = Minecraft.func_71410_x().field_71441_e;
                if (theWorld != null) {
                    final Entity entity = theWorld.func_73045_a(PacketParticleSplosion.this.entityID);
                    if (entity != null && !entity.field_70128_L) {
                        entity.func_70106_y();
                        if (entity instanceof EntityLivingBase) {
                            final EntityLivingBase livingBase = (EntityLivingBase)entity;
                            for (int i = 0; i < 100; ++i) {
                                Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)new ParticleBlood(livingBase));
                            }
                        }
                    }
                }
            }
        };
    }
}
