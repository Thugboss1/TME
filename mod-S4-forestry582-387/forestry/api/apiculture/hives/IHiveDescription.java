// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture.hives;

import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.core.EnumTemperature;
import forestry.api.core.EnumHumidity;
import net.minecraft.world.biome.Biome;
import net.minecraft.block.state.IBlockState;

public interface IHiveDescription
{
    IHiveGen getHiveGen();
    
    IBlockState getBlockState();
    
    boolean isGoodBiome(final Biome p0);
    
    boolean isGoodHumidity(final EnumHumidity p0);
    
    boolean isGoodTemperature(final EnumTemperature p0);
    
    float getGenChance();
    
    void postGen(final World p0, final Random p1, final BlockPos p2);
}
