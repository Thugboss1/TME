// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import forestry.api.gui.style.TextStyleBuilder;
import forestry.api.gui.GuiConstants;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.genetics.mutations.EnumMutateChance;
import forestry.api.genetics.IDatabasePlugin;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IAllele;
import javax.annotation.Nullable;
import java.util.Map;
import forestry.api.genetics.IAlyzerPlugin;
import net.minecraft.item.ItemStack;
import forestry.api.gui.IElementGroup;
import forestry.api.genetics.IBreedingTracker;
import forestry.api.genetics.IMutation;
import forestry.api.genetics.EnumTolerance;
import forestry.api.gui.IElementLayout;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.IAlleleTolerance;
import forestry.api.gui.IGuiElement;
import forestry.api.genetics.IAlleleInteger;
import forestry.core.render.ColourProperties;
import forestry.core.gui.elements.layouts.PaneLayout;
import forestry.core.gui.elements.layouts.ElementGroup;
import forestry.core.gui.elements.layouts.HorizontalLayout;
import forestry.core.gui.elements.layouts.VerticalLayout;
import forestry.core.gui.elements.layouts.AbstractElementLayout;
import forestry.api.genetics.IGeneticAnalyzer;
import forestry.api.genetics.IGeneticAnalyzerProvider;
import forestry.api.gui.IWindowElement;
import forestry.core.gui.Drawable;
import net.minecraft.util.ResourceLocation;
import forestry.api.gui.style.ITextStyle;
import forestry.api.gui.IGuiElementFactory;

public class GuiElementFactory implements IGuiElementFactory
{
    public static final ITextStyle DOMINANT_STYLE;
    public static final ITextStyle RECESSIVE_STYLE;
    public static final ITextStyle GUI_STYLE;
    public static final ITextStyle GUI_TITLE_STYLE;
    public static final ITextStyle DATABASE_TITLE;
    private static final ResourceLocation TEXTURE;
    private static final Drawable QUESTION_MARK;
    private static final Drawable DOWN_SYMBOL;
    private static final Drawable UP_SYMBOL;
    private static final Drawable BOOTH_SYMBOL;
    private static final Drawable NONE_SYMBOL;
    public static final GuiElementFactory INSTANCE;
    
    private GuiElementFactory() {
    }
    
    @Override
    public IGeneticAnalyzer createAnalyzer(final IWindowElement window, final int xPos, final int yPos, final boolean rightBoarder, final IGeneticAnalyzerProvider provider) {
        return new GeneticAnalyzer(window, xPos, yPos, rightBoarder, provider);
    }
    
    @Override
    public AbstractElementLayout createVertical(final int xPos, final int yPos, final int width) {
        return new VerticalLayout(xPos, yPos, width);
    }
    
    @Override
    public AbstractElementLayout createHorizontal(final int xPos, final int yPos, final int height) {
        return new HorizontalLayout(xPos, yPos, height);
    }
    
    @Override
    public ElementGroup createPane(final int xPos, final int yPos, final int width, final int height) {
        return new PaneLayout(xPos, yPos, width, height);
    }
    
    @Override
    public final int getColorCoding(final boolean dominant) {
        if (dominant) {
            return ColourProperties.INSTANCE.get("gui.beealyzer.dominant");
        }
        return ColourProperties.INSTANCE.get("gui.beealyzer.recessive");
    }
    
    @Override
    public final ITextStyle getStateStyle(final boolean dominant) {
        return dominant ? GuiElementFactory.DOMINANT_STYLE : GuiElementFactory.RECESSIVE_STYLE;
    }
    
    @Override
    public final ITextStyle getGuiStyle() {
        return GuiElementFactory.GUI_STYLE;
    }
    
    @Override
    public IGuiElement createFertilityInfo(final IAlleleInteger fertilityAllele, final int texOffset) {
        final String fertilityString = Integer.toString(fertilityAllele.getValue()) + " x";
        final AbstractElementLayout layout = this.createHorizontal(0, 0, 0).setDistance(2);
        layout.label(fertilityString, this.getStateStyle(fertilityAllele.isDominant()));
        layout.drawable(0, -1, new Drawable(GuiElementFactory.TEXTURE, 60, 240 + texOffset, 12, 8));
        return layout;
    }
    
