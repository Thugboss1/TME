// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.implementations;

import net.minecraft.item.ItemStack;
import java.io.IOException;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketConfigButton;
import appeng.core.sync.network.NetworkHandler;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.GuiButton;
import appeng.api.definitions.IDefinitions;
import appeng.api.AEApi;
import appeng.core.localization.GuiText;
import appeng.api.config.OperationMode;
import appeng.api.config.FullnessMode;
import appeng.api.config.RedstoneMode;
import appeng.api.config.Settings;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.container.implementations.ContainerIOPort;
import appeng.tile.storage.TileIOPort;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;

public class GuiIOPort extends GuiUpgradeable
{
    private GuiImgButton fullMode;
    private GuiImgButton operationMode;
    
    public GuiIOPort(final InventoryPlayer inventoryPlayer, final TileIOPort te) {
        super(new ContainerIOPort(inventoryPlayer, te));
        this.field_147000_g = 166;
    }
    
    @Override
    protected void addButtons() {
        this.redstoneMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 28, Settings.REDSTONE_CONTROLLED, RedstoneMode.IGNORE);
        this.fullMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 8, Settings.FULLNESS_MODE, FullnessMode.EMPTY);
        this.operationMode = new GuiImgButton(this.field_147003_i + 80, this.field_147009_r + 17, Settings.OPERATION_MODE, OperationMode.EMPTY);
        this.field_146292_n.add(this.operationMode);
        this.field_146292_n.add(this.redstoneMode);
        this.field_146292_n.add(this.fullMode);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.IOPort.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
        if (this.redstoneMode != null) {
            this.redstoneMode.set(this.cvb.getRedStoneMode());
        }
        if (this.operationMode != null) {
            this.operationMode.set(((ContainerIOPort)this.cvb).getOperationMode());
        }
        if (this.fullMode != null) {
            this.fullMode.set(((ContainerIOPort)this.cvb).getFullMode());
        }
    }
    
    @Override
    public void drawBG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        super.drawBG(offsetX, offsetY, mouseX, mouseY);
        final IDefinitions definitions = AEApi.instance().definitions();
        definitions.items().cell1k().maybeStack(1).ifPresent(cell1kStack -> this.drawItem(offsetX + 66 - 8, offsetY + 17, cell1kStack));
        definitions.blocks().drive().maybeStack(1).ifPresent(driveStack -> this.drawItem(offsetX + 94 + 8, offsetY + 17, driveStack));
    }
    
    @Override
    protected String getBackground() {
        return "guis/io_port.png";
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean backwards = Mouse.isButtonDown(1);
        if (btn == this.fullMode) {
            NetworkHandler.instance().sendToServer(new PacketConfigButton(this.fullMode.getSetting(), backwards));
        }
        if (btn == this.operationMode) {
            NetworkHandler.instance().sendToServer(new PacketConfigButton(this.operationMode.getSetting(), backwards));
        }
    }
}
