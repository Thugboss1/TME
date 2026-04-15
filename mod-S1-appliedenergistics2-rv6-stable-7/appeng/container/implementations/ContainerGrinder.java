// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraftforge.items.IItemHandler;
import appeng.container.slot.SlotOutput;
import appeng.container.slot.SlotInaccessible;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotRestrictedInput;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import appeng.tile.grindstone.TileGrinder;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.AEBaseContainer;

public class ContainerGrinder extends AEBaseContainer
{
    public ContainerGrinder(final InventoryPlayer ip, final TileGrinder grinder) {
        super(ip, grinder, null);
        final IItemHandler inv = grinder.getInternalInventory();
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.ORE, inv, 0, 12, 17, this.getInventoryPlayer()));
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.ORE, inv, 1, 30, 17, this.getInventoryPlayer()));
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.ORE, inv, 2, 48, 17, this.getInventoryPlayer()));
        this.func_75146_a(new SlotInaccessible(inv, 6, 80, 40));
        this.func_75146_a(new SlotOutput(inv, 3, 112, 63, 47));
        this.func_75146_a(new SlotOutput(inv, 4, 130, 63, 47));
        this.func_75146_a(new SlotOutput(inv, 5, 148, 63, 47));
        this.bindPlayerInventory(ip, 0, 94);
    }
}
