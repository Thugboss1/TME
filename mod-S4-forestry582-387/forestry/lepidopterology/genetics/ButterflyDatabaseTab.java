// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.genetics;

import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IIndividual;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.genetics.IAlleleSpecies;
import java.util.function.Function;
import forestry.api.lepidopterology.IAlleleButterflySpecies;
import forestry.core.utils.StringUtil;
import forestry.core.genetics.alleles.AlleleBoolean;
import forestry.api.genetics.AlleleManager;
import forestry.core.genetics.GenericRatings;
import forestry.api.genetics.IChromosomeType;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.core.gui.elements.GuiElementFactory;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.utils.Translator;
import net.minecraft.item.ItemStack;
import forestry.api.gui.IDatabaseElement;
import forestry.api.genetics.DatabaseMode;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.lepidopterology.IButterfly;
import forestry.api.genetics.IDatabaseTab;

@SideOnly(Side.CLIENT)
public class ButterflyDatabaseTab implements IDatabaseTab<IButterfly>
{
    private final DatabaseMode mode;
    
    ButterflyDatabaseTab(final DatabaseMode mode) {
        this.mode = mode;
    }
    
    @Override
    public DatabaseMode getMode() {
        return this.mode;
    }
    
    @Override
    public void createElements(final IDatabaseElement database, final IButterfly butterfly, final ItemStack itemStack) {
        final IAlleleButterflySpecies primarySpecies = butterfly.getGenome().getPrimary();
        final IAlleleButterflySpecies secondarySpecies = butterfly.getGenome().getSecondary();
        database.label(Translator.translateToLocal("for.gui.database.tab." + ((this.mode == DatabaseMode.ACTIVE) ? "active" : "inactive") + "_species.name"), GuiElementAlignment.TOP_CENTER, GuiElementFactory.DATABASE_TITLE);
        database.addLine(Translator.translateToLocal("for.gui.species"), EnumButterflyChromosome.SPECIES);
        database.addLine(Translator.translateToLocal("for.gui.size"), EnumButterflyChromosome.SIZE);
        database.addLine(Translator.translateToLocal("for.gui.lifespan"), EnumButterflyChromosome.LIFESPAN);
        database.addLine(Translator.translateToLocal("for.gui.speed"), EnumButterflyChromosome.SPEED);
        database.addLine(Translator.translateToLocal("for.gui.metabolism"), (allele, a) -> GenericRatings.rateMetabolism(allele.getValue()), (IChromosomeType)EnumButterflyChromosome.METABOLISM);
        database.addFertilityLine(Translator.translateToLocal("for.gui.fertility"), EnumButterflyChromosome.FERTILITY, 8);
        database.addLine(Translator.translateToLocal("for.gui.flowers"), EnumButterflyChromosome.FLOWER_PROVIDER);
        database.addLine(Translator.translateToLocal("for.gui.effect"), EnumButterflyChromosome.EFFECT);
        final Function<Boolean, String> toleranceText = (Function<Boolean, String>)(a -> {
            final IAlleleSpecies species = a ? primarySpecies : secondarySpecies;
            return AlleleManager.climateHelper.toDisplay(species.getTemperature());
        });
        database.addLine(Translator.translateToLocal("for.gui.climate"), toleranceText, EnumButterflyChromosome.TEMPERATURE_TOLERANCE);
        database.addToleranceLine(EnumButterflyChromosome.TEMPERATURE_TOLERANCE);
        database.addLine(Translator.translateToLocal("for.gui.humidity"), toleranceText, EnumButterflyChromosome.HUMIDITY_TOLERANCE);
        database.addToleranceLine(EnumButterflyChromosome.HUMIDITY_TOLERANCE);
        final String yes = Translator.translateToLocal("for.yes");
        final String no = Translator.translateToLocal("for.no");
        String nocturnalFirst;
        String diurnalFirst;
        if (butterfly.getGenome().getNocturnal()) {
            diurnalFirst = (nocturnalFirst = yes);
        }
        else {
            nocturnalFirst = (butterfly.getGenome().getPrimary().isNocturnal() ? yes : no);
            diurnalFirst = (butterfly.getGenome().getPrimary().isNocturnal() ? no : yes);
        }
        if (((AlleleBoolean)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.NOCTURNAL)).getValue()) {
            final String nocturnalSecond;
            final String diurnalSecond = nocturnalSecond = yes;
        }
        else {
            final String nocturnalSecond = butterfly.getGenome().getSecondary().isNocturnal() ? yes : no;
            final String diurnalSecond = butterfly.getGenome().getSecondary().isNocturnal() ? no : yes;
        }
        String diurnalSecond;
        database.addLine(Translator.translateToLocal("for.gui.diurnal"), a -> a ? diurnalFirst : diurnalSecond, false);
        String nocturnalSecond;
        database.addLine(Translator.translateToLocal("for.gui.nocturnal"), a -> a ? nocturnalFirst : nocturnalSecond, false);
        final Function<Boolean, String> flyer = (Function<Boolean, String>)(active -> StringUtil.readableBoolean(((boolean)active) ? butterfly.getGenome().getTolerantFlyer() : ((AlleleBoolean)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.TOLERANT_FLYER)).getValue(), yes, no));
        database.addLine(Translator.translateToLocal("for.gui.flyer"), flyer, EnumButterflyChromosome.TOLERANT_FLYER);
        final Function<Boolean, String> fireresist = (Function<Boolean, String>)(active -> StringUtil.readableBoolean(((boolean)active) ? butterfly.getGenome().getFireResist() : ((AlleleBoolean)butterfly.getGenome().getInactiveAllele(EnumButterflyChromosome.FIRE_RESIST)).getValue(), yes, no));
        database.addLine(Translator.translateToLocal("for.gui.fireresist"), fireresist, EnumButterflyChromosome.FIRE_RESIST);
    }
    
    @Override
    public ItemStack getIconStack() {
        return ButterflyDefinition.BlueWing.getMemberStack((this.mode == DatabaseMode.ACTIVE) ? EnumFlutterType.BUTTERFLY : EnumFlutterType.CATERPILLAR);
    }
}
