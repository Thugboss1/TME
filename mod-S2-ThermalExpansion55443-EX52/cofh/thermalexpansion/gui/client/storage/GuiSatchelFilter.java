// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.storage;

import cofh.core.gui.element.ElementBase;
import cofh.core.gui.element.tab.TabSecurity;
import cofh.api.core.ISecurable;
import cofh.core.gui.element.tab.TabBase;
import cofh.core.gui.element.tab.TabInfo;
import cofh.core.init.CoreProps;
import cofh.thermalexpansion.item.ItemSatchel;
import cofh.core.util.helpers.SecurityHelper;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.storage.ContainerSatchelFilter;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import java.util.UUID;
import cofh.core.gui.GuiContainerCore;

public class GuiSatchelFilter extends GuiContainerCore
{
    String texturePath;
    boolean secure;
    UUID playerName;
    int filterIndex;
    private ElementButton buttonList;
    private ElementButton buttonOre;
    private ElementButton buttonMeta;
    private ElementButton buttonNbt;
    
    public GuiSatchelFilter(final InventoryPlayer inventory, final ContainerSatchelFilter container) {
        super((Container)container);
        this.secure = SecurityHelper.isSecure(container.getFilterStack());
        this.playerName = SecurityHelper.getID(inventory.field_70458_d);
        this.filterIndex = ItemSatchel.getLevel(container.getFilterStack());
        this.texture = CoreProps.TEXTURE_FILTER[this.filterIndex];
        this.texturePath = this.texture.toString();
        this.name = container.getInventoryName();
        this.field_146291_p = false;
        this.field_146999_f = 176;
        this.generateInfo("tab.thermalexpansion.storage.satchel_filter");
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        if (!this.myInfo.isEmpty()) {
            this.addTab((TabBase)new TabInfo((GuiContainerCore)this, this.myInfo));
        }
        if (ItemSatchel.enableSecurity && this.secure) {
            this.addTab((TabBase)new TabSecurity((GuiContainerCore)this, (ISecurable)this.field_147002_h, this.playerName));
        }
        this.buttonList = new ElementButton((GuiContainerCore)this, 119, 20, "FilterList", 176, 0, 176, 20, 20, 20, this.texturePath);
        this.buttonOre = new ElementButton((GuiContainerCore)this, 145, 20, "FilterOre", 216, 0, 216, 20, 20, 20, this.texturePath);
        this.buttonMeta = new ElementButton((GuiContainerCore)this, 119, 46, "FilterMeta", 176, 60, 176, 80, 20, 20, this.texturePath);
        this.buttonNbt = new ElementButton((GuiContainerCore)this, 145, 46, "FilterNbt", 216, 60, 216, 80, 20, 20, this.texturePath);
        this.addElement((ElementBase)this.buttonList);
        this.addElement((ElementBase)this.buttonOre);
        this.addElement((ElementBase)this.buttonMeta);
        this.addElement((ElementBase)this.buttonNbt);
        this.updateButtons();
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        final ContainerSatchelFilter container = (ContainerSatchelFilter)this.field_147002_h;
        int flag = 0;
        switch (buttonName) {
            case "FilterList": {
                flag = 0;
                break;
            }
            case "FilterOre": {
                flag = 1;
                break;
            }
            case "FilterMeta": {
                flag = 3;
                break;
            }
            case "FilterNbt": {
                flag = 2;
                break;
            }
        }
        playClickSound(container.getFlag(flag) ? 0.5f : 0.8f);
        container.setFlag(flag, !container.getFlag(flag));
        this.updateButtons();
    }
    
    private void updateButtons() {
        final ContainerSatchelFilter container = (ContainerSatchelFilter)this.field_147002_h;
        int x = container.getFlag(0) ? 176 : 196;
        this.buttonList.setSheetX(x);
        this.buttonList.setHoverX(x);
        this.buttonList.setToolTip("info.cofh.filter.list." + (container.getFlag(0) ? "on" : "off"));
        x = (container.getFlag(1) ? 216 : 236);
        this.buttonOre.setSheetX(x);
        this.buttonOre.setHoverX(x);
        this.buttonOre.setToolTip("info.cofh.filter.oreDict." + (container.getFlag(1) ? "on" : "off"));
        x = (container.getFlag(3) ? 176 : 196);
        this.buttonMeta.setSheetX(x);
        this.buttonMeta.setHoverX(x);
        this.buttonMeta.setToolTip("info.cofh.filter.metadata." + (container.getFlag(3) ? "on" : "off"));
        x = (container.getFlag(2) ? 216 : 236);
        this.buttonNbt.setSheetX(x);
        this.buttonNbt.setHoverX(x);
        this.buttonNbt.setToolTip("info.cofh.filter.nbt." + (container.getFlag(2) ? "on" : "off"));
    }
}
