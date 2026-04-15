// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.gui.database;

import net.minecraft.item.ItemStack;
import java.util.Iterator;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import binnie.botany.api.genetics.IFlowerGenome;
import binnie.botany.api.genetics.IFlower;
import forestry.api.genetics.IAllele;
import binnie.core.api.gui.IPoint;
import binnie.core.gui.geometry.Point;
import binnie.core.gui.minecraft.control.ControlItemDisplay;
import forestry.api.genetics.ISpeciesType;
import binnie.botany.api.genetics.EnumFlowerStage;
import forestry.api.genetics.IIndividual;
import binnie.botany.core.BotanyCore;
import forestry.api.genetics.IChromosomeType;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import binnie.botany.api.IBotanyColored;
import binnie.botany.EnumHelper;
import binnie.core.gui.controls.core.Control;
import binnie.core.gui.controls.scroll.ControlScrollableContent;
import binnie.core.api.gui.IArea;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.util.I18N;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.controls.ControlText;
import binnie.botany.api.BotanyAPI;
import forestry.api.genetics.IAlleleSpecies;
import binnie.core.gui.database.DatabaseTab;
import binnie.core.api.gui.IWidget;
import binnie.core.gui.database.PageSpecies;

public class PageSpeciesFlowerGenome extends PageSpecies
{
    public PageSpeciesFlowerGenome(final IWidget parent, final DatabaseTab tab) {
        super(parent, tab);
    }
    
    @Override
    public void onValueChanged(final IAlleleSpecies species) {
        this.deleteAllChildren();
        final IAllele[] template = BotanyAPI.flowerRoot.getTemplate(species.getUID());
        if (template == null) {
            return;
        }
        final IFlower flower = BotanyAPI.flowerRoot.templateAsIndividual(template);
        final IFlowerGenome genome = flower.getGenome();
        final IAlleleFlowerSpecies flowerSpecies = genome.getPrimary();
        final int w = 144;
        final int h = 176;
        new ControlText(this, new Area(0, 4, w, 16), I18N.localise("botany.gui.database.tab.genome.title"), TextJustification.MIDDLE_CENTER);
        final ControlScrollableContent scrollable = new ControlScrollableContent(this, 4, 20, w - 8, h - 8 - 16, 12);
        final Control contents = new Control(scrollable, 0, 0, w - 8 - 12, h - 8 - 16);
        final int tw = w - 8 - 12;
        final int w2 = 55;
        final int w3 = tw - 50;
        int y = 0;
        final int th = 14;
        final int th2 = 18;
        new ControlText(contents, new Area(0, y, w2, th), I18N.localise("botany.gui.database.tab.genome.temp"), TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(w2, y, w3, th), flowerSpecies.getTemperature().getName(), TextJustification.MIDDLE_LEFT);
        y += th;
        new ControlText(contents, new Area(0, y, w2, th), I18N.localise("botany.gui.database.tab.genome.moist"), TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(w2, y, w3, th), EnumHelper.getLocalisedName(flowerSpecies.getMoisture(), false), TextJustification.MIDDLE_LEFT);
        y += th;
        new ControlText(contents, new Area(0, y, w2, th), I18N.localise("botany.gui.database.tab.genome.ph"), TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(w2, y, w3, th), EnumHelper.getLocalisedName(flowerSpecies.getPH(), false), TextJustification.MIDDLE_LEFT);
        y += th;
        new ControlText(contents, new Area(0, y, w2, th), I18N.localise("botany.gui.database.tab.genome.fertility"), TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(w2, y, w3, th), genome.getFertility() + "x", TextJustification.MIDDLE_LEFT);
        y += th;
        final float lifespan = genome.getLifespan() * 68.27f / genome.getAgeChance() / 24000.0f;
        final String lifespanValue = String.format("%.2f", lifespan);
        new ControlText(contents, new Area(0, y, w2, th), I18N.localise("botany.gui.database.tab.genome.lifespan"), TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(w2, y, w3, th), I18N.localise("botany.gui.database.tab.genome.lifespan.value", lifespanValue), TextJustification.MIDDLE_LEFT);
        y += th;
        new ControlText(contents, new Area(0, y, w2, th), I18N.localise("botany.gui.database.tab.genome.nectar"), TextJustification.MIDDLE_RIGHT);
        new ControlText(contents, new Area(w2, y, w3, th), genome.getActiveAllele((IChromosomeType)EnumFlowerChromosome.SAPPINESS).getAlleleName(), TextJustification.MIDDLE_LEFT);
        y += th;
        int x = w2;
        int tot = 0;
        for (final IIndividual vid : BotanyCore.getFlowerRoot().getIndividualTemplates()) {
            if (vid.getGenome().getPrimary() == flowerSpecies) {
                if (tot > 0 && tot % 3 == 0) {
                    x -= 54;
                    y += 18;
                }
                final ItemStack stack = BotanyCore.getFlowerRoot().getMemberStack(vid, (ISpeciesType)EnumFlowerStage.FLOWER);
                final ControlItemDisplay display = new ControlItemDisplay(contents, x, y);
                display.setItemStack(stack);
                ++tot;
                x += 18;
            }
        }
        final int numOfLines = 1 + (tot - 1) / 3;
        new ControlText(contents, new Area(0, y - (numOfLines - 1) * 18, w2, 4 + 18 * numOfLines), I18N.localise("botany.gui.database.tab.genome.varieties"), TextJustification.MIDDLE_RIGHT);
        y += th;
        contents.setSize(new Point(contents.getSize().xPos(), y));
        scrollable.setScrollableContent(contents);
    }
}
