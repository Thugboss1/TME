// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.integration.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import mezz.jei.api.recipe.transfer.IRecipeTransferRegistry;
import cofh.redstoneflux.api.IEnergyContainerItem;
import com.brandon3055.draconicevolution.items.armor.WyvernArmor;
import com.brandon3055.brandonscore.items.ItemEnergyBase;
import com.brandon3055.draconicevolution.api.itemupgrade.IUpgradableItem;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import java.awt.Rectangle;
import net.minecraft.client.gui.inventory.GuiContainer;
import com.brandon3055.draconicevolution.api.IJEIClearence;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import java.util.Collection;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import net.minecraft.inventory.Container;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.inventory.Slot;
import com.brandon3055.draconicevolution.inventory.ContainerDraconiumChest;
import mezz.jei.api.recipe.transfer.IRecipeTransferInfo;
import com.brandon3055.draconicevolution.client.gui.GuiDraconiumChest;
import com.brandon3055.draconicevolution.client.gui.GuiFusionCraftingCore;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import com.brandon3055.draconicevolution.utils.LogHelper;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import mezz.jei.api.ISubtypeRegistry;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class DEJEIPlugin implements IModPlugin
{
    public static IJeiHelpers jeiHelpers;
    public static IJeiRuntime jeiRuntime;
    public static List<ItemStack> iUpgradables;
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new FusionRecipeCategory(registry.getJeiHelpers().getGuiHelper()) });
    }
    
    public void register(final IModRegistry registry) {
        LogHelper.dev((Object)"Register JEI");
        DEJEIPlugin.jeiHelpers = registry.getJeiHelpers();
        registry.handleRecipes((Class)EIOSpawnerRecipesWrapper.class, recipe -> recipe, "minecraft.crafting");
        registry.handleRecipes((Class)IFusionRecipe.class, FusionRecipeWrapper::new, "DraconicEvolution.Fusion");
        if (DEFeatures.fusionCraftingCore.isBlockEnabled()) {
            registry.addRecipeCatalyst((Object)new ItemStack((Block)DEFeatures.fusionCraftingCore), new String[] { "DraconicEvolution.Fusion" });
        }
        if (DEFeatures.draconiumChest.isBlockEnabled()) {
            registry.addRecipeCatalyst((Object)new ItemStack((Block)DEFeatures.draconiumChest), new String[] { "minecraft.crafting" });
            registry.addRecipeCatalyst((Object)new ItemStack((Block)DEFeatures.draconiumChest), new String[] { "minecraft.smelting" });
        }
        registry.addRecipeClickArea((Class)GuiFusionCraftingCore.class, 81, 45, 18, 22, new String[] { "DraconicEvolution.Fusion" });
        registry.addRecipeClickArea((Class)GuiDraconiumChest.class, 394, 216, 22, 15, new String[] { "minecraft.crafting" });
        registry.addRecipeClickArea((Class)GuiDraconiumChest.class, 140, 202, 15, 22, new String[] { "minecraft.smelting" });
        this.hideFeature(DEFeatures.chaosCrystal);
        this.hideFeature(DEFeatures.placedItem);
        this.hideFeature(DEFeatures.invisECoreBlock);
        this.hideFeature(DEFeatures.chaosShardAtmos);
        final IRecipeTransferRegistry recipeTransferRegistry = registry.getRecipeTransferRegistry();
        recipeTransferRegistry.addRecipeTransferHandler((IRecipeTransferInfo)new IRecipeTransferInfo<ContainerDraconiumChest>() {
            public Class<ContainerDraconiumChest> getContainerClass() {
                return ContainerDraconiumChest.class;
            }
            
            public String getRecipeCategoryUid() {
                return "minecraft.crafting";
            }
            
            public boolean canHandle(final ContainerDraconiumChest container) {
                return true;
            }
            
            public List<Slot> getRecipeSlots(final ContainerDraconiumChest container) {
                final List<Slot> slots = new ArrayList<Slot>();
                for (final Slot slot : container.field_75151_b) {
                    if (slot.field_75222_d >= 268 && slot.field_75222_d <= 276) {
                        slots.add(slot);
                    }
                }
                return slots;
            }
            
            public List<Slot> getInventorySlots(final ContainerDraconiumChest container) {
                final List<Slot> slots = new ArrayList<Slot>();
                for (final Slot slot : container.field_75151_b) {
                    if ((slot.field_75222_d >= 0 && slot.field_75222_d < 260) || slot.field_75222_d > 275) {
                        slots.add(slot);
                    }
                }
                LogHelper.dev((Object)("Inventory Slots: " + slots));
                return slots;
            }
        });
        registry.addRecipes((Collection)RecipeManager.FUSION_REGISTRY.getRecipes());
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new IAdvancedGuiHandler() {
                public Class getGuiContainerClass() {
                    return IJEIClearence.class;
                }
                
                @Nullable
                public List<Rectangle> getGuiExtraAreas(final GuiContainer guiContainer) {
                    if (guiContainer instanceof IJEIClearence) {
                        return ((IJEIClearence)guiContainer).getGuiExtraAreas();
                    }
                    return new ArrayList<Rectangle>();
                }
                
                @Nullable
                public Object getIngredientUnderMouse(final GuiContainer guiContainer, final int mouseX, final int mouseY) {
                    return null;
                }
            } });
        final Item borkedSpawner = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("enderio:item_broken_spawner"));
        if (borkedSpawner != null) {
            final List<EIOSpawnerRecipesWrapper> wrappers = new ArrayList<EIOSpawnerRecipesWrapper>();
            wrappers.add(new EIOSpawnerRecipesWrapper(DEJEIPlugin.jeiHelpers.getGuiHelper(), DEFeatures.draconicCore, borkedSpawner));
            wrappers.add(new EIOSpawnerRecipesWrapper(DEJEIPlugin.jeiHelpers.getGuiHelper(), DEFeatures.wyvernCore, borkedSpawner));
            wrappers.add(new EIOSpawnerRecipesWrapper(DEJEIPlugin.jeiHelpers.getGuiHelper(), DEFeatures.awakenedCore, borkedSpawner));
            wrappers.add(new EIOSpawnerRecipesWrapper(DEJEIPlugin.jeiHelpers.getGuiHelper(), DEFeatures.chaoticCore, borkedSpawner));
            registry.addRecipes((Collection)wrappers);
        }
        DEJEIPlugin.iUpgradables.clear();
        for (final ItemStack stack : registry.getIngredientRegistry().getIngredients((Class)ItemStack.class)) {
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IUpgradableItem) {
                if ((stack.func_77973_b() instanceof ItemEnergyBase || stack.func_77973_b() instanceof WyvernArmor) && ((IEnergyContainerItem)stack.func_77973_b()).getEnergyStored(stack) == 0) {
                    continue;
                }
                LogHelper.dev((Object)("Add Upgradable: " + stack));
                DEJEIPlugin.iUpgradables.add(stack);
            }
        }
    }
    
    private void hideFeature(final Object feature) {
        if (ModFeatureParser.isEnabled(feature)) {
            if (feature instanceof Item) {
                DEJEIPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Item)feature));
            }
            else if (feature instanceof Block) {
                DEJEIPlugin.jeiHelpers.getIngredientBlacklist().addIngredientToBlacklist((Object)new ItemStack((Block)feature));
            }
        }
    }
    
    public void onRuntimeAvailable(final IJeiRuntime iJeiRuntime) {
        DEJEIPlugin.jeiRuntime = iJeiRuntime;
    }
    
    public static void reloadJEI() {
    }
    
    static {
        DEJEIPlugin.jeiHelpers = null;
        DEJEIPlugin.jeiRuntime = null;
        DEJEIPlugin.iUpgradables = new ArrayList<ItemStack>();
    }
}
