// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import javax.annotation.Nonnull;
import java.util.Iterator;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.ingredients.VanillaTypes;
import com.zuxelus.energycontrol.gui.GuiKitAssembler;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.containers.ContainerKitAssembler;
import java.util.Collection;
import com.zuxelus.energycontrol.recipes.KitAssemblerRecipe;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class CrossJEI implements IModPlugin
{
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new KitAssemblerRecipeCategory(registry.getJeiHelpers().getGuiHelper()) });
    }
    
    public void register(final IModRegistry registry) {
        registry.addRecipes((Collection)KitAssemblerRecipe.getRecipes(), "energycontrol:kit_assembler");
        registry.handleRecipes((Class)KitAssemblerRecipe.class, recipe -> new KitAssemblerRecipeWrapper(recipe), "energycontrol:kit_assembler");
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((Class)ContainerKitAssembler.class, "energycontrol:kit_assembler", 1, 3, 6, 36);
        registry.addRecipeCatalyst((Object)new ItemStack(ModItems.blockKitAssembler), new String[] { "energycontrol:kit_assembler" });
        registry.addRecipeClickArea((Class)GuiKitAssembler.class, 87, 35, 22, 15, new String[] { "energycontrol:kit_assembler" });
        this.registerBlock(registry, ModItems.blockLight, "ec.jei.blockLightWhite");
        registry.addIngredientInfo((Object)new ItemStack(ModItems.blockLight, 1, 2), VanillaTypes.ITEM, new String[] { I18n.func_135052_a("ec.jei.blockLightOrange", new Object[0]) });
        this.registerBlock(registry, ModItems.blockHowlerAlarm, "ec.jei.blockHowlerAlarm");
        this.registerBlock(registry, ModItems.blockIndustrialAlarm, "ec.jei.blockIndustrialAlarm");
        this.registerBlock(registry, ModItems.blockThermalMonitor, "ec.jei.blockThermalMonitor");
        this.registerBlock(registry, ModItems.blockInfoPanel, "ec.jei.blockInfoPanel");
        this.registerBlock(registry, ModItems.blockInfoPanelExtender, "ec.jei.blockInfoPanelExtender");
        this.registerBlock(registry, ModItems.blockInfoPanelAdvanced, "ec.jei.blockInfoPanelAdvanced");
        this.registerBlock(registry, ModItems.blockInfoPanelAdvancedExtender, "ec.jei.blockInfoPanelAdvancedExtender");
        this.registerBlock(registry, ModItems.blockHoloPanel, "ec.jei.blockHoloPanel");
        this.registerBlock(registry, ModItems.blockRangeTrigger, "ec.jei.blockRangeTrigger");
        this.registerBlock(registry, ModItems.blockRemoteThermo, "ec.jei.blockRemoteThermo");
        this.registerBlock(registry, ModItems.blockAverageCounter, "ec.jei.blockAverageCounter");
        this.registerBlock(registry, ModItems.blockEnergyCounter, "ec.jei.blockEnergyCounter");
        this.registerBlock(registry, ModItems.blockKitAssembler, "ec.jei.blockKitAssembler");
        this.registerBlock(registry, ModItems.blockAfsu, "ec.jei.blockAFSU");
        this.registerItem(registry, ModItems.itemAFB, 0, "ec.jei.itemAFB");
        this.registerItem(registry, ModItems.itemCardHolder, 0, "ec.jei.itemCardHolder");
        this.registerItem(registry, ModItems.itemPortablePanel, 0, "ec.jei.itemPortablePanel");
        this.registerItem(registry, ModItems.itemUpgrade, 1, "ec.jei.upgradeColor");
        this.registerItem(registry, ModItems.itemUpgrade, 0, "ec.jei.upgradeRange");
        this.registerItem(registry, ModItems.itemUpgrade, 2, "ec.jei.upgradeTouch");
        this.registerItem(registry, ModItems.itemKit, 10, "ec.jei.kitAppEng");
        this.registerItem(registry, ModItems.itemKit, 11, "ec.jei.kitBigReactors");
        this.registerItem(registry, ModItems.itemKit, 1, "ec.jei.kitCounter");
        this.registerItem(registry, ModItems.itemKit, 12, "ec.jei.kitDraconic");
        this.registerItem(registry, ModItems.itemKit, 0, "ec.jei.kitEnergy");
        this.registerItem(registry, ModItems.itemKit, 13, "ec.jei.kitGalacticraft");
        this.registerItem(registry, ModItems.itemKit, 2, "ec.jei.kitLiquid");
        this.registerItem(registry, ModItems.itemKit, 3, "ec.jei.kitLiquidAdv");
        this.registerItem(registry, ModItems.itemKit, 6, "ec.jei.kitToggle");
        for (final Integer key : ItemCardMain.getCardIds()) {
            if (key != 18 && key != 19) {
                this.registerItem(registry, ModItems.itemCard, key, "ec.jei.cards");
            }
        }
    }
    
    private void registerBlock(@Nonnull final IModRegistry registry, final Block block, final String name) {
        if (block != null) {
            registry.addIngredientInfo((Object)new ItemStack(block), VanillaTypes.ITEM, new String[] { I18n.func_135052_a(name, new Object[0]) });
        }
    }
    
    private void registerItem(@Nonnull final IModRegistry registry, final Item item, final int meta, final String name) {
        if (item != null) {
            registry.addIngredientInfo((Object)new ItemStack(item, 1, meta), VanillaTypes.ITEM, new String[] { I18n.func_135052_a(name, new Object[0]) });
        }
    }
}
