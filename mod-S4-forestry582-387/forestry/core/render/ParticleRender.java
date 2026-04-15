// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import forestry.core.entities.ParticleSmoke;
import forestry.core.entities.ParticleIgnition;
import forestry.core.entities.ParticleSnow;
import net.minecraft.util.EnumParticleTypes;
import forestry.core.entities.ParticleClimate;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.EnumFacing;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import java.util.Random;
import forestry.core.entities.ParticleHoneydust;
import net.minecraft.util.math.Vec3i;
import net.minecraft.client.particle.Particle;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.particle.ParticleManager;
import forestry.apiculture.entities.ParticleBeeExplore;
import forestry.core.utils.VectUtil;
import forestry.apiculture.entities.ParticleBeeRoundTrip;
import net.minecraft.entity.Entity;
import forestry.apiculture.entities.ParticleBeeTargetEntity;
import forestry.apiculture.genetics.alleles.AlleleEffect;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.apiculture.IHiveTile;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IBeeHousing;
import net.minecraft.client.Minecraft;
import forestry.core.config.Config;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ParticleRender
{
    public static boolean shouldSpawnParticle(final World world) {
        if (!Config.enableParticleFX) {
            return false;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        final int particleSetting = mc.field_71474_y.field_74362_aa;
        if (particleSetting == 2) {
            return world.field_73012_v.nextInt(10) == 0;
        }
        return particleSetting != 1 || world.field_73012_v.nextInt(3) != 0;
    }
    
    public static void addBeeHiveFX(final IBeeHousing housing, final IBeeGenome genome, final List<BlockPos> flowerPositions) {
        final World world = housing.getWorldObj();
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        final Vec3d particleStart = housing.getBeeFXCoordinates();
        final BlockPos playerPosition = Minecraft.func_71410_x().field_71439_g.func_180425_c();
        final double playerDistanceSq = playerPosition.func_177957_d(particleStart.field_72450_a, particleStart.field_72448_b, particleStart.field_72449_c);
        if (world.field_73012_v.nextInt(1024) < playerDistanceSq) {
            return;
        }
        final int color = genome.getPrimary().getSpriteColour(0);
        final int randomInt = world.field_73012_v.nextInt(100);
        if (housing instanceof IHiveTile && (((IHiveTile)housing).isAngry() || randomInt >= 85)) {
            final List<EntityLivingBase> entitiesInRange = AlleleEffect.getEntitiesInRange(genome, housing, EntityLivingBase.class);
            if (!entitiesInRange.isEmpty()) {
                final EntityLivingBase entity = entitiesInRange.get(world.field_73012_v.nextInt(entitiesInRange.size()));
                final Particle particle = new ParticleBeeTargetEntity(world, particleStart, (Entity)entity, color);
                effectRenderer.func_78873_a(particle);
                return;
            }
        }
        if (randomInt < 75 && !flowerPositions.isEmpty()) {
            final BlockPos destination = flowerPositions.get(world.field_73012_v.nextInt(flowerPositions.size()));
            final Particle particle2 = new ParticleBeeRoundTrip(world, particleStart, destination, color);
            effectRenderer.func_78873_a(particle2);
        }
        else {
            final Vec3i area = AlleleEffect.getModifiedArea(genome, housing);
            final Vec3i offset = (Vec3i)housing.getCoordinates().func_177982_a(-area.func_177958_n() / 2, -area.func_177956_o() / 4, -area.func_177952_p() / 2);
            final BlockPos destination2 = VectUtil.getRandomPositionInArea(world.field_73012_v, area).func_177971_a(offset);
            final Particle particle3 = new ParticleBeeExplore(world, particleStart, destination2, color);
            effectRenderer.func_78873_a(particle3);
        }
    }
    
    public static void addEntityHoneyDustFX(final World world, final double x, final double y, final double z) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        effectRenderer.func_78873_a((Particle)new ParticleHoneydust(world, x, y, z, 0.0f, 0.0f, 0.0f));
    }
    
    public static void addClimateParticles(final World worldIn, final BlockPos pos, final Random rand, final EnumTemperature temperature, final EnumHumidity humidity) {
        if (!shouldSpawnParticle(worldIn)) {
            return;
        }
        if (rand.nextFloat() >= 0.75f) {
            for (int i = 0; i < 3; ++i) {
                final EnumFacing facing = EnumFacing.field_176754_o[rand.nextInt(4)];
                final int xOffset = facing.func_82601_c();
                final int zOffset = facing.func_82599_e();
                final double x = pos.func_177958_n() + 0.5 + (xOffset * 8 + (1 - MathHelper.func_76130_a(xOffset)) * (0.5 - rand.nextFloat()) * 8.0) / 16.0;
                final double y = pos.func_177956_o() + (0.75 + rand.nextFloat() * 14.5) / 16.0;
                final double z = pos.func_177952_p() + 0.5 + (zOffset * 8 + (1 - MathHelper.func_76130_a(zOffset)) * (0.5 - rand.nextFloat()) * 8.0) / 16.0;
                if (rand.nextBoolean()) {
                    addEntityClimateParticle(worldIn, x, y, z, temperature.color);
                }
                else {
                    addEntityClimateParticle(worldIn, x, y, z, humidity.color);
                }
            }
        }
    }
    
    public static void addEntityClimateParticle(final World world, final double x, final double y, final double z, final int color) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        effectRenderer.func_78873_a((Particle)new ParticleClimate(world, x, y, z, color));
    }
    
    public static void addTransformParticles(final World worldIn, final BlockPos pos, final Random rand) {
        if (!shouldSpawnParticle(worldIn)) {
            return;
        }
        if (rand.nextFloat() >= 0.65f) {
            for (int i = 0; i < 3; ++i) {
                final EnumFacing facing = EnumFacing.field_176754_o[rand.nextInt(4)];
                final int xOffset = facing.func_82601_c();
                final int zOffset = facing.func_82599_e();
                final double x = pos.func_177958_n() + 0.5 + (xOffset * 8 + (1 - MathHelper.func_76130_a(xOffset)) * (0.5 - rand.nextFloat()) * 8.0) / 16.0;
                final double y = pos.func_177956_o() + (0.75 + rand.nextFloat() * 14.5) / 16.0;
                final double z = pos.func_177952_p() + 0.5 + (zOffset * 8 + (1 - MathHelper.func_76130_a(zOffset)) * (0.5 - rand.nextFloat()) * 8.0) / 16.0;
                addEntityTransformParticle(worldIn, x, y, z);
            }
        }
    }
    
    public static void addEntityTransformParticle(final World world, final double x, final double y, final double z) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        effectRenderer.func_78873_a((Particle)new ParticleClimate(world, x, y, z));
    }
    
    public static void addEntityExplodeFX(final World world, final double x, final double y, final double z) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        final Particle Particle = effectRenderer.func_178927_a(EnumParticleTypes.EXPLOSION_NORMAL.func_179348_c(), x, y, z, 0.0, 0.0, 0.0, new int[0]);
        effectRenderer.func_78873_a(Particle);
    }
    
    public static void addEntitySnowFX(final World world, final double x, final double y, final double z) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        effectRenderer.func_78873_a((Particle)new ParticleSnow(world, x + world.field_73012_v.nextGaussian(), y, z + world.field_73012_v.nextGaussian()));
    }
    
    public static void addEntityIgnitionFX(final World world, final double x, final double y, final double z) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        effectRenderer.func_78873_a((Particle)new ParticleIgnition(world, x, y, z));
    }
    
    public static void addEntitySmokeFX(final World world, final double x, final double y, final double z) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        effectRenderer.func_78873_a((Particle)new ParticleSmoke(world, x, y, z));
    }
    
    public static void addEntityPotionFX(final World world, final double x, final double y, final double z, final int color) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        final Particle particle = effectRenderer.func_178927_a(EnumParticleTypes.SPELL.func_179348_c(), x, y, z, 0.0, 0.0, 0.0, new int[0]);
        if (particle != null) {
            particle.func_70538_b(red, green, blue);
            effectRenderer.func_78873_a(particle);
        }
    }
    
    public static void addPortalFx(final World world, final BlockPos pos, final Random rand) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final int j = rand.nextInt(2) * 2 - 1;
        final int k = rand.nextInt(2) * 2 - 1;
        final double xPos = pos.func_177958_n() + 0.5 + 0.25 * j;
        final double yPos = pos.func_177956_o() + rand.nextFloat();
        final double zPos = pos.func_177952_p() + 0.5 + 0.25 * k;
        final double xSpeed = rand.nextFloat() * j;
        final double ySpeed = (rand.nextFloat() - 0.5) * 0.125;
        final double zSpeed = rand.nextFloat() * k;
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        final Particle particle = effectRenderer.func_178927_a(EnumParticleTypes.PORTAL.func_179348_c(), xPos, yPos, zPos, xSpeed, ySpeed, zSpeed, new int[0]);
        if (particle != null) {
            effectRenderer.func_78873_a(particle);
        }
    }
    
    public static void addEntityBiodustFX(final World world, final double x, final double y, final double z) {
        if (!shouldSpawnParticle(world)) {
            return;
        }
        final ParticleManager effectRenderer = Minecraft.func_71410_x().field_71452_i;
        final Particle particle = effectRenderer.func_178927_a(EnumParticleTypes.VILLAGER_HAPPY.ordinal(), x, y, z, 0.0, 0.0, 0.0, new int[0]);
        if (particle != null) {
            effectRenderer.func_78873_a(particle);
        }
    }
}
