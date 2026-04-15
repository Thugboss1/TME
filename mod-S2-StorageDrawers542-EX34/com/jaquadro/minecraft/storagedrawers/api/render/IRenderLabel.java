// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.render;

import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import net.minecraft.tileentity.TileEntity;

public interface IRenderLabel
{
    void render(final TileEntity p0, final IDrawerGroup p1, final int p2, final float p3, final float p4);
}
