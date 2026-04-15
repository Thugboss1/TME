// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import java.util.function.BiFunction;
import forestry.api.gui.IElementGroup;
import forestry.core.gui.elements.layouts.PaneLayout;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import forestry.api.gui.IElementLayout;
import forestry.api.gui.GuiElementAlignment;
import forestry.api.gui.style.ITextStyle;
import java.util.function.Function;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IMutation;
import forestry.api.gui.IGuiElement;
import forestry.core.utils.Translator;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.genetics.IChromosomeType;
import com.google.common.base.Preconditions;
import forestry.api.genetics.IGenome;
import javax.annotation.Nullable;
import forestry.api.genetics.IIndividual;
import forestry.api.genetics.DatabaseMode;
import forestry.api.gui.IDatabaseElement;
import forestry.core.gui.elements.layouts.VerticalLayout;

public class DatabaseElement extends VerticalLayout implements IDatabaseElement
{
    private DatabaseMode mode;
    @Nullable
    private IIndividual individual;
    private int secondColumn;
    private int thirdColumn;
    
    public DatabaseElement(final int width) {
        super(0, 0, width);
        this.mode = DatabaseMode.ACTIVE;
        this.secondColumn = 0;
        this.thirdColumn = 0;
        this.secondColumn = width / 2;
    }
    
    @Override
    public void init(final DatabaseMode mode, final IIndividual individual, final int secondColumn, final int thirdColumn) {
        this.mode = mode;
        this.individual = individual;
        this.secondColumn = secondColumn;
        this.thirdColumn = thirdColumn;
    }
    
    @Nullable
    @Override
    public IIndividual getIndividual() {
        return this.individual;
    }
    
    @Override
    public IGenome getGenome() {
        Preconditions.checkNotNull((Object)this.individual, (Object)"Database Element has not been initialised.");
        return this.individual.getGenome();
    }
    
    @Override
    public void addFertilityLine(final String chromosomeName, final IChromosomeType chromosome, final int texOffset) {
        final IGenome genome = this.getGenome();
        final IAllele activeAllele = genome.getActiveAllele(chromosome);
        final IAllele inactiveAllele = genome.getInactiveAllele(chromosome);
        if (this.mode == DatabaseMode.BOTH) {
            if (!(activeAllele instanceof IAlleleInteger) || !(inactiveAllele instanceof IAlleleInteger)) {
                return;
            }
            this.addLine(chromosomeName, GuiElementFactory.INSTANCE.createFertilityInfo((IAlleleInteger)activeAllele, texOffset), GuiElementFactory.INSTANCE.createFertilityInfo((IAlleleInteger)inactiveAllele, texOffset));
        }
        else {
            final boolean active = this.mode == DatabaseMode.ACTIVE;
            final IAllele allele = active ? activeAllele : inactiveAllele;
            if (!(allele instanceof IAlleleInteger)) {
                return;
            }
            this.addLine(chromosomeName, GuiElementFactory.INSTANCE.createFertilityInfo((IAlleleInteger)allele, texOffset));
        }
    }
    
    @Override
    public void addToleranceLine(final IChromosomeType chromosome) {
        final IAllele allele = this.getGenome().getActiveAllele(chromosome);
        if (!(allele instanceof IAlleleTolerance)) {
            return;
        }
        this.addLine("  " + Translator.translateToLocal("for.gui.tolerance"), GuiElementFactory.INSTANCE.createToleranceInfo((IAlleleTolerance)allele));
    }
    
    @Override
    public void addMutation(final int x, final int y, final int width, final int height, final IMutation mutation, final IAllele species, final IBreedingTracker breedingTracker) {
        final IGuiElement element = GuiElementFactory.INSTANCE.createMutation(x, y, width, height, mutation, species, breedingTracker);
        if (element == null) {
            return;
        }
        this.add(element);
    }
    
    @Override
    public void addMutationResultant(final int x, final int y, final int width, final int height, final IMutation mutation, final IBreedingTracker breedingTracker) {
        final IGuiElement element = GuiElementFactory.INSTANCE.createMutationResultant(x, y, width, height, mutation, breedingTracker);
        if (element == null) {
            return;
        }
        this.add(element);
    }
    
    @Override
    public void addLine(final String firstText, final String secondText, final boolean dominant) {
        this.addLine(firstText, secondText, GuiElementFactory.GUI_STYLE, GuiElementFactory.INSTANCE.getStateStyle(dominant));
    }
    
    @Override
    public void addLine(final String leftText, final Function<Boolean, String> toText, final boolean dominant) {
        if (this.mode == DatabaseMode.BOTH) {
            this.addLine(leftText, toText.apply(true), toText.apply(false), dominant, dominant);
        }
        else {
            this.addLine(leftText, toText.apply(this.mode == DatabaseMode.ACTIVE), dominant);
        }
    }
    
