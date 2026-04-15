// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.FluidHelper;
import cofh.core.util.helpers.StringHelper;
import java.util.List;
import cofh.core.util.helpers.RenderHelper;
import cofh.core.gui.GuiContainerCore;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.ResourceLocation;

public class ElementFluidTank extends ElementBase
{
    public static final ResourceLocation LARGE_TEXTURE;
    public static final ResourceLocation MEDIUM_TEXTURE;
    public static final ResourceLocation SMALL_TEXTURE;
    protected IFluidTank tank;
    protected int gaugeType;
    protected boolean drawTank;
    protected boolean isInfinite;
    protected boolean isThin;
    protected float durationFactor;
    protected boolean alwaysShowMinimum;
    protected TextureAtlasSprite fluidTextureOverride;
    
    public ElementFluidTank(final GuiContainerCore gui, final int posX, final int posY, final IFluidTank tank) {
        this(gui, posX, posY, tank, ElementFluidTank.LARGE_TEXTURE);
    }
    
    public ElementFluidTank(final GuiContainerCore gui, final int posX, final int posY, final IFluidTank tank, final ResourceLocation texture) {
        super(gui, posX, posY);
        this.durationFactor = 1.0f;
        this.alwaysShowMinimum = false;
        this.tank = tank;
        this.texture = texture;
        this.texW = 64;
        this.texH = 64;
        this.sizeX = 16;
        this.sizeY = 60;
    }
    
    public ElementFluidTank setGauge(final int gaugeType) {
        this.gaugeType = gaugeType;
        return this;
    }
    
    public ElementFluidTank setLarge() {
        this.texture = ElementFluidTank.LARGE_TEXTURE;
        this.sizeX = 16;
        this.sizeY = 60;
        return this;
    }
    
    public ElementFluidTank setMedium() {
        this.texture = ElementFluidTank.MEDIUM_TEXTURE;
        this.sizeY = 40;
        return this;
    }
    
    public ElementFluidTank setSmall() {
        this.texture = ElementFluidTank.SMALL_TEXTURE;
        this.sizeY = 30;
        return this;
    }
    
    public ElementFluidTank setFluidTextureOverride(final TextureAtlasSprite fluidTextureOverride) {
        this.fluidTextureOverride = fluidTextureOverride;
        return this;
    }
    
    public ElementFluidTank drawTank(final boolean drawTank) {
        this.drawTank = drawTank;
        return this;
    }
    
    public ElementFluidTank setAlwaysShow(final boolean show) {
        this.alwaysShowMinimum = show;
        return this;
    }
    
    public ElementFluidTank setInfinite(final boolean infinite) {
        this.isInfinite = infinite;
        return this;
    }
    
    public ElementFluidTank setThin(final boolean thin) {
        this.isThin = thin;
        this.sizeX = 7;
        return this;
    }
    
    public ElementFluidTank setDurationFactor(final float durationFactor) {
        this.durationFactor = durationFactor;
        return this;
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        if (this.drawTank) {
            RenderHelper.bindTexture(this.texture);
            if (this.isThin) {
                this.drawTexturedModalRect(this.posX - 1, this.posY - 1, 0, 0, this.sizeX, this.sizeY + 2);
                this.drawTexturedModalRect(this.posX - 1 + this.sizeX, this.posY - 1, this.sizeX, 0, 2, this.sizeY + 2);
            }
            else {
                this.drawTexturedModalRect(this.posX - 1, this.posY - 1, 0, 0, this.sizeX + 2, this.sizeY + 2);
            }
        }
        this.drawFluid();
        RenderHelper.bindTexture(this.texture);
        this.drawTexturedModalRect(this.posX, this.posY, 32 + this.gaugeType * 16 + (this.isThin ? 3 : 0), 1, this.sizeX, this.sizeY);
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (this.tank.getFluid() != null && this.tank.getFluidAmount() > 0) {
            list.add(StringHelper.getFluidName(this.tank.getFluid()));
            if (FluidHelper.isPotionFluid(this.tank.getFluid())) {
                FluidHelper.addPotionTooltip(this.tank.getFluid(), list, this.durationFactor);
            }
        }
        if (this.isInfinite) {
            list.add(StringHelper.localize("info.cofh.infiniteFluid"));
        }
        else {
            list.add(StringHelper.formatNumber(this.tank.getFluidAmount()) + " / " + StringHelper.formatNumber(this.tank.getCapacity()) + " mB");
        }
    }
    
    protected int getScaled() {
        if (this.tank.getCapacity() < 0) {
            return this.sizeY;
        }
        final long fraction = this.tank.getFluidAmount() * (long)this.sizeY / this.tank.getCapacity();
        return (this.alwaysShowMinimum && this.tank.getFluidAmount() > 0) ? Math.max(1, MathHelper.ceil((double)fraction)) : MathHelper.ceil((double)fraction);
    }
    
    protected void drawFluid() {
        final int amount = this.getScaled();
        if (this.fluidTextureOverride != null) {
            RenderHelper.setBlockTextureSheet();
            this.gui.drawTiledTexture(this.posX, this.posY + this.sizeY - amount, this.fluidTextureOverride, this.sizeX, amount);
        }
        else {
            this.gui.drawFluid(this.posX, this.posY + this.sizeY - amount, this.tank.getFluid(), this.sizeX, amount);
        }
    }
    
    static {
        LARGE_TEXTURE = new ResourceLocation("cofh:textures/gui/elements/fluid_tank_large.png");
        MEDIUM_TEXTURE = new ResourceLocation("cofh:textures/gui/elements/fluid_tank_medium.png");
        SMALL_TEXTURE = new ResourceLocation("cofh:textures/gui/elements/fluid_tank_small.png");
    }
}
