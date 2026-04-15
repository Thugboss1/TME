// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.api.genetics.IAlyzerPlugin;
import java.util.Collections;
import java.util.List;
import forestry.api.core.IErrorSource;
import forestry.core.gui.widgets.WidgetManager;
import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.IAlleleTolerance;
import net.minecraft.client.renderer.GlStateManager;
import forestry.core.genetics.mutations.EnumMutateChance;
import forestry.api.apiculture.EnumBeeChromosome;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.ItemStackWidget;
import java.util.Iterator;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IGenome;
import forestry.api.genetics.IMutation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import org.apache.commons.lang3.StringUtils;
import forestry.api.genetics.IClassification;
import java.util.Stack;
import java.util.Locale;
import forestry.api.genetics.ISpeciesRoot;
import net.minecraft.client.gui.GuiScreen;
import forestry.api.genetics.AlleleManager;
import forestry.core.utils.Translator;
import java.util.Map;
import forestry.api.genetics.IAlleleSpecies;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IChromosomeType;
import forestry.api.genetics.IIndividual;
import forestry.core.render.ColourProperties;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.ItemInventoryAlyzer;

public class GuiAlyzer extends GuiForestry<ContainerAlyzer>
{
    public static final int COLUMN_0 = 12;
    public static final int COLUMN_1 = 90;
    public static final int COLUMN_2 = 155;
    private final ItemInventoryAlyzer itemInventory;
    
    public GuiAlyzer(final EntityPlayer player, final ItemInventoryAlyzer itemInventory) {
        super("textures/gui/portablealyzer.png", new ContainerAlyzer(itemInventory, player));
        this.itemInventory = itemInventory;
        this.field_146999_f = 246;
        this.field_147000_g = 238;
    }
    
    public final int getColorCoding(final boolean dominant) {
        if (dominant) {
            return ColourProperties.INSTANCE.get("gui.beealyzer.dominant");
        }
        return ColourProperties.INSTANCE.get("gui.beealyzer.recessive");
    }
    
    public final void drawLine(final String text, final int x, final IIndividual individual, final IChromosomeType chromosome, final boolean inactive) {
        if (!inactive) {
            this.textLayout.drawLine(text, x, this.getColorCoding(individual.getGenome().getActiveAllele(chromosome).isDominant()));
        }
        else {
            this.textLayout.drawLine(text, x, this.getColorCoding(individual.getGenome().getInactiveAllele(chromosome).isDominant()));
        }
    }
    
    public final void drawSplitLine(final String text, final int x, final int maxWidth, final IIndividual individual, final IChromosomeType chromosome, final boolean inactive) {
        if (!inactive) {
            this.textLayout.drawSplitLine(text, x, maxWidth, this.getColorCoding(individual.getGenome().getActiveAllele(chromosome).isDominant()));
        }
        else {
            this.textLayout.drawSplitLine(text, x, maxWidth, this.getColorCoding(individual.getGenome().getInactiveAllele(chromosome).isDominant()));
        }
    }
    
    public final void drawRow(final String text0, final String text1, final String text2, final IIndividual individual, final IChromosomeType chromosome) {
        this.textLayout.drawRow(text0, text1, text2, ColourProperties.INSTANCE.get("gui.screen"), this.getColorCoding(individual.getGenome().getActiveAllele(chromosome).isDominant()), this.getColorCoding(individual.getGenome().getInactiveAllele(chromosome).isDominant()));
    }
    
    public final void drawChromosomeRow(final String chromosomeName, final IIndividual individual, final IChromosomeType chromosome) {
        final IAllele active = individual.getGenome().getActiveAllele(chromosome);
        final IAllele inactive = individual.getGenome().getInactiveAllele(chromosome);
        this.textLayout.drawRow(chromosomeName, active.getAlleleName(), inactive.getAlleleName(), ColourProperties.INSTANCE.get("gui.screen"), this.getColorCoding(active.isDominant()), this.getColorCoding(inactive.isDominant()));
    }
    
    public final void drawSpeciesRow(final String text0, final IIndividual individual, final IChromosomeType chromosome, @Nullable final String customPrimaryName, @Nullable final String customSecondaryName) {
        final IAlleleSpecies primary = individual.getGenome().getPrimary();
        final IAlleleSpecies secondary = individual.getGenome().getSecondary();
        this.textLayout.drawLine(text0, this.textLayout.column0);
        final int columnwidth = this.textLayout.column2 - this.textLayout.column1 - 2;
        final Map<String, ItemStack> iconStacks = chromosome.getSpeciesRoot().getAlyzerPlugin().getIconStacks();
        GuiUtil.drawItemStack(this, iconStacks.get(primary.getUID()), this.field_147003_i + this.textLayout.column1 + columnwidth - 20, this.field_147009_r + 10);
        GuiUtil.drawItemStack(this, iconStacks.get(secondary.getUID()), this.field_147003_i + this.textLayout.column2 + columnwidth - 20, this.field_147009_r + 10);
        final String primaryName = (customPrimaryName == null) ? primary.getAlleleName() : customPrimaryName;
        final String secondaryName = (customSecondaryName == null) ? secondary.getAlleleName() : customSecondaryName;
        this.drawSplitLine(primaryName, this.textLayout.column1, columnwidth, individual, chromosome, false);
        this.drawSplitLine(secondaryName, this.textLayout.column2, columnwidth, individual, chromosome, true);
        this.textLayout.newLine();
    }
    
