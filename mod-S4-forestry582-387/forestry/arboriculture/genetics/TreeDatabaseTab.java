// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.genetics;

import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.EnumGermlingType;
import java.util.Iterator;
import java.util.List;
import forestry.api.gui.style.ITextStyle;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.api.arboriculture.EnumFruitFamily;
import net.minecraft.util.text.TextFormatting;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import forestry.api.arboriculture.IAlleleFruit;
import java.util.Collection;
import forestry.api.genetics.IFruitFamily;
import java.util.ArrayList;
import forestry.api.gui.GuiConstants;
import java.util.Locale;
import forestry.api.genetics.IChromosomeType;
import forestry.api.arboriculture.EnumTreeChromosome;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.utils.Translator;
import forestry.core.gui.elements.GuiElementFactory;
import net.minecraft.item.ItemStack;
import forestry.api.gui.IDatabaseElement;
import forestry.api.genetics.DatabaseMode;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.ITree;
import forestry.api.genetics.IDatabaseTab;

@SideOnly(Side.CLIENT)
public class TreeDatabaseTab implements IDatabaseTab<ITree>
{
    private final DatabaseMode mode;
    
    TreeDatabaseTab(final DatabaseMode mode) {
        this.mode = mode;
    }
    
    @Override
    public DatabaseMode getMode() {
        return this.mode;
    }
    
    @Override
    public void createElements(final IDatabaseElement container, final ITree tree, final ItemStack itemStack) {
        final IAlleleTreeSpecies primarySpecies = tree.getGenome().getPrimary();
        final IAlleleTreeSpecies species = (this.mode == DatabaseMode.ACTIVE) ? primarySpecies : tree.getGenome().getSecondary();
        final ITextStyle speciesStyle = GuiElementFactory.INSTANCE.getStateStyle(species.isDominant());
        container.label(Translator.translateToLocal("for.gui.database.tab." + ((this.mode == DatabaseMode.ACTIVE) ? "active" : "inactive") + "_species.name"), GuiElementAlignment.TOP_CENTER, GuiElementFactory.DATABASE_TITLE);
        container.addLine(Translator.translateToLocal("for.gui.species"), EnumTreeChromosome.SPECIES);
        container.addLine(Translator.translateToLocal("for.gui.saplings"), EnumTreeChromosome.FERTILITY);
        container.addLine(Translator.translateToLocal("for.gui.maturity"), EnumTreeChromosome.MATURATION);
        container.addLine(Translator.translateToLocal("for.gui.height"), EnumTreeChromosome.HEIGHT);
        container.addLine(Translator.translateToLocal("for.gui.girth"), (girth, active) -> String.format("%sx%s", girth.getValue(), girth.getValue()), (IChromosomeType)EnumTreeChromosome.GIRTH);
        container.addLine(Translator.translateToLocal("for.gui.yield"), EnumTreeChromosome.YIELD);
        container.addLine(Translator.translateToLocal("for.gui.sappiness"), EnumTreeChromosome.SAPPINESS);
        container.addLine(Translator.translateToLocal("for.gui.effect"), EnumTreeChromosome.EFFECT);
        container.addLine(Translator.translateToLocal("for.gui.native"), Translator.translateToLocal("for.gui." + tree.getGenome().getPrimary().getPlantType().toString().toLowerCase(Locale.ENGLISH)), species.isDominant());
        container.label(Translator.translateToLocal("for.gui.supports"), GuiElementAlignment.TOP_CENTER, GuiConstants.UNDERLINED_STYLE);
        final List<IFruitFamily> families = new ArrayList<IFruitFamily>(tree.getGenome().getPrimary().getSuitableFruit());
        for (final IFruitFamily fruitFamily : families) {
            container.label(fruitFamily.getName(), GuiElementAlignment.TOP_CENTER, speciesStyle);
        }
        final IAlleleFruit fruit = (IAlleleFruit)((this.mode == DatabaseMode.ACTIVE) ? tree.getGenome().getActiveAllele(EnumTreeChromosome.FRUITS) : tree.getGenome().getInactiveAllele(EnumTreeChromosome.FRUITS));
        final ITextStyle textStyle = GuiElementFactory.INSTANCE.getStateStyle(tree.getGenome().getActiveAllele(EnumTreeChromosome.FRUITS).isDominant());
        container.label(Translator.translateToLocal("for.gui.fruits"), GuiElementAlignment.TOP_CENTER, GuiConstants.UNDERLINED_STYLE);
        String strike = "";
        if (!species.getSuitableFruit().contains(fruit.getProvider().getFamily()) && fruit != AlleleFruits.fruitNone) {
            strike = TextFormatting.STRIKETHROUGH.toString();
        }
        container.label(strike + fruit.getProvider().getDescription(), GuiElementAlignment.TOP_CENTER, textStyle);
        final IFruitFamily family = fruit.getProvider().getFamily();
        if (family != null && !family.getUID().equals(EnumFruitFamily.NONE.getUID())) {
            container.label(Translator.translateToLocal("for.gui.family"), GuiElementAlignment.TOP_CENTER, GuiConstants.UNDERLINED_STYLE);
            container.label(family.getName(), GuiElementAlignment.TOP_CENTER, textStyle);
        }
    }
    
    @Override
    public ItemStack getIconStack() {
        return TreeDefinition.Cherry.getMemberStack((this.mode == DatabaseMode.ACTIVE) ? EnumGermlingType.SAPLING : EnumGermlingType.POLLEN);
    }
}
