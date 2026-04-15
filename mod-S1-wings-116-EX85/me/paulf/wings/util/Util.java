// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.util;

import com.google.common.base.CaseFormat;
import javax.annotation.Nonnull;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.google.common.base.Converter;

public final class Util
{
    private static final Converter<String, String> UNDERSCORE_TO_CAMEL;
    
    private Util() {
    }
    
    public static String underScoreToCamel(final String value) {
        return (String)Util.UNDERSCORE_TO_CAMEL.convert((Object)value);
    }
    
    public static ResourceLocation getName(final IForgeRegistryEntry<?> entry) {
        final ResourceLocation name = entry.getRegistryName();
        if (name == null) {
            throw new NullPointerException("Missing registry name: " + entry);
        }
        return name;
    }
    
    public static Block setHarvestLevel(final Block block, final HarvestClass harvestClass, final HarvestLevel harvestLevel) {
        block.setHarvestLevel(harvestClass.getName(), harvestLevel.getValue());
        return block;
    }
    
    private static <V extends IForgeRegistryEntry<V>> V require(final IForgeRegistry<V> registry, final ResourceLocation id) {
        final V v = (V)(registry.containsKey(id) ? registry.getValue(id) : null);
        if (v == null) {
            throw new IllegalStateException("Missing registry object: " + id);
        }
        return v;
    }
    
    @Nonnull
    public static <T> T sneakyNull() {
        return null;
    }
    
    static {
        UNDERSCORE_TO_CAMEL = CaseFormat.LOWER_UNDERSCORE.converterTo(CaseFormat.LOWER_CAMEL);
    }
}