    @Override
    public IGuiElement createToleranceInfo(final IAlleleTolerance toleranceAllele, final IAlleleSpecies species, final String text) {
        final IElementLayout layout = this.createHorizontal(0, 0, 0).setDistance(0);
        layout.label(text, this.getStateStyle(species.isDominant()));
        layout.add(this.createToleranceInfo(toleranceAllele));
        return layout;
    }
    
    @Override
    public IElementLayout createToleranceInfo(final IAlleleTolerance toleranceAllele) {
        final ITextStyle textStyle = this.getStateStyle(toleranceAllele.isDominant());
        final EnumTolerance tolerance = toleranceAllele.getValue();
        final String text = "(" + toleranceAllele.getAlleleName() + ")";
        final IElementLayout layout = this.createHorizontal(0, 0, 0).setDistance(2);
        switch (tolerance) {
            case BOTH_1:
            case BOTH_2:
            case BOTH_3:
            case BOTH_4:
            case BOTH_5: {
                layout.add(createBothSymbol(0, -1));
                layout.label(text, textStyle);
                break;
            }
            case DOWN_1:
            case DOWN_2:
            case DOWN_3:
            case DOWN_4:
            case DOWN_5: {
                layout.add(createDownSymbol(0, -1));
                layout.label(text, textStyle);
                break;
            }
            case UP_1:
            case UP_2:
            case UP_3:
            case UP_4:
            case UP_5: {
                layout.add(createUpSymbol(0, -1));
                layout.label(text, textStyle);
                break;
            }
            default: {
                layout.add(createNoneSymbol(0, -1));
                layout.label("(0)", textStyle);
                break;
            }
        }
        return layout;
    }
    
    @Nullable
    @Override
    public IElementGroup createMutationResultant(final int x, final int y, final int width, final int height, final IMutation mutation, final IBreedingTracker breedingTracker) {
        if (breedingTracker.isDiscovered(mutation)) {
            final IElementGroup element = new PaneLayout(x, y, width, height);
            final IAlyzerPlugin plugin = mutation.getRoot().getAlyzerPlugin();
            final Map<String, ItemStack> iconStacks = plugin.getIconStacks();
            final ItemStack firstPartner = iconStacks.get(mutation.getAllele0().getUID());
            final ItemStack secondPartner = iconStacks.get(mutation.getAllele1().getUID());
            element.add(new IGuiElement[] { new ItemElement(0, 0, firstPartner), createProbabilityAdd(mutation, 21, 4), new ItemElement(33, 0, secondPartner) });
            return element;
        }
        if (mutation.isSecret()) {
            return null;
        }
        return createUnknownMutationGroup(x, y, width, height, mutation);
    }
    
    @Nullable
    @Override
    public IElementGroup createMutation(final int x, final int y, final int width, final int height, final IMutation mutation, final IAllele species, final IBreedingTracker breedingTracker) {
        if (breedingTracker.isDiscovered(mutation)) {
            final PaneLayout element = new PaneLayout(x, y, width, height);
            final ISpeciesRoot speciesRoot = mutation.getRoot();
            final int speciesIndex = speciesRoot.getSpeciesChromosomeType().ordinal();
            final IDatabasePlugin plugin = mutation.getRoot().getSpeciesPlugin();
            final Map<String, ItemStack> iconStacks = plugin.getIndividualStacks();
            final ItemStack partner = iconStacks.get(mutation.getPartner(species).getUID());
            final IAllele resultAllele = mutation.getTemplate()[speciesIndex];
            final ItemStack result = iconStacks.get(resultAllele.getUID());
            element.add(new IGuiElement[] { new ItemElement(0, 0, partner), new ItemElement(33, 0, result) });
            createProbabilityArrow(element, mutation, 18, 4, breedingTracker);
            return element;
        }
        if (mutation.isSecret()) {
            return null;
        }
        return createUnknownMutationGroup(x, y, width, height, mutation, breedingTracker);
    }
    
