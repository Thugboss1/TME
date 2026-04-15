// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline.transformers;

import net.minecraft.util.math.Vec3i;
import appeng.thirdparty.codechicken.lib.model.Quad;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import appeng.thirdparty.codechicken.lib.model.pipeline.IPipelineElementFactory;
import appeng.thirdparty.codechicken.lib.model.pipeline.QuadTransformer;

public class QuadCornerKicker extends QuadTransformer
{
    public static final IPipelineElementFactory<QuadCornerKicker> FACTORY;
    public static int[][] horizonals;
    private int mySide;
    private int facadeMask;
    private AxisAlignedBB box;
    private double thickness;
    
    QuadCornerKicker() {
    }
    
    public void setSide(final int side) {
        this.mySide = side;
    }
    
    public void setFacadeMask(final int mask) {
        this.facadeMask = mask;
    }
    
    public void setBox(final AxisAlignedBB box) {
        this.box = box;
    }
    
    public void setThickness(final double thickness) {
        this.thickness = thickness;
    }
    
    @Override
    public boolean transform() {
        final int side = this.quad.orientation.ordinal();
        if (side != this.mySide && side != (this.mySide ^ 0x1)) {
            for (final int hoz : QuadCornerKicker.horizonals[this.mySide]) {
                if (side != hoz && side != (hoz ^ 0x1) && (this.facadeMask & 1 << hoz) != 0x0) {
                    final Corner corner = Corner.fromSides(this.mySide ^ 0x1, side, hoz);
                    for (final Quad.Vertex vertex : this.quad.vertices) {
                        float x = vertex.vec[0];
                        float y = vertex.vec[1];
                        float z = vertex.vec[2];
                        if (QuadTransformer.epsComp(x, corner.pX(this.box)) && QuadTransformer.epsComp(y, corner.pY(this.box)) && QuadTransformer.epsComp(z, corner.pZ(this.box))) {
                            final Vec3i vec = EnumFacing.field_82609_l[hoz].func_176730_m();
                            x -= (float)(vec.func_177958_n() * this.thickness);
                            y -= (float)(vec.func_177956_o() * this.thickness);
                            z -= (float)(vec.func_177952_p() * this.thickness);
                            vertex.vec[0] = x;
                            vertex.vec[1] = y;
                            vertex.vec[2] = z;
                        }
                    }
                }
            }
        }
        return true;
    }
    
    static {
        FACTORY = QuadCornerKicker::new;
        QuadCornerKicker.horizonals = new int[][] { { 2, 3, 4, 5 }, { 2, 3, 4, 5 }, { 0, 1, 4, 5 }, { 0, 1, 4, 5 }, { 0, 1, 2, 3 }, { 0, 1, 2, 3 } };
    }
    
    public enum Corner
    {
        MIN_X_MIN_Y_MIN_Z(EnumFacing.AxisDirection.NEGATIVE, EnumFacing.AxisDirection.NEGATIVE, EnumFacing.AxisDirection.NEGATIVE), 
        MIN_X_MIN_Y_MAX_Z(EnumFacing.AxisDirection.NEGATIVE, EnumFacing.AxisDirection.NEGATIVE, EnumFacing.AxisDirection.POSITIVE), 
        MIN_X_MAX_Y_MIN_Z(EnumFacing.AxisDirection.NEGATIVE, EnumFacing.AxisDirection.POSITIVE, EnumFacing.AxisDirection.NEGATIVE), 
        MIN_X_MAX_Y_MAX_Z(EnumFacing.AxisDirection.NEGATIVE, EnumFacing.AxisDirection.POSITIVE, EnumFacing.AxisDirection.POSITIVE), 
        MAX_X_MIN_Y_MIN_Z(EnumFacing.AxisDirection.POSITIVE, EnumFacing.AxisDirection.NEGATIVE, EnumFacing.AxisDirection.NEGATIVE), 
        MAX_X_MIN_Y_MAX_Z(EnumFacing.AxisDirection.POSITIVE, EnumFacing.AxisDirection.NEGATIVE, EnumFacing.AxisDirection.POSITIVE), 
        MAX_X_MAX_Y_MIN_Z(EnumFacing.AxisDirection.POSITIVE, EnumFacing.AxisDirection.POSITIVE, EnumFacing.AxisDirection.NEGATIVE), 
        MAX_X_MAX_Y_MAX_Z(EnumFacing.AxisDirection.POSITIVE, EnumFacing.AxisDirection.POSITIVE, EnumFacing.AxisDirection.POSITIVE);
        
        private EnumFacing.AxisDirection xAxis;
        private EnumFacing.AxisDirection yAxis;
        private EnumFacing.AxisDirection zAxis;
        private static final int[] sideMask;
        
        private Corner(final EnumFacing.AxisDirection xAxis, final EnumFacing.AxisDirection yAxis, final EnumFacing.AxisDirection zAxis) {
            this.xAxis = xAxis;
            this.yAxis = yAxis;
            this.zAxis = zAxis;
        }
        
        public static Corner fromSides(final int sideA, final int sideB, final int sideC) {
            return values()[Corner.sideMask[sideA] | Corner.sideMask[sideB] | Corner.sideMask[sideC]];
        }
        
        public float pX(final AxisAlignedBB box) {
            return (float)((this.xAxis == EnumFacing.AxisDirection.NEGATIVE) ? box.field_72340_a : box.field_72336_d);
        }
        
        public float pY(final AxisAlignedBB box) {
            return (float)((this.yAxis == EnumFacing.AxisDirection.NEGATIVE) ? box.field_72338_b : box.field_72337_e);
        }
        
        public float pZ(final AxisAlignedBB box) {
            return (float)((this.zAxis == EnumFacing.AxisDirection.NEGATIVE) ? box.field_72339_c : box.field_72334_f);
        }
        
        static {
            sideMask = new int[] { 0, 2, 0, 1, 0, 4 };
        }
    }
}
