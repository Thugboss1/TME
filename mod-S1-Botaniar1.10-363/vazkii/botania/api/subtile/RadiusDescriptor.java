// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.subtile;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;

public class RadiusDescriptor
{
    private final BlockPos subtileCoords;
    
    public RadiusDescriptor(final BlockPos subtileCoords) {
        this.subtileCoords = subtileCoords;
    }
    
    public BlockPos getSubtileCoords() {
        return this.subtileCoords;
    }
    
    public boolean isCircle() {
        return false;
    }
    
    public double getCircleRadius() {
        return 0.0;
    }
    
    public AxisAlignedBB getAABB() {
        return null;
    }
    
    public static class Circle extends RadiusDescriptor
    {
        final double radius;
        
        public Circle(final BlockPos subtileCoords, final double radius) {
            super(subtileCoords);
            this.radius = radius;
        }
        
        @Override
        public boolean isCircle() {
            return true;
        }
        
        @Override
        public double getCircleRadius() {
            return this.radius;
        }
    }
    
    public static class Rectangle extends RadiusDescriptor
    {
        final AxisAlignedBB aabb;
        
        public Rectangle(final BlockPos subtileCoords, final AxisAlignedBB aabb) {
            super(subtileCoords);
            this.aabb = aabb;
        }
        
        @Override
        public AxisAlignedBB getAABB() {
            return this.aabb;
        }
    }
    
    public static class Square extends Rectangle
    {
        public Square(final BlockPos subtileCoords, final int expand) {
            super(subtileCoords, new AxisAlignedBB(subtileCoords.func_177982_a(-expand, 0, -expand), subtileCoords.func_177982_a(expand + 1, 0, expand + 1)));
        }
    }
}
