// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide;

import net.minecraftforge.common.brewing.IBrewingRecipe;
import amerifrance.guideapi.page.PageText;
import amerifrance.guideapi.page.PageItemStack;
import org.apache.commons.lang3.StringUtils;
import de.teamlapen.lib.VampLib;
import de.teamlapen.vampirism.core.ModItems;
import java.util.ArrayList;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import javax.annotation.Nullable;
import amerifrance.guideapi.api.IRecipeRenderer;
import de.teamlapen.vampirism.modcompat.guide.pages.AlchemicalCauldronRecipePage;
import de.teamlapen.vampirism.modcompat.guide.pages.PageRecipe;
import de.teamlapen.vampirism.modcompat.guide.pages.ShapelessWeaponTableRecipeRenderer;
import de.teamlapen.vampirism.inventory.ShapelessHunterWeaponRecipe;
import de.teamlapen.vampirism.modcompat.guide.pages.ShapedWeaponTableRecipeRenderer;
import de.teamlapen.vampirism.inventory.ShapedHunterWeaponRecipe;
import amerifrance.guideapi.page.PageBrewingRecipe;
import amerifrance.guideapi.page.PageFurnaceRecipe;
import amerifrance.guideapi.page.PageIRecipe;
import com.google.common.base.Preconditions;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.common.brewing.BrewingRecipe;
import java.util.Map;
import net.minecraft.item.crafting.FurnaceRecipes;
import de.teamlapen.vampirism.inventory.HunterWeaponCraftingManager;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;
import de.teamlapen.vampirism.inventory.AlchemicalCauldronCraftingManager;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.Collection;
import de.teamlapen.vampirism.VampirismMod;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.modcompat.guide.pages.PageHolderWithLinks;
import com.google.common.collect.Lists;
import amerifrance.guideapi.api.IPage;
import java.util.List;
import de.teamlapen.lib.lib.util.UtilLib;

public class GuideHelper
{
    public static String append(final String... unlocalized) {
        final StringBuilder s = new StringBuilder();
        for (final String u : unlocalized) {
            s.append(UtilLib.translate(u)).append("\n\n");
        }
        return s.toString();
    }
    
    public static List<IPage> addLinks(final List<IPage> pages, final Object... links) {
        final List<PageHolderWithLinks> linkPages = Lists.newArrayList();
        for (final IPage p : pages) {
            linkPages.add(new PageHolderWithLinks(p));
        }
        for (final Object l : links) {
            if (l instanceof ResourceLocation) {
                for (final PageHolderWithLinks p2 : linkPages) {
                    p2.addLink((ResourceLocation)l);
                }
            }
            else if (l instanceof EntryAbstract) {
                for (final PageHolderWithLinks p2 : linkPages) {
                    p2.addLink((EntryAbstract)l);
                }
            }
            else if (l instanceof PageHolderWithLinks.URLLink) {
                for (final PageHolderWithLinks p2 : linkPages) {
                    p2.addLink((PageHolderWithLinks.URLLink)l);
                }
            }
            else {
                VampirismMod.log.w("GuideHelper", "Given link object cannot be linked %s", l);
            }
        }
        pages.clear();
        pages.addAll((Collection<? extends IPage>)linkPages);
        return pages;
    }
    
