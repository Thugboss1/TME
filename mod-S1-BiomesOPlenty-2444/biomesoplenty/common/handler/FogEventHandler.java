// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraft.client.settings.GameSettings;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.init.MobEffects;
import org.lwjgl.opengl.GL11;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.Entity;
import biomesoplenty.common.biome.BOPBiome;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import biomesoplenty.common.config.MiscConfigurationHandler;
import net.minecraftforge.client.event.EntityViewRenderEvent;

public class FogEventHandler
{
    private static double fogX;
    private static double fogZ;
    private static boolean fogInit;
    private static float fogFarPlaneDistance;
    
    @SubscribeEvent
    public void onGetFogColor(final EntityViewRenderEvent.FogColors event) {
        if (!MiscConfigurationHandler.enableFogColours) {
            return;
        }
        if (event.getEntity() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            final World world = player.field_70170_p;
            final int x = MathHelper.func_76128_c(player.field_70165_t);
            final int y = MathHelper.func_76128_c(player.field_70163_u);
            final int z = MathHelper.func_76128_c(player.field_70161_v);
            final IBlockState stateAtEyes = ActiveRenderInfo.func_186703_a(world, event.getEntity(), (float)event.getRenderPartialTicks());
            if (stateAtEyes.func_185904_a() == Material.field_151587_i) {
                return;
            }
            Vec3d mixedColor;
            if (stateAtEyes.func_185904_a() == Material.field_151586_h) {
                mixedColor = getFogBlendColorWater(world, (EntityLivingBase)player, x, y, z, event.getRenderPartialTicks());
            }
            else {
                mixedColor = getFogBlendColour(world, (EntityLivingBase)player, x, y, z, event.getRed(), event.getGreen(), event.getBlue(), event.getRenderPartialTicks());
            }
            event.setRed((float)mixedColor.field_72450_a);
            event.setGreen((float)mixedColor.field_72448_b);
            event.setBlue((float)mixedColor.field_72449_c);
        }
    }
    
    @SubscribeEvent
    public void onRenderFog(final EntityViewRenderEvent.RenderFogEvent event) {
        final Entity entity = event.getEntity();
        final World world = entity.field_70170_p;
        final int playerX = MathHelper.func_76128_c(entity.field_70165_t);
        final int playerY = MathHelper.func_76128_c(entity.field_70163_u);
        final int playerZ = MathHelper.func_76128_c(entity.field_70161_v);
        if (playerX == FogEventHandler.fogX && playerZ == FogEventHandler.fogZ && FogEventHandler.fogInit) {
            renderFog(event.getFogMode(), FogEventHandler.fogFarPlaneDistance, 0.75f);
            return;
        }
        FogEventHandler.fogInit = true;
        final int distance = 20;
        float fpDistanceBiomeFog = 0.0f;
        float weightBiomeFog = 0.0f;
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(0, 0, 0);
        for (int x = -distance; x <= distance; ++x) {
            for (int z = -distance; z <= distance; ++z) {
                pos.func_181079_c(playerX + x, 0, playerZ + z);
                final Biome biome = world.func_180494_b((BlockPos)pos);
                if (biome instanceof BOPBiome) {
                    float distancePart = ((BOPBiome)biome).getFogDensity((BlockPos)pos);
                    float weightPart = 1.0f;
                    if (x == -distance) {
                        final double xDiff = 1.0 - (entity.field_70165_t - playerX);
                        distancePart *= (float)xDiff;
                        weightPart *= (float)xDiff;
                    }
                    else if (x == distance) {
                        final double xDiff = entity.field_70165_t - playerX;
                        distancePart *= (float)xDiff;
                        weightPart *= (float)xDiff;
                    }
                    if (z == -distance) {
                        final double zDiff = 1.0 - (entity.field_70161_v - playerZ);
                        distancePart *= (float)zDiff;
                        weightPart *= (float)zDiff;
                    }
                    else if (z == distance) {
                        final double zDiff = entity.field_70161_v - playerZ;
                        distancePart *= (float)zDiff;
                        weightPart *= (float)zDiff;
                    }
                    fpDistanceBiomeFog += distancePart;
                    weightBiomeFog += weightPart;
                }
            }
        }
        final float weightMixed = (float)(distance * 2 * (distance * 2));
        final float weightDefault = weightMixed - weightBiomeFog;
        final float fpDistanceBiomeFogAvg = (weightBiomeFog == 0.0f) ? 0.0f : (fpDistanceBiomeFog / weightBiomeFog);
        final float farPlaneDistance = (fpDistanceBiomeFog * 240.0f + event.getFarPlaneDistance() * weightDefault) / weightMixed;
        final float farPlaneDistanceScaleBiome = 0.1f * (1.0f - fpDistanceBiomeFogAvg) + 0.75f * fpDistanceBiomeFogAvg;
        final float farPlaneDistanceScale = (farPlaneDistanceScaleBiome * weightBiomeFog + 0.75f * weightDefault) / weightMixed;
        FogEventHandler.fogX = entity.field_70165_t;
        FogEventHandler.fogZ = entity.field_70161_v;
        FogEventHandler.fogFarPlaneDistance = Math.min(farPlaneDistance, event.getFarPlaneDistance());
        renderFog(event.getFogMode(), FogEventHandler.fogFarPlaneDistance, farPlaneDistanceScale);
    }
    
