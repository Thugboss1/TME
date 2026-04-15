// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import java.io.IOException;
import appeng.core.sync.packets.PacketConfigButton;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketSwitchGuis;
import appeng.core.sync.GuiBridge;
import appeng.core.sync.network.NetworkHandler;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiButton;
import appeng.api.config.YesNo;
import appeng.api.config.Settings;
import appeng.core.localization.GuiText;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.container.implementations.ContainerInterface;
import appeng.helpers.IInterfaceHost;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiToggleButton;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.client.gui.widgets.GuiTabButton;

public class GuiInterface extends GuiUpgradeable
{
    private GuiTabButton priority;
    private GuiImgButton BlockMode;
    private GuiToggleButton interfaceMode;
    
    public GuiInterface(final InventoryPlayer inventoryPlayer, final IInterfaceHost te) {
        super(new ContainerInterface(inventoryPlayer, te));
        this.field_147000_g = 211;
    }
    
    @Override
    protected void addButtons() {
        this.priority = new GuiTabButton(this.field_147003_i + 154, this.field_147009_r, 66, GuiText.Priority.getLocal(), this.field_146296_j);
        this.field_146292_n.add(this.priority);
        this.BlockMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 8, Settings.BLOCK, YesNo.NO);
        this.field_146292_n.add(this.BlockMode);
        this.interfaceMode = new GuiToggleButton(this.field_147003_i - 18, this.field_147009_r + 26, 84, 85, GuiText.InterfaceTerminal.getLocal(), GuiText.InterfaceTerminalHint.getLocal());
        this.field_146292_n.add(this.interfaceMode);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        if (this.BlockMode != null) {
            this.BlockMode.set(((ContainerInterface)this.cvb).getBlockingMode());
        }
        if (this.interfaceMode != null) {
            this.interfaceMode.setState(((ContainerInterface)this.cvb).getInterfaceTerminalMode() == YesNo.YES);
        }
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.Interface.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.Config.getLocal(), 8, 24, 4210752);
        this.field_146289_q.func_78276_b(GuiText.StoredItems.getLocal(), 8, 73, 4210752);
        this.field_146289_q.func_78276_b(GuiText.Patterns.getLocal(), 8, 86, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
    }
    
    @Override
    protected String getBackground() {
        return "guis/interface.png";
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean backwards = Mouse.isButtonDown(1);
        if (btn == this.priority) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(GuiBridge.GUI_PRIORITY));
        }
        if (btn == this.interfaceMode) {
            NetworkHandler.instance().sendToServer(new PacketConfigButton(Settings.INTERFACE_TERMINAL, backwards));
        }
        if (btn == this.BlockMode) {
            NetworkHandler.instance().sendToServer(new PacketConfigButton(this.BlockMode.getSetting(), backwards));
        }
    }
}
