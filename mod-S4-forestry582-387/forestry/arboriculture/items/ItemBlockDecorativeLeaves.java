// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.arboriculture.ITreeGenome;
import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraft.item.ItemStack;
import forestry.core.items.IColoredItem;
import forestry.arboriculture.blocks.BlockDecorativeLeaves;
import forestry.core.items.ItemBlockForestry;

public class ItemBlockDecorativeLeaves extends ItemBlockForestry<BlockDecorativeLeaves> implements IColoredItem
{
    public ItemBlockDecorativeLeaves(final BlockDecorativeLeaves block) {
        super(block);
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        final int meta = itemStack.func_77960_j();
        final BlockDecorativeLeaves block = this.func_179223_d();
        final TreeDefinition treeDefinition = block.getTreeType(meta);
        final String unlocalizedSpeciesName = treeDefinition.getUnlocalizedName();
        return ItemBlockLeaves.getDisplayName(unlocalizedSpeciesName);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getColorFromItemstack(final ItemStack itemStack, final int renderPass) {
        final int meta = itemStack.func_77960_j();
        final BlockDecorativeLeaves block = this.func_179223_d();
        final TreeDefinition treeDefinition = block.getTreeType(meta);
        final ITreeGenome genome = treeDefinition.getGenome();
        if (renderPass == 2) {
            final IFruitProvider fruitProvider = genome.getFruitProvider();
            return fruitProvider.getDecorativeColor();
        }
        return genome.getPrimary().getLeafSpriteProvider().getColor(false);
    }
}
