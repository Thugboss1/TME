// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.IBakedModel;
import scala.Tuple2;
import scala.Function1;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001e;Q!\u0001\u0002\t\u00025\t!CT8DC6,'/\u0019+sC:\u001chm\u001c:ng*\u00111\u0001B\u0001\u0007[>$W\r\\:\u000b\u0005\u00151\u0011A\u0002:f]\u0012,'O\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u001d=i\u0011A\u0001\u0004\u0006!\tA\t!\u0005\u0002\u0013\u001d>\u001c\u0015-\\3sCR\u0013\u0018M\\:g_Jl7oE\u0002\u0010%a\u0001\"a\u0005\f\u000e\u0003QQ\u0011!F\u0001\u0006g\u000e\fG.Y\u0005\u0003/Q\u0011a!\u00118z%\u00164\u0007#B\n\u001a7%z\u0014B\u0001\u000e\u0015\u0005%1UO\\2uS>t'\u0007\u0005\u0002\u001dO5\tQD\u0003\u0002\u001f?\u0005)Qn\u001c3fY*\u0011\u0001%I\u0001\u0006E2|7m\u001b\u0006\u0003E\r\n\u0001B]3oI\u0016\u0014XM\u001d\u0006\u0003I\u0015\naa\u00197jK:$(B\u0001\u0014\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002);\tY\u0011JQ1lK\u0012lu\u000eZ3m!\tQCH\u0004\u0002,u9\u0011A&\u000f\b\u0003[ar!AL\u001c\u000f\u0005=2dB\u0001\u00196\u001d\t\tD'D\u00013\u0015\t\u0019D\"\u0001\u0004=e>|GOP\u0005\u0002\u0017%\u0011aEC\u0005\u0003I\u0015J!AI\u0012\n\u0005\u0001\n\u0013B\u0001\u0010 \u0013\tYT$\u0001\u000bJi\u0016l7)Y7fe\u0006$&/\u00198tM>\u0014Xn]\u0005\u0003{y\u0012Q\u0002\u0016:b]N4wN]7UsB,'BA\u001e\u001e!\u0011\u0019\u0002i\u0007\"\n\u0005\u0005#\"A\u0002+va2,'\u0007\u0005\u0002D\u00116\tAI\u0003\u0002F\r\u00069a/Z2nCRD'\"A$\u0002\u000b)\fg/\u0019=\n\u0005%#%\u0001C'biJL\u0007\u0010\u000e4\t\u000b-{A\u0011\u0001'\u0002\rqJg.\u001b;?)\u0005i\u0001\u0002\u0003(\u0010\u0011\u000b\u0007I\u0011A(\u0002\r5\fGO]5y+\u0005\u0011\u0005\u0002C)\u0010\u0011\u0003\u0005\u000b\u0015\u0002\"\u0002\u000f5\fGO]5yA!)1k\u0004C!)\u0006)\u0011\r\u001d9msR\u0019q(V,\t\u000bY\u0013\u0006\u0019A\u000e\u0002\u00035DQ\u0001\u0017*A\u0002%\n\u0011\u0001\u001e")
public final class NoCameraTransforms
{
    public static String toString() {
        return NoCameraTransforms$.MODULE$.toString();
    }
    
    public static Function1<Tuple2<IBakedModel, ItemCameraTransforms.TransformType>, Tuple2<IBakedModel, Matrix4f>> tupled() {
        return NoCameraTransforms$.MODULE$.tupled();
    }
    
    public static Function1<IBakedModel, Function1<ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>>> curried() {
        return NoCameraTransforms$.MODULE$.curried();
    }
    
    public static Tuple2<IBakedModel, Matrix4f> apply(final IBakedModel m, final ItemCameraTransforms.TransformType t) {
        return NoCameraTransforms$.MODULE$.apply(m, t);
    }
    
    public static Matrix4f matrix() {
        return NoCameraTransforms$.MODULE$.matrix();
    }
}
