// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import net.minecraft.util.EnumParticleTypes;
import net.minecraft.client.particle.ParticleCloud;
import de.teamlapen.vampirism.client.render.particle.HealingParticle;
import de.teamlapen.vampirism.client.render.particle.HalloweenParticle;
import net.minecraft.client.Minecraft;
import de.teamlapen.vampirism.client.render.particle.FlyingBloodEntityParticle;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.client.render.particle.FlyingBloodParticle;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.client.render.particle.GenericParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.World;
import de.teamlapen.lib.util.ParticleHandler;
import net.minecraft.util.ResourceLocation;

public class ModParticles
{
    public static final ResourceLocation FLYING_BLOOD;
    public static final ResourceLocation FLYING_BLOOD_ENTITY;
    public static final ResourceLocation HALLOWEEN;
    public static final ResourceLocation HEAL;
    public static final ResourceLocation CLOUD;
    public static final ResourceLocation GENERIC_PARTICLE;
    
    public static void init() {
        ParticleHandler.registerParticle(ModParticles.GENERIC_PARTICLE, new ParticleHandler.ICustomParticleFactory() {
            @SideOnly(Side.CLIENT)
            @Override
            public Particle createParticle(final World world, final double posX, final double posY, final double posZ, final Object... param) {
                final GenericParticle particle = new GenericParticle(world, posX, posY, posZ, (int)param[0], (int)param[1], (int)param[2]);
                if (param.length > 3) {
                    particle.scaleSpeed((double)param[3]);
                }
                return particle;
            }
            
            @Nonnull
            @Override
            public NBTTagCompound createParticleInfo(final Object... param) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74768_a("0", (int)param[0]);
                nbt.func_74768_a("1", (int)param[1]);
                nbt.func_74768_a("2", (int)param[2]);
                if (param.length > 3) {
                    nbt.func_74780_a("3", (double)param[3]);
                }
                return nbt;
            }
            
            @Nonnull
            @Override
            public Object[] readParticleInfo(final NBTTagCompound nbt) {
                final Object[] data = new Object[nbt.func_74764_b("3") ? 4 : 3];
                data[0] = nbt.func_74762_e("0");
                data[1] = nbt.func_74762_e("1");
                data[2] = nbt.func_74762_e("2");
                if (data.length > 3) {
                    data[3] = nbt.func_74769_h("3");
                }
                return data;
            }
        });
        ParticleHandler.registerParticle(ModParticles.FLYING_BLOOD, new ParticleHandler.ICustomParticleFactory() {
            @SideOnly(Side.CLIENT)
            @Override
            public Particle createParticle(final World world, final double posX, final double posY, final double posZ, final Object... param) {
                if (param.length > 4) {
                    return new FlyingBloodParticle(world, posX, posY, posZ, (double)param[0], (double)param[1], (double)param[2], (int)param[3], (int)param[4]);
                }
                return new FlyingBloodParticle(world, posX, posY, posZ, (double)param[0], (double)param[1], (double)param[2], (int)param[3]);
            }
            
            @Nonnull
            @Override
            public NBTTagCompound createParticleInfo(final Object... param) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74780_a("0", (double)param[0]);
                nbt.func_74780_a("1", (double)param[1]);
                nbt.func_74780_a("2", (double)param[2]);
                nbt.func_74768_a("3", (int)param[3]);
                if (param.length > 4) {
                    nbt.func_74768_a("4", (int)param[4]);
                }
                return nbt;
            }
            
            @Nonnull
            @SideOnly(Side.CLIENT)
            @Override
            public Object[] readParticleInfo(final NBTTagCompound nbt) {
                final Object[] data = new Object[nbt.func_74764_b("4") ? 5 : 4];
                data[0] = nbt.func_74769_h("0");
                data[1] = nbt.func_74769_h("1");
                data[2] = nbt.func_74769_h("2");
                data[3] = nbt.func_74762_e("3");
                if (data.length > 4) {
                    data[4] = nbt.func_74762_e("4");
                }
                return data;
            }
        });
        ParticleHandler.registerParticle(ModParticles.FLYING_BLOOD_ENTITY, new ParticleHandler.ICustomParticleFactory() {
            @SideOnly(Side.CLIENT)
            @Override
            public Particle createParticle(final World world, final double posX, final double posY, final double posZ, final Object... param) {
                return new FlyingBloodEntityParticle(world, posX, posY, posZ, (Entity)param[0], (boolean)param[1]);
            }
            
            @Nonnull
            @Override
            public NBTTagCompound createParticleInfo(final Object... param) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74768_a("0", ((Entity)param[0]).func_145782_y());
                nbt.func_74757_a("1", (boolean)param[1]);
                return nbt;
            }
            
            @Nonnull
            @SideOnly(Side.CLIENT)
            @Override
            public Object[] readParticleInfo(final NBTTagCompound nbt) {
                final int i = nbt.func_74762_e("0");
                final World world = (World)Minecraft.func_71410_x().field_71441_e;
                if (world == null) {
                    return null;
                }
                final Entity e = world.func_73045_a(i);
                if (e == null) {
                    return null;
                }
                final Object[] data = { e, nbt.func_74767_n("1") };
                return data;
            }
        });
        ParticleHandler.registerParticle(ModParticles.HALLOWEEN, new ParticleHandler.ICustomParticleFactory() {
            @SideOnly(Side.CLIENT)
            @Override
            public Particle createParticle(final World world, final double posX, final double posY, final double posZ, final Object... param) {
                return new HalloweenParticle(world, posX, posY, posZ);
            }
            
            @Nonnull
            @Override
            public NBTTagCompound createParticleInfo(final Object... param) {
                return new NBTTagCompound();
            }
            
            @Nonnull
            @Override
            public Object[] readParticleInfo(final NBTTagCompound nbt) {
                return new Object[0];
            }
        });
        ParticleHandler.registerParticle(ModParticles.HEAL, new ParticleHandler.ICustomParticleFactory() {
            @SideOnly(Side.CLIENT)
            @Override
            public Object[] readParticleInfo(final NBTTagCompound nbt) {
                return new Object[0];
            }
            
            @Override
            public NBTTagCompound createParticleInfo(final Object... param) {
                return new NBTTagCompound();
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public Particle createParticle(final World world, final double posX, final double posY, final double posZ, final Object... param) {
                return new HealingParticle(world, posX, posY, posZ);
            }
        });
        ParticleHandler.registerParticle(ModParticles.CLOUD, new ParticleHandler.ICustomParticleFactory() {
            @SideOnly(Side.CLIENT)
            @Nonnull
            @Override
            public Object[] readParticleInfo(final NBTTagCompound nbt) {
                final Object[] data = { nbt.func_74769_h("0"), nbt.func_74769_h("1"), nbt.func_74769_h("2") };
                return data;
            }
            
            @Nonnull
            @Override
            public NBTTagCompound createParticleInfo(final Object... param) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74780_a("0", (double)param[0]);
                nbt.func_74780_a("1", (double)param[1]);
                nbt.func_74780_a("2", (double)param[2]);
                return nbt;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public Particle createParticle(final World world, final double posX, final double posY, final double posZ, final Object... param) {
                return new ParticleCloud.Factory().func_178902_a(EnumParticleTypes.CLOUD.func_179348_c(), world, posX, posY, posZ, (double)param[0], (double)param[1], (double)param[2], new int[0]);
            }
        });
    }
    
    static {
        FLYING_BLOOD = new ResourceLocation("vampirism", "flying_blood");
        FLYING_BLOOD_ENTITY = new ResourceLocation("vampirism", "flying_blood_entity");
        HALLOWEEN = new ResourceLocation("vampirism", "halloween");
        HEAL = new ResourceLocation("vampirism", "heal");
        CLOUD = new ResourceLocation("vampirism", "cloud");
        GENERIC_PARTICLE = new ResourceLocation("vampirism", "generic");
    }
}
