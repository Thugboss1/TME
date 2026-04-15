// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.runtime.BoxesRunTime;
import scala.runtime.AbstractFunction0$mcF$sp;
import scala.Serializable;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.Function1;
import scala.Predef$;
import scala.runtime.RichInt$;
import scala.collection.Seq;
import scala.Function0;
import scala.reflect.ClassTag$;
import scala.Array$;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.VertexFormat;
import scala.reflect.ScalaSignature;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;

@ScalaSignature(bytes = "\u0006\u0001\u0005]e\u0001B\u0001\u0003\u0001-\u0011\u0001\"\u00168qC\u000e\\WM\u001d\u0006\u0003\u0007\u0011\taA]3oI\u0016\u0014(BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u0019Q\u0001\"!\u0004\n\u000e\u00039Q!a\u0004\t\u0002\t1\fgn\u001a\u0006\u0002#\u0005!!.\u0019<b\u0013\t\u0019bB\u0001\u0004PE*,7\r\u001e\t\u0003+yi\u0011A\u0006\u0006\u0003/a\t\u0001\u0002]5qK2Lg.\u001a\u0006\u00033i\tQ!\\8eK2T!a\u0007\u000f\u0002\r\rd\u0017.\u001a8u\u0015\ti\u0002\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\u0005}1\"aD%WKJ$X\r_\"p]N,X.\u001a:\t\u0011\u0005\u0002!\u0011!Q\u0001\n\t\naAZ8s[\u0006$\bCA\u0012,\u001b\u0005!#BA\u0013'\u0003\u00191XM\u001d;fq*\u0011q\u0005K\u0001\te\u0016tG-\u001a:fe*\u00111$\u000b\u0006\u0003U!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u00051\"#\u0001\u0004,feR,\u0007PR8s[\u0006$\b\"\u0002\u0018\u0001\t\u0003y\u0013A\u0002\u001fj]&$h\b\u0006\u00021eA\u0011\u0011\u0007A\u0007\u0002\u0005!)\u0011%\fa\u0001E!9A\u0007\u0001a\u0001\n\u0003)\u0014\u0001D;oa\u0006\u001c7.\u001a3ECR\fW#\u0001\u001c\u0011\u0007]RD(D\u00019\u0015\u0005I\u0014!B:dC2\f\u0017BA\u001e9\u0005\u0015\t%O]1z!\r9$(\u0010\t\u0004oir\u0004CA\u001c@\u0013\t\u0001\u0005HA\u0003GY>\fG\u000fC\u0004C\u0001\u0001\u0007I\u0011A\"\u0002!Ut\u0007/Y2lK\u0012$\u0015\r^1`I\u0015\fHC\u0001#H!\t9T)\u0003\u0002Gq\t!QK\\5u\u0011\u001dA\u0015)!AA\u0002Y\n1\u0001\u001f\u00132\u0011\u0019Q\u0005\u0001)Q\u0005m\u0005iQO\u001c9bG.,G\rR1uC\u0002Bq\u0001\u0014\u0001A\u0002\u0013\u0005Q*\u0001\u0003uS:$X#\u0001(\u0011\u0005]z\u0015B\u0001)9\u0005\rIe\u000e\u001e\u0005\b%\u0002\u0001\r\u0011\"\u0001T\u0003!!\u0018N\u001c;`I\u0015\fHC\u0001#U\u0011\u001dA\u0015+!AA\u00029CaA\u0016\u0001!B\u0013q\u0015!\u0002;j]R\u0004\u0003\"\u0003-\u0001\u0001\u0004\u0005\r\u0011\"\u0001Z\u0003-y'/[3oi\u0006$\u0018n\u001c8\u0016\u0003i\u0003\"a\u00170\u000e\u0003qS!!X\u0015\u0002\tU$\u0018\u000e\\\u0005\u0003?r\u0013!\"\u00128v[\u001a\u000b7-\u001b8h\u0011%\t\u0007\u00011AA\u0002\u0013\u0005!-A\bpe&,g\u000e^1uS>tw\fJ3r)\t!5\rC\u0004IA\u0006\u0005\t\u0019\u0001.\t\r\u0015\u0004\u0001\u0015)\u0003[\u00031y'/[3oi\u0006$\u0018n\u001c8!\u0011\u001d9\u0007\u00011A\u0005\u00025\u000b\u0001B^3si&\u001cWm\u001d\u0005\bS\u0002\u0001\r\u0011\"\u0001k\u000311XM\u001d;jG\u0016\u001cx\fJ3r)\t!5\u000eC\u0004IQ\u0006\u0005\t\u0019\u0001(\t\r5\u0004\u0001\u0015)\u0003O\u0003%1XM\u001d;jG\u0016\u001c\b\u0005C\u0004p\u0001\u0001\u0007I\u0011A'\u0002\u0011\u0015dW-\\3oiNDq!\u001d\u0001A\u0002\u0013\u0005!/\u0001\u0007fY\u0016lWM\u001c;t?\u0012*\u0017\u000f\u0006\u0002Eg\"9\u0001\n]A\u0001\u0002\u0004q\u0005BB;\u0001A\u0003&a*A\u0005fY\u0016lWM\u001c;tA!9q\u000f\u0001a\u0001\n\u0003A\u0018\u0001\u00024vY2,\u0012!\u001f\t\u0003oiL!a\u001f\u001d\u0003\u000f\t{w\u000e\\3b]\"9Q\u0010\u0001a\u0001\n\u0003q\u0018\u0001\u00034vY2|F%Z9\u0015\u0005\u0011{\bb\u0002%}\u0003\u0003\u0005\r!\u001f\u0005\b\u0003\u0007\u0001\u0001\u0015)\u0003z\u0003\u00151W\u000f\u001c7!\u0011-\t9\u0001\u0001a\u0001\u0002\u0004%\t!!\u0003\u0002\u000fQ,\u0007\u0010^;sKV\u0011\u00111\u0002\t\u0005\u0003\u001b\t\t\"\u0004\u0002\u0002\u0010)\u0019\u0011q\u0001\u0014\n\t\u0005M\u0011q\u0002\u0002\u0013)\u0016DH/\u001e:f\u0003Rd\u0017m]*qe&$X\rC\u0006\u0002\u0018\u0001\u0001\r\u00111A\u0005\u0002\u0005e\u0011a\u0003;fqR,(/Z0%KF$2\u0001RA\u000e\u0011%A\u0015QCA\u0001\u0002\u0004\tY\u0001\u0003\u0005\u0002 \u0001\u0001\u000b\u0015BA\u0006\u0003!!X\r\u001f;ve\u0016\u0004\u0003\u0002CA\u0012\u0001\u0001\u0007I\u0011\u0001=\u0002)\u0005\u0004\b\u000f\\=ES\u001a4Wo]3MS\u001eDG/\u001b8h\u0011%\t9\u0003\u0001a\u0001\n\u0003\tI#\u0001\rbaBd\u0017\u0010R5gMV\u001cX\rT5hQRLgnZ0%KF$2\u0001RA\u0016\u0011!A\u0015QEA\u0001\u0002\u0004I\bbBA\u0018\u0001\u0001\u0006K!_\u0001\u0016CB\u0004H.\u001f#jM\u001a,8/\u001a'jO\"$\u0018N\\4!\u0011\u001d\t\u0019\u0004\u0001C\u0001\u0003k\tQA]3tKR$\u0012\u0001\u0012\u0005\b\u0003s\u0001A\u0011IA\u001e\u0003=9W\r\u001e,feR,\u0007PR8s[\u0006$H#\u0001\u0012\t\u000f\u0005}\u0002\u0001\"\u0011\u0002B\u0005Y1/\u001a;Rk\u0006$G+\u001b8u)\r!\u00151\t\u0005\u0007\u0019\u0006u\u0002\u0019\u0001(\t\u000f\u0005\u001d\u0003\u0001\"\u0011\u0002J\u0005\u00112/\u001a;Rk\u0006$wJ]5f]R\fG/[8o)\r!\u00151\n\u0005\u00071\u0006\u0015\u0003\u0019\u0001.\t\u000f\u0005=\u0003\u0001\"\u0001\u0002R\u0005Q1/\u001a;UKb$XO]3\u0015\u0007\u0011\u000b\u0019\u0006\u0003\u0005\u0002\b\u00055\u0003\u0019AA\u0006\u0011\u001d\t9\u0006\u0001C!\u00033\nqc]3u\u0003B\u0004H.\u001f#jM\u001a,8/\u001a'jO\"$\u0018N\\4\u0015\u0007\u0011\u000bY\u0006C\u0004\u0002^\u0005U\u0003\u0019A=\u0002\u000f\u0011LgMZ;tK\"9\u0011\u0011\r\u0001\u0005B\u0005\r\u0014a\u00019viR)A)!\u001a\u0002j!9\u0011qMA0\u0001\u0004q\u0015aB3mK6,g\u000e\u001e\u0005\t\u0003W\ny\u00061\u0001\u0002n\u0005!A-\u0019;b!\u00119\u0014q\u000e \n\u0007\u0005E\u0004H\u0001\u0006=e\u0016\u0004X-\u0019;fIzBq!!\u001e\u0001\t\u0003\t9(A\u0003ck&dG\r\u0006\u0002\u0002zA\u0019\u0011'a\u001f\n\u0007\u0005u$A\u0001\u0007SK\u0006$\u0017M\u00197f#V\fG\rC\u0004\u0002\u0002\u0002!\t!a!\u0002\rUt\u0007/Y2l)\u0011\tI(!\"\t\u0011\u0005\u001d\u0015q\u0010a\u0001\u0003\u0013\u000bA!];bIB!\u00111RAJ\u001b\t\tiIC\u0002\u001a\u0003\u001fS1!!%'\u0003\u0015\u0011Gn\\2l\u0013\u0011\t)*!$\u0003\u0013\t\u000b7.\u001a3Rk\u0006$\u0007")
public class Unpacker implements IVertexConsumer
{
    private final VertexFormat format;
    private float[][][] unpackedData;
    private int tint;
    private EnumFacing orientation;
    private int vertices;
    private int elements;
    private boolean full;
    private TextureAtlasSprite texture;
    private boolean applyDiffuseLighting;
    
