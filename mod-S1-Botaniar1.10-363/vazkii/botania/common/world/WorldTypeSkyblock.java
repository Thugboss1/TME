// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.world;

import net.minecraft.world.gen.ChunkGeneratorFlat;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;

public class WorldTypeSkyblock extends WorldType
{
    public WorldTypeSkyblock() {
        super("botania-skyblock");
    }
    
    public static boolean isWorldSkyblock(final World world) {
        return world.func_72912_H().func_76067_t() instanceof WorldTypeSkyblock;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_151357_h() {
        return true;
    }
    
    public int getMinimumSpawnHeight(@Nonnull final World world) {
        return 86;
    }
    
    public int getSpawnFuzz(@Nonnull final WorldServer world, final MinecraftServer server) {
        return 0;
    }
    
    public float getCloudHeight() {
        return 260.0f;
    }
    
    @Nonnull
    public IChunkGenerator getChunkGenerator(@Nonnull final World world, final String generatorOptions) {
        final ChunkGeneratorFlat flat = new ChunkGeneratorFlat(world, world.func_72905_C(), false, "3;minecraft:air;");
        world.func_181544_b(64);
        return (IChunkGenerator)flat;
    }
    
    public double getHorizon(final World world) {
        return 0.0;
    }
    
    public double voidFadeMagnitude() {
        return 1.0;
    }
}
