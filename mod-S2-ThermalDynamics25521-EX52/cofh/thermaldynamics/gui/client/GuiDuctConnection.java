// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.client;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import cofh.core.gui.element.ElementBase;
import cofh.api.tileentity.IRedstoneControl;
import cofh.core.gui.element.tab.TabRedstoneControl;
import cofh.core.gui.element.tab.TabBase;
import cofh.core.gui.element.tab.TabInfo;
import cofh.core.util.helpers.StringHelper;
import cofh.thermaldynamics.duct.attachments.filter.FilterLogic;
import net.minecraft.inventory.Container;
import cofh.core.gui.element.ElementButton;
import cofh.thermaldynamics.gui.container.ContainerDuctConnection;
import cofh.thermaldynamics.duct.attachments.ConnectionBase;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.GuiContainerCore;

public class GuiDuctConnection extends GuiContainerCore
{
    static final String TEX_PATH = "thermaldynamics:textures/gui/connection.png";
    static final ResourceLocation TEXTURE;
    public String myInfo;
    InventoryPlayer inventory;
    ConnectionBase conBase;
    ContainerDuctConnection container;
    public ElementButton[] flagButtons;
    public ElementButton[] levelButtons;
    boolean isItemServo;
    boolean isAdvItemFilter;
    public ElementButton decStackSize;
    public ElementButton incStackSize;
    public ElementButton decRetainSize;
    public ElementButton incRetainSize;
    int minStackSize;
    int maxStackSize;
    int minRetainSize;
    int maxRetainSize;
    public int buttonSize;
    private static final int[][] levelButtonPos;
    private static final int[][] flagButtonsPos;
    
    public GuiDuctConnection(final InventoryPlayer inventory, final ConnectionBase conBase) {
        super((Container)new ContainerDuctConnection(inventory, conBase), GuiDuctConnection.TEXTURE);
        this.myInfo = "";
        this.flagButtons = new ElementButton[0];
        this.levelButtons = new ElementButton[FilterLogic.defaultLevels.length];
        this.conBase = conBase;
        this.inventory = inventory;
        this.container = (ContainerDuctConnection)this.field_147002_h;
        this.name = conBase.getName();
        this.field_147000_g = 204;
        this.isItemServo = (conBase.isServo() && conBase.getFilter().isItem());
        this.isAdvItemFilter = (conBase.allowDuctConnection() && conBase.filter.canAlterFlag(3));
        final String info = conBase.getInfo();
        if (info != null) {
            this.generateInfo(info);
        }
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        if (!this.myInfo.isEmpty()) {
            this.myInfo = this.myInfo + "\n\n" + StringHelper.localize("tab.thermaldynamics.conChange");
            this.addTab((TabBase)new TabInfo((GuiContainerCore)this, this.myInfo));
        }
        if (this.conBase.canAlterRS()) {
            this.addTab((TabBase)new TabRedstoneControl((GuiContainerCore)this, (IRedstoneControl)this.conBase));
        }
        final int[] flagNums = this.container.filter.validFlags();
        this.flagButtons = new ElementButton[this.container.filter.numFlags()];
        final int[] levelNums = this.container.filter.getValidLevels();
        this.levelButtons = new ElementButton[FilterLogic.defaultLevels.length];
        final int buttonNo = flagNums.length + levelNums.length;
        if (buttonNo != 0) {
            this.buttonSize = 20;
            final int button_offset = this.buttonSize + 6;
            final int x0 = this.field_146999_f / 2 - buttonNo * (button_offset / 2) + 3;
            final int y0 = this.container.gridY0 + this.container.gridHeight * 18 + 8;
            for (int i = 0; i < flagNums.length; ++i) {
                final int j = flagNums[i];
                this.addElement((ElementBase)(this.flagButtons[j] = new ElementButton((GuiContainerCore)this, x0 + button_offset * i, y0, this.container.filter.flagType(j), GuiDuctConnection.flagButtonsPos[j][0], GuiDuctConnection.flagButtonsPos[j][1], GuiDuctConnection.flagButtonsPos[j][0], GuiDuctConnection.flagButtonsPos[j][1] + this.buttonSize, GuiDuctConnection.flagButtonsPos[j][0], GuiDuctConnection.flagButtonsPos[j][1] + this.buttonSize * 2, this.buttonSize, this.buttonSize, "thermaldynamics:textures/gui/connection.png")));
            }
            for (int i = 0; i < levelNums.length; ++i) {
                final int j = levelNums[i];
                this.addElement((ElementBase)(this.levelButtons[j] = new ElementButton((GuiContainerCore)this, x0 + button_offset * (i + flagNums.length), y0, FilterLogic.levelNames[j], GuiDuctConnection.levelButtonPos[j][0], GuiDuctConnection.levelButtonPos[j][1], GuiDuctConnection.levelButtonPos[j][0], GuiDuctConnection.levelButtonPos[j][1] + this.buttonSize, this.buttonSize, this.buttonSize, "thermaldynamics:textures/gui/connection.png")));
            }
        }
        this.decStackSize = new ElementButton((GuiContainerCore)this, 137, 57, "DecStackSize", 216, 120, 216, 134, 216, 148, 14, 14, "thermaldynamics:textures/gui/connection.png").setToolTip("info.thermaldynamics.servo.decStackSize");
        this.incStackSize = new ElementButton((GuiContainerCore)this, 153, 57, "IncStackSize", 230, 120, 230, 134, 230, 148, 14, 14, "thermaldynamics:textures/gui/connection.png").setToolTip("info.thermaldynamics.servo.incStackSize");
        this.decRetainSize = new ElementButton((GuiContainerCore)this, 137, 28, "DecRetainSize", 216, 120, 216, 134, 216, 148, 14, 14, "thermaldynamics:textures/gui/connection.png").setToolTip("info.thermaldynamics.filter.decRetainSize");
        this.incRetainSize = new ElementButton((GuiContainerCore)this, 153, 28, "IncRetainSize", 230, 120, 230, 134, 230, 148, 14, 14, "thermaldynamics:textures/gui/connection.png").setToolTip("info.thermaldynamics.filter.incRetainSize");
        if (this.isAdvItemFilter) {
            this.addElement((ElementBase)this.decRetainSize);
            this.addElement((ElementBase)this.incRetainSize);
            this.minRetainSize = FilterLogic.minLevels[this.conBase.filter.type][3];
            this.maxRetainSize = FilterLogic.maxLevels[this.conBase.filter.type][3];
        }
        if (this.isItemServo) {
            this.addElement((ElementBase)this.decStackSize);
            this.addElement((ElementBase)this.incStackSize);
            this.minStackSize = FilterLogic.minLevels[this.conBase.filter.type][0];
            this.maxStackSize = FilterLogic.maxLevels[this.conBase.filter.type][0];
        }
        this.setButtons();
    }
    
