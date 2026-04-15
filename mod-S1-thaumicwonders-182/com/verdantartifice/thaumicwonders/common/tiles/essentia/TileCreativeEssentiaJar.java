// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.essentia;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.tiles.essentia.TileJarFillable;

public class TileCreativeEssentiaJar extends TileJarFillable
{
    public boolean takeFromContainer(final Aspect tt, final int am) {
        return tt == this.aspect;
    }
}
