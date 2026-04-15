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
import appeng.fluids.util.IAEFluidTank;
import appeng.core.localization.GuiText;
import appeng.fluids.client.gui.widgets.GuiFluidSlot;
import appeng.fluids.client.gui.widgets.GuiFluidTank;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.fluids.container.ContainerFluidInterface;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiTabButton;
import appeng.fluids.helper.IFluidInterfaceHost;
import appeng.client.gui.implementations.GuiUpgradeable;

public class GuiFluidInterface extends GuiUpgradeable
{
    public static final int ID_BUTTON_TANK = 222;
    private final IFluidInterfaceHost host;
    private GuiTabButton priority;
    
    public GuiFluidInterface(final InventoryPlayer ip, final IFluidInterfaceHost te) {
        super(new ContainerFluidInterface(ip, te));
        this.field_147000_g = 231;
        this.host = te;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        final IAEFluidTank configFluids = this.host.getDualityFluidInterface().getConfig();
        final IAEFluidTank fluidTank = this.host.getDualityFluidInterface().getTanks();
        for (int i = 0; i < 6; ++i) {
            final GuiFluidTank guiTank = new GuiFluidTank(fluidTank, i, 6 + i, this.getGuiLeft() + 35 + 18 * i, this.getGuiTop() + 53, 16, 68);
            this.field_146292_n.add(guiTank);
            this.guiSlots.add(new GuiFluidSlot(configFluids, i, i, 35 + 18 * i, 35));
        }
        this.priority = new GuiTabButton(this.getGuiLeft() + 154, this.getGuiTop(), 66, GuiText.Priority.getLocal(), this.field_146296_j);
        this.field_146292_n.add(this.priority);
    }
    
    @Override
    protected void addButtons() {
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.FluidInterface.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.Config.getLocal(), 35, 24, 4210752);
        this.field_146289_q.func_78276_b(GuiText.StoredFluids.getLocal(), 35, 125, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.bindTexture("guis/interfacefluid.png");
        this.func_73729_b(offsetX, offsetY, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        if (btn == this.priority) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(GuiBridge.GUI_PRIORITY));
        }
    }
    
    @Override
    protected boolean drawUpgrades() {
        return false;
    }
}
