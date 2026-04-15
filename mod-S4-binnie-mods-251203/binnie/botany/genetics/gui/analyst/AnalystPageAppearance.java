// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics.gui.analyst;

import binnie.botany.models.FlowerSpriteManager;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.renderer.RenderUtil;
import net.minecraft.client.renderer.GlStateManager;
import binnie.core.gui.minecraft.control.ControlIconDisplay;
import binnie.botany.api.genetics.IFlowerType;
import forestry.api.genetics.IAlleleSpecies;
import binnie.botany.api.genetics.IFlowerGenome;
import binnie.core.util.I18N;
import binnie.botany.gui.database.ControlColorDisplay;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import binnie.botany.api.genetics.IFlower;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class AnalystPageAppearance extends Control implements ITitledWidget
{
    public AnalystPageAppearance(final IWidget parent, final IArea area, final IFlower flower) {
        super(parent, area);
        this.setColor(3355443);
        int y = 4;
        final IFlowerGenome genome = flower.getGenome();
        final IAlleleSpecies species = (IAlleleSpecies)genome.getPrimary();
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 12;
        final ControlColorDisplay a = new ControlColorDisplay(this, this.getWidth() / 2 - 28, y, genome.getPrimaryColor());
        a.addTooltip(I18N.localise("genetics.gui.analyst.appearance.primary"));
        final ControlColorDisplay b = new ControlColorDisplay(this, this.getWidth() / 2 - 8, y, genome.getSecondaryColor());
        b.addTooltip(I18N.localise("genetics.gui.analyst.appearance.secondary"));
        final ControlColorDisplay c = new ControlColorDisplay(this, this.getWidth() / 2 + 12, y, genome.getStemColor());
        c.addTooltip(I18N.localise("genetics.gui.analyst.appearance.stem"));
        y += 26;
        final IFlowerType type = genome.getType();
        final int sections = type.getSections();
        final int width = (sections > 1) ? 50 : 100;
        new FlowerIconDisplay(this, width, y, sections, flower, type);
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.appearance.title");
    }
    
    private static class FlowerIconDisplay extends ControlIconDisplay
    {
        private final int width;
        private final int sections;
        private final IFlower flower;
        private final IFlowerType type;
        
        public FlowerIconDisplay(final AnalystPageAppearance analystPageAppearance, final int width, final int y, final int sections, final IFlower flower, final IFlowerType type) {
            super(analystPageAppearance, (analystPageAppearance.getWidth() - width) / 2, y);
            this.width = width;
            this.sections = sections;
            this.flower = flower;
            this.type = type;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderForeground(final int guiWidth, final int guiHeight) {
            GlStateManager.func_179094_E();
            final float scale = this.width / 16.0f;
            final int dy = (this.sections > 1) ? 16 : 0;
            GlStateManager.func_179152_a(scale, scale, 1.0f);
            RenderUtil.setColour(this.flower.getGenome().getStemColor().getColor(false));
            if (this.sections > 1) {
                RenderUtil.drawSprite(Point.ZERO, FlowerSpriteManager.getStem(this.type, 1, true));
            }
            RenderUtil.drawSprite(new Point(0, dy), FlowerSpriteManager.getStem(this.type, 0, true));
            RenderUtil.setColour(this.flower.getGenome().getPrimaryColor().getColor(false));
            if (this.sections > 1) {
                RenderUtil.drawSprite(Point.ZERO, FlowerSpriteManager.getPetal(this.type, 1, true));
            }
            RenderUtil.drawSprite(new Point(0, dy), FlowerSpriteManager.getPetal(this.type, 0, true));
            RenderUtil.setColour(this.flower.getGenome().getSecondaryColor().getColor(false));
            if (this.sections > 1) {
                RenderUtil.drawSprite(Point.ZERO, FlowerSpriteManager.getVariant(this.type, 1, true));
            }
            RenderUtil.drawSprite(new Point(0, dy), FlowerSpriteManager.getVariant(this.type, 0, true));
            GlStateManager.func_179121_F();
        }
    }
}
