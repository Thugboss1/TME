// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.jei;

import mezz.jei.Internal;
import mezz.jei.api.gui.IDrawable;
import io.github.phantamanta44.libnine.util.render.TextureRegion;
import io.github.phantamanta44.libnine.recipe.IRecipeManager;
import io.github.phantamanta44.threng.inventory.ContainerEnergizer;
import io.github.phantamanta44.threng.inventory.ContainerEtcher;
import io.github.phantamanta44.threng.inventory.ContainerCentrifuge;
import io.github.phantamanta44.threng.inventory.ContainerAggregator;
import io.github.phantamanta44.threng.client.gui.GuiEnergizer;
import io.github.phantamanta44.threng.client.gui.GuiEtcher;
import io.github.phantamanta44.threng.client.gui.GuiCentrifuge;
import io.github.phantamanta44.threng.client.gui.GuiAggregator;
import io.github.phantamanta44.threng.recipe.EnergizeRecipe;
import io.github.phantamanta44.threng.recipe.EtchRecipe;
import io.github.phantamanta44.threng.recipe.PurifyRecipe;
import io.github.phantamanta44.threng.recipe.AggRecipe;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.threng.block.BlockMachine;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import io.github.phantamanta44.threng.integration.jei.base.ThrEngJeiCategory;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ThrEngJei implements IModPlugin
{
    private static final String KEY_CAT = "threng.";
    public static final String CAT_AGG = "threng.agg";
    public static final String CAT_PURIFY = "threng.purify";
    public static final String CAT_ETCH = "threng.etch";
    public static final String CAT_ENERGIZE = "threng.energize";
    private final ThrEngJeiCategory<?, ?>[] categories;
    
    public ThrEngJei() {
        this.categories = new ThrEngJeiCategory[] { new JeiRecipeTypeAgg(), new JeiRecipeTypePurify(), new JeiRecipeTypeEtch(), new JeiRecipeTypeEnergize() };
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories((IRecipeCategory[])this.categories);
    }
    
    public void register(final IModRegistry registry) {
        registry.addRecipeCatalyst((Object)BlockMachine.Type.AGGREGATOR.newStack(1), new String[] { "threng.agg" });
        registry.addRecipeCatalyst((Object)BlockMachine.Type.CENTRIFUGE.newStack(1), new String[] { "threng.purify" });
        registry.addRecipeCatalyst((Object)BlockMachine.Type.ETCHER.newStack(1), new String[] { "threng.etch" });
        registry.addRecipeCatalyst((Object)BlockMachine.Type.ENERGIZER.newStack(1), new String[] { "threng.energize" });
        for (final ThrEngJeiCategory<?, ?> category : this.categories) {
            category.registerHandler(registry);
        }
        final IRecipeManager recipeManager = LibNine.PROXY.getRecipeManager();
        registry.addRecipes(recipeManager.getRecipeList((Class)AggRecipe.class).recipes(), "threng.agg");
        registry.addRecipes(recipeManager.getRecipeList((Class)PurifyRecipe.class).recipes(), "threng.purify");
        registry.addRecipes(recipeManager.getRecipeList((Class)EtchRecipe.class).recipes(), "threng.etch");
        registry.addRecipes(recipeManager.getRecipeList((Class)EnergizeRecipe.class).recipes(), "threng.energize");
        registry.addRecipeClickArea((Class)GuiAggregator.class, 92, 36, 24, 14, new String[] { "threng.agg" });
        registry.addRecipeClickArea((Class)GuiCentrifuge.class, 80, 36, 22, 14, new String[] { "threng.purify" });
        registry.addRecipeClickArea((Class)GuiEtcher.class, 84, 36, 22, 14, new String[] { "threng.etch" });
        registry.addRecipeClickArea((Class)GuiEnergizer.class, 81, 29, 22, 29, new String[] { "threng.energize" });
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((Class)ContainerAggregator.class, "threng.agg", 37, 3, 0, 36);
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((Class)ContainerCentrifuge.class, "threng.purify", 37, 1, 0, 36);
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((Class)ContainerEtcher.class, "threng.etch", 37, 3, 0, 36);
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((Class)ContainerEnergizer.class, "threng.energize", 37, 1, 0, 36);
    }
    
    public static IDrawable wrapDrawable(final TextureRegion tex) {
        return (IDrawable)Internal.getHelpers().getGuiHelper().createDrawable(tex.getTexture().getTexture(), tex.getX(), tex.getY(), tex.getWidth(), tex.getHeight());
    }
}
