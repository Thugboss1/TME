// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Predef;
import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Product;
import scala.Predef$;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.Texture;
import scala.runtime.BoxedUnit;
import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.runtime.AbstractFunction2;
import scala.Serializable;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00055g!B\u0001\u0003\u0003\u0003i!aB*m_R\u001cV\r\u001e\u0006\u0003\u0007\u0011\tA\u0001Z1uC*\u0011QAB\u0001\u000b[VdG/\u001b2m_\u000e\\'BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0002\u0001\u001dA\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001aD\u0001\"\u0006\u0001\u0003\u0006\u0004%\tAF\u0001\u000f_V$\b/\u001e;D_:4\u0017nZ%e+\u00059\u0002C\u0001\r\u001c\u001d\ty\u0011$\u0003\u0002\u001b!\u00051\u0001K]3eK\u001aL!\u0001H\u000f\u0003\rM#(/\u001b8h\u0015\tQ\u0002\u0003\u0003\u0005 \u0001\t\u0005\t\u0015!\u0003\u0018\u0003=yW\u000f\u001e9vi\u000e{gNZ5h\u0013\u0012\u0004\u0003\"B\u0011\u0001\t\u0003\u0011\u0013A\u0002\u001fj]&$h\b\u0006\u0002$KA\u0011A\u0005A\u0007\u0002\u0005!)Q\u0003\ta\u0001/!9q\u0005\u0001a\u0001\n\u0003A\u0013aB:m_Rl\u0015\r]\u000b\u0002SA!!fL\f2\u001b\u0005Y#B\u0001\u0017.\u0003%IW.\\;uC\ndWM\u0003\u0002/!\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005AZ#aA'baB\u0011!gM\u0007\u0002\u0001\u0019!A\u0007\u0001!6\u0005\u0011\u0019Fn\u001c;\u0014\tMra'\u000f\t\u0003\u001f]J!\u0001\u000f\t\u0003\u000fA\u0013x\u000eZ;diB\u0011qBO\u0005\u0003wA\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001\"P\u001a\u0003\u0016\u0004%\tAF\u0001\u0003S\u0012D\u0001bP\u001a\u0003\u0012\u0003\u0006IaF\u0001\u0004S\u0012\u0004\u0003\u0002C!4\u0005+\u0007I\u0011\u0001\f\u0002\t9\fW.\u001a\u0005\t\u0007N\u0012\t\u0012)A\u0005/\u0005)a.Y7fA!)\u0011e\rC\u0001\u000bR\u0019\u0011GR$\t\u000bu\"\u0005\u0019A\f\t\u000b\u0005#\u0005\u0019A\f\t\u000b%\u001bD\u0011\u0001&\u0002\t9,\u0007\u0010^\u000b\u0002c!)Aj\rC\u0001\u001b\u00069A/\u001a=ukJ,W#\u0001(\u0011\u0005=\u0013V\"\u0001)\u000b\u0005E3\u0011aA4vS&\u00111\u000b\u0015\u0002\b)\u0016DH/\u001e:fQ\u0011YUk\u00181\u0011\u0005YkV\"A,\u000b\u0005aK\u0016A\u0003:fY\u0006,hn\u00195fe*\u0011!lW\u0001\u0004M6d'B\u0001/\u000b\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!AX,\u0003\u0011MKG-Z(oYf\fQA^1mk\u0016$\u0013!Y\u0005\u0003E\u000e\faa\u0011'J\u000b:#&B\u00013X\u0003\u0011\u0019\u0016\u000eZ3\t\u000f\u0019\u001c\u0014\u0011!C\u0001O\u0006!1m\u001c9z)\r\t\u0004.\u001b\u0005\b{\u0015\u0004\n\u00111\u0001\u0018\u0011\u001d\tU\r%AA\u0002]Aqa[\u001a\u0012\u0002\u0013\u0005A.\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u00035T#a\u00068,\u0003=\u0004\"\u0001];\u000e\u0003ET!A]:\u0002\u0013Ut7\r[3dW\u0016$'B\u0001;\u0011\u0003)\tgN\\8uCRLwN\\\u0005\u0003mF\u0014\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001dA8'%A\u0005\u00021\fabY8qs\u0012\"WMZ1vYR$#\u0007C\u0004{g\u0005\u0005I\u0011I>\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005a\bcA?\u0002\u00065\taPC\u0002\u0000\u0003\u0003\tA\u0001\\1oO*\u0011\u00111A\u0001\u0005U\u00064\u0018-\u0003\u0002\u001d}\"I\u0011\u0011B\u001a\u0002\u0002\u0013\u0005\u00111B\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0003\u0003\u001b\u00012aDA\b\u0013\r\t\t\u0002\u0005\u0002\u0004\u0013:$\b\"CA\u000bg\u0005\u0005I\u0011AA\f\u00039\u0001(o\u001c3vGR,E.Z7f]R$B!!\u0007\u0002 A\u0019q\"a\u0007\n\u0007\u0005u\u0001CA\u0002B]fD!\"!\t\u0002\u0014\u0005\u0005\t\u0019AA\u0007\u0003\rAH%\r\u0005\n\u0003K\u0019\u0014\u0011!C!\u0003O\tq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0003\u0003S\u0001b!a\u000b\u0002.\u0005eQ\"A\u0017\n\u0007\u0005=RF\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011%\t\u0019dMA\u0001\n\u0003\t)$\u0001\u0005dC:,\u0015/^1m)\u0011\t9$!\u0010\u0011\u0007=\tI$C\u0002\u0002<A\u0011qAQ8pY\u0016\fg\u000e\u0003\u0006\u0002\"\u0005E\u0012\u0011!a\u0001\u00033A\u0011\"!\u00114\u0003\u0003%\t%a\u0011\u0002\u0011!\f7\u000f[\"pI\u0016$\"!!\u0004\t\u0013\u0005\u001d3'!A\u0005B\u0005%\u0013\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003qD\u0011\"!\u00144\u0003\u0003%\t%a\u0014\u0002\r\u0015\fX/\u00197t)\u0011\t9$!\u0015\t\u0015\u0005\u0005\u00121JA\u0001\u0002\u0004\tI\u0002C\u0005\u0002V\u0001\u0001\r\u0011\"\u0001\u0002X\u0005Y1\u000f\\8u\u001b\u0006\u0004x\fJ3r)\u0011\tI&a\u0018\u0011\u0007=\tY&C\u0002\u0002^A\u0011A!\u00168ji\"I\u0011\u0011EA*\u0003\u0003\u0005\r!\u000b\u0005\b\u0003G\u0002\u0001\u0015)\u0003*\u0003!\u0019Hn\u001c;NCB\u0004s!CA4\u0001\u0005\u0005\t\u0012AA5\u0003\u0011\u0019Fn\u001c;\u0011\u0007I\nYG\u0002\u00055\u0001\u0005\u0005\t\u0012AA7'\u0015\tY'a\u001c:!\u001d\t\t(a\u001e\u0018/Ej!!a\u001d\u000b\u0007\u0005U\u0004#A\u0004sk:$\u0018.\\3\n\t\u0005e\u00141\u000f\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u0014\u0004bB\u0011\u0002l\u0011\u0005\u0011Q\u0010\u000b\u0003\u0003SB!\"a\u0012\u0002l\u0005\u0005IQIA%\u0011)\t\u0019)a\u001b\u0002\u0002\u0013\u0005\u0015QQ\u0001\u0006CB\u0004H.\u001f\u000b\u0006c\u0005\u001d\u0015\u0011\u0012\u0005\u0007{\u0005\u0005\u0005\u0019A\f\t\r\u0005\u000b\t\t1\u0001\u0018\u0011)\ti)a\u001b\u0002\u0002\u0013\u0005\u0015qR\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t\t*!(\u0011\u000b=\t\u0019*a&\n\u0007\u0005U\u0005C\u0001\u0004PaRLwN\u001c\t\u0006\u001f\u0005eucF\u0005\u0004\u00037\u0003\"A\u0002+va2,'\u0007C\u0005\u0002 \u0006-\u0015\u0011!a\u0001c\u0005\u0019\u0001\u0010\n\u0019\t\u0015\u0005\r\u00161NA\u0001\n\u0013\t)+A\u0006sK\u0006$'+Z:pYZ,GCAAT!\ri\u0018\u0011V\u0005\u0004\u0003Ws(AB(cU\u0016\u001cG\u000f\u0003\u0004\u00020\u00021\tAS\u0001\bI\u00164\u0017-\u001e7u\u0011%\t\u0019\f\u0001b\u0001\u000e\u0003\t),A\u0003pe\u0012,'/\u0006\u0002\u00028B)\u0001$!/2c%\u0011\u0001'\b\u0005\b\u0003{\u0003a\u0011AA`\u0003!!X\r\u001f;ve\u0016\u001cXCAAa!\u0015A\u0012\u0011X\u0019OQ\u0015\tY,V0a\u0011\u001d\t9\r\u0001C\u0001\u0003\u0013\f1aZ3u)\r\t\u00141\u001a\u0005\u0007{\u0005\u0015\u0007\u0019A\f")
public abstract class SlotSet
{
    private final String outputConfigId;
    private Map<String, Slot> slotMap;
    private volatile SlotSet$Slot$ Slot$module;
    
