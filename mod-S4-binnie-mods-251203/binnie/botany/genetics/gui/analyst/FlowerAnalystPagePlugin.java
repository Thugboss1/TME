// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.genetics.gui.analyst;

import binnie.botany.api.genetics.IFlowerGenome;
import forestry.api.genetics.IChromosomeType;
import binnie.botany.api.genetics.EnumFlowerChromosome;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.EnumTolerance;
import net.minecraft.util.text.TextFormatting;
import binnie.core.gui.controls.ControlTextCentered;
import binnie.core.util.I18N;
import binnie.core.util.TimeUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.genetics.api.analyst.IBiologyPlugin;
import binnie.genetics.api.analyst.IClimatePlugin;
import binnie.genetics.api.analyst.IAnalystManager;
import binnie.core.api.gui.ITitledWidget;
import java.util.List;
import binnie.core.api.gui.IArea;
import binnie.core.api.gui.IWidget;
import forestry.api.genetics.IIndividual;
import binnie.botany.api.genetics.IFlower;
import binnie.genetics.api.analyst.IAnalystPagePlugin;

public class FlowerAnalystPagePlugin implements IAnalystPagePlugin<IFlower>
{
    @Override
    public boolean handles(final IIndividual individual) {
        return individual instanceof IFlower;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addAnalystPages(final IFlower individual, final IWidget parent, final IArea pageSize, final List<ITitledWidget> analystPages, final IAnalystManager analystManager) {
        analystPages.add(analystManager.createClimatePage(parent, pageSize, individual, new ClimatePlugin()));
        analystPages.add(new AnalystPageSoil(parent, pageSize, individual));
        analystPages.add(analystManager.createBiologyPage(parent, pageSize, individual, new BiologyPlugin()));
        analystPages.add(new AnalystPageAppearance(parent, pageSize, individual));
    }
    
    private static class BiologyPlugin implements IBiologyPlugin<IFlower>
    {
        @SideOnly(Side.CLIENT)
        @Override
        public int addBiologyPages(final IFlower flower, final IWidget parent, int y, final IAnalystManager analystManager) {
            y += 10;
            final int butterflySpawn2 = Math.round(1365.3999f / (flower.getGenome().getSappiness() * 0.2f));
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.mothSpawn", TimeUtil.getTimeString(butterflySpawn2))).setColor(parent.getColor());
            y += 30;
            final int fertility = flower.getGenome().getFertility();
            float chanceDispersal = 0.8f;
            chanceDispersal += 0.2f * fertility;
            if (chanceDispersal > 1.0f) {
                chanceDispersal = 1.0f;
            }
            float chancePollinate = 0.6f;
            chancePollinate += 0.25f * fertility;
            if (chancePollinate > 1.0f) {
                chancePollinate = 1.0f;
            }
            final float maxAge = (float)flower.getMaxAge();
            final float ageChance = flower.getGenome().getAgeChance();
            final float dispersalTime = 1365.3999f / chanceDispersal;
            final float pollinateTime = 1365.3999f / chancePollinate;
            final float lifespan2 = maxAge * 20.0f * 68.27f / ageChance;
            final float floweringLifespan = (maxAge - 1.0f) * 20.0f * 68.27f / ageChance - 1365.3999f;
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.averageLifespan")).setColor(parent.getColor());
            y += 12;
            new ControlTextCentered(parent, y, TextFormatting.BOLD + TimeUtil.getMCDayString(lifespan2)).setColor(parent.getColor());
            y += 22;
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.seedDispersal")).setColor(parent.getColor());
            y += 12;
            new ControlTextCentered(parent, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.biology.perLifetime", (int)(floweringLifespan / dispersalTime))).setColor(parent.getColor());
            y += 22;
            new ControlTextCentered(parent, y, I18N.localise("genetics.gui.analyst.biology.pollination")).setColor(parent.getColor());
            y += 12;
            new ControlTextCentered(parent, y, TextFormatting.ITALIC + I18N.localise("genetics.gui.analyst.biology.perLifetime", (int)(floweringLifespan / pollinateTime))).setColor(parent.getColor());
            y += 22;
            return y;
        }
    }
    
    private static class ClimatePlugin implements IClimatePlugin<IFlower>
    {
        @Override
        public EnumTolerance getTemperatureTolerance(final IFlower flower) {
            final IFlowerGenome genome = flower.getGenome();
            final IAlleleTolerance tolerance = (IAlleleTolerance)genome.getActiveAllele((IChromosomeType)EnumFlowerChromosome.TEMPERATURE_TOLERANCE);
            return tolerance.getValue();
        }
        
        @Override
        public EnumTolerance getHumidityTolerance(final IFlower flower) {
            return EnumTolerance.BOTH_5;
        }
        
        @Override
        public boolean showHumiditySection() {
            return false;
        }
    }
}
