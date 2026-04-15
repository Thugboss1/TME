// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile.tesr;

import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.compatibility.TESRCompat;
import com.rwtema.extrautils2.tile.XUTile;

public class XUTESRHookSimple<T extends XUTile & ITESRHookSimple<T>> extends TESRCompat<T>
{
    public boolean isGlobalRenderer(final T te) {
        return te.isGlobalRenderer();
    }
    
    public void render(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        te.renderTileEntityAt(te, x, y, z, partialTicks, destroyStage);
    }
}
