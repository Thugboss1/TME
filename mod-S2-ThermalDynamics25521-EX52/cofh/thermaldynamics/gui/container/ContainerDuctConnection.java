// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.container;

import cofh.core.util.helpers.ItemHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermaldynamics.gui.slot.SlotFilterFluid;
import net.minecraft.inventory.Slot;
import cofh.thermaldynamics.duct.attachments.filter.IFilterConfig;
import cofh.thermaldynamics.duct.Attachment;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermaldynamics.gui.slot.SlotFilter;
import java.util.LinkedList;
import cofh.thermaldynamics.duct.attachments.filter.FilterLogic;
import cofh.thermaldynamics.duct.attachments.ConnectionBase;

public class ContainerDuctConnection extends ContainerAttachmentBase
{
    private final ConnectionBase tile;
    public final FilterLogic filter;
    public LinkedList<SlotFilter> filterSlots;
    public final int gridWidth;
    public final int gridHeight;
    public final int gridX0;
    public final int gridY0;
    
    public ContainerDuctConnection(final InventoryPlayer inventory, final ConnectionBase tile) {
        super(inventory, tile);
        this.filterSlots = new LinkedList<SlotFilter>();
        this.tile = tile;
        this.filter = tile.getFilter();
        assert this.filter != null;
        final int n = this.filter.getFilterStacks().length;
        this.gridWidth = this.filter.filterStackGridWidth();
        this.gridHeight = n / this.gridWidth;
        this.gridX0 = 89 - this.gridWidth * 9;
        switch (this.gridHeight) {
            case 1: {
                this.gridY0 = 38;
                break;
            }
            case 2: {
                this.gridY0 = 29;
                break;
            }
            default: {
                this.gridY0 = 20;
                break;
            }
        }
        for (int i = 0; i < this.gridHeight; ++i) {
            for (int j = 0; j < this.gridWidth; ++j) {
                if (this.filter.isItem()) {
                    this.filterSlots.add((SlotFilter)this.func_75146_a((Slot)new SlotFilter(this.filter, j + i * this.gridWidth, this.gridX0 + j * 18, this.gridY0 + i * 18)));
                }
                else {
                    this.filterSlots.add((SlotFilter)this.func_75146_a((Slot)new SlotFilterFluid(this.filter, j + i * this.gridWidth, this.gridX0 + j * 18, this.gridY0 + i * 18)));
                }
            }
        }
    }
    
    @Override
    public ItemStack func_82846_b(final EntityPlayer player, final int slotIndex) {
        final Slot slot = this.field_75151_b.get(slotIndex);
        final int invPlayer = 27;
        final int invFull = invPlayer + 9;
        final int invTile = invFull + this.filter.getFilterStacks().length;
        if (slot != null && slot.func_75216_d()) {
            final ItemStack stack = slot.func_75211_c();
            if (slotIndex < 0) {
                return ItemStack.field_190927_a;
            }
            if (slotIndex < invFull) {
                Slot k = null;
                for (int i = invFull; i < invTile; ++i) {
                    final Slot slot2 = this.field_75151_b.get(i);
                    if (!slot2.func_75216_d()) {
                        if (k == null) {
                            k = slot2;
                        }
                    }
                    else if (ItemHelper.itemsEqualWithMetadata(slot2.func_75211_c(), stack)) {
                        return ItemStack.field_190927_a;
                    }
                }
                if (k != null) {
                    k.func_75215_d(stack.func_77946_l());
                }
                return ItemStack.field_190927_a;
            }
            slot.func_75215_d(ItemStack.field_190927_a);
            slot.func_75218_e();
        }
        return ItemStack.field_190927_a;
    }
}
