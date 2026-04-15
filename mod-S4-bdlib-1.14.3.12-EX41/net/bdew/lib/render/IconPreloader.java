// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Product;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.texture.TextureMap;
import scala.sys.package$;
import net.bdew.lib.gui.IconWrapper;
import scala.Some;
import scala.None$;
import scala.Option;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import scala.runtime.BoxedUnit;
import scala.Tuple2;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Function1;
import scala.Predef$;
import scala.collection.immutable.Set;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015h\u0001B\u0001\u0003\u0001-\u0011Q\"S2p]B\u0013X\r\\8bI\u0016\u0014(BA\u0002\u0005\u0003\u0019\u0011XM\u001c3fe*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\u0007\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PU3g\u0011\u0015\u0019\u0002\u0001\"\u0001\u0015\u0003\u0019a\u0014N\\5u}Q\tQ\u0003\u0005\u0002\u0017\u00015\t!\u0001\u0003\u0005\u0019\u0001!\u0015\r\u0011\"\u0001\u001a\u0003\ri\u0017\r]\u000b\u00025A!1\u0004\t\u0012+\u001b\u0005a\"BA\u000f\u001f\u0003%IW.\\;uC\ndWM\u0003\u0002 \u001d\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005\u0005b\"aA'baB\u00111\u0005K\u0007\u0002I)\u0011QEJ\u0001\u0005Y\u0006twMC\u0001(\u0003\u0011Q\u0017M^1\n\u0005%\"#AB*ue&tw\r\u0005\u0002,Y5\t\u0001A\u0002\u0003.\u0001\u0001s#A\u0003+fqR,(/\u001a'pGN!A\u0006D\u00183!\ti\u0001'\u0003\u00022\u001d\t9\u0001K]8ek\u000e$\bCA\u00074\u0013\t!dB\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u00057Y\tU\r\u0011\"\u00018\u0003\rawnY\u000b\u0002qA\u0011\u0011\b\u0010\b\u0003\u001biJ!a\u000f\b\u0002\rA\u0013X\rZ3g\u0013\tISH\u0003\u0002<\u001d!Aq\b\fB\tB\u0003%\u0001(\u0001\u0003m_\u000e\u0004\u0003\"B\n-\t\u0003\tEC\u0001\u0016C\u0011\u00151\u0004\t1\u00019\u0011%!E\u00061AA\u0002\u0013\u0005Q)A\u0004uKb$XO]3\u0016\u0003\u0019\u0003\"a\u0012&\u000e\u0003!S!!\u0013\u0003\u0002\u0007\u001d,\u0018.\u0003\u0002L\u0011\nY\u0011jY8o/J\f\u0007\u000f]3s\u0011%iE\u00061AA\u0002\u0013\u0005a*A\u0006uKb$XO]3`I\u0015\fHCA(S!\ti\u0001+\u0003\u0002R\u001d\t!QK\\5u\u0011\u001d\u0019F*!AA\u0002\u0019\u000b1\u0001\u001f\u00132\u0011\u0019)F\u0006)Q\u0005\r\u0006AA/\u001a=ukJ,\u0007\u0005C\u0004XY\u0005\u0005I\u0011\u0001-\u0002\t\r|\u0007/\u001f\u000b\u0003UeCqA\u000e,\u0011\u0002\u0003\u0007\u0001\bC\u0004\\YE\u0005I\u0011\u0001/\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\tQL\u000b\u00029=.\nq\f\u0005\u0002aK6\t\u0011M\u0003\u0002cG\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u0003I:\t!\"\u00198o_R\fG/[8o\u0013\t1\u0017MA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq\u0001\u001b\u0017\u0002\u0002\u0013\u0005\u0013.A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002E!91\u000eLA\u0001\n\u0003a\u0017\u0001\u00049s_\u0012,8\r^!sSRLX#A7\u0011\u00055q\u0017BA8\u000f\u0005\rIe\u000e\u001e\u0005\bc2\n\t\u0011\"\u0001s\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"a\u001d<\u0011\u00055!\u0018BA;\u000f\u0005\r\te.\u001f\u0005\b'B\f\t\u00111\u0001n\u0011\u001dAH&!A\u0005Be\fq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002uB\u00191\u0010`:\u000e\u0003yI!! \u0010\u0003\u0011%#XM]1u_JD\u0001b \u0017\u0002\u0002\u0013\u0005\u0011\u0011A\u0001\tG\u0006tW)];bYR!\u00111AA\u0005!\ri\u0011QA\u0005\u0004\u0003\u000fq!a\u0002\"p_2,\u0017M\u001c\u0005\b'z\f\t\u00111\u0001t\u0011%\ti\u0001LA\u0001\n\u0003\ny!\u0001\u0005iCND7i\u001c3f)\u0005i\u0007\"CA\nY\u0005\u0005I\u0011IA\u000b\u0003!!xn\u0015;sS:<G#\u0001\u0012\t\u0013\u0005eA&!A\u0005B\u0005m\u0011AB3rk\u0006d7\u000f\u0006\u0003\u0002\u0004\u0005u\u0001\u0002C*\u0002\u0018\u0005\u0005\t\u0019A:\t\u0013\u0005\u0005\u0002\u0001#A!B\u0013Q\u0012\u0001B7ba\u0002B\u0011\"!\n\u0001\u0001\u0004%\t!a\n\u0002\u000b%\u001cwN\\:\u0016\u0005\u0005%\u0002\u0003B\u000e\u0002,)J1!!\f\u001d\u0005\r\u0019V\r\u001e\u0005\n\u0003c\u0001\u0001\u0019!C\u0001\u0003g\t\u0011\"[2p]N|F%Z9\u0015\u0007=\u000b)\u0004C\u0005T\u0003_\t\t\u00111\u0001\u0002*!A\u0011\u0011\b\u0001!B\u0013\tI#\u0001\u0004jG>t7\u000fI\u0004\n\u0003{\u0001\u0011\u0011!E\u0001\u0003\u007f\t!\u0002V3yiV\u0014X\rT8d!\rY\u0013\u0011\t\u0004\t[\u0001\t\t\u0011#\u0001\u0002DM)\u0011\u0011IA#eA1\u0011qIA'q)j!!!\u0013\u000b\u0007\u0005-c\"A\u0004sk:$\u0018.\\3\n\t\u0005=\u0013\u0011\n\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\f\u0004bB\n\u0002B\u0011\u0005\u00111\u000b\u000b\u0003\u0003\u007fA!\"a\u0005\u0002B\u0005\u0005IQIA\u000b\u0011)\tI&!\u0011\u0002\u0002\u0013\u0005\u00151L\u0001\u0006CB\u0004H.\u001f\u000b\u0004U\u0005u\u0003B\u0002\u001c\u0002X\u0001\u0007\u0001\b\u0003\u0006\u0002b\u0005\u0005\u0013\u0011!CA\u0003G\nq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002f\u0005-\u0004\u0003B\u0007\u0002haJ1!!\u001b\u000f\u0005\u0019y\u0005\u000f^5p]\"I\u0011QNA0\u0003\u0003\u0005\rAK\u0001\u0004q\u0012\u0002\u0004BCA9\u0003\u0003\n\t\u0011\"\u0003\u0002t\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t)\bE\u0002$\u0003oJ1!!\u001f%\u0005\u0019y%M[3di\"9\u0011Q\u0010\u0001\u0005\u0004\u0005}\u0014!D3oiJL(\u0007^3yiV\u0014X\rF\u0002G\u0003\u0003Cq!a!\u0002|\u0001\u0007!&A\u0001w\u0011\u001d\t9\t\u0001C\u0001\u0003\u0013\u000bQB]3hSN$XM]%d_:\u001cHcA(\u0002\f\"A\u0011QRAC\u0001\u0004\ty)A\u0002sK\u001e\u0004B!!%\u0002\"6\u0011\u00111\u0013\u0006\u0004\t\u0006U%\u0002BAL\u00033\u000b\u0001B]3oI\u0016\u0014XM\u001d\u0006\u0005\u00037\u000bi*\u0001\u0004dY&,g\u000e\u001e\u0006\u0004\u0003?C\u0011!C7j]\u0016\u001c'/\u00194u\u0013\u0011\t\u0019+a%\u0003\u0015Q+\u0007\u0010^;sK6\u000b\u0007\u000fC\u0004\u0002(\u0002!\t!!+\u0002\t%t\u0017\u000e\u001e\u000b\u0002\u001f\"9\u0011Q\u0016\u0001\u0005\u0002\u0005=\u0016\u0001\u00059sKR+\u0007\u0010^;sKN#\u0018\u000e^2i)\ry\u0015\u0011\u0017\u0005\t\u0003g\u000bY\u000b1\u0001\u00026\u0006\u0011QM\u001e\t\u0005\u0003o\u000bIM\u0004\u0003\u0002:\u0006\u0015WBAA^\u0015\u0011\ti,a0\u0002\u000b\u00154XM\u001c;\u000b\t\u0005m\u0015\u0011\u0019\u0006\u0004\u0003\u0007D\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0005\u0003\u000f\fY,\u0001\nUKb$XO]3Ti&$8\r[#wK:$\u0018\u0002BAf\u0003\u001b\u00141\u0001\u0015:f\u0015\u0011\t9-a/)\t\u0005-\u0016\u0011\u001b\t\u0005\u0003'\f\t/\u0004\u0002\u0002V*!\u0011q[Am\u00031)g/\u001a8uQ\u0006tG\r\\3s\u0015\u0011\tY.!8\u0002\r\r|W.\\8o\u0015\u0011\ty.!1\u0002\u0007\u0019lG.\u0003\u0003\u0002d\u0006U'AD*vEN\u001c'/\u001b2f\u000bZ,g\u000e\u001e")
public class IconPreloader
{
    private Map<String, TextureLoc> map;
    private Set<TextureLoc> icons;
    private volatile IconPreloader$TextureLoc$ TextureLoc$module;
    private volatile boolean bitmap$0;
    
