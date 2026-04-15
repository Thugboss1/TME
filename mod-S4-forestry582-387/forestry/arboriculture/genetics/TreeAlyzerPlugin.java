// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.core.config.Config;
import forestry.core.gui.widgets.WidgetManager;
import net.minecraft.client.Minecraft;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.ItemStackWidget;
import forestry.api.genetics.IAllele;
import java.util.List;
import forestry.api.arboriculture.EnumFruitFamily;
import forestry.api.arboriculture.IAlleleFruit;
import net.minecraft.util.text.TextFormatting;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import java.util.Collection;
import forestry.api.genetics.IFruitFamily;
import java.util.ArrayList;
import java.util.Locale;
import forestry.core.genetics.alleles.AlleleBoolean;
import forestry.core.utils.StringUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.TextLayoutHelper;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.ITree;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.core.utils.Translator;
import forestry.api.arboriculture.TreeManager;
import forestry.core.gui.GuiAlyzer;
import net.minecraft.client.gui.GuiScreen;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import java.util.Iterator;
import forestry.arboriculture.ModuleArboriculture;
import net.minecraft.util.NonNullList;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import forestry.api.genetics.IAlyzerPlugin;

public class TreeAlyzerPlugin implements IAlyzerPlugin
{
    public static final TreeAlyzerPlugin INSTANCE;
    protected final Map<String, ItemStack> iconStacks;
    
