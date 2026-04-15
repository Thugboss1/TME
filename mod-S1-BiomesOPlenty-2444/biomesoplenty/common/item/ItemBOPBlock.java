// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableSet;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockStateUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import biomesoplenty.common.block.IBOPBlock;
import net.minecraft.item.ItemBlock;

public class ItemBOPBlock extends ItemBlock
{
    public IBOPBlock bopBlock;
    
    public ItemBOPBlock(final Block block) {
        super(block);
        if (block instanceof IBOPBlock) {
            this.bopBlock = (IBOPBlock)block;
            this.func_77627_a(true);
            return;
        }
        throw new IllegalArgumentException("ItemBOPBlock must be created with a block implementing IBOPBlock");
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            final ImmutableSet<IBlockState> presets = BlockStateUtils.getBlockPresets(this.field_150939_a);
            if (presets.isEmpty()) {
                subItems.add((Object)new ItemStack(this.field_150939_a, 1, 0));
            }
            else {
                for (final IBlockState state : presets) {
                    subItems.add((Object)new ItemStack(this.field_150939_a, 1, this.field_150939_a.func_176201_c(state)));
                }
            }
        }
    }
    
    public int func_77647_b(final int metadata) {
        return metadata;
    }
    
    public String func_77667_c(final ItemStack stack) {
        final ImmutableSet<IBlockState> presets = BlockStateUtils.getBlockPresets(this.field_150939_a);
        if (presets.isEmpty()) {
            return super.func_77658_a();
        }
        final int meta = stack.func_77960_j();
        final IBlockState oldState = this.field_150939_a.func_176203_a(meta);
        final IBlockState newState = BlockStateUtils.getPresetState(oldState);
        return super.func_77658_a() + "." + this.bopBlock.getStateName(newState);
    }
}
