// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import scala.Function1;
import scala.Function2$class;
import scala.runtime.BoxedUnit;
import net.minecraftforge.common.model.TRSRTransformation;
import javax.vecmath.Matrix4f;
import scala.Tuple2;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.IBakedModel;
import scala.Function2;

public final class NoCameraTransforms$ implements Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>>
{
    public static final NoCameraTransforms$ MODULE$;
    private Matrix4f matrix;
    private volatile boolean bitmap$0;
    
    static {
        new NoCameraTransforms$();
    }
    
    private Matrix4f matrix$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.matrix = TRSRTransformation.identity().getMatrix();
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.matrix;
        }
    }
    
    public boolean apply$mcZDD$sp(final double v1, final double v2) {
        return Function2$class.apply$mcZDD$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDDD$sp(final double v1, final double v2) {
        return Function2$class.apply$mcDDD$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFDD$sp(final double v1, final double v2) {
        return Function2$class.apply$mcFDD$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIDD$sp(final double v1, final double v2) {
        return Function2$class.apply$mcIDD$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJDD$sp(final double v1, final double v2) {
        return Function2$class.apply$mcJDD$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVDD$sp(final double v1, final double v2) {
        Function2$class.apply$mcVDD$sp((Function2)this, v1, v2);
    }
    
    public boolean apply$mcZDI$sp(final double v1, final int v2) {
        return Function2$class.apply$mcZDI$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDDI$sp(final double v1, final int v2) {
        return Function2$class.apply$mcDDI$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFDI$sp(final double v1, final int v2) {
        return Function2$class.apply$mcFDI$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIDI$sp(final double v1, final int v2) {
        return Function2$class.apply$mcIDI$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJDI$sp(final double v1, final int v2) {
        return Function2$class.apply$mcJDI$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVDI$sp(final double v1, final int v2) {
        Function2$class.apply$mcVDI$sp((Function2)this, v1, v2);
    }
    
    public boolean apply$mcZDJ$sp(final double v1, final long v2) {
        return Function2$class.apply$mcZDJ$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDDJ$sp(final double v1, final long v2) {
        return Function2$class.apply$mcDDJ$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFDJ$sp(final double v1, final long v2) {
        return Function2$class.apply$mcFDJ$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIDJ$sp(final double v1, final long v2) {
        return Function2$class.apply$mcIDJ$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJDJ$sp(final double v1, final long v2) {
        return Function2$class.apply$mcJDJ$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVDJ$sp(final double v1, final long v2) {
        Function2$class.apply$mcVDJ$sp((Function2)this, v1, v2);
    }
    
    public boolean apply$mcZID$sp(final int v1, final double v2) {
        return Function2$class.apply$mcZID$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDID$sp(final int v1, final double v2) {
        return Function2$class.apply$mcDID$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFID$sp(final int v1, final double v2) {
        return Function2$class.apply$mcFID$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIID$sp(final int v1, final double v2) {
        return Function2$class.apply$mcIID$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJID$sp(final int v1, final double v2) {
        return Function2$class.apply$mcJID$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVID$sp(final int v1, final double v2) {
        Function2$class.apply$mcVID$sp((Function2)this, v1, v2);
    }
    
    public boolean apply$mcZII$sp(final int v1, final int v2) {
        return Function2$class.apply$mcZII$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDII$sp(final int v1, final int v2) {
        return Function2$class.apply$mcDII$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFII$sp(final int v1, final int v2) {
        return Function2$class.apply$mcFII$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIII$sp(final int v1, final int v2) {
        return Function2$class.apply$mcIII$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJII$sp(final int v1, final int v2) {
        return Function2$class.apply$mcJII$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVII$sp(final int v1, final int v2) {
        Function2$class.apply$mcVII$sp((Function2)this, v1, v2);
    }
    
    public boolean apply$mcZIJ$sp(final int v1, final long v2) {
        return Function2$class.apply$mcZIJ$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDIJ$sp(final int v1, final long v2) {
        return Function2$class.apply$mcDIJ$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFIJ$sp(final int v1, final long v2) {
        return Function2$class.apply$mcFIJ$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIIJ$sp(final int v1, final long v2) {
        return Function2$class.apply$mcIIJ$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJIJ$sp(final int v1, final long v2) {
        return Function2$class.apply$mcJIJ$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVIJ$sp(final int v1, final long v2) {
        Function2$class.apply$mcVIJ$sp((Function2)this, v1, v2);
    }
    
    public boolean apply$mcZJD$sp(final long v1, final double v2) {
        return Function2$class.apply$mcZJD$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDJD$sp(final long v1, final double v2) {
        return Function2$class.apply$mcDJD$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFJD$sp(final long v1, final double v2) {
        return Function2$class.apply$mcFJD$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIJD$sp(final long v1, final double v2) {
        return Function2$class.apply$mcIJD$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJJD$sp(final long v1, final double v2) {
        return Function2$class.apply$mcJJD$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVJD$sp(final long v1, final double v2) {
        Function2$class.apply$mcVJD$sp((Function2)this, v1, v2);
    }
    
    public boolean apply$mcZJI$sp(final long v1, final int v2) {
        return Function2$class.apply$mcZJI$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDJI$sp(final long v1, final int v2) {
        return Function2$class.apply$mcDJI$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFJI$sp(final long v1, final int v2) {
        return Function2$class.apply$mcFJI$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIJI$sp(final long v1, final int v2) {
        return Function2$class.apply$mcIJI$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJJI$sp(final long v1, final int v2) {
        return Function2$class.apply$mcJJI$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVJI$sp(final long v1, final int v2) {
        Function2$class.apply$mcVJI$sp((Function2)this, v1, v2);
    }
    
    public boolean apply$mcZJJ$sp(final long v1, final long v2) {
        return Function2$class.apply$mcZJJ$sp((Function2)this, v1, v2);
    }
    
    public double apply$mcDJJ$sp(final long v1, final long v2) {
        return Function2$class.apply$mcDJJ$sp((Function2)this, v1, v2);
    }
    
    public float apply$mcFJJ$sp(final long v1, final long v2) {
        return Function2$class.apply$mcFJJ$sp((Function2)this, v1, v2);
    }
    
    public int apply$mcIJJ$sp(final long v1, final long v2) {
        return Function2$class.apply$mcIJJ$sp((Function2)this, v1, v2);
    }
    
    public long apply$mcJJJ$sp(final long v1, final long v2) {
        return Function2$class.apply$mcJJJ$sp((Function2)this, v1, v2);
    }
    
    public void apply$mcVJJ$sp(final long v1, final long v2) {
        Function2$class.apply$mcVJJ$sp((Function2)this, v1, v2);
    }
    
    public Function1<IBakedModel, Function1<ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>>> curried() {
        return (Function1<IBakedModel, Function1<ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>>>)Function2$class.curried((Function2)this);
    }
    
    public Function1<Tuple2<IBakedModel, ItemCameraTransforms.TransformType>, Tuple2<IBakedModel, Matrix4f>> tupled() {
        return (Function1<Tuple2<IBakedModel, ItemCameraTransforms.TransformType>, Tuple2<IBakedModel, Matrix4f>>)Function2$class.tupled((Function2)this);
    }
    
    @Override
    public String toString() {
        return Function2$class.toString((Function2)this);
    }
    
    public Matrix4f matrix() {
        return this.bitmap$0 ? this.matrix : this.matrix$lzycompute();
    }
    
    public Tuple2<IBakedModel, Matrix4f> apply(final IBakedModel m, final ItemCameraTransforms.TransformType t) {
        return (Tuple2<IBakedModel, Matrix4f>)new Tuple2((Object)m, (Object)this.matrix());
    }
    
    private NoCameraTransforms$() {
        Function2$class.$init$((Function2)(MODULE$ = this));
    }
}
