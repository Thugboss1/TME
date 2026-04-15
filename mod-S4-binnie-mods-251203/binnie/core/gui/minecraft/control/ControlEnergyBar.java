// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import binnie.core.api.gui.IArea;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.gui.minecraft.MinecraftTooltip;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import binnie.core.machines.Machine;
import binnie.core.machines.power.IProcess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.text.NumberFormat;
import net.minecraft.util.text.TextFormatting;
import binnie.core.util.I18N;
import binnie.core.ModId;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.gui.minecraft.Window;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.Alignment;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlEnergyBar extends Control implements ITooltip
{
    public static boolean isError;
    private final Alignment direction;
    
    public ControlEnergyBar(final IWidget parent, final int x, final int y, final int width, final int height, final Alignment direction) {
        super(parent, x, y, width, height);
        this.direction = direction;
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    public float getPercentage() {
        float percentage = 100.0f * this.getStoredEnergy() / this.getMaxEnergy();
        if (percentage > 100.0f) {
            percentage = 100.0f;
        }
        return percentage;
    }
    
    private float getStoredEnergy() {
        return (float)Window.get(this).getContainer().getPowerInfo().getStoredEnergy();
    }
    
    private float getMaxEnergy() {
        return (float)Window.get(this).getContainer().getPowerInfo().getMaxEnergy();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(I18N.localise(ModId.CORE, "gui.energy.bar", new Object[0]));
        final NumberFormat numberFormat = I18N.getNumberFormat();
        final String storedEnergy = numberFormat.format(this.getStoredEnergy());
        final String maxEnergy = numberFormat.format(this.getMaxEnergy());
        final String energyString = TextFormatting.GRAY + storedEnergy + '/' + maxEnergy + " RF";
        tooltip.add(energyString);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getHelpTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(I18N.localise(ModId.CORE, "gui.energy.bar", new Object[0]));
        if (tooltipFlag.func_194127_a()) {
            final String currentFormat = I18N.localise(ModId.CORE, "gui.energy.amount.current", new Object[0]);
            final NumberFormat numberFormat = I18N.getNumberFormat();
            final String currentString = currentFormat.replace("$MAX$", numberFormat.format(this.getStoredEnergy())).replace("$PERCENT$", I18N.getPercentFormat().format(this.getPercentage() / 100.0));
            tooltip.add(TextFormatting.GRAY + currentString);
            final String maxEnergy = numberFormat.format(this.getMaxEnergy());
            tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.energy.capacity", maxEnergy));
            final IProcess process = Machine.getInterface(IProcess.class, Window.get(this).getInventory());
            if (process != null) {
                final String energyPerTick = numberFormat.format((int)process.getEnergyPerTick());
                tooltip.add(TextFormatting.GRAY + I18N.localise(ModId.CORE, "gui.energy.cost.per.tick", energyPerTick));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(CraftGUITexture.ENERGY_BAR_BACK, this.getArea());
        final float percentage = this.getPercentage() / 100.0f;
        final int colourFromPercentage = this.getColourFromPercentage(percentage);
        RenderUtil.setColour(colourFromPercentage);
        final IArea area = this.getArea();
        switch (this.direction) {
            case TOP:
            case BOTTOM: {
                final IPoint fullSize = area.size();
                final int height = Math.round(fullSize.yPos() * percentage);
                area.setSize(new Point(fullSize.xPos(), height));
                area.setYPos(fullSize.yPos() - height);
                break;
            }
            case LEFT:
            case RIGHT: {
                final int width = Math.round(area.size().xPos() * percentage);
                area.setSize(new Point(width, area.size().yPos()));
                break;
            }
        }
        if (this.isMouseOver() && Window.get(this).getGui().isHelpMode()) {
            final int c = -1442840576 + MinecraftTooltip.getOutline(Tooltip.Type.HELP);
            RenderUtil.drawGradientRect(this.getArea().inset(1), c, c);
        }
        else if (ControlEnergyBar.isError) {
            final int c = -1442840576 + MinecraftTooltip.getOutline(MinecraftTooltip.Type.ERROR);
            RenderUtil.drawGradientRect(this.getArea().inset(1), c, c);
        }
        CraftGUI.RENDER.texture(CraftGUITexture.ENERGY_BAR_GLOW, area);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        CraftGUI.RENDER.texture(CraftGUITexture.ENERGY_BAR_GLASS, this.getArea());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        if (this.isMouseOver() && Window.get(this).getGui().isHelpMode()) {
            final IArea area = this.getArea();
            RenderUtil.setColour(MinecraftTooltip.getOutline(Tooltip.Type.HELP));
            CraftGUI.RENDER.texture(CraftGUITexture.OUTLINE, area.outset(1));
        }
        else if (ControlEnergyBar.isError) {
            final IArea area = this.getArea();
            RenderUtil.setColour(MinecraftTooltip.getOutline(MinecraftTooltip.Type.ERROR));
            CraftGUI.RENDER.texture(CraftGUITexture.OUTLINE, area.outset(1));
        }
    }
    
    public int getColourFromPercentage(final float percentage) {
        if (percentage > 0.5) {
            final int r = (int)((1.0 - 2.0 * (percentage - 0.5)) * 255.0);
            return (r << 16) + 65280;
        }
        final int g = (int)(255.0f * (2.0f * percentage));
        return 16711680 + (g << 8);
    }
}
