// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.ITickable;

public class TileOpenCrate extends TileSimpleInventory implements ITickable
{
    public boolean shouldRefresh(final World world, final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c() || (oldState.func_177230_c() != ModBlocks.openCrate || newState.func_177230_c() != ModBlocks.openCrate) || oldState.func_177229_b((IProperty)BotaniaStateProps.CRATE_VARIANT) != newState.func_177229_b((IProperty)BotaniaStateProps.CRATE_VARIANT);
    }
    
    @Override
    public int getSizeInventory() {
        return 1;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        boolean redstone = false;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            final int redstoneSide = this.field_145850_b.func_175651_c(this.field_174879_c.func_177972_a(dir), dir);
            if (redstoneSide > 0) {
                redstone = true;
                break;
            }
        }
        if (this.canEject()) {
            final ItemStack stack = this.itemHandler.getStackInSlot(0);
            if (!stack.func_190926_b()) {
                this.eject(stack, redstone);
            }
        }
    }
    
    public boolean canEject() {
        final IBlockState stateBelow = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b());
        final Block blockBelow = stateBelow.func_177230_c();
        return blockBelow.isAir(stateBelow, (IBlockAccess)this.field_145850_b, this.field_174879_c.func_177977_b()) || stateBelow.func_185890_d((IBlockAccess)this.field_145850_b, this.field_174879_c.func_177977_b()) == null;
    }
    
    public void eject(final ItemStack stack, final boolean redstone) {
        final EntityItem item = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() - 0.5, this.field_174879_c.func_177952_p() + 0.5, stack);
        item.field_70159_w = 0.0;
        item.field_70181_x = 0.0;
        item.field_70179_y = 0.0;
        if (redstone) {
            item.field_70292_b = -200;
        }
        this.itemHandler.setStackInSlot(0, ItemStack.field_190927_a);
        this.field_145850_b.func_72838_d((Entity)item);
    }
    
    public boolean onWanded(final World world, final EntityPlayer player, final ItemStack stack) {
        return false;
    }
    
    public int getSignal() {
        return 0;
    }
}
