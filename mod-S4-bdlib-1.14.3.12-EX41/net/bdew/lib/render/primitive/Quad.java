// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.primitive;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function2;
import net.minecraftforge.common.model.ITransformation;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import net.minecraft.util.EnumFacing;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ef\u0001B\u0001\u0003\u00016\u0011A!U;bI*\u00111\u0001B\u0001\naJLW.\u001b;jm\u0016T!!\u0002\u0004\u0002\rI,g\u000eZ3s\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M!\u0001A\u0004\u000b\u0018!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011q\"F\u0005\u0003-A\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00101%\u0011\u0011\u0004\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t7\u0001\u0011)\u001a!C\u00019\u0005Aa/\u001a:uKb,7/F\u0001\u001e!\rqr$I\u0007\u0002\u0005%\u0011\u0001E\u0001\u0002\u0006\u0019&\u001cH\u000f\u000e\t\u0003=\tJ!a\t\u0002\u0003\rY+'\u000f^3y\u0011!)\u0003A!E!\u0002\u0013i\u0012!\u0003<feR,\u00070Z:!\u0011!9\u0003A!f\u0001\n\u0003A\u0013\u0001\u00024bG\u0016,\u0012!\u000b\t\u0003U=j\u0011a\u000b\u0006\u0003Y5\nA!\u001e;jY*\u0011aFC\u0001\n[&tWm\u0019:bMRL!\u0001M\u0016\u0003\u0015\u0015sW/\u001c$bG&tw\r\u0003\u00053\u0001\tE\t\u0015!\u0003*\u0003\u00151\u0017mY3!\u0011\u0015!\u0004\u0001\"\u00016\u0003\u0019a\u0014N\\5u}Q\u0019ag\u000e\u001d\u0011\u0005y\u0001\u0001\"B\u000e4\u0001\u0004i\u0002\"B\u00144\u0001\u0004I\u0003\"\u0002\u001e\u0001\t\u0003Y\u0014!\u0003;sC:\u001chm\u001c:n)\t1D\bC\u0003>s\u0001\u0007a(A\u0001g!\u0011yq(I\u0011\n\u0005\u0001\u0003\"!\u0003$v]\u000e$\u0018n\u001c82\u0011\u0015\u0011\u0005\u0001\"\u0001D\u0003M\t\u0007\u000f\u001d7z)J\fgn\u001d4pe6\fG/[8o)\t1D\tC\u0003F\u0003\u0002\u0007a)A\u0001u!\t9e*D\u0001I\u0015\tI%*A\u0003n_\u0012,GN\u0003\u0002L\u0019\u000611m\\7n_:T!!\u0014\u0006\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u0011q\n\u0013\u0002\u0010\u0013R\u0013\u0018M\\:g_Jl\u0017\r^5p]\")\u0011\u000b\u0001C\u0001%\u0006Yq/\u001b;i)\u0016DH/\u001e:f)\u0015\u0019fk\u00171f!\tqB+\u0003\u0002V\u0005\t)A+U;bI\")q\u000b\u0015a\u00011\u00069A/\u001a=ukJ,\u0007C\u0001\u0010Z\u0013\tQ&AA\u0004UKb$XO]3\t\u000fq\u0003\u0006\u0013!a\u0001;\u0006!A/\u001b8u!\tya,\u0003\u0002`!\t\u0019\u0011J\u001c;\t\u000f\u0005\u0004\u0006\u0013!a\u0001E\u000691\u000f[1eS:<\u0007CA\bd\u0013\t!\u0007CA\u0004C_>dW-\u00198\t\u000f\u0019\u0004\u0006\u0013!a\u0001E\u0006yA-\u001b4gkN,G*[4ii&tw\rC\u0004i\u0001\u0005\u0005I\u0011A5\u0002\t\r|\u0007/\u001f\u000b\u0004m)\\\u0007bB\u000eh!\u0003\u0005\r!\b\u0005\bO\u001d\u0004\n\u00111\u0001*\u0011\u001di\u0007!%A\u0005\u00029\fQc^5uQR+\u0007\u0010^;sK\u0012\"WMZ1vYR$#'F\u0001pU\ti\u0006oK\u0001r!\t\u0011x/D\u0001t\u0015\t!X/A\u0005v]\u000eDWmY6fI*\u0011a\u000fE\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001=t\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\bu\u0002\t\n\u0011\"\u0001|\u0003U9\u0018\u000e\u001e5UKb$XO]3%I\u00164\u0017-\u001e7uIM*\u0012\u0001 \u0016\u0003EBDqA \u0001\u0012\u0002\u0013\u000510A\u000bxSRDG+\u001a=ukJ,G\u0005Z3gCVdG\u000f\n\u001b\t\u0013\u0005\u0005\u0001!%A\u0005\u0002\u0005\r\u0011AD2paf$C-\u001a4bk2$H%M\u000b\u0003\u0003\u000bQ#!\b9\t\u0013\u0005%\u0001!%A\u0005\u0002\u0005-\u0011AD2paf$C-\u001a4bk2$HEM\u000b\u0003\u0003\u001bQ#!\u000b9\t\u0013\u0005E\u0001!!A\u0005B\u0005M\u0011!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070\u0006\u0002\u0002\u0016A!\u0011qCA\u0011\u001b\t\tIB\u0003\u0003\u0002\u001c\u0005u\u0011\u0001\u00027b]\u001eT!!a\b\u0002\t)\fg/Y\u0005\u0005\u0003G\tIB\u0001\u0004TiJLgn\u001a\u0005\n\u0003O\u0001\u0011\u0011!C\u0001\u0003S\tA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012!\u0018\u0005\n\u0003[\u0001\u0011\u0011!C\u0001\u0003_\ta\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0003\u00022\u0005]\u0002cA\b\u00024%\u0019\u0011Q\u0007\t\u0003\u0007\u0005s\u0017\u0010C\u0005\u0002:\u0005-\u0012\u0011!a\u0001;\u0006\u0019\u0001\u0010J\u0019\t\u0013\u0005u\u0002!!A\u0005B\u0005}\u0012a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u0005\u0005\u0003CBA\"\u0003\u0013\n\t$\u0004\u0002\u0002F)\u0019\u0011q\t\t\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0002L\u0005\u0015#\u0001C%uKJ\fGo\u001c:\t\u0013\u0005=\u0003!!A\u0005\u0002\u0005E\u0013\u0001C2b]\u0016\u000bX/\u00197\u0015\u0007\t\f\u0019\u0006\u0003\u0006\u0002:\u00055\u0013\u0011!a\u0001\u0003cA\u0011\"a\u0016\u0001\u0003\u0003%\t%!\u0017\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012!\u0018\u0005\n\u0003;\u0002\u0011\u0011!C!\u0003?\n\u0001\u0002^8TiJLgn\u001a\u000b\u0003\u0003+A\u0011\"a\u0019\u0001\u0003\u0003%\t%!\u001a\u0002\r\u0015\fX/\u00197t)\r\u0011\u0017q\r\u0005\u000b\u0003s\t\t'!AA\u0002\u0005Er!CA6\u0005\u0005\u0005\t\u0012AA7\u0003\u0011\tV/\u00193\u0011\u0007y\tyG\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA9'\u0015\ty'a\u001d\u0018!\u001d\t)(a\u001f\u001eSYj!!a\u001e\u000b\u0007\u0005e\u0004#A\u0004sk:$\u0018.\\3\n\t\u0005u\u0014q\u000f\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u0014\u0004b\u0002\u001b\u0002p\u0011\u0005\u0011\u0011\u0011\u000b\u0003\u0003[B!\"!\u0018\u0002p\u0005\u0005IQIA0\u0011)\t9)a\u001c\u0002\u0002\u0013\u0005\u0015\u0011R\u0001\u0006CB\u0004H.\u001f\u000b\u0006m\u0005-\u0015Q\u0012\u0005\u00077\u0005\u0015\u0005\u0019A\u000f\t\r\u001d\n)\t1\u0001*\u0011)\t\t*a\u001c\u0002\u0002\u0013\u0005\u00151S\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t)*!)\u0011\u000b=\t9*a'\n\u0007\u0005e\u0005C\u0001\u0004PaRLwN\u001c\t\u0006\u001f\u0005uU$K\u0005\u0004\u0003?\u0003\"A\u0002+va2,'\u0007C\u0005\u0002$\u0006=\u0015\u0011!a\u0001m\u0005\u0019\u0001\u0010\n\u0019\t\u0015\u0005\u001d\u0016qNA\u0001\n\u0013\tI+A\u0006sK\u0006$'+Z:pYZ,GCAAV!\u0011\t9\"!,\n\t\u0005=\u0016\u0011\u0004\u0002\u0007\u001f\nTWm\u0019;")
public class Quad implements Product, Serializable
{
    private final List4<Vertex> vertexes;
    private final EnumFacing face;
    
