// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.light;

import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import cofh.core.block.BlockCore;
import cofh.thermalexpansion.block.ItemBlockTEBase;

public class ItemBlockLight extends ItemBlockTEBase
{
    public ItemBlockLight(final BlockCore block) {
        super(block);
    }
    
    @Override
    public ItemStack setDefaultTag(final ItemStack stack, final int level) {
        if (stack.func_77978_p() == null) {
            stack.func_77982_d(new NBTTagCompound());
        }
        stack.func_77978_p().func_74768_a("Color", -1);
        stack.func_77978_p().func_74774_a("Mode", (byte)0);
        return stack;
    }
    
    @Override
    public String func_77653_i(final ItemStack stack) {
        return StringHelper.localize(this.func_77667_c(stack));
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.light.0"));
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.light.1"));
    }
}
