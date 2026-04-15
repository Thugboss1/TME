// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.bdew.lib.render.primitive.TQuad;
import net.bdew.lib.render.primitive.TVertex;
import net.bdew.lib.render.primitive.UV;
import net.bdew.lib.render.primitive.Vertex;
import scala.runtime.BoxedUnit;
import scala.reflect.ScalaSignature;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;

@ScalaSignature(bytes = "\u0006\u0001q3A!\u0001\u0002\u0001\u0017\t!RK\u001c9bG.,GMU3bI\u0006\u0014G.Z)vC\u0012T!a\u0001\u0003\u0002\rI,g\u000eZ3s\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001\u0001\u0004\r\u0011\u000551R\"\u0001\b\u000b\u0005=\u0001\u0012\u0001\u00039ja\u0016d\u0017N\\3\u000b\u0005E\u0011\u0012!B7pI\u0016d'BA\n\u0015\u0003\u0019\u0019G.[3oi*\u0011Q\u0003C\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\t9bBA\tV]B\f7m[3e\u0005\u0006\\W\rZ)vC\u0012\u0004\"!\u0007\u000e\u000e\u0003\tI!a\u0007\u0002\u0003\u0019I+\u0017\rZ1cY\u0016\fV/\u00193\t\u0011u\u0001!\u0011!Q\u0001\ny\tA\"\u001e8qC\u000e\\W\r\u001a#bi\u0006\u00042a\b\u0012%\u001b\u0005\u0001#\"A\u0011\u0002\u000bM\u001c\u0017\r\\1\n\u0005\r\u0002#!B!se\u0006L\bcA\u0010#KA\u0019qD\t\u0014\u0011\u0005}9\u0013B\u0001\u0015!\u0005\u00151En\\1u\u0011!Q\u0003A!A!\u0002\u0013Y\u0013\u0001\u0002;j]R\u0004\"a\b\u0017\n\u00055\u0002#aA%oi\"Aq\u0006\u0001B\u0001B\u0003%\u0001'A\u0006pe&,g\u000e^1uS>t\u0007CA\u00197\u001b\u0005\u0011$BA\u001a5\u0003\u0011)H/\u001b7\u000b\u0005UB\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t9$G\u0001\u0006F]Vlg)Y2j]\u001eD\u0001\"\u000f\u0001\u0003\u0002\u0003\u0006IAO\u0001\bi\u0016DH/\u001e:f!\tY\u0004)D\u0001=\u0015\tITH\u0003\u0002?\u007f\u0005A!/\u001a8eKJ,'O\u0003\u0002\u0014i%\u0011\u0011\t\u0010\u0002\u0013)\u0016DH/\u001e:f\u0003Rd\u0017m]*qe&$X\r\u0003\u0005D\u0001\t\u0005\t\u0015!\u0003E\u0003Q\t\u0007\u000f\u001d7z\t&4g-^:f\u0019&<\u0007\u000e^5oOB\u0011q$R\u0005\u0003\r\u0002\u0012qAQ8pY\u0016\fg\u000e\u0003\u0005I\u0001\t\u0005\t\u0015!\u0003J\u0003\u00191wN]7biB\u0011!*T\u0007\u0002\u0017*\u0011A*P\u0001\u0007m\u0016\u0014H/\u001a=\n\u00059[%\u0001\u0004,feR,\u0007PR8s[\u0006$\b\"\u0002)\u0001\t\u0003\t\u0016A\u0002\u001fj]&$h\bF\u0004S'R+fk\u0016-\u0011\u0005e\u0001\u0001\"B\u000fP\u0001\u0004q\u0002\"\u0002\u0016P\u0001\u0004Y\u0003\"B\u0018P\u0001\u0004\u0001\u0004\"B\u001dP\u0001\u0004Q\u0004\"B\"P\u0001\u0004!\u0005\"\u0002%P\u0001\u0004I\u0005\"\u0002.\u0001\t\u0003Y\u0016aD4fiVs\u0007/Y2lK\u0012$\u0015\r^1\u0016\u0003y\u0001")
public class UnpackedReadableQuad extends UnpackedBakedQuad implements ReadableQuad
{
    private final float[][][] unpackedData;
    private final VertexFormatHelper helper;
    private volatile boolean bitmap$0;
    
    private VertexFormatHelper helper$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.helper = ReadableQuad$class.helper(this);
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.helper;
        }
    }
    
    public VertexFormatHelper helper() {
        return this.bitmap$0 ? this.helper : this.helper$lzycompute();
    }
    
    public Vertex getPosition(final int i) {
        return ReadableQuad$class.getPosition(this, i);
    }
    
    public UV getTexture(final int i) {
        return ReadableQuad$class.getTexture(this, i);
    }
    
    public TVertex getVertex(final int i) {
        return ReadableQuad$class.getVertex(this, i);
    }
    
    public TQuad getQuad(final boolean shaded) {
        return ReadableQuad$class.getQuad(this, shaded);
    }
    
    public boolean getQuad$default$1() {
        return ReadableQuad$class.getQuad$default$1(this);
    }
    
    public float[][][] getUnpackedData() {
        return this.unpackedData;
    }
    
    public UnpackedReadableQuad(final float[][][] unpackedData, final int tint, final EnumFacing orientation, final TextureAtlasSprite texture, final boolean applyDiffuseLighting, final VertexFormat format) {
        super(this.unpackedData = unpackedData, tint, orientation, texture, applyDiffuseLighting, format);
        ReadableQuad$class.$init$(this);
    }
}
