// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Iterator;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraftforge.items.ItemHandlerHelper;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.CustomElectricMachine;

public class OreProcessorTile extends CustomElectricMachine
{
    private ItemStackHandler input;
    private IFluidTank tank;
    private ItemStackHandler output;
    
    public OreProcessorTile() {
        super(OreProcessorTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.input = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                OreProcessorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.input, EnumDyeColor.BLUE, "Ores input", 48, 25, 1, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                if (ItemStackUtils.isOre(stack) && Block.func_149634_a(stack.func_77973_b()) != Blocks.field_150350_a) {
                    final Block block = Block.func_149634_a(stack.func_77973_b());
                    final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                    block.getDrops((NonNullList)stacks, (IBlockAccess)OreProcessorTile.this.field_145850_b, OreProcessorTile.this.field_174879_c, block.func_176203_a(stack.func_77960_j()), 0);
                    if (stacks.size() > 0 && !((ItemStack)stacks.get(0)).func_77969_a(stack)) {
                        return true;
                    }
                }
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.input, "input");
        this.tank = this.addFluidTank((Fluid)FluidsRegistry.ESSENCE, 8000, EnumDyeColor.GREEN, "Essence tank", new BoundingRectangle(70, 25, 18, 54));
        this.output = new ItemStackHandler(9) {
            protected void onContentsChanged(final int slot) {
                OreProcessorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.output, EnumDyeColor.ORANGE, "Processed ores output", 110, 25, 3, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.output, "outout");
    }
    
    private ItemStack getFirstStack() {
        for (int i = 0; i < this.input.getSlots(); ++i) {
            if (!this.input.getStackInSlot(i).func_190926_b()) {
                return this.input.getStackInSlot(i);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    protected float performWork() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final ItemStack stack = this.getFirstStack();
        if (stack.func_190926_b()) {
            return 0.0f;
        }
        final Block block = Block.func_149634_a(stack.func_77973_b());
        final int fortune = this.getFortuneLevel();
        final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        block.getDrops((NonNullList)stacks, (IBlockAccess)this.field_145850_b, this.field_174879_c, block.func_176203_a(stack.func_77960_j()), fortune);
        boolean canInsert = true;
        for (final ItemStack temp : stacks) {
            if (!ItemHandlerHelper.insertItem((IItemHandler)this.output, temp, true).func_190926_b()) {
                canInsert = false;
                break;
            }
        }
        if (canInsert) {
            for (final ItemStack temp : stacks) {
                ItemHandlerHelper.insertItem((IItemHandler)this.output, temp, false);
            }
            this.tank.drain(fortune * BlockRegistry.oreProcessorBlock.getEssenceFortune(), true);
            stack.func_190920_e(stack.func_190916_E() - 1);
            return 1.0f;
        }
        return 0.0f;
    }
    
    private int getFortuneLevel() {
        for (int i = 3; i > 0; --i) {
            if (i * BlockRegistry.oreProcessorBlock.getEssenceFortune() <= this.tank.getFluidAmount()) {
                return i;
            }
        }
        return 0;
    }
}
