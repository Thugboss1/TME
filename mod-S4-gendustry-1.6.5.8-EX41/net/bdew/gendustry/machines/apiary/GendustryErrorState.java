// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.lib.Misc$;
import forestry.api.core.ForestryAPI;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.collection.mutable.StringBuilder;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import forestry.api.core.IErrorState;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015g\u0001B\u0001\u0003\u00016\u00111cR3oIV\u001cHO]=FeJ|'o\u0015;bi\u0016T!a\u0001\u0003\u0002\r\u0005\u0004\u0018.\u0019:z\u0015\t)a!\u0001\u0005nC\u000eD\u0017N\\3t\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001aB\u0006\u0011'!\tyA#D\u0001\u0011\u0015\t\t\"#\u0001\u0003mC:<'\"A\n\u0002\t)\fg/Y\u0005\u0003+A\u0011aa\u00142kK\u000e$\bCA\f\u001f\u001b\u0005A\"BA\r\u001b\u0003\u0011\u0019wN]3\u000b\u0005ma\u0012aA1qS*\tQ$\u0001\u0005g_J,7\u000f\u001e:z\u0013\ty\u0002DA\u0006J\u000bJ\u0014xN]*uCR,\u0007CA\u0011%\u001b\u0005\u0011#\"A\u0012\u0002\u000bM\u001c\u0017\r\\1\n\u0005\u0015\u0012#a\u0002)s_\u0012,8\r\u001e\t\u0003C\u001dJ!\u0001\u000b\u0012\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011)\u0002!Q3A\u0005\u0002-\nAA\\1nKV\tA\u0006\u0005\u0002.a9\u0011\u0011EL\u0005\u0003_\t\na\u0001\u0015:fI\u00164\u0017BA\u00193\u0005\u0019\u0019FO]5oO*\u0011qF\t\u0005\ti\u0001\u0011\t\u0012)A\u0005Y\u0005)a.Y7fA!Aa\u0007\u0001BK\u0002\u0013\u0005q'\u0001\u0002jIV\t\u0001\b\u0005\u0002\"s%\u0011!H\t\u0002\u0006'\"|'\u000f\u001e\u0005\ty\u0001\u0011\t\u0012)A\u0005q\u0005\u0019\u0011\u000e\u001a\u0011\t\u000by\u0002A\u0011A \u0002\rqJg.\u001b;?)\r\u0001%i\u0011\t\u0003\u0003\u0002i\u0011A\u0001\u0005\u0006Uu\u0002\r\u0001\f\u0005\u0006mu\u0002\r\u0001\u000f\u0005\b\u000b\u0002\u0001\r\u0011\"\u0001G\u0003\u0011I7m\u001c8\u0016\u0003\u001d\u0003\"\u0001S)\u000e\u0003%S!AS&\u0002\u000fQ,\u0007\u0010^;sK*\u0011A*T\u0001\te\u0016tG-\u001a:fe*\u0011ajT\u0001\u0007G2LWM\u001c;\u000b\u0005AS\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u0011\u0016J\u0001\nUKb$XO]3Bi2\f7o\u00159sSR,\u0007b\u0002+\u0001\u0001\u0004%\t!V\u0001\tS\u000e|gn\u0018\u0013fcR\u0011a+\u0017\t\u0003C]K!\u0001\u0017\u0012\u0003\tUs\u0017\u000e\u001e\u0005\b5N\u000b\t\u00111\u0001H\u0003\rAH%\r\u0005\u00079\u0002\u0001\u000b\u0015B$\u0002\u000b%\u001cwN\u001c\u0011\t\u000by\u0003A\u0011I0\u0002\u000b\u001d,G/\u0013#\u0015\u0003aBQ!\u0019\u0001\u0005B\t\fQbZ3u+:L\u0017/^3OC6,G#A2\u0011\u0005=!\u0017BA\u0019\u0011\u0011\u00151\u0007\u0001\"\u0011h\u0003e9W\r^+oY>\u001c\u0017\r\\5{K\u0012$Um]2sSB$\u0018n\u001c8\u0015\u00031BQ!\u001b\u0001\u0005B\u001d\f!cZ3u+:dwnY1mSj,G\rS3ma\")1\u000e\u0001C!Y\u0006Iq-\u001a;TaJLG/\u001a\u000b\u0002\u000f\"\"!N\u001c=z!\tyg/D\u0001q\u0015\t\t(/\u0001\u0006sK2\fWO\\2iKJT!a\u001d;\u0002\u0007\u0019lGN\u0003\u0002v\u0015\u0005qQ.\u001b8fGJ\fg\r\u001e4pe\u001e,\u0017BA<q\u0005!\u0019\u0016\u000eZ3P]2L\u0018!\u0002<bYV,G%\u0001>\n\u0005md\u0018AB\"M\u0013\u0016sEK\u0003\u0002~a\u0006!1+\u001b3f\u0011\u0019y\b\u0001\"\u0011\u0002\u0002\u0005q!/Z4jgR,'o\u00159sSR,G#\u0001,)\tyt\u00070\u001f\u0005\n\u0003\u000f\u0001\u0011\u0011!C\u0001\u0003\u0013\tAaY8qsR)\u0001)a\u0003\u0002\u000e!A!&!\u0002\u0011\u0002\u0003\u0007A\u0006\u0003\u00057\u0003\u000b\u0001\n\u00111\u00019\u0011%\t\t\u0002AI\u0001\n\u0003\t\u0019\"\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0005\u0005U!f\u0001\u0017\u0002\u0018-\u0012\u0011\u0011\u0004\t\u0005\u00037\t)#\u0004\u0002\u0002\u001e)!\u0011qDA\u0011\u0003%)hn\u00195fG.,GMC\u0002\u0002$\t\n!\"\u00198o_R\fG/[8o\u0013\u0011\t9#!\b\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0005\u0002,\u0001\t\n\u0011\"\u0001\u0002.\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012TCAA\u0018U\rA\u0014q\u0003\u0005\n\u0003g\u0001\u0011\u0011!C!\u0003k\tQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#A2\t\u0013\u0005e\u0002!!A\u0005\u0002\u0005m\u0012\u0001\u00049s_\u0012,8\r^!sSRLXCAA\u001f!\r\t\u0013qH\u0005\u0004\u0003\u0003\u0012#aA%oi\"I\u0011Q\t\u0001\u0002\u0002\u0013\u0005\u0011qI\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\u0011\tI%a\u0014\u0011\u0007\u0005\nY%C\u0002\u0002N\t\u00121!\u00118z\u0011%Q\u00161IA\u0001\u0002\u0004\ti\u0004C\u0005\u0002T\u0001\t\t\u0011\"\u0011\u0002V\u0005y\u0001O]8ek\u000e$\u0018\n^3sCR|'/\u0006\u0002\u0002XA1\u0011\u0011LA0\u0003\u0013j!!a\u0017\u000b\u0007\u0005u#%\u0001\u0006d_2dWm\u0019;j_:LA!!\u0019\u0002\\\tA\u0011\n^3sCR|'\u000fC\u0005\u0002f\u0001\t\t\u0011\"\u0001\u0002h\u0005A1-\u00198FcV\fG\u000e\u0006\u0003\u0002j\u0005=\u0004cA\u0011\u0002l%\u0019\u0011Q\u000e\u0012\u0003\u000f\t{w\u000e\\3b]\"I!,a\u0019\u0002\u0002\u0003\u0007\u0011\u0011\n\u0005\n\u0003g\u0002\u0011\u0011!C!\u0003k\n\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0003\u0003{A\u0001\"!\u001f\u0001\u0003\u0003%\tEY\u0001\ti>\u001cFO]5oO\"I\u0011Q\u0010\u0001\u0002\u0002\u0013\u0005\u0013qP\u0001\u0007KF,\u0018\r\\:\u0015\t\u0005%\u0014\u0011\u0011\u0005\n5\u0006m\u0014\u0011!a\u0001\u0003\u0013:\u0011\"!\"\u0003\u0003\u0003E\t!a\"\u0002'\u001d+g\u000eZ;tiJLXI\u001d:peN#\u0018\r^3\u0011\u0007\u0005\u000bII\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AAF'\u0015\tI)!$'!\u001d\ty)!&-q\u0001k!!!%\u000b\u0007\u0005M%%A\u0004sk:$\u0018.\\3\n\t\u0005]\u0015\u0011\u0013\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u0014\u0004b\u0002 \u0002\n\u0012\u0005\u00111\u0014\u000b\u0003\u0003\u000fC\u0011\"!\u001f\u0002\n\u0006\u0005IQ\t2\t\u0015\u0005\u0005\u0016\u0011RA\u0001\n\u0003\u000b\u0019+A\u0003baBd\u0017\u0010F\u0003A\u0003K\u000b9\u000b\u0003\u0004+\u0003?\u0003\r\u0001\f\u0005\u0007m\u0005}\u0005\u0019\u0001\u001d\t\u0015\u0005-\u0016\u0011RA\u0001\n\u0003\u000bi+A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005=\u00161\u0018\t\u0006C\u0005E\u0016QW\u0005\u0004\u0003g\u0013#AB(qi&|g\u000eE\u0003\"\u0003oc\u0003(C\u0002\u0002:\n\u0012a\u0001V;qY\u0016\u0014\u0004\"CA_\u0003S\u000b\t\u00111\u0001A\u0003\rAH\u0005\r\u0005\u000b\u0003\u0003\fI)!A\u0005\n\u0005\r\u0017a\u0003:fC\u0012\u0014Vm]8mm\u0016$\u0012A\u0004")
public class GendustryErrorState implements IErrorState, Product, Serializable
{
    private final String name;
    private final short id;
    private TextureAtlasSprite icon;
    
