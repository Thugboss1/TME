// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import net.minecraftforge.common.DimensionManager;
import net.minecraft.world.WorldServer;
import net.minecraft.world.DimensionType;
import net.minecraft.world.biome.Biome;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.LocationPredicate;

public class LocationPredicateExtended extends LocationPredicate
{
    public static final LocationPredicateExtended ANY;
    private final Integer dimID;
    private final String worldType;
    private final String generatorOptions;
    
    public LocationPredicateExtended(final MinMaxBounds x, final MinMaxBounds y, final MinMaxBounds z, final Biome biome, final String feature, final DimensionType dimension, final Integer dimID, final String worldType, final String generatorOptions) {
        super(x, y, z, biome, feature, dimension);
        this.dimID = dimID;
        this.worldType = worldType;
        this.generatorOptions = generatorOptions;
    }
    
    public boolean func_193453_a(final WorldServer world, final float x, final float y, final float z) {
        return (this.dimID == null || this.dimID == world.field_73011_w.getDimension()) && (this.worldType == null || DimensionManager.getWorld(0).func_72912_H().func_76067_t().func_77127_a().equalsIgnoreCase(this.worldType)) && (this.generatorOptions == null || DimensionManager.getWorld(0).func_72912_H().func_82571_y().equalsIgnoreCase(this.generatorOptions)) && super.func_193453_a(world, x, y, z);
    }
    
    static {
        ANY = new LocationPredicateExtended(MinMaxBounds.field_192516_a, MinMaxBounds.field_192516_a, MinMaxBounds.field_192516_a, null, null, null, null, null, null);
    }
}
