// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements;

import com.brandon3055.brandonscore.blocks.TileEnergyBase;
import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.InfoHelper;
import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.brandonscore.client.ResourceHelperBC;
import net.minecraft.client.Minecraft;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import cofh.redstoneflux.api.IEnergyHandler;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class MGuiEnergyBar extends MGuiElementBase
{
    private int energy;
    private int maxEnergy;
    private boolean drawHoveringText;
    private IEnergyHandler energyHandler;
    private boolean horizontal;
    
    public MGuiEnergyBar(final IModularGui modularGui) {
        super(modularGui);
        this.energy = 0;
        this.maxEnergy = 0;
        this.drawHoveringText = true;
        this.horizontal = false;
    }
    
    public MGuiEnergyBar(final IModularGui modularGui, final int xPos, final int yPos) {
        super(modularGui, xPos, yPos);
        this.energy = 0;
        this.maxEnergy = 0;
        this.drawHoveringText = true;
        this.horizontal = false;
    }
    
    public MGuiEnergyBar(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.energy = 0;
        this.maxEnergy = 0;
        this.drawHoveringText = true;
        this.horizontal = false;
    }
    
    public MGuiEnergyBar setEnergy(final int energy, final int maxEnergy) {
        this.energy = energy;
        this.maxEnergy = maxEnergy;
        return this;
    }
    
    public MGuiEnergyBar setEnergy(final int energy) {
        this.energy = energy;
        return this;
    }
    
    public MGuiEnergyBar setDrawHoveringText(final boolean drawHoveringText) {
        this.drawHoveringText = drawHoveringText;
        return this;
    }
    
    public MGuiEnergyBar setHorizontal(final boolean horizontal) {
        this.horizontal = horizontal;
        return this;
    }
    
    public MGuiEnergyBar setEnergyHandler(final IEnergyHandler energyHandler) {
        this.energyHandler = energyHandler;
        return this;
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
        ResourceHelperBC.bindTexture("textures/gui/energy_gui.png");
        final int size = this.horizontal ? this.xSize : this.ySize;
        final int draw = (int)(this.energy / (double)this.maxEnergy * (size - 2));
        int posY = this.yPos;
        int posX = this.xPos;
        if (this.horizontal) {
            final int x = posY;
            posY = posX;
            posX = x;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(size + posY * 2), 0.0f, 0.0f);
            GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        this.drawTexturedModalRect(posX, posY, 0, 0, 14, size);
        this.drawTexturedModalRect(posX, posY + size - 1, 0, 255, 14, 1);
        this.drawTexturedModalRect(posX + 1, posY + size - draw - 1, 14, size - draw, 12, draw);
        if (this.horizontal) {
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public boolean renderOverlayLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.drawHoveringText && this.isMouseOver(mouseX, mouseY)) {
            final List<String> list = new ArrayList<String>();
            list.add(InfoHelper.ITC() + I18n.func_135052_a("gui.de.energyStorage.txt", new Object[0]));
            list.add(InfoHelper.HITC() + Utils.formatNumber(this.energy) + " / " + Utils.formatNumber(this.maxEnergy));
            list.add(TextFormatting.GRAY + "[" + Utils.addCommas(this.energy) + " RF]");
            this.drawHoveringText(list, mouseX, mouseY, Minecraft.func_71410_x().field_71466_p, Minecraft.func_71410_x().field_71443_c, Minecraft.func_71410_x().field_71440_d);
            return true;
        }
        return super.renderOverlayLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    @Override
    public boolean onUpdate() {
        if (this.energyHandler != null) {
            this.maxEnergy = this.energyHandler.getMaxEnergyStored(EnumFacing.UP);
            this.energy = this.energyHandler.getEnergyStored(EnumFacing.UP);
        }
        if (this.energyHandler instanceof TileEnergyBase) {
            this.energy = ((TileEnergyBase)this.energyHandler).energySync.value;
        }
        return super.onUpdate();
    }
}