    public static Option<Tuple2<String, Object>> unapply(final GendustryErrorState x$0) {
        return GendustryErrorState$.MODULE$.unapply(x$0);
    }
    
    public static GendustryErrorState apply(final String name, final short id) {
        return GendustryErrorState$.MODULE$.apply(name, id);
    }
    
    public static Function1<Tuple2<String, Object>, GendustryErrorState> tupled() {
        return (Function1<Tuple2<String, Object>, GendustryErrorState>)GendustryErrorState$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<Object, GendustryErrorState>> curried() {
        return (Function1<String, Function1<Object, GendustryErrorState>>)GendustryErrorState$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public short id() {
        return this.id;
    }
    
    public TextureAtlasSprite icon() {
        return this.icon;
    }
    
    public void icon_$eq(final TextureAtlasSprite x$1) {
        this.icon = x$1;
    }
    
    public short getID() {
        return this.id();
    }
    
    public String getUniqueName() {
        return new StringBuilder().append((Object)"gendustry:").append((Object)this.name()).toString();
    }
    
    public String getUnlocalizedDescription() {
        return new StringBuilder().append((Object)"gendustry.errorstate.").append((Object)this.name()).append((Object)".description").toString();
    }
    
    public String getUnlocalizedHelp() {
        return new StringBuilder().append((Object)"gendustry.errorstate.").append((Object)this.name()).append((Object)".help").toString();
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getSprite() {
        return this.icon();
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprite() {
        this.icon_$eq(ForestryAPI.textureManager.registerGuiSprite(Misc$.MODULE$.iconName("gendustry", "error", (Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { this.name() }))));
    }
    
    public GendustryErrorState copy(final String name, final short id) {
        return new GendustryErrorState(name, id);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public short copy$default$2() {
        return this.id();
    }
    
    public String productPrefix() {
        return "GendustryErrorState";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> BoxesRunTime.boxToShort(this.id());
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof GendustryErrorState;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), (int)this.id()), 2);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof GendustryErrorState) {
                final GendustryErrorState gendustryErrorState = (GendustryErrorState)x$1;
                final String name = this.name();
                final String name2 = gendustryErrorState.name();
                boolean b = false;
                Label_0089: {
                    Label_0088: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0088;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0088;
                        }
                        if (this.id() == gendustryErrorState.id() && gendustryErrorState.canEqual(this)) {
                            b = true;
                            break Label_0089;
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
    
    public GendustryErrorState(final String name, final short id) {
        this.name = name;
        this.id = id;
        Product$class.$init$((Product)this);
        this.icon = null;
    }
}
