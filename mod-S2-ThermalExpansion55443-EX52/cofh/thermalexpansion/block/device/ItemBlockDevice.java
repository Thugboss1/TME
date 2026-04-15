// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.helpers.EnergyHelper;
import cofh.core.util.helpers.RedstoneControlHelper;
import cofh.api.tileentity.IRedstoneControl;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.ReconfigurableHelper;
import net.minecraft.item.ItemStack;
import cofh.core.block.BlockCore;
import cofh.thermalexpansion.block.ItemBlockTEBase;

public class ItemBlockDevice extends ItemBlockTEBase
{
    public ItemBlockDevice(final BlockCore block) {
        super(block);
    }
    
    @Override
    public ItemStack setDefaultTag(final ItemStack stack, final int level) {
        ReconfigurableHelper.setFacing(stack, 3);
        ReconfigurableHelper.setSideCache(stack, TileDeviceBase.SIDE_CONFIGS[ItemHelper.getItemDamage(stack)].defaultSides);
        RedstoneControlHelper.setControl(stack, IRedstoneControl.ControlMode.DISABLED);
        EnergyHelper.setDefaultEnergyTag(stack, 0);
        return stack;
    }
    
    @Override
    public String func_77653_i(final ItemStack stack) {
        return StringHelper.localize(this.func_77667_c(stack));
    }
    
    public String func_77667_c(final ItemStack stack) {
        return "tile.thermalexpansion.device." + BlockDevice.Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l() + ".name";
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        SecurityHelper.addOwnerInformation(stack, (List)tooltip);
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        SecurityHelper.addAccessInformation(stack, (List)tooltip);
        final String name = BlockDevice.Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l();
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.device." + name));
        RedstoneControlHelper.addRSControlInformation(stack, (List)tooltip);
    }
}
