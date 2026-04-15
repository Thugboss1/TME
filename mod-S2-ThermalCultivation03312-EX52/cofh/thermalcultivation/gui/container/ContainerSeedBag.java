// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.gui.container;

import net.minecraft.item.Item;
import net.minecraftforge.common.IPlantable;
import cofh.core.util.helpers.StringHelper;
import cofh.core.gui.slot.SlotLocked;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.thermalcultivation.gui.slot.SlotBagCreative;
import cofh.core.util.helpers.MathHelper;
import cofh.thermalcultivation.item.ItemSeedBag;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerInventoryItem;

public class ContainerSeedBag extends ContainerInventoryItem implements ISlotValidator
{
    static final String NAME = "item.thermalcultivation.seed_bag.name";
    boolean isCreative;
    int storageIndex;
    int rowSize;
    
    public ContainerSeedBag(final ItemStack stack, final InventoryPlayer inventory) {
        super(stack, inventory);
        this.isCreative = ItemSeedBag.isCreative(stack);
        this.storageIndex = ItemSeedBag.getStorageIndex(stack);
        this.rowSize = MathHelper.clamp(this.storageIndex, 9, 14);
        final int rows = MathHelper.clamp(this.storageIndex, 2, 9);
        final int slots = this.rowSize * rows;
        int yOffset = 17;
        this.bindPlayerInventory(inventory);
        switch (this.storageIndex) {
            case 0: {
                this.func_75146_a((Slot)new SlotBagCreative((ISlotValidator)this, (IInventory)this.containerWrapper, 0, 80, 26));
                this.rowSize = 1;
                break;
            }
            case 1: {
                yOffset += 9;
                for (int i = 0; i < 9; ++i) {
                    this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.containerWrapper, i, 8 + i % this.rowSize * 18, yOffset + i / this.rowSize * 18));
                }
                break;
            }
            default: {
                for (int i = 0; i < slots; ++i) {
                    this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.containerWrapper, i, 8 + i % this.rowSize * 18, yOffset + i / this.rowSize * 18));
                }
                break;
            }
        }
    }
    
    protected void bindPlayerInventory(final InventoryPlayer inventoryPlayer) {
        final int xOffset = this.getPlayerInventoryHorizontalOffset();
        final int yOffset = this.getPlayerInventoryVerticalOffset();
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, xOffset + j * 18, yOffset + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            if (i == inventoryPlayer.field_70461_c) {
                this.func_75146_a((Slot)new SlotLocked((IInventory)inventoryPlayer, i, xOffset + i * 18, yOffset + 58));
            }
            else {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, xOffset + i * 18, yOffset + 58));
            }
        }
    }
    
    public String getInventoryName() {
        return this.containerWrapper.func_145818_k_() ? this.containerWrapper.func_70005_c_() : StringHelper.localize("item.thermalcultivation.seed_bag.name");
    }
    
    protected int getPlayerInventoryVerticalOffset() {
        return 30 + 18 * MathHelper.clamp(this.storageIndex, 2, 9);
    }
    
    protected int getPlayerInventoryHorizontalOffset() {
        return 8 + 9 * (this.rowSize - 9);
    }
    
    public boolean isItemValid(final ItemStack stack) {
        final Item current = ItemSeedBag.getCurrentSeed(this.getContainerStack());
        return this.containerWrapper.func_94041_b(0, stack) && stack.func_77973_b() instanceof IPlantable && (current == null || current.equals(stack.func_77973_b()));
    }
}
