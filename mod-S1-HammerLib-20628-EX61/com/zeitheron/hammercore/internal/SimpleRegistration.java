// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal;

import java.util.Iterator;
import java.util.function.Consumer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.lang.reflect.ParameterizedType;
import com.zeitheron.hammercore.annotations.RecipeRegister;
import net.minecraft.world.World;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.api.ITileBlock;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.api.blocks.INoBlockstate;
import com.zeitheron.hammercore.api.blocks.IBlockItemRegisterListener;
import com.zeitheron.hammercore.api.INoItemBlock;
import net.minecraft.item.ItemBlock;
import com.zeitheron.hammercore.internal.blocks.IItemBlock;
import com.zeitheron.hammercore.api.multipart.BlockMultipartProvider;
import com.zeitheron.hammercore.internal.init.ItemsHC;
import com.zeitheron.hammercore.utils.IRegisterListener;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import com.zeitheron.hammercore.annotations.RegisterIf;
import com.zeitheron.hammercore.utils.SoundObject;
import com.zeitheron.hammercore.utils.ReflectionUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import com.zeitheron.hammercore.annotations.PreRegisterHook;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.crafting.ShapelessRecipes;
import java.util.Map;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreIngredient;
import net.minecraft.block.Block;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.Item;
import com.google.common.collect.Maps;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import java.util.function.Supplier;
import java.util.List;

public class SimpleRegistration
{
    private static final List<Supplier<List<IRecipe>>> RECIPE_GENERATORS;
    
    public static ShapedRecipes parseShapedRecipe(final ItemStack stack, final Object... recipeComponents) {
        final ModContainer mc = Loader.instance().activeModContainer();
        final String name = ((mc != null) ? mc.getModId() : "hammercore") + ":" + stack.func_77977_a();
        String s = "";
        int i = 0;
        int j = 0;
        int k = 0;
        if (recipeComponents[i] instanceof String[]) {
            final String[] array;
            final String[] astring = array = (String[])recipeComponents[i++];
            for (final String s2 : array) {
                ++k;
                j = s2.length();
                s += s2;
            }
        }
        else {
            while (recipeComponents[i] instanceof String) {
                final String s3 = (String)recipeComponents[i++];
                ++k;
                j = s3.length();
                s += s3;
            }
        }
        final Map<Character, Ingredient> map = Maps.newHashMap();
        while (i < recipeComponents.length) {
            final Character character = (Character)recipeComponents[i];
            Ingredient ingr = null;
            if (recipeComponents[i + 1] instanceof Item) {
                ingr = Ingredient.func_193367_a((Item)recipeComponents[i + 1]);
            }
            else if (recipeComponents[i + 1] instanceof Block) {
                ingr = Ingredient.func_193367_a(Item.func_150898_a((Block)recipeComponents[i + 1]));
            }
            else if (recipeComponents[i + 1] instanceof ItemStack) {
                ingr = Ingredient.func_193369_a(new ItemStack[] { ((ItemStack)recipeComponents[i + 1]).func_77946_l() });
            }
            else if (recipeComponents[i + 1] instanceof ItemStack[]) {
                final ItemStack[] items = ((ItemStack[])recipeComponents[i + 1]).clone();
                for (int l = 0; l < items.length; ++l) {
                    items[l] = items[l].func_77946_l();
                }
                ingr = Ingredient.func_193369_a(items);
            }
            else if (recipeComponents[i + 1] instanceof String) {
                ingr = (Ingredient)new OreIngredient(recipeComponents[i + 1] + "");
            }
            else if (recipeComponents[i + 1] instanceof Ingredient) {
                ingr = (Ingredient)recipeComponents[i + 1];
            }
            map.put(character, ingr);
            i += 2;
        }
        final NonNullList<Ingredient> aitemstack = (NonNullList<Ingredient>)NonNullList.func_191197_a(j * k, (Object)Ingredient.field_193370_a);
        for (int m = 0; m < j * k; ++m) {
            final char c0 = s.charAt(m);
            if (map.containsKey(c0)) {
                aitemstack.set(m, (Object)map.get(c0));
            }
        }
        return new ShapedRecipes(name, j, k, (NonNullList)aitemstack, stack);
    }
    
