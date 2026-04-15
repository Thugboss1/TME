// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod.injections;

import pl.asie.foamfix.FoamFix;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.TileEntity;

public class TileEntityGetKeyWrapInject
{
    public static ResourceLocation func_190559_a(final Class<? extends TileEntity> c) {
        final ResourceLocation loc = FoamFix.TILE_OVERRIDES.get(c);
        return (loc != null) ? loc : getKey_foamfix_old(c);
    }
    
    public static ResourceLocation getKey(final Class<? extends TileEntity> c) {
        final ResourceLocation loc = FoamFix.TILE_OVERRIDES.get(c);
        return (loc != null) ? loc : getKey_foamfix_old(c);
    }
    
    public static ResourceLocation getKey_foamfix_old(final Class<? extends TileEntity> c) {
        return null;
    }
}