    private SlotSet$Slot$ Slot$lzycompute() {
        synchronized (this) {
            if (this.Slot$module == null) {
                this.Slot$module = new Serializable() {
                    public final String toString() {
                        return "Slot";
                    }
                    
                    public Slot apply(final String id, final String name) {
                        return new Slot(id, name);
                    }
                    
                    public Option<Tuple2<String, String>> unapply(final Slot x$0) {
                        return (Option<Tuple2<String, String>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.id(), (Object)x$0.name())));
                    }
                    
                    private Object readResolve() {
                        return SlotSet.this.Slot();
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.Slot$module;
        }
    }
    
    public String outputConfigId() {
        return this.outputConfigId;
    }
    
    public Map<String, Slot> slotMap() {
        return this.slotMap;
    }
    
    public void slotMap_$eq(final Map<String, Slot> x$1) {
        this.slotMap = x$1;
    }
    
    public SlotSet$Slot$ Slot() {
        return (this.Slot$module == null) ? this.Slot$lzycompute() : this.Slot$module;
    }
    
    public abstract Slot default();
    
    public abstract Map<Slot, Slot> order();
    
    @SideOnly(Side.CLIENT)
    public abstract Map<Slot, Texture> textures();
    
    public Slot get(final String id) {
        return (Slot)this.slotMap().apply((Object)id);
    }
    
    public SlotSet(final String outputConfigId) {
        this.outputConfigId = outputConfigId;
        this.slotMap = (Map<String, Slot>)Predef$.MODULE$.Map().empty();
    }
    
    public class Slot implements Product, Serializable
    {
        private final String id;
        private final String name;
        
        public String id() {
            return this.id;
        }
        
        public String name() {
            return this.name;
        }
        
        public Slot next() {
            return (Slot)this.net$bdew$lib$multiblock$data$SlotSet$Slot$$$outer().order().apply((Object)this);
        }
        
        @SideOnly(Side.CLIENT)
        public Texture texture() {
            return (Texture)this.net$bdew$lib$multiblock$data$SlotSet$Slot$$$outer().textures().apply((Object)this);
        }
        
        public Slot copy(final String id, final String name) {
            return this.net$bdew$lib$multiblock$data$SlotSet$Slot$$$outer().new Slot(id, name);
        }
        
        public String copy$default$1() {
            return this.id();
        }
        
        public String copy$default$2() {
            return this.name();
        }
        
        public String productPrefix() {
            return "Slot";
        }
        
        public int productArity() {
            return 2;
        }
        
        public Object productElement(final int x$1) {
            return switch (x$1) {
                default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                case 1 -> this.name();
                case 0 -> this.id();
            };
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof Slot;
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
                if (x$1 instanceof Slot && ((Slot)x$1).net$bdew$lib$multiblock$data$SlotSet$Slot$$$outer() == this.net$bdew$lib$multiblock$data$SlotSet$Slot$$$outer()) {
                    final Slot slot = (Slot)x$1;
                    final String id = this.id();
                    final String id2 = slot.id();
                    boolean b = false;
                    Label_0123: {
                        Label_0122: {
                            if (id == null) {
                                if (id2 != null) {
                                    break Label_0122;
                                }
                            }
                            else if (!id.equals(id2)) {
                                break Label_0122;
                            }
                            final String name = this.name();
                            final String name2 = slot.name();
                            if (name == null) {
                                if (name2 != null) {
                                    break Label_0122;
                                }
                            }
                            else if (!name.equals(name2)) {
                                break Label_0122;
                            }
                            if (slot.canEqual(this)) {
                                b = true;
                                break Label_0123;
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
        
        public /* synthetic */ SlotSet net$bdew$lib$multiblock$data$SlotSet$Slot$$$outer() {
            return SlotSet.this;
        }
        
        public Slot(final String id, final String name) {
            this.id = id;
            this.name = name;
            if (SlotSet.this == null) {
                throw null;
            }
            Product$class.$init$((Product)this);
            SlotSet.this.slotMap_$eq((Map<String, Slot>)SlotSet.this.slotMap().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)id), (Object)this)));
        }
    }
}
