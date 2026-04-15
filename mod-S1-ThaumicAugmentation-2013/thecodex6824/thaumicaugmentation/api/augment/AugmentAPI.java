// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment;

import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import java.util.function.Function;
import java.util.HashMap;

public final class AugmentAPI
{
    private static HashMap<String, Function<Entity, Iterable<ItemStack>>> additionalItemSources;
    
    private AugmentAPI() {
    }
    
    public static void addAugmentableItemSource(final ResourceLocation key, final Function<Entity, Iterable<ItemStack>> source) {
        AugmentAPI.additionalItemSources.put(key.toString(), source);
    }
    
    public static boolean removeAugmentableItemSource(final ResourceLocation key) {
        return AugmentAPI.additionalItemSources.remove(key.toString()) != null;
    }
    
    public static Collection<Function<Entity, Iterable<ItemStack>>> getAugmentableItemSources() {
        return AugmentAPI.additionalItemSources.values();
    }
    
    static {
        AugmentAPI.additionalItemSources = new HashMap<String, Function<Entity, Iterable<ItemStack>>>();
    }
}
