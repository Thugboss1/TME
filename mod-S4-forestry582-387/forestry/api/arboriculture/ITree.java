// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import forestry.api.genetics.IGenome;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.List;
import com.mojang.authlib.GameProfile;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.genetics.IEffectData;
import forestry.api.world.ITreeGenData;
import forestry.api.genetics.IIndividual;

public interface ITree extends IIndividual, ITreeGenData
{
    void mate(final ITree p0);
    
    IEffectData[] doEffect(final IEffectData[] p0, final World p1, final BlockPos p2);
    
    @SideOnly(Side.CLIENT)
    IEffectData[] doFX(final IEffectData[] p0, final World p1, final BlockPos p2);
    
    ITreeGenome getGenome();
    
    @Nullable
    ITreeGenome getMate();
    
    List<ITree> getSaplings(final World p0, @Nullable final GameProfile p1, final BlockPos p2, final float p3);
    
    Map<ItemStack, Float> getProducts();
    
    Map<ItemStack, Float> getSpecialties();
    
    NonNullList<ItemStack> produceStacks(final World p0, final BlockPos p1, final int p2);
    
    boolean canStay(final IBlockAccess p0, final BlockPos p1);
    
    @Nullable
    BlockPos canGrow(final World p0, final BlockPos p1, final int p2, final int p3);
    
    int getRequiredMaturity();
    
    int getResilience();
    
    int getGirth();
    
    WorldGenerator getTreeGenerator(final World p0, final BlockPos p1, final boolean p2);
    
    ITree copy();
    
    boolean isPureBred(final EnumTreeChromosome p0);
    
    boolean canBearFruit();
}
