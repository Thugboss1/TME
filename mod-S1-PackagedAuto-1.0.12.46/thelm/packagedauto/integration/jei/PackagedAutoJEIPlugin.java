// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collections;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import mezz.jei.api.recipe.IRecipeRegistryPlugin;
import mezz.jei.api.gui.IGhostIngredientHandler;
import thelm.packagedauto.client.gui.GuiEncoder;
import thelm.packagedauto.block.BlockUnpackager;
import thelm.packagedauto.block.BlockPackagerExtension;
import thelm.packagedauto.block.BlockPackager;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.block.BlockEncoder;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import thelm.packagedauto.integration.jei.category.PackageContentsCategory;
import thelm.packagedauto.integration.jei.category.PackageProcessingCategory;
import thelm.packagedauto.integration.jei.category.PackagingCategory;
import thelm.packagedauto.integration.jei.category.PackageRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import java.util.List;
import mezz.jei.api.IJeiRuntime;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class PackagedAutoJEIPlugin implements IModPlugin
{
    public static final ResourceLocation BACKGROUND;
    public static IJeiRuntime jeiRuntime;
    private static List<String> allCategories;
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        final IGuiHelper guiHelper = registry.getJeiHelpers().getGuiHelper();
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new PackageRecipeCategory(guiHelper), (IRecipeCategory)new PackagingCategory(guiHelper), (IRecipeCategory)new PackageProcessingCategory(guiHelper), (IRecipeCategory)new PackageContentsCategory(guiHelper) });
    }
    
    public void register(final IModRegistry registry) {
        final IRecipeTransferRegistry recipeTransferRegistry = registry.getRecipeTransferRegistry();
        final IRecipeTransferHandlerHelper transferHelper = registry.getJeiHelpers().recipeTransferHandlerHelper();
        recipeTransferRegistry.addRecipeTransferHandler((IRecipeTransferHandler)new PackageRecipeTransferHandler(transferHelper), "packagedauto:package_recipe");
        recipeTransferRegistry.addUniversalRecipeTransferHandler((IRecipeTransferHandler)new EncoderTransferHandler(transferHelper));
        registry.addRecipeCatalyst((Object)new ItemStack((Block)BlockEncoder.INSTANCE), new String[] { "packagedauto:package_recipe" });
        registry.addRecipeCatalyst((Object)new ItemStack((Block)BlockPackager.INSTANCE), new String[] { "packagedauto:packaging" });
        registry.addRecipeCatalyst((Object)new ItemStack((Block)BlockPackagerExtension.INSTANCE), new String[] { "packagedauto:packaging" });
        registry.addRecipeCatalyst((Object)new ItemStack((Block)BlockUnpackager.INSTANCE), new String[] { "packagedauto:package_processing" });
        registry.addGhostIngredientHandler((Class)GuiEncoder.class, (IGhostIngredientHandler)new EncoderGhostIngredientHandler());
        registry.addRecipeRegistryPlugin((IRecipeRegistryPlugin)new PackageRegistryPlugin());
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
        PackagedAutoJEIPlugin.jeiRuntime = jeiRuntime;
    }
    
    public static List<String> getAllRecipeCategories() {
        if (PackagedAutoJEIPlugin.allCategories == null) {
            if (PackagedAutoJEIPlugin.jeiRuntime == null) {
                return Collections.emptyList();
            }
            PackagedAutoJEIPlugin.allCategories = (List)PackagedAutoJEIPlugin.jeiRuntime.getRecipeRegistry().getRecipeCategories().stream().map(IRecipeCategory::getUid).collect(Collectors.toList());
        }
        return PackagedAutoJEIPlugin.allCategories;
    }
    
    public static void showCategories(final List<String> categories) {
        if (PackagedAutoJEIPlugin.jeiRuntime != null && !categories.isEmpty()) {
            PackagedAutoJEIPlugin.jeiRuntime.getRecipesGui().showCategories((List)categories);
        }
    }
    
    static {
        BACKGROUND = new ResourceLocation("packagedauto:textures/gui/jei.png");
    }
}
