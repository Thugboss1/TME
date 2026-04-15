// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.block;

import ic2.core.init.Localization;
import net.minecraft.block.properties.IProperty;
import ic2.core.block.Ic2Leaves;
import net.minecraft.item.ItemStack;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.Block;
import net.minecraft.item.ItemLeaves;

public class ItemIc2Leaves extends ItemLeaves
{
    public ItemIc2Leaves(final Block block) {
        super((BlockLeaves)block);
        this.func_77627_a(false);
    }
    
    public String func_77658_a() {
        return "ic2." + super.func_77658_a().substring(5);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.func_77658_a() + "." + ((Ic2Leaves.LeavesType)this.field_150939_a.func_176203_a(stack.func_77960_j()).func_177229_b((IProperty)Ic2Leaves.typeProperty)).func_176610_l();
    }
    
    public String func_77653_i(final ItemStack stack) {
        return Localization.translate(this.func_77667_c(stack));
    }
}
