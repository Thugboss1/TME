// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.util;

import java.util.Random;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.lib.network.SpawnCustomParticlePacket;
import de.teamlapen.lib.VampLib;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class ParticleHandlerServer extends ParticleHandler
{
    @Override
    public void spawnParticle(final World world, final ResourceLocation particle, final double posX, final double posY, final double posZ, final Object... param) {
        final ICustomParticleFactory factory = ParticleHandlerServer.factories.get(particle);
        if (factory == null) {
            VampLib.log.w("ParticleHandler", "Particle %s is not registered", particle);
            return;
        }
        final SpawnCustomParticlePacket packet = new SpawnCustomParticlePacket(particle, posX, posY, posZ, factory.createParticleInfo(param));
        VampLib.dispatcher.sendToAllAround((IMessage)packet, world.field_73011_w.getDimension(), posX, posY, posZ, 48.0);
    }
    
    @Override
    public void spawnParticles(final World world, final ResourceLocation particle, final double posX, final double posY, final double posZ, final int count, final double maxDist, final Random random, final Object... param) {
        final ICustomParticleFactory factory = ParticleHandlerServer.factories.get(particle);
        if (factory == null) {
            VampLib.log.w("ParticleHandler", "Particle %s is not registered", particle);
            return;
        }
        final SpawnCustomParticlePacket packet = new SpawnCustomParticlePacket(particle, posX, posY, posZ, factory.createParticleInfo(param), count, maxDist);
        VampLib.dispatcher.sendToAllAround((IMessage)packet, world.field_73011_w.getDimension(), posX, posY, posZ, 48.0);
    }
}
