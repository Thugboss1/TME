// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.client;

import java.util.ArrayList;
import cofh.core.network.PacketTileInfo;
import cofh.core.network.PacketBase;
import cofh.core.network.PacketHandler;
import cofh.core.util.helpers.StringHelper;
import org.lwjgl.input.Mouse;
import cofh.core.gui.element.ElementBase;
import cofh.thermaldynamics.duct.entity.DuctUnitTransport;
import net.minecraft.inventory.Container;
import cofh.core.gui.element.ElementButtonManaged;
import cofh.core.gui.element.listbox.SliderVertical;
import cofh.thermaldynamics.gui.element.ElementDirectoryButton;
import net.minecraft.util.ResourceLocation;
import cofh.thermaldynamics.gui.container.ContainerTransport;
import cofh.core.gui.GuiContainerCore;

public class GuiTransport extends GuiContainerCore
{
    final ContainerTransport container;
    public static final String TEX_PATH = "thermaldynamics:textures/gui/transport.png";
    static final ResourceLocation TEXTURE;
    ElementDirectoryButton[] directoryButtons;
    SliderVertical vertical;
    public ElementButtonManaged buttonConfig;
    public int x0;
    public int y0;
    public static final int NUM_ENTRIES = 7;
    public static final int BUTTON_WIDTH = 155;
    public static final int BUTTON_HEIGHT = 22;
    public static final int BUTTON_OFFSET = 1;
    public static final int GUI_BUTTON_X0_BASE = 0;
    public static final int GUI_BUTTON_Y0_BASE = 204;
    public static final int GUI_BUTTON_X0_HOVER = 0;
    public static final int GUI_BUTTON_Y0_HOVER = 226;
    static final int SLIDER_WIDTH = 6;
    
    public GuiTransport(final ContainerTransport container) {
        super((Container)container, GuiTransport.TEXTURE);
        this.container = container;
        this.field_147000_g = 204;
        this.drawInventory = false;
        this.drawTitle = true;
        this.name = "gui.thermaldynamics.transport.name";
    }
    
    public GuiTransport(final DuctUnitTransport transportDuct) {
        this(new ContainerTransport(transportDuct));
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.x0 = (this.field_146999_f - 155) / 2 - 6;
        this.y0 = this.getFontRenderer().field_78288_b + 28;
        (this.vertical = new SliderVertical((GuiContainerCore)this, this.field_146999_f - 6 - 6, this.y0, 6, 160, 10)).setVisible(false);
        this.addElement((ElementBase)this.vertical);
        this.directoryButtons = new ElementDirectoryButton[7];
        for (int i = 0; i < 7; ++i) {
            this.addElement((ElementBase)(this.directoryButtons[i] = new ElementDirectoryButton(i, this, this.x0, this.y0)));
        }
        Mouse.setCursorPosition((this.directoryButtons[0].getPosX() + (this.directoryButtons[0].getWidth() >> 1) + this.field_147003_i) * this.field_146297_k.field_71443_c / this.field_146294_l, (this.field_146295_m - (1 + this.directoryButtons[0].getPosY() + (this.directoryButtons[0].getHeight() >> 1) + this.field_147009_r + 1)) * this.field_146297_k.field_71440_d / this.field_146295_m);
        final String configText = StringHelper.localize("gui.thermaldynamics.transport.config");
        final int stringWidth = this.getFontRenderer().func_78256_a(configText);
        this.addElement((ElementBase)(this.buttonConfig = new ElementButtonManaged(this, this.field_146999_f - 12 - stringWidth, 16, stringWidth + 8, 16, configText) {
            public void onClick() {
                final PacketTileInfo myPayload = GuiTransport.this.container.transportDuct.newPacketTileInfo();
                myPayload.addByte(3);
                PacketHandler.sendToServer((PacketBase)myPayload);
            }
        }));
    }
    
    protected void func_146979_b(final int x, final int y) {
        super.func_146979_b(x, y);
        final DirectoryEntry directoryEntry = this.container.directoryEntry;
        if (directoryEntry != null) {
            final int dy = 15;
            final int by = (directoryEntry.icon != null) ? 22 : 0;
            final String text = this.getFontRenderer().func_78269_a(directoryEntry.getName(), this.field_146999_f - this.buttonConfig.getWidth() - 16 - by);
            this.getFontRenderer().func_78276_b(text, this.x0 + by + 4, dy + 7, 4210752);
            if (directoryEntry.icon != null) {
                this.drawItemStack(directoryEntry.icon, this.x0 + 3, dy + 3, false, (String)null);
            }
        }
        final ArrayList<DirectoryEntry> directory = this.container.directory;
        if (directory == null) {
            this.field_146289_q.func_78276_b(StringHelper.localize("gui.thermaldynamics.transport.waiting"), this.getCenteredOffset(StringHelper.localize("gui.thermaldynamics.transport.waiting")), this.field_147000_g / 2, 4210752);
        }
        else if (directory.isEmpty()) {
            this.field_146289_q.func_78276_b(StringHelper.localize("gui.thermaldynamics.transport.noDest"), this.getCenteredOffset(StringHelper.localize("gui.thermaldynamics.transport.noDest")), this.field_147000_g / 2, 4210752);
        }
    }
    
    public void goToDest(final DirectoryEntry directoryEntry) {
        this.container.transportDuct.sendRequest(directoryEntry.x, directoryEntry.y, directoryEntry.z);
    }
    
    protected void updateElementInformation() {
        final ArrayList<DirectoryEntry> directory = this.container.directory;
        if (directory == null) {
            return;
        }
        final boolean needSlider = directory.size() > 7;
        final int additionalEntries = directory.size() - 7;
        this.vertical.setVisible(needSlider);
        this.vertical.setLimits(0, needSlider ? additionalEntries : 0);
        this.x0 = (this.field_146999_f - 155) / 2 - (needSlider ? 6 : 0);
        final int offset = this.vertical.getValue();
        for (int i = 0; i < this.directoryButtons.length; ++i) {
            final int index = offset + i;
            this.directoryButtons[i].setPosX(this.x0);
            this.directoryButtons[i].setEntry((index >= directory.size()) ? null : directory.get(index));
        }
    }
    
    protected boolean onMouseWheel(final int mouseX, final int mouseY, final int wheelMovement) {
        return this.vertical.isVisible() && this.vertical.onMouseWheel(mouseX, mouseY, wheelMovement);
    }
    
    static {
        TEXTURE = new ResourceLocation("thermaldynamics:textures/gui/transport.png");
    }
}
