// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.block;

import ic2.core.block.BlockBase;
import net.minecraft.item.EnumRarity;
import net.minecraft.block.material.Material;
import ic2.core.block.BlockScaffold;
import ic2.core.ref.BlockName;
import net.minecraft.block.state.IBlockState;
import ic2.core.init.Localization;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.function.Function;
import net.minecraft.item.ItemBlock;

public class ItemBlockIC2 extends ItemBlock
{
    public static Function<Block, Item> supplier;
    
    public ItemBlockIC2(final Block block) {
        super(block);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.func_77658_a();
    }
    
    public String func_77653_i(final ItemStack stack) {
        return Localization.translate(this.func_77667_c(stack));
    }
    
    public boolean canHarvestBlock(final IBlockState block, final ItemStack stack) {
        return block.func_177230_c() == BlockName.scaffold.getInstance();
    }
    
    public int getItemBurnTime(final ItemStack stack) {
        if (this.field_150939_a == BlockName.scaffold.getInstance()) {
            final BlockScaffold scaffold = (BlockScaffold)this.field_150939_a;
            final IBlockState state = scaffold.getState(scaffold.getVariant(stack));
            return (state.func_185904_a() == Material.field_151575_d) ? 300 : 0;
        }
        return -1;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        if (this.field_150939_a instanceof BlockBase) {
            return ((BlockBase)this.field_150939_a).getRarity(stack);
        }
        return super.func_77613_e(stack);
    }
    
    static {
        ItemBlockIC2.supplier = (Function<Block, Item>)ItemBlockIC2::new;
    }
}
