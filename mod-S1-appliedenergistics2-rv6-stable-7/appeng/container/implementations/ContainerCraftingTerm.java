// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraftforge.items.wrapper.PlayerInvWrapper;
import appeng.util.inv.InvOperation;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;
import appeng.container.ContainerNull;
import net.minecraft.inventory.IInventory;
import appeng.util.inv.WrapperInvItemHandler;
import net.minecraftforge.items.IItemHandler;
import appeng.api.storage.IStorageMonitorable;
import net.minecraft.inventory.Slot;
import appeng.container.AEBaseContainer;
import appeng.api.storage.ITerminalHost;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.crafting.IRecipe;
import appeng.container.slot.SlotCraftingTerm;
import appeng.container.slot.SlotCraftingMatrix;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.parts.reporting.PartCraftingTerminal;
import appeng.helpers.IContainerCraftingPacket;
import appeng.util.inv.IAEAppEngInventory;

public class ContainerCraftingTerm extends ContainerMEMonitorable implements IAEAppEngInventory, IContainerCraftingPacket
{
    private final PartCraftingTerminal ct;
    private final AppEngInternalInventory output;
    private final SlotCraftingMatrix[] craftingSlots;
    private final SlotCraftingTerm outputSlot;
    private IRecipe currentRecipe;
    
    public ContainerCraftingTerm(final InventoryPlayer ip, final ITerminalHost monitorable) {
        super(ip, monitorable, false);
        this.output = new AppEngInternalInventory(this, 1);
        this.craftingSlots = new SlotCraftingMatrix[9];
        this.ct = (PartCraftingTerminal)monitorable;
        final IItemHandler crafting = this.ct.getInventoryByName("crafting");
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                this.func_75146_a(this.craftingSlots[x + y * 3] = new SlotCraftingMatrix(this, crafting, x + y * 3, 37 + x * 18, -72 + y * 18));
            }
        }
        this.func_75146_a(this.outputSlot = new SlotCraftingTerm(this.getPlayerInv().field_70458_d, this.getActionSource(), this.getPowerSource(), monitorable, crafting, crafting, (IItemHandler)this.output, 131, -54, this));
        this.bindPlayerInventory(ip, 0, 0);
        this.func_75130_a((IInventory)new WrapperInvItemHandler(crafting));
    }
    
    public void func_75130_a(final IInventory inventory) {
        final ContainerNull cn = new ContainerNull();
        final InventoryCrafting ic = new InventoryCrafting((Container)cn, 3, 3);
        for (int x = 0; x < 9; ++x) {
            ic.func_70299_a(x, this.craftingSlots[x].func_75211_c());
        }
        if (this.currentRecipe == null || !this.currentRecipe.func_77569_a(ic, this.getPlayerInv().field_70458_d.field_70170_p)) {
            this.currentRecipe = CraftingManager.func_192413_b(ic, this.getPlayerInv().field_70458_d.field_70170_p);
        }
        if (this.currentRecipe == null) {
            this.outputSlot.func_75215_d(ItemStack.field_190927_a);
        }
        else {
            final ItemStack craftingResult = this.currentRecipe.func_77572_b(ic);
            this.outputSlot.func_75215_d(craftingResult);
        }
    }
    
    @Override
    public void saveChanges() {
    }
    
    @Override
    public void onChangeInventory(final IItemHandler inv, final int slot, final InvOperation mc, final ItemStack removedStack, final ItemStack newStack) {
    }
    
    @Override
    public IItemHandler getInventoryByName(final String name) {
        if (name.equals("player")) {
            return (IItemHandler)new PlayerInvWrapper(this.getInventoryPlayer());
        }
        return this.ct.getInventoryByName(name);
    }
    
    @Override
    public boolean useRealItems() {
        return true;
    }
    
    public IRecipe getCurrentRecipe() {
        return this.currentRecipe;
    }
}
