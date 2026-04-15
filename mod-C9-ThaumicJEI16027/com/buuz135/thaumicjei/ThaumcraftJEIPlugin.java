// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei;

import net.minecraft.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import java.io.FileWriter;
import com.google.gson.GsonBuilder;
import com.google.common.collect.Maps;
import java.util.Iterator;
import com.buuz135.thaumicjei.gui.FocalManipulatorAdvancedGuiHandler;
import com.buuz135.thaumicjei.gui.ResearchTableAdvancedGuiHandler;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.Arrays;
import com.google.gson.JsonSyntaxException;
import java.io.FileNotFoundException;
import java.util.Comparator;
import java.util.function.Predicate;
import java.util.Objects;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import java.util.List;
import thaumcraft.api.aspects.Aspect;
import java.io.Reader;
import java.io.FileReader;
import com.google.gson.Gson;
import java.io.File;
import com.buuz135.thaumicjei.config.ThaumicConfig;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import thaumcraft.api.crafting.IArcaneRecipe;
import java.util.function.Function;
import net.minecraft.item.crafting.CraftingManager;
import thaumcraft.api.crafting.InfusionRecipe;
import thaumcraft.api.crafting.CrucibleRecipe;
import thaumcraft.api.crafting.IThaumcraftRecipe;
import thaumcraft.api.ThaumcraftApi;
import java.util.ArrayList;
import thaumcraft.common.container.ContainerArcaneWorkbench;
import thaumcraft.client.gui.GuiArcaneWorkbench;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.Collection;
import com.buuz135.thaumicjei.ingredient.AspectIngredientRender;
import com.buuz135.thaumicjei.ingredient.AspectListIngredientHelper;
import com.buuz135.thaumicjei.ingredient.AspectIngredientFactory;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import net.minecraft.item.Item;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.HashMap;
import mezz.jei.api.IJeiRuntime;
import com.buuz135.thaumicjei.category.AspectCompoundCategory;
import com.buuz135.thaumicjei.category.AspectFromItemStackCategory;
import com.buuz135.thaumicjei.category.InfusionCategory;
import com.buuz135.thaumicjei.category.CrucibleCategory;
import com.buuz135.thaumicjei.category.ArcaneWorkbenchCategory;
import thaumcraft.api.aspects.AspectList;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ThaumcraftJEIPlugin implements IModPlugin
{
    private static final String ASPECT_PATH;
    public static final IIngredientType<AspectList> ASPECT_LIST;
    public static ArcaneWorkbenchCategory arcaneWorkbenchCategory;
    public static CrucibleCategory crucibleCategory;
    public static InfusionCategory infusionCategory;
    public static AspectFromItemStackCategory aspectFromItemStackCategory;
    public static AspectCompoundCategory aspectCompoundCategory;
    public static IJeiRuntime runtime;
    public static HashMap<IRecipeWrapper, String> recipes;
    public static Thread aspectCacheThread;
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        subtypeRegistry.useNbtForSubtypes(new Item[] { Item.func_111206_d("thaumcraft:crystal_essence") });
        subtypeRegistry.useNbtForSubtypes(new Item[] { Item.func_111206_d("thaumcraft:phial") });
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
        registry.register((IIngredientType)ThaumcraftJEIPlugin.ASPECT_LIST, (Collection)AspectIngredientFactory.create(), (IIngredientHelper)new AspectListIngredientHelper(), (IIngredientRenderer)new AspectIngredientRender());
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        ThaumcraftJEIPlugin.arcaneWorkbenchCategory = new ArcaneWorkbenchCategory(registry.getJeiHelpers().getGuiHelper());
        ThaumcraftJEIPlugin.crucibleCategory = new CrucibleCategory(registry.getJeiHelpers().getGuiHelper());
        ThaumcraftJEIPlugin.infusionCategory = new InfusionCategory();
        ThaumcraftJEIPlugin.aspectFromItemStackCategory = new AspectFromItemStackCategory();
        ThaumcraftJEIPlugin.aspectCompoundCategory = new AspectCompoundCategory(registry.getJeiHelpers().getGuiHelper());
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)ThaumcraftJEIPlugin.arcaneWorkbenchCategory, (IRecipeCategory)ThaumcraftJEIPlugin.crucibleCategory, (IRecipeCategory)ThaumcraftJEIPlugin.infusionCategory, (IRecipeCategory)ThaumcraftJEIPlugin.aspectCompoundCategory, (IRecipeCategory)ThaumcraftJEIPlugin.aspectFromItemStackCategory });
    }
    
    public void register(final IModRegistry registry) {
        registry.addRecipeCatalyst((Object)new ItemStack(Block.func_149684_b(new ResourceLocation("thaumcraft", "arcane_workbench").toString())), new String[] { ThaumcraftJEIPlugin.arcaneWorkbenchCategory.getUid() });
        registry.addRecipeClickArea((Class)GuiArcaneWorkbench.class, 108, 56, 32, 32, new String[] { ThaumcraftJEIPlugin.arcaneWorkbenchCategory.getUid() });
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((Class)ContainerArcaneWorkbench.class, ThaumcraftJEIPlugin.arcaneWorkbenchCategory.getUid(), 1, 9, 16, 36);
        registry.addRecipeCatalyst((Object)new ItemStack(Block.func_149684_b(new ResourceLocation("thaumcraft", "crucible").toString())), new String[] { ThaumcraftJEIPlugin.crucibleCategory.getUid() });
        registry.addRecipeCatalyst((Object)new ItemStack(Block.func_149684_b(new ResourceLocation("thaumcraft", "infusion_matrix").toString())), new String[] { ThaumcraftJEIPlugin.infusionCategory.getUid() });
        final List<CrucibleCategory.CrucibleWrapper> crucibleWrappers = new ArrayList<CrucibleCategory.CrucibleWrapper>();
        final List<InfusionCategory.InfusionWrapper> infusionWrappers = new ArrayList<InfusionCategory.InfusionWrapper>();
        for (final ResourceLocation string : ThaumcraftApi.getCraftingRecipes().keySet()) {
            final IThaumcraftRecipe recipe = ThaumcraftApi.getCraftingRecipes().get(string);
            if (recipe instanceof CrucibleRecipe) {
                crucibleWrappers.add(new CrucibleCategory.CrucibleWrapper((CrucibleRecipe)recipe));
            }
            if (recipe instanceof InfusionRecipe && ((InfusionRecipe)recipe).getRecipeInput() != null && ((InfusionRecipe)recipe).recipeOutput != null) {
                infusionWrappers.add(new InfusionCategory.InfusionWrapper((InfusionRecipe)recipe));
            }
        }
        registry.addRecipes((Collection)CraftingManager.field_193380_a.func_148742_b().stream().map(CraftingManager.field_193380_a::func_82594_a).filter(iRecipe -> iRecipe instanceof IArcaneRecipe).map(iRecipe -> new ArcaneWorkbenchCategory.ArcaneWorkbenchWrapper((IArcaneRecipe)iRecipe)).collect(Collectors.toList()), ThaumcraftJEIPlugin.arcaneWorkbenchCategory.getUid());
        registry.addRecipes((Collection)crucibleWrappers, ThaumcraftJEIPlugin.crucibleCategory.getUid());
        registry.addRecipes((Collection)infusionWrappers, ThaumcraftJEIPlugin.infusionCategory.getUid());
        registry.addRecipeCatalyst((Object)new ItemStack(Item.func_111206_d(new ResourceLocation("thaumcraft", "thaumonomicon").toString())), new String[] { ThaumcraftJEIPlugin.aspectFromItemStackCategory.getUid() });
        if (ThaumicConfig.enableAspectFromItemStacks) {
            final File aspectFile = new File(ThaumcraftJEIPlugin.ASPECT_PATH);
            if (ThaumcraftJEIPlugin.aspectCacheThread == null && (!aspectFile.exists() || ThaumicConfig.alwaysRecreateAspectFromItemStackFile)) {
                (ThaumcraftJEIPlugin.aspectCacheThread = new Thread(() -> {
                    ThaumicJEI.LOGGER.info("Starting Aspect ItemStack Thread.");
                    ThaumicJEI.LOGGER.info("Trying to cache " + registry.getIngredientRegistry().getAllIngredients((Class)ItemStack.class).size() + " aspects.");
                    this.createAspectsFile(new ArrayList<ItemStack>(registry.getIngredientRegistry().getAllIngredients((Class)ItemStack.class)));
                    ThaumicJEI.LOGGER.info("Finished Aspect ItemStack Thread.");
                    return;
                }, "ThaumicJEI Aspect Cache")).start();
            }
            if (aspectFile.exists()) {
                try {
                    final long time = System.currentTimeMillis();
                    final AspectCache[] aspectCaches = (AspectCache[])new Gson().fromJson((Reader)new FileReader(aspectFile), (Class)AspectCache[].class);
                    final List<AspectFromItemStackCategory.AspectFromItemStackWrapper> wrappers = new ArrayList<AspectFromItemStackCategory.AspectFromItemStackWrapper>();
                    for (final AspectCache aspectCache : aspectCaches) {
                        final Aspect aspect = Aspect.getAspect(aspectCache.aspect);
                        if (aspect != null) {
                            final List<ItemStack> items = (List<ItemStack>)aspectCache.items.stream().map(s -> {
                                try {
                                    return JsonToNBT.func_180713_a(s);
                                }
                                catch (final NBTException e3) {
                                    e3.printStackTrace();
                                    return null;
                                }
                            }).filter(Objects::nonNull).map(compound -> {
                                try {
                                    final short trueCount = compound.func_74765_d("Count");
                                    if (trueCount <= 0) {
                                        return ItemStack.field_190927_a;
                                    }
                                    else {
                                        if (trueCount > 127) {
                                            compound.func_74774_a("Count", (byte)127);
                                        }
                                        final ItemStack itemStack = new ItemStack(compound);
                                        itemStack.func_190920_e((int)trueCount);
                                        return itemStack;
                                    }
                                }
                                catch (final ClassCastException ex) {
                                    return ItemStack.field_190927_a;
                                }
                            }).filter(stack -> !stack.func_190926_b()).sorted(Comparator.comparing((Function<? super Object, ? extends Comparable>)ItemStack::func_190916_E).reversed()).collect(Collectors.toList());
                            for (int start = 0; start < items.size(); start += 36) {
                                wrappers.add(new AspectFromItemStackCategory.AspectFromItemStackWrapper(new AspectList().add(aspect, 1), items.subList(start, Math.min(start + 36, items.size()))));
                            }
                        }
                    }
                    registry.addRecipes((Collection)wrappers, ThaumcraftJEIPlugin.aspectFromItemStackCategory.getUid());
                    ThaumicJEI.LOGGER.info("Parsed aspect file in " + (System.currentTimeMillis() - time) + "ms");
                }
                catch (final FileNotFoundException e) {
                    e.printStackTrace();
                }
                catch (final JsonSyntaxException e2) {
                    e2.printStackTrace();
                }
            }
        }
        registry.addRecipeCatalyst((Object)new ItemStack(Item.func_111206_d(new ResourceLocation("thaumcraft", "thaumonomicon").toString())), new String[] { ThaumcraftJEIPlugin.aspectCompoundCategory.getUid() });
        final List<AspectCompoundCategory.AspectCompoundWrapper> compoundWrappers = new ArrayList<AspectCompoundCategory.AspectCompoundWrapper>();
        for (final Aspect aspect2 : Aspect.getCompoundAspects()) {
            compoundWrappers.add(new AspectCompoundCategory.AspectCompoundWrapper(aspect2));
        }
        registry.addRecipes((Collection)compoundWrappers, ThaumcraftJEIPlugin.aspectCompoundCategory.getUid());
        registry.addIngredientInfo((List)Arrays.asList(new ItemStack(Item.func_111206_d(new ResourceLocation("thaumcraft", "salis_mundus").toString())), new ItemStack(Item.func_111206_d(new ResourceLocation("thaumcraft", "crystal_essence").toString()))), VanillaTypes.ITEM, new String[] { "To create Salis Mundis, take 3 Vis Crystals of different types and combine them with Redstone Dust by crafting them with a flint and a bowl." });
        registry.addIngredientInfo((Object)new ItemStack(Item.func_111206_d(new ResourceLocation("thaumcraft", "triple_meat_treat").toString())), (Class)ItemStack.class, new String[] { "To create the Triple Meat Treat, take 3 different kinds of meat nuggets (produced by cooking meat in the Infernal Furnace) and mix them with sugar." });
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new ResearchTableAdvancedGuiHandler() });
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new FocalManipulatorAdvancedGuiHandler() });
    }
    
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
        ThaumcraftJEIPlugin.runtime = jeiRuntime;
        CraftingManager.field_193380_a.func_148742_b().stream().map(CraftingManager.field_193380_a::func_82594_a).filter(iRecipe -> iRecipe instanceof IArcaneRecipe && jeiRuntime.getRecipeRegistry().getRecipeWrapper((Object)iRecipe, "minecraft.crafting") != null).forEach(iRecipe -> jeiRuntime.getRecipeRegistry().hideRecipe(jeiRuntime.getRecipeRegistry().getRecipeWrapper((Object)iRecipe, "minecraft.crafting")));
        ThaumcraftJEIPlugin.recipes.clear();
        for (final String uuid : new String[] { ThaumcraftJEIPlugin.arcaneWorkbenchCategory.getUid(), ThaumcraftJEIPlugin.crucibleCategory.getUid(), ThaumcraftJEIPlugin.infusionCategory.getUid() }) {
            jeiRuntime.getRecipeRegistry().getRecipeWrappers(jeiRuntime.getRecipeRegistry().getRecipeCategory(uuid)).forEach(o -> {
                ThaumcraftJEIPlugin.recipes.put((IRecipeWrapper)o, uuid);
                if (ThaumicConfig.hideRecipesIfMissingResearch) {
                    jeiRuntime.getRecipeRegistry().hideRecipe((IRecipeWrapper)o, uuid);
                }
                return;
            });
        }
    }
    
    public void createAspectsFile(final Collection<ItemStack> items) {
        final List<String> blacklist = Arrays.asList(ThaumicConfig.blacklistedFromAspectChecking);
        final int prevAmount = items.size();
        ItemStack stack = null;
        items.removeIf(stack -> blacklist.contains(stack.func_77973_b().getRegistryName().toString()));
        ThaumicJEI.LOGGER.info("Removed " + (prevAmount - items.size()) + " items that are blacklisted");
        int cachedAmount = 0;
        long lastTimeChecked = System.currentTimeMillis();
        final HashMap<Aspect, AspectCache> aspectCacheHashMap = Maps.newHashMap();
        final Iterator<ItemStack> iterator = items.iterator();
        while (iterator.hasNext()) {
            stack = iterator.next();
            final AspectList list = new AspectList(stack);
            if (list.size() > 0) {
                for (final Aspect aspect : list.getAspects()) {
                    final ItemStack clone = stack.func_77946_l();
                    clone.func_190920_e(Math.max(list.getAmount(aspect), 1));
                    final AspectCache cache = aspectCacheHashMap.getOrDefault(aspect, new AspectCache(aspect.getTag()));
                    final NBTTagCompound nbtTagCompound = clone.serializeNBT();
                    nbtTagCompound.func_74777_a("Count", (short)clone.func_190916_E());
                    cache.items.add(nbtTagCompound.toString());
                    aspectCacheHashMap.put(aspect, cache);
                }
            }
            ++cachedAmount;
            if (lastTimeChecked + 5000L < System.currentTimeMillis()) {
                lastTimeChecked = System.currentTimeMillis();
                ThaumicJEI.LOGGER.info("ItemStack Aspect checking at " + 100 * cachedAmount / items.size() + "%");
            }
        }
        try {
            final File output = new File(ThaumcraftJEIPlugin.ASPECT_PATH);
            output.createNewFile();
            final Gson gson = new GsonBuilder().setPrettyPrinting().create();
            final FileWriter writer = new FileWriter(output);
            gson.toJson((Object)aspectCacheHashMap.values(), (Appendable)writer);
            writer.close();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    static {
        ASPECT_PATH = "." + File.separator + "config" + File.separator + "thaumicjei_itemstack_aspects.json";
        ASPECT_LIST = (() -> AspectList.class);
        ThaumcraftJEIPlugin.recipes = new HashMap<IRecipeWrapper, String>();
    }
    
    private class AspectCache
    {
        private String aspect;
        private List<String> items;
        
        public AspectCache() {
            this.items = new ArrayList<String>();
        }
        
        public AspectCache(final ThaumcraftJEIPlugin thaumcraftJEIPlugin, final String aspect) {
            this(thaumcraftJEIPlugin);
            this.aspect = aspect;
        }
    }
}
