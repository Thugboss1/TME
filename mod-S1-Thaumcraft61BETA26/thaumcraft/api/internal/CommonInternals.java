// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.internal;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import thaumcraft.api.aspects.AspectList;
import java.util.concurrent.ConcurrentHashMap;
import thaumcraft.api.crafting.IThaumcraftRecipe;
import thaumcraft.api.ThaumcraftApi;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;

public class CommonInternals
{
    public static HashMap<String, ResourceLocation> jsonLocs;
    public static ArrayList<ThaumcraftApi.EntityTags> scanEntities;
    public static HashMap<ResourceLocation, IThaumcraftRecipe> craftingRecipeCatalog;
    public static HashMap<ResourceLocation, Object> craftingRecipeCatalogFake;
    public static ArrayList<ThaumcraftApi.SmeltBonus> smeltingBonus;
    public static ConcurrentHashMap<Integer, AspectList> objectTags;
    public static HashMap<Object, Integer> warpMap;
    public static HashMap<String, ItemStack> seedList;
    
    public static IThaumcraftRecipe getCatalogRecipe(final ResourceLocation key) {
        return CommonInternals.craftingRecipeCatalog.get(key);
    }
    
    public static Object getCatalogRecipeFake(final ResourceLocation key) {
        return CommonInternals.craftingRecipeCatalogFake.get(key);
    }
    
    public static int generateUniqueItemstackId(final ItemStack stack) {
        final ItemStack sc = stack.func_77946_l();
        sc.func_190920_e(1);
        final String ss = sc.serializeNBT().toString();
        return ss.hashCode();
    }
    
    public static int generateUniqueItemstackIdStripped(final ItemStack stack) {
        final ItemStack sc = stack.func_77946_l();
        sc.func_190920_e(1);
        sc.func_77982_d((NBTTagCompound)null);
        final String ss = sc.serializeNBT().toString();
        return ss.hashCode();
    }
    
    static {
        CommonInternals.jsonLocs = new HashMap<String, ResourceLocation>();
        CommonInternals.scanEntities = new ArrayList<ThaumcraftApi.EntityTags>();
        CommonInternals.craftingRecipeCatalog = new HashMap<ResourceLocation, IThaumcraftRecipe>();
        CommonInternals.craftingRecipeCatalogFake = new HashMap<ResourceLocation, Object>();
        CommonInternals.smeltingBonus = new ArrayList<ThaumcraftApi.SmeltBonus>();
        CommonInternals.objectTags = new ConcurrentHashMap<Integer, AspectList>();
        CommonInternals.warpMap = new HashMap<Object, Integer>();
        CommonInternals.seedList = new HashMap<String, ItemStack>();
    }
}