    public static Option<Tuple2<List4<Vertex>, EnumFacing>> unapply(final Quad x$0) {
        return Quad$.MODULE$.unapply(x$0);
    }
    
    public static Quad apply(final List4<Vertex> vertexes, final EnumFacing face) {
        return Quad$.MODULE$.apply(vertexes, face);
    }
    
    public static Function1<Tuple2<List4<Vertex>, EnumFacing>, Quad> tupled() {
        return (Function1<Tuple2<List4<Vertex>, EnumFacing>, Quad>)Quad$.MODULE$.tupled();
    }
    
    public static Function1<List4<Vertex>, Function1<EnumFacing, Quad>> curried() {
        return (Function1<List4<Vertex>, Function1<EnumFacing, Quad>>)Quad$.MODULE$.curried();
    }
    
    public List4<Vertex> vertexes() {
        return this.vertexes;
    }
    
    public EnumFacing face() {
        return this.face;
    }
    
    public Quad transform(final Function1<Vertex, Vertex> f) {
        return this.copy(this.vertexes().map(f), this.copy$default$2());
    }
    
    public Quad applyTransformation(final ITransformation t) {
        return this.copy(this.vertexes().map((scala.Function1<Vertex, Vertex>)new Quad$$anonfun$applyTransformation.Quad$$anonfun$applyTransformation$1(this, t)), t.rotate(this.face()));
    }
    
