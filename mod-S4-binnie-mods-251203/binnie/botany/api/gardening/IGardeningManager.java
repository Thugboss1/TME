// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.api.gardening;

import net.minecraft.entity.player.EntityPlayer;
import forestry.api.core.EnumTemperature;
import javax.annotation.Nullable;
import binnie.botany.api.genetics.IFlower;
import java.util.Map;
import java.util.Collection;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.block.Block;

public interface IGardeningManager
{
    default boolean isSoil(final Block block) {
        return block instanceof IBlockSoil;
    }
    
    boolean isSoil(final Item p0);
    
    boolean isSoil(final ItemStack p0);
    
    EnumMoisture getNaturalMoisture(final World p0, final BlockPos p1);
    
    EnumAcidity getNaturalPH(final World p0, final BlockPos p1);
    
    float getBiomeMoisture(final World p0, final BlockPos p1);
    
    float getBiomePH(final World p0, final BlockPos p1);
    
    IBlockState getSoil(final EnumSoilType p0, final boolean p1, final EnumMoisture p2, final EnumAcidity p3);
    
    void plantSoil(final World p0, final BlockPos p1, final EnumSoilType p2, final EnumMoisture p3, final EnumAcidity p4);
    
    Collection<ItemStack> getFertilisers(final EnumFertiliserType p0);
    
    Map<EnumFertiliserType, Map<ItemStack, Integer>> getFertilisers();
    
    void registerFertiliser(final EnumFertiliserType p0, final ItemStack p1, final int p2);
    
    boolean isFertiliser(final EnumFertiliserType p0, final ItemStack p1);
    
    int getFertiliserStrength(final ItemStack p0);
    
    boolean canTolerate(@Nullable final IFlower p0, final World p1, final BlockPos p2);
    
    EnumSoilType getSoilType(final World p0, final BlockPos p1);
    
    default Block getSoilBlock(final EnumSoilType type) {
        return this.getSoilBlock(type, false);
    }
    
    Block getSoilBlock(final EnumSoilType p0, final boolean p1);
    
    boolean canTolerate(final IFlower p0, final EnumAcidity p1, final EnumMoisture p2, final EnumTemperature p3);
    
    boolean isWeedkiller(final ItemStack p0);
    
    boolean addWeedKiller(final World p0, final BlockPos p1);
    
    boolean onFertiliseSoil(final ItemStack p0, final IBlockSoil p1, final World p2, final BlockPos p3, final EntityPlayer p4);
}
