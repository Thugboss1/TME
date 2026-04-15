// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.ItemStack;

public class ItemMaterial extends ItemIEBase
{
    public ItemMaterial() {
        super("material", 64, new String[] { "stick_treated", "stick_iron", "stick_steel", "stick_aluminum", "hemp_fiber", "hemp_fabric", "coal_coke", "slag", "component_iron", "component_steel", "waterwheel_segment", "windmill_blade", "windmill_sail", "wooden_grip", "gunpart_barrel", "gunpart_drum", "gunpart_hammer", "dust_coke", "dust_hop_graphite", "ingot_hop_graphite", "wire_copper", "wire_electrum", "wire_aluminum", "wire_steel", "dust_saltpeter", "dust_sulfur", "electron_tube", "circuit_board" });
    }
    
    public String func_77653_i(final ItemStack stack) {
        final String name = super.func_77653_i(stack);
        if (ItemNBTHelper.hasKey(stack, "perks")) {
            return ItemRevolver.RevolverPerk.getFormattedName(name, ItemNBTHelper.getTagCompound(stack, "perks"));
        }
        return name;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List<String> list, final ITooltipFlag flag) {
        if (stack.func_77960_j() >= 14 && stack.func_77960_j() <= 16 && ItemNBTHelper.hasKey(stack, "perks")) {
            final NBTTagCompound perks = ItemNBTHelper.getTagCompound(stack, "perks");
            for (final String key : perks.func_150296_c()) {
                final ItemRevolver.RevolverPerk perk = ItemRevolver.RevolverPerk.get(key);
                if (perk != null) {
                    list.add(" " + perk.getDisplayString(perks.func_74769_h(key)));
                }
            }
        }
    }
}
