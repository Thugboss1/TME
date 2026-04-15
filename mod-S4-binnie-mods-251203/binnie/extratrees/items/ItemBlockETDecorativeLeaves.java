// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.arboriculture.ITreeGenome;
import forestry.arboriculture.ModuleArboriculture;
import binnie.extratrees.genetics.ETTreeDefinition;
import forestry.arboriculture.items.ItemBlockLeaves;
import binnie.core.util.I18N;
import binnie.core.ModId;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import forestry.core.items.IColoredItem;
import binnie.extratrees.blocks.BlockETDecorativeLeaves;
import forestry.core.items.ItemBlockForestry;

public class ItemBlockETDecorativeLeaves extends ItemBlockForestry<BlockETDecorativeLeaves> implements IColoredItem
{
    public ItemBlockETDecorativeLeaves(final BlockETDecorativeLeaves block) {
        super((Block)block);
    }
    
    public String func_77653_i(final ItemStack itemStack) {
        final int meta = itemStack.func_77960_j();
        final BlockETDecorativeLeaves block = (BlockETDecorativeLeaves)this.func_179223_d();
        final ETTreeDefinition treeDefinition = block.getTreeType(meta);
        if (treeDefinition == null || treeDefinition.getGenome() == null) {
            return I18N.localise(ModId.EXTRA_TREES, "grammar.leaves.type", new Object[0]);
        }
        final String unlocalizedSpeciesName = treeDefinition.getGenome().getPrimary().getUnlocalizedName();
        return ItemBlockLeaves.getDisplayName(unlocalizedSpeciesName);
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack itemStack, final int renderPass) {
        final int meta = itemStack.func_77960_j();
        final BlockETDecorativeLeaves block = (BlockETDecorativeLeaves)this.func_179223_d();
        final ETTreeDefinition treeDefinition = block.getTreeType(meta);
        if (treeDefinition == null) {
            return ModuleArboriculture.proxy.getFoliageColorBasic();
        }
        final ITreeGenome genome = treeDefinition.getGenome();
        if (renderPass == 0) {
            return genome.getPrimary().getLeafSpriteProvider().getColor(false);
        }
        final IFruitProvider fruitProvider = genome.getFruitProvider();
        return fruitProvider.getDecorativeColor();
    }
}
