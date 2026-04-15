// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.storage;

import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.gui.GuiScreen;
import cofh.core.gui.element.ElementSimple;
import cofh.core.gui.element.ElementBase;
import cofh.core.gui.element.ElementEnergyStored;
import cofh.core.gui.element.tab.TabInfo;
import cofh.api.core.ISecurable;
import cofh.core.gui.element.tab.TabSecurity;
import cofh.api.tileentity.IReconfigurableSides;
import cofh.core.gui.element.tab.TabConfiguration;
import cofh.api.tileentity.IRedstoneControl;
import cofh.core.gui.element.tab.TabRedstoneControl;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.inventory.Container;
import cofh.core.gui.container.ContainerTileAugmentable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import cofh.core.gui.element.tab.TabBase;
import java.util.UUID;
import cofh.thermalexpansion.block.storage.TileCell;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.GuiContainerCore;

public class GuiCell extends GuiContainerCore
{
    public static final String TEX_PATH = "thermalexpansion:textures/gui/storage/cell.png";
    public static final ResourceLocation TEXTURE;
    protected TileCell baseTile;
    protected UUID playerName;
    protected TabBase redstoneTab;
    protected TabBase configTab;
    protected TabBase securityTab;
    private ElementButton decRecv;
    private ElementButton incRecv;
    private ElementButton decSend;
    private ElementButton incSend;
    
