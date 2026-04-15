// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.world;

import com.buuz135.industrial.item.addon.FortuneAddonItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import java.util.Iterator;
import java.util.List;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityShulkerBox;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.world.IWorldNameable;
import net.minecraft.util.math.BlockPos;
import com.buuz135.industrial.utils.BlockUtils;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.api.IAcceptsFortuneAddon;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class BlockDestroyerTile extends WorkingAreaElectricMachine implements IAcceptsFortuneAddon
{
    private ItemStackHandler outItems;
    
    public BlockDestroyerTile() {
        super(BlockDestroyerTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.outItems = new ItemStackHandler(18) {
            protected void onContentsChanged(final int slot) {
                BlockDestroyerTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outItems, EnumDyeColor.ORANGE, "Output items", 54, 25, 6, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outItems, "block_destroyer_out");
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final List<BlockPos> blockPosList = BlockUtils.getBlockPosInAABB(this.getWorkingArea());
        for (final BlockPos pos : blockPosList) {
            if (this.field_145850_b.func_175623_d(pos)) {
                continue;
            }
            if (!BlockUtils.canBlockBeBroken(this.field_145850_b, pos)) {
                continue;
            }
            final Block block = this.field_145850_b.func_180495_p(pos).func_177230_c();
            final TileEntity tile = this.field_145850_b.func_175625_s(pos);
            if (block.func_176195_g(this.field_145850_b.func_180495_p(pos), this.field_145850_b, pos) < 0.0f) {
                continue;
            }
            final List<ItemStack> drops = BlockUtils.getBlockDrops(this.field_145850_b, pos, this.getFortuneLevel());
            boolean canInsert = true;
            for (final ItemStack stack : drops) {
                if (tile instanceof IWorldNameable && ((IWorldNameable)tile).func_145818_k_()) {
                    stack.func_151001_c(((IWorldNameable)tile).func_70005_c_());
                }
                if (!ItemHandlerHelper.insertItem((IItemHandler)this.outItems, stack, true).func_190926_b()) {
                    canInsert = false;
                    break;
                }
            }
            if (canInsert) {
                for (final ItemStack stack : drops) {
                    ItemHandlerHelper.insertItem((IItemHandler)this.outItems, stack, false);
                }
                if (tile instanceof TileEntityShulkerBox) {
                    InventoryHelper.func_180175_a(this.field_145850_b, pos, (IInventory)tile);
                    ((TileEntityShulkerBox)tile).func_174888_l();
                }
                this.field_145850_b.func_175698_g(pos);
                return 1.0f;
            }
        }
        return 0.0f;
    }
    
    @Override
    public int getFortuneLevel() {
        return this.hasAddon((Class)FortuneAddonItem.class) ? ((FortuneAddonItem)this.getAddon((Class)FortuneAddonItem.class)).getLevel(this.getAddonStack((Class)FortuneAddonItem.class)) : 0;
    }
}
