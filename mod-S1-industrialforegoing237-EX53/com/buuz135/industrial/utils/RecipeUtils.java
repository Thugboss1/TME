// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import java.util.TreeSet;
import com.google.gson.GsonBuilder;
import java.util.Iterator;
import java.util.Collection;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.List;
import java.io.IOException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Arrays;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.HashMap;
import net.ndrei.teslacorelib.items.MachineCaseItem;
import net.minecraft.item.ItemStack;
import java.io.File;
import java.util.Set;
import com.google.gson.Gson;

public class RecipeUtils
{
    private static final Gson GSON;
    private static final Set<String> USED_OD_NAMES;
    private static File RECIPE_DIR;
    
    private static void setupDir() {
        if (RecipeUtils.RECIPE_DIR == null) {
            RecipeUtils.RECIPE_DIR = new File("../src/main/resources/assets/industrialforegoing/recipes/");
        }
    }
    
    public static void addShapedRecipe(final ItemStack result, final Object... components) {
        setupDir();
        if (!RecipeUtils.RECIPE_DIR.exists() || result.func_190926_b()) {
            return;
        }
        boolean hasGeneratedFrameRecipe = false;
        for (int i = 0; i < components.length; ++i) {
            if (components[i].equals(MachineCaseItem.INSTANCE)) {
                hasGeneratedFrameRecipe = true;
                addShapedRecipe(result, "_enderio", generateOptionalJson("enderio", "useEnderIOFrames"), replaceFrameWith(new FakeItemStack("enderio:item_material", 0), components));
                addShapedRecipe(result, "_thermal", generateOptionalJson("thermalexpansion", "useTEFrames"), replaceFrameWith(new FakeItemStack("thermalexpansion:frame", 0), components));
                addShapedRecipe(result, "", generateOptionalJson("industrialforegoing", "useOriginalFrames"), components);
                addShapedRecipe(result, "_mekanism", generateOptionalJson("mekanism", "useMekanismFrames"), replaceFrameWith(new FakeItemStack("mekanism:basicblock", 8), components));
                break;
            }
        }
        if (!hasGeneratedFrameRecipe) {
            addShapedRecipe(result, "", new HashMap<String, Object>(), components);
        }
    }
    
    private static Map<String, Object> generateOptionalJson(final String modID, final String configValueName) {
        final Map<String, Object> objectMap = new HashMap<String, Object>();
        objectMap.put("conditions", Arrays.asList(ImmutableMap.of((Object)"type", (Object)"forge:and", (Object)"values", (Object)Arrays.asList(ImmutableMap.of((Object)"type", (Object)"forge:mod_loaded", (Object)"modid", (Object)modID), ImmutableMap.of((Object)"type", (Object)"industrialforegoing:configuration_value", (Object)"value", (Object)configValueName)))));
        return objectMap;
    }
    
    private static Object[] replaceFrameWith(final Object item, final Object... components) {
        final Object[] objects = Arrays.copyOf(components, components.length);
        for (int i = 0; i < objects.length; ++i) {
            if (objects[i].equals(MachineCaseItem.INSTANCE)) {
                objects[i] = item;
            }
        }
        return objects;
    }
    
