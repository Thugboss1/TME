// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.StringOps;
import net.minecraft.item.ItemStack;
import scala.collection.Seq;
import net.bdew.lib.DecFormat$;
import scala.Predef$;
import net.bdew.lib.Misc$;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.Color$;
import net.bdew.lib.gui.Color;
import net.bdew.lib.gui.IconWrapper;
import net.bdew.lib.Client$;
import net.bdew.lib.gui.Texture$;
import net.bdew.lib.gui.Texture;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import net.minecraft.item.Item;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005-g\u0001B\u0001\u0003\u0001.\u0011A\"\u0013;f[J+7o\\;sG\u0016T!a\u0001\u0003\u0002\u0011I,7o\\;sG\u0016T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011#\u0002\u0001\r%YI\u0002CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\r\u0005\u0002\u0014)5\t!!\u0003\u0002\u0016\u0005\ta!+Z:pkJ\u001cWmS5oIB\u0011QbF\u0005\u000319\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u000e5%\u00111D\u0004\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t;\u0001\u0011)\u001a!C\u0001=\u0005!\u0011\u000e^3n+\u0005y\u0002C\u0001\u0011%\u001b\u0005\t#BA\u000f#\u0015\t\u0019\u0003\"A\u0005nS:,7M]1gi&\u0011Q%\t\u0002\u0005\u0013R,W\u000e\u0003\u0005(\u0001\tE\t\u0015!\u0003 \u0003\u0015IG/Z7!\u0011!I\u0003A!f\u0001\n\u0003Q\u0013\u0001B7fi\u0006,\u0012a\u000b\t\u0003\u001b1J!!\f\b\u0003\u0007%sG\u000f\u0003\u00050\u0001\tE\t\u0015!\u0003,\u0003\u0015iW\r^1!\u0011\u0015\t\u0004\u0001\"\u00013\u0003\u0019a\u0014N\\5u}Q\u00191\u0007N\u001b\u0011\u0005M\u0001\u0001\"B\u000f1\u0001\u0004y\u0002\"B\u00151\u0001\u0004Y\u0003\"B\u001c\u0001\t\u0003B\u0014AC4fiR+\u0007\u0010^;sKV\t\u0011\b\u0005\u0002;{5\t1H\u0003\u0002=\t\u0005\u0019q-^5\n\u0005yZ$a\u0002+fqR,(/\u001a\u0005\u0006\u0001\u0002!\t%Q\u0001\tO\u0016$8i\u001c7peV\t!\t\u0005\u0002;\u0007&\u0011Ai\u000f\u0002\u0006\u0007>dwN\u001d\u0015\u0005\u007f\u0019\u0003\u0016\u000b\u0005\u0002H\u001d6\t\u0001J\u0003\u0002J\u0015\u0006Q!/\u001a7bk:\u001c\u0007.\u001a:\u000b\u0005-c\u0015a\u00014nY*\u0011Q\nC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\ty\u0005J\u0001\u0005TS\u0012,wJ\u001c7z\u0003\u00151\u0018\r\\;fI\u0005\u0011\u0016BA*U\u0003\u0019\u0019E*S#O)*\u0011Q\u000bS\u0001\u0005'&$W\rC\u0003X\u0001\u0011\u0005\u0003,\u0001\thKRdunY1mSj,GMT1nKV\t\u0011\f\u0005\u0002[?6\t1L\u0003\u0002];\u0006!A.\u00198h\u0015\u0005q\u0016\u0001\u00026bm\u0006L!\u0001Y.\u0003\rM#(/\u001b8h\u0011\u0015\u0011\u0007\u0001\"\u0011Y\u0003I9W\r^+oY>\u001c\u0017\r\\5{K\u0012t\u0015-\\3\t\u000b\u0011\u0004A\u0011I3\u0002%\u001d,GOR8s[\u0006$H/\u001a3TiJLgn\u001a\u000b\u0004M2\f\bCA4k\u001d\ti\u0001.\u0003\u0002j\u001d\u00051\u0001K]3eK\u001aL!\u0001Y6\u000b\u0005%t\u0001\"B7d\u0001\u0004q\u0017AB1n_VtG\u000f\u0005\u0002\u000e_&\u0011\u0001O\u0004\u0002\u0007\t>,(\r\\3\t\u000bI\u001c\u0007\u0019\u00018\u0002\u0011\r\f\u0007/Y2jifDQ\u0001\u001e\u0001\u0005BU\f!cY1qC\u000eLG/_'vYRL\u0007\u000f\\5feV\ta\u000eC\u0003x\u0001\u0011\u0005\u00010A\u0005nC.,7\u000b^1dWR\u0011\u0011\u0010 \t\u0003AiL!a_\u0011\u0003\u0013%#X-\\*uC\u000e\\\u0007\"B?w\u0001\u0004Y\u0013!\u00018\t\r}\u0004A\u0011IA\u0001\u0003!!xn\u0015;sS:<G#\u00014\t\u000f\u0005\u0015\u0001\u0001\"\u0011\u0002\b\u0005a\u0001.\u001a7qKJ|%M[3diV\u0011\u0011\u0011\u0002\b\u0004'\u0005-\u0011bAA\u0007\u0005\u0005\u0011\u0012\n^3n%\u0016\u001cx.\u001e:dK\"+G\u000e]3s\u0011%\t\t\u0002AA\u0001\n\u0003\t\u0019\"\u0001\u0003d_BLH#B\u001a\u0002\u0016\u0005]\u0001\u0002C\u000f\u0002\u0010A\u0005\t\u0019A\u0010\t\u0011%\ny\u0001%AA\u0002-B\u0011\"a\u0007\u0001#\u0003%\t!!\b\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\u0011\u0011q\u0004\u0016\u0004?\u0005\u00052FAA\u0012!\u0011\t)#a\f\u000e\u0005\u0005\u001d\"\u0002BA\u0015\u0003W\t\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0007\u00055b\"\u0001\u0006b]:|G/\u0019;j_:LA!!\r\u0002(\t\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u0013\u0005U\u0002!%A\u0005\u0002\u0005]\u0012AD2paf$C-\u001a4bk2$HEM\u000b\u0003\u0003sQ3aKA\u0011\u0011!\ti\u0004AA\u0001\n\u0003B\u0016!\u00049s_\u0012,8\r\u001e)sK\u001aL\u0007\u0010\u0003\u0005\u0002B\u0001\t\t\u0011\"\u0001+\u00031\u0001(o\u001c3vGR\f%/\u001b;z\u0011%\t)\u0005AA\u0001\n\u0003\t9%\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\t\u0005%\u0013q\n\t\u0004\u001b\u0005-\u0013bAA'\u001d\t\u0019\u0011I\\=\t\u0013\u0005E\u00131IA\u0001\u0002\u0004Y\u0013a\u0001=%c!I\u0011Q\u000b\u0001\u0002\u0002\u0013\u0005\u0013qK\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u0011\u0011\f\t\u0007\u00037\n\t'!\u0013\u000e\u0005\u0005u#bAA0\u001d\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\t\u0005\r\u0014Q\f\u0002\t\u0013R,'/\u0019;pe\"I\u0011q\r\u0001\u0002\u0002\u0013\u0005\u0011\u0011N\u0001\tG\u0006tW)];bYR!\u00111NA9!\ri\u0011QN\u0005\u0004\u0003_r!a\u0002\"p_2,\u0017M\u001c\u0005\u000b\u0003#\n)'!AA\u0002\u0005%\u0003\"CA;\u0001\u0005\u0005I\u0011IA<\u0003!A\u0017m\u001d5D_\u0012,G#A\u0016\t\u0013\u0005m\u0004!!A\u0005B\u0005u\u0014AB3rk\u0006d7\u000f\u0006\u0003\u0002l\u0005}\u0004BCA)\u0003s\n\t\u00111\u0001\u0002J\u001dI\u00111\u0011\u0002\u0002\u0002#\u0005\u0011QQ\u0001\r\u0013R,WNU3t_V\u00148-\u001a\t\u0004'\u0005\u001de\u0001C\u0001\u0003\u0003\u0003E\t!!#\u0014\u000b\u0005\u001d\u00151R\r\u0011\u000f\u00055\u00151S\u0010,g5\u0011\u0011q\u0012\u0006\u0004\u0003#s\u0011a\u0002:v]RLW.Z\u0005\u0005\u0003+\u000byIA\tBEN$(/Y2u\rVt7\r^5p]JBq!MAD\t\u0003\tI\n\u0006\u0002\u0002\u0006\"Iq0a\"\u0002\u0002\u0013\u0015\u0013Q\u0014\u000b\u00023\"Q\u0011\u0011UAD\u0003\u0003%\t)a)\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u000bM\n)+a*\t\ru\ty\n1\u0001 \u0011\u0019I\u0013q\u0014a\u0001W!Q\u00111VAD\u0003\u0003%\t)!,\u0002\u000fUt\u0017\r\u001d9msR!\u0011qVA^!\u0015i\u0011\u0011WA[\u0013\r\t\u0019L\u0004\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u000b5\t9lH\u0016\n\u0007\u0005efB\u0001\u0004UkBdWM\r\u0005\n\u0003{\u000bI+!AA\u0002M\n1\u0001\u001f\u00131\u0011)\t\t-a\"\u0002\u0002\u0013%\u00111Y\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002FB\u0019!,a2\n\u0007\u0005%7L\u0001\u0004PE*,7\r\u001e")
public class ItemResource implements ResourceKind, Product, Serializable
{
    private final Item item;
    private final int meta;
    
