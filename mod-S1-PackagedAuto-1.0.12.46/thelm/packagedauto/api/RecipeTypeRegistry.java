// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.api;

import java.util.TreeMap;
import java.util.Collections;
import net.minecraft.util.IntIdentityHashBiMap;
import net.minecraft.util.ResourceLocation;
import java.util.NavigableMap;

public class RecipeTypeRegistry
{
    private static final NavigableMap<ResourceLocation, IRecipeType> REGISTRY;
    private static final IntIdentityHashBiMap<IRecipeType> IDS;
    private static int id;
    
    private RecipeTypeRegistry() {
    }
    
    public static boolean registerRecipeType(final IRecipeType type) {
        if (RecipeTypeRegistry.REGISTRY.containsKey(type.getName())) {
            return false;
        }
        RecipeTypeRegistry.REGISTRY.put(type.getName(), type);
        RecipeTypeRegistry.IDS.func_186808_c((Object)type);
        return true;
    }
    
    public static IRecipeType getRecipeType(final ResourceLocation name) {
        return RecipeTypeRegistry.REGISTRY.get(name);
    }
    
    public static IRecipeType getRecipeType(final int id) {
        return (IRecipeType)RecipeTypeRegistry.IDS.func_186813_a(id);
    }
    
    public static int getId(final IRecipeType type) {
        return RecipeTypeRegistry.IDS.func_186815_a((Object)type);
    }
    
    public static NavigableMap<ResourceLocation, IRecipeType> getRegistry() {
        return Collections.unmodifiableNavigableMap((NavigableMap<ResourceLocation, ? extends IRecipeType>)RecipeTypeRegistry.REGISTRY);
    }
    
    public static IRecipeType getNextRecipeType(final IRecipeType type, final boolean reverse) {
        final int toGet = Math.floorMod(getId(type) + (reverse ? -1 : 1), RecipeTypeRegistry.REGISTRY.size());
        final IRecipeType ret = getRecipeType(toGet);
        return ret;
    }
    
    static {
        REGISTRY = new TreeMap<ResourceLocation, IRecipeType>();
        IDS = new IntIdentityHashBiMap(4);
        RecipeTypeRegistry.id = 0;
    }
}
