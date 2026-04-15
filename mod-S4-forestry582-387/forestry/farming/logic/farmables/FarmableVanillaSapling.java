// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;

public class FarmableVanillaSapling extends FarmableSapling
{
    public FarmableVanillaSapling() {
        super(new ItemStack(Blocks.field_150345_g), new ItemStack[] { new ItemStack(Items.field_151034_e), new ItemStack(FarmableCocoa.COCOA_SEED, 1, 3) });
    }
}
