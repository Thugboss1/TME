// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import javax.annotation.Nonnull;
import codechicken.lib.math.MathHelper;
import net.minecraft.inventory.IInventory;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import com.brandon3055.draconicevolution.DEFeatures;
import javax.annotation.Nullable;
import com.brandon3055.brandonscore.lib.datamanager.ManagedDouble;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

public class ContainerReactor extends ContainerBCBase<TileReactorCore>
{
    public boolean fuelSlots;
    
    public ContainerReactor(final EntityPlayer player, final TileReactorCore tile) {
        super(player, (TileBCBase)tile);
        this.fuelSlots = false;
        this.setSlotState();
    }
    
    public void setSlotState() {
        this.fuelSlots = (((TileReactorCore)this.tile).reactorState.value == TileReactorCore.ReactorState.COLD);
        this.field_75151_b.clear();
        this.field_75153_a.clear();
        if (this.fuelSlots) {
            this.addPlayerSlots(13, 140);
            for (int x = 0; x < 3; ++x) {
                this.func_75146_a((Slot)new SlotReactor((TileReactorCore)this.tile, x, 183 + x * 18, 149));
            }
            for (int x = 0; x < 3; ++x) {
                this.func_75146_a((Slot)new SlotReactor((TileReactorCore)this.tile, 3 + x, 183 + x * 18, 180));
            }
        }
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (((TileReactorCore)this.tile).reactorState.value == TileReactorCore.ReactorState.COLD != this.fuelSlots) {
            this.setSlotState();
        }
    }
    
    @Nullable
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        final int maxFuel = 10383;
        final int installedFuel = (int)(((TileReactorCore)this.tile).reactableFuel.value + ((TileReactorCore)this.tile).convertedFuel.value);
        final int free = maxFuel - installedFuel;
        final Slot slot = this.func_75139_a(slotId);
        if (slot instanceof SlotReactor && clickTypeIn == ClickType.PICKUP) {
            final InventoryPlayer inventory = player.field_71071_by;
            final ItemStack stackInSlot = slot.func_75211_c();
            final ItemStack heldStack = inventory.func_70445_o();
            if (!heldStack.func_190926_b()) {
                final ItemStack copy = heldStack.func_77946_l();
                copy.func_190920_e(1);
                int value;
                if ((value = this.getFuelValue(copy)) > 0) {
                    final int maxInsert = free / value;
                    final int insert = Math.min(Math.min(heldStack.func_190916_E(), maxInsert), (dragType == 1) ? 1 : 64);
                    final ManagedDouble reactableFuel = ((TileReactorCore)this.tile).reactableFuel;
                    reactableFuel.value += insert * value;
                    heldStack.func_190918_g(insert);
                }
                else if ((value = this.getChaosValue(copy)) > 0) {
                    final int maxInsert = free / value;
                    final int insert = Math.min(Math.min(heldStack.func_190916_E(), maxInsert), (dragType == 1) ? 1 : 64);
                    final ManagedDouble convertedFuel = ((TileReactorCore)this.tile).convertedFuel;
                    convertedFuel.value += insert * value;
                    heldStack.func_190918_g(insert);
                }
                if (heldStack.func_190916_E() <= 0) {
                    inventory.func_70437_b(ItemStack.field_190927_a);
                }
            }
            else if (!stackInSlot.func_190926_b()) {
                final ManagedDouble reactableFuel2 = ((TileReactorCore)this.tile).reactableFuel;
                reactableFuel2.value -= this.getFuelValue(stackInSlot);
                final ManagedDouble convertedFuel2 = ((TileReactorCore)this.tile).convertedFuel;
                convertedFuel2.value -= this.getChaosValue(stackInSlot);
                inventory.func_70437_b(stackInSlot);
            }
            return ItemStack.field_190927_a;
        }
        if (slotId <= 35) {
            return super.func_184996_a(slotId, dragType, clickTypeIn, player);
        }
        return ItemStack.field_190927_a;
    }
    
    private int getFuelValue(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() == Item.func_150898_a((Block)DEFeatures.draconicBlock)) {
            return stack.func_190916_E() * 1296;
        }
        if (stack.func_77973_b() == DEFeatures.draconicIngot) {
            return stack.func_190916_E() * 144;
        }
        if (stack.func_77973_b() == DEFeatures.nugget && stack.func_77952_i() == 1) {
            return stack.func_190916_E() * 16;
        }
        return 0;
    }
    
    private int getChaosValue(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() == DEFeatures.chaosShard && stack.func_77952_i() == 1) {
            return stack.func_190916_E() * 1296;
        }
        if (stack.func_77973_b() == DEFeatures.chaosShard && stack.func_77952_i() == 2) {
            return stack.func_190916_E() * 144;
        }
        if (stack.func_77973_b() == DEFeatures.chaosShard && stack.func_77952_i() == 3) {
            return stack.func_190916_E() * 16;
        }
        return 0;
    }
    
    public static class SlotReactor extends Slot
    {
        private final TileReactorCore tile;
        
        public SlotReactor(final TileReactorCore tile, final int index, final int xPosition, final int yPosition) {
            super((IInventory)null, index, xPosition, yPosition);
            this.tile = tile;
        }
        
        public void func_75220_a(final ItemStack before, final ItemStack after) {
            if (!before.func_190926_b() && !after.func_190926_b() && before.func_77973_b() == after.func_77973_b()) {
                final int i = after.func_190916_E() - before.func_190916_E();
                if (i > 0) {
                    this.func_75210_a(before, i);
                }
            }
        }
        
        public boolean func_75214_a(@Nullable final ItemStack stack) {
            return false;
        }
        
        @Nullable
        public ItemStack func_75211_c() {
            final int index = this.getSlotIndex();
            if (index < 3) {
                final int fuel = MathHelper.floor(this.tile.reactableFuel.value);
                final int block = fuel / 1296;
                final int ingot = fuel % 1296 / 144;
                final int nugget = fuel % 1296 % 144 / 16;
                if (index == 0 && block > 0) {
                    return new ItemStack((Block)DEFeatures.draconicBlock, block);
                }
                if (index == 1 && ingot > 0) {
                    return new ItemStack(DEFeatures.draconicIngot, ingot);
                }
                if (index == 2 && nugget > 0) {
                    return new ItemStack((Item)DEFeatures.nugget, nugget, 1);
                }
            }
            else {
                final int chaos = MathHelper.floor(this.tile.convertedFuel.value);
                final int block = chaos / 1296;
                final int ingot = chaos % 1296 / 144;
                final int nugget = chaos % 1296 % 144 / 16;
                if (index == 3 && block > 0) {
                    return new ItemStack((Item)DEFeatures.chaosShard, block, 1);
                }
                if (index == 4 && ingot > 0) {
                    return new ItemStack((Item)DEFeatures.chaosShard, ingot, 2);
                }
                if (index == 5 && nugget > 0) {
                    return new ItemStack((Item)DEFeatures.chaosShard, nugget, 3);
                }
            }
            return ItemStack.field_190927_a;
        }
        
        public void func_75215_d(@Nonnull final ItemStack stack) {
            this.func_75218_e();
        }
        
        public void func_75218_e() {
            this.tile.func_70296_d();
        }
        
        public int func_75219_a() {
            return 64;
        }
        
        public ItemStack func_75209_a(final int amount) {
            return ItemStack.field_190927_a;
        }
        
        public boolean func_75217_a(final IInventory inv, final int slotIn) {
            return false;
        }
    }
}
