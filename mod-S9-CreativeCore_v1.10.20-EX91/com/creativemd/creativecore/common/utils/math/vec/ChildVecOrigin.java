// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import javax.vecmath.Vector3d;

public class ChildVecOrigin extends VecOrigin
{
    public IVecOrigin parent;
    
    public ChildVecOrigin(final IVecOrigin parent, final Vector3d center) {
        super(center);
        this.parent = parent;
    }
    
    @Override
    public void transformPointToWorld(final Vector3d vec) {
        super.transformPointToWorld(vec);
        this.parent.transformPointToWorld(vec);
    }
    
    @Override
    public void transformPointToFakeWorld(final Vector3d vec) {
        this.parent.transformPointToFakeWorld(vec);
        super.transformPointToFakeWorld(vec);
    }
    
    @Override
    public void setupRenderingInternal(final Entity entity, final float partialTicks) {
        this.parent.setupRenderingInternal(entity, partialTicks);
        super.setupRenderingInternal(entity, partialTicks);
    }
    
    @Override
    public double translationCombined(final EnumFacing.Axis axis) {
        return this.parent.translationCombined(axis) + super.translationCombined(axis);
    }
    
    @Override
    public boolean hasChanged() {
        return super.hasChanged() || this.parent.hasChanged();
    }
    
    @Override
    public IVecOrigin getParent() {
        return this.parent;
    }
}
