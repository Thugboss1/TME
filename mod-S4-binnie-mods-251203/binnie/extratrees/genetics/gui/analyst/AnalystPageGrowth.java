// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.gui.analyst;

import binnie.core.api.genetics.IBreedingSystem;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.arboriculture.TreeManager;
import binnie.core.Binnie;
import binnie.core.util.TimeUtil;
import binnie.core.util.I18N;
import forestry.api.arboriculture.ITree;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IIndividual;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

public class AnalystPageGrowth extends Control implements ITitledWidget
{
    public AnalystPageGrowth(final IWidget parent, final IArea area, final IIndividual ind) {
        super(parent, area);
        this.setColor(3355443);
        int y = 4;
        final IAlleleSpecies species = ind.getGenome().getPrimary();
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 12;
        if (ind instanceof ITree) {
            final ITree tree = (ITree)ind;
            final int mat = tree.getGenome().getMaturationTime();
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.growth.mature")).setColor(this.getColor());
            y += 12;
            new ControlTextCentered(this, y, TextFormatting.BOLD + TimeUtil.getTimeString(Math.round(1373.3999f * mat))).setColor(this.getColor());
            y += 22;
            final IBreedingSystem treeSystem = Binnie.GENETICS.getSystem((ISpeciesRoot)TreeManager.treeRoot);
            new ControlTextCentered(this, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.growth.height") + ": " + treeSystem.getAlleleName((IChromosomeType)EnumTreeChromosome.HEIGHT, ind.getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.HEIGHT))).setColor(this.getColor());
            y += 12;
            new ControlTextCentered(this, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.growth.girth") + ": " + treeSystem.getAlleleName((IChromosomeType)EnumTreeChromosome.GIRTH, ind.getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.GIRTH))).setColor(this.getColor());
        }
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.growth.title");
    }
}
