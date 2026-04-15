// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.math.BlockPos;
import com.buuz135.industrial.utils.BlockUtils;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class WaterResourcesCollectorTile extends WorkingAreaElectricMachine
{
    private ItemStackHandler outFish;
    
    public WaterResourcesCollectorTile() {
        super(WaterResourcesCollectorTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.outFish = new ItemStackHandler(18) {
            protected void onContentsChanged(final int slot) {
                WaterResourcesCollectorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outFish, EnumDyeColor.GREEN, "Fish output", 54, 25, 6, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outFish, "outFish");
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        if (this.field_145850_b.field_73012_v.nextBoolean() && this.field_145850_b.field_73012_v.nextBoolean()) {
            return 1.0f;
        }
        final List<BlockPos> blockPos = BlockUtils.getBlockPosInAABB(this.getWorkingArea());
        boolean allWaterSources = true;
        for (final BlockPos pos : blockPos) {
            final IBlockState state = this.field_145850_b.func_180495_p(pos);
            if (!state.func_177230_c().equals(FluidRegistry.WATER.getBlock()) || state.func_177230_c().func_176201_c(state) != 0) {
                allWaterSources = false;
            }
        }
        if (allWaterSources) {
            final LootContext.Builder lootcontext = new LootContext.Builder((WorldServer)this.field_145850_b);
            final List<ItemStack> items = this.field_145850_b.func_184146_ak().func_186521_a(LootTableList.field_186387_al).func_186462_a(this.field_145850_b.field_73012_v, lootcontext.func_186471_a());
            for (final ItemStack stack : items) {
                ItemHandlerHelper.insertItem((IItemHandler)this.outFish, stack.func_77946_l(), false);
            }
            return 1.0f;
        }
        return 0.0f;
    }
    
    @Override
    public AxisAlignedBB getWorkingArea() {
        return super.getWorkingArea().func_72317_d(0.0, -2.0, 0.0);
    }
}