    private Map map$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.map = (Map<String, TextureLoc>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])this.getClass().getMethods()).withFilter((Function1)new IconPreloader$$anonfun$map.IconPreloader$$anonfun$map$1(this)).flatMap((Function1)new IconPreloader$$anonfun$map.IconPreloader$$anonfun$map$2(this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.map;
        }
    }
    
    private IconPreloader$TextureLoc$ TextureLoc$lzycompute() {
        synchronized (this) {
            if (this.TextureLoc$module == null) {
                this.TextureLoc$module = new Serializable() {
                    public final String toString() {
                        return "TextureLoc";
                    }
                    
                    public TextureLoc apply(final String loc) {
                        return new TextureLoc(loc);
                    }
                    
                    public Option<String> unapply(final TextureLoc x$0) {
                        return (Option<String>)((x$0 == null) ? None$.MODULE$ : new Some((Object)x$0.loc()));
                    }
                    
                    private Object readResolve() {
                        return IconPreloader.this.TextureLoc();
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.TextureLoc$module;
        }
    }
    
    public Map<String, TextureLoc> map() {
        return (Map<String, TextureLoc>)(this.bitmap$0 ? this.map : this.map$lzycompute());
    }
    
    public Set<TextureLoc> icons() {
        return this.icons;
    }
    
    public void icons_$eq(final Set<TextureLoc> x$1) {
        this.icons = x$1;
    }
    
    public IconPreloader$TextureLoc$ TextureLoc() {
        return (this.TextureLoc$module == null) ? this.TextureLoc$lzycompute() : this.TextureLoc$module;
    }
    
    public IconWrapper entry2texture(final TextureLoc v) {
        if (v.texture() == null) {
            throw package$.MODULE$.error("Accessing unloaded texture in IconPreloader");
        }
        return v.texture();
    }
    
    public void registerIcons(final TextureMap reg) {
    }
    
    public void init() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void preTextureStitch(final TextureStitchEvent.Pre ev) {
        this.icons().foreach((Function1)new IconPreloader$$anonfun$preTextureStitch.IconPreloader$$anonfun$preTextureStitch$1(this, ev));
        this.registerIcons(ev.getMap());
    }
    
    public IconPreloader() {
        this.icons = (Set<TextureLoc>)Predef$.MODULE$.Set().empty();
    }
    
    public class TextureLoc implements Product, Serializable
    {
        private final String loc;
        private IconWrapper texture;
        
        public String loc() {
            return this.loc;
        }
        
        public IconWrapper texture() {
            return this.texture;
        }
        
        public void texture_$eq(final IconWrapper x$1) {
            this.texture = x$1;
        }
        
        public TextureLoc copy(final String loc) {
            return this.net$bdew$lib$render$IconPreloader$TextureLoc$$$outer().new TextureLoc(loc);
        }
        
        public String copy$default$1() {
            return this.loc();
        }
        
        public String productPrefix() {
            return "TextureLoc";
        }
        
        public int productArity() {
            return 1;
        }
        
        public Object productElement(final int x$1) {
            switch (x$1) {
                default: {
                    throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                }
                case 0: {
                    return this.loc();
                }
            }
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof TextureLoc;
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
                if (x$1 instanceof TextureLoc && ((TextureLoc)x$1).net$bdew$lib$render$IconPreloader$TextureLoc$$$outer() == this.net$bdew$lib$render$IconPreloader$TextureLoc$$$outer()) {
                    final TextureLoc textureLoc = (TextureLoc)x$1;
                    final String loc = this.loc();
                    final String loc2 = textureLoc.loc();
                    boolean b = false;
                    Label_0091: {
                        Label_0090: {
                            if (loc == null) {
                                if (loc2 != null) {
                                    break Label_0090;
                                }
                            }
                            else if (!loc.equals(loc2)) {
                                break Label_0090;
                            }
                            if (textureLoc.canEqual(this)) {
                                b = true;
                                break Label_0091;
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
        
        public /* synthetic */ IconPreloader net$bdew$lib$render$IconPreloader$TextureLoc$$$outer() {
            return IconPreloader.this;
        }
        
        public TextureLoc(final String loc) {
            this.loc = loc;
            if (IconPreloader.this == null) {
                throw null;
            }
            Product$class.$init$((Product)this);
            IconPreloader.this.icons_$eq((Set<TextureLoc>)IconPreloader.this.icons().$plus((Object)this));
        }
    }
}
