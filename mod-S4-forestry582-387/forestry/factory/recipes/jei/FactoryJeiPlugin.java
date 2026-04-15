// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei;

import net.minecraft.client.gui.inventory.GuiContainer;
import java.awt.Rectangle;
import forestry.core.gui.GuiForestry;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import forestry.factory.blocks.BlockRegistryFactory;
import forestry.core.utils.JeiUtil;
import forestry.factory.gui.GuiStill;
import forestry.factory.recipes.jei.still.StillRecipeMaker;
import forestry.factory.gui.GuiSqueezer;
import forestry.factory.recipes.jei.squeezer.SqueezerRecipeMaker;
import forestry.factory.recipes.jei.rainmaker.RainmakerRecipeMaker;
import forestry.factory.gui.GuiMoistener;
import forestry.factory.recipes.jei.moistener.MoistenerRecipeMaker;
import forestry.factory.gui.GuiFermenter;
import forestry.factory.recipes.jei.fermenter.FermenterRecipeMaker;
import forestry.factory.recipes.jei.fabricator.FabricatorRecipeTransferHandler;
import forestry.factory.gui.GuiFabricator;
import forestry.factory.recipes.jei.fabricator.FabricatorRecipeMaker;
import forestry.factory.gui.GuiCentrifuge;
import forestry.factory.recipes.jei.centrifuge.CentrifugeRecipeMaker;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import forestry.factory.recipes.jei.carpenter.CarpenterRecipeTransferHandler;
import forestry.factory.gui.GuiCarpenter;
import forestry.factory.recipes.jei.carpenter.CarpenterRecipeMaker;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.factory.gui.GuiBottler;
import java.util.Collection;
import forestry.factory.recipes.jei.bottler.BottlerRecipeMaker;
import com.google.common.base.Preconditions;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.api.IModRegistry;
import java.util.List;
import mezz.jei.api.IGuiHelper;
import forestry.factory.recipes.jei.still.StillRecipeCategory;
import forestry.factory.recipes.jei.squeezer.SqueezerRecipeCategory;
import forestry.factory.recipes.jei.rainmaker.RainmakerRecipeCategory;
import forestry.factory.recipes.jei.moistener.MoistenerRecipeCategory;
import forestry.factory.recipes.jei.fermenter.FermenterRecipeCategory;
import forestry.factory.recipes.jei.fabricator.FabricatorRecipeCategory;
import forestry.factory.recipes.jei.centrifuge.CentrifugeRecipeCategory;
import forestry.factory.recipes.jei.carpenter.CarpenterRecipeCategory;
import forestry.factory.recipes.jei.bottler.BottlerRecipeCategory;
import forestry.factory.ModuleFactory;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.ArrayList;
import forestry.modules.ModuleHelper;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import javax.annotation.Nullable;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mezz.jei.api.IModPlugin;

