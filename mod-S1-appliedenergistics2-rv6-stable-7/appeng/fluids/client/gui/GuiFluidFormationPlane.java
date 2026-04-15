// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.client.gui;

import java.io.IOException;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.sync.GuiBridge;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.client.gui.GuiButton;
import appeng.core.localization.GuiText;
import appeng.fluids.util.IAEFluidTank;
import appeng.container.slot.IOptionalSlotHost;
import appeng.fluids.client.gui.widgets.GuiOptionalFluidSlot;
import appeng.fluids.client.gui.widgets.GuiFluidSlot;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.fluids.container.ContainerFluidFormationPlane;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.fluids.parts.PartFluidFormationPlane;
import appeng.client.gui.implementations.GuiUpgradeable;

public class GuiFluidFormationPlane extends GuiUpgradeable
{
    private final PartFluidFormationPlane plane;
    private GuiTabButton priority;
    
    public GuiFluidFormationPlane(final InventoryPlayer inventoryPlayer, final PartFluidFormationPlane te) {
        super(new ContainerFluidFormationPlane(inventoryPlayer, te));
        this.field_147000_g = 251;
        this.plane = te;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final int xo = 8;
        final int yo = 29;
        final IAEFluidTank config = this.plane.getConfig();
        final ContainerFluidFormationPlane container = (ContainerFluidFormationPlane)this.field_147002_h;
        for (int y = 0; y < 7; ++y) {
            for (int x = 0; x < 9; ++x) {
                final int idx = y * 9 + x;
                if (y < 2) {
                    this.guiSlots.add(new GuiFluidSlot(config, idx, idx, 8 + x * 18, 29 + y * 18));
                }
                else {
                    this.guiSlots.add(new GuiOptionalFluidSlot(config, container, idx, idx, y - 2, 8, 29, x, y));
                }
            }
        }
    }
    
    @Override
    protected void addButtons() {
        this.field_146292_n.add(this.priority = new GuiTabButton(this.field_147003_i + 154, this.field_147009_r, 66, GuiText.Priority.getLocal(), this.field_146296_j));
    }
    
    @Override
    protected String getBackground() {
        return "guis/storagebus.png";
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        if (btn == this.priority) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(GuiBridge.GUI_PRIORITY));
        }
    }
    
    @Override
    protected GuiText getName() {
        return GuiText.FluidFormationPlane;
    }
}