    public static ShapelessRecipes parseShapelessRecipe(final ItemStack stack, final Object... recipeComponents) {
        final ModContainer mc = Loader.instance().activeModContainer();
        final String name = ((mc != null) ? mc.getModId() : "hammercore") + ":" + stack.func_77977_a();
        final NonNullList<Ingredient> list = (NonNullList<Ingredient>)NonNullList.func_191196_a();
        for (final Object object : recipeComponents) {
            Ingredient ingr = null;
            if (object instanceof Item) {
                ingr = Ingredient.func_193367_a((Item)object);
            }
            else if (object instanceof Block) {
                ingr = Ingredient.func_193367_a(Item.func_150898_a((Block)object));
            }
            else if (object instanceof ItemStack) {
                ingr = Ingredient.func_193369_a(new ItemStack[] { ((ItemStack)object).func_77946_l() });
            }
            else if (object instanceof ItemStack[]) {
                final ItemStack[] items = ((ItemStack[])object).clone();
                for (int l = 0; l < items.length; ++l) {
                    items[l] = items[l].func_77946_l();
                }
                ingr = Ingredient.func_193369_a(items);
            }
            else if (object instanceof String) {
                ingr = (Ingredient)new OreIngredient(object + "");
            }
            else if (object instanceof Ingredient) {
                ingr = (Ingredient)object;
            }
            if (ingr == null) {
                throw new IllegalArgumentException("Invalid shapeless recipe: unknown type " + object.getClass().getName() + "!");
            }
            list.add((Object)ingr);
        }
        return new ShapelessRecipes(name, stack, (NonNullList)list);
    }
    