    public GuiCell(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerTileAugmentable(inventory, tile), GuiCell.TEXTURE);
        this.baseTile = (TileCell)tile;
        this.name = this.baseTile.func_70005_c_();
        this.playerName = SecurityHelper.getID(inventory.field_70458_d);
        this.generateInfo("tab.thermalexpansion.storage.cell");
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.redstoneTab = this.addTab((TabBase)new TabRedstoneControl((GuiContainerCore)this, (IRedstoneControl)this.baseTile));
        this.configTab = this.addTab((TabBase)new TabConfiguration((GuiContainerCore)this, (IReconfigurableSides)this.baseTile));
        (this.securityTab = this.addTab((TabBase)new TabSecurity((GuiContainerCore)this, (ISecurable)this.baseTile, this.playerName))).setVisible(this.baseTile.enableSecurity() && this.baseTile.isSecured());
        if (!this.myInfo.isEmpty()) {
            this.addTab((TabBase)new TabInfo((GuiContainerCore)this, this.myInfo));
        }
        this.addElement((ElementBase)new ElementEnergyStored((GuiContainerCore)this, 80, 18, this.baseTile.getEnergyStorage()).setInfinite(this.baseTile.isCreative));
        final ElementSimple infoInput = (ElementSimple)new ElementSimple((GuiContainerCore)this, 33, 16).setToolTip("info.cofh.input").setSize(20, 20).setTexture("cofh:textures/gui/elements/info_input.png", 20, 20);
        final ElementSimple infoOutput = (ElementSimple)new ElementSimple((GuiContainerCore)this, 123, 16).setToolTip("info.cofh.output").setSize(20, 20).setTexture("cofh:textures/gui/elements/info_output.png", 20, 20);
        this.addElement((ElementBase)infoInput);
        this.addElement((ElementBase)infoOutput);
        this.decRecv = new ElementButton((GuiContainerCore)this, 28, 56, "DecRecv", 176, 0, 176, 14, 176, 28, 14, 14, "thermalexpansion:textures/gui/storage/cell.png").setToolTipLocalized(true);
        this.incRecv = new ElementButton((GuiContainerCore)this, 44, 56, "IncRecv", 190, 0, 190, 14, 190, 28, 14, 14, "thermalexpansion:textures/gui/storage/cell.png").setToolTipLocalized(true);
        this.decSend = new ElementButton((GuiContainerCore)this, 118, 56, "DecSend", 176, 0, 176, 14, 176, 28, 14, 14, "thermalexpansion:textures/gui/storage/cell.png").setToolTipLocalized(true);
        this.incSend = new ElementButton((GuiContainerCore)this, 134, 56, "IncSend", 190, 0, 190, 14, 190, 28, 14, 14, "thermalexpansion:textures/gui/storage/cell.png").setToolTipLocalized(true);
        this.addElement((ElementBase)this.decRecv);
        this.addElement((ElementBase)this.incRecv);
        this.addElement((ElementBase)this.decSend);
        this.addElement((ElementBase)this.incSend);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (!this.baseTile.canAccess()) {
            this.field_146297_k.field_71439_g.func_71053_j();
        }
        this.redstoneTab.setVisible(this.baseTile.hasRedstoneControl());
        this.securityTab.setVisible(this.baseTile.enableSecurity() && this.baseTile.isSecured());
    }
    
    protected void updateElementInformation() {
        super.updateElementInformation();
        int change;
        int change2;
        if (GuiScreen.func_146272_n()) {
            change = 1000;
            change2 = 100;
            if (GuiScreen.func_146271_m()) {
                change *= 10;
                change2 *= 10;
            }
        }
        else if (GuiScreen.func_146271_m()) {
            change = 5;
            change2 = 1;
        }
        else {
            change = 50;
            change2 = 10;
        }
        if (this.baseTile.amountRecv > 0) {
            this.decRecv.setActive();
            this.decRecv.setToolTip(StringHelper.localize("gui.thermalexpansion.storage.cell.decRecv") + " " + StringHelper.formatNumber((long)change) + "/" + StringHelper.formatNumber((long)change2));
        }
        else {
            this.decRecv.setDisabled();
            this.decRecv.clearToolTip();
        }
        if (this.baseTile.amountRecv < TileCell.RECV[this.baseTile.getLevel()]) {
            this.incRecv.setActive();
            this.incRecv.setToolTip(StringHelper.localize("gui.thermalexpansion.storage.cell.incRecv") + " " + StringHelper.formatNumber((long)change) + "/" + StringHelper.formatNumber((long)change2));
        }
        else {
            this.incRecv.setDisabled();
            this.incRecv.clearToolTip();
        }
        if (this.baseTile.amountSend > 0) {
            this.decSend.setActive();
            this.decSend.setToolTip(StringHelper.localize("gui.thermalexpansion.storage.cell.decSend") + " " + StringHelper.formatNumber((long)change) + "/" + StringHelper.formatNumber((long)change2));
        }
        else {
            this.decSend.setDisabled();
            this.decSend.clearToolTip();
        }
        if (this.baseTile.amountSend < TileCell.SEND[this.baseTile.getLevel()]) {
            this.incSend.setActive();
            this.incSend.setToolTip(StringHelper.localize("gui.thermalexpansion.storage.cell.incSend") + " " + StringHelper.formatNumber((long)change) + "/" + StringHelper.formatNumber((long)change2));
        }
        else {
            this.incSend.setDisabled();
            this.incSend.clearToolTip();
        }
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        int change;
        float pitch;
        if (GuiScreen.func_146272_n()) {
            change = 1000;
            pitch = 0.9f;
            if (mouseButton == 1) {
                change = 100;
                pitch = 0.8f;
            }
            if (GuiScreen.func_146271_m()) {
                change *= 10;
            }
        }
        else if (GuiScreen.func_146271_m()) {
            change = 5;
            pitch = 0.5f;
            if (mouseButton == 1) {
                change = 1;
                pitch = 0.4f;
            }
        }
        else {
            change = 50;
            pitch = 0.7f;
            if (mouseButton == 1) {
                change = 10;
                pitch = 0.6f;
            }
        }
        final int curReceive = this.baseTile.amountRecv;
        final int curSend = this.baseTile.amountSend;
        switch (buttonName) {
            case "DecRecv": {
                final TileCell baseTile = this.baseTile;
                baseTile.amountRecv -= change;
                pitch -= 0.1f;
                break;
            }
            case "IncRecv": {
                final TileCell baseTile2 = this.baseTile;
                baseTile2.amountRecv += change;
                pitch += 0.1f;
                break;
            }
            case "DecSend": {
                final TileCell baseTile3 = this.baseTile;
                baseTile3.amountSend -= change;
                pitch -= 0.1f;
                break;
            }
            case "IncSend": {
                final TileCell baseTile4 = this.baseTile;
                baseTile4.amountSend += change;
                pitch += 0.1f;
                break;
            }
        }
        playClickSound(pitch);
        this.baseTile.sendModePacket();
        this.baseTile.amountRecv = curReceive;
        this.baseTile.amountSend = curSend;
    }
    
    protected void func_146979_b(final int x, final int y) {
        final String recv = StringHelper.formatNumber((long)this.baseTile.amountRecv) + " RF/t";
        final String send = StringHelper.formatNumber((long)this.baseTile.amountSend) + " RF/t";
        this.field_146289_q.func_78276_b(recv, this.getCenteredOffset(recv, 43), 42, 4210752);
        this.field_146289_q.func_78276_b(send, this.getCenteredOffset(send, 133), 42, 4210752);
        super.func_146979_b(x, y);
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalexpansion:textures/gui/storage/cell.png");
    }
}
