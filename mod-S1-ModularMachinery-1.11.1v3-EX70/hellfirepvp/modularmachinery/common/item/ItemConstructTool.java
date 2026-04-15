// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.item;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import hellfirepvp.modularmachinery.common.selection.PlayerStructureSelectionHelper;
import net.minecraft.block.properties.IProperty;
import hellfirepvp.modularmachinery.common.block.BlockController;
import hellfirepvp.modularmachinery.common.lib.BlocksMM;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import hellfirepvp.modularmachinery.common.CommonProxy;
import net.minecraft.item.Item;

public class ItemConstructTool extends Item
{
    public ItemConstructTool() {
        this.func_77625_d(1);
        this.func_77637_a(CommonProxy.creativeTabModularMachinery);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(I18n.func_135052_a("tooltip.constructtool.creative", new Object[0]));
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K && player.func_184812_l_() && worldIn.func_73046_m().func_184103_al().func_152596_g(player.func_146103_bH())) {
            final IBlockState clicked = worldIn.func_180495_p(pos);
            final Block block = clicked.func_177230_c();
            if (block.equals(BlocksMM.blockController)) {
                PlayerStructureSelectionHelper.finalizeSelection((EnumFacing)clicked.func_177229_b((IProperty)BlockController.FACING), worldIn, pos, player);
                PlayerStructureSelectionHelper.purgeSelection(player);
                PlayerStructureSelectionHelper.sendSelection(player);
            }
            else {
                PlayerStructureSelectionHelper.toggleInSelection(player, pos);
                PlayerStructureSelectionHelper.sendSelection(player);
            }
        }
        return EnumActionResult.SUCCESS;
    }
}
