// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared.item;

import net.minecraft.item.Item;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.TinkerIntegration;
import slimeknights.tconstruct.shared.TinkerFluids;
import slimeknights.tconstruct.shared.TinkerCommons;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.mantle.item.ItemMetaDynamic;

public class ItemMetaDynamicTinkers extends ItemMetaDynamic
{
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i <= this.availabilityMask.length; ++i) {
                if (this.isValid(i)) {
                    if ((this != TinkerCommons.ingots && this != TinkerCommons.nuggets) || TinkerIntegration.isIntegrated(TinkerFluids.alubrass) || i != 5) {
                        subItems.add((Object)new ItemStack((Item)this, 1, i));
                    }
                }
            }
        }
    }
}
