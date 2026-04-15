// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import net.minecraft.client.renderer.GlStateManager;
import binnie.core.util.I18N;
import forestry.api.genetics.IAllele;
import java.util.Iterator;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.genetics.ISpeciesRoot;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.CraftGUI;
import forestry.api.genetics.IChromosomeType;
import binnie.core.Binnie;
import forestry.api.genetics.AlleleManager;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IIndividual;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class AnalystPageGenome extends Control implements ITitledWidget
{
    private final boolean active;
    
    public AnalystPageGenome(final IWidget parent, final IArea area, final boolean active, final IIndividual ind) {
        super(parent, area);
        this.active = active;
        this.setColor(26265);
        int y = 4;
        final int width = this.getWidth();
        final int center = width / 2;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 16;
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(ind);
        final IBreedingSystem system = Binnie.GENETICS.getSystem(root);
        final Control scaled = new Scaled(this, y);
        for (final IChromosomeType chromo : system.getActiveKaryotype()) {
            final IAllele allele = active ? ind.getGenome().getActiveAllele(chromo) : ind.getGenome().getInactiveAllele(chromo);
            final String alleleName = system.getAlleleName(chromo, allele);
            final int height = CraftGUI.RENDER.textHeight(alleleName, center - 2);
            new ControlText(scaled, new Area(0, y + (height - 9) / 2, center - 2, 0), system.getChromosomeShortName(chromo) + " :", TextJustification.TOP_RIGHT).setColor(this.getColor());
            new ControlText(scaled, new Area(center + 2, y, center - 2, 0), alleleName, TextJustification.TOP_LEFT).setColor(this.getColor());
            y += 3 + height;
        }
        this.setSize(new Point(width, y + 8));
    }
    
    @Override
    public String getTitle() {
        String stateKey = "genetics.gui.analyst.genome";
        if (this.active) {
            stateKey += ".active";
        }
        else {
            stateKey += ".inactive";
        }
        return I18N.localise("genetics.gui.analyst.genome.title", I18N.localise(stateKey));
    }
    
    private static class Scaled extends Control
    {
        public Scaled(final AnalystPageGenome analystPageGenome, final int y) {
            super(analystPageGenome, 0, y, 0, 0);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderBackground(final int guiWidth, final int guiHeight) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(10.0f, -15.0f, 0.0f);
            GlStateManager.func_179152_a(0.9f, 0.95f, 1.0f);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void onRenderForeground(final int guiWidth, final int guiHeight) {
            GlStateManager.func_179121_F();
        }
    }
}
