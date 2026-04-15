// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.gui.analyst;

import binnie.core.api.genetics.IBreedingSystem;
import binnie.core.util.TimeUtil;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.util.I18N;
import net.minecraft.util.text.TextFormatting;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.arboriculture.TreeManager;
import binnie.core.Binnie;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.genetics.api.analyst.IBiologyPlugin;
import binnie.genetics.api.analyst.IAnalystManager;
import binnie.core.api.gui.ITitledWidget;
import java.util.List;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.ITree;
import binnie.genetics.api.analyst.IAnalystPagePlugin;

public class TreeAnalystPagePlugin implements IAnalystPagePlugin<ITree>
{
    @Override
    public boolean handles(final IIndividual individual) {
        return individual instanceof ITree;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addAnalystPages(final ITree individual, final IWidget parent, final IArea pageSize, final List<ITitledWidget> analystPages, final IAnalystManager analystManager) {
        analystPages.add(new AnalystPageFruit(parent, pageSize, individual, analystManager));
        analystPages.add(new AnalystPageWood(parent, pageSize, individual, analystManager));
        analystPages.add(analystManager.createBiologyPage(parent, pageSize, individual, new BiologyPlugin()));
        analystPages.add(new AnalystPageGrowth(parent, pageSize, (IIndividual)individual));
    }
    
    private static class BiologyPlugin implements IBiologyPlugin<ITree>
    {
        @SideOnly(Side.CLIENT)
        @Override
        public int addBiologyPages(final ITree tree, final IWidget parent, int y, final IAnalystManager analystManager) {
            final IBreedingSystem treeSystem = Binnie.GENETICS.getSystem((ISpeciesRoot)TreeManager.treeRoot);
            final String alleleName = treeSystem.getAlleleName((IChromosomeType)EnumTreeChromosome.SAPPINESS, tree.getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.SAPPINESS));
            new ControlTextCentered(parent, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.biology.sappiness", alleleName)).setColor(parent.getColor());
            y += 20;
            final int fertility = (int)(1.0f / tree.getGenome().getFertility());
            if (fertility > 1) {
                new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.fertility.leaves", fertility)).setColor(parent.getColor());
            }
            else {
                new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.fertility.leaf")).setColor(parent.getColor());
            }
            y += 22;
            final int butterflySpawn = Math.round(1365.3999f / (tree.getGenome().getSappiness() * tree.getGenome().getYield() * 0.5f));
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.mothSpawn.perLeaf", TimeUtil.getTimeString(butterflySpawn))).setColor(parent.getColor());
            y += 34;
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.plantTypes")).setColor(parent.getColor());
            y += 12;
            new ControlTextCentered(parent, y, TextFormatting.ITALIC + tree.getGenome().getPrimary().getPlantType().toString()).setColor(parent.getColor());
            return y;
        }
    }
}
