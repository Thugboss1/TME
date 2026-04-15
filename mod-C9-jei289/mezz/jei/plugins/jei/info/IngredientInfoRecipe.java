// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei.info;

import java.awt.Color;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import java.util.Collection;
import java.util.Collections;
import mezz.jei.util.Translator;
import mezz.jei.util.MathUtil;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IIngredientType;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class IngredientInfoRecipe<T> implements IRecipeWrapper
{
    private static final int lineSpacing = 2;
    private final List<String> description;
    private final List<T> ingredients;
    private final IIngredientType<T> ingredientType;
    private final IDrawable slotDrawable;
    
    public static <T> List<IngredientInfoRecipe<T>> create(final IGuiHelper guiHelper, final List<T> ingredients, final IIngredientType<T> ingredientType, final String... descriptionKeys) {
        final List<IngredientInfoRecipe<T>> recipes = new ArrayList<IngredientInfoRecipe<T>>();
        List<String> descriptionLines = translateDescriptionLines(descriptionKeys);
        descriptionLines = expandNewlines(descriptionLines);
        descriptionLines = wrapDescriptionLines(descriptionLines);
        final int lineCount = descriptionLines.size();
        final Minecraft minecraft = Minecraft.func_71410_x();
        final int maxLinesPerPage = 105 / (minecraft.field_71466_p.field_78288_b + 2);
        for (int pageCount = MathUtil.divideCeil(lineCount, maxLinesPerPage), i = 0; i < pageCount; ++i) {
            final int startLine = i * maxLinesPerPage;
            final int endLine = Math.min((i + 1) * maxLinesPerPage, lineCount);
            final List<String> description = descriptionLines.subList(startLine, endLine);
            final IngredientInfoRecipe<T> recipe = new IngredientInfoRecipe<T>(guiHelper, ingredients, ingredientType, description);
            recipes.add(recipe);
        }
        return recipes;
    }
    
    private static List<String> translateDescriptionLines(final String... descriptionKeys) {
        final List<String> descriptionLines = new ArrayList<String>();
        for (final String descriptionKey : descriptionKeys) {
            final String translatedLine = Translator.translateToLocal(descriptionKey);
            descriptionLines.add(translatedLine);
        }
        return descriptionLines;
    }
    
    private static List<String> expandNewlines(final List<String> descriptionLines) {
        final List<String> descriptionLinesExpanded = new ArrayList<String>();
        for (final String descriptionLine : descriptionLines) {
            final String[] descriptionLineExpanded = descriptionLine.split("\\\\n");
            Collections.addAll(descriptionLinesExpanded, descriptionLineExpanded);
        }
        return descriptionLinesExpanded;
    }
    
    private static List<String> wrapDescriptionLines(final List<String> descriptionLines) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final List<String> descriptionLinesWrapped = new ArrayList<String>();
        for (final String descriptionLine : descriptionLines) {
            final List<String> textLines = minecraft.field_71466_p.func_78271_c(descriptionLine, 160);
            descriptionLinesWrapped.addAll(textLines);
        }
        return descriptionLinesWrapped;
    }
    
    private IngredientInfoRecipe(final IGuiHelper guiHelper, final List<T> ingredients, final IIngredientType<T> ingredientType, final List<String> description) {
        this.description = description;
        this.ingredients = ingredients;
        this.ingredientType = ingredientType;
        this.slotDrawable = guiHelper.getSlotDrawable();
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists(this.ingredientType, (List<List<T>>)Collections.singletonList((List<T>)this.ingredients));
        ingredients.setOutputs(this.ingredientType, this.ingredients);
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final int xPos = 0;
        int yPos = this.slotDrawable.getHeight() + 4;
        for (final String descriptionLine : this.description) {
            minecraft.field_71466_p.func_78276_b(descriptionLine, xPos, yPos, Color.black.getRGB());
            yPos += minecraft.field_71466_p.field_78288_b + 2;
        }
    }
    
    public List<String> getDescription() {
        return this.description;
    }
}
