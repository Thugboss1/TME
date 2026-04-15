// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.items.ItemCore;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import invtweaks.api.container.ContainerSectionCallback;
import java.util.LinkedHashMap;
import invtweaks.api.container.ContainerSection;
import java.util.Map;
import net.minecraft.inventory.ClickType;
import javax.annotation.Nullable;
import com.brandon3055.draconicevolution.blocks.DraconiumChest;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.inventory.Container;
import com.brandon3055.brandonscore.inventory.SlotCheckValid;
import java.util.ArrayList;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import invtweaks.api.container.ChestContainer;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDraconiumChest;
import com.brandon3055.brandonscore.inventory.ContainerBCBase;

@ChestContainer(isLargeChest = true, rowSize = 26)
public class ContainerDraconiumChest extends ContainerBCBase<TileDraconiumChest>
{
    public InventoryCrafting craftMatrix;
    public IInventory craftResult;
    private List<Slot> mainInventorySlots;
    
    public ContainerDraconiumChest(final EntityPlayer player, final TileDraconiumChest tile) {
        super(player, (TileBCBase)tile);
        this.mainInventorySlots = new ArrayList<Slot>();
        tile.func_174889_b(player);
        int slotIndex = 0;
        for (int y = 0; y < 10; ++y) {
            for (int x = 0; x < 26; ++x) {
                final Slot slot = (Slot)new SlotCheckValid((IInventory)tile, slotIndex++, 7 + x * 18, 7 + y * 18);
                this.mainInventorySlots.add(slot);
                this.func_75146_a(slot);
            }
        }
        for (int x2 = 0; x2 < 5; ++x2) {
            this.func_75146_a((Slot)new SlotSmeltable((IInventory)tile, slotIndex++, 45 + x2 * 18, 207));
        }
        this.func_75146_a((Slot)new SlotRFCapacitor((IInventory)tile, slotIndex++, 8, 245));
        this.func_75146_a((Slot)new SlotCore((IInventory)tile, slotIndex, 17, 207));
        this.craftMatrix = new InventoryCraftingChest((Container)this, 3, 3, tile);
        this.craftResult = (IInventory)new InventoryCraftingChestResult(tile);
        this.func_75146_a((Slot)new SlotCrafting(player, this.craftMatrix, this.craftResult, 0, 428, 216));
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                this.func_75146_a((Slot)new SlotCheckValid((IInventory)this.craftMatrix, x + y * 3, 334 + x * 18, 198 + y * 18));
            }
        }
        this.addPlayerSlots(161, 189, 2);
    }
    
    public void func_75130_a(final IInventory inventory) {
        this.craftResult.func_70299_a(0, CraftingManager.func_82787_a(this.craftMatrix, ((TileDraconiumChest)this.tile).func_145831_w()));
    }
    
    @Nullable
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        ItemStack itemstack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(index);
        if (slot != null && slot.func_75216_d()) {
            final ItemStack itemstack2 = slot.func_75211_c();
            itemstack = itemstack2.func_77946_l();
            if (index < 260) {
                if (!this.func_75135_a(itemstack2, 277, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (index == 267 || index == 265 || index == 266) {
                if (!this.func_75135_a(itemstack2, 277, this.field_75151_b.size(), false) && !this.func_75135_a(itemstack2, 0, 259, false)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (index >= 260 && index < 277) {
                if (!this.func_75135_a(itemstack2, 0, 259, false) && !this.func_75135_a(itemstack2, 277, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(itemstack2, itemstack);
            }
            else if (!DraconiumChest.isStackValid(itemstack2) || !this.func_75135_a(itemstack2, 0, 259, false)) {
                return ItemStack.field_190927_a;
            }
            if (itemstack2.func_190916_E() == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            slot.func_190901_a(this.player, itemstack2);
        }
        return itemstack;
    }
    
    @Nullable
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        final ItemStack stack = super.func_184996_a(slotId, dragType, clickTypeIn, player);
        if (dragType == 1 && clickTypeIn == ClickType.PICKUP && slotId >= 260 && slotId <= 264) {
            ((TileDraconiumChest)this.tile).validateSmelting();
        }
        return stack;
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        ((TileDraconiumChest)this.tile).func_174886_c(playerIn);
    }
    
    @ContainerSectionCallback
    public Map<ContainerSection, List<Slot>> getContainerSelection() {
        final Map<ContainerSection, List<Slot>> map = new LinkedHashMap<ContainerSection, List<Slot>>();
        map.put(ContainerSection.CHEST, this.mainInventorySlots);
        return map;
    }
    
    public class SlotSmeltable extends Slot
    {
        public SlotSmeltable(final IInventory p_i1824_1_, final int p_i1824_2_, final int p_i1824_3_, final int p_i1824_4_) {
            super(p_i1824_1_, p_i1824_2_, p_i1824_3_, p_i1824_4_);
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return ((TileDraconiumChest)ContainerDraconiumChest.this.tile).getSmeltResult(stack) != null;
        }
    }
    
    public class SlotRFCapacitor extends Slot
    {
        public SlotRFCapacitor(final IInventory inventory, final int id, final int x, final int y) {
            super(inventory, id, x, y);
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return super.func_75214_a(stack) && EnergyHelper.canExtractEnergy(stack);
        }
        
        public int func_75219_a() {
            return 1;
        }
    }
    
    public class SlotCore extends Slot
    {
        public SlotCore(final IInventory inventory, final int id, final int x, final int y) {
            super(inventory, id, x, y);
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return super.func_75214_a(stack) && !stack.func_190926_b() && stack.func_77973_b() instanceof ItemCore && stack.func_77973_b() != DEFeatures.draconicCore;
        }
        
        public int func_75219_a() {
            return 1;
        }
    }
}