    @Nullable
    public static String checkCustomName(final String key) {
        if (Translator.canTranslateToLocal(key)) {
            return Translator.translateToLocal(key);
        }
        return null;
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        this.widgetManager.clear();
        final int specimenSlot = this.getSpecimenSlot();
        if (specimenSlot < 2) {
            this.drawAnalyticsOverview();
            return;
        }
        final ItemStack stackInSlot = this.itemInventory.func_70301_a(specimenSlot);
        final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(stackInSlot);
        if (speciesRoot == null) {
            return;
        }
        switch (specimenSlot) {
            case 2: {
                speciesRoot.getAlyzerPlugin().drawAnalyticsPage1((GuiScreen)this, stackInSlot);
                break;
            }
            case 3: {
                speciesRoot.getAlyzerPlugin().drawAnalyticsPage2((GuiScreen)this, stackInSlot);
                break;
            }
            case 4: {
                speciesRoot.getAlyzerPlugin().drawAnalyticsPage3((GuiScreen)this, stackInSlot);
                break;
            }
            case 5: {
                final IIndividual individual = speciesRoot.getMember(stackInSlot);
                this.drawAnalyticsPageMutations(individual);
                break;
            }
            case 6: {
                final IIndividual individual = speciesRoot.getMember(stackInSlot);
                this.drawAnalyticsPageClassification(individual);
                break;
            }
            default: {
                this.drawAnalyticsOverview();
                break;
            }
        }
    }
    
    private int getSpecimenSlot() {
        for (int k = 1; k <= 6; ++k) {
            final ItemStack stackInSlot = this.itemInventory.func_70301_a(k);
            if (!stackInSlot.func_190926_b()) {
                final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(stackInSlot);
                if (speciesRoot != null) {
                    final IIndividual individual = speciesRoot.getMember(stackInSlot);
                    if (individual.isAnalyzed()) {
                        return k;
                    }
                }
            }
        }
        return -1;
    }
    
    public void drawAnalyticsOverview() {
        this.textLayout.startPage();
        this.textLayout.newLine();
        final String title = Translator.translateToLocal("for.gui.portablealyzer").toUpperCase(Locale.ENGLISH);
        this.textLayout.drawCenteredLine(title, 8, 208, ColourProperties.INSTANCE.get("gui.screen"));
        this.textLayout.newLine();
        this.field_146289_q.func_78279_b(Translator.translateToLocal("for.gui.portablealyzer.help"), this.field_147003_i + 12 + 4, this.field_147009_r + 42, 200, ColourProperties.INSTANCE.get("gui.screen"));
        this.textLayout.newLine();
        this.textLayout.newLine();
        this.textLayout.newLine();
        this.textLayout.newLine();
        this.textLayout.drawLine(Translator.translateToLocal("for.gui.alyzer.overview") + ":", 16);
        this.textLayout.newLine();
        this.textLayout.drawLine("I  : " + Translator.translateToLocal("for.gui.general"), 16);
        this.textLayout.newLine();
        this.textLayout.drawLine("II : " + Translator.translateToLocal("for.gui.environment"), 16);
        this.textLayout.newLine();
        this.textLayout.drawLine("III: " + Translator.translateToLocal("for.gui.produce"), 16);
        this.textLayout.newLine();
        this.textLayout.drawLine("IV : " + Translator.translateToLocal("for.gui.evolution"), 16);
        this.textLayout.endPage();
    }
    
