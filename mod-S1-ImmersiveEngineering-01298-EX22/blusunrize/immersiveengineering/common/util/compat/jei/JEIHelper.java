// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei;

import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import mezz.jei.api.IJeiRuntime;
import java.util.Iterator;
import blusunrize.immersiveengineering.client.gui.GuiAutoWorkbench;
import blusunrize.immersiveengineering.client.gui.GuiModWorkbench;
import blusunrize.immersiveengineering.client.gui.GuiMixer;
import blusunrize.immersiveengineering.client.gui.GuiArcFurnace;
import blusunrize.immersiveengineering.client.gui.GuiRefinery;
import blusunrize.immersiveengineering.client.gui.GuiFermenter;
import blusunrize.immersiveengineering.client.gui.GuiSqueezer;
import blusunrize.immersiveengineering.client.gui.GuiBlastFurnace;
import blusunrize.immersiveengineering.client.gui.GuiAlloySmelter;
import blusunrize.immersiveengineering.client.gui.GuiCokeOven;
import com.google.common.collect.Collections2;
import blusunrize.immersiveengineering.api.crafting.IJEIRecipe;
import java.util.Collection;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.util.IELogger;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import mezz.jei.api.recipe.IRecipeWrapper;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.client.gui.GuiFluidSorter;
import mezz.jei.api.gui.IGhostIngredientHandler;
import blusunrize.immersiveengineering.client.gui.GuiIEContainerBase;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategory;
import blusunrize.immersiveengineering.common.util.compat.jei.mixer.MixerRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.bottlingmachine.BottlingMachineRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.BottlingMachineRecipe;
import blusunrize.immersiveengineering.common.crafting.ArcRecyclingRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.arcfurnace.ArcFurnaceRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.refinery.RefineryRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.fermenter.FermenterRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.FermenterRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.squeezer.SqueezerRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.workbench.WorkbenchRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.crusher.CrusherRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.metalpress.MetalPressRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.blastfurnace.BlastFurnaceFuelCategory;
import blusunrize.immersiveengineering.common.util.compat.jei.blastfurnace.BlastFurnaceRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.alloysmelter.AlloySmelterRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.AlloyRecipe;
import blusunrize.immersiveengineering.common.util.compat.jei.cokeoven.CokeOvenRecipeCategory;
import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import blusunrize.immersiveengineering.common.IEContent;
import mezz.jei.api.ISubtypeRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import mezz.jei.api.gui.ITooltipCallback;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEIHelper implements IModPlugin
{
    public static IJeiHelpers jeiHelpers;
    public static IModRegistry modRegistry;
    public static IDrawable slotDrawable;
    public static ITooltipCallback fluidTooltipCallback;
    Map<Class, IERecipeCategory> categories;
    
    public JEIHelper() {
        this.categories = new LinkedHashMap<Class, IERecipeCategory>();
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        subtypeRegistry.registerSubtypeInterpreter(Item.func_150898_a((Block)IEContent.blockConveyor), itemStack -> {
            if (!itemStack.func_190926_b() && ItemNBTHelper.hasKey(itemStack, "conveyorType")) {
                return ItemNBTHelper.getString(itemStack, "conveyorType");
            }
            return "";
        });
        subtypeRegistry.registerSubtypeInterpreter((Item)IEContent.itemBullet, itemStack -> {
            if (!itemStack.func_190926_b() && itemStack.func_77960_j() == 2 && ItemNBTHelper.hasKey(itemStack, "bullet")) {
                return ItemNBTHelper.getString(itemStack, "bullet");
            }
            return "";
        });
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        JEIHelper.jeiHelpers = registry.getJeiHelpers();
        final IGuiHelper guiHelper = JEIHelper.jeiHelpers.getGuiHelper();
        JEIHelper.slotDrawable = (IDrawable)guiHelper.getSlotDrawable();
        this.categories.put(CokeOvenRecipe.class, new CokeOvenRecipeCategory(guiHelper));
        this.categories.put(AlloyRecipe.class, new AlloySmelterRecipeCategory(guiHelper));
        this.categories.put(BlastFurnaceRecipe.class, new BlastFurnaceRecipeCategory(guiHelper));
        this.categories.put(BlastFurnaceRecipe.BlastFurnaceFuel.class, new BlastFurnaceFuelCategory(guiHelper));
        this.categories.put(MetalPressRecipe.class, new MetalPressRecipeCategory(guiHelper));
        this.categories.put(CrusherRecipe.class, new CrusherRecipeCategory(guiHelper));
        this.categories.put(BlueprintCraftingRecipe.class, new WorkbenchRecipeCategory(guiHelper));
        this.categories.put(SqueezerRecipe.class, new SqueezerRecipeCategory(guiHelper));
        this.categories.put(FermenterRecipe.class, new FermenterRecipeCategory(guiHelper));
        this.categories.put(RefineryRecipe.class, new RefineryRecipeCategory(guiHelper));
        this.categories.put(ArcFurnaceRecipe.class, ArcFurnaceRecipeCategory.getDefault(guiHelper));
        this.categories.put(ArcRecyclingRecipe.class, ArcFurnaceRecipeCategory.getRecycling(guiHelper));
        this.categories.put(BottlingMachineRecipe.class, new BottlingMachineRecipeCategory(guiHelper));
        this.categories.put(MixerRecipe.class, new MixerRecipeCategory(guiHelper));
        registry.addRecipeCategories((IRecipeCategory[])this.categories.values().toArray(new IRecipeCategory[0]));
    }
    
    public void register(final IModRegistry registryIn) {
        JEIHelper.modRegistry = registryIn;
        JEIHelper.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack(IEContent.blockCrop, 1, 32767));
        JEIHelper.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Item)IEContent.itemFakeIcons, 1, 32767));
        JEIHelper.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)IEContent.blockStoneDevice, 1, 32767));
        JEIHelper.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)IEContent.blockMetalMultiblock, 1, 32767));
        JEIHelper.modRegistry.getRecipeTransferRegistry().addRecipeTransferHandler((IRecipeTransferHandler)new AssemblerRecipeTransferHandler(), "minecraft.crafting");
        JEIHelper.modRegistry.addGhostIngredientHandler((Class)GuiIEContainerBase.class, (IGhostIngredientHandler)new IEGhostItemHandler());
        JEIHelper.modRegistry.addGhostIngredientHandler((Class)GuiFluidSorter.class, (IGhostIngredientHandler)new FluidSorterGhostHandler());
        JEIHelper.modRegistry.addRecipeCatalyst((Object)new ItemStack((Block)IEContent.blockMetalMultiblock, 1, BlockTypes_MetalMultiblock.ASSEMBLER.getMeta()), new String[] { "minecraft.crafting" });
        for (final IERecipeCategory<Object, IRecipeWrapper> cat : this.categories.values()) {
            cat.addCatalysts(registryIn);
            JEIHelper.modRegistry.handleRecipes((Class)cat.getRecipeClass(), (IRecipeWrapperFactory)cat, cat.getRecipeCategoryUid());
        }
        IELogger.info((Object)"Adding recipes to JEI!!");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(CokeOvenRecipe.recipeList), "ie.cokeoven");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(AlloyRecipe.recipeList), "ie.alloysmelter");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(BlastFurnaceRecipe.recipeList), "ie.blastfurnace");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(BlastFurnaceRecipe.blastFuels), "ie.blastfurnace.fuel");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter(MetalPressRecipe.recipeList.values(), IJEIRecipe::listInJEI)), "ie.metalPress");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter((Collection)CrusherRecipe.recipeList, IJEIRecipe::listInJEI)), "ie.crusher");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter(BlueprintCraftingRecipe.recipeList.values(), IJEIRecipe::listInJEI)), "ie.workbench");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter((Collection)SqueezerRecipe.recipeList, IJEIRecipe::listInJEI)), "ie.squeezer");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter((Collection)FermenterRecipe.recipeList, IJEIRecipe::listInJEI)), "ie.fermenter");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter((Collection)RefineryRecipe.recipeList, IJEIRecipe::listInJEI)), "ie.refinery");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter((Collection)ArcFurnaceRecipe.recipeList, input -> input instanceof ArcRecyclingRecipe && input.listInJEI())), "ie.arcFurnace.recycling");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter((Collection)ArcFurnaceRecipe.recipeList, input -> !(input instanceof ArcRecyclingRecipe) && input.listInJEI())), "ie.arcFurnace");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter((Collection)BottlingMachineRecipe.recipeList, input -> input.listInJEI())), "ie.bottlingMachine");
        JEIHelper.modRegistry.addRecipes((Collection)new ArrayList(Collections2.filter((Collection)MixerRecipe.recipeList, input -> input.listInJEI())), "ie.mixer");
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiCokeOven.class, 58, 36, 11, 13, new String[] { "ie.cokeoven" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiAlloySmelter.class, 84, 35, 22, 16, new String[] { "ie.alloysmelter" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiBlastFurnace.class, 76, 35, 22, 15, new String[] { "ie.blastfurnace", "ie.blastfurnace.fuel" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiSqueezer.class, 110, 19, 20, 51, new String[] { "ie.squeezer" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiFermenter.class, 110, 19, 20, 51, new String[] { "ie.fermenter" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiRefinery.class, 83, 36, 20, 13, new String[] { "ie.refinery" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiArcFurnace.class, 81, 38, 23, 35, new String[] { "ie.arcFurnace", "ie.arcFurnace.recycling" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiMixer.class, 76, 11, 58, 47, new String[] { "ie.mixer" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiModWorkbench.class, 4, 41, 53, 18, new String[] { "ie.workbench" });
        JEIHelper.modRegistry.addRecipeClickArea((Class)GuiAutoWorkbench.class, 90, 12, 39, 37, new String[] { "ie.workbench" });
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
    }
    
    private IERecipeCategory getFactory(final Class recipeClass) {
        IERecipeCategory factory = this.categories.get(recipeClass);
        if (factory == null && recipeClass != Object.class) {
            factory = this.getFactory(recipeClass.getSuperclass());
        }
        return factory;
    }
    
    static {
        JEIHelper.fluidTooltipCallback = (ITooltipCallback)new IEFluidTooltipCallback();
    }
}
