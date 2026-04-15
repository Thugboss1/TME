// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.container;

import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.ClickType;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public abstract class ContainerInventoryItem extends ContainerCore
{
    protected final InventoryContainerItemWrapper containerWrapper;
    protected final EntityPlayer player;
    protected final int containerIndex;
    protected boolean valid;
    
    public ContainerInventoryItem(final ItemStack stack, final InventoryPlayer inventory) {
        this.valid = true;
        this.player = inventory.field_70458_d;
        this.containerIndex = inventory.field_70461_c;
        this.containerWrapper = new InventoryContainerItemWrapper(stack);
    }
    
    @Override
    protected int getSizeInventory() {
        return this.containerWrapper.func_70302_i_();
    }
    
    public void func_75142_b() {
        final ItemStack item = (ItemStack)this.player.field_71071_by.field_70462_a.get(this.containerIndex);
        if (item.func_190926_b() || item.func_77973_b() != this.containerWrapper.getContainerItem()) {
            this.valid = false;
            return;
        }
        super.func_75142_b();
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        this.onSlotChanged();
        if (this.containerWrapper.getDirty() && !this.valid) {
            player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
        }
        return this.valid;
    }
    
    @Override
    protected boolean performMerge(final int slotIndex, final ItemStack stack) {
        final int invPlayer = 27;
        final int invFull = invPlayer + 9;
        final int invTile = invFull + this.getSizeInventory();
        if (slotIndex < invFull) {
            return this.func_75135_a(stack, invFull, invTile, false);
        }
        return this.func_75135_a(stack, 0, invFull, true);
    }
    
    @Override
    public ItemStack func_184996_a(final int slotIndex, final int mouseButton, final ClickType modifier, final EntityPlayer player) {
        if (modifier == ClickType.SWAP && mouseButton == this.containerIndex) {
            return ItemStack.field_190927_a;
        }
        ItemStack stack = ItemStack.field_190927_a;
        final InventoryPlayer inventoryPlayer = player.field_71071_by;
        if (modifier == ClickType.QUICK_CRAFT) {
            final int l = this.field_94536_g;
            this.field_94536_g = func_94532_c(mouseButton);
            if ((l != 1 || this.field_94536_g != 2) && l != this.field_94536_g) {
                this.func_94533_d();
            }
            else if (inventoryPlayer.func_70445_o().func_190926_b()) {
                this.func_94533_d();
            }
            else if (this.field_94536_g == 0) {
                this.field_94535_f = func_94529_b(mouseButton);
                if (func_180610_a(this.field_94535_f, player)) {
                    this.field_94536_g = 1;
                    this.field_94537_h.clear();
                }
                else {
                    this.func_94533_d();
                }
            }
            else if (this.field_94536_g == 1) {
                final Slot slot = this.field_75151_b.get(slotIndex);
                if (slot != null && func_94527_a(slot, inventoryPlayer.func_70445_o(), true) && slot.func_75214_a(inventoryPlayer.func_70445_o()) && inventoryPlayer.func_70445_o().func_190916_E() > this.field_94537_h.size() && this.func_94531_b(slot)) {
                    this.field_94537_h.add(slot);
                }
            }
            else if (this.field_94536_g == 2) {
                if (!this.field_94537_h.isEmpty()) {
                    ItemStack itemstack3 = inventoryPlayer.func_70445_o().func_77946_l();
                    int i1 = inventoryPlayer.func_70445_o().func_190916_E();
                    for (final Slot slot2 : this.field_94537_h) {
                        if (slot2 != null && func_94527_a(slot2, inventoryPlayer.func_70445_o(), true) && slot2.func_75214_a(inventoryPlayer.func_70445_o()) && inventoryPlayer.func_70445_o().func_190916_E() >= this.field_94537_h.size() && this.func_94531_b(slot2)) {
                            final ItemStack itemstack4 = itemstack3.func_77946_l();
                            final int j1 = slot2.func_75216_d() ? slot2.func_75211_c().func_190916_E() : 0;
                            func_94525_a(this.field_94537_h, this.field_94535_f, itemstack4, j1);
                            if (itemstack4.func_190916_E() > itemstack4.func_77976_d()) {
                                itemstack4.func_190920_e(itemstack4.func_77976_d());
                            }
                            if (itemstack4.func_190916_E() > slot2.func_75219_a()) {
                                itemstack4.func_190920_e(slot2.func_75219_a());
                            }
                            i1 -= itemstack4.func_190916_E() - j1;
                            slot2.func_75215_d(itemstack4);
                        }
                    }
                    itemstack3.func_190920_e(i1);
                    if (itemstack3.func_190916_E() <= 0) {
                        itemstack3 = ItemStack.field_190927_a;
                    }
                    inventoryPlayer.func_70437_b(itemstack3);
                }
                this.func_94533_d();
            }
            else {
                this.func_94533_d();
            }
        }
        else if (this.field_94536_g != 0) {
            this.func_94533_d();
        }
        else if ((modifier == ClickType.PICKUP || modifier == ClickType.QUICK_MOVE) && (mouseButton == 0 || mouseButton == 1)) {
            if (slotIndex == -999) {
                if (!inventoryPlayer.func_70445_o().func_190926_b() && slotIndex == -999) {
                    if (mouseButton == 0) {
                        player.func_71019_a(inventoryPlayer.func_70445_o(), true);
                        inventoryPlayer.func_70437_b(ItemStack.field_190927_a);
                    }
                    if (mouseButton == 1) {
                        player.func_71019_a(inventoryPlayer.func_70445_o().func_77979_a(1), true);
                        if (inventoryPlayer.func_70445_o().func_190916_E() == 0) {
                            inventoryPlayer.func_70437_b(ItemStack.field_190927_a);
                        }
                    }
                }
            }
            else if (modifier == ClickType.QUICK_MOVE) {
                if (slotIndex < 0) {
                    return ItemStack.field_190927_a;
                }
                final Slot slot3 = this.field_75151_b.get(slotIndex);
                if (slot3 != null && slot3.func_82869_a(player)) {
                    final ItemStack itemstack3 = this.func_82846_b(player, slotIndex);
                    if (!itemstack3.func_190926_b()) {
                        final Item item = itemstack3.func_77973_b();
                        stack = itemstack3.func_77946_l();
                        if (!slot3.func_75211_c().func_190926_b() && slot3.func_75211_c().func_77973_b() == item) {
                            this.func_184996_a(slotIndex, mouseButton, ClickType.QUICK_MOVE, player);
                        }
                    }
                }
            }
            else {
                if (slotIndex < 0) {
                    return ItemStack.field_190927_a;
                }
                final Slot slot3 = this.field_75151_b.get(slotIndex);
                if (slot3 != null) {
                    ItemStack itemstack3 = slot3.func_75211_c();
                    final ItemStack itemstack5 = inventoryPlayer.func_70445_o();
                    if (!itemstack3.func_190926_b()) {
                        stack = itemstack3.func_77946_l();
                    }
                    if (itemstack3.func_190926_b()) {
                        if (!itemstack5.func_190926_b() && slot3.func_75214_a(itemstack5)) {
                            int l2 = (mouseButton == 0) ? itemstack5.func_190916_E() : 1;
                            if (l2 > slot3.func_75219_a()) {
                                l2 = slot3.func_75219_a();
                            }
                            if (itemstack5.func_190916_E() >= l2) {
                                slot3.func_75215_d(itemstack5.func_77979_a(l2));
                            }
                            if (itemstack5.func_190916_E() == 0) {
                                inventoryPlayer.func_70437_b(ItemStack.field_190927_a);
                            }
                        }
                    }
                    else if (slot3.func_82869_a(player)) {
                        if (itemstack5.func_190926_b()) {
                            final int l2 = (mouseButton == 0) ? itemstack3.func_190916_E() : ((itemstack3.func_190916_E() + 1) / 2);
                            final ItemStack itemstack6 = slot3.func_75209_a(l2);
                            inventoryPlayer.func_70437_b(itemstack6);
                            if (itemstack3.func_190916_E() == 0) {
                                slot3.func_75215_d(ItemStack.field_190927_a);
                            }
                            slot3.func_190901_a(player, inventoryPlayer.func_70445_o());
                        }
                        else if (slot3.func_75214_a(itemstack5)) {
                            if (itemstack3.func_77973_b() == itemstack5.func_77973_b() && itemstack3.func_77952_i() == itemstack5.func_77952_i() && ItemStack.func_77970_a(itemstack3, itemstack5)) {
                                int l2 = (mouseButton == 0) ? itemstack5.func_190916_E() : 1;
                                if (l2 > slot3.func_75219_a() - itemstack3.func_190916_E()) {
                                    l2 = slot3.func_75219_a() - itemstack3.func_190916_E();
                                }
                                if (l2 > itemstack5.func_77976_d() - itemstack3.func_190916_E()) {
                                    l2 = itemstack5.func_77976_d() - itemstack3.func_190916_E();
                                }
                                itemstack5.func_77979_a(l2);
                                if (itemstack5.func_190916_E() == 0) {
                                    inventoryPlayer.func_70437_b(ItemStack.field_190927_a);
                                }
                                itemstack3.func_190917_f(l2);
                                slot3.func_75215_d(itemstack3);
                            }
                            else if (itemstack5.func_190916_E() <= slot3.func_75219_a()) {
                                slot3.func_75215_d(itemstack5);
                                inventoryPlayer.func_70437_b(itemstack3);
                            }
                        }
                        else if (itemstack3.func_77973_b() == itemstack5.func_77973_b() && itemstack5.func_77976_d() > 1 && (!itemstack3.func_77981_g() || itemstack3.func_77952_i() == itemstack5.func_77952_i()) && ItemStack.func_77970_a(itemstack3, itemstack5)) {
                            final int l2 = itemstack3.func_190916_E();
                            if (l2 > 0 && l2 + itemstack5.func_190916_E() <= itemstack5.func_77976_d()) {
                                itemstack5.func_190917_f(l2);
                                itemstack3 = slot3.func_75209_a(l2);
                                if (itemstack3.func_190916_E() == 0) {
                                    slot3.func_75215_d(ItemStack.field_190927_a);
                                }
                                slot3.func_190901_a(player, inventoryPlayer.func_70445_o());
                            }
                        }
                    }
                    slot3.func_75218_e();
                }
            }
        }
        else if (modifier == ClickType.SWAP && mouseButton >= 0 && mouseButton < 9) {
            final Slot slot3 = this.field_75151_b.get(slotIndex);
            if (slot3.func_82869_a(player)) {
                final ItemStack itemstack3 = inventoryPlayer.func_70301_a(mouseButton);
                boolean flag = itemstack3.func_190926_b() || (slot3.field_75224_c == inventoryPlayer && slot3.func_75214_a(itemstack3));
                int l2 = -1;
                if (!flag) {
                    l2 = inventoryPlayer.func_70447_i();
                    flag |= (l2 > -1);
                }
                if (slot3.func_75216_d() && flag) {
                    final ItemStack itemstack6 = slot3.func_75211_c();
                    inventoryPlayer.func_70299_a(mouseButton, itemstack6.func_77946_l());
                    if ((slot3.field_75224_c != inventoryPlayer || !slot3.func_75214_a(itemstack3)) && !itemstack3.func_190926_b()) {
                        if (l2 > -1) {
                            inventoryPlayer.func_70441_a(itemstack3);
                            slot3.func_75209_a(itemstack6.func_190916_E());
                            slot3.func_75215_d(ItemStack.field_190927_a);
                            slot3.func_190901_a(player, itemstack6);
                        }
                    }
                    else {
                        slot3.func_75209_a(itemstack6.func_190916_E());
                        slot3.func_75215_d(itemstack3);
                        slot3.func_190901_a(player, itemstack6);
                    }
                }
                else if (!slot3.func_75216_d() && !itemstack3.func_190926_b() && slot3.func_75214_a(itemstack3)) {
                    inventoryPlayer.func_70299_a(mouseButton, ItemStack.field_190927_a);
                    slot3.func_75215_d(itemstack3);
                }
            }
        }
        else if (modifier == ClickType.CLONE && player.field_71075_bZ.field_75098_d && inventoryPlayer.func_70445_o().func_190926_b() && slotIndex >= 0) {
            final Slot slot3 = this.field_75151_b.get(slotIndex);
            if (slot3 != null && slot3.func_75216_d()) {
                final ItemStack itemstack3 = slot3.func_75211_c().func_77946_l();
                itemstack3.func_190920_e(itemstack3.func_77976_d());
                inventoryPlayer.func_70437_b(itemstack3);
            }
        }
        else if (modifier == ClickType.THROW && inventoryPlayer.func_70445_o().func_190926_b() && slotIndex >= 0) {
            final Slot slot3 = this.field_75151_b.get(slotIndex);
            if (slot3 != null && slot3.func_75216_d() && slot3.func_82869_a(player)) {
                final ItemStack itemstack3 = slot3.func_75209_a((mouseButton == 0) ? 1 : slot3.func_75211_c().func_190916_E());
                slot3.func_190901_a(player, itemstack3);
                player.func_71019_a(itemstack3, true);
            }
        }
        else if (modifier == ClickType.PICKUP_ALL && slotIndex >= 0) {
            final Slot slot3 = this.field_75151_b.get(slotIndex);
            final ItemStack itemstack3 = inventoryPlayer.func_70445_o();
            if (!itemstack3.func_190926_b() && (slot3 == null || !slot3.func_75216_d() || !slot3.func_82869_a(player))) {
                final int i1 = (mouseButton == 0) ? 0 : (this.field_75151_b.size() - 1);
                final int l2 = (mouseButton == 0) ? 1 : -1;
                for (int i2 = 0; i2 < 2; ++i2) {
                    for (int j2 = i1; j2 >= 0 && j2 < this.field_75151_b.size() && itemstack3.func_190916_E() < itemstack3.func_77976_d(); j2 += l2) {
                        final Slot slot4 = this.field_75151_b.get(j2);
                        if (slot4.func_75216_d() && func_94527_a(slot4, itemstack3, true) && slot4.func_82869_a(player) && this.func_94530_a(itemstack3, slot4) && (i2 != 0 || slot4.func_75211_c().func_190916_E() != slot4.func_75211_c().func_77976_d())) {
                            final int k1 = Math.min(itemstack3.func_77976_d() - itemstack3.func_190916_E(), slot4.func_75211_c().func_190916_E());
                            final ItemStack itemstack7 = slot4.func_75209_a(k1);
                            itemstack3.func_190917_f(k1);
                            if (itemstack7.func_190916_E() <= 0) {
                                slot4.func_75215_d(ItemStack.field_190927_a);
                            }
                            slot4.func_190901_a(player, itemstack7);
                        }
                    }
                }
            }
            this.func_75142_b();
        }
        return stack;
    }
    
    public void onSlotChanged() {
        final ItemStack item = (ItemStack)this.player.field_71071_by.field_70462_a.get(this.containerIndex);
        if (this.valid && !item.func_190926_b() && item.func_77973_b() == this.containerWrapper.getContainerItem()) {
            this.player.field_71071_by.field_70462_a.set(this.containerIndex, (Object)this.containerWrapper.getContainerStack());
        }
    }
    
    public String getInventoryName() {
        return this.containerWrapper.func_70005_c_();
    }
    
    public ItemStack getContainerStack() {
        return this.containerWrapper.getContainerStack();
    }
}