    public final void drawAnalyticsPageClassification(final IIndividual individual) {
        this.textLayout.startPage();
        this.textLayout.drawLine(Translator.translateToLocal("for.gui.alyzer.classification") + ":", 12);
        this.textLayout.newLine();
        final Stack<IClassification> hierarchy = new Stack<IClassification>();
        for (IClassification classification = individual.getGenome().getPrimary().getBranch(); classification != null; classification = classification.getParent()) {
            if (!classification.getScientific().isEmpty()) {
                hierarchy.push(classification);
            }
        }
        final boolean overcrowded = hierarchy.size() > 5;
        int x = 12;
        IClassification group = null;
        while (!hierarchy.isEmpty()) {
            group = hierarchy.pop();
            if (overcrowded && group.getLevel().isDroppable()) {
                continue;
            }
            this.textLayout.drawLine(group.getScientific(), x, group.getLevel().getColour());
            this.textLayout.drawLine(group.getLevel().name(), 170, group.getLevel().getColour());
            this.textLayout.newLineCompressed();
            x += 12;
        }
        String binomial = individual.getGenome().getPrimary().getBinomial();
        if (group != null && group.getLevel() == IClassification.EnumClassLevel.GENUS) {
            binomial = group.getScientific().substring(0, 1) + ". " + binomial.toLowerCase(Locale.ENGLISH);
        }
        this.textLayout.drawLine(binomial, x, 15445637);
        this.textLayout.drawLine("SPECIES", 170, 15445637);
        this.textLayout.newLine();
        this.textLayout.drawLine(Translator.translateToLocal("for.gui.alyzer.authority") + ": " + individual.getGenome().getPrimary().getAuthority(), 12);
        if (AlleleManager.alleleRegistry.isBlacklisted(individual.getIdent())) {
            final String extinct = ">> " + Translator.translateToLocal("for.gui.alyzer.extinct").toUpperCase(Locale.ENGLISH) + " <<";
            this.field_146289_q.func_175063_a(extinct, (float)(this.field_147003_i + 200 - this.field_146289_q.func_78256_a(extinct)), (float)(this.field_147009_r + this.textLayout.getLineY()), ColourProperties.INSTANCE.get("gui.beealyzer.dominant"));
        }
        this.textLayout.newLine();
        final String description = individual.getGenome().getPrimary().getDescription();
        if (StringUtils.isBlank((CharSequence)description) || description.startsWith("for.description.")) {
            this.textLayout.drawSplitLine(Translator.translateToLocal("for.gui.alyzer.nodescription"), 12, 200, 6710886);
        }
        else {
            final String[] tokens = description.split("\\|");
            this.textLayout.drawSplitLine(tokens[0], 12, 200, 6710886);
            if (tokens.length > 1) {
                final String signature = "- " + tokens[1];
                this.field_146289_q.func_175063_a(signature, (float)(this.field_147003_i + 210 - this.field_146289_q.func_78256_a(signature)), (float)(this.field_147009_r + 145 - 14), 10079282);
            }
        }
        this.textLayout.endPage();
    }
    
    public void drawAnalyticsPageMutations(final IIndividual individual) {
        this.textLayout.startPage(12, 90, 155);
        this.textLayout.drawLine(Translator.translateToLocal("for.gui.beealyzer.mutations") + ":", 12);
        this.textLayout.newLine();
        RenderHelper.func_74520_c();
        final IGenome genome = individual.getGenome();
        final ISpeciesRoot speciesRoot = genome.getSpeciesRoot();
        final IAlleleSpecies species = genome.getPrimary();
        final int columnWidth = 50;
        int x = 0;
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final IBreedingTracker breedingTracker = speciesRoot.getBreedingTracker(player.field_70170_p, player.func_146103_bH());
        for (final IMutation mutation : speciesRoot.getCombinations(species)) {
            if (breedingTracker.isDiscovered(mutation)) {
                this.drawMutationInfo(mutation, species, 12 + x, breedingTracker);
            }
            else {
                if (mutation.isSecret()) {
                    continue;
                }
                this.drawUnknownMutation(mutation, 12 + x, breedingTracker);
            }
            x += columnWidth;
            if (x >= columnWidth * 4) {
                x = 0;
                this.textLayout.newLine(16);
            }
        }
        this.textLayout.endPage();
    }
    
    public void drawMutationInfo(final IMutation combination, final IAllele species, final int x, final IBreedingTracker breedingTracker) {
        final Map<String, ItemStack> iconStacks = combination.getRoot().getAlyzerPlugin().getIconStacks();
        final ItemStack partnerBee = iconStacks.get(combination.getPartner(species).getUID());
        this.widgetManager.add(new ItemStackWidget(this.widgetManager, x, this.textLayout.getLineY(), partnerBee));
        this.drawProbabilityArrow(combination, this.field_147003_i + x + 18, this.field_147009_r + this.textLayout.getLineY() + 4, breedingTracker);
        final IAllele result = combination.getTemplate()[EnumBeeChromosome.SPECIES.ordinal()];
        final ItemStack resultBee = iconStacks.get(result.getUID());
        this.widgetManager.add(new ItemStackWidget(this.widgetManager, x + 33, this.textLayout.getLineY(), resultBee));
    }
    