    public static IRecipe getRecipeForOutput(final ItemStack stack) {
        for (final IRecipe recipe : ForgeRegistries.RECIPES) {
            if (checkRecipeOutput(recipe, stack, true)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static IAlchemicalCauldronRecipe getAlchemicalCauldronRecipeForOutput(final ItemStack stack) {
        for (final IAlchemicalCauldronRecipe recipe : AlchemicalCauldronCraftingManager.getInstance().getRecipes()) {
            if (checkOutput(recipe.getOutput(), stack, true)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static IHunterWeaponRecipe getWeaponTableRecipeForOutput(final ItemStack stack) {
        for (final IHunterWeaponRecipe recipe : HunterWeaponCraftingManager.getInstance().getRecipes()) {
            if (checkRecipeOutput(recipe, stack, true)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static ItemStack getFurnaceRecipe(final ItemStack stack) {
        for (final Map.Entry<ItemStack, ItemStack> e : FurnaceRecipes.func_77602_a().func_77599_b().entrySet()) {
            if (stack.func_77969_a((ItemStack)e.getValue())) {
                return e.getKey();
            }
        }
        return null;
    }
    
    public static BrewingRecipe getBrewingRecipe(final ItemStack stack) {
        return (BrewingRecipe)BrewingRecipeRegistry.getRecipes().stream().filter(iBrewingRecipe -> iBrewingRecipe instanceof BrewingRecipe && ItemStack.func_77989_b(((BrewingRecipe)iBrewingRecipe).getOutput(), stack)).findFirst().orElse(null);
    }
    
    private static boolean checkRecipeOutput(final IRecipe recipe, final ItemStack stack, final boolean checkNBT) {
        if (recipe != null) {
            final ItemStack resultStack = recipe.func_77571_b();
            return checkOutput(resultStack, stack, checkNBT);
        }
        return false;
    }
    
    private static boolean checkRecipeOutput(final IHunterWeaponRecipe recipe, final ItemStack stack, final boolean checkNBT) {
        if (recipe != null) {
            final ItemStack resultStack = recipe.getRecipeOutput();
            return checkOutput(resultStack, stack, checkNBT);
        }
        return false;
    }
    
    private static boolean checkOutput(final ItemStack resultStack, final ItemStack stack, final boolean checkNBT) {
        return !stack.func_190926_b() && !resultStack.func_190926_b() && resultStack.func_77973_b() == stack.func_77973_b() && resultStack.func_77952_i() == stack.func_77952_i() && (!checkNBT || (resultStack.func_77978_p() == null && stack.func_77978_p() == null) || (resultStack.func_77978_p() != null && resultStack.func_77978_p().equals((Object)stack.func_77978_p())));
    }
    
    @Nullable
    public static IPage getRecipePage(final ItemStack stack, final RECIPE_TYPE type) {
        try {
            switch (type) {
                case WORKBENCH: {
                    final IRecipe r = (IRecipe)Preconditions.checkNotNull((Object)getRecipeForOutput(stack));
                    return (IPage)new PageIRecipe(r);
                }
                case FURNACE: {
                    final ItemStack s = (ItemStack)Preconditions.checkNotNull((Object)getFurnaceRecipe(stack));
                    return (IPage)new PageFurnaceRecipe(s);
                }
                case BREWING_STAND: {
                    final BrewingRecipe b = (BrewingRecipe)Preconditions.checkNotNull((Object)getBrewingRecipe(stack));
                    return (IPage)new PageBrewingRecipe(b);
                }
                case WEAPON_TABLE: {
                    final IHunterWeaponRecipe r2 = (IHunterWeaponRecipe)Preconditions.checkNotNull((Object)getWeaponTableRecipeForOutput(stack));
                    IRecipeRenderer renderer = null;
                    if (r2 instanceof ShapedHunterWeaponRecipe) {
                        renderer = (IRecipeRenderer)new ShapedWeaponTableRecipeRenderer((ShapedHunterWeaponRecipe)r2);
                    }
                    else if (r2 instanceof ShapelessHunterWeaponRecipe) {
                        renderer = (IRecipeRenderer)new ShapelessWeaponTableRecipeRenderer((ShapelessHunterWeaponRecipe)r2);
                    }
                    Preconditions.checkNotNull((Object)renderer);
                    return (IPage)new PageRecipe(r2, renderer);
                }
                case ALCHEMICAL_CAULDRON: {
                    final IAlchemicalCauldronRecipe r3 = (IAlchemicalCauldronRecipe)Preconditions.checkNotNull((Object)getAlchemicalCauldronRecipeForOutput(stack));
                    return (IPage)new AlchemicalCauldronRecipePage(r3);
                }
                default: {
                    throw new IllegalArgumentException("Type unknown " + type);
                }
            }
        }
        catch (final NullPointerException e) {
            return null;
        }
    }
    
    public static void addArmorWithTier(final Map<ResourceLocation, EntryAbstract> entries, final String name, final IItemWithTier helmet, final IItemWithTier chest, final IItemWithTier legs, final IItemWithTier boots, final RECIPE_TYPE recipeType) {
        final List<Object> craftable = new ArrayList<Object>();
        for (final IItemWithTier.TIER t : IItemWithTier.TIER.values()) {
            craftable.add(ModItems.createStack(helmet, t));
            craftable.add(RECIPE_TYPE.WEAPON_TABLE);
            craftable.add(ModItems.createStack(chest, t));
            craftable.add(RECIPE_TYPE.WEAPON_TABLE);
            craftable.add(ModItems.createStack(legs, t));
            craftable.add(RECIPE_TYPE.WEAPON_TABLE);
            craftable.add(ModItems.createStack(boots, t));
            craftable.add(RECIPE_TYPE.WEAPON_TABLE);
        }
        final ItemInfoBuilder builder = new ItemInfoBuilder(ModItems.createStack(helmet, IItemWithTier.TIER.NORMAL), false);
        builder.setName(name).ignoreMissingRecipes().craftableStacks(craftable).customName();
        builder.build(entries);
    }
    
    public static ItemInfoBuilder addItemWithTier(final IItemWithTier item, final RECIPE_TYPE recipeType) {
        final List<Object> craftable = new ArrayList<Object>();
        for (final IItemWithTier.TIER t : IItemWithTier.TIER.values()) {
            craftable.add(ModItems.createStack(item, t));
            craftable.add(recipeType);
        }
        final ItemInfoBuilder builder = new ItemInfoBuilder(ModItems.createStack(item, IItemWithTier.TIER.NORMAL), false);
        builder.craftableStacks(craftable).ignoreMissingRecipes();
        return builder;
    }
    
    public static List<IPage> pagesForLongText(final String locText, final ItemStack stack, int pageLength) {
        final List<IPage> pageList = new ArrayList<IPage>();
        final List<String> lines = new ArrayList<String>(VampLib.proxy.listFormattedStringToWidth(locText, 115));
        final List<String> page1 = (lines.size() > pageLength) ? lines.subList(0, pageLength) : lines;
        pageList.add((IPage)new PageItemStack(StringUtils.join((Iterable)page1, "\n"), stack));
        page1.clear();
        pageLength += 5;
        while (lines.size() > 0) {
            final List<String> page2 = (lines.size() > pageLength) ? lines.subList(0, pageLength) : lines;
            pageList.add((IPage)new PageText(StringUtils.join((Iterable)page2, "\n")));
            page2.clear();
        }
        return pageList;
    }
    
    public static List<IPage> pagesForLongText(final String locText, final ItemStack stack) {
        return pagesForLongText(locText, stack, 8);
    }
    
    public static List<IPage> pagesForLongText(final String s, final int pageLength) {
        final List<IPage> pageList = new ArrayList<IPage>();
        final List<String> lines = new ArrayList<String>(VampLib.proxy.listFormattedStringToWidth(s, 115));
        while (lines.size() > 0) {
            final List<String> page = (lines.size() > pageLength) ? lines.subList(0, pageLength) : lines;
            pageList.add((IPage)new PageText(StringUtils.join((Iterable)page, "\n")));
            page.clear();
        }
        return pageList;
    }
    
    public static List<IPage> pagesForLongText(final String s) {
        return pagesForLongText(s, 13);
    }
    
    public enum RECIPE_TYPE
    {
        WORKBENCH, 
        FURNACE, 
        WEAPON_TABLE, 
        ALCHEMICAL_CAULDRON, 
        BREWING_STAND;
    }
}
