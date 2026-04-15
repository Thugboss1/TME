// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.gui;

import forestry.api.genetics.EnumTolerance;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IAlleleBeeSpecies;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IArea;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import forestry.api.core.EnumTemperature;
import forestry.api.core.EnumHumidity;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import java.util.ArrayList;
import binnie.core.api.gui.IWidget;
import java.util.List;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlClimateBar extends Control implements ITooltip
{
    private final int[] TEMP_COLORS;
    private final int[] HUMID_COLORS;
    private final boolean isHumidity;
    private final List<Integer> tolerated;
    
    public ControlClimateBar(final IWidget parent, final int x, final int y, final int width, final int height) {
        this(parent, x, y, width, height, false);
    }
    
    public ControlClimateBar(final IWidget parent, final int x, final int y, final int width, final int height, final boolean humidity) {
        super(parent, x, y, width, height);
        this.TEMP_COLORS = new int[] { 65531, 7912447, 5242672, 16776960, 16753152, 16711680 };
        this.HUMID_COLORS = new int[] { 16770979, 1769216, 3177727 };
        this.tolerated = new ArrayList<Integer>();
        this.addAttribute(Attribute.MOUSE_OVER);
        this.isHumidity = humidity;
    }
    
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        if (this.tolerated.isEmpty()) {
            return;
        }
        final int types = this.isHumidity ? 3 : 6;
        final int type = (int)((int)(this.getRelativeMousePosition().xPos() - 1.0f) / ((this.getSize().xPos() - 2.0f) / types));
        if (!this.tolerated.contains(type) || type >= types) {
            return;
        }
        if (this.isHumidity) {
            tooltip.add(EnumHumidity.values()[type].name);
        }
        else {
            tooltip.add(EnumTemperature.values()[type + 1].name);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        CraftGUI.RENDER.texture(CraftGUITexture.ENERGY_BAR_BACK, this.getArea());
        final int types = this.isHumidity ? 3 : 6;
        final int w = (int)((this.getSize().xPos() - 2.0f) / types);
        for (int i = 0; i < types; ++i) {
            final int x = i * w;
            if (this.tolerated.contains(i)) {
                int color;
                if (this.isHumidity) {
                    color = this.HUMID_COLORS[i];
                }
                else {
                    color = this.TEMP_COLORS[i];
                }
                RenderUtil.drawSolidRect(new Area(x + 1, 1, w, this.getSize().yPos() - 2), color);
            }
        }
        CraftGUI.RENDER.texture(CraftGUITexture.ENERGY_BAR_GLASS, this.getArea());
    }
    
    public void setSpecies(final IAlleleBeeSpecies species) {
        this.tolerated.clear();
        final IAllele[] template = BeeManager.beeRoot.getTemplate((IAlleleSpecies)species);
        final IBeeGenome genome = BeeManager.beeRoot.templateAsGenome(template);
        int main;
        EnumTolerance tolerance;
        if (!this.isHumidity) {
            main = species.getTemperature().ordinal() - 1;
            tolerance = genome.getToleranceTemp();
        }
        else {
            main = species.getHumidity().ordinal();
            tolerance = genome.getToleranceHumid();
        }
        this.tolerated.add(main);
        switch (tolerance) {
            case BOTH_5:
            case UP_5: {
                this.tolerated.add(main + 5);
            }
            case BOTH_4:
            case UP_4: {
                this.tolerated.add(main + 4);
            }
            case BOTH_3:
            case UP_3: {
                this.tolerated.add(main + 3);
            }
            case BOTH_2:
            case UP_2: {
                this.tolerated.add(main + 2);
            }
            case BOTH_1:
            case UP_1: {
                this.tolerated.add(main + 1);
                break;
            }
        }
        switch (tolerance) {
            case BOTH_5:
            case DOWN_5: {
                this.tolerated.add(main - 5);
            }
            case BOTH_4:
            case DOWN_4: {
                this.tolerated.add(main - 4);
            }
            case BOTH_3:
            case DOWN_3: {
                this.tolerated.add(main - 3);
            }
            case BOTH_2:
            case DOWN_2: {
                this.tolerated.add(main - 2);
            }
            case BOTH_1:
            case DOWN_1: {
                this.tolerated.add(main - 1);
                break;
            }
        }
    }
}
