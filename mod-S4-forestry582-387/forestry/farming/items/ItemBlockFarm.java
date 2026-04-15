// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.items;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.utils.ItemTooltipUtil;
import net.minecraft.util.text.TextFormatting;
import forestry.farming.models.EnumFarmBlockTexture;
import forestry.core.utils.Translator;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockFarm extends ItemBlock
{
    public ItemBlockFarm(final Block block) {
        super(block);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (GuiScreen.func_146272_n()) {
            tooltip.add(Translator.translateToLocal("tile.for.ffarm.tooltip"));
            if (stack.func_77978_p() == null) {
                return;
            }
            final EnumFarmBlockTexture texture = EnumFarmBlockTexture.getFromCompound(stack.func_77978_p());
            tooltip.add(Translator.translateToLocal("tile.for.ffarm.material.tooltip") + texture.getFormatting() + TextFormatting.ITALIC + " " + texture.getName());
        }
        else {
            ItemTooltipUtil.addShiftInformation(stack, world, tooltip, flag);
        }
    }
    
    public String func_77667_c(final ItemStack itemstack) {
        return super.func_77667_c(itemstack) + "." + itemstack.func_77952_i();
    }
}
