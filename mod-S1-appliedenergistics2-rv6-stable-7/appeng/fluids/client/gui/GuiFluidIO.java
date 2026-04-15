// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.client.gui;

import appeng.fluids.parts.PartFluidImportBus;
import appeng.core.localization.GuiText;
import appeng.fluids.util.IAEFluidTank;
import appeng.container.slot.IOptionalSlotHost;
import appeng.fluids.client.gui.widgets.GuiOptionalFluidSlot;
import appeng.fluids.client.gui.widgets.GuiFluidSlot;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.fluids.container.ContainerFluidIO;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.fluids.parts.PartSharedFluidBus;
import appeng.client.gui.implementations.GuiUpgradeable;

public class GuiFluidIO extends GuiUpgradeable
{
    private final PartSharedFluidBus bus;
    
    public GuiFluidIO(final InventoryPlayer inventoryPlayer, final PartSharedFluidBus te) {
        super(new ContainerFluidIO(inventoryPlayer, te));
        this.bus = te;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final ContainerFluidIO container = (ContainerFluidIO)this.field_147002_h;
        final IAEFluidTank inv = this.bus.getConfig();
        final int y = 40;
        final int x = 80;
        this.guiSlots.add(new GuiFluidSlot(inv, 0, 0, 80, 40));
        this.guiSlots.add(new GuiOptionalFluidSlot(inv, container, 1, 1, 1, 80, 40, -1, 0));
        this.guiSlots.add(new GuiOptionalFluidSlot(inv, container, 2, 2, 1, 80, 40, 1, 0));
        this.guiSlots.add(new GuiOptionalFluidSlot(inv, container, 3, 3, 1, 80, 40, 0, -1));
        this.guiSlots.add(new GuiOptionalFluidSlot(inv, container, 4, 4, 1, 80, 40, 0, 1));
        this.guiSlots.add(new GuiOptionalFluidSlot(inv, container, 5, 5, 2, 80, 40, -1, -1));
        this.guiSlots.add(new GuiOptionalFluidSlot(inv, container, 6, 6, 2, 80, 40, 1, -1));
        this.guiSlots.add(new GuiOptionalFluidSlot(inv, container, 7, 7, 2, 80, 40, -1, 1));
        this.guiSlots.add(new GuiOptionalFluidSlot(inv, container, 8, 8, 2, 80, 40, 1, 1));
    }
    
    @Override
    protected GuiText getName() {
        return (this.bc instanceof PartFluidImportBus) ? GuiText.ImportBusFluids : GuiText.ExportBusFluids;
    }
}
