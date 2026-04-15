// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.util;

import java.util.logging.Level;
import java.util.logging.Logger;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.client.resources.I18n;
import java.util.Map;
import java.lang.reflect.InvocationTargetException;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.WeightedItemStack;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.common.ForgeHooks;
import java.util.List;
import net.minecraft.util.WeightedRandom;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class CraftTweakerHacks
{
    private static final Field OREDICTIONARY_IDTOSTACK;
    private static final Field OREDICTIONARY_IDTOSTACKUN;
    private static final Field SEEDENTRY_SEED;
    private static final Constructor<? extends WeightedRandom.Item> SEEDENTRY_CONSTRUCTOR;
    
    private CraftTweakerHacks() {
    }
    
    public static List<WeightedRandom.Item> getSeeds() {
        return getPrivateStaticObject(ForgeHooks.class, "seedList");
    }
    
    public static List<NonNullList<ItemStack>> getOreIdStacks() {
        try {
            return (List)CraftTweakerHacks.OREDICTIONARY_IDTOSTACK.get(null);
        }
        catch (final IllegalAccessException ex) {
            CraftTweakerAPI.logError("ERROR - could not load ore dictionary stacks!");
            return null;
        }
    }
    
    public static List<NonNullList<ItemStack>> getOreIdStacksUn() {
        try {
            return (List)CraftTweakerHacks.OREDICTIONARY_IDTOSTACKUN.get(null);
        }
        catch (final IllegalAccessException ex) {
            CraftTweakerAPI.logError("ERROR - could not load ore dictionary stacks!");
            return null;
        }
    }
    
    public static ItemStack getSeedEntrySeed(final Object entry) {
        try {
            return (ItemStack)CraftTweakerHacks.SEEDENTRY_SEED.get(entry);
        }
        catch (final IllegalAccessException ex) {
            CraftTweakerAPI.logError("could not get SeedEntry seed");
            return null;
        }
    }
    
    public static WeightedRandom.Item constructSeedEntry(final WeightedItemStack stack) {
        try {
            return (WeightedRandom.Item)CraftTweakerHacks.SEEDENTRY_CONSTRUCTOR.newInstance(CraftTweakerMC.getItemStack(stack.getStack()), (int)stack.getPercent());
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException ex) {
            CraftTweakerAPI.logError("could not construct SeedEntry");
            return null;
        }
    }
    
    public static Map<String, String> getTranslations() {
        return getPrivateObject(getPrivateStaticObject(I18n.class, "localizedName", "field_74839_a"), "languageList", "field_74816_c");
    }
    
    public static <T> T getPrivateObject(final Object object, final String... names) {
        final Class<?> cls = object.getClass();
        final int length = names.length;
        int i = 0;
        while (i < length) {
            final String name = names[i];
            try {
                final Field field = cls.getDeclaredField(name);
                field.setAccessible(true);
                return (T)field.get(object);
            }
            catch (final NoSuchFieldException | SecurityException | IllegalAccessException ex) {
                ++i;
                continue;
            }
            break;
        }
        return null;
    }
    
    public static <T> T getPrivateStaticObject(final Class<?> cls, final String... names) {
        final int length = names.length;
        int i = 0;
        while (i < length) {
            final String name = names[i];
            try {
                final Field field = cls.getDeclaredField(name);
                field.setAccessible(true);
                return (T)field.get(null);
            }
            catch (final NoSuchFieldException | SecurityException | IllegalAccessException ex) {
                ++i;
                continue;
            }
            break;
        }
        return null;
    }
    
    private static Field getField(final Class<?> cls, final String... names) {
        final int length = names.length;
        int i = 0;
        while (i < length) {
            final String name = names[i];
            try {
                final Field field = cls.getDeclaredField(name);
                field.setAccessible(true);
                return field;
            }
            catch (final NoSuchFieldException | SecurityException ex) {
                ++i;
                continue;
            }
            break;
        }
        return null;
    }
    
    static {
        OREDICTIONARY_IDTOSTACK = getField(OreDictionary.class, "idToStack");
        OREDICTIONARY_IDTOSTACKUN = getField(OreDictionary.class, "idToStackUn");
        Class<? extends WeightedRandom.Item> forgeSeedEntry = null;
        try {
            forgeSeedEntry = (Class<? extends WeightedRandom.Item>)Class.forName("net.minecraftforge.common.ForgeHooks$SeedEntry");
        }
        catch (final ClassNotFoundException ex2) {}
        SEEDENTRY_SEED = getField(forgeSeedEntry, "seed");
        Constructor<? extends WeightedRandom.Item> seedEntryConstructor = null;
        try {
            seedEntryConstructor = forgeSeedEntry.getConstructor(ItemStack.class, Integer.TYPE);
            seedEntryConstructor.setAccessible(true);
        }
        catch (final NoSuchMethodException | SecurityException ex) {
            Logger.getLogger(CraftTweakerHacks.class.getName()).log(Level.SEVERE, null, ex);
        }
        SEEDENTRY_CONSTRUCTOR = seedEntryConstructor;
    }
}
