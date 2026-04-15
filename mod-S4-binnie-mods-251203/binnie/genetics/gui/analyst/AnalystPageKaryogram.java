// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import binnie.core.util.I18N;
import java.util.Iterator;
import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IChromosomeType;
import binnie.core.Binnie;
import forestry.api.genetics.AlleleManager;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IIndividual;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

public class AnalystPageKaryogram extends Control implements ITitledWidget
{
    public AnalystPageKaryogram(final IWidget parent, final IArea area, final IIndividual ind) {
        super(parent, area);
        this.setColor(10040319);
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 16;
        y += 8;
        final ISpeciesRoot root = AlleleManager.alleleRegistry.getSpeciesRoot(ind);
        final IBreedingSystem system = Binnie.GENETICS.getSystem(root);
        final int maxBiomePerLine = (int)((this.getWidth() + 4.0f - 16.0f) / 22.0f);
        int karygramX = (this.getWidth() - (Math.min(maxBiomePerLine, system.getActiveKaryotype().size()) * 18 - 4)) / 2;
        int dx = 0;
        int dy = 0;
        int rem = system.getActiveKaryotype().size();
        for (final IChromosomeType type : system.getActiveKaryotype()) {
            new ControlAnalystChromosome(this, karygramX + dx, y + dy, root, type, ind.getGenome().getActiveAllele(type), ind.getGenome().getInactiveAllele(type));
            dx += 22;
            if (dx >= 22 * maxBiomePerLine - 22) {
                rem -= maxBiomePerLine - 1;
                if (rem < maxBiomePerLine) {
                    karygramX += (int)((maxBiomePerLine - 1 - rem) * 22 / 2.0f);
                }
                dx = 0;
                dy += 28;
            }
        }
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.karyogram.title");
    }
}