    @Override
    public void addLine(final String leftText, final Function<Boolean, String> toText, final IChromosomeType chromosome) {
        final IGenome genome = this.getGenome();
        final IAllele activeAllele = genome.getActiveAllele(chromosome);
        final IAllele inactiveAllele = genome.getInactiveAllele(chromosome);
        if (this.mode == DatabaseMode.BOTH) {
            this.addLine(leftText, toText.apply(true), toText.apply(false), activeAllele.isDominant(), inactiveAllele.isDominant());
        }
        else {
            final boolean active = this.mode == DatabaseMode.ACTIVE;
            final IAllele allele = active ? activeAllele : inactiveAllele;
            this.addLine(leftText, toText.apply(active), allele.isDominant());
        }
    }
    
    public void addLine(final String firstText, final String secondText, final String thirdText, final boolean secondDominant, final boolean thirdDominant) {
    }
    
    @Override
    public final void addLine(final String chromosomeName, final IChromosomeType chromosome) {
        this.addLine(chromosomeName, (allele, b) -> allele.getAlleleName(), chromosome);
    }
    
    @Override
    public void addLine(final String firstText, final String secondText, final ITextStyle firstStyle, final ITextStyle secondStyle) {
        final IElementLayout first = this.addSplitText(this.width, firstText, GuiElementAlignment.TOP_LEFT, firstStyle);
        final IElementLayout second = this.addSplitText(this.width, secondText, GuiElementAlignment.TOP_LEFT, secondStyle);
        this.addLine(first, second);
    }
    
    private IElementLayout addSplitText(final int width, final String text, final GuiElementAlignment alignment, final ITextStyle style) {
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        final IElementLayout vertical = new VerticalLayout(width);
        for (final String splitText : fontRenderer.func_78271_c(text, 70)) {
            vertical.label(splitText, alignment, style);
        }
        return vertical;
    }
    
    private void addLine(final String chromosomeName, final IGuiElement right) {
        final int center = this.width / 2;
        final IGuiElement first = this.addSplitText(center, chromosomeName, GuiElementAlignment.TOP_LEFT, GuiElementFactory.GUI_STYLE);
        this.addLine(first, right);
    }
    
    private void addLine(final String chromosomeName, final IGuiElement second, final IGuiElement third) {
        final int center = this.width / 2;
        final IGuiElement first = this.addSplitText(center, chromosomeName, GuiElementAlignment.TOP_LEFT, GuiElementFactory.GUI_STYLE);
        this.addLine(first, second, third);
    }
    
    private void addLine(final IGuiElement first, final IGuiElement second, final IGuiElement third) {
        final IElementGroup panel = new PaneLayout(this.width, 0);
        first.setAlign(GuiElementAlignment.MIDDLE_LEFT);
        second.setAlign(GuiElementAlignment.MIDDLE_LEFT);
        third.setAlign(GuiElementAlignment.MIDDLE_LEFT);
        panel.add(first);
        panel.add(second);
        panel.add(third);
        second.setXPosition(this.secondColumn);
        third.setXPosition(this.thirdColumn);
        this.add(panel);
    }
    
    private void addLine(final IGuiElement first, final IGuiElement second) {
        final IElementGroup panel = new PaneLayout(this.width, 0);
        first.setAlign(GuiElementAlignment.MIDDLE_LEFT);
        second.setAlign(GuiElementAlignment.MIDDLE_LEFT);
        panel.add(first);
        panel.add(second);
        second.setXPosition(this.secondColumn);
        this.add(panel);
    }
    
    @Override
    public <A extends IAllele> void addLine(final String chromosomeName, final BiFunction<A, Boolean, String> toText, final IChromosomeType chromosome) {
        this.addAlleleRow(chromosomeName, toText, chromosome, null);
    }
    
    @Override
    public <A extends IAllele> void addLine(final String chromosomeName, final BiFunction<A, Boolean, String> toText, final IChromosomeType chromosome, final boolean dominant) {
        this.addAlleleRow(chromosomeName, toText, chromosome, dominant);
    }
    
    private <A extends IAllele> void addAlleleRow(final String chromosomeName, final BiFunction<A, Boolean, String> toString, final IChromosomeType chromosome, @Nullable final Boolean dominant) {
        final IGenome genome = this.getGenome();
        final A activeAllele = (A)genome.getActiveAllele(chromosome);
        final A inactiveAllele = (A)genome.getInactiveAllele(chromosome);
        if (this.mode == DatabaseMode.BOTH) {
            this.addLine(chromosomeName, toString.apply(activeAllele, true), toString.apply(inactiveAllele, false), (dominant != null) ? ((boolean)dominant) : activeAllele.isDominant(), (dominant != null) ? ((boolean)dominant) : inactiveAllele.isDominant());
        }
        else {
            final boolean active = this.mode == DatabaseMode.ACTIVE;
            final A allele = active ? activeAllele : inactiveAllele;
            this.addLine(chromosomeName, toString.apply(allele, active), (dominant != null) ? ((boolean)dominant) : allele.isDominant());
        }
    }
    
    @Override
    public void addSpeciesLine(final String firstText, @Nullable final String secondText, final IChromosomeType chromosome) {
    }
}
