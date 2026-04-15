// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import net.bdew.lib.gui.DrawTarget;
import net.bdew.lib.gui.BaseRect;
import net.bdew.lib.gui.Color$;
import net.bdew.lib.gui.Color;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.Texture;
import net.minecraft.nbt.NBTTagCompound;
import scala.collection.Seq;
import net.bdew.lib.Misc$;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import scala.collection.IndexedSeq;
import scala.Predef$;
import scala.Function1;
import scala.collection.IndexedSeq$;
import scala.collection.TraversableOnce;
import scala.runtime.BoxedUnit;
import scala.Function0;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005%f!B\u0001\u0003\u0003\u0003Y!aE*j[BdWmR3oKJL7mU3og>\u0014(BA\u0002\u0005\u0003\u001d\u0019XM\\:peNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001Qc\u0001\u0007\u0014AM\u0011\u0001!\u0004\t\u0005\u001d=\tr$D\u0001\u0003\u0013\t\u0001\"AA\tHK:,'/[2TK:\u001cxN\u001d+za\u0016\u0004\"AE\n\r\u0001\u00111A\u0003\u0001EC\u0002U\u0011\u0011\u0001V\t\u0003-q\u0001\"a\u0006\u000e\u000e\u0003aQ\u0011!G\u0001\u0006g\u000e\fG.Y\u0005\u00037a\u0011qAT8uQ&tw\r\u0005\u0002\u0018;%\u0011a\u0004\u0007\u0002\u0004\u0003:L\bC\u0001\n!\t\u0019\t\u0003\u0001\"b\u0001+\t\t!\u000b\u0003\u0005$\u0001\t\u0005\t\u0015!\u0003%\u0003\u0019\u0019\u0018p\u001d;f[B!a\"J\t \u0013\t1#A\u0001\u0007TK:\u001cxN]*zgR,W\u000eC\u0003)\u0001\u0011\u0005\u0011&\u0001\u0004=S:LGO\u0010\u000b\u0003U-\u0002BA\u0004\u0001\u0012?!)1e\na\u0001I!)Q\u0006\u0001D\u0001]\u0005Q\u0001/\u0019:b[\u0016$XM]:\u0016\u0003=\u00022\u0001\r\u001d<\u001d\t\tdG\u0004\u00023k5\t1G\u0003\u00025\u0015\u00051AH]8pizJ\u0011!G\u0005\u0003oa\tq\u0001]1dW\u0006<W-\u0003\u0002:u\tQ\u0011J\u001c3fq\u0016$7+Z9\u000b\u0005]B\u0002C\u0001\b=\u0013\ti$A\u0001\fHK:,'/[2TK:\u001cxN\u001d)be\u0006lW\r^3s\u0011!y\u0004\u0001#b\u0001\n\u0003\u0002\u0015\u0001\u00053fM\u0006,H\u000e\u001e)be\u0006lW\r^3s+\u0005Y\u0004\u0002\u0003\"\u0001\u0011\u0003\u0005\u000b\u0015B\u001e\u0002#\u0011,g-Y;miB\u000b'/Y7fi\u0016\u0014\b\u0005\u0003\u0005E\u0001!\u0015\r\u0011\"\u0001F\u00031\u0001\u0018M]1nKR,'/T1q+\u00051\u0005\u0003B$M\u001dnj\u0011\u0001\u0013\u0006\u0003\u0013*\u000b\u0011\"[7nkR\f'\r\\3\u000b\u0005-C\u0012AC2pY2,7\r^5p]&\u0011Q\n\u0013\u0002\u0004\u001b\u0006\u0004\bCA(S\u001d\t9\u0002+\u0003\u0002R1\u00051\u0001K]3eK\u001aL!a\u0015+\u0003\rM#(/\u001b8h\u0015\t\t\u0006\u0004\u0003\u0005W\u0001!\u0005\t\u0015)\u0003G\u00035\u0001\u0018M]1nKR,'/T1qA!)\u0001\f\u0001C!3\u0006a\u0001/\u0019:b[\u000ec\u0017nY6fIR11H\u0017/f[JDQaW,A\u0002m\nqaY;se\u0016tG\u000fC\u0003^/\u0002\u0007a,\u0001\u0003ji\u0016l\u0007CA0d\u001b\u0005\u0001'BA/b\u0015\t\u0011\u0007\"A\u0005nS:,7M]1gi&\u0011A\r\u0019\u0002\n\u0013R,Wn\u0015;bG.DQAZ,A\u0002\u001d\f\u0011b\u00197jG.$\u0016\u0010]3\u0011\u0005!\\W\"A5\u000b\u0005)\f\u0017!C5om\u0016tGo\u001c:z\u0013\ta\u0017NA\u0005DY&\u001c7\u000eV=qK\")an\u0016a\u0001_\u00061!-\u001e;u_:\u0004\"a\u00069\n\u0005ED\"aA%oi\")1o\u0016a\u0001#\u0005\u0019qN\u00196\t\u000bU\u0004A\u0011\t<\u0002\u001bM\fg/\u001a)be\u0006lW\r^3s)\r9(\u0010 \t\u0003/aL!!\u001f\r\u0003\tUs\u0017\u000e\u001e\u0005\u0006wR\u0004\raO\u0001\u0002a\")Q\u0010\u001ea\u0001}\u0006\u0019A/Y4\u0011\u0007}\f)!\u0004\u0002\u0002\u0002)\u0019\u00111A1\u0002\u00079\u0014G/\u0003\u0003\u0002\b\u0005\u0005!A\u0004(C)R\u000bwmQ8na>,h\u000e\u001a\u0005\b\u0003\u0017\u0001A\u0011IA\u0007\u00035aw.\u00193QCJ\fW.\u001a;feR\u00191(a\u0004\t\ru\fI\u00011\u0001\u007f\u0011\u001d\t\u0019\u0002\u0001C!\u0003+\t\u0001#[:WC2LG\rU1sC6,G/\u001a:\u0015\r\u0005]\u0011QDA\u0010!\r9\u0012\u0011D\u0005\u0004\u00037A\"a\u0002\"p_2,\u0017M\u001c\u0005\u0007w\u0006E\u0001\u0019A\u001e\t\rM\f\t\u00021\u0001\u0012\u0011\u001d\t\u0019\u0003\u0001D\u0001\u0003K\tq\u0001^3yiV\u0014X-\u0006\u0002\u0002(A!\u0011\u0011FA\u0018\u001b\t\tYCC\u0002\u0002.\u0011\t1aZ;j\u0013\u0011\t\t$a\u000b\u0003\u000fQ+\u0007\u0010^;sK\"B\u0011\u0011EA\u001b\u0003\u0013\nY\u0005\u0005\u0003\u00028\u0005\u0015SBAA\u001d\u0015\u0011\tY$!\u0010\u0002\u0015I,G.Y;oG\",'O\u0003\u0003\u0002@\u0005\u0005\u0013a\u00014nY*\u0019\u00111\t\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&!\u0011qIA\u001d\u0005!\u0019\u0016\u000eZ3P]2L\u0018!\u0002<bYV,GEAA'\u0013\u0011\ty%!\u0015\u0002\r\rc\u0015*\u0012(U\u0015\u0011\t\u0019&!\u000f\u0002\tMKG-\u001a\u0005\b\u0003/\u0002A\u0011AA-\u00031!X\r\u001f;ve\u0016\u001cu\u000e\\8s+\t\tY\u0006\u0005\u0003\u0002*\u0005u\u0013\u0002BA0\u0003W\u0011QaQ8m_JD\u0003\"!\u0016\u00026\u0005%\u00131\n\u0005\b\u0003K\u0002A\u0011IA4\u0003)!'/Y<TK:\u001cxN\u001d\u000b\bo\u0006%\u0014\u0011RAJ\u0011!\tY'a\u0019A\u0002\u00055\u0014\u0001\u0002:fGR\u0004B!a\u001c\u0002\u0004:!\u0011\u0011OAA\u001d\u0011\t\u0019(a \u000f\t\u0005U\u0014Q\u0010\b\u0005\u0003o\nYHD\u00023\u0003sJ\u0011!C\u0005\u0003\u000f!I!!\u0002\u0004\n\u0007\u00055B!C\u00028\u0003WIA!!\"\u0002\b\n!!+Z2u\u0015\r9\u00141\u0006\u0005\t\u0003\u0017\u000b\u0019\u00071\u0001\u0002\u000e\u00061A/\u0019:hKR\u0004B!!\u000b\u0002\u0010&!\u0011\u0011SA\u0016\u0005)!%/Y<UCJ<W\r\u001e\u0005\u0007g\u0006\r\u0004\u0019A\t)\u0011\u0005\r\u0014QGA%\u0003\u0017Bq!!'\u0001\t\u0003\nY*A\u0007ee\u0006<\b+\u0019:b[\u0016$XM\u001d\u000b\no\u0006u\u0015qTAQ\u0003GC\u0001\"a\u001b\u0002\u0018\u0002\u0007\u0011Q\u000e\u0005\t\u0003\u0017\u000b9\n1\u0001\u0002\u000e\"11/a&A\u0002EAq!!*\u0002\u0018\u0002\u00071(A\u0003qCJ\fW\u000e\u000b\u0005\u0002\u0018\u0006U\u0012\u0011JA&\u0001")
public abstract class SimpleGenericSensor<T, R> extends GenericSensorType<T, R>
{
    public final SensorSystem<T, R> net$bdew$lib$sensors$SimpleGenericSensor$$system;
    private GenericSensorParameter defaultParameter;
    private Map<String, GenericSensorParameter> parameterMap;
    private volatile byte bitmap$0;
    
    private GenericSensorParameter defaultParameter$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.defaultParameter = (GenericSensorParameter)this.parameters().headOption().getOrElse((Function0)new SimpleGenericSensor$$anonfun$defaultParameter.SimpleGenericSensor$$anonfun$defaultParameter$1(this));
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.defaultParameter;
        }
    }
    
    private Map parameterMap$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.parameterMap = (Map<String, GenericSensorParameter>)((TraversableOnce)this.parameters().map((Function1)new SimpleGenericSensor$$anonfun$parameterMap.SimpleGenericSensor$$anonfun$parameterMap$1(this), IndexedSeq$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.parameterMap;
        }
    }
    
    public abstract IndexedSeq<GenericSensorParameter> parameters();
    
    @Override
    public GenericSensorParameter defaultParameter() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.defaultParameter$lzycompute() : this.defaultParameter;
    }
    
    public Map<String, GenericSensorParameter> parameterMap() {
        return (Map<String, GenericSensorParameter>)(((byte)(this.bitmap$0 & 0x2) == 0) ? this.parameterMap$lzycompute() : this.parameterMap);
    }
    
    @Override
    public GenericSensorParameter paramClicked(final GenericSensorParameter current, final ItemStack item, final ClickType clickType, final int button, final T obj) {
        Label_0057: {
            if (item.func_190926_b() && button == 0) {
                final ClickType pickup = ClickType.PICKUP;
                if (clickType == null) {
                    if (pickup != null) {
                        break Label_0057;
                    }
                }
                else if (!clickType.equals(pickup)) {
                    break Label_0057;
                }
                return Misc$.MODULE$.nextInSeq((scala.collection.Seq<GenericSensorParameter>)this.parameters(), current);
            }
        }
        if (item.func_190926_b() && button == 1) {
            final ClickType pickup2 = ClickType.PICKUP;
            if (clickType == null) {
                if (pickup2 != null) {
                    return current;
                }
            }
            else if (!clickType.equals(pickup2)) {
                return current;
            }
            return Misc$.MODULE$.prevInSeq((scala.collection.Seq<GenericSensorParameter>)this.parameters(), current);
        }
        return current;
    }
    
    @Override
    public void saveParameter(final GenericSensorParameter p, final NBTTagCompound tag) {
        tag.func_74778_a("param", p.uid());
    }
    
    @Override
    public GenericSensorParameter loadParameter(final NBTTagCompound tag) {
        return (GenericSensorParameter)this.parameterMap().getOrElse((Object)tag.func_74779_i("param"), (Function0)new SimpleGenericSensor$$anonfun$loadParameter.SimpleGenericSensor$$anonfun$loadParameter$1(this));
    }
    
    @Override
    public boolean isValidParameter(final GenericSensorParameter p, final T obj) {
        return this.parameters().contains((Object)p);
    }
    
    @SideOnly(Side.CLIENT)
    public abstract Texture texture();
    
    @SideOnly(Side.CLIENT)
    public Color textureColor() {
        return Color$.MODULE$.white();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawSensor(final BaseRect<Object> rect, final DrawTarget target, final T obj) {
        target.drawTexture(rect, this.texture(), this.textureColor());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawParameter(final BaseRect<Object> rect, final DrawTarget target, final T obj, final GenericSensorParameter param) {
        if (param instanceof SimpleGenericParameter) {
            final SimpleGenericParameter simpleGenericParameter = (SimpleGenericParameter)param;
            target.drawTexture(rect, simpleGenericParameter.texture(), simpleGenericParameter.textureColor());
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else {
            target.drawTexture(rect, this.net$bdew$lib$sensors$SimpleGenericSensor$$system.DisabledParameter().texture(), this.net$bdew$lib$sensors$SimpleGenericSensor$$system.DisabledParameter().textureColor());
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
    }
    
    public SimpleGenericSensor(final SensorSystem<T, R> system) {
        super(this.net$bdew$lib$sensors$SimpleGenericSensor$$system = system);
    }
}