@SideOnly(Side.CLIENT)
@JEIPlugin
public class FactoryJeiPlugin implements IModPlugin
{
    @Nullable
    public static IJeiHelpers jeiHelpers;
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        if (!ModuleHelper.isEnabled("factory")) {
            return;
        }
        FactoryJeiPlugin.jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = FactoryJeiPlugin.jeiHelpers.getGuiHelper();
        final List<IRecipeCategory> categories = new ArrayList<IRecipeCategory>();
        if (ModuleFactory.machineEnabled("bottler")) {
            categories.add((IRecipeCategory)new BottlerRecipeCategory(guiHelper));
        }
        if (ModuleFactory.machineEnabled("carpenter")) {
            categories.add((IRecipeCategory)new CarpenterRecipeCategory(guiHelper));
        }
        if (ModuleFactory.machineEnabled("centrifuge")) {
            categories.add((IRecipeCategory)new CentrifugeRecipeCategory(guiHelper));
        }
        if (ModuleFactory.machineEnabled("fabricator")) {
            categories.add((IRecipeCategory)new FabricatorRecipeCategory(guiHelper));
        }
        if (ModuleFactory.machineEnabled("fermenter")) {
            categories.add((IRecipeCategory)new FermenterRecipeCategory(guiHelper));
        }
        if (ModuleFactory.machineEnabled("moistener")) {
            categories.add((IRecipeCategory)new MoistenerRecipeCategory(guiHelper));
        }
        if (ModuleFactory.machineEnabled("rainmaker")) {
            categories.add((IRecipeCategory)new RainmakerRecipeCategory(guiHelper));
        }
        if (ModuleFactory.machineEnabled("squeezer")) {
            categories.add((IRecipeCategory)new SqueezerRecipeCategory(guiHelper));
        }
        if (ModuleFactory.machineEnabled("still")) {
            categories.add((IRecipeCategory)new StillRecipeCategory(guiHelper));
        }
        if (!categories.isEmpty()) {
            registry.addRecipeCategories((IRecipeCategory[])categories.toArray(new IRecipeCategory[0]));
        }
    }
    
    public void register(final IModRegistry registry) {
        if (!ModuleHelper.isEnabled("factory")) {
            return;
        }
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new ForestryAdvancedGuiHandler() });
        FactoryJeiPlugin.jeiHelpers = registry.getJeiHelpers();
        final BlockRegistryFactory blocks = ModuleFactory.getBlocks();
        Preconditions.checkNotNull((Object)blocks);
        final IRecipeTransferRegistry transferRegistry = registry.getRecipeTransferRegistry();
        if (ModuleFactory.machineEnabled("bottler")) {
            registry.addRecipes((Collection)BottlerRecipeMaker.getBottlerRecipes(registry.getIngredientRegistry()), "forestry.bottler");
            registry.addRecipeClickArea((Class)GuiBottler.class, 107, 33, 26, 22, new String[] { "forestry.bottler" });
            registry.addRecipeClickArea((Class)GuiBottler.class, 45, 33, 26, 22, new String[] { "forestry.bottler" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.bottler), new String[] { "forestry.bottler" });
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.bottler));
        }
        if (ModuleFactory.machineEnabled("carpenter")) {
            registry.addRecipes((Collection)CarpenterRecipeMaker.getCarpenterRecipes(), "forestry.carpenter");
            registry.addRecipeClickArea((Class)GuiCarpenter.class, 98, 48, 21, 26, new String[] { "forestry.carpenter" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.carpenter), new String[] { "forestry.carpenter" });
            transferRegistry.addRecipeTransferHandler((IRecipeTransferHandler)new CarpenterRecipeTransferHandler(), "forestry.carpenter");
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.carpenter));
        }
        if (ModuleFactory.machineEnabled("centrifuge")) {
            registry.addRecipes((Collection)CentrifugeRecipeMaker.getCentrifugeRecipe(), "forestry.centrifuge");
            registry.addRecipeClickArea((Class)GuiCentrifuge.class, 38, 22, 38, 14, new String[] { "forestry.centrifuge" });
            registry.addRecipeClickArea((Class)GuiCentrifuge.class, 38, 54, 38, 14, new String[] { "forestry.centrifuge" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.centrifuge), new String[] { "forestry.centrifuge" });
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.centrifuge));
        }
        if (ModuleFactory.machineEnabled("fabricator")) {
            registry.addRecipes((Collection)FabricatorRecipeMaker.getFabricatorRecipes(), "forestry.fabricator");
            registry.addRecipeClickArea((Class)GuiFabricator.class, 121, 53, 18, 18, new String[] { "forestry.fabricator" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.fabricator), new String[] { "forestry.fabricator" });
            transferRegistry.addRecipeTransferHandler((IRecipeTransferHandler)new FabricatorRecipeTransferHandler(), "forestry.fabricator");
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.fabricator));
        }
        if (ModuleFactory.machineEnabled("fermenter")) {
            registry.addRecipes((Collection)FermenterRecipeMaker.getFermenterRecipes(FactoryJeiPlugin.jeiHelpers.getStackHelper()), "forestry.fermenter");
            registry.addRecipeClickArea((Class)GuiFermenter.class, 72, 40, 32, 18, new String[] { "forestry.fermenter" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.fermenter), new String[] { "forestry.fermenter" });
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.fermenter));
        }
        if (ModuleFactory.machineEnabled("moistener")) {
            registry.addRecipes((Collection)MoistenerRecipeMaker.getMoistenerRecipes(), "forestry.moistener");
            registry.addRecipeClickArea((Class)GuiMoistener.class, 123, 35, 19, 21, new String[] { "forestry.moistener" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.moistener), new String[] { "forestry.moistener" });
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.moistener));
        }
        if (ModuleFactory.machineEnabled("rainmaker")) {
            registry.addRecipes((Collection)RainmakerRecipeMaker.getRecipes(), "forestry.rainmaker");
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.rainmaker), new String[] { "forestry.rainmaker" });
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.rainmaker));
        }
        if (ModuleFactory.machineEnabled("squeezer")) {
            registry.addRecipes((Collection)SqueezerRecipeMaker.getSqueezerRecipes(), "forestry.squeezer");
            registry.addRecipes((Collection)SqueezerRecipeMaker.getSqueezerContainerRecipes(registry.getIngredientRegistry()), "forestry.squeezer");
            registry.addRecipeClickArea((Class)GuiSqueezer.class, 76, 41, 43, 16, new String[] { "forestry.squeezer" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.squeezer), new String[] { "forestry.squeezer" });
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.squeezer));
        }
        if (ModuleFactory.machineEnabled("still")) {
            registry.addRecipes((Collection)StillRecipeMaker.getStillRecipes(), "forestry.still");
            registry.addRecipeClickArea((Class)GuiStill.class, 73, 17, 33, 57, new String[] { "forestry.still" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)blocks.still), new String[] { "forestry.still" });
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.still));
        }
        if (ModuleFactory.machineEnabled("raintank")) {
            JeiUtil.addDescription(registry, blocks.raintank);
        }
        else {
            FactoryJeiPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)blocks.raintank));
        }
    }
    
    private static class ForestryAdvancedGuiHandler implements IAdvancedGuiHandler<GuiForestry>
    {
        public Class<GuiForestry> getGuiContainerClass() {
            return GuiForestry.class;
        }
        
        @Nullable
        public List<Rectangle> getGuiExtraAreas(final GuiForestry guiContainer) {
            return guiContainer.getExtraGuiAreas();
        }
        
        @Nullable
        public Object getIngredientUnderMouse(final GuiForestry guiContainer, final int mouseX, final int mouseY) {
            return guiContainer.getFluidStackAtPosition(mouseX, mouseY);
        }
    }
}
