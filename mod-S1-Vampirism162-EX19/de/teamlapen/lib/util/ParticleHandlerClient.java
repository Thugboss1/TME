// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.util;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.particle.Particle;
import de.teamlapen.lib.VampLib;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ParticleHandlerClient extends ParticleHandler
{
    @Override
    public void spawnParticle(final World world, final ResourceLocation particle, final double posX, final double posY, final double posZ, final Object... param) {
        final ICustomParticleFactory factory = ParticleHandlerClient.factories.get(particle);
        if (factory == null) {
            VampLib.log.w("ParticleHandler", "Particle %s is not registered", particle);
            return;
        }
        final Particle fx = factory.createParticle(world, posX, posY, posZ, param);
        this.addParticleToWorld(fx);
    }
    
    @Override
    public void spawnParticle(final World world, final ResourceLocation particle, final double posX, final double posY, final double posZ, final NBTTagCompound nbt) {
        final Object[] data = this.getParticleParam(particle, nbt);
        if (data != null) {
            this.spawnParticle(world, particle, posX, posY, posZ, data);
        }
    }
    
    @Override
    public void spawnParticles(final World world, final ResourceLocation particle, final double posX, final double posY, final double posZ, final int count, final double maxDist, final Random random, final Object... param) {
        for (int i = 0; i < count; ++i) {
            this.spawnParticle(world, particle, posX + maxDist * (2.0 * random.nextDouble() - 1.0), posY + (2.0 * random.nextDouble() - 1.0) * maxDist, posZ + (2.0 * random.nextDouble() - 1.0) * maxDist, param);
        }
    }
    
    @Override
    public void spawnParticles(final World world, final ResourceLocation particle, final double posX, final double posY, final double posZ, final int count, final double maxDist, final Random random, final NBTTagCompound nbt) {
        final Object[] data = this.getParticleParam(particle, nbt);
        if (data != null) {
            this.spawnParticles(world, particle, posX, posY, posZ, count, maxDist, random, data);
        }
    }
    
    private void addParticleToWorld(final Particle particle) {
        Minecraft.func_71410_x().field_71452_i.func_78873_a(particle);
    }
    
    @Nullable
    private Object[] getParticleParam(final ResourceLocation particle, final NBTTagCompound data) {
        final ICustomParticleFactory factory = ParticleHandlerClient.factories.get(particle);
        if (factory == null) {
            VampLib.log.w("ParticleHandler", "Particle %s is not registered", particle);
            return null;
        }
        return factory.readParticleInfo(data);
    }
}
