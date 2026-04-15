// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.gui.client;

import cofh.thermalfoundation.network.PacketTFBase;
import cofh.core.gui.element.ElementBase;
import cofh.core.gui.element.tab.TabInfo;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalfoundation.gui.container.ContainerLexiconTransmute;
import cofh.core.gui.element.ElementButton;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.GuiContainerCore;

public class GuiLexiconTransmute extends GuiContainerCore
{
    private static final String TEX_PATH = "thermalfoundation:textures/gui/lexicon_transmute.png";
    private static final ResourceLocation TEXTURE;
    ElementButton prevOre;
    ElementButton nextOre;
    ElementButton prevName;
    ElementButton nextName;
    ElementButton transmute;
    ContainerLexiconTransmute lexicon;
    
    public GuiLexiconTransmute(final InventoryPlayer inventory, final ContainerLexiconTransmute container) {
        super((Container)container);
        this.lexicon = container;
        this.texture = GuiLexiconTransmute.TEXTURE;
        this.name = "gui.thermalfoundation.lexicon.transmute";
        this.field_146291_p = false;
        this.drawTitle = false;
        this.drawInventory = false;
        this.field_146999_f = 206;
        this.field_147000_g = 204;
        this.myInfo = StringHelper.localize("tab.thermalfoundation.lexicon.transmute.0") + "\n\n" + StringHelper.localize("tab.thermalfoundation.lexicon.transmute.1");
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addTab(new TabInfo((GuiContainerCore)this, this.myInfo).setOffsets(12, 10));
        this.prevOre = new ElementButton((GuiContainerCore)this, 57, 31, "PrevOre", 206, 0, 206, 20, 206, 40, 20, 20, "thermalfoundation:textures/gui/lexicon_transmute.png").setToolTipLocalized(true);
        this.nextOre = new ElementButton((GuiContainerCore)this, 129, 31, "NextOre", 226, 0, 226, 20, 226, 40, 20, 20, "thermalfoundation:textures/gui/lexicon_transmute.png").setToolTipLocalized(true);
        this.prevName = new ElementButton((GuiContainerCore)this, 20, 81, "PrevName", 206, 0, 206, 20, 206, 40, 20, 20, "thermalfoundation:textures/gui/lexicon_transmute.png").setToolTipLocalized(true);
        this.nextName = new ElementButton((GuiContainerCore)this, 166, 81, "NextName", 226, 0, 226, 20, 226, 40, 20, 20, "thermalfoundation:textures/gui/lexicon_transmute.png").setToolTipLocalized(true);
        this.transmute = new ElementButton((GuiContainerCore)this, 83, 59, "Transmute", 206, 60, 206, 80, 206, 100, 40, 20, "thermalfoundation:textures/gui/lexicon_transmute.png").setToolTipLocalized(true);
        this.addElement((ElementBase)this.prevOre);
        this.addElement((ElementBase)this.nextOre);
        this.addElement((ElementBase)this.prevName);
        this.addElement((ElementBase)this.nextName);
        this.addElement((ElementBase)this.transmute);
    }
    
    protected void updateElementInformation() {
        if (this.lexicon.hasMultipleOres()) {
            this.prevOre.setActive();
            this.nextOre.setActive();
        }
        else {
            this.prevOre.setDisabled();
            this.nextOre.setDisabled();
        }
        if (this.lexicon.hasMultipleNames()) {
            this.prevName.setActive();
            this.nextName.setActive();
        }
        else {
            this.prevName.setDisabled();
            this.nextName.setDisabled();
        }
        if (this.lexicon.canTransmute()) {
            this.transmute.setActive();
        }
        else {
            this.transmute.setDisabled();
        }
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        switch (buttonName) {
            case "PrevOre": {
                PacketTFBase.sendLexiconTransmutePacketToServer(0);
                break;
            }
            case "NextOre": {
                PacketTFBase.sendLexiconTransmutePacketToServer(1);
                break;
            }
            case "PrevName": {
                PacketTFBase.sendLexiconTransmutePacketToServer(2);
                break;
            }
            case "NextName": {
                PacketTFBase.sendLexiconTransmutePacketToServer(3);
                break;
            }
            case "Transmute": {
                PacketTFBase.sendLexiconTransmutePacketToServer(4);
                break;
            }
        }
    }
    
    protected void func_146979_b(final int x, final int y) {
        this.field_146289_q.func_78276_b(StringHelper.localize(this.name), this.getCenteredOffset(StringHelper.localize(this.name)), 16, 14531357);
        if (this.lexicon != null) {
            final String oreName = this.lexicon.getOreName();
            if (!oreName.equals("Unknown")) {
                this.field_146289_q.func_78276_b(oreName, this.getCenteredOffset(oreName), 88, 16777215);
            }
        }
        super.func_146979_b(x, y);
    }
    
    static {
        TEXTURE = new ResourceLocation("thermalfoundation:textures/gui/lexicon_transmute.png");
    }
}
