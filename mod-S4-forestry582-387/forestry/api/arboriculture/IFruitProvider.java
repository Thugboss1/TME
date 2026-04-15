// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nullable;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.Map;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import forestry.api.genetics.IFruitFamily;

public interface IFruitProvider
{
    IFruitFamily getFamily();
    
    int getColour(final ITreeGenome p0, final IBlockAccess p1, final BlockPos p2, final int p3);
    
    int getDecorativeColor();
    
    boolean isFruitLeaf(final ITreeGenome p0, final World p1, final BlockPos p2);
    
    default float getFruitChance(final ITreeGenome genome, final World world, final BlockPos pos) {
        final ITreeRoot treeRoot = TreeManager.treeRoot;
        if (treeRoot == null) {
            return 0.0f;
        }
        final float yieldModifier = treeRoot.getTreekeepingMode(world).getYieldModifier(genome, 1.0f);
        return genome.getYield() * yieldModifier * 2.5f;
    }
    
    int getRipeningPeriod();
    
    Map<ItemStack, Float> getProducts();
    
    Map<ItemStack, Float> getSpecialty();
    
    NonNullList<ItemStack> getFruits(final ITreeGenome p0, final World p1, final BlockPos p2, final int p3);
    
    String getDescription();
    
    @Nullable
    String getModelName();
    
    String getModID();
    
    @Nullable
    ResourceLocation getSprite(final ITreeGenome p0, final IBlockAccess p1, final BlockPos p2, final int p3);
    
    @Nullable
    ResourceLocation getDecorativeSprite();
    
    boolean requiresFruitBlocks();
    
    boolean trySpawnFruitBlock(final ITreeGenome p0, final World p1, final Random p2, final BlockPos p3);
    
    @SideOnly(Side.CLIENT)
    void registerSprites();
}