    public static void addShapedRecipe(final ItemStack result, final String nameExtra, final Map<String, Object> json, final Object... components) {
        setupDir();
        if (!RecipeUtils.RECIPE_DIR.exists() || result.func_190926_b()) {
            return;
        }
        final List<String> pattern = new ArrayList<String>();
        int i;
        for (i = 0; i < components.length && components[i] instanceof String; ++i) {
            pattern.add((String)components[i]);
        }
        json.put("pattern", pattern);
        boolean isOreDict = false;
        final Map<String, Map<String, Object>> key = new HashMap<String, Map<String, Object>>();
        Character curKey = null;
        while (i < components.length) {
            final Object o = components[i];
            if (o instanceof Character) {
                if (curKey != null) {
                    throw new IllegalArgumentException("Provided two char keys in a row");
                }
                curKey = (Character)o;
            }
            else {
                if (curKey == null) {
                    throw new IllegalArgumentException("Providing object without a char key");
                }
                if (o instanceof String) {
                    isOreDict = true;
                }
                key.put(Character.toString(curKey), serializeItem(o));
                curKey = null;
            }
            ++i;
        }
        json.put("key", key);
        json.put("type", isOreDict ? "forge:ore_shaped" : "minecraft:crafting_shaped");
        json.put("result", serializeItem(result));
        final String suffix = result.func_77973_b().func_77614_k() ? ("_" + result.func_77952_i()) : "";
        final File f = new File(RecipeUtils.RECIPE_DIR, result.func_77973_b().getRegistryName().func_110623_a() + suffix + nameExtra + ".json");
        try (final FileWriter w = new FileWriter(f)) {
            RecipeUtils.GSON.toJson((Object)json, (Appendable)w);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void addShapelessRecipe(final ItemStack result, final Object... components) {
        addShapelessRecipe("", result, components);
    }
    
    public static void addShapelessRecipe(final String name, final ItemStack result, final Object... components) {
        setupDir();
        if (!RecipeUtils.RECIPE_DIR.exists() || result.func_190926_b()) {
            return;
        }
        for (int i = 0; i < components.length; ++i) {
            if (components[i].equals(MachineCaseItem.INSTANCE)) {
                components[i] = "IFCORE";
            }
        }
        final Map<String, Object> json = new HashMap<String, Object>();
        boolean isOreDict = false;
        final List<Map<String, Object>> ingredients = new ArrayList<Map<String, Object>>();
        for (final Object o : components) {
            if (o instanceof String) {
                isOreDict = true;
            }
            ingredients.add(serializeItem(o));
        }
        json.put("ingredients", ingredients);
        json.put("type", isOreDict ? "forge:ore_shapeless" : "minecraft:crafting_shapeless");
        json.put("result", serializeItem(result));
        final String suffix = result.func_77973_b().func_77614_k() ? ("_" + result.func_77952_i()) : "";
        final File f = new File(RecipeUtils.RECIPE_DIR, result.func_77973_b().getRegistryName().func_110623_a() + suffix + (name.isEmpty() ? "" : ("_" + name)) + ".json");
        try (final FileWriter w = new FileWriter(f)) {
            RecipeUtils.GSON.toJson((Object)json, (Appendable)w);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private static Map<String, Object> serializeItem(final Object thing) {
        if (thing instanceof FakeItemStack) {
            final FakeItemStack stack = (FakeItemStack)thing;
            final Map<String, Object> ret = new HashMap<String, Object>();
            ret.put("item", stack.name);
            ret.put("data", stack.meta);
            return ret;
        }
        if (thing instanceof Item) {
            return serializeItem(new ItemStack((Item)thing));
        }
        if (thing instanceof Block) {
            return serializeItem(new ItemStack((Block)thing));
        }
        if (thing instanceof ItemStack) {
            final ItemStack stack2 = (ItemStack)thing;
            final Map<String, Object> ret = new HashMap<String, Object>();
            ret.put("item", stack2.func_77973_b().getRegistryName().toString());
            if (stack2.func_77973_b().func_77614_k() || stack2.func_77952_i() != 0) {
                ret.put("data", stack2.func_77952_i());
            }
            if (stack2.func_190916_E() > 1) {
                ret.put("count", stack2.func_190916_E());
            }
            if (stack2.func_77942_o()) {
                throw new IllegalArgumentException("nbt not implemented");
            }
            return ret;
        }
        else {
            if (thing instanceof String) {
                final Map<String, Object> ret2 = new HashMap<String, Object>();
                RecipeUtils.USED_OD_NAMES.add((String)thing);
                ret2.put("item", "#" + ((String)thing).toUpperCase(Locale.ROOT));
                return ret2;
            }
            throw new IllegalArgumentException("Not a block, item, stack, or od name");
        }
    }
    
    public static void generateConstants() {
        if (!RecipeUtils.RECIPE_DIR.exists()) {
            return;
        }
        final List<Map<String, Object>> json = new ArrayList<Map<String, Object>>();
        for (final String s : RecipeUtils.USED_OD_NAMES) {
            final Map<String, Object> entry = new HashMap<String, Object>();
            entry.put("name", s.toUpperCase(Locale.ROOT));
            entry.put("ingredient", ImmutableMap.of((Object)"type", (Object)"forge:ore_dict", (Object)"ore", (Object)s));
            json.add(entry);
        }
        Map<String, Object> entry2 = new HashMap<String, Object>();
        entry2.put("name", "IFWITHER");
        entry2.put("ingredient", ImmutableMap.of((Object)"item", (Object)"minecraft:nether_star", (Object)"data", (Object)0));
        json.add(entry2);
        entry2 = new HashMap<String, Object>();
        entry2.put("name", "IFWITHER");
        entry2.put("conditions", Arrays.asList(ImmutableMap.of((Object)"type", (Object)"industrialforegoing:configuration_value", (Object)"value", (Object)"machines.wither_builder.HCWither")));
        entry2.put("ingredient", ImmutableMap.of((Object)"item", (Object)"minecraft:skull", (Object)"data", (Object)1));
        json.add(entry2);
        json.addAll(createOreConditionItem("TIER3", "ingotTin", "minecraft:coal_block"));
        json.addAll(createOreConditionItem("TIER4", "ingotCopper", "minecraft:red_sandstone"));
        json.addAll(createOreConditionItem("TIER5", "ingotBronze", "minecraft:glowstone"));
        json.addAll(createOreConditionItem("TIER6", "ingotSilver", "minecraft:iron_block"));
        json.addAll(createOreConditionItem("TIER10", "ingotPlatinum", "minecraft:prismarine_shard"));
        try (final FileWriter w = new FileWriter(new File(RecipeUtils.RECIPE_DIR, "_constants.json"))) {
            RecipeUtils.GSON.toJson((Object)json, (Appendable)w);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static List<Map<String, Object>> createOreConditionItem(final String name, final String oreDict, final String defaultItem) {
        final Map<String, Object> def = new HashMap<String, Object>();
        def.put("name", name);
        def.put("ingredient", ImmutableMap.of((Object)"item", (Object)defaultItem, (Object)"data", (Object)0));
        final Map<String, Object> ore = new HashMap<String, Object>();
        ore.put("name", name);
        ore.put("conditions", Arrays.asList(ImmutableMap.of((Object)"type", (Object)"teslacorelib:ore_dict", (Object)"ore", (Object)oreDict)));
        ore.put("ingredient", ImmutableMap.of((Object)"type", (Object)"forge:ore_dict", (Object)"ore", (Object)oreDict));
        return (List<Map<String, Object>>)Arrays.asList(def, ore);
    }
    
    static {
        GSON = new GsonBuilder().setPrettyPrinting().create();
        USED_OD_NAMES = new TreeSet<String>();
        RecipeUtils.RECIPE_DIR = null;
    }
    
    private static class FakeItemStack
    {
        private String name;
        private int meta;
        
        public FakeItemStack(final String name, final int meta) {
            this.name = name;
            this.meta = meta;
        }
    }
}
