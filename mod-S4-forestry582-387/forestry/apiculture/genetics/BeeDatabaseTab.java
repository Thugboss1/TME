// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import forestry.api.gui.style.TextStyleBuilder;
import forestry.core.render.ColourProperties;
import forestry.api.genetics.IIndividual;
import java.util.function.Function;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.apiculture.EnumBeeType;
import forestry.core.utils.StringUtil;
import forestry.api.lepidopterology.EnumButterflyChromosome;
import forestry.core.genetics.alleles.AlleleBoolean;
import forestry.api.genetics.AlleleManager;
import forestry.api.genetics.IChromosomeType;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.core.gui.elements.GuiElementFactory;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.utils.Translator;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.ItemStack;
import forestry.api.gui.IDatabaseElement;
import forestry.api.genetics.DatabaseMode;
import forestry.api.gui.style.ITextStyle;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.IDatabaseTab;

@SideOnly(Side.CLIENT)
public class BeeDatabaseTab implements IDatabaseTab<IBee>
{
    private static final ITextStyle BINOMIAL;
    private final DatabaseMode mode;
    
    BeeDatabaseTab(final DatabaseMode mode) {
        this.mode = mode;
    }
    
    @Override
    public DatabaseMode getMode() {
        return this.mode;
    }
    
    @Override
    public void createElements(final IDatabaseElement container, final IBee bee, final ItemStack itemStack) {
        final EnumBeeType type = BeeManager.beeRoot.getType(itemStack);
        if (type == null) {
            return;
        }
        final IAlleleSpecies primarySpecies = bee.getGenome().getPrimary();
        final IAlleleSpecies secondarySpecies = bee.getGenome().getSecondary();
        container.label(Translator.translateToLocal("for.gui.database.tab." + ((this.mode == DatabaseMode.ACTIVE) ? "active" : "inactive") + "_species.name"), GuiElementAlignment.TOP_CENTER, GuiElementFactory.DATABASE_TITLE);
        container.addLine(Translator.translateToLocal("for.gui.species"), EnumBeeChromosome.SPECIES);
        final Function<Boolean, String> toleranceText = (Function<Boolean, String>)(a -> {
            final IAlleleSpecies species = a ? primarySpecies : secondarySpecies;
            return AlleleManager.climateHelper.toDisplay(species.getTemperature());
        });
        container.addLine(Translator.translateToLocal("for.gui.climate"), toleranceText, EnumBeeChromosome.TEMPERATURE_TOLERANCE);
        container.addToleranceLine(EnumBeeChromosome.TEMPERATURE_TOLERANCE);
        container.addLine(Translator.translateToLocal("for.gui.humidity"), toleranceText, EnumBeeChromosome.HUMIDITY_TOLERANCE);
        container.addToleranceLine(EnumBeeChromosome.HUMIDITY_TOLERANCE);
        container.addLine(Translator.translateToLocal("for.gui.lifespan"), EnumBeeChromosome.LIFESPAN);
        container.addLine(Translator.translateToLocal("for.gui.speed"), EnumBeeChromosome.SPEED);
        container.addLine(Translator.translateToLocal("for.gui.pollination"), EnumBeeChromosome.FLOWERING);
        container.addLine(Translator.translateToLocal("for.gui.flowers"), EnumBeeChromosome.FLOWER_PROVIDER);
        container.addFertilityLine(Translator.translateToLocal("for.gui.fertility"), EnumBeeChromosome.FERTILITY, 0);
        container.addLine(Translator.translateToLocal("for.gui.area"), EnumBeeChromosome.TERRITORY);
        container.addLine(Translator.translateToLocal("for.gui.effect"), EnumBeeChromosome.EFFECT);
        final String yes = Translator.translateToLocal("for.yes");
        final String no = Translator.translateToLocal("for.no");
        String nocturnal;
        String diurnal;
        if (this.mode == DatabaseMode.ACTIVE) {
            if (bee.getGenome().getNeverSleeps()) {
                diurnal = (nocturnal = yes);
            }
            else {
                nocturnal = (bee.getGenome().getPrimary().isNocturnal() ? yes : no);
                diurnal = (bee.getGenome().getPrimary().isNocturnal() ? no : yes);
            }
        }
        else if (((AlleleBoolean)bee.getGenome().getInactiveAllele(EnumButterflyChromosome.NOCTURNAL)).getValue()) {
            diurnal = (nocturnal = yes);
        }
        else {
            nocturnal = (bee.getGenome().getSecondary().isNocturnal() ? yes : no);
            diurnal = (bee.getGenome().getSecondary().isNocturnal() ? no : yes);
        }
        container.addLine(Translator.translateToLocal("for.gui.diurnal"), diurnal, false);
        container.addLine(Translator.translateToLocal("for.gui.nocturnal"), nocturnal, false);
        final Function<Boolean, String> flyer = (Function<Boolean, String>)(active -> StringUtil.readableBoolean(((boolean)active) ? bee.getGenome().getToleratesRain() : ((AlleleBoolean)bee.getGenome().getInactiveAllele(EnumBeeChromosome.TOLERATES_RAIN)).getValue(), yes, no));
        container.addLine(Translator.translateToLocal("for.gui.flyer"), flyer, EnumBeeChromosome.TOLERATES_RAIN);
        final Function<Boolean, String> cave = (Function<Boolean, String>)(active -> StringUtil.readableBoolean(((boolean)active) ? bee.getGenome().getCaveDwelling() : ((AlleleBoolean)bee.getGenome().getInactiveAllele(EnumBeeChromosome.CAVE_DWELLING)).getValue(), yes, no));
        container.addLine(Translator.translateToLocal("for.gui.cave"), cave, EnumBeeChromosome.CAVE_DWELLING);
        if (type == EnumBeeType.PRINCESS || type == EnumBeeType.QUEEN) {
            String displayTextKey = "for.bees.stock.pristine";
            if (!bee.isNatural()) {
                displayTextKey = "for.bees.stock.ignoble";
            }
            final String displayText = Translator.translateToLocal(displayTextKey);
            container.label(displayText, GuiElementAlignment.TOP_CENTER, BeeDatabaseTab.BINOMIAL);
        }
    }
    
    @Override
    public ItemStack getIconStack() {
        return BeeDefinition.MEADOWS.getMemberStack((this.mode == DatabaseMode.ACTIVE) ? EnumBeeType.PRINCESS : EnumBeeType.DRONE);
    }
    
    static {
        BINOMIAL = new TextStyleBuilder().color(() -> ColourProperties.INSTANCE.get("gui.beealyzer.binomial")).build();
    }
}