    public static void registerFieldItemsFrom(final Class<?> owner, final String modid, final CreativeTabs tab) {
        for (final Method m : owner.getDeclaredMethods()) {
            if (m.getAnnotation(PreRegisterHook.class) != null && m.getParameterCount() == 0 && Modifier.isStatic(m.getModifiers())) {
                m.setAccessible(true);
                try {
                    m.invoke(null, new Object[0]);
                }
                catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                    e.printStackTrace();
                }
            }
        }
        final Field[] declaredFields;
        final Field[] fs = declaredFields = owner.getDeclaredFields();
        for (final Field f : declaredFields) {
            if (Item.class.isAssignableFrom(f.getType()) && doRegister(f)) {
                try {
                    f.setAccessible(true);
                    registerItem((Item)f.get(null), modid, tab);
                }
                catch (final Throwable t) {}
            }
        }
    }
    
    public static void disableIf(final boolean statement, final Object instance) {
        if (statement) {
            for (final Field f : ReflectionUtil.getCaller().getDeclaredFields()) {
                if (Modifier.isStatic(f.getModifiers())) {
                    ReflectionUtil.setStaticFinalField(f, null);
                }
            }
        }
    }
    
    public static void registerFieldBlocksFrom(final Class<?> owner, final String modid, final CreativeTabs tab) {
        for (final Method m : owner.getDeclaredMethods()) {
            if (m.getAnnotation(PreRegisterHook.class) != null && m.getParameterCount() == 0 && Modifier.isStatic(m.getModifiers())) {
                m.setAccessible(true);
                try {
                    m.invoke(null, new Object[0]);
                }
                catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                    e.printStackTrace();
                }
            }
        }
        final Field[] declaredFields;
        final Field[] fs = declaredFields = owner.getDeclaredFields();
        for (final Field f : declaredFields) {
            if (Block.class.isAssignableFrom(f.getType()) && doRegister(f)) {
                try {
                    f.setAccessible(true);
                    registerBlock((Block)f.get(null), modid, tab);
                }
                catch (final Throwable t) {}
            }
        }
    }
    
    public static void registerFieldSoundsFrom(final Class<?> owner) {
        for (final Method m : owner.getDeclaredMethods()) {
            if (m.getAnnotation(PreRegisterHook.class) != null && m.getParameterCount() == 0 && Modifier.isStatic(m.getModifiers())) {
                m.setAccessible(true);
                try {
                    m.invoke(null, new Object[0]);
                }
                catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                    e.printStackTrace();
                }
            }
        }
        final Field[] declaredFields;
        final Field[] fs = declaredFields = owner.getDeclaredFields();
        for (final Field f : declaredFields) {
            if (SoundObject.class.isAssignableFrom(f.getType()) && doRegister(f)) {
                try {
                    f.setAccessible(true);
                    registerSound((SoundObject)f.get(null));
                }
                catch (final Throwable t) {}
            }
        }
    }
    
    public static boolean doRegister(final Field f) {
        final RegisterIf statement = f.getAnnotation(RegisterIf.class);
        if (statement != null) {
            final String parse = statement.value();
            final int i;
            final String cls = parse.substring(0, i = parse.lastIndexOf(46));
            final String fld = parse.substring(i + 1);
            try {
                final boolean value = ReflectionUtil.getField(Class.forName(cls), fld).getBoolean(null);
                return statement.invert() ? (!value) : value;
            }
            catch (final IllegalArgumentException | IllegalAccessException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return true;
    }
    
    public static void registerSound(final SoundObject sound) {
        ForgeRegistries.SOUND_EVENTS.register((IForgeRegistryEntry)(sound.sound = (SoundEvent)new SoundEvent(sound.name).setRegistryName(sound.name)));
    }
    
    public static void registerItem(final Item item, final String modid, final CreativeTabs tab) {
        if (item == null) {
            return;
        }
        final String name = item.func_77658_a().substring("item.".length());
        item.setRegistryName(modid, name);
        item.func_77655_b(modid + ":" + name);
        if (tab != null) {
            item.func_77637_a(tab);
        }
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)item);
        if (item instanceof IRegisterListener) {
            ((IRegisterListener)item).onRegistered();
        }
        ItemsHC.items.add(item);
    }
    
    public static void registerBlock(final Block block, final String modid, final CreativeTabs tab) {
        if (block == null) {
            return;
        }
        final String name = block.func_149739_a().substring("tile.".length());
        block.func_149663_c(modid + ":" + name);
        block.func_149647_a(tab);
        Item ib;
        if (block instanceof BlockMultipartProvider) {
            ib = ((BlockMultipartProvider)block).createItem();
        }
        else if (block instanceof IItemBlock) {
            ib = (Item)((IItemBlock)block).getItemBlock();
        }
        else {
            ib = (Item)new ItemBlock(block);
        }
        block.setRegistryName(modid, name);
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)block);
        if (!(block instanceof INoItemBlock)) {
            ForgeRegistries.ITEMS.register(ib.setRegistryName(block.getRegistryName()));
            if (ib instanceof IRegisterListener) {
                ((IRegisterListener)ib).onRegistered();
            }
            if (block instanceof IBlockItemRegisterListener) {
                ((IBlockItemRegisterListener)block).onItemBlockRegistered(ib);
            }
        }
        if (block instanceof IRegisterListener) {
            ((IRegisterListener)block).onRegistered();
        }
        if (block instanceof INoBlockstate) {
            HammerCore.renderProxy.noModel(block);
        }
        if (block instanceof ITileBlock) {
            final Class c = ((ITileBlock)block).getTileClass();
            TileEntity.func_190560_a(modid + ":" + c.getName().substring(c.getName().lastIndexOf(".") + 1).toLowerCase(), c);
        }
        else if (block instanceof ITileEntityProvider) {
            final ITileEntityProvider te = (ITileEntityProvider)block;
            final TileEntity t = te.func_149915_a((World)null, 0);
            if (t != null) {
                final Class c2 = t.getClass();
                TileEntity.func_190560_a(modid + ":" + c2.getName().substring(c2.getName().lastIndexOf(".") + 1).toLowerCase(), c2);
            }
        }
        if (!(block instanceof INoItemBlock)) {
            final Item i = Item.func_150898_a(block);
            if (i instanceof IRegisterListener) {
                ((IRegisterListener)i).onRegistered();
            }
            if (i != null) {
                ItemsHC.items.add(i);
            }
        }
    }
    
    public static void registerConstantRecipes(final Class<?> base) {
        for (final Method m : base.getDeclaredMethods()) {
            final int mod = m.getModifiers();
            if (Modifier.isStatic(mod) && m.getAnnotation(RecipeRegister.class) != null && m.getParameterTypes().length == 1 && List.class.isAssignableFrom(m.getParameterTypes()[0])) {
                Type type = m.getParameters()[0].getParameterizedType();
                if (type instanceof ParameterizedType) {
                    type = ((ParameterizedType)type).getActualTypeArguments()[0];
                    if (Class.class.isAssignableFrom(type.getClass()) && IRecipe.class.getName().equals(type.getTypeName())) {
                        m.setAccessible(true);
                        final Method $ = m;
                        SimpleRegistration.RECIPE_GENERATORS.add(() -> {
                            final List<IRecipe> recipes = new ArrayList<IRecipe>();
                            try {
                                $.invoke(null, recipes);
                            }
                            catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                                e.printStackTrace();
                            }
                            return recipes;
                        });
                    }
                }
            }
        }
    }
    
    public static void $addRegisterRecipes(final Consumer<IRecipe> registry) {
        for (final Supplier<List<IRecipe>> recipes : SimpleRegistration.RECIPE_GENERATORS) {
            recipes.get().forEach(registry);
        }
    }
    
    static {
        RECIPE_GENERATORS = new ArrayList<Supplier<List<IRecipe>>>();
    }
}
