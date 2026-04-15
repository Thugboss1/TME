// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.mob;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.ndrei.teslacorelib.inventory.ColoredItemHandler;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class WitherBuilderTile extends WorkingAreaElectricMachine
{
    private ItemStackHandler top;
    private ItemStackHandler middle;
    private ItemStackHandler bottom;
    
    public WitherBuilderTile() {
        super(WitherBuilderTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        final int left = 75;
        this.top = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                WitherBuilderTile.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.top, EnumDyeColor.BLACK, "wither_skulls", new BoundingRectangle(left, 25, 54, 18)) {
            public boolean canInsertItem(final int slot, @NotNull final ItemStack stack) {
                return stack.func_77969_a(new ItemStack(Items.field_151144_bL, 1, 1));
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.top, "wither_skulls");
        this.middle = new ItemStackHandler(3) {
            protected void onContentsChanged(final int slot) {
                WitherBuilderTile.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.middle, EnumDyeColor.BROWN, "soulsand", new BoundingRectangle(left, 43, 54, 18)) {
            public boolean canInsertItem(final int slot, @NotNull final ItemStack stack) {
                return stack.func_77969_a(new ItemStack(Blocks.field_150425_aM));
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.middle, "soulsand_middle");
        this.bottom = new ItemStackHandler(1) {
            protected void onContentsChanged(final int slot) {
                WitherBuilderTile.this.func_70296_d();
            }
            
            public int getSlotLimit(final int slot) {
                return 1;
            }
        };
        this.addInventory((IItemHandler)new ColoredItemHandler(this.bottom, EnumDyeColor.BROWN, "soulsand", new BoundingRectangle(left + 18, 61, 18, 18)) {
            public boolean canInsertItem(final int slot, @NotNull final ItemStack stack) {
                return stack.func_77969_a(new ItemStack(Blocks.field_150425_aM));
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.middle, "soulsand_bottom");
    }
    
    @Override
    public float work() {
        final BlockPos pos = this.field_174879_c.func_177982_a(0, 2, 0);
        float power = 0.0f;
        if (this.field_145850_b.func_180495_p(pos).func_177230_c().equals(Blocks.field_150350_a) && !this.getDefaultOrFind(0, this.bottom, new ItemStack(Blocks.field_150425_aM)).func_190926_b()) {
            this.field_145850_b.func_175656_a(pos, Blocks.field_150425_aM.func_176223_P());
            this.getDefaultOrFind(0, this.bottom, new ItemStack(Blocks.field_150425_aM)).func_190918_g(1);
            power += 0.14285715f;
        }
        if (this.field_145850_b.func_180495_p(pos).func_177230_c().equals(Blocks.field_150425_aM)) {
            for (int i = 0; i < 3; ++i) {
                final BlockPos temp = pos.func_177982_a(i - 1, 1, 0);
                if (this.field_145850_b.func_180495_p(temp).func_177230_c().equals(Blocks.field_150350_a) && !this.getDefaultOrFind(i, this.middle, new ItemStack(Blocks.field_150425_aM)).func_190926_b()) {
                    this.field_145850_b.func_175656_a(temp, Blocks.field_150425_aM.func_176223_P());
                    this.getDefaultOrFind(i, this.middle, new ItemStack(Blocks.field_150425_aM)).func_190918_g(1);
                    power += 0.14285715f;
                }
            }
        }
        if (this.field_145850_b.func_180495_p(pos).func_177230_c().equals(Blocks.field_150425_aM)) {
            boolean secondRow = true;
            for (int j = 0; j < 3; ++j) {
                final BlockPos temp2 = pos.func_177982_a(j - 1, 1, 0);
                if (!this.field_145850_b.func_180495_p(temp2).func_177230_c().equals(Blocks.field_150425_aM)) {
                    secondRow = false;
                    break;
                }
            }
            if (secondRow) {
                for (int j = 0; j < 3; ++j) {
                    final BlockPos temp2 = pos.func_177982_a(j - 1, 2, 0);
                    if (this.field_145850_b.func_180495_p(temp2).func_177230_c().equals(Blocks.field_150350_a) && !this.getDefaultOrFind(j, this.top, new ItemStack(Items.field_151144_bL, 1, 1)).func_190926_b() && this.field_145850_b.func_180495_p(temp2.func_177982_a(0, -1, 0)).func_177230_c().equals(Blocks.field_150425_aM)) {
                        final FakePlayer player = IndustrialForegoing.getFakePlayer(this.field_145850_b);
                        final ItemStack stack = this.getDefaultOrFind(j, this.top, new ItemStack(Items.field_151144_bL, 1, 1));
                        player.func_184611_a(EnumHand.MAIN_HAND, stack);
                        final EnumActionResult result = ForgeHooks.onPlaceItemIntoWorld(stack, (EntityPlayer)player, this.field_145850_b, temp2, EnumFacing.UP, 0.0f, 0.0f, 0.0f, EnumHand.MAIN_HAND);
                        if (result == EnumActionResult.SUCCESS) {
                            power += 0.14285715f;
                        }
                    }
                }
            }
        }
        return power;
    }
    
    @Override
    public AxisAlignedBB getWorkingArea() {
        return new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 1)).func_72314_b(1.0, 1.0, 0.0).func_186670_a(new BlockPos(0, 3, 0));
    }
    
    public ItemStack getDefaultOrFind(final int i, final ItemStackHandler handler, final ItemStack filter) {
        if (handler.getStackInSlot(i).func_77969_a(filter)) {
            return handler.getStackInSlot(i);
        }
        for (final ItemStackHandler h : new ItemStackHandler[] { this.top, this.middle, this.bottom }) {
            for (int s = 0; s < h.getSlots(); ++s) {
                if (h.getStackInSlot(s).func_77969_a(filter)) {
                    return h.getStackInSlot(s);
                }
            }
        }
        return ItemStack.field_190927_a;
    }
}
