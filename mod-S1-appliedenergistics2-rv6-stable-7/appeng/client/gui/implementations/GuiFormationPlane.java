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
import appeng.core.localization.GuiText;
import appeng.api.config.FuzzyMode;
import appeng.api.config.YesNo;
import appeng.api.config.Settings;
import appeng.container.implementations.ContainerUpgradeable;
import appeng.container.implementations.ContainerFormationPlane;
import appeng.parts.automation.PartFormationPlane;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.client.gui.widgets.GuiImgButton;
import appeng.client.gui.widgets.GuiTabButton;

public class GuiFormationPlane extends GuiUpgradeable
{
    private GuiTabButton priority;
    private GuiImgButton placeMode;
    
    public GuiFormationPlane(final InventoryPlayer inventoryPlayer, final PartFormationPlane te) {
        super(new ContainerFormationPlane(inventoryPlayer, te));
        this.field_147000_g = 251;
    }
    
    @Override
    protected void addButtons() {
        this.placeMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 28, Settings.PLACE_BLOCK, YesNo.YES);
        this.fuzzyMode = new GuiImgButton(this.field_147003_i - 18, this.field_147009_r + 48, Settings.FUZZY_MODE, FuzzyMode.IGNORE_ALL);
        this.field_146292_n.add(this.priority = new GuiTabButton(this.field_147003_i + 154, this.field_147009_r, 66, GuiText.Priority.getLocal(), this.field_146296_j));
        this.field_146292_n.add(this.placeMode);
        this.field_146292_n.add(this.fuzzyMode);
    }
    
    @Override
    public void drawFG(final int offsetX, final int offsetY, final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(this.getGuiDisplayName(GuiText.FormationPlane.getLocal()), 8, 6, 4210752);
        this.field_146289_q.func_78276_b(GuiText.inventory.getLocal(), 8, this.field_147000_g - 96 + 3, 4210752);
        if (this.fuzzyMode != null) {
            this.fuzzyMode.set(this.cvb.getFuzzyMode());
        }
        if (this.placeMode != null) {
            this.placeMode.set(((ContainerFormationPlane)this.cvb).getPlaceMode());
        }
    }
    
    @Override
    protected String getBackground() {
        return "guis/storagebus.png";
    }
    
    @Override
    protected void func_146284_a(final GuiButton btn) throws IOException {
        super.func_146284_a(btn);
        final boolean backwards = Mouse.isButtonDown(1);
        if (btn == this.priority) {
            NetworkHandler.instance().sendToServer(new PacketSwitchGuis(GuiBridge.GUI_PRIORITY));
        }
        else if (btn == this.placeMode) {
            NetworkHandler.instance().sendToServer(new PacketConfigButton(this.placeMode.getSetting(), backwards));
        }
    }
}
