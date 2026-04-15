// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.item.ItemCustomTrim;
import com.jaquadro.minecraft.storagedrawers.block.BlockTrimCustom;
import com.jaquadro.minecraft.storagedrawers.item.ItemCustomDrawers;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawersCustom;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import net.minecraft.inventory.InventoryCraftResult;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityFramingTable;
import net.minecraft.entity.player.InventoryPlayer;
import java.util.List;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;

public class ContainerFramingTable extends Container
{
    private static final int InventoryX = 8;
    private static final int InventoryY = 84;
    private static final int HotbarY = 142;
    private static final int InputX = 23;
    private static final int InputY = 35;
    private static final int MaterialSideX = 50;
    private static final int MaterialSideY = 17;
    private static final int MaterialTrimX = 102;
    private static final int MaterialTrimY = 17;
    private static final int MaterialFrontX = 50;
    private static final int MaterialFrontY = 53;
    private static final int OutputX = 133;
    private static final int OutputY = 35;
    private IInventory tableInventory;
    private IInventory craftResult;
    private Slot inputSlot;
    private Slot materialSideSlot;
    private Slot materialTrimSlot;
    private Slot materialFrontSlot;
    private Slot outputSlot;
    private List<Slot> playerSlots;
    private List<Slot> hotbarSlots;
    
    public ContainerFramingTable(final InventoryPlayer inventory, final TileEntityFramingTable tileEntity) {
        this.craftResult = (IInventory)new InventoryCraftResult();
        this.tableInventory = (IInventory)new InventoryContainerProxy((IInventory)tileEntity, this);
        this.inputSlot = this.func_75146_a((Slot)new SlotRestricted(this.tableInventory, 0, 23, 35));
        this.materialSideSlot = this.func_75146_a((Slot)new SlotRestricted(this.tableInventory, 1, 50, 17));
        this.materialTrimSlot = this.func_75146_a((Slot)new SlotRestricted(this.tableInventory, 2, 102, 17));
        this.materialFrontSlot = this.func_75146_a((Slot)new SlotRestricted(this.tableInventory, 3, 50, 53));
        this.outputSlot = this.func_75146_a((Slot)new SlotCraftResult(inventory.field_70458_d, this.tableInventory, this.craftResult, new int[] { 0, 1, 2, 3 }, 4, 133, 35));
        this.playerSlots = new ArrayList<Slot>();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.playerSlots.add(this.func_75146_a(new Slot((IInventory)inventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18)));
            }
        }
        this.hotbarSlots = new ArrayList<Slot>();
        for (int i = 0; i < 9; ++i) {
            this.hotbarSlots.add(this.func_75146_a(new Slot((IInventory)inventory, i, 8 + i * 18, 142)));
        }
        this.func_75130_a(this.tableInventory);
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.tableInventory.func_70300_a(player);
    }
    
    public void func_75130_a(final IInventory inventory) {
        final ItemStack target = this.tableInventory.func_70301_a(this.inputSlot.getSlotIndex());
        final ItemStack matSide = this.tableInventory.func_70301_a(this.materialSideSlot.getSlotIndex());
        final ItemStack matTrim = this.tableInventory.func_70301_a(this.materialTrimSlot.getSlotIndex());
        final ItemStack matFront = this.tableInventory.func_70301_a(this.materialFrontSlot.getSlotIndex());
        if (!target.func_190926_b()) {
            final Block block = Block.func_149634_a(target.func_77973_b());
            if (block instanceof BlockDrawersCustom) {
                final IBlockState state = block.func_176203_a(target.func_77960_j());
                if (!matSide.func_190926_b()) {
                    this.craftResult.func_70299_a(0, ItemCustomDrawers.makeItemStack(state, 1, matSide, matTrim, matFront));
                    return;
                }
            }
            else if (block instanceof BlockTrimCustom && !matSide.func_190926_b()) {
                this.craftResult.func_70299_a(0, ItemCustomTrim.makeItemStack(block, 1, matSide, matTrim));
                return;
            }
        }
        this.craftResult.func_70299_a(0, ItemStack.field_190927_a);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        ItemStack itemStack = ItemStack.field_190927_a;
        final Slot slot = this.field_75151_b.get(slotIndex);
        final int inventoryStart = this.playerSlots.get(0).field_75222_d;
        final int hotbarStart = this.hotbarSlots.get(0).field_75222_d;
        final int hotbarEnd = this.hotbarSlots.get(this.hotbarSlots.size() - 1).field_75222_d + 1;
        if (slot != null && slot.func_75216_d()) {
            final ItemStack slotStack = slot.func_75211_c();
            itemStack = slotStack.func_77946_l();
            if (slotIndex == this.outputSlot.field_75222_d) {
                if (!this.func_75135_a(slotStack, inventoryStart, hotbarEnd, true)) {
                    return ItemStack.field_190927_a;
                }
                slot.func_75220_a(slotStack, itemStack);
            }
            else if (slotIndex >= inventoryStart && slotIndex < hotbarEnd) {
                boolean merged = false;
                if (TileEntityFramingTable.isItemValidDrawer(slotStack)) {
                    merged = this.func_75135_a(slotStack, this.inputSlot.field_75222_d, this.inputSlot.field_75222_d + 1, false);
                }
                else if (TileEntityFramingTable.isItemValidMaterial(slotStack)) {
                    merged = this.func_75135_a(slotStack, this.materialSideSlot.field_75222_d, this.materialFrontSlot.field_75222_d + 1, false);
                }
                if (!merged) {
                    if (slotIndex >= inventoryStart && slotIndex < hotbarStart) {
                        if (!this.func_75135_a(slotStack, hotbarStart, hotbarEnd, false)) {
                            return ItemStack.field_190927_a;
                        }
                    }
                    else if (slotIndex >= hotbarStart && slotIndex < hotbarEnd && !this.func_75135_a(slotStack, inventoryStart, hotbarStart, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
            }
            else if (!this.func_75135_a(slotStack, inventoryStart, hotbarEnd, false)) {
                return ItemStack.field_190927_a;
            }
            final int slotStackSize = slotStack.func_190916_E();
            if (slotStackSize == 0) {
                slot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slot.func_75218_e();
            }
            if (slotStackSize == itemStack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slot.func_190901_a(player, slotStack);
        }
        return itemStack;
    }
}