    private void drawUnknownMutation(final IMutation combination, final int x, final IBreedingTracker breedingTracker) {
        this.drawQuestionMark(this.field_147003_i + x, this.field_147009_r + this.textLayout.getLineY());
        this.drawProbabilityArrow(combination, this.field_147003_i + x + 18, this.field_147009_r + this.textLayout.getLineY() + 4, breedingTracker);
        this.drawQuestionMark(this.field_147003_i + x + 32, this.field_147009_r + this.textLayout.getLineY());
    }
    
    private void drawQuestionMark(final int x, final int y) {
        this.bindTexture(this.textureFile);
        this.func_73729_b(x, y, 78, 240, 16, 16);
    }
    
    private void drawProbabilityArrow(final IMutation combination, final int x, final int y, final IBreedingTracker breedingTracker) {
        final float chance = combination.getBaseChance();
        final int line = 247;
        int column = 100;
        switch (EnumMutateChance.rateChance(chance)) {
            case HIGHEST: {
                column = 100;
                break;
            }
            case HIGHER: {
                column = 115;
                break;
            }
            case HIGH: {
                column = 130;
                break;
            }
            case NORMAL: {
                column = 145;
                break;
            }
            case LOW: {
                column = 160;
                break;
            }
            case LOWEST: {
                column = 175;
                break;
            }
        }
        this.bindTexture(this.textureFile);
        this.func_73729_b(x, y, column, line, 15, 9);
        final boolean researched = breedingTracker.isResearched(combination);
        if (researched) {
            this.field_146289_q.func_78276_b("+", x + 9, y + 1, 0);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    public void drawToleranceInfo(final IAlleleTolerance toleranceAllele, final int x) {
        final int textColor = this.getColorCoding(toleranceAllele.isDominant());
        final EnumTolerance tolerance = toleranceAllele.getValue();
        final String text = "(" + toleranceAllele.getAlleleName() + ")";
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        switch (tolerance) {
            case BOTH_1:
            case BOTH_2:
            case BOTH_3:
            case BOTH_4:
            case BOTH_5: {
                this.drawBothSymbol(x - 2, this.textLayout.getLineY() - 1);
                this.textLayout.drawLine(text, x + 14, textColor);
                break;
            }
            case DOWN_1:
            case DOWN_2:
            case DOWN_3:
            case DOWN_4:
            case DOWN_5: {
                this.drawDownSymbol(x - 2, this.textLayout.getLineY() - 1);
                this.textLayout.drawLine(text, x + 14, textColor);
                break;
            }
            case UP_1:
            case UP_2:
            case UP_3:
            case UP_4:
            case UP_5: {
                this.drawUpSymbol(x - 2, this.textLayout.getLineY() - 1);
                this.textLayout.drawLine(text, x + 14, textColor);
                break;
            }
            default: {
                this.drawNoneSymbol(x - 2, this.textLayout.getLineY() - 1);
                this.textLayout.drawLine("(0)", x + 14, textColor);
                break;
            }
        }
    }
    
    private void drawDownSymbol(final int x, final int y) {
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i + x, this.field_147009_r + y, 0, 247, 15, 9);
    }
    
    private void drawUpSymbol(final int x, final int y) {
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i + x, this.field_147009_r + y, 15, 247, 15, 9);
    }
    
    private void drawBothSymbol(final int x, final int y) {
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i + x, this.field_147009_r + y, 30, 247, 15, 9);
    }
    
    private void drawNoneSymbol(final int x, final int y) {
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i + x, this.field_147009_r + y, 45, 247, 15, 9);
    }
    
    public void drawFertilityInfo(final int fertility, final int x, final int textColor, final int texOffset) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final String fertilityString = Integer.toString(fertility) + " x";
        final int stringWidth = this.field_146289_q.func_78256_a(fertilityString);
        this.bindTexture(this.textureFile);
        this.func_73729_b(this.field_147003_i + x + stringWidth + 2, this.field_147009_r + this.textLayout.getLineY() - 1, 60, 240 + texOffset, 12, 8);
        this.textLayout.drawLine(fertilityString, x, textColor);
    }
    
    @Override
    public TextLayoutHelper getTextLayout() {
        return this.textLayout;
    }
    
    public WidgetManager getWidgetManager() {
        return this.widgetManager;
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.itemInventory);
        this.addHintLedger(this.getHints());
    }
    
    public List<String> getHints() {
        final ItemStack specimen = this.itemInventory.getSpecimen();
        if (!specimen.func_190926_b()) {
            final ISpeciesRoot speciesRoot = AlleleManager.alleleRegistry.getSpeciesRoot(specimen);
            if (speciesRoot != null) {
                final IAlyzerPlugin alyzerPlugin = speciesRoot.getAlyzerPlugin();
                return alyzerPlugin.getHints();
            }
        }
        return Collections.emptyList();
    }
}
