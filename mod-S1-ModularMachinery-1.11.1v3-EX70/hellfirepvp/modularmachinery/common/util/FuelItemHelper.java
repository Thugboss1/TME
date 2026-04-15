// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import com.google.common.collect.Lists;
import net.minecraft.creativetab.CreativeTabs;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.tileentity.TileEntityFurnace;
import java.util.LinkedList;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;

public class FuelItemHelper
{
    private static List<ItemStack> knownFuelStacks;
    
    public static void initialize() {
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final Item i : ForgeRegistries.ITEMS) {
            final CreativeTabs tab = i.func_77640_w();
            if (tab != null) {
                i.func_150895_a(tab, (NonNullList)stacks);
            }
        }
        final List<ItemStack> out = new LinkedList<ItemStack>();
        for (final ItemStack stack : stacks) {
            try {
                final int burn = TileEntityFurnace.func_145952_a(stack);
                if (burn <= 0) {
                    continue;
                }
                out.add(stack);
            }
            catch (final Exception ex) {}
        }
        FuelItemHelper.knownFuelStacks = (List<ItemStack>)ImmutableList.copyOf((Collection)out);
    }
    
    public static List<ItemStack> getFuelItems() {
        if (FuelItemHelper.knownFuelStacks == null) {
            return Lists.newArrayList();
        }
        return FuelItemHelper.knownFuelStacks;
    }
    
    static {
        FuelItemHelper.knownFuelStacks = null;
    }
}
