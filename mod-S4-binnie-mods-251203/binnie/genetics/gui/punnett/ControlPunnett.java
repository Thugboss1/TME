// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.punnett;

import java.util.Iterator;
import java.util.List;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.geometry.TextJustification;
import java.util.LinkedList;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.IChromosomeType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IArea;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Area;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.controls.core.Control;

public class ControlPunnett extends Control
{
    private static final int BOX_WIDTH = 80;
    private static final int BOX_HEIGHT = 28;
    
    protected ControlPunnett(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 240, 240);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        RenderUtil.drawSolidRect(new Area(0, 28, 240, 1), 11184810);
        RenderUtil.drawSolidRect(new Area(40, 56, Math.round(200.0f), 1), 11184810);
        RenderUtil.drawSolidRect(new Area(80, 0, 1, 84), 11184810);
        RenderUtil.drawSolidRect(new Area(160, 14, 1, Math.round(70.0f)), 11184810);
    }
    
    public void setup(final IChromosomeType chromosome, final IIndividual ind1, final IIndividual ind2, final ISpeciesRoot root) {
        this.deleteAllChildren();
        if (chromosome == null || ind1 == null || ind2 == null || root == null) {
            return;
        }
        final IAllele primary1 = ind1.getGenome().getActiveAllele(chromosome);
        final IAllele primary2 = ind2.getGenome().getActiveAllele(chromosome);
        final IAllele secondary1 = ind1.getGenome().getInactiveAllele(chromosome);
        final IAllele secondary2 = ind2.getGenome().getInactiveAllele(chromosome);
        int x = 1;
        int y = 1;
        for (final IAllele allele1 : new IAllele[] { primary1, secondary1 }) {
            y = 1;
            for (final IAllele allele2 : new IAllele[] { primary2, secondary2 }) {
                final List<IAllele> alleles = new LinkedList<IAllele>();
                if (allele1.isDominant() && !allele2.isDominant()) {
                    alleles.add(allele1);
                }
                else if (allele2.isDominant() && !allele1.isDominant()) {
                    alleles.add(allele2);
                }
                else {
                    alleles.add(allele1);
                    if (allele1 != allele2) {
                        alleles.add(allele2);
                    }
                }
                final StringBuilder text = new StringBuilder();
                for (final IAllele allele3 : alleles) {
                    text.append(allele3.getAlleleName()).append(": ").append(25.0f / alleles.size()).append("%\n");
                }
                new ControlText(this, new Area(x * 80, 28 * y, 80, 28), text.toString(), TextJustification.TOP_CENTER).setColor(11184810);
                ++y;
            }
            ++x;
        }
        new ControlText(this, new Area(80, 0, 80, 28), '\n' + primary1.getAlleleName(), TextJustification.TOP_CENTER).setColor(11184810);
        new ControlText(this, new Area(160, 0, 80, 28), '\n' + secondary1.getAlleleName(), TextJustification.TOP_CENTER).setColor(11184810);
        new ControlText(this, new Area(0, 28, 80, 28), primary2.getAlleleName(), TextJustification.TOP_CENTER).setColor(11184810);
        new ControlText(this, new Area(0, 56, 80, 28), primary2.getAlleleName(), TextJustification.TOP_CENTER).setColor(11184810);
    }
}
