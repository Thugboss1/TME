// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory;

import net.minecraft.item.ItemSeeds;
import net.minecraft.init.Items;
import net.minecraft.item.ItemFood;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public enum StandardStackFilters implements Predicate<ItemStack>
{
    ALL {
        @Override
        public boolean test(final ItemStack stack) {
            return true;
        }
    }, 
    FUEL {
        @Override
        public boolean test(final ItemStack stack) {
            return TileEntityFurnace.func_145952_a(stack) > 0;
        }
    }, 
    FEED {
        @Override
        public boolean test(final ItemStack stack) {
            return stack.func_77973_b() instanceof ItemFood || stack.func_77973_b() == Items.field_151015_O || stack.func_77973_b() instanceof ItemSeeds;
        }
    };
}
