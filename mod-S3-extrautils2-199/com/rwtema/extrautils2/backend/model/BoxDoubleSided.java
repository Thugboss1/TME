// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;

public class BoxDoubleSided extends Box
{
    public BoxDoubleSided(final int x0, final int y0, final int z0, final int x1, final int y1, final int z1, final boolean dummy) {
        super(x0, y0, z0, x1, y1, z1, dummy);
    }
    
    public BoxDoubleSided(final Box box) {
        super(box);
    }
    
    public BoxDoubleSided(final float x0, final float y0, final float z0, final float x1, final float y1, final float z1) {
        super(x0, y0, z0, x1, y1, z1);
    }
    
    @Override
    public List<BakedQuad> makeQuads(@Nullable final EnumFacing side) {
        return this.addReverseQuads(super.makeQuads(side));
    }
    
    @Override
    public Box copy() {
        final Box box = new BoxDoubleSided(this);
        this.copyBaseProperties(box);
        return box;
    }
}
