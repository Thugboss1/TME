// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.items;

import java.util.Collection;
import slimeknights.mantle.util.LocUtils;
import slimeknights.tconstruct.library.Util;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.inventory.EntityEquipmentSlot;

public class AccessoryBase extends ItemBase
{
    private final EntityEquipmentSlot slot;
    
    public AccessoryBase(final EntityEquipmentSlot slotIn) {
        this.slot = slotIn;
        this.func_77637_a((CreativeTabs)TinkerRegistry.tabGadgets);
        this.func_77625_d(1);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.addAll(LocUtils.getTooltips(Util.translate(String.format("accessory.%s.tooltip", this.slot.func_188450_d()), new Object[0])));
    }
}
