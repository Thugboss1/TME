// 
// Decompiled by Procyon v0.6.0
// 

package appeng.spatial;

import net.minecraft.world.biome.BiomeProvider;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import appeng.client.render.SpatialSkyRender;
import net.minecraftforge.client.IRenderHandler;
import net.minecraft.world.DimensionType;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.biome.BiomeProviderSingle;
import appeng.core.AppEng;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.WorldProvider;

public class StorageWorldProvider extends WorldProvider
{
    private final Biome biome;
    
    public StorageWorldProvider() {
        this.field_191067_f = true;
        this.biome = AppEng.instance().getStorageBiome();
        this.field_76578_c = (BiomeProvider)new BiomeProviderSingle(this.biome);
    }
    
    public IChunkGenerator func_186060_c() {
        return (IChunkGenerator)new StorageChunkProvider(this.field_76579_a, 0L);
    }
    
    public float func_76563_a(final long par1, final float par3) {
        return 0.0f;
    }
    
    public boolean func_76569_d() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public float[] func_76560_a(final float celestialAngle, final float partialTicks) {
        return null;
    }
    
    public Vec3d func_76562_b(final float par1, final float par2) {
        return new Vec3d(0.07, 0.07, 0.07);
    }
    
    public boolean func_76567_e() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_76561_g() {
        return true;
    }
    
    public boolean func_76568_b(final int par1, final int par2) {
        return false;
    }
    
    public DimensionType func_186058_p() {
        return AppEng.instance().getStorageDimensionType();
    }
    
    public IRenderHandler getSkyRenderer() {
        return SpatialSkyRender.getInstance();
    }
    
    public boolean isDaytime() {
        return false;
    }
    
    public Vec3d getSkyColor(final Entity cameraEntity, final float partialTicks) {
        return new Vec3d(0.07, 0.07, 0.07);
    }
    
    public float getStarBrightness(final float par1) {
        return 0.0f;
    }
    
    public boolean canSnowAt(final BlockPos pos, final boolean checkLight) {
        return false;
    }
    
    public BlockPos func_177496_h() {
        return new BlockPos(0, 0, 0);
    }
    
    public boolean isBlockHighHumidity(final BlockPos pos) {
        return false;
    }
    
    public boolean canDoLightning(final Chunk chunk) {
        return false;
    }
    
    public Biome getBiomeForCoords(final BlockPos pos) {
        return this.biome;
    }
}