    private TreeAlyzerPlugin() {
        this.iconStacks = new HashMap<String, ItemStack>();
        final NonNullList<ItemStack> treeList = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        ModuleArboriculture.getItems().sapling.addCreativeItems(treeList, false);
        for (final ItemStack treeStack : treeList) {
            final IAlleleTreeSpecies species = TreeGenome.getSpecies(treeStack);
            this.iconStacks.put(species.getUID(), treeStack);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage1(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final ITree tree = TreeManager.treeRoot.getMember(itemStack);
            if (tree == null) {
                return;
            }
            final EnumGermlingType type = TreeManager.treeRoot.getType(itemStack);
            if (type == null) {
                return;
            }
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            textLayout.startPage(12, 90, 155);
            textLayout.drawLine(Translator.translateToLocal("for.gui.active"), 90);
            textLayout.drawLine(Translator.translateToLocal("for.gui.inactive"), 155);
            textLayout.newLine();
            textLayout.newLine();
            final String customPrimaryTreeKey = "trees.custom.treealyzer." + type.getName() + "." + tree.getGenome().getPrimary().getUnlocalizedName().replace("trees.species.", "");
            final String customSecondaryTreeKey = "trees.custom.treealyzer." + type.getName() + "." + tree.getGenome().getSecondary().getUnlocalizedName().replace("trees.species.", "");
            guiAlyzer.drawSpeciesRow(Translator.translateToLocal("for.gui.species"), tree, EnumTreeChromosome.SPECIES, GuiAlyzer.checkCustomName(customPrimaryTreeKey), GuiAlyzer.checkCustomName(customSecondaryTreeKey));
            textLayout.newLine();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.saplings"), tree, EnumTreeChromosome.FERTILITY);
            textLayout.newLineCompressed();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.maturity"), tree, EnumTreeChromosome.MATURATION);
            textLayout.newLineCompressed();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.height"), tree, EnumTreeChromosome.HEIGHT);
            textLayout.newLineCompressed();
            final IAlleleInteger activeGirth = (IAlleleInteger)tree.getGenome().getActiveAllele(EnumTreeChromosome.GIRTH);
            final IAlleleInteger inactiveGirth = (IAlleleInteger)tree.getGenome().getInactiveAllele(EnumTreeChromosome.GIRTH);
            textLayout.drawLine(Translator.translateToLocal("for.gui.girth"), 12);
            guiAlyzer.drawLine(String.format("%sx%s", activeGirth.getValue(), activeGirth.getValue()), 90, tree, EnumTreeChromosome.GIRTH, false);
            guiAlyzer.drawLine(String.format("%sx%s", inactiveGirth.getValue(), inactiveGirth.getValue()), 155, tree, EnumTreeChromosome.GIRTH, true);
            textLayout.newLineCompressed();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.yield"), tree, EnumTreeChromosome.YIELD);
            textLayout.newLineCompressed();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.sappiness"), tree, EnumTreeChromosome.SAPPINESS);
            textLayout.newLineCompressed();
            guiAlyzer.drawChromosomeRow(Translator.translateToLocal("for.gui.effect"), tree, EnumTreeChromosome.EFFECT);
            textLayout.endPage();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage2(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final ITree tree = TreeManager.treeRoot.getMember(itemStack);
            if (tree == null) {
                return;
            }
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            textLayout.startPage(12, 90, 155);
            final int speciesDominance0 = guiAlyzer.getColorCoding(tree.getGenome().getPrimary().isDominant());
            final int speciesDominance2 = guiAlyzer.getColorCoding(tree.getGenome().getSecondary().isDominant());
            textLayout.drawLine(Translator.translateToLocal("for.gui.active"), 90);
            textLayout.drawLine(Translator.translateToLocal("for.gui.inactive"), 155);
            textLayout.newLine();
            textLayout.newLine();
            final String yes = Translator.translateToLocal("for.yes");
            final String no = Translator.translateToLocal("for.no");
            final String fireproofActive = StringUtil.readableBoolean(tree.getGenome().getFireproof(), yes, no);
            final String fireproofInactive = StringUtil.readableBoolean(((AlleleBoolean)tree.getGenome().getInactiveAllele(EnumTreeChromosome.FIREPROOF)).getValue(), yes, no);
            guiAlyzer.drawRow(Translator.translateToLocal("for.gui.fireproof"), fireproofActive, fireproofInactive, tree, EnumTreeChromosome.FIREPROOF);
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.native"), 12);
            textLayout.drawLine(Translator.translateToLocal("for.gui." + tree.getGenome().getPrimary().getPlantType().toString().toLowerCase(Locale.ENGLISH)), 90, speciesDominance0);
            textLayout.drawLine(Translator.translateToLocal("for.gui." + tree.getGenome().getSecondary().getPlantType().toString().toLowerCase(Locale.ENGLISH)), 155, speciesDominance2);
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.supports"), 12);
            final List<IFruitFamily> families0 = new ArrayList<IFruitFamily>(tree.getGenome().getPrimary().getSuitableFruit());
            final List<IFruitFamily> families2 = new ArrayList<IFruitFamily>(tree.getGenome().getSecondary().getSuitableFruit());
            for (int max = Math.max(families0.size(), families2.size()), i = 0; i < max; ++i) {
                if (i > 0) {
                    textLayout.newLineCompressed();
                }
                if (families0.size() > i) {
                    textLayout.drawLine(families0.get(i).getName(), 90, speciesDominance0);
                }
                if (families2.size() > i) {
                    textLayout.drawLine(families2.get(i).getName(), 155, speciesDominance2);
                }
            }
            textLayout.newLine();
            final int fruitDominance0 = guiAlyzer.getColorCoding(tree.getGenome().getActiveAllele(EnumTreeChromosome.FRUITS).isDominant());
            final int fruitDominance2 = guiAlyzer.getColorCoding(tree.getGenome().getInactiveAllele(EnumTreeChromosome.FRUITS).isDominant());
            textLayout.drawLine(Translator.translateToLocal("for.gui.fruits"), 12);
            String strike = "";
            final IAllele fruit0 = tree.getGenome().getActiveAllele(EnumTreeChromosome.FRUITS);
            if (!tree.canBearFruit() && fruit0 != AlleleFruits.fruitNone) {
                strike = TextFormatting.STRIKETHROUGH.toString();
            }
            textLayout.drawLine(strike + tree.getGenome().getFruitProvider().getDescription(), 90, fruitDominance0);
            strike = "";
            final IAlleleFruit fruit2 = (IAlleleFruit)tree.getGenome().getInactiveAllele(EnumTreeChromosome.FRUITS);
            if (!tree.getGenome().getSecondary().getSuitableFruit().contains(fruit2.getProvider().getFamily()) && fruit2 != AlleleFruits.fruitNone) {
                strike = TextFormatting.STRIKETHROUGH.toString();
            }
            textLayout.drawLine(strike + fruit2.getProvider().getDescription(), 155, fruitDominance2);
            textLayout.newLine();
            textLayout.drawLine(Translator.translateToLocal("for.gui.family"), 12);
            final IFruitFamily primary = tree.getGenome().getFruitProvider().getFamily();
            final IFruitFamily secondary = ((IAlleleFruit)tree.getGenome().getInactiveAllele(EnumTreeChromosome.FRUITS)).getProvider().getFamily();
            if (primary != null && !primary.getUID().equals(EnumFruitFamily.NONE.getUID())) {
                textLayout.drawLine(primary.getName(), 90, fruitDominance0);
            }
            if (secondary != null && !secondary.getUID().equals(EnumFruitFamily.NONE.getUID())) {
                textLayout.drawLine(secondary.getName(), 155, fruitDominance2);
            }
            textLayout.endPage();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawAnalyticsPage3(final GuiScreen gui, final ItemStack itemStack) {
        if (gui instanceof GuiAlyzer) {
            final GuiAlyzer guiAlyzer = (GuiAlyzer)gui;
            final ITree tree = TreeManager.treeRoot.getMember(itemStack);
            if (tree == null) {
                return;
            }
            final TextLayoutHelper textLayout = guiAlyzer.getTextLayout();
            final WidgetManager widgetManager = guiAlyzer.getWidgetManager();
            textLayout.startPage(12, 90, 155);
            textLayout.drawLine(Translator.translateToLocal("for.gui.beealyzer.produce") + ":", 12);
            textLayout.newLine();
            int x = 12;
            for (final ItemStack stack : tree.getProducts().keySet()) {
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
            for (final ItemStack stack : tree.getSpecialties().keySet()) {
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
        return Config.hints.get((Object)"treealyzer");
    }
    
    static {
        INSTANCE = new TreeAlyzerPlugin();
    }
}
