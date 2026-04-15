// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.world;

import net.minecraftforge.common.util.FakePlayer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.util.math.BlockPos;
import com.buuz135.industrial.utils.BlockUtils;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class BlockPlacerTile extends WorkingAreaElectricMachine
{
    private ItemStackHandler inItems;
    
    public BlockPlacerTile() {
        super(BlockPlacerTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.inItems = new ItemStackHandler(18) {
            protected void onContentsChanged(final int slot) {
                BlockPlacerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.inItems, EnumDyeColor.BLUE, "Input items", 54, 25, 6, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return true;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.inItems, "block_destroyer_out");
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final List<BlockPos> blockPosList = BlockUtils.getBlockPosInAABB(this.getWorkingArea());
        for (final BlockPos pos : blockPosList) {
            if (this.field_145850_b.func_175623_d(pos)) {
                final ItemStack stack = this.getFirstStackHasBlock();
                if (stack.func_190926_b()) {
                    return 0.0f;
                }
                if (this.field_145850_b.func_175623_d(pos)) {
                    final FakePlayer player = IndustrialForegoing.getFakePlayer(this.field_145850_b);
                    player.func_184611_a(EnumHand.MAIN_HAND, stack);
                    final EnumActionResult result = ForgeHooks.onPlaceItemIntoWorld(stack, (EntityPlayer)player, this.field_145850_b, pos, EnumFacing.UP, 0.0f, 0.0f, 0.0f, EnumHand.MAIN_HAND);
                    return (result == EnumActionResult.SUCCESS) ? 1.0f : 0.0f;
                }
                continue;
            }
        }
        return 0.0f;
    }
    
    private ItemStack getFirstStackHasBlock() {
        for (int i = 0; i < this.inItems.getSlots(); ++i) {
            if (!this.inItems.getStackInSlot(i).func_190926_b()) {
                return this.inItems.getStackInSlot(i);
            }
        }
        return ItemStack.field_190927_a;
    }
}