    private static void renderFog(final int fogMode, final float farPlaneDistance, final float farPlaneDistanceScale) {
        if (fogMode < 0) {
            GL11.glFogf(2915, 0.0f);
            GL11.glFogf(2916, farPlaneDistance);
        }
        else {
            GL11.glFogf(2915, farPlaneDistance * farPlaneDistanceScale);
            GL11.glFogf(2916, farPlaneDistance);
        }
    }
    
    private static Vec3d postProcessColor(final World world, final EntityLivingBase player, double r, double g, double b, final double renderPartialTicks) {
        double darkScale = (player.field_70137_T + (player.field_70163_u - player.field_70137_T) * renderPartialTicks) * world.field_73011_w.func_76565_k();
        if (player.func_70644_a(MobEffects.field_76440_q)) {
            final int duration = player.func_70660_b(MobEffects.field_76440_q).func_76459_b();
            darkScale *= ((duration < 20) ? (1.0f - duration / 20.0f) : 0.0);
        }
        if (darkScale < 1.0) {
            darkScale = ((darkScale < 0.0) ? 0.0 : (darkScale * darkScale));
            r *= darkScale;
            g *= darkScale;
            b *= darkScale;
        }
        if (player.func_70644_a(MobEffects.field_76439_r)) {
            final int duration = player.func_70660_b(MobEffects.field_76439_r).func_76459_b();
            final float brightness = (duration > 200) ? 1.0f : (0.7f + MathHelper.func_76126_a((float)((duration - renderPartialTicks) * 3.141592653589793 * 0.20000000298023224)) * 0.3f);
            double scale = 1.0 / r;
            scale = Math.min(scale, 1.0 / g);
            scale = Math.min(scale, 1.0 / b);
            r = r * (1.0f - brightness) + r * scale * brightness;
            g = g * (1.0f - brightness) + g * scale * brightness;
            b = b * (1.0f - brightness) + b * scale * brightness;
        }
        if (Minecraft.func_71410_x().field_71474_y.field_74337_g) {
            final double aR = (r * 30.0 + g * 59.0 + b * 11.0) / 100.0;
            final double aG = (r * 30.0 + g * 70.0) / 100.0;
            final double aB = (r * 30.0 + b * 70.0) / 100.0;
            r = aR;
            g = aG;
            b = aB;
        }
        return new Vec3d(r, g, b);
    }
    
    private static Vec3d getFogBlendColorWater(final World world, final EntityLivingBase playerEntity, final int playerX, final int playerY, final int playerZ, final double renderPartialTicks) {
        final int distance = 2;
        float rBiomeFog = 0.0f;
        float gBiomeFog = 0.0f;
        float bBiomeFog = 0.0f;
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(0, 0, 0);
        for (int x = -distance; x <= distance; ++x) {
            for (int z = -distance; z <= distance; ++z) {
                pos.func_181079_c(playerX + x, 0, playerZ + z);
                final Biome biome = world.func_180494_b((BlockPos)pos);
                final int waterColorMult = biome.func_185361_o();
                float rPart = (float)((waterColorMult & 0xFF0000) >> 16);
                float gPart = (float)((waterColorMult & 0xFF00) >> 8);
                float bPart = (float)(waterColorMult & 0xFF);
                if (x == -distance) {
                    final double xDiff = 1.0 - (playerEntity.field_70165_t - playerX);
                    rPart *= (float)xDiff;
                    gPart *= (float)xDiff;
                    bPart *= (float)xDiff;
                }
                else if (x == distance) {
                    final double xDiff = playerEntity.field_70165_t - playerX;
                    rPart *= (float)xDiff;
                    gPart *= (float)xDiff;
                    bPart *= (float)xDiff;
                }
                if (z == -distance) {
                    final double zDiff = 1.0 - (playerEntity.field_70161_v - playerZ);
                    rPart *= (float)zDiff;
                    gPart *= (float)zDiff;
                    bPart *= (float)zDiff;
                }
                else if (z == distance) {
                    final double zDiff = playerEntity.field_70161_v - playerZ;
                    rPart *= (float)zDiff;
                    gPart *= (float)zDiff;
                    bPart *= (float)zDiff;
                }
                rBiomeFog += rPart;
                gBiomeFog += gPart;
                bBiomeFog += bPart;
            }
        }
        rBiomeFog /= 255.0f;
        gBiomeFog /= 255.0f;
        bBiomeFog /= 255.0f;
        final float weight = (float)(distance * 2 * (distance * 2));
        final float respirationLevel = EnchantmentHelper.func_185292_c(playerEntity) * 0.2f;
        final float rMixed = (rBiomeFog * 0.02f + respirationLevel) / weight;
        final float gMixed = (gBiomeFog * 0.02f + respirationLevel) / weight;
        final float bMixed = (bBiomeFog * 0.2f + respirationLevel) / weight;
        return postProcessColor(world, playerEntity, rMixed, gMixed, bMixed, renderPartialTicks);
    }
    