    public TQuad withTexture(final Texture texture, final int tint, final boolean shading, final boolean diffuseLighting) {
        return new TQuad(this.vertexes().combine(texture.uv(), (scala.Function2<Vertex, UV, TVertex>)new Quad$$anonfun$withTexture.Quad$$anonfun$withTexture$1(this, texture)), this.face(), texture.sprite(), tint, shading, diffuseLighting);
    }
    
    public int withTexture$default$2() {
        return -1;
    }
    
    public boolean withTexture$default$3() {
        return true;
    }
    
    public boolean withTexture$default$4() {
        return true;
    }
    
    public Quad copy(final List4<Vertex> vertexes, final EnumFacing face) {
        return new Quad(vertexes, face);
    }
    
    public List4<Vertex> copy$default$1() {
        return this.vertexes();
    }
    
    public EnumFacing copy$default$2() {
        return this.face();
    }
    
    public String productPrefix() {
        return "Quad";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.face();
            case 0 -> this.vertexes();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof Quad;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof Quad) {
                final Quad quad = (Quad)x$1;
                final List4<Vertex> vertexes = this.vertexes();
                final List4<Vertex> vertexes2 = quad.vertexes();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (vertexes == null) {
                            if (vertexes2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!vertexes.equals(vertexes2)) {
                            break Label_0108;
                        }
                        final EnumFacing face = this.face();
                        final EnumFacing face2 = quad.face();
                        if (face == null) {
                            if (face2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!face.equals(face2)) {
                            break Label_0108;
                        }
                        if (quad.canEqual(this)) {
                            b = true;
                            break Label_0109;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public Quad(final List4<Vertex> vertexes, final EnumFacing face) {
        this.vertexes = vertexes;
        this.face = face;
        Product$class.$init$((Product)this);
    }
}