    public static Option<Tuple2<Item, Object>> unapply(final ItemResource x$0) {
        return ItemResource$.MODULE$.unapply(x$0);
    }
    
    public static ItemResource apply(final Item item, final int meta) {
        return ItemResource$.MODULE$.apply(item, meta);
    }
    
    public static Function1<Tuple2<Item, Object>, ItemResource> tupled() {
        return (Function1<Tuple2<Item, Object>, ItemResource>)ItemResource$.MODULE$.tupled();
    }
    
    public static Function1<Item, Function1<Object, ItemResource>> curried() {
        return (Function1<Item, Function1<Object, ItemResource>>)ItemResource$.MODULE$.curried();
    }
    
    public Item item() {
        return this.item;
    }
    
    public int meta() {
        return this.meta;
    }
    
    @Override
    public Texture getTexture() {
        return new IconWrapper(Texture$.MODULE$.BLOCKS(), Client$.MODULE$.minecraft().func_175599_af().func_175037_a().func_178087_a(this.item(), this.meta()));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Color getColor() {
        return Color$.MODULE$.fromInt(Client$.MODULE$.itemColors().func_186728_a(this.makeStack(1), 0));
    }
    
    @Override
    public String getLocalizedName() {
        return this.item().func_77653_i(this.makeStack(1));
    }
    
    @Override
    public String getUnlocalizedName() {
        return this.item().func_77667_c(this.makeStack(1));
    }
    
    @Override
    public String getFormattedString(final double amount, final double capacity) {
        return Misc$.MODULE$.toLocalF("resource.item.format", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { DecFormat$.MODULE$.dec2(amount), DecFormat$.MODULE$.round(capacity) }));
    }
    
