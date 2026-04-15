// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.gauge;

import mekanism.api.transmitters.TransmissionType;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import mekanism.common.SideData;
import mekanism.common.base.ISideConfiguration;
import mekanism.client.gui.GuiMekanismTile;
import mekanism.common.item.ItemConfigurator;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import mekanism.api.EnumColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.gui.element.GuiElement;

@SideOnly(Side.CLIENT)
public abstract class GuiGauge<T> extends GuiElement
{
    protected EnumColor color;
    protected final int xLocation;
    protected final int yLocation;
    protected final int texX;
    protected final int texY;
    protected final int width;
    protected final int height;
    protected final int number;
    protected boolean dummy;
    protected T dummyType;
    
    public GuiGauge(final Type type, final IGuiWrapper gui, final ResourceLocation def, final int x, final int y) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, type.textureLocation), gui, def);
        this.xLocation = x;
        this.yLocation = y;
        this.width = type.width;
        this.height = type.height;
        this.texX = type.texX;
        this.texY = type.texY;
        this.color = type.color;
        this.number = type.number;
    }
    
    public abstract int getScaledLevel();
    
    public abstract TextureAtlasSprite getIcon();
    
    public abstract String getTooltipText();
    
    protected void applyRenderColor() {
    }
    
    @Override
    public void renderBackground(final int xAxis, final int yAxis, final int guiWidth, final int guiHeight) {
        GuiGauge.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + this.xLocation, guiHeight + this.yLocation, this.texX, this.texY, this.width, this.height);
        if (!this.dummy) {
            this.renderScale(guiWidth, guiHeight);
        }
        GuiGauge.mc.field_71446_o.func_110577_a(this.defaultLocation);
    }
    
    public void renderScale(final int guiWidth, final int guiHeight) {
        if (this.getScaledLevel() == 0 || this.getIcon() == null) {
            this.guiObj.drawTexturedRect(guiWidth + this.xLocation, guiHeight + this.yLocation, this.width, 0, this.width, this.height);
            return;
        }
        int scale = this.getScaledLevel();
        int start = 0;
        this.applyRenderColor();
        while (scale > 0) {
            int renderRemaining;
            if (scale > 16) {
                renderRemaining = 16;
                scale -= 16;
            }
            else {
                renderRemaining = scale;
                scale = 0;
            }
            GuiGauge.mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
            for (int i = 0; i < this.number; ++i) {
                this.guiObj.drawTexturedRectFromIcon(guiWidth + this.xLocation + 16 * i + 1, guiHeight + this.yLocation + this.height - renderRemaining - start - 1, this.getIcon(), 16, renderRemaining);
            }
            start += 16;
            if (scale == 0) {
                break;
            }
        }
        MekanismRenderer.resetColor();
        GuiGauge.mc.field_71446_o.func_110577_a(this.RESOURCE);
        this.guiObj.drawTexturedRect(guiWidth + this.xLocation, guiHeight + this.yLocation, this.width, 0, this.width, this.height);
    }
    
    @Override
    public void renderForeground(final int xAxis, final int yAxis) {
        if (xAxis >= this.xLocation + 1 && xAxis <= this.xLocation + this.width - 1 && yAxis >= this.yLocation + 1 && yAxis <= this.yLocation + this.height - 1) {
            final ItemStack stack = GuiGauge.mc.field_71439_g.field_71071_by.func_70445_o();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemConfigurator && this.color != null) {
                if (this.guiObj instanceof GuiMekanismTile) {
                    final TileEntity tile = ((GuiMekanismTile)this.guiObj).getTileEntity();
                    if (tile instanceof ISideConfiguration && this.getTransmission() != null) {
                        SideData data = null;
                        for (final SideData iterData : ((ISideConfiguration)tile).getConfig().getOutputs(this.getTransmission())) {
                            if (iterData.color == this.color) {
                                data = iterData;
                                break;
                            }
                        }
                        final String localized = (data == null) ? "" : data.localize();
                        this.guiObj.displayTooltip(this.color + localized + " (" + this.color.getColoredName() + ")", xAxis, yAxis);
                    }
                }
            }
            else {
                this.guiObj.displayTooltip(this.getTooltipText(), xAxis, yAxis);
            }
        }
    }
    
    @Override
    public void preMouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, final int button) {
    }
    
    public abstract TransmissionType getTransmission();
    
    public void setDummyType(final T type) {
        this.dummyType = type;
    }
    
    @Override
    public Rectangle4i getBounds(final int guiWidth, final int guiHeight) {
        return new Rectangle4i(guiWidth + this.xLocation, guiHeight + this.yLocation, this.width, this.height);
    }
    
    public enum Type
    {
        STANDARD((EnumColor)null, 18, 60, 0, 0, 1, "GuiGaugeStandard.png"), 
        STANDARD_YELLOW(EnumColor.YELLOW, 18, 60, 0, 60, 1, "GuiGaugeStandard.png"), 
        STANDARD_RED(EnumColor.DARK_RED, 18, 60, 0, 120, 1, "GuiGaugeStandard.png"), 
        STANDARD_ORANGE(EnumColor.ORANGE, 18, 60, 0, 180, 1, "GuiGaugeStandard.png"), 
        STANDARD_BLUE(EnumColor.DARK_BLUE, 18, 60, 0, 240, 1, "GuiGaugeStandard.png"), 
        WIDE((EnumColor)null, 66, 50, 0, 0, 4, "GuiGaugeWide.png"), 
        WIDE_YELLOW(EnumColor.YELLOW, 66, 50, 0, 50, 4, "GuiGaugeWide.png"), 
        WIDE_RED(EnumColor.DARK_RED, 66, 50, 0, 100, 4, "GuiGaugeWide.png"), 
        WIDE_ORANGE(EnumColor.ORANGE, 66, 50, 0, 150, 4, "GuiGaugeWide.png"), 
        WIDE_BLUE(EnumColor.DARK_BLUE, 66, 50, 0, 200, 4, "GuiGaugeWide.png"), 
        SMALL((EnumColor)null, 18, 30, 0, 0, 1, "GuiGaugeSmall.png"), 
        SMALL_YELLOW(EnumColor.YELLOW, 18, 30, 0, 30, 1, "GuiGaugeSmall.png"), 
        SMALL_RED(EnumColor.DARK_RED, 18, 30, 0, 60, 1, "GuiGaugeSmall.png"), 
        SMALL_ORANGE(EnumColor.ORANGE, 18, 30, 0, 90, 1, "GuiGaugeSmall.png"), 
        SMALL_BLUE(EnumColor.DARK_BLUE, 18, 30, 0, 120, 1, "GuiGaugeSmall.png");
        
        public final EnumColor color;
        public final int width;
        public final int height;
        public final int texX;
        public final int texY;
        public final int number;
        public final String textureLocation;
        
        private Type(final EnumColor c, final int w, final int h, final int tx, final int ty, final int n, final String t) {
            this.color = c;
            this.width = w;
            this.height = h;
            this.texX = tx;
            this.texY = ty;
            this.number = n;
            this.textureLocation = t;
        }
    }
}
