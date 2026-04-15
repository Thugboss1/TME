// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.gui.analyst;

import java.util.Iterator;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.ITreeGenome;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import java.util.Collection;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import net.minecraft.item.ItemStack;
import binnie.core.util.UniqueItemStackSet;
import binnie.core.util.I18N;
import binnie.core.gui.minecraft.control.ControlIconDisplay;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.genetics.IAlleleBoolean;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
import binnie.genetics.api.analyst.IAnalystManager;
import forestry.api.arboriculture.ITree;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.ITitledWidget;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class AnalystPageWood extends Control implements ITitledWidget
{
    public AnalystPageWood(final IWidget parent, final IArea area, final ITree ind, final IAnalystManager analystManager) {
        super(parent, area);
        this.setColor(6697728);
        final ITreeGenome genome = ind.getGenome();
        int y = 4;
        new ControlTextCentered(this, y, TextFormatting.UNDERLINE + this.getTitle()).setColor(this.getColor());
        y += 12;
        if (((IAlleleBoolean)ind.getGenome().getActiveAllele((IChromosomeType)EnumTreeChromosome.FIREPROOF)).getValue()) {
            new ControlIconDisplay(this, (this.getWidth() - 16) / 2, y, analystManager.getIcons().getIconNoFire()).addTooltip(I18N.localise("genetics.gui.analyst.wood.fireproof"));
        }
        else {
            new ControlIconDisplay(this, (this.getWidth() - 16) / 2, y, analystManager.getIcons().getIconFire()).addTooltip(I18N.localise("genetics.gui.analyst.wood.flammable"));
        }
        y += 30;
        final Collection<ItemStack> products = new UniqueItemStackSet();
        final IAlleleTreeSpecies treeSpecies = genome.getPrimary();
        final ItemStack stackWood = treeSpecies.getWoodProvider().getWoodStack();
        if (!stackWood.func_190926_b()) {
            products.add(stackWood);
        }
        if (products.size() > 0) {
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.wood.logs")).setColor(this.getColor());
            y += 10;
            final int w = products.size() * 18 - 2;
            int i = 0;
            for (final ItemStack stack : products) {
                final ControlItemDisplay d = new ControlItemDisplay(this, (this.getWidth() - w) / 2 + 18 * i, y);
                d.setTooltip();
                d.setItemStack(stack);
                ++i;
            }
            y += 26;
        }
        final Collection<ItemStack> allProducts = new UniqueItemStackSet();
        allProducts.addAll(products);
        final Collection<ItemStack> refinedProducts = new UniqueItemStackSet();
        refinedProducts.addAll(analystManager.getAllProductsAndFluids(allProducts));
        if (refinedProducts.size() > 0) {
            y = analystManager.drawRefined(this, I18N.localise("genetics.gui.analyst.wood.refined"), y, refinedProducts);
            y += 8;
        }
        if (products.size() == 0) {
            new ControlTextCentered(this, y, I18N.localise("genetics.gui.analyst.wood.noFruits")).setColor(this.getColor());
            y += 28;
        }
        this.setSize(new Point(this.getWidth(), y + 8));
    }
    
    @Override
    public String getTitle() {
        return I18N.localise("genetics.gui.analyst.wood.title");
    }
}
