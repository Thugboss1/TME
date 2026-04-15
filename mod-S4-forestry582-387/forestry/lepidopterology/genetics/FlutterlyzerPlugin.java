// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.core.config.Config;
import java.util.List;
import net.minecraft.client.Minecraft;
import forestry.core.utils.StringUtil;
import forestry.core.genetics.alleles.AlleleBoolean;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.AlleleManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.TextLayoutHelper;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.genetics.IAlleleFlowers;
import forestry.api.genetics.IAlleleInteger;
import forestry.core.genetics.GenericRatings;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.core.utils.Translator;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.core.gui.GuiAlyzer;
import net.minecraft.client.gui.GuiScreen;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import java.util.Iterator;
import forestry.lepidopterology.ModuleLepidopterology;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import forestry.api.genetics.IAlyzerPlugin;

public class FlutterlyzerPlugin implements IAlyzerPlugin
{
    public static final FlutterlyzerPlugin INSTANCE;
    protected final Map<String, ItemStack> iconStacks;
    
    private FlutterlyzerPlugin() {
        this.iconStacks = new HashMap<String, ItemStack>();
        final NonNullList<ItemStack> butterflyList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        ModuleLepidopterology.getItems().butterflyGE.addCreativeItems(butterflyList, false);
        for (final ItemStack butterflyStack : butterflyList) {
            final IAlleleButterflySpecies species = ButterflyGenome.getSpecies(butterflyStack);
            this.iconStacks.put(species.getUID(), butterflyStack);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage1(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final IButterfly butterfly = ButterflyManager.butterflyRoot.getMember(itemStack);
            if (butterfly == null) {
                return;
            }
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            textLayout.startPage(12, 90, 155);
            textLayout.drawLine(Translator.translateToLocal("for.gui.active"), 90);
            textLayout.drawLine(Translator.translateToLocal("for.gui.inactive"), 155);
            textLayout.newLine();
            textLayout.newLine();
            guiAlyzer.drawSpeciesRow(Translator.translateToLocal("for.gui.species"), butterfly, EnumButterflyChromosome.SPECIES, null, null);
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.size"), butterfly.getGenome().getActiveAllele(EnumButterflyChromosome.SIZE).getAlleleName(), butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.SIZE).getAlleleName(), butterfly, EnumButterflyChromosome.SPEED);
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.lifespan"), butterfly.getGenome().getActiveAllele(EnumButterflyChromosome.LIFESPAN).getAlleleName(), butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.LIFESPAN).getAlleleName(), butterfly, EnumButterflyChromosome.LIFESPAN);
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.speed"), butterfly.getGenome().getActiveAllele(EnumButterflyChromosome.SPEED).getAlleleName(), butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.SPEED).getAlleleName(), butterfly, EnumButterflyChromosome.SPEED);
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.metabolism"), GenericRatings.rateMetabolism(butterfly.getGenome().getMetabolism()), GenericRatings.rateMetabolism(((IAlleleInteger)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.METABOLISM)).getValue()), butterfly, EnumButterflyChromosome.METABOLISM);
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.fertility"), 12);
            guiAlyzer.drawFertilityInfo(butterfly.getGenome().getFertility(), 90, guiAlyzer.getColorCoding(butterfly.getGenome().getActiveAllele(EnumButterflyChromosome.FERTILITY).isDominant()), 8);
            guiAlyzer.drawFertilityInfo(((IAlleleInteger)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.FERTILITY)).getValue(), 155, guiAlyzer.getColorCoding(butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.FERTILITY).isDominant()), 8);
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.flowers"), butterfly.getGenome().getFlowerProvider().getDescription(), ((IAlleleFlowers)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.FLOWER_PROVIDER)).getProvider().getDescription(), butterfly, EnumButterflyChromosome.FLOWER_PROVIDER);
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.effect"), butterfly.getGenome().getEffect().getAlleleName(), butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.EFFECT).getAlleleName(), butterfly, EnumButterflyChromosome.EFFECT);
            textLayout.newLine();
            textLayout.endPage();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage2(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final IButterfly butterfly = ButterflyManager.butterflyRoot.getMember(itemStack);
            if (butterfly == null) {
                return;
            }
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            textLayout.startPage(12, 90, 155);
            textLayout.drawLine(Translator.translateToLocal("for.gui.active"), 90);
            textLayout.drawLine(Translator.translateToLocal("for.gui.inactive"), 155);
            textLayout.newLine();
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.climate"), AlleleManager.climateHelper.toDisplay(butterfly.getGenome().getPrimary().getTemperature()), AlleleManager.climateHelper.toDisplay(butterfly.getGenome().getPrimary().getTemperature()), butterfly, EnumButterflyChromosome.SPECIES);
            textLayout.newLine();
            final IAlleleTolerance tempToleranceActive = (IAlleleTolerance)butterfly.getGenome().getActiveAllele(EnumButterflyChromosome.TEMPERATURE_TOLERANCE);
            final IAlleleTolerance tempToleranceInactive = (IAlleleTolerance)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.TEMPERATURE_TOLERANCE);
            textLayout.drawLine("  " + Translator.translateToLocal("for.gui.tolerance"), 12);
            guiAlyzer.drawToleranceInfo(tempToleranceActive, 90);
            guiAlyzer.drawToleranceInfo(tempToleranceInactive, 155);
            textLayout.newLine();
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.humidity"), AlleleManager.climateHelper.toDisplay(butterfly.getGenome().getPrimary().getHumidity()), AlleleManager.climateHelper.toDisplay(butterfly.getGenome().getPrimary().getHumidity()), butterfly, EnumButterflyChromosome.SPECIES);
            textLayout.newLine();
            final IAlleleTolerance humidToleranceActive = (IAlleleTolerance)butterfly.getGenome().getActiveAllele(EnumButterflyChromosome.HUMIDITY_TOLERANCE);
            final IAlleleTolerance humidToleranceInactive = (IAlleleTolerance)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.HUMIDITY_TOLERANCE);
            textLayout.drawLine("  " + Translator.translateToLocal("for.gui.tolerance"), 12);
            guiAlyzer.drawToleranceInfo(humidToleranceActive, 90);
            guiAlyzer.drawToleranceInfo(humidToleranceInactive, 155);
            textLayout.newLine();
            textLayout.newLine();
            final String yes = Translator.translateToLocal("for.yes");
            final String no = Translator.translateToLocal("for.no");
            String nocturnal0;
            String diurnal0;
            if (butterfly.getGenome().getNocturnal()) {
                diurnal0 = (nocturnal0 = yes);
            }
            else {
                nocturnal0 = (butterfly.getGenome().getPrimary().isNocturnal() ? yes : no);
                diurnal0 = (butterfly.getGenome().getPrimary().isNocturnal() ? no : yes);
            }
            String nocturnal2;
            String diurnal2;
            if (((AlleleBoolean)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.NOCTURNAL)).getValue()) {
                diurnal2 = (nocturnal2 = yes);
            }
            else {
                nocturnal2 = (butterfly.getGenome().getSecondary().isNocturnal() ? yes : no);
                diurnal2 = (butterfly.getGenome().getSecondary().isNocturnal() ? no : yes);
            }
            textLayout.drawLine(Translator.translateToLocal("for.gui.diurnal"), 12);
            textLayout.drawLine(diurnal0, 90, guiAlyzer.getColorCoding(false));
            textLayout.drawLine(diurnal2, 155, guiAlyzer.getColorCoding(false));
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.nocturnal"), 12);
            textLayout.drawLine(nocturnal0, 90, guiAlyzer.getColorCoding(false));
            textLayout.drawLine(nocturnal2, 155, guiAlyzer.getColorCoding(false));
            textLayout.newLine();
            String primary = StringUtil.readableBoolean(butterfly.getGenome().getTolerantFlyer(), yes, no);
            String secondary = StringUtil.readableBoolean(((AlleleBoolean)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.TOLERANT_FLYER)).getValue(), yes, no);
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.flyer"), primary, secondary, butterfly, EnumButterflyChromosome.TOLERANT_FLYER);
            textLayout.newLine();
            primary = StringUtil.readableBoolean(butterfly.getGenome().getFireResist(), yes, no);
            secondary = StringUtil.readableBoolean(((AlleleBoolean)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.FIRE_RESIST)).getValue(), yes, no);
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.fireresist"), primary, secondary, butterfly, EnumButterflyChromosome.FIRE_RESIST);
            textLayout.endPage();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage3(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final IButterfly butterfly = ButterflyManager.butterflyRoot.getMember(itemStack);
            if (butterfly == null) {
                return;
            }
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            textLayout.startPage(12, 90, 155);
            textLayout.drawLine(Translator.translateToLocal("for.gui.loot.butterfly") + ":", 12);
            textLayout.newLine();
            int x = 12;
            for (final ItemStack stack : butterfly.getGenome().getPrimary().getButterflyLoot().keySet()) {
                Minecraft.func_71410_x().func_175599_af().func_175042_a(stack, guiAlyzer.getGuiLeft() + x, guiAlyzer.getGuiTop() + textLayout.getLineY());
                x += 18;
                if (x > 148) {
                    x = 12;
                    textLayout.newLine();
                }
            }
            textLayout.newLine();
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.loot.caterpillar") + ":", 12);
            textLayout.newLine();
            x = 12;
            for (final ItemStack stack : butterfly.getGenome().getPrimary().getCaterpillarLoot().keySet()) {
                Minecraft.func_71410_x().func_175599_af().func_175042_a(stack, guiAlyzer.getGuiLeft() + x, guiAlyzer.getGuiTop() + textLayout.getLineY());
                x += 18;
                if (x > 148) {
                    x = 12;
                    textLayout.newLine();
                }
            }
            textLayout.newLine();
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.loot.cocoon") + ":", 12);
            textLayout.newLine();
            x = 12;
            for (final ItemStack stack : butterfly.getGenome().getCocoon().getCocoonLoot().keySet()) {
                Minecraft.func_71410_x().func_175599_af().func_175042_a(stack, guiAlyzer.getGuiLeft() + x, guiAlyzer.getGuiTop() + textLayout.getLineY());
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
        return Config.hints.get((Object)"flutterlyzer");
    }
    
    static {
        INSTANCE = new FlutterlyzerPlugin();
    }
}
