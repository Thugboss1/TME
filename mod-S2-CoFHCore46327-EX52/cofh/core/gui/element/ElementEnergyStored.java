// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.util.helpers.MathHelper;
import cofh.core.util.helpers.StringHelper;
import java.util.List;
import cofh.core.util.helpers.RenderHelper;
import cofh.core.gui.GuiContainerCore;
import cofh.redstoneflux.api.IEnergyStorage;
import net.minecraft.util.ResourceLocation;

public class ElementEnergyStored extends ElementBase
{
    public static final ResourceLocation DEFAULT_TEXTURE;
    public static final int DEFAULT_SCALE = 42;
    protected IEnergyStorage storage;
    protected boolean isInfinite;
    protected boolean alwaysShowMinimum;
    
    public ElementEnergyStored(final GuiContainerCore gui, final int posX, final int posY, final IEnergyStorage storage) {
        super(gui, posX, posY);
        this.alwaysShowMinimum = false;
        this.storage = storage;
        this.texture = ElementEnergyStored.DEFAULT_TEXTURE;
        this.sizeX = 16;
        this.sizeY = 42;
        this.texW = 32;
        this.texH = 64;
    }
    
    public ElementEnergyStored setAlwaysShow(final boolean show) {
        this.alwaysShowMinimum = show;
        return this;
    }
    
    public ElementEnergyStored setInfinite(final boolean infinite) {
        this.isInfinite = infinite;
        return this;
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        final int amount = this.getScaled();
        RenderHelper.bindTexture(this.texture);
        this.drawTexturedModalRect(this.posX, this.posY, 0, 0, this.sizeX, this.sizeY);
        this.drawTexturedModalRect(this.posX, this.posY + 42 - amount, 16, 42 - amount, this.sizeX, amount);
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
    }
    
    @Override
    public void addTooltip(final List<String> list) {
        if (this.isInfinite) {
            list.add(StringHelper.localize("info.cofh.infiniteEnergy"));
        }
        else {
            list.add(StringHelper.formatNumber(this.storage.getEnergyStored()) + " / " + StringHelper.formatNumber(this.storage.getMaxEnergyStored()) + " RF");
        }
    }
    
    protected int getScaled() {
        if (this.storage.getMaxEnergyStored() <= 0) {
            return this.sizeY;
        }
        final long fraction = this.storage.getEnergyStored() * (long)this.sizeY / this.storage.getMaxEnergyStored();
        return (this.alwaysShowMinimum && this.storage.getEnergyStored() > 0) ? Math.max(1, MathHelper.round((double)fraction)) : MathHelper.round((double)fraction);
    }
    
    static {
        DEFAULT_TEXTURE = new ResourceLocation("cofh:textures/gui/elements/energy.png");
    }
}
