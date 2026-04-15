// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import net.minecraft.util.EnumFacing;

public interface IPartCollisionHelper
{
    void addBox(final double p0, final double p1, final double p2, final double p3, final double p4, final double p5);
    
    EnumFacing getWorldX();
    
    EnumFacing getWorldY();
    
    EnumFacing getWorldZ();
    
    boolean isBBCollision();
}