    public float[][][] unpackedData() {
        return this.unpackedData;
    }
    
    public void unpackedData_$eq(final float[][][] x$1) {
        this.unpackedData = x$1;
    }
    
    public int tint() {
        return this.tint;
    }
    
    public void tint_$eq(final int x$1) {
        this.tint = x$1;
    }
    
    public EnumFacing orientation() {
        return this.orientation;
    }
    
    public void orientation_$eq(final EnumFacing x$1) {
        this.orientation = x$1;
    }
    
    public int vertices() {
        return this.vertices;
    }
    
    public void vertices_$eq(final int x$1) {
        this.vertices = x$1;
    }
    
    public int elements() {
        return this.elements;
    }
    
    public void elements_$eq(final int x$1) {
        this.elements = x$1;
    }
    
    public boolean full() {
        return this.full;
    }
    
    public void full_$eq(final boolean x$1) {
        this.full = x$1;
    }
    
    public TextureAtlasSprite texture() {
        return this.texture;
    }
    
    public void texture_$eq(final TextureAtlasSprite x$1) {
        this.texture = x$1;
    }
    
    public boolean applyDiffuseLighting() {
        return this.applyDiffuseLighting;
    }
    
    public void applyDiffuseLighting_$eq(final boolean x$1) {
        this.applyDiffuseLighting = x$1;
    }
    