    private void setButtons() {
        for (int i = 0; i < this.flagButtons.length; ++i) {
            if (this.flagButtons[i] != null) {
                final boolean b = this.container.filter.getFlag(i);
                final int x = GuiDuctConnection.flagButtonsPos[i][0] + (b ? this.buttonSize : 0);
                this.flagButtons[i].setSheetX(x);
                this.flagButtons[i].setHoverX(x);
                this.flagButtons[i].setToolTip("info.thermaldynamics.filter." + this.flagButtons[i].getName() + (b ? ".on" : ".off"));
            }
        }
        for (int i = 0; i < this.levelButtons.length; ++i) {
            if (this.levelButtons[i] != null) {
                final int level = this.container.filter.getLevel(i);
                final int x = GuiDuctConnection.levelButtonPos[i][0] + level * this.buttonSize;
                this.levelButtons[i].setSheetX(x);
                this.levelButtons[i].setHoverX(x);
                this.levelButtons[i].setToolTip("info.thermaldynamics.filter." + this.levelButtons[i].getName() + "." + level);
            }
        }
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        if (this.isAdvItemFilter) {
            final int qty = this.conBase.filter.getLevel(3);
            if (qty > this.minRetainSize) {
                this.decRetainSize.setActive();
            }
            else {
                this.decRetainSize.setDisabled();
            }
            if (qty < this.maxRetainSize) {
                this.incRetainSize.setActive();
            }
            else {
                this.incRetainSize.setDisabled();
            }
        }
        if (this.isItemServo) {
            final int qty = this.conBase.filter.getLevel(0);
            if (qty > this.minStackSize) {
                this.decStackSize.setActive();
            }
            else {
                this.decStackSize.setDisabled();
            }
            if (qty < this.maxStackSize) {
                this.incStackSize.setActive();
            }
            else {
                this.incStackSize.setDisabled();
            }
        }
        this.setButtons();
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        for (int i = 0; i < this.flagButtons.length; ++i) {
            final ElementButton button = this.flagButtons[i];
            if (button != null && button.getName().equals(buttonName)) {
                if (this.container.filter.setFlag(i, !this.container.filter.getFlag(i))) {
                    if (this.container.filter.getFlag(i)) {
                        playClickSound(0.8f);
                    }
                    else {
                        playClickSound(0.6f);
                    }
                }
                this.setButtons();
                return;
            }
        }
        for (int i = 0; i < this.levelButtons.length; ++i) {
            final ElementButton button = this.levelButtons[i];
            if (button != null && button.getName().equals(buttonName)) {
                if (mouseButton == 0) {
                    this.container.filter.incLevel(i);
                    playClickSound(0.8f);
                }
                else if (mouseButton == 1) {
                    this.container.filter.decLevel(i);
                    playClickSound(0.6f);
                }
                this.setButtons();
                return;
            }
        }
        int change = 1;
        float pitch = 0.7f;
        if (GuiScreen.func_146272_n()) {
            change = 16;
            pitch = 0.9f;
            if (mouseButton == 1) {
                change = 4;
                pitch = 0.8f;
            }
        }
        if (buttonName.equalsIgnoreCase("DecStackSize")) {
            this.container.filter.decLevel(0, change, false);
            pitch -= 0.1f;
        }
        else if (buttonName.equalsIgnoreCase("IncStackSize")) {
            this.container.filter.incLevel(0, change, false);
            pitch += 0.1f;
        }
        if (buttonName.equalsIgnoreCase("DecRetainSize")) {
            this.container.filter.decLevel(3, change, false);
            pitch -= 0.1f;
        }
        else if (buttonName.equalsIgnoreCase("IncRetainSize")) {
            this.container.filter.incLevel(3, change, false);
            pitch += 0.1f;
        }
        playClickSound(pitch);
    }
    