    private static IElementGroup createUnknownMutationGroup(final int x, final int y, final int width, final int height, final IMutation mutation) {
        final PaneLayout element = new PaneLayout(x, y, width, height);
        element.add(new IGuiElement[] { createQuestionMark(0, 0), createProbabilityAdd(mutation, 21, 4), createQuestionMark(32, 0) });
        return element;
    }
    
    private static IElementGroup createUnknownMutationGroup(final int x, final int y, final int width, final int height, final IMutation mutation, final IBreedingTracker breedingTracker) {
        final PaneLayout element = new PaneLayout(x, y, width, height);
        element.add(new IGuiElement[] { createQuestionMark(0, 0), createQuestionMark(32, 0) });
        createProbabilityArrow(element, mutation, 18, 4, breedingTracker);
        return element;
    }
    
    private static void createProbabilityArrow(final PaneLayout element, final IMutation combination, final int x, final int y, final IBreedingTracker breedingTracker) {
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
        element.drawable(x, y, new Drawable(GuiElementFactory.TEXTURE, column, line, 15, 9));
        final boolean researched = breedingTracker.isResearched(combination);
        if (researched) {
            element.label("+", x + 9, y + 1, 10, 10, GuiElementAlignment.TOP_LEFT, GuiConstants.DEFAULT_STYLE);
        }
    }
    
    private static DrawableElement createProbabilityAdd(final IMutation mutation, final int x, final int y) {
        final float chance = mutation.getBaseChance();
        final int line = 247;
        int column = 190;
        switch (EnumMutateChance.rateChance(chance)) {
            case HIGHEST: {
                column = 190;
                break;
            }
            case HIGHER: {
                column = 199;
                break;
            }
            case HIGH: {
                column = 208;
                break;
            }
            case NORMAL: {
                column = 217;
                break;
            }
            case LOW: {
                column = 226;
                break;
            }
            case LOWEST: {
                column = 235;
                break;
            }
        }
        return new DrawableElement(x, y, new Drawable(GuiElementFactory.TEXTURE, column, line, 9, 9));
    }
    
    private static DrawableElement createQuestionMark(final int x, final int y) {
        return new DrawableElement(x, y, GuiElementFactory.QUESTION_MARK);
    }
    
    private static DrawableElement createDownSymbol(final int x, final int y) {
        return new DrawableElement(x, y, GuiElementFactory.DOWN_SYMBOL);
    }
    
    private static DrawableElement createUpSymbol(final int x, final int y) {
        return new DrawableElement(x, y, GuiElementFactory.UP_SYMBOL);
    }
    
    private static DrawableElement createBothSymbol(final int x, final int y) {
        return new DrawableElement(x, y, GuiElementFactory.BOOTH_SYMBOL);
    }
    
    private static DrawableElement createNoneSymbol(final int x, final int y) {
        return new DrawableElement(x, y, GuiElementFactory.NONE_SYMBOL);
    }
    
    static {
        DOMINANT_STYLE = new TextStyleBuilder().color(() -> ColourProperties.INSTANCE.get("gui.beealyzer.dominant")).build();
        RECESSIVE_STYLE = new TextStyleBuilder().color(() -> ColourProperties.INSTANCE.get("gui.beealyzer.recessive")).build();
        GUI_STYLE = new TextStyleBuilder().color(() -> ColourProperties.INSTANCE.get("gui.screen")).build();
        GUI_TITLE_STYLE = new TextStyleBuilder().color(() -> ColourProperties.INSTANCE.get("gui.title")).build();
        DATABASE_TITLE = new TextStyleBuilder().color(13612347).build();
        TEXTURE = new ResourceLocation("forestry", "textures/gui/database_mutation_screen.png");
        QUESTION_MARK = new Drawable(GuiElementFactory.TEXTURE, 78, 240, 16, 16);
        DOWN_SYMBOL = new Drawable(GuiElementFactory.TEXTURE, 0, 247, 15, 9);
        UP_SYMBOL = new Drawable(GuiElementFactory.TEXTURE, 15, 247, 15, 9);
        BOOTH_SYMBOL = new Drawable(GuiElementFactory.TEXTURE, 30, 247, 15, 9);
        NONE_SYMBOL = new Drawable(GuiElementFactory.TEXTURE, 45, 247, 15, 9);
        INSTANCE = new GuiElementFactory();
    }
}