    public void reset() {
        this.unpackedData_$eq((float[][][])Array$.MODULE$.fill(4, this.format.func_177345_h(), 4, (Function0)new Unpacker$$anonfun$reset.Unpacker$$anonfun$reset$1(this), ClassTag$.MODULE$.Float()));
        this.tint_$eq(-1);
        this.orientation_$eq(null);
        this.vertices_$eq(0);
        this.elements_$eq(0);
        this.full_$eq(false);
        this.texture_$eq(null);
        this.applyDiffuseLighting_$eq(false);
    }
    
    public VertexFormat getVertexFormat() {
        return this.format;
    }
    
    public void setQuadTint(final int tint) {
        this.tint_$eq(tint);
    }
    
    public void setQuadOrientation(final EnumFacing orientation) {
        this.orientation_$eq(orientation);
    }
    
    public void setTexture(final TextureAtlasSprite texture) {
        this.texture_$eq(texture);
    }
    
    public void setApplyDiffuseLighting(final boolean diffuse) {
        this.applyDiffuseLighting_$eq(diffuse);
    }
    
    public void put(final int element, final Seq<Object> data) {
        RichInt$.MODULE$.until$extension0(Predef$.MODULE$.intWrapper(0), 4).foreach$mVc$sp((Function1)new Unpacker$$anonfun$put.Unpacker$$anonfun$put$1(this, element, (Seq)data));
        this.elements_$eq(this.elements() + 1);
        if (this.elements() == this.format.func_177345_h()) {
            this.vertices_$eq(this.vertices() + 1);
            this.elements_$eq(0);
        }
        if (this.vertices() == 4) {
            this.full_$eq(true);
        }
    }
    
    public ReadableQuad build() {
        if (this.full()) {
            return new UnpackedReadableQuad(this.unpackedData(), this.tint(), this.orientation(), this.texture(), this.applyDiffuseLighting(), this.format);
        }
        throw new IllegalStateException("not enough data");
    }
    
    public ReadableQuad unpack(final BakedQuad quad) {
        this.reset();
        this.applyDiffuseLighting_$eq(quad.shouldApplyDiffuseLighting());
        this.texture_$eq(quad.func_187508_a());
        quad.pipe((IVertexConsumer)this);
        return this.build();
    }
    
    public Unpacker(final VertexFormat format) {
        this.format = format;
        this.unpackedData = (float[][][])Array$.MODULE$.fill(4, format.func_177345_h(), 4, (Function0)new Serializable(this) {
            public final float apply() {
                return this.apply$mcF$sp();
            }
            
            public float apply$mcF$sp() {
                return 0.0f;
            }
        }, ClassTag$.MODULE$.Float());
        this.tint = -1;
        this.vertices = 0;
        this.elements = 0;
        this.full = false;
        this.applyDiffuseLighting = false;
    }
}
