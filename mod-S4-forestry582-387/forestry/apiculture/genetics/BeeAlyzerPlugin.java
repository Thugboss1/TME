// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.core.config.Config;
import java.util.List;
import forestry.core.gui.widgets.WidgetManager;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.ItemStackWidget;
import forestry.core.utils.StringUtil;
import forestry.core.genetics.alleles.AlleleBoolean;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.AlleleManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.TextLayoutHelper;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.core.utils.Translator;
import forestry.api.apiculture.BeeManager;
import forestry.core.gui.GuiAlyzer;
import net.minecraft.client.gui.GuiScreen;
import forestry.api.apiculture.IAlleleBeeSpecies;
import java.util.Iterator;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import forestry.api.genetics.IAlyzerPlugin;

public class BeeAlyzerPlugin implements IAlyzerPlugin
{
    public static final BeeAlyzerPlugin INSTANCE;
    protected final Map<String, ItemStack> iconStacks;
    
    private BeeAlyzerPlugin() {
        this.iconStacks = new HashMap<String, ItemStack>();
        final NonNullList<ItemStack> beeList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        ModuleApiculture.getItems().beeDroneGE.addCreativeItems(beeList, false);
        for (final ItemStack beeStack : beeList) {
            final IAlleleBeeSpecies species = BeeGenome.getSpecies(beeStack);
            this.iconStacks.put(species.getUID(), beeStack);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage1(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final IBee bee = BeeManager.beeRoot.getMember(itemStack);
            if (bee == null) {
                return;
            }
            final EnumBeeType type = BeeManager.beeRoot.getType(itemStack);
            if (type == null) {
                return;
            }
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            textLayout.startPage(12, 90, 155);
            textLayout.drawLine(Translator.translateToLocal("for.gui.active"), 90);
            textLayout.drawLine(Translator.translateToLocal("for.gui.inactive"), 155);
            textLayout.newLine();
            textLayout.newLine();
            final String customPrimaryBeeKey = "for.bees.custom.beealyzer." + type.getName() + "." + bee.getGenome().getPrimary().getUnlocalizedName().replace("bees.species.", "");
            final String customSecondaryBeeKey = "for.bees.custom.beealyzer." + type.getName() + "." + bee.getGenome().getSecondary().getUnlocalizedName().replace("bees.species.", "");
            guiAlyzer.drawSpeciesRow(Translator.translateToLocal("for.gui.species"), bee, EnumBeeChromosome.SPECIES, GuiAlyzer.checkCustomName(customPrimaryBeeKey), GuiAlyzer.checkCustomName(customSecondaryBeeKey));
            textLayout.newLine();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.lifespan"), bee, EnumBeeChromosome.LIFESPAN);
            textLayout.newLine();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.speed"), bee, EnumBeeChromosome.SPEED);
            textLayout.newLine();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.pollination"), bee, EnumBeeChromosome.FLOWERING);
            textLayout.newLine();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.flowers"), bee, EnumBeeChromosome.FLOWER_PROVIDER);
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.fertility"), 12);
            final IAlleleInteger primaryFertility = (IAlleleInteger)bee.getGenome().getActiveAllele(EnumBeeChromosome.FERTILITY);
            final IAlleleInteger secondaryFertility = (IAlleleInteger)bee.getGenome().getInactiveAllele(EnumBeeChromosome.FERTILITY);
            guiAlyzer.drawFertilityInfo(primaryFertility.getValue(), 90, guiAlyzer.getColorCoding(primaryFertility.isDominant()), 0);
            guiAlyzer.drawFertilityInfo(secondaryFertility.getValue(), 155, guiAlyzer.getColorCoding(secondaryFertility.isDominant()), 0);
            textLayout.newLine();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.area"), bee, EnumBeeChromosome.TERRITORY);
            textLayout.newLine();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.effect"), bee, EnumBeeChromosome.EFFECT);
            textLayout.newLine();
            textLayout.endPage();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage2(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final IBee bee = BeeManager.beeRoot.getMember(itemStack);
            if (bee == null) {
                return;
            }
            final EnumBeeType type = BeeManager.beeRoot.getType(itemStack);
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            textLayout.startPage(12, 90, 155);
            textLayout.drawLine(Translator.translateToLocal("for.gui.active"), 90);
            textLayout.drawLine(Translator.translateToLocal("for.gui.inactive"), 155);
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.climate"), AlleleManager.climateHelper.toDisplay(bee.getGenome().getPrimary().getTemperature()), AlleleManager.climateHelper.toDisplay(bee.getGenome().getSecondary().getTemperature()), bee, EnumBeeChromosome.SPECIES);
            textLayout.newLine();
            final IAlleleTolerance tempToleranceActive = (IAlleleTolerance)bee.getGenome().getActiveAllele(EnumBeeChromosome.TEMPERATURE_TOLERANCE);
            final IAlleleTolerance tempToleranceInactive = (IAlleleTolerance)bee.getGenome().getInactiveAllele(EnumBeeChromosome.TEMPERATURE_TOLERANCE);
            textLayout.drawLine("  " + Translator.translateToLocal("for.gui.tolerance"), 12);
            guiAlyzer.drawToleranceInfo(tempToleranceActive, 90);
            guiAlyzer.drawToleranceInfo(tempToleranceInactive, 155);
            textLayout.newLine(16);
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.humidity"), AlleleManager.climateHelper.toDisplay(bee.getGenome().getPrimary().getHumidity()), AlleleManager.climateHelper.toDisplay(bee.getGenome().getSecondary().getHumidity()), bee, EnumBeeChromosome.SPECIES);
            textLayout.newLine();
            final IAlleleTolerance humidToleranceActive = (IAlleleTolerance)bee.getGenome().getActiveAllele(EnumBeeChromosome.HUMIDITY_TOLERANCE);
            final IAlleleTolerance humidToleranceInactive = (IAlleleTolerance)bee.getGenome().getInactiveAllele(EnumBeeChromosome.HUMIDITY_TOLERANCE);
            textLayout.drawLine("  " + Translator.translateToLocal("for.gui.tolerance"), 12);
            guiAlyzer.drawToleranceInfo(humidToleranceActive, 90);
            guiAlyzer.drawToleranceInfo(humidToleranceInactive, 155);
            textLayout.newLine(16);
            final String yes = Translator.translateToLocal("for.yes");
            final String no = Translator.translateToLocal("for.no");
            String nocturnal0;
            String diurnal0;
            if (bee.getGenome().getNeverSleeps()) {
                diurnal0 = (nocturnal0 = yes);
            }
            else {
                nocturnal0 = (bee.getGenome().getPrimary().isNocturnal() ? yes : no);
                diurnal0 = (bee.getGenome().getPrimary().isNocturnal() ? no : yes);
            }
            String nocturnal2;
            String diurnal2;
            if (((AlleleBoolean)bee.getGenome().getInactiveAllele(EnumBeeChromosome.NEVER_SLEEPS)).getValue()) {
                diurnal2 = (nocturnal2 = yes);
            }
            else {
                nocturnal2 = (bee.getGenome().getSecondary().isNocturnal() ? yes : no);
                diurnal2 = (bee.getGenome().getSecondary().isNocturnal() ? no : yes);
            }
            textLayout.drawLine(Translator.translateToLocal("for.gui.diurnal"), 12);
            textLayout.drawLine(diurnal0, 90, guiAlyzer.getColorCoding(false));
            textLayout.drawLine(diurnal2, 155, guiAlyzer.getColorCoding(false));
            textLayout.newLineCompressed();
            textLayout.drawLine(Translator.translateToLocal("for.gui.nocturnal"), 12);
            textLayout.drawLine(nocturnal0, 90, guiAlyzer.getColorCoding(false));
            textLayout.drawLine(nocturnal2, 155, guiAlyzer.getColorCoding(false));
            textLayout.newLineCompressed();
            String primary = StringUtil.readableBoolean(bee.getGenome().getToleratesRain(), yes, no);
            String secondary = StringUtil.readableBoolean(((AlleleBoolean)bee.getGenome().getInactiveAllele(EnumBeeChromosome.TOLERATES_RAIN)).getValue(), yes, no);
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.flyer"), primary, secondary, bee, EnumBeeChromosome.TOLERATES_RAIN);
            textLayout.newLineCompressed();
            primary = StringUtil.readableBoolean(bee.getGenome().getCaveDwelling(), yes, no);
            secondary = StringUtil.readableBoolean(((AlleleBoolean)bee.getGenome().getInactiveAllele(EnumBeeChromosome.CAVE_DWELLING)).getValue(), yes, no);
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.cave"), primary, secondary, bee, EnumBeeChromosome.CAVE_DWELLING);
            textLayout.newLine();
            if (type == EnumBeeType.PRINCESS || type == EnumBeeType.QUEEN) {
                String displayTextKey = "for.bees.stock.pristine";
                if (!bee.isNatural()) {
                    displayTextKey = "for.bees.stock.ignoble";
                }
                final String displayText = Translator.translateToLocal(displayTextKey);
                textLayout.drawCenteredLine(displayText, 8, 208, guiAlyzer.getFontColor().get("gui.beealyzer.binomial"));
            }
            if (bee.getGeneration() >= 0) {
                textLayout.newLineCompressed();
                final String displayText = Translator.translateToLocalFormatted("for.gui.beealyzer.generations", bee.getGeneration());
                textLayout.drawCenteredLine(displayText, 8, 208, guiAlyzer.getFontColor().get("gui.beealyzer.binomial"));
            }
            textLayout.endPage();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage3(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final IBee bee = BeeManager.beeRoot.getMember(itemStack);
            if (bee == null) {
                return;
            }
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            final WidgetManager widgetManager = guiAlyzer.getWidgetManager();
            textLayout.startPage(12, 90, 155);
            textLayout.drawLine(Translator.translateToLocal("for.gui.beealyzer.produce") + ":", 12);
            textLayout.newLine();
            int x = 12;
            for (final ItemStack stack : bee.getProduceList()) {
                widgetManager.add(new ItemStackWidget(widgetManager, x, textLayout.getLineY(), stack));
                x += 18;
                if (x > 148) {
                    x = 12;
                    textLayout.newLine();
                }
            }
            textLayout.newLine();
            textLayout.newLine();
            textLayout.newLine();
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.beealyzer.specialty") + ":", 12);
            textLayout.newLine();
            x = 12;
            for (final ItemStack stack : bee.getSpecialtyList()) {
                widgetManager.add(new ItemStackWidget(widgetManager, x, textLayout.getLineY(), stack));
                x += 18;
                if (x > 148) {
                    x = 12;
                    textLayout.newLine();
                }
            }
            textLayout.endPage();
        }
    }
    
    @Override
    public Map<String, ItemStack> getIconStacks() {
        return this.iconStacks;
    }
    
    @Override
    public List<String> getHints() {
        return Config.hints.get((Object)"beealyzer");
    }
    
    static {
        INSTANCE = new BeeAlyzerPlugin();
    }
}
