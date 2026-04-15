// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.genetics.gui.analyst;

import forestry.api.apiculture.IBeeGenome;
import forestry.api.genetics.IChromosomeType;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.EnumTolerance;
import net.minecraft.util.math.Vec3i;
import forestry.api.apiculture.IAlleleBeeEffect;
import binnie.core.gui.CraftGUI;
import binnie.core.gui.controls.ControlText;
import binnie.core.gui.geometry.TextJustification;
import binnie.core.gui.geometry.Area;
import binnie.genetics.api.analyst.IAnalystIcons;
import binnie.core.util.TimeUtil;
import forestry.apiculture.ModuleApiculture;
import binnie.core.gui.controls.ControlTextCentered;
import net.minecraft.util.text.TextFormatting;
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
import forestry.api.apiculture.IBee;
import binnie.genetics.api.analyst.IAnalystPagePlugin;

public class AnalystPagePlugin implements IAnalystPagePlugin<IBee>
{
    @Override
    public boolean handles(final IIndividual individual) {
        return individual instanceof IBee;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addAnalystPages(final IBee individual, final IWidget parent, final IArea pageSize, final List<ITitledWidget> analystPages, final IAnalystManager analystManager) {
        analystPages.add(analystManager.createClimatePage(parent, pageSize, individual, new ClimatePlugin()));
        analystPages.add(new AnalystPageBeeProducts(parent, pageSize, individual, analystManager));
        analystPages.add(analystManager.createBiologyPage(parent, pageSize, individual, new BiologyPlugin()));
        analystPages.add(analystManager.createBehaviorPage(parent, pageSize, individual, new BehaviorPlugin()));
    }
    
    private static class BiologyPlugin implements IBiologyPlugin<IBee>
    {
        @SideOnly(Side.CLIENT)
        @Override
        public int addBiologyPages(final IBee bee, final IWidget parent, int y, final IAnalystManager analystManager) {
            final IAnalystIcons icons = analystManager.getIcons();
            if (bee.getGenome().getNeverSleeps()) {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2, y, icons.getIconAllDay()).addTooltip(I18N.localise("genetics.gui.analyst.biology.allDay"));
            }
            else if (bee.getGenome().getPrimary().isNocturnal()) {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2, y, icons.getIconNight()).addTooltip(I18N.localise("genetics.gui.analyst.biology.night"));
            }
            else {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2, y, icons.getIconDaytime()).addTooltip(I18N.localise("genetics.gui.analyst.biology.day"));
            }
            if (!bee.getGenome().getToleratesRain()) {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2 + 24, y, icons.getIconNoRain()).addTooltip(I18N.localise("genetics.gui.analyst.biology.notRain"));
            }
            else {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2 + 24, y, icons.getIconRain()).addTooltip(I18N.localise("genetics.gui.analyst.biology.rain"));
            }
            if (bee.getGenome().getCaveDwelling()) {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2 + 48, y, icons.getIconNoSky()).addTooltip(I18N.localise("genetics.gui.analyst.biology.underground"));
            }
            else {
                new ControlIconDisplay(parent, (parent.getWidth() - 64) / 2 + 48, y, icons.getIconSky()).addTooltip(I18N.localise("genetics.gui.analyst.biology.notUnderground"));
            }
            y += 30;
            final int fertility = bee.getGenome().getFertility();
            if (fertility > 1) {
                new ControlTextCentered(parent, y, TextFormatting.BOLD + I18N.localise("genetics.gui.analyst.biology.fertility.drones", fertility)).setColor(parent.getColor());
            }
            else {
                new ControlTextCentered(parent, y, TextFormatting.BOLD + I18N.localise("genetics.gui.analyst.biology.fertility.drone")).setColor(parent.getColor());
            }
            y += 22;
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.averageLifespan")).setColor(parent.getColor());
            y += 12;
            final int lifespan = bee.getGenome().getLifespan() * ModuleApiculture.ticksPerBeeWorkCycle;
            new ControlTextCentered(parent, y, TextFormatting.BOLD + TimeUtil.getMCDayString(lifespan * (bee.getGenome().getNeverSleeps() ? 1.0f : 2.0f))).setColor(parent.getColor());
            y += 22;
            return y;
        }
    }
    
    private static class BehaviorPlugin implements IBehaviourPlugin<IBee>
    {
        @SideOnly(Side.CLIENT)
        @Override
        public int addBehaviourPages(final IBee bee, final IWidget parent, int y) {
            y += 8;
            final int fertility = bee.getGenome().getFlowering();
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.behaviour.pollinatesNearby") + '\n' + bee.getGenome().getFlowerProvider().getDescription()).setColor(parent.getColor());
            y += 20;
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.behaviour.everyTime", TimeUtil.getTimeString(ModuleApiculture.ticksPerBeeWorkCycle * 100 / fertility))).setColor(parent.getColor());
            y += 22;
            final IAlleleBeeEffect effect = bee.getGenome().getEffect();
            final Vec3i t = bee.getGenome().getTerritory();
            if (!effect.getUID().contains("None")) {
                final String effectDesc = I18N.localiseOrBlank("binniecore.allele." + effect.getUID() + ".desc");
                final String loc = effectDesc.isEmpty() ? I18N.localise("genetics.gui.analyst.behaviour.effect", effect.getAlleleName()) : effectDesc;
                new ControlText(parent, new Area(4, y, parent.getWidth() - 8, 0), loc, TextJustification.TOP_CENTER).setColor(parent.getColor());
                y += (int)(CraftGUI.RENDER.textHeight(loc, parent.getWidth() - 8) + 1.0f);
                new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.behaviour.withinBlocks", (int)(t.func_177958_n() / 2.0f))).setColor(parent.getColor());
                y += 22;
            }
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.behaviour.territory", t.func_177958_n(), t.func_177956_o(), t.func_177952_p())).setColor(parent.getColor());
            y += 22;
            return y;
        }
    }
    
    private static class ClimatePlugin implements IClimatePlugin<IBee>
    {
        @Override
        public EnumTolerance getTemperatureTolerance(final IBee bee) {
            final IBeeGenome genome = bee.getGenome();
            final IAlleleTolerance tolerance = (IAlleleTolerance)genome.getActiveAllele((IChromosomeType)EnumBeeChromosome.TEMPERATURE_TOLERANCE);
            return tolerance.getValue();
        }
        
        @Override
        public EnumTolerance getHumidityTolerance(final IBee bee) {
            final IBeeGenome genome = bee.getGenome();
            final IAlleleTolerance tolerance = (IAlleleTolerance)genome.getActiveAllele((IChromosomeType)EnumBeeChromosome.HUMIDITY_TOLERANCE);
            return tolerance.getValue();
        }
        
        @Override
        public boolean showHumiditySection() {
            return true;
        }
    }
}
