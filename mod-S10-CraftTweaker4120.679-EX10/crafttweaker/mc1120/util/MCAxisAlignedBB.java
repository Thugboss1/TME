// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.util;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IVector3d;
import net.minecraft.util.math.AxisAlignedBB;
import crafttweaker.api.util.IAxisAlignedBB;

public class MCAxisAlignedBB implements IAxisAlignedBB
{
    private final AxisAlignedBB aabb;
    
    public MCAxisAlignedBB(final AxisAlignedBB aabb) {
        this.aabb = aabb;
    }
    
    @Override
    public Object getInternal() {
        return this.aabb;
    }
    
    @Override
    public double getMinX() {
        return this.aabb.field_72340_a;
    }
    
    @Override
    public double getMinY() {
        return this.aabb.field_72338_b;
    }
    
    @Override
    public double getMinZ() {
        return this.aabb.field_72339_c;
    }
    
    @Override
    public double getMaxX() {
        return this.aabb.field_72336_d;
    }
    
    @Override
    public double getMaxY() {
        return this.aabb.field_72337_e;
    }
    
    @Override
    public double getMaxZ() {
        return this.aabb.field_72337_e;
    }
    
    @Override
    public IVector3d getCenter() {
        return CraftTweakerMC.getIVector3d(this.aabb.func_189972_c());
    }
    
    @Override
    public IAxisAlignedBB contract(final double x, final double y, final double z) {
        return CraftTweakerMC.getIAxisAlignedBB(this.aabb.func_191195_a(x, y, z));
    }
    
    @Override
    public IAxisAlignedBB expand(final double x, final double y, final double z) {
        return CraftTweakerMC.getIAxisAlignedBB(this.aabb.func_72321_a(x, y, z));
    }
    
    @Override
    public IAxisAlignedBB grow(final double value) {
        return CraftTweakerMC.getIAxisAlignedBB(this.aabb.func_186662_g(value));
    }
    
    @Override
    public IAxisAlignedBB grow(final double x, final double y, final double z) {
        return CraftTweakerMC.getIAxisAlignedBB(this.aabb.func_72314_b(x, y, z));
    }
    
    @Override
    public IAxisAlignedBB shrink(final double value) {
        return CraftTweakerMC.getIAxisAlignedBB(this.aabb.func_186664_h(value));
    }
    
    @Override
    public IAxisAlignedBB intersect(final IAxisAlignedBB other) {
        return CraftTweakerMC.getIAxisAlignedBB(this.aabb.func_191500_a(CraftTweakerMC.getAxisAlignedBB(other)));
    }
    
    @Override
    public boolean intersects(final IAxisAlignedBB other) {
        return this.aabb.func_72326_a(CraftTweakerMC.getAxisAlignedBB(other));
    }
    
    @Override
    public boolean contains(final IVector3d vec) {
        return this.aabb.func_72318_a(CraftTweakerMC.getVec3d(vec));
    }
    
    @Override
    public IAxisAlignedBB union(final IAxisAlignedBB other) {
        return CraftTweakerMC.getIAxisAlignedBB(this.aabb.func_111270_a(CraftTweakerMC.getAxisAlignedBB(other)));
    }
}
