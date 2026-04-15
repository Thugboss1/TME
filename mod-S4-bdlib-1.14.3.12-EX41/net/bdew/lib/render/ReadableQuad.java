// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import net.bdew.lib.render.primitive.TQuad;
import net.bdew.lib.render.primitive.TVertex;
import net.bdew.lib.render.primitive.UV;
import net.bdew.lib.render.primitive.Vertex;
import net.minecraft.client.renderer.vertex.VertexFormat;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]4q!\u0001\u0002\u0011\u0002\u0007\u00051B\u0001\u0007SK\u0006$\u0017M\u00197f#V\fGM\u0003\u0002\u0004\t\u00051!/\u001a8eKJT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011C\u0001\u0001\r!\tia#D\u0001\u000f\u0015\ty\u0001#\u0001\u0005qSB,G.\u001b8f\u0015\t\t\"#A\u0003n_\u0012,GN\u0003\u0002\u0014)\u000511\r\\5f]RT!!\u0006\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u0011qC\u0004\u0002\u0012+:\u0004\u0018mY6fI\n\u000b7.\u001a3Rk\u0006$\u0007\"B\r\u0001\t\u0003Q\u0012A\u0002\u0013j]&$H\u0005F\u0001\u001c!\tar$D\u0001\u001e\u0015\u0005q\u0012!B:dC2\f\u0017B\u0001\u0011\u001e\u0005\u0011)f.\u001b;\t\u0011\t\u0002\u0001R1A\u0005\u0002\r\na\u0001[3ma\u0016\u0014X#\u0001\u0013\u0011\u0005\u00152S\"\u0001\u0002\n\u0005\u001d\u0012!A\u0005,feR,\u0007PR8s[\u0006$\b*\u001a7qKJD\u0001\"\u000b\u0001\t\u0002\u0003\u0006K\u0001J\u0001\bQ\u0016d\u0007/\u001a:!\u0011\u0015Y\u0003A\"\u0001-\u0003=9W\r^+oa\u0006\u001c7.\u001a3ECR\fW#A\u0017\u0011\u0007qq\u0003'\u0003\u00020;\t)\u0011I\u001d:bsB\u0019ADL\u0019\u0011\u0007qq#\u0007\u0005\u0002\u001dg%\u0011A'\b\u0002\u0006\r2|\u0017\r\u001e\u0005\u0006m\u00011\taN\u0001\nO\u0016$hi\u001c:nCR$\u0012\u0001\u000f\t\u0003s\u0005k\u0011A\u000f\u0006\u0003wq\naA^3si\u0016D(BA\u001f?\u0003!\u0011XM\u001c3fe\u0016\u0014(BA\n@\u0015\t\u0001\u0005\"A\u0005nS:,7M]1gi&\u0011!I\u000f\u0002\r-\u0016\u0014H/\u001a=G_Jl\u0017\r\u001e\u0005\u0006\t\u0002!\t!R\u0001\fO\u0016$\bk\\:ji&|g\u000e\u0006\u0002G\u0019B\u0011qIS\u0007\u0002\u0011*\u0011\u0011JA\u0001\naJLW.\u001b;jm\u0016L!a\u0013%\u0003\rY+'\u000f^3y\u0011\u0015i5\t1\u0001O\u0003\u0005I\u0007C\u0001\u000fP\u0013\t\u0001VDA\u0002J]RDQA\u0015\u0001\u0005\u0002M\u000b!bZ3u)\u0016DH/\u001e:f)\t!v\u000b\u0005\u0002H+&\u0011a\u000b\u0013\u0002\u0003+ZCQ!T)A\u00029CQ!\u0017\u0001\u0005\u0002i\u000b\u0011bZ3u-\u0016\u0014H/\u001a=\u0015\u0005ms\u0006CA$]\u0013\ti\u0006JA\u0004U-\u0016\u0014H/\u001a=\t\u000b5C\u0006\u0019\u0001(\t\u000b\u0001\u0004A\u0011A1\u0002\u000f\u001d,G/U;bIR\u0011!-\u001a\t\u0003\u000f\u000eL!\u0001\u001a%\u0003\u000bQ\u000bV/\u00193\t\u000f\u0019|\u0006\u0013!a\u0001O\u000611\u000f[1eK\u0012\u0004\"\u0001\b5\n\u0005%l\"a\u0002\"p_2,\u0017M\u001c\u0005\bW\u0002\t\n\u0011\"\u0001m\u0003E9W\r^)vC\u0012$C-\u001a4bk2$H%M\u000b\u0002[*\u0012qM\\\u0016\u0002_B\u0011\u0001/^\u0007\u0002c*\u0011!o]\u0001\nk:\u001c\u0007.Z2lK\u0012T!\u0001^\u000f\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002wc\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3")
public interface ReadableQuad
{
    VertexFormatHelper helper();
    
    float[][][] getUnpackedData();
    
    VertexFormat getFormat();
    
    Vertex getPosition(final int p0);
    
    UV getTexture(final int p0);
    
    TVertex getVertex(final int p0);
    
    TQuad getQuad(final boolean p0);
    
    boolean getQuad$default$1();
}
