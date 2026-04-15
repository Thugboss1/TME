// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.tab;

import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import cofh.core.util.helpers.StringHelper;
import cofh.core.init.CoreTextures;
import cofh.core.gui.GuiContainerCore;
import cofh.api.tileentity.ISteamInfo;

public class TabSteam extends TabBase
{
    public static int defaultSide;
    public static int defaultHeaderColor;
    public static int defaultSubHeaderColor;
    public static int defaultTextColor;
    public static int defaultBackgroundColorOut;
    public static int defaultBackgroundColorIn;
    private ISteamInfo myContainer;
    private boolean isProducer;
    private boolean displayMax;
    private boolean displayStored;
    static final String UNIT_INSTANT = " mB/t";
    
    public TabSteam(final GuiContainerCore gui, final ISteamInfo container, final boolean isProducer) {
        this(gui, TabSteam.defaultSide, container, isProducer);
    }
    
    public TabSteam(final GuiContainerCore gui, final int side, final ISteamInfo container, final boolean producer) {
        super(gui, side);
        this.displayMax = true;
        this.displayStored = true;
        this.headerColor = TabSteam.defaultHeaderColor;
        this.subheaderColor = TabSteam.defaultSubHeaderColor;
        this.textColor = TabSteam.defaultTextColor;
        this.backgroundColor = (producer ? TabSteam.defaultBackgroundColorOut : TabSteam.defaultBackgroundColorIn);
        this.maxHeight = 92;
        this.maxWidth = 100;
        this.myContainer = container;
        this.isProducer = producer;
    }
    
    public TabSteam isProducer(final boolean isProducer) {
        this.isProducer = isProducer;
        return this;
    }
    
    public TabSteam displayMax(final boolean displayMax) {
        this.displayMax = displayMax;
        return this;
    }
    
    public TabSteam displayStored(final boolean displayStored) {
        this.displayStored = displayStored;
        return this;
    }
    
    @Override
    protected void drawForeground() {
        this.drawTabIcon(CoreTextures.ICON_STEAM);
        if (!this.isFullyOpened()) {
            return;
        }
        final String flowDirection = this.isProducer ? "info.cofh.steamProduce" : "info.cofh.steamConsume";
        this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.steam"), (float)(this.sideOffset() + 20), 6.0f, this.headerColor);
        this.getFontRenderer().func_175063_a(StringHelper.localize(flowDirection) + ":", (float)(this.sideOffset() + 6), 18.0f, this.subheaderColor);
        this.getFontRenderer().func_78276_b(this.myContainer.getInfoSteamPerTick() + " mB/t", this.sideOffset() + 14, 30, this.textColor);
        this.getFontRenderer().func_175063_a(StringHelper.localize("info.cofh.steamMax") + ":", (float)(this.sideOffset() + 6), 42.0f, this.subheaderColor);
        this.getFontRenderer().func_78276_b(this.myContainer.getInfoMaxSteamPerTick() + " mB/t", this.sideOffset() + 14, 54, this.textColor);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (!this.isFullyOpened()) {
            list.add(this.myContainer.getInfoSteamPerTick() + " mB/t");
        }
    }
    
    public void setProducer(final boolean producer) {
        this.backgroundColor = (producer ? TabSteam.defaultBackgroundColorOut : TabSteam.defaultBackgroundColorIn);
        this.isProducer = producer;
    }
    
    static {
        TabSteam.defaultSide = 0;
        TabSteam.defaultHeaderColor = 14797103;
        TabSteam.defaultSubHeaderColor = 11186104;
        TabSteam.defaultTextColor = 0;
        TabSteam.defaultBackgroundColorOut = 14255164;
        TabSteam.defaultBackgroundColorIn = 3903961;
    }
}