    protected void func_146979_b(final int x, final int y) {
        if (this.isAdvItemFilter) {
            int xQty = 146;
            final int qty = this.conBase.filter.getLevel(3);
            if (qty == 0) {
                xQty -= 9;
                this.field_146289_q.func_78276_b(StringHelper.localize("info.thermaldynamics.filter.zeroRetainSize"), xQty, 18, 4210752);
            }
            else {
                if (qty < 10) {
                    xQty += 6;
                }
                else if (qty >= 100) {
                    xQty -= 3;
                }
                this.field_146289_q.func_78276_b("" + qty, xQty, 18, 4210752);
            }
        }
        if (this.isItemServo) {
            int xQty = 146;
            final int qty = this.conBase.filter.getLevel(0);
            if (qty < 10) {
                xQty += 6;
            }
            this.field_146289_q.func_78276_b("" + qty, xQty, 46, 4210752);
        }
        super.func_146979_b(x, y);
    }
    
    protected void func_146976_a(final float partialTick, final int x, final int y) {
        super.func_146976_a(partialTick, x, y);
        this.drawSlots();
    }
    
    private void drawSlots() {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.bindTexture(GuiDuctConnection.TEXTURE);
        final int x0 = this.container.gridX0 - 1;
        final int y0 = this.container.gridY0 - 1;
        final int w = this.container.gridWidth * 18;
        final int h = this.container.gridHeight * 18;
        final int x2 = x0 + w;
        final int y2 = y0 + h;
        for (int dx = x0; dx < x2; dx += 162) {
            for (int dy = y0; dy < y2; dy += 54) {
                final int dw = Math.min(x2 - dx, 162);
                final int dh = Math.min(y2 - dy, 54);
                this.func_73729_b(this.field_147003_i + dx, this.field_147009_r + dy, 7, 122, dw, dh);
            }
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("thermaldynamics:textures/gui/connection.png");
        levelButtonPos = new int[][] { { -1, -1 }, { 0, 204 }, { 80, 204 } };
        flagButtonsPos = new int[][] { { 176, 0 }, { 176, 60 }, { 216, 0 }, { 216, 60 }, { 176, 120 }, { 216, 120 }, { 176, 180 }, { 216, 180 } };
    }
}