    private static Vec3d getFogBlendColour(final World world, final EntityLivingBase playerEntity, final int playerX, final int playerY, final int playerZ, final float defR, final float defG, final float defB, final double renderPartialTicks) {
        final GameSettings settings = Minecraft.func_71410_x().field_71474_y;
        final int[] ranges = ForgeModContainer.blendRanges;
        int distance = 6;
        if (settings.field_74347_j && settings.field_151451_c >= 0 && settings.field_151451_c < ranges.length) {
            distance = ranges[settings.field_151451_c];
        }
        double rBiomeFog = 0.0;
        double gBiomeFog = 0.0;
        double bBiomeFog = 0.0;
        double weightBiomeFog = 0.0;
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(0, 0, 0);
        for (int x = -distance; x <= distance; ++x) {
            for (int z = -distance; z <= distance; ++z) {
                pos.func_181079_c(playerX + x, 0, playerZ + z);
                final Biome biome = world.func_180494_b((BlockPos)pos);
                if (biome instanceof BOPBiome) {
                    final int fogColour = ((BOPBiome)biome).getFogColor((BlockPos)pos);
                    if (fogColour >= 0) {
                        double rPart = (fogColour & 0xFF0000) >> 16;
                        double gPart = (fogColour & 0xFF00) >> 8;
                        double bPart = fogColour & 0xFF;
                        float weightPart = 1.0f;
                        if (x == -distance) {
                            final double xDiff = 1.0 - (playerEntity.field_70165_t - playerX);
                            rPart *= xDiff;
                            gPart *= xDiff;
                            bPart *= xDiff;
                            weightPart *= (float)xDiff;
                        }
                        else if (x == distance) {
                            final double xDiff = playerEntity.field_70165_t - playerX;
                            rPart *= xDiff;
                            gPart *= xDiff;
                            bPart *= xDiff;
                            weightPart *= (float)xDiff;
                        }
                        if (z == -distance) {
                            final double zDiff = 1.0 - (playerEntity.field_70161_v - playerZ);
                            rPart *= zDiff;
                            gPart *= zDiff;
                            bPart *= zDiff;
                            weightPart *= (float)zDiff;
                        }
                        else if (z == distance) {
                            final double zDiff = playerEntity.field_70161_v - playerZ;
                            rPart *= zDiff;
                            gPart *= zDiff;
                            bPart *= zDiff;
                            weightPart *= (float)zDiff;
                        }
                        rBiomeFog += rPart;
                        gBiomeFog += gPart;
                        bBiomeFog += bPart;
                        weightBiomeFog += weightPart;
                    }
                }
            }
        }
        if (weightBiomeFog == 0.0 || distance == 0) {
            return new Vec3d((double)defR, (double)defG, (double)defB);
        }
        rBiomeFog /= 255.0;
        gBiomeFog /= 255.0;
        bBiomeFog /= 255.0;
        final float celestialAngle = world.func_72826_c((float)renderPartialTicks);
        final float baseScale = MathHelper.func_76131_a(MathHelper.func_76134_b(celestialAngle * 3.1415927f * 2.0f) * 2.0f + 0.5f, 0.0f, 1.0f);
        double rScale = baseScale * 0.94f + 0.06f;
        double gScale = baseScale * 0.94f + 0.06f;
        double bScale = baseScale * 0.91f + 0.09f;
        final float rainStrength = world.func_72867_j((float)renderPartialTicks);
        if (rainStrength > 0.0f) {
            rScale *= 1.0f - rainStrength * 0.5f;
            gScale *= 1.0f - rainStrength * 0.5f;
            bScale *= 1.0f - rainStrength * 0.4f;
        }
        final float thunderStrength = world.func_72819_i((float)renderPartialTicks);
        if (thunderStrength > 0.0f) {
            rScale *= 1.0f - thunderStrength * 0.5f;
            gScale *= 1.0f - thunderStrength * 0.5f;
            bScale *= 1.0f - thunderStrength * 0.5f;
        }
        rBiomeFog *= rScale / weightBiomeFog;
        gBiomeFog *= gScale / weightBiomeFog;
        bBiomeFog *= bScale / weightBiomeFog;
        final Vec3d processedColor = postProcessColor(world, playerEntity, rBiomeFog, gBiomeFog, bBiomeFog, renderPartialTicks);
        rBiomeFog = processedColor.field_72450_a;
        gBiomeFog = processedColor.field_72448_b;
        bBiomeFog = processedColor.field_72449_c;
        final double weightMixed = distance * 2 * (distance * 2);
        final double weightDefault = weightMixed - weightBiomeFog;
        final double rFinal = (rBiomeFog * weightBiomeFog + defR * weightDefault) / weightMixed;
        final double gFinal = (gBiomeFog * weightBiomeFog + defG * weightDefault) / weightMixed;
        final double bFinal = (bBiomeFog * weightBiomeFog + defB * weightDefault) / weightMixed;
        return new Vec3d(rFinal, gFinal, bFinal);
    }
}
