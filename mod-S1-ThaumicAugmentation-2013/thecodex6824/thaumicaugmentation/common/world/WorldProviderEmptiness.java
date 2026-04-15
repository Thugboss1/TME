// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world;

import thecodex6824.thaumicaugmentation.client.sound.ClientSoundHandler;
import net.minecraft.client.audio.MusicTicker;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.biome.BiomeProvider;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import net.minecraft.world.DimensionType;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import thecodex6824.thaumicaugmentation.client.renderer.RenderHandlerEmptinessSky;
import net.minecraftforge.client.IRenderHandler;
import thecodex6824.thaumicaugmentation.client.renderer.RenderHandlerNoop;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thecodex6824.thaumicaugmentation.common.world.biome.BiomeProviderEmptiness;
import net.minecraft.world.WorldProvider;

public class WorldProviderEmptiness extends WorldProvider
{
    protected void func_76572_b() {
        this.field_191067_f = false;
        this.field_76578_c = new BiomeProviderEmptiness(this.field_76579_a);
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            this.setCloudRenderer((IRenderHandler)new RenderHandlerNoop());
            this.setWeatherRenderer((IRenderHandler)new RenderHandlerNoop());
            this.setSkyRenderer((IRenderHandler)new RenderHandlerEmptinessSky());
        }
    }
    
    protected void func_76556_a() {
        for (int i = 0; i < 16; ++i) {
            final float b = 1.0f - i / 15.0f;
            this.field_76573_f[i] = (1.0f - b) / (b * 3.0f + 1.0f) * 0.95f + 0.05f;
        }
    }
    
    public int func_76557_i() {
        return 16;
    }
    
    public double getMovementFactor() {
        return TAConfig.emptinessMoveFactor.getValue();
    }
    
    public DimensionType func_186058_p() {
        return TADimensions.EMPTINESS;
    }
    
    public BiomeProvider func_177499_m() {
        return this.field_76578_c;
    }
    
    public IChunkGenerator func_186060_c() {
        return (IChunkGenerator)new ChunkGeneratorEmptiness(this.field_76579_a);
    }
    
    public boolean canDoLightning(final Chunk chunk) {
        return false;
    }
    
    public boolean canDoRainSnowIce(final Chunk chunk) {
        return false;
    }
    
    public float getSunBrightnessFactor(final float par1) {
        return 0.0f;
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public float[] func_76560_a(final float celestialAngle, final float partialTicks) {
        return null;
    }
    
    public float func_76563_a(final long worldTime, final float partialTicks) {
        return 0.25f;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_76568_b(final int x, final int z) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public Vec3d func_76562_b(final float x, final float z) {
        return new Vec3d(0.0, 0.0, 0.0);
    }
    
    @SideOnly(Side.CLIENT)
    public float getSunBrightness(final float par1) {
        return 0.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public float getStarBrightness(final float par1) {
        return 0.0f;
    }
    
    public boolean func_76569_d() {
        return false;
    }
    
    public boolean func_76567_e() {
        return false;
    }
    
    public WorldProvider.WorldSleepResult canSleepAt(final EntityPlayer player, final BlockPos pos) {
        return WorldProvider.WorldSleepResult.DENY;
    }
    
    public boolean shouldMapSpin(final String entity, final double x, final double z, final double rotation) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public MusicTicker.MusicType getMusicType() {
        return ClientSoundHandler.EMPTINESS_MUSIC_NOOP;
    }
}