    @Override
    public double capacityMultiplier() {
        return 0.004;
    }
    
    public ItemStack makeStack(final int n) {
        return new ItemStack(this.item(), n, this.meta());
    }
    
    @Override
    public String toString() {
        return new StringOps(Predef$.MODULE$.augmentString("ItemResource(%s,%d)")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.getUnlocalizedName(), BoxesRunTime.boxToInteger(this.meta()) }));
    }
    
    @Override
    public ItemResourceHelper$ helperObject() {
        return ItemResourceHelper$.MODULE$;
    }
    
    public ItemResource copy(final Item item, final int meta) {
        return new ItemResource(item, meta);
    }
    
    public Item copy$default$1() {
        return this.item();
    }
    
    public int copy$default$2() {
        return this.meta();
    }
    
    public String productPrefix() {
        return "ItemResource";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> BoxesRunTime.boxToInteger(this.meta());
            case 0 -> this.item();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof ItemResource;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.item())), this.meta()), 2);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ItemResource) {
                final ItemResource itemResource = (ItemResource)x$1;
                final Item item = this.item();
                final Item item2 = itemResource.item();
                boolean b = false;
                Label_0089: {
                    Label_0088: {
                        if (item == null) {
                            if (item2 != null) {
                                break Label_0088;
                            }
                        }
                        else if (!item.equals(item2)) {
                            break Label_0088;
                        }
                        if (this.meta() == itemResource.meta() && itemResource.canEqual(this)) {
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
    
    public ItemResource(final Item item, final int meta) {
        this.item = item;
        this.meta = meta;
        Product$class.$init$((Product)this);
    }
}
