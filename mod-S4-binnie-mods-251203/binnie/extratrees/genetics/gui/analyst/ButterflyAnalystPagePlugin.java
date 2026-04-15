// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.gui.analyst;

import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.EnumTolerance;
import forestry.api.lepidopterology.IAlleleButterflyEffect;
import forestry.api.lepidopterology.IButterflyGenome;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import forestry.api.genetics.IChromosomeType;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import binnie.extratrees.ExtraTrees;
import binnie.genetics.api.analyst.IAnalystIcons;
import binnie.core.util.TimeUtil;
import net.minecraft.util.text.TextFormatting;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.util.I18N;
import binnie.core.gui.minecraft.control.ControlIconDisplay;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.genetics.api.analyst.IBehaviourPlugin;
import binnie.genetics.api.analyst.IBiologyPlugin;
import binnie.genetics.api.analyst.IClimatePlugin;
import binnie.genetics.api.analyst.IAnalystManager;
import binnie.core.api.gui.ITitledWidget;
import java.util.List;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.IButterfly;
import binnie.genetics.api.analyst.IAnalystPagePlugin;

public class ButterflyAnalystPagePlugin implements IAnalystPagePlugin<IButterfly>
{
    @Override
    public boolean handles(final IIndividual individual) {
        return individual instanceof IButterfly;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addAnalystPages(final IButterfly individual, final IWidget parent, final IArea pageSize, final List<ITitledWidget> analystPages, final IAnalystManager analystManager) {
        analystPages.add(analystManager.createClimatePage(parent, pageSize, individual, new ClimatePlugin()));
        analystPages.add(new AnalystPageSpecimen(parent, pageSize, individual));
        analystPages.add(analystManager.createBiologyPage(parent, pageSize, individual, new BiologyPlugin()));
        analystPages.add(analystManager.createBehaviorPage(parent, pageSize, individual, new BehaviorPlugin()));
    }
    
    private static class BiologyPlugin implements IBiologyPlugin<IButterfly>
    {
        @SideOnly(Side.CLIENT)
        @Override
        public int addBiologyPages(final IButterfly butterfly, final IWidget parent, int y, final IAnalystManager analystManager) {
            final IAnalystIcons icons = analystManager.getIcons();
            if (butterfly.getGenome().getNocturnal()) {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2, y, icons.getIconAllDay()).addTooltip(I18N.localise("genetics.gui.analyst.biology.allDay"));
            }
            else if (butterfly.getGenome().getPrimary().isNocturnal()) {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2, y, icons.getIconNight()).addTooltip(I18N.localise("genetics.gui.analyst.biology.night"));
            }
            else {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2, y, icons.getIconDaytime()).addTooltip(I18N.localise("genetics.gui.analyst.biology.day"));
            }
            if (!butterfly.getGenome().getTolerantFlyer()) {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2 + 24, y, icons.getIconNoRain()).addTooltip(I18N.localise("genetics.gui.analyst.biology.notRain"));
            }
            else {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2 + 24, y, icons.getIconRain()).addTooltip(I18N.localise("genetics.gui.analyst.biology.rain"));
            }
            if (butterfly.getGenome().getFireResist()) {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2 + 48, y, icons.getIconNoFire()).addTooltip(I18N.localise("genetics.gui.analyst.biology.nonflammable"));
            }
            else {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2 + 48, y, icons.getIconFire()).addTooltip(I18N.localise("genetics.gui.analyst.biology.flammable"));
            }
            y += 30;
            final int fertility = butterfly.getGenome().getFertility();
            if (fertility > 1) {
                new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.fertility.moths", fertility)).setColor(parent.getColor());
            }
            else {
                new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.fertility.moth")).setColor(parent.getColor());
            }
            y += 32;
            final float caterpillarMatureTime = 1365.3999f * Math.round((float)(butterfly.getGenome().getLifespan() / (butterfly.getGenome().getFertility() * 2)));
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.caterpillarGestation")).setColor(parent.getColor());
            y += 12;
            new ControlTextCentered(parent, y, TextFormatting.BOLD + TimeUtil.getMCDayString(caterpillarMatureTime)).setColor(parent.getColor());
            y += 22;
            final int speed = (int)(20.0f * butterfly.getGenome().getSpeed());
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.flightSpeed")).setColor(parent.getColor());
            y += 12;
            new ControlTextCentered(parent, y, TextFormatting.BOLD + I18N.localise("genetics.gui.analyst.biology.blocksPerSec", speed)).setColor(parent.getColor());
            y += 22;
            return y;
        }
    }
    
    private static class BehaviorPlugin implements IBehaviourPlugin<IButterfly>
    {
        @Override
        public int addBehaviourPages(final IButterfly individual, final IWidget parent, int y) {
            final IButterflyGenome genome = individual.getGenome();
            final String metabolismAlleleName = ExtraTrees.mothBreedingSystem.getAlleleName((IChromosomeType)EnumButterflyChromosome.METABOLISM, genome.getActiveAllele((IChromosomeType)EnumButterflyChromosome.METABOLISM));
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.behaviour.metabolism", metabolismAlleleName)).setColor(parent.getColor());
            y += 20;
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.behaviour.pollinatesNearby") + '\n' + genome.getFlowerProvider().getDescription()).setColor(parent.getColor());
            y += 20;
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.behaviour.everyTime", TimeUtil.getTimeString(1500))).setColor(parent.getColor());
            y += 22;
            final IAlleleButterflyEffect effect2 = genome.getEffect();
            if (!effect2.getUID().contains("None")) {
                final String effectDesc2 = I18N.localiseOrBlank("binniecore.allele." + effect2.getUID() + ".desc");
                final String loc2 = effectDesc2.isEmpty() ? I18N.localise("genetics.gui.analyst.behaviour.effect", effect2.getAlleleName()) : effectDesc2;
                new ControlText(parent, new Area(4, y, parent.getWidth() - 8, 0), loc2, TextJustification.TOP_CENTER).setColor(parent.getColor());
            }
            return y;
        }
    }
    
    private static class ClimatePlugin implements IClimatePlugin<IButterfly>
    {
        @Override
        public EnumTolerance getTemperatureTolerance(final IButterfly butterfly) {
            final IButterflyGenome genome = butterfly.getGenome();
            final IAlleleTolerance tolerance = (IAlleleTolerance)genome.getActiveAllele((IChromosomeType)EnumButterflyChromosome.TEMPERATURE_TOLERANCE);
            return tolerance.getValue();
        }
        
        @Override
        public EnumTolerance getHumidityTolerance(final IButterfly butterfly) {
            final IButterflyGenome genome = butterfly.getGenome();
            final IAlleleTolerance tolerance = (IAlleleTolerance)genome.getActiveAllele((IChromosomeType)EnumButterflyChromosome.HUMIDITY_TOLERANCE);
            return tolerance.getValue();
        }
        
        @Override
        public boolean showHumiditySection() {
            return true;
        }
    }
}
