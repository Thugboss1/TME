// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.client.device;

import cofh.core.gui.element.ElementBase;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.inventory.Container;
import cofh.thermalexpansion.gui.container.device.ContainerItemCollectorFilter;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.element.ElementButton;
import cofh.core.util.filter.ItemFilter;
import cofh.thermalexpansion.block.device.TileItemCollector;
import net.minecraft.util.ResourceLocation;

public class GuiItemCollectorFilter extends GuiDeviceBase
{
    public static final String TEX_PATH = "cofh:textures/gui/filter/filter_9.png";
    public static final ResourceLocation TEXTURE;
    protected TileItemCollector myTile;
    protected ItemFilter myFilter;
    private ElementButton buttonList;
    private ElementButton buttonOre;
    private ElementButton buttonMeta;
    private ElementButton buttonNbt;
    
    public GuiItemCollectorFilter(final InventoryPlayer inventory, final TileEntity tile) {
        super((Container)new ContainerItemCollectorFilter(inventory, tile), tile, inventory.field_70458_d, GuiItemCollectorFilter.TEXTURE);
        this.generateInfo("tab.thermalexpansion.device.item_collector_filter");
        this.myTile = (TileItemCollector)tile;
        this.myFilter = this.myTile.getFilter();
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.buttonList = new ElementButton((GuiContainerCore)this, 119, 20, "FilterList", 176, 0, 176, 20, 20, 20, "cofh:textures/gui/filter/filter_9.png");
        this.buttonOre = new ElementButton((GuiContainerCore)this, 145, 20, "FilterOre", 216, 0, 216, 20, 20, 20, "cofh:textures/gui/filter/filter_9.png");
        this.buttonMeta = new ElementButton((GuiContainerCore)this, 119, 46, "FilterMeta", 176, 60, 176, 80, 20, 20, "cofh:textures/gui/filter/filter_9.png");
        this.buttonNbt = new ElementButton((GuiContainerCore)this, 145, 46, "FilterNbt", 216, 60, 216, 80, 20, 20, "cofh:textures/gui/filter/filter_9.png");
        this.addElement((ElementBase)this.buttonList);
        this.addElement((ElementBase)this.buttonOre);
        this.addElement((ElementBase)this.buttonMeta);
        this.addElement((ElementBase)this.buttonNbt);
    }
    
    protected void updateElementInformation() {
        int x = this.myFilter.getFlag(0) ? 176 : 196;
        this.buttonList.setSheetX(x);
        this.buttonList.setHoverX(x);
        this.buttonList.setToolTip("info.cofh.filter.list." + (this.myFilter.getFlag(0) ? "on" : "off"));
        x = (this.myFilter.getFlag(1) ? 216 : 236);
        this.buttonOre.setSheetX(x);
        this.buttonOre.setHoverX(x);
        this.buttonOre.setToolTip("info.cofh.filter.oreDict." + (this.myFilter.getFlag(1) ? "on" : "off"));
        x = (this.myFilter.getFlag(3) ? 176 : 196);
        this.buttonMeta.setSheetX(x);
        this.buttonMeta.setHoverX(x);
        this.buttonMeta.setToolTip("info.cofh.filter.metadata." + (this.myFilter.getFlag(3) ? "on" : "off"));
        x = (this.myFilter.getFlag(2) ? 216 : 236);
        this.buttonNbt.setSheetX(x);
        this.buttonNbt.setHoverX(x);
        this.buttonNbt.setToolTip("info.cofh.filter.nbt." + (this.myFilter.getFlag(2) ? "on" : "off"));
    }
    
    public void handleElementButtonClick(final String buttonName, final int mouseButton) {
        final ContainerItemCollectorFilter container = (ContainerItemCollectorFilter)this.field_147002_h;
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
        playClickSound(this.myFilter.getFlag(flag) ? 0.5f : 0.8f);
        container.setFlag(flag, !this.myFilter.getFlag(flag));
    }
    
    static {
        TEXTURE = new ResourceLocation("cofh:textures/gui/filter/filter_9.png");
    }
}
