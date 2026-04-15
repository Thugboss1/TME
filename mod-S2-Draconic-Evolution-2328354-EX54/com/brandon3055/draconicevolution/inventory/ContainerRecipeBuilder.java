// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.inventory.IInventory;
import java.util.LinkedList;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class ContainerRecipeBuilder extends Container
{
    private EntityPlayer player;
    public InventoryCache inventoryCache;
    private List<Slot> craftingSlots;
    
    public ContainerRecipeBuilder(final EntityPlayer player) {
        this.inventoryCache = new InventoryCache(20);
        this.craftingSlots = new LinkedList<Slot>();
        this.player = player;
        this.addSlots();
        this.arangeCraftingSlots(0);
    }
    
    public void addSlots() {
        final int posX = 20;
        final int posY = 145;
        for (int x = 0; x < 9; ++x) {
            this.func_75146_a(new Slot((IInventory)this.player.field_71071_by, x, posX + 18 * x, posY + 58));
        }
        for (int y = 0; y < 3; ++y) {
            for (int x2 = 0; x2 < 9; ++x2) {
                this.func_75146_a(new Slot((IInventory)this.player.field_71071_by, x2 + y * 9 + 9, posX + 18 * x2, posY + y * 18));
            }
        }
        for (int i = 0; i < this.inventoryCache.func_70302_i_(); ++i) {
            final Slot slot = new Slot((IInventory)this.inventoryCache, i, 1000, 1000);
            this.func_75146_a(slot);
            this.craftingSlots.add(slot);
        }
    }
    
    public void arangeCraftingSlots(final int craftingType) {
        for (final Slot slot : this.craftingSlots) {
            final int n = 1000;
            slot.field_75221_f = n;
            slot.field_75223_e = n;
        }
        if (craftingType == 0) {
            final int posX = 20;
            final int posY = 30;
            for (int y = 0; y < 3; ++y) {
                for (int x = 0; x < 3; ++x) {
                    this.craftingSlots.get(x + y * 3 + 1).field_75223_e = posX + 18 * x;
                    this.craftingSlots.get(x + y * 3 + 1).field_75221_f = posY + y * 18;
                }
            }
            this.craftingSlots.get(0).field_75223_e = 107;
            this.craftingSlots.get(0).field_75221_f = posY + 18;
        }
        else if (craftingType == 1) {
            this.craftingSlots.get(0).field_75223_e = 72;
            this.craftingSlots.get(0).field_75221_f = 20;
            this.craftingSlots.get(1).field_75223_e = 108;
            this.craftingSlots.get(1).field_75221_f = 20;
            for (int i = 2; i < 11; ++i) {
                this.craftingSlots.get(i).field_75223_e = 20 + (i - 2) * 18;
                this.craftingSlots.get(i).field_75221_f = 50;
                this.craftingSlots.get(i + 9).field_75223_e = 20 + (i - 2) * 18;
                this.craftingSlots.get(i + 9).field_75221_f = 68;
            }
        }
    }
    
    @Nullable
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        final Slot slot = this.func_75139_a(index);
        if (slot.func_75216_d()) {
            final ItemStack stack = slot.func_75211_c();
            final ItemStack result = stack.func_77946_l();
            if (index >= 36) {
                if (!this.func_75135_a(stack, 0, 36, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (TileEntityFurnace.func_145952_a(stack) == 0 || !this.func_75135_a(stack, 36, 36 + this.inventoryCache.func_70302_i_(), false)) {
                return ItemStack.field_190927_a;
            }
            if (stack.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            slot.func_190901_a(this.player, stack);
            return result;
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
}
