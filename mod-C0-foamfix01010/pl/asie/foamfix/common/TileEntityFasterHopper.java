// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.common;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityHopper;

public class TileEntityFasterHopper extends TileEntityHopper
{
    private boolean empty;
    private boolean full;
    private boolean dirtyEmpty;
    private boolean dirtyFull;
    
    public void func_145829_t() {
        super.func_145829_t();
        this.dirtyEmpty = true;
        this.dirtyFull = true;
    }
    
    public void updateFlagEmpty() {
        this.empty = true;
        for (final ItemStack stack : this.func_190576_q()) {
            if (!stack.func_190926_b()) {
                this.empty = false;
            }
        }
    }
    
    public void updateFlagFull() {
        this.full = true;
        for (final ItemStack stack : this.func_190576_q()) {
            if (stack.func_190926_b() || stack.func_190916_E() < stack.func_77976_d()) {
                this.full = false;
            }
        }
    }
    
    public ItemStack func_70304_b(final int index) {
        final ItemStack stack = super.func_70304_b(index);
        if (!stack.func_190926_b()) {
            this.dirtyEmpty = true;
            this.full = false;
        }
        return stack;
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack stack = super.func_70298_a(index, count);
        if (!stack.func_190926_b()) {
            this.dirtyEmpty = true;
            this.full = false;
        }
        return stack;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        super.func_70299_a(index, stack);
        this.dirtyEmpty = true;
        this.dirtyFull = true;
    }
    
    protected boolean func_152104_k() {
        if (this.dirtyEmpty) {
            this.updateFlagEmpty();
            this.dirtyEmpty = false;
        }
        return this.empty;
    }
    
    protected boolean func_152105_l() {
        if (this.dirtyFull) {
            this.updateFlagFull();
            this.dirtyFull = false;
        }
        return this.full;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c();
    }
}
