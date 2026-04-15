// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.util;

import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import java.util.HashMap;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import org.apache.commons.lang3.Validate;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public abstract class ParticleHandler
{
    protected static final String TAG = "ParticleHandler";
    public static Map<ResourceLocation, ICustomParticleFactory> factories;
    
    public static void registerParticle(final ResourceLocation id, final ICustomParticleFactory factory) {
        Validate.notNull((Object)factory);
        if (ParticleHandler.factories.put(id, factory) != null) {
            throw new IllegalArgumentException("Particle with id " + id + " is already registered");
        }
    }
    
    public abstract void spawnParticle(final World p0, final ResourceLocation p1, final double p2, final double p3, final double p4, final Object... p5);
    
    public void spawnParticle(final World world, final ResourceLocation particle, final double posX, final double posY, final double posZ, final NBTTagCompound nbt) {
    }
    
    public abstract void spawnParticles(final World p0, final ResourceLocation p1, final double p2, final double p3, final double p4, final int p5, final double p6, final Random p7, final Object... p8);
    
    public void spawnParticles(final World world, final ResourceLocation particle, final double posX, final double posY, final double posZ, final int count, final double maxDist, final Random random, final NBTTagCompound nbt) {
    }
    
    static {
        ParticleHandler.factories = new HashMap<ResourceLocation, ICustomParticleFactory>();
    }
    
    public interface ICustomParticleFactory
    {
        @SideOnly(Side.CLIENT)
        Particle createParticle(final World p0, final double p1, final double p2, final double p3, final Object... p4);
        
        @Nonnull
        NBTTagCompound createParticleInfo(final Object... p0);
        
        @SideOnly(Side.CLIENT)
        @Nonnull
        Object[] readParticleInfo(final NBTTagCompound p0);
    }
}
