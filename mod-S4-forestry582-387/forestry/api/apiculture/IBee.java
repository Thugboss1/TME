// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import forestry.api.genetics.IGenome;
import forestry.api.genetics.IIndividual;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.biome.Biome;
import java.util.List;
import forestry.api.core.IErrorState;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.genetics.IEffectData;
import javax.annotation.Nullable;
import forestry.api.genetics.IIndividualLiving;

public interface IBee extends IIndividualLiving
{
    IBeeGenome getGenome();
    
    @Nullable
    IBeeGenome getMate();
    
    boolean isNatural();
    
    int getGeneration();
    
    void setIsNatural(final boolean p0);
    
    IEffectData[] doEffect(final IEffectData[] p0, final IBeeHousing p1);
    
    @SideOnly(Side.CLIENT)
    IEffectData[] doFX(final IEffectData[] p0, final IBeeHousing p1);
    
    boolean canSpawn();
    
    Set<IErrorState> getCanWork(final IBeeHousing p0);
    
    List<Biome> getSuitableBiomes();
    
    NonNullList<ItemStack> getProduceList();
    
    NonNullList<ItemStack> getSpecialtyList();
    
    NonNullList<ItemStack> produceStacks(final IBeeHousing p0);
    
    @Nullable
    IBee spawnPrincess(final IBeeHousing p0);
    
    List<IBee> spawnDrones(final IBeeHousing p0);
    
    @Deprecated
    void plantFlowerRandom(final IBeeHousing p0);
    
    @Nullable
    default BlockPos plantFlowerRandom(final IBeeHousing housing, final List<IBlockState> potentialFlowers) {
        this.plantFlowerRandom(housing);
        return null;
    }
    
    @Nullable
    IIndividual retrievePollen(final IBeeHousing p0);
    
    boolean pollinateRandom(final IBeeHousing p0, final IIndividual p1);
}
