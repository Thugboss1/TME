// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import java.util.HashSet;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import appeng.api.features.IWorldGen;

public final class WorldGenRegistry implements IWorldGen
{
    public static final WorldGenRegistry INSTANCE;
    private final TypeSet[] types;
    
    private WorldGenRegistry() {
        this.types = new TypeSet[WorldGenType.values().length];
        for (final WorldGenType type : WorldGenType.values()) {
            this.types[type.ordinal()] = new TypeSet();
        }
    }
    
    @Override
    public void disableWorldGenForProviderID(final WorldGenType type, final Class<? extends WorldProvider> provider) {
        if (type == null) {
            throw new IllegalArgumentException("Bad Type Passed");
        }
        if (provider == null) {
            throw new IllegalArgumentException("Bad Provider Passed");
        }
        this.types[type.ordinal()].badProviders.add(provider);
    }
    
    @Override
    public void enableWorldGenForDimension(final WorldGenType type, final int dimensionID) {
        if (type == null) {
            throw new IllegalArgumentException("Bad Type Passed");
        }
        this.types[type.ordinal()].enabledDimensions.add(dimensionID);
    }
    
    @Override
    public void disableWorldGenForDimension(final WorldGenType type, final int dimensionID) {
        if (type == null) {
            throw new IllegalArgumentException("Bad Type Passed");
        }
        this.types[type.ordinal()].badDimensions.add(dimensionID);
    }
    
    @Override
    public boolean isWorldGenEnabled(final WorldGenType type, final World w) {
        if (type == null) {
            throw new IllegalArgumentException("Bad Type Passed");
        }
        if (w == null) {
            throw new IllegalArgumentException("Bad Provider Passed");
        }
        final boolean isBadProvider = this.types[type.ordinal()].badProviders.contains(w.field_73011_w.getClass());
        final boolean isBadDimension = this.types[type.ordinal()].badDimensions.contains(w.field_73011_w.getDimension());
        final boolean isGoodDimension = this.types[type.ordinal()].enabledDimensions.contains(w.field_73011_w.getDimension());
        return !isBadProvider && !isBadDimension && (isGoodDimension || type != WorldGenType.METEORITES);
    }
    
    static {
        INSTANCE = new WorldGenRegistry();
    }
    
    private static class TypeSet
    {
        final HashSet<Class<? extends WorldProvider>> badProviders;
        final HashSet<Integer> badDimensions;
        final HashSet<Integer> enabledDimensions;
        
        private TypeSet() {
            this.badProviders = new HashSet<Class<? extends WorldProvider>>();
            this.badDimensions = new HashSet<Integer>();
            this.enabledDimensions = new HashSet<Integer>();
        }
    }
}
