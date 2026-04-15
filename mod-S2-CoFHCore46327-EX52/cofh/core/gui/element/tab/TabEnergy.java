// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.StringHelper;
import cofh.core.init.CoreTextures;
import cofh.core.gui.GuiContainerCore;
import cofh.api.tileentity.IEnergyInfo;

public class TabEnergy extends TabBase
{
    public static int defaultSide;
    public static int defaultHeaderColor;
    public static int defaultSubHeaderColor;
    public static int defaultTextColor;
    public static int defaultBackgroundColorOut;
    public static int defaultBackgroundColorIn;
    private IEnergyInfo myContainer;
    private boolean isProducer;
    private boolean displayMax;
    private boolean displayStored;
    static final String UNIT_INSTANT = " RF/t";
    static final String UNIT_STORAGE = " RF";
    
    public TabEnergy(final GuiContainerCore gui, final IEnergyInfo container, final boolean isProducer) {
        this(gui, TabEnergy.defaultSide, container, isProducer);
    }
    
    public TabEnergy(final GuiContainerCore gui, final int side, final IEnergyInfo container, final boolean producer) {
        super(gui, side);
        this.displayMax = true;
        this.displayStored = true;
        this.headerColor = TabEnergy.defaultHeaderColor;
        this.subheaderColor = TabEnergy.defaultSubHeaderColor;
        this.textColor = TabEnergy.defaultTextColor;
        this.backgroundColor = (producer ? TabEnergy.defaultBackgroundColorOut : TabEnergy.defaultBackgroundColorIn);
        this.maxHeight = 92;
        this.maxWidth = 100;
        this.myContainer = container;
        this.isProducer = producer;
    }
    
    public TabEnergy isProducer(final boolean isProducer) {
        this.isProducer = isProducer;
        return this;
    }
    
    public TabEnergy displayMax(final boolean displayMax) {
        this.displayMax = displayMax;
        return this;
    }
    
    public TabEnergy displayStored(final boolean displayStored) {
        this.displayStored = displayStored;
        return this;
    }
    
    @Override
    protected void drawForeground() {
        this.drawTabIcon(CoreTextures.ICON_ENERGY);
        if (!this.isFullyOpened()) {
            return;
        }
        final String flowDirection = this.isProducer ? "info.cofh.energyProduce" : "info.cofh.energyConsume";
        this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.energy"), (float)(this.sideOffset() + 20), 6.0f, this.headerColor);
        this.getFontRenderer().func_175063_a(StringHelper.localize(flowDirection) + ":", (float)(this.sideOffset() + 6), 18.0f, this.subheaderColor);
        this.getFontRenderer().func_78276_b(this.myContainer.getInfoEnergyPerTick() + " RF/t", this.sideOffset() + 14, 30, this.textColor);
        if (this.displayMax) {
            this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.energyMax") + ":", (float)(this.sideOffset() + 6), 42.0f, this.subheaderColor);
            this.getFontRenderer().func_78276_b(this.myContainer.getInfoMaxEnergyPerTick() + " RF/t", this.sideOffset() + 14, 54, this.textColor);
        }
        if (this.displayStored) {
            this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.energyStored") + ":", (float)(this.sideOffset() + 6), 66.0f, this.subheaderColor);
            this.getFontRenderer().func_78276_b(this.myContainer.getInfoEnergyStored() + " RF", this.sideOffset() + 14, 78, this.textColor);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (!this.isFullyOpened()) {
            list.add(this.myContainer.getInfoEnergyPerTick() + " RF/t");
        }
    }
    
    static {
        TabEnergy.defaultSide = 0;
        TabEnergy.defaultHeaderColor = 14797103;
        TabEnergy.defaultSubHeaderColor = 11186104;
        TabEnergy.defaultTextColor = 0;
        TabEnergy.defaultBackgroundColorOut = 13657355;
        TabEnergy.defaultBackgroundColorIn = 685776;
    }
}
