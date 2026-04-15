// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.dynamo;

import cofh.thermalexpansion.init.TEProps;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.StringHelper;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.core.util.helpers.EnergyHelper;
import cofh.core.util.helpers.RedstoneControlHelper;
import cofh.api.tileentity.IRedstoneControl;
import cofh.core.util.helpers.ReconfigurableHelper;
import net.minecraft.item.ItemStack;
import cofh.core.block.BlockCore;
import cofh.thermalexpansion.block.ItemBlockTEBase;

public class ItemBlockDynamo extends ItemBlockTEBase
{
    public ItemBlockDynamo(final BlockCore block) {
        super(block);
    }
    
    @Override
    public ItemStack setDefaultTag(final ItemStack stack, final int level) {
        ReconfigurableHelper.setFacing(stack, 1);
        RedstoneControlHelper.setControl(stack, IRedstoneControl.ControlMode.DISABLED);
        EnergyHelper.setDefaultEnergyTag(stack, 0);
        stack.func_77978_p().func_74774_a("Level", (byte)level);
        return stack;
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
        tooltip.add(StringHelper.localize("info.thermalexpansion.dynamo.0"));
        final String name = BlockDynamo.Type.values()[ItemHelper.getItemDamage(stack)].func_176610_l();
        tooltip.add(StringHelper.getInfoText("info.thermalexpansion.dynamo." + name));
        if (this.getLevel(stack) >= TEProps.levelRedstoneControl) {
            RedstoneControlHelper.addRSControlInformation(stack, (List)tooltip);
        }
    }
}
