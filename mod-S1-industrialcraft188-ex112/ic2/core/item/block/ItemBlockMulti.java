// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.block;

import net.minecraft.block.properties.IProperty;
import ic2.core.block.BlockMultiID;
import ic2.core.block.state.IIdProvider;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class ItemBlockMulti extends ItemBlockIC2
{
    public ItemBlockMulti(final Block block) {
        super(block);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    @Override
    public String func_77667_c(final ItemStack stack) {
        final String name = ((IIdProvider)this.field_150939_a.func_176203_a(stack.func_77960_j()).func_177229_b((IProperty)((BlockMultiID)this.field_150939_a).getTypeProperty())).getName();
        return super.func_77667_c(stack) + "." + name;
    }
}
