// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.items;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import forestry.arboriculture.ModuleArboriculture;
import forestry.arboriculture.tiles.TileLeaves;
import forestry.core.utils.Translator;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import forestry.core.items.IColoredItem;
import forestry.arboriculture.blocks.BlockAbstractLeaves;
import forestry.core.items.ItemBlockForestry;

public class ItemBlockLeaves extends ItemBlockForestry<BlockAbstractLeaves> implements IColoredItem
{
    public ItemBlockLeaves(final BlockAbstractLeaves block) {
        super((Block)block);
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        if (itemstack.func_77978_p() == null) {
            return Translator.translateToLocal("trees.grammar.leaves.type");
        }
        final TileLeaves tileLeaves = new TileLeaves();
        tileLeaves.func_145839_a(itemstack.func_77978_p());
        final String unlocalizedName = tileLeaves.getUnlocalizedName();
        return getDisplayName(unlocalizedName);
    }
    
    public static String getDisplayName(final String unlocalizedSpeciesName) {
        final String customTreeKey = "for.trees.custom.leaves." + unlocalizedSpeciesName.replace("for.trees.species.", "");
        if (Translator.canTranslateToLocal(customTreeKey)) {
            return Translator.translateToLocal(customTreeKey);
        }
        final String grammar = Translator.translateToLocal("for.trees.grammar.leaves");
        final String localizedName = Translator.translateToLocal(unlocalizedSpeciesName);
        final String leaves = Translator.translateToLocal("for.trees.grammar.leaves.type");
        return grammar.replaceAll("%SPECIES", localizedName).replaceAll("%TYPE", leaves);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public int getColorFromItemstack(final ItemStack itemStack, final int renderPass) {
        if (itemStack.func_77978_p() == null) {
            return ModuleArboriculture.proxy.getFoliageColorBasic();
        }
        final TileLeaves tileLeaves = new TileLeaves();
        tileLeaves.func_145839_a(itemStack.func_77978_p());
        if (renderPass == 2) {
            return tileLeaves.getFruitColour();
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        return tileLeaves.getFoliageColour(player);
    }
    
    @Override
    public boolean placeBlockAt(final ItemStack itemStack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState newState) {
        return false;
    }
}
