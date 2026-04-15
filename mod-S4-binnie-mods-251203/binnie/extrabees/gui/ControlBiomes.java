// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.gui;

import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IAlleleBeeSpecies;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.resource.textures.CraftGUITexture;
import binnie.core.gui.CraftGUI;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.biome.Biome;
import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import binnie.core.api.gui.IWidgetAttribute;
import binnie.core.gui.Attribute;
import java.util.ArrayList;
import binnie.core.api.gui.IWidget;
import java.util.List;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlBiomes extends Control implements ITooltip
{
    private final List<Integer> tolerated;
    
    public ControlBiomes(final IWidget parent, final int x, final int y, final int width, final int height) {
        super(parent, x, y, width * 16, height * 16);
        this.tolerated = new ArrayList<Integer>();
        this.addAttribute(Attribute.MOUSE_OVER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        if (this.tolerated.isEmpty()) {
            return;
        }
        final int x = (int)(this.getRelativeMousePosition().xPos() / 16.0f);
        final int y = (int)(this.getRelativeMousePosition().yPos() / 16.0f);
        final int i = x + y * 8;
        if (i >= this.tolerated.size()) {
            return;
        }
        final Biome biome = Biome.func_150568_d((int)this.tolerated.get(i));
        if (biome != null) {
            tooltip.add(biome.func_185359_l());
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        for (int i = 0; i < this.tolerated.size(); ++i) {
            final int x = i % 8 * 16;
            final int y = i / 8 * 16;
            if (Biome.func_150568_d(i) != null) {}
            CraftGUI.RENDER.texture(CraftGUITexture.BUTTON, new Area(x, y, 16, 16));
        }
    }
    
    public void setSpecies(final IAlleleBeeSpecies species) {
        this.tolerated.clear();
        final IBeeGenome genome = BeeManager.beeRoot.templateAsGenome(BeeManager.beeRoot.getTemplate((IAlleleSpecies)species));
        final IBee bee = BeeManager.beeRoot.getBee(genome);
    }
}
