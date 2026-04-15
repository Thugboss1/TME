// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import scala.collection.mutable.Map$;
import net.bdew.lib.Misc$;
import net.bdew.lib.BdLib$;
import net.bdew.lib.gui.DrawTarget;
import net.bdew.lib.gui.BaseRect;
import scala.Predef;
import scala.collection.immutable.StringOps;
import scala.Option;
import scala.collection.IndexedSeq;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import scala.collection.Seq;
import scala.Predef$;
import scala.package$;
import scala.collection.immutable.Vector;
import scala.runtime.BoxedUnit;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.Texture;
import scala.collection.mutable.Map;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\tUb!B\u0001\u0003\u0003\u0003Y!\u0001D*f]N|'oU=ti\u0016l'BA\u0002\u0005\u0003\u001d\u0019XM\\:peNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001Qc\u0001\u0007'/M\u0011\u0001!\u0004\t\u0003\u001dEi\u0011a\u0004\u0006\u0002!\u0005)1oY1mC&\u0011!c\u0004\u0002\u0007\u0003:L(+\u001a4\t\u0011Q\u0001!\u0011!Q\u0001\nU\tQ\u0002Z3gCVdGOU3tk2$\bC\u0001\f\u0018\u0019\u0001!Q\u0001\u0007\u0001C\u0002e\u0011\u0011AU\t\u00035u\u0001\"AD\u000e\n\u0005qy!a\u0002(pi\"Lgn\u001a\t\u0003\u001dyI!aH\b\u0003\u0007\u0005s\u0017\u0010C\u0003\"\u0001\u0011\u0005!%\u0001\u0004=S:LGO\u0010\u000b\u0003G!\u0002B\u0001\n\u0001&+5\t!\u0001\u0005\u0002\u0017M\u0011)q\u0005\u0001b\u00013\t\tA\u000bC\u0003\u0015A\u0001\u0007Q\u0003C\u0004+\u0001\t\u0007I\u0011A\u0016\u0002\u00075\f\u0007/F\u0001-!\u0011i#\u0007N\u001e\u000e\u00039R!a\f\u0019\u0002\u000f5,H/\u00192mK*\u0011\u0011gD\u0001\u000bG>dG.Z2uS>t\u0017BA\u001a/\u0005\ri\u0015\r\u001d\t\u0003kar!A\u0004\u001c\n\u0005]z\u0011A\u0002)sK\u0012,g-\u0003\u0002:u\t11\u000b\u001e:j]\u001eT!aN\b\u0011\t\u0011bT%F\u0005\u0003{\t\u0011\u0011cR3oKJL7mU3og>\u0014H+\u001f9f\u0011\u0019y\u0004\u0001)A\u0005Y\u0005!Q.\u00199!\u0011\u0015\t\u0005\u0001\"\u0001C\u0003\r9W\r\u001e\u000b\u0003\u0007\u001a\u00032A\u0004#<\u0013\t)uB\u0001\u0004PaRLwN\u001c\u0005\u0006\u000f\u0002\u0003\r\u0001N\u0001\u0004k&$\u0007\"B%\u0001\t\u0003Q\u0015\u0001\u0003:fO&\u001cH/\u001a:\u0016\u0005-kEC\u0001'Q!\t1R\nB\u0003O\u0011\n\u0007qJA\u0001[#\tQ2\bC\u0003R\u0011\u0002\u0007A*A\u0001t\u0011\u0015\u0019\u0006A\"\u0001U\u0003=!\u0017n]1cY\u0016$G+\u001a=ukJ,W#A+\u0011\u0005YKV\"A,\u000b\u0005a#\u0011aA4vS&\u0011!l\u0016\u0002\b)\u0016DH/\u001e:fQ\u0011\u0011FLZ4\u0011\u0005u#W\"\u00010\u000b\u0005}\u0003\u0017A\u0003:fY\u0006,hn\u00195fe*\u0011\u0011MY\u0001\u0004M6d'BA2\t\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!!\u001a0\u0003\u0011MKG-Z(oYf\fQA^1mk\u0016$\u0013\u0001[\u0005\u0003S*\faa\u0011'J\u000b:#&BA6_\u0003\u0011\u0019\u0016\u000eZ3\t\u000b5\u0004a\u0011\u00018\u0002%1|7-\u00197ju\u0006$\u0018n\u001c8Qe\u00164\u0017\u000e_\u000b\u0002i!)\u0001\u000f\u0001D\u0001c\u0006QAM]1x%\u0016\u001cX\u000f\u001c;\u0015\u000bI,x/a\u0006\u0011\u00059\u0019\u0018B\u0001;\u0010\u0005\u0011)f.\u001b;\t\u000bY|\u0007\u0019A\u000b\u0002\rI,7/\u001e7u\u0011\u0015Ax\u000e1\u0001z\u0003\u0011\u0011Xm\u0019;\u0011\u0007i\f\tBD\u0002|\u0003\u001bq1\u0001`A\u0006\u001d\ri\u0018\u0011\u0002\b\u0004}\u0006\u001dabA@\u0002\u00065\u0011\u0011\u0011\u0001\u0006\u0004\u0003\u0007Q\u0011A\u0002\u001fs_>$h(C\u0001\n\u0013\t9\u0001\"\u0003\u0002\u0006\r%\u0011\u0001\fB\u0005\u0004\u0003\u001f9\u0016a\u00029bG.\fw-Z\u0005\u0005\u0003'\t)B\u0001\u0003SK\u000e$(bAA\b/\"9\u0011\u0011D8A\u0002\u0005m\u0011A\u0002;be\u001e,G\u000fE\u0002W\u0003;I1!a\bX\u0005)!%/Y<UCJ<W\r\u001e\u0015\u0005_r3w\rC\u0004\u0002&\u00011\t!a\n\u0002-\u001d,G\u000fT8dC2L'0\u001a3SKN,H\u000e\u001e+fqR$2\u0001NA\u0015\u0011\u00191\u00181\u0005a\u0001+!*\u00111\u0005/gO\u001a9\u0011q\u0006\u0001\u0002\u0002\u0005E\"AC*f]N|'\u000fV=qKN\u0019\u0011QF\u001e\t\u000f\u0005\ni\u0003\"\u0001\u00026Q\u0011\u0011q\u0007\t\u0005\u0003s\ti#D\u0001\u0001\r\u001d\ti\u0004AA\u0001\u0003\u007f\u0011qbU3og>\u0014\b+\u0019:b[\u0016$XM]\n\u0005\u0003w\t\t\u0005E\u0002%\u0003\u0007J1!!\u0012\u0003\u0005Y9UM\\3sS\u000e\u001cVM\\:peB\u000b'/Y7fi\u0016\u0014\bbB\u0011\u0002<\u0011\u0005\u0011\u0011\n\u000b\u0003\u0003\u0017\u0002B!!\u000f\u0002<\u00199\u0011q\n\u0001\u0002\u0002\u0005E#\u0001D*j[BdWmU3og>\u00148\u0003BA'\u0003'\u0002R\u0001JA+KUI1!a\u0016\u0003\u0005M\u0019\u0016.\u001c9mK\u001e+g.\u001a:jGN+gn]8s\u0011\u001d\t\u0013Q\nC\u0001\u00037\"\"!!\u0018\u0011\t\u0005e\u0012Q\n\u0004\b\u0003C\u0002\u0011\u0011AA2\u0005=\u0019\u0016.\u001c9mKB\u000b'/Y7fi\u0016\u00148\u0003BA0\u0003K\u00022\u0001JA4\u0013\r\tIG\u0001\u0002\u0017'&l\u0007\u000f\\3HK:,'/[2QCJ\fW.\u001a;fe\"9\u0011%a\u0018\u0005\u0002\u00055DCAA8!\u0011\tI$a\u0018\b\u000f\u0005M\u0004\u0001#\u0001\u0002v\u0005\tB)[:bE2,G\rU1sC6,G/\u001a:\u0011\t\u0005e\u0012q\u000f\u0004\b\u0003s\u0002\u0001\u0012AA>\u0005E!\u0015n]1cY\u0016$\u0007+\u0019:b[\u0016$XM]\n\u0005\u0003o\ny\u0007C\u0004\"\u0003o\"\t!a \u0015\u0005\u0005U\u0004\"C$\u0002x\t\u0007I\u0011IAB+\t\t)\t\u0005\u0003\u0002\b\u0006EUBAAE\u0015\u0011\tY)!$\u0002\t1\fgn\u001a\u0006\u0003\u0003\u001f\u000bAA[1wC&\u0019\u0011(!#\t\u0013\u0005U\u0015q\u000fQ\u0001\n\u0005\u0015\u0015\u0001B;jI\u0002Bq!!'\u0002x\u0011\u0005C+A\u0004uKb$XO]3)\u000b\u0005]ELZ4\b\u000f\u0005}\u0005\u0001#\u0001\u0002\"\u0006qA)[:bE2,GmU3og>\u0014\b\u0003BA\u001d\u0003G3q!!*\u0001\u0011\u0003\t9K\u0001\bESN\f'\r\\3e'\u0016t7o\u001c:\u0014\t\u0005\r\u0016Q\f\u0005\bC\u0005\rF\u0011AAV)\t\t\t\u000b\u0003\u0005\u00020\u0006\rF\u0011IAY\u0003)\u0001\u0018M]1nKR,'o]\u000b\u0003\u0003g\u0003b!!.\u0002<\u0006}VBAA\\\u0015\r\tI\fM\u0001\nS6lW\u000f^1cY\u0016LA!!0\u00028\n1a+Z2u_JtA!!\u000f\u0002r!9q)a)\u0005B\u0005\r\u0005\u0002CAc\u0003G#\t%a2\u0002\u0019A\f'/Y7DY&\u001c7.\u001a3\u0015\u0019\u0005\u0005\u0013\u0011ZAg\u0003?\fy/!?\t\u0011\u0005-\u00171\u0019a\u0001\u0003\u0003\nqaY;se\u0016tG\u000f\u0003\u0005\u0002P\u0006\r\u0007\u0019AAi\u0003\u0011IG/Z7\u0011\t\u0005M\u00171\\\u0007\u0003\u0003+TA!a4\u0002X*\u0019\u0011\u0011\u001c\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018\u0002BAo\u0003+\u0014\u0011\"\u0013;f[N#\u0018mY6\t\u0011\u0005\u0005\u00181\u0019a\u0001\u0003G\f\u0011b\u00197jG.$\u0016\u0010]3\u0011\t\u0005\u0015\u00181^\u0007\u0003\u0003OTA!!;\u0002X\u0006I\u0011N\u001c<f]R|'/_\u0005\u0005\u0003[\f9OA\u0005DY&\u001c7\u000eV=qK\"A\u0011\u0011_Ab\u0001\u0004\t\u00190\u0001\u0004ckR$xN\u001c\t\u0004\u001d\u0005U\u0018bAA|\u001f\t\u0019\u0011J\u001c;\t\u000f\u0005m\u00181\u0019a\u0001K\u0005\u0019qN\u00196\t\u0011\u0005}\u00181\u0015C!\u0005\u0003\t\u0011bZ3u%\u0016\u001cX\u000f\u001c;\u0015\u000bU\u0011\u0019Aa\u0002\t\u0011\t\u0015\u0011Q a\u0001\u0003\u0003\nQ\u0001]1sC6Dq!a?\u0002~\u0002\u0007Q\u0005C\u0004\u0002\u001a\u0006\rF\u0011\t+)\u000b\t%ALZ4\b\u000f\t=\u0001\u0001#\u0001\u0003\u0012\u0005\u0011B)[:bE2,GmU3og>\u0014\b+Y5s!\u0011\tIDa\u0005\u0007\u000f\tU\u0001\u0001#\u0001\u0003\u0018\t\u0011B)[:bE2,GmU3og>\u0014\b+Y5s'\u0011\u0011\u0019B!\u0007\u0011\u000b\u0011\u0012Y\"J\u000b\n\u0007\tu!A\u0001\u0006TK:\u001cxN\u001d)bSJDq!\tB\n\t\u0003\u0011\t\u0003\u0006\u0002\u0003\u0012!Q!Q\u0005B\n\u0003\u0003%IAa\n\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0005S\u0001B!a\"\u0003,%!!QFAE\u0005\u0019y%M[3di\"9!\u0011\u0007\u0001\u0005\u0002\tM\u0012\u0001B5oSR$\u0012A\u001d")
public abstract class SensorSystem<T, R>
{
    public final R net$bdew$lib$sensors$SensorSystem$$defaultResult;
    private final Map<String, GenericSensorType<T, R>> map;
    private volatile SensorSystem$DisabledParameter$ DisabledParameter$module;
    private volatile SensorSystem$DisabledSensor$ DisabledSensor$module;
    private volatile SensorSystem$DisabledSensorPair$ DisabledSensorPair$module;
    
    private SensorSystem$DisabledParameter$ DisabledParameter$lzycompute() {
        synchronized (this) {
            if (this.DisabledParameter$module == null) {
                this.DisabledParameter$module = new SimpleParameter(this) {
                    private final String uid = "disabled";
                    
                    @Override
                    public String uid() {
                        return this.uid;
                    }
                    
                    @SideOnly(Side.CLIENT)
                    @Override
                    public Texture texture() {
                        return this.net$bdew$lib$sensors$SensorSystem$DisabledParameter$$$outer().disabledTexture();
                    }
                    
                    public /* synthetic */ SensorSystem net$bdew$lib$sensors$SensorSystem$DisabledParameter$$$outer() {
                        return SensorSystem.this;
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.DisabledParameter$module;
        }
    }
    
    private SensorSystem$DisabledSensor$ DisabledSensor$lzycompute() {
        synchronized (this) {
            if (this.DisabledSensor$module == null) {
                this.DisabledSensor$module = new SimpleSensor(this) {
                    public Vector<SensorSystem$DisabledParameter$> parameters() {
                        return (Vector<SensorSystem$DisabledParameter$>)package$.MODULE$.Vector().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new SensorSystem$DisabledParameter$[] { this.net$bdew$lib$sensors$SensorSystem$DisabledSensor$$$outer().DisabledParameter() }));
                    }
                    
                    @Override
                    public String uid() {
                        return "disabled";
                    }
                    
                    @Override
                    public GenericSensorParameter paramClicked(final GenericSensorParameter current, final ItemStack item, final ClickType clickType, final int button, final T obj) {
                        return this.net$bdew$lib$sensors$SensorSystem$DisabledSensor$$$outer().DisabledParameter();
                    }
                    
                    @Override
                    public R getResult(final GenericSensorParameter param, final T obj) {
                        return this.net$bdew$lib$sensors$SensorSystem$DisabledSensor$$$outer().net$bdew$lib$sensors$SensorSystem$$defaultResult;
                    }
                    
                    @SideOnly(Side.CLIENT)
                    @Override
                    public Texture texture() {
                        return this.net$bdew$lib$sensors$SensorSystem$DisabledSensor$$$outer().disabledTexture();
                    }
                    
                    public /* synthetic */ SensorSystem net$bdew$lib$sensors$SensorSystem$DisabledSensor$$$outer() {
                        return SensorSystem.this;
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.DisabledSensor$module;
        }
    }
    
    private SensorSystem$DisabledSensorPair$ DisabledSensorPair$lzycompute() {
        synchronized (this) {
            if (this.DisabledSensorPair$module == null) {
                this.DisabledSensorPair$module = new SensorPair<T, R>() {
                    private Object readResolve() {
                        return SensorSystem.this.DisabledSensorPair();
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.DisabledSensorPair$module;
        }
    }
    
    public Map<String, GenericSensorType<T, R>> map() {
        return this.map;
    }
    
    public Option<GenericSensorType<T, R>> get(final String uid) {
        return (Option<GenericSensorType<T, R>>)this.map().get((Object)uid);
    }
    
    public <Z extends GenericSensorType<T, R>> Z register(final Z s) {
        if (this.map().isDefinedAt((Object)s.uid())) {
            throw scala.sys.package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("Duplicate sensor ID: %s (%s / %s)")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { s.uid(), this.map().apply((Object)s.uid()), s })));
        }
        this.map().$plus$eq(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)s.uid()), (Object)s));
        return s;
    }
    
    @SideOnly(Side.CLIENT)
    public abstract Texture disabledTexture();
    
    public abstract String localizationPrefix();
    
    @SideOnly(Side.CLIENT)
    public abstract void drawResult(final R p0, final BaseRect<Object> p1, final DrawTarget p2);
    
    @SideOnly(Side.CLIENT)
    public abstract String getLocalizedResultText(final R p0);
    
    public SensorSystem$DisabledParameter$ DisabledParameter() {
        return (this.DisabledParameter$module == null) ? this.DisabledParameter$lzycompute() : this.DisabledParameter$module;
    }
    
    public SensorSystem$DisabledSensor$ DisabledSensor() {
        return (this.DisabledSensor$module == null) ? this.DisabledSensor$lzycompute() : this.DisabledSensor$module;
    }
    
    public SensorSystem$DisabledSensorPair$ DisabledSensorPair() {
        return (this.DisabledSensorPair$module == null) ? this.DisabledSensorPair$lzycompute() : this.DisabledSensorPair$module;
    }
    
    public void init() {
        BdLib$.MODULE$.logDebug("Initialized sensor system %s for mod %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.getClass().getName(), Misc$.MODULE$.getActiveModId() }));
    }
    
    public SensorSystem(final R defaultResult) {
        this.net$bdew$lib$sensors$SensorSystem$$defaultResult = defaultResult;
        this.map = (Map<String, GenericSensorType<T, R>>)Map$.MODULE$.empty();
    }
    
    public abstract class SensorType extends GenericSensorType<T, R>
    {
        public SensorType() {
            if (SensorSystem.this == null) {
                throw null;
            }
            super(SensorSystem.this);
        }
    }
    
    public abstract class SensorParameter extends GenericSensorParameter
    {
        public SensorParameter() {
            if (SensorSystem.this == null) {
                throw null;
            }
            super(SensorSystem.this);
        }
    }
    
    public abstract class SimpleSensor extends SimpleGenericSensor<T, R>
    {
        public SimpleSensor() {
            if (SensorSystem.this == null) {
                throw null;
            }
            super(SensorSystem.this);
        }
    }
    
    public abstract class SimpleParameter extends SimpleGenericParameter
    {
        public SimpleParameter() {
            if (SensorSystem.this == null) {
                throw null;
            }
            super(SensorSystem.this);
        }
    }
}
