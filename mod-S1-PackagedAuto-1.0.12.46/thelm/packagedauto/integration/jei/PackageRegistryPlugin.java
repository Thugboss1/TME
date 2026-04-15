// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei;

import thelm.packagedauto.integration.jei.category.PackageContentsCategory;
import thelm.packagedauto.integration.jei.category.PackageProcessingCategory;
import thelm.packagedauto.integration.jei.category.PackagingCategory;
import thelm.packagedauto.integration.jei.category.PackageRecipeCategory;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import thelm.packagedauto.integration.jei.category.PackageContentsWrapper;
import thelm.packagedauto.integration.jei.category.PackageProcessingWrapper;
import thelm.packagedauto.integration.jei.category.PackagingWrapper;
import thelm.packagedauto.api.IPackagePattern;
import thelm.packagedauto.integration.jei.category.PackageRecipeWrapper;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeCategory;
import thelm.packagedauto.api.IRecipeListItem;
import com.google.common.collect.ImmutableList;
import thelm.packagedauto.api.IPackageItem;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import net.minecraft.world.World;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import thelm.packagedauto.recipe.RecipeTypeProcessing;
import thelm.packagedauto.api.IRecipeInfo;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;

public class PackageRegistryPlugin implements IRecipeRegistryPlugin
{
    private final IRecipeInfo exampleRecipe;
    
    public PackageRegistryPlugin() {
        (this.exampleRecipe = RecipeTypeProcessing.INSTANCE.getNewRecipeInfo()).generateFromStacks(Collections.singletonList(new ItemStack(Blocks.field_180401_cv)), Collections.singletonList(new ItemStack(Blocks.field_180401_cv)), null);
    }
    
    public <V> List<String> getRecipeCategoryUids(final IFocus<V> focus) {
        if (focus.getValue() instanceof ItemStack) {
            final ItemStack stack = (ItemStack)focus.getValue();
            if (stack.func_77973_b() instanceof IPackageItem) {
                switch (focus.getMode()) {
                    case INPUT: {
                        return (List<String>)ImmutableList.of((Object)"packagedauto:package_recipe", (Object)"packagedauto:package_processing", (Object)"packagedauto:package_contents");
                    }
                    case OUTPUT: {
                        return (List<String>)ImmutableList.of((Object)"packagedauto:package_recipe", (Object)"packagedauto:packaging");
                    }
                }
            }
            if (stack.func_77973_b() instanceof IRecipeListItem) {
                switch (focus.getMode()) {
                    case INPUT: {
                        return (List<String>)ImmutableList.of((Object)"packagedauto:package_recipe", (Object)"packagedauto:package_processing");
                    }
                    case OUTPUT: {
                        return (List<String>)ImmutableList.of((Object)"packagedauto:package_recipe");
                    }
                }
            }
        }
        return Collections.emptyList();
    }
    
    public <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory, final IFocus<V> focus) {
        if (focus.getValue() instanceof ItemStack) {
            final String uid = recipeCategory.getUid();
            final ItemStack stack = (ItemStack)focus.getValue();
            if (stack.func_77973_b() instanceof IPackageItem) {
                final IPackageItem packageItem = (IPackageItem)stack.func_77973_b();
                final IRecipeInfo recipe = packageItem.getRecipeInfo(stack);
                final int index = packageItem.getIndex(stack);
                if (recipe != null && recipe.validPatternIndex(index)) {
                    if ("packagedauto:package_recipe".equals(uid)) {
                        return Collections.singletonList((T)new PackageRecipeWrapper(recipe));
                    }
                    if ("packagedauto:packaging".equals(uid)) {
                        return Collections.singletonList((T)new PackagingWrapper(recipe.getPatterns().get(index)));
                    }
                    if ("packagedauto:package_processing".equals(uid)) {
                        return Collections.singletonList((T)new PackageProcessingWrapper(recipe));
                    }
                    if ("packagedauto:package_contents".equals(uid)) {
                        return Collections.singletonList((T)new PackageContentsWrapper(recipe.getPatterns().get(index)));
                    }
                }
            }
            if (stack.func_77973_b() instanceof IRecipeListItem) {
                final List<IRecipeInfo> recipeList = ((IRecipeListItem)stack.func_77973_b()).getRecipeList(stack).getRecipeList();
                if ("packagedauto:package_recipe".equals(uid)) {
                    return recipeList.stream().map((Function<? super Object, ?>)PackageRecipeWrapper::new).collect((Collector<? super Object, ?, List<T>>)Collectors.toList());
                }
                if ("packagedauto:package_processing".equals(uid)) {
                    return recipeList.stream().map((Function<? super Object, ?>)PackageProcessingWrapper::new).collect((Collector<? super Object, ?, List<T>>)Collectors.toList());
                }
            }
        }
        return Collections.emptyList();
    }
    
    public <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> recipeCategory) {
        if (recipeCategory instanceof PackageRecipeCategory) {
            return Collections.singletonList((T)new PackageRecipeWrapper(this.exampleRecipe));
        }
        if (recipeCategory instanceof PackagingCategory) {
            return Collections.singletonList((T)new PackagingWrapper(this.exampleRecipe.getPatterns().get(0)));
        }
        if (recipeCategory instanceof PackageProcessingCategory) {
            return Collections.singletonList((T)new PackageProcessingWrapper(this.exampleRecipe));
        }
        if (recipeCategory instanceof PackageContentsCategory) {
            return Collections.singletonList((T)new PackageContentsWrapper(this.exampleRecipe.getPatterns().get(0)));
        }
        return Collections.emptyList();
    }
}
