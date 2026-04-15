// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.collection.Seq;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.sys.package$;
import scala.runtime.BoxedUnit;
import net.bdew.lib.multiblock.network.MsgOutputCfg;
import net.minecraft.nbt.NBTTagCompound;
import scala.Enumeration;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005Mb\u0001B\u0001\u0003\u00015\u0011\u0011cT;uaV$8i\u001c8gS\u001e\u0004vn^3s\u0015\t\u0019A!\u0001\u0003eCR\f'BA\u0003\u0007\u0003)iW\u000f\u001c;jE2|7m\u001b\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001q!\u0003\u0005\u0002\u0010!5\t!!\u0003\u0002\u0012\u0005\taq*\u001e;qkR\u001cuN\u001c4jOB\u0011qbE\u0005\u0003)\t\u0011!dT;uaV$8i\u001c8gS\u001e\u00146kQ8oiJ|G\u000e\\1cY\u0016D\u0001B\u0006\u0001\u0003\u0002\u0004%\taF\u0001\u0005k:LG/F\u0001\u0019!\tIrD\u0004\u0002\u001b;5\t1DC\u0001\u001d\u0003\u0015\u00198-\u00197b\u0013\tq2$\u0001\u0004Qe\u0016$WMZ\u0005\u0003A\u0005\u0012aa\u0015;sS:<'B\u0001\u0010\u001c\u0011!\u0019\u0003A!a\u0001\n\u0003!\u0013\u0001C;oSR|F%Z9\u0015\u0005\u0015B\u0003C\u0001\u000e'\u0013\t93D\u0001\u0003V]&$\bbB\u0015#\u0003\u0003\u0005\r\u0001G\u0001\u0004q\u0012\n\u0004\u0002C\u0016\u0001\u0005\u0003\u0005\u000b\u0015\u0002\r\u0002\u000bUt\u0017\u000e\u001e\u0011\t\u000b5\u0002A\u0011\u0001\u0018\u0002\rqJg.\u001b;?)\ty\u0003\u0007\u0005\u0002\u0010\u0001!9a\u0003\fI\u0001\u0002\u0004A\u0002b\u0002\u001a\u0001\u0005\u0004%\teM\u0001\u0003S\u0012,\u0012\u0001\u000e\t\u0003kij\u0011A\u000e\u0006\u0003oa\nA\u0001\\1oO*\t\u0011(\u0001\u0003kCZ\f\u0017B\u0001\u00117\u0011\u0019a\u0004\u0001)A\u0005i\u0005\u0019\u0011\u000e\u001a\u0011\t\u000fy\u0002\u0001\u0019!C\u0001\u007f\u0005\u0019\u0011M^4\u0016\u0003\u0001\u0003\"AG!\n\u0005\t[\"A\u0002#pk\ndW\rC\u0004E\u0001\u0001\u0007I\u0011A#\u0002\u000f\u00054xm\u0018\u0013fcR\u0011QE\u0012\u0005\bS\r\u000b\t\u00111\u0001A\u0011\u0019A\u0005\u0001)Q\u0005\u0001\u0006!\u0011M^4!\u0011\u001dQ\u0005\u00011A\u0005\u0002-\u000baA]:N_\u0012,W#\u0001'\u0011\u00055\u0003fBA\bO\u0013\ty%!\u0001\u0004S'6{G-Z\u0005\u0003#J\u0013QAV1mk\u0016L!aU\u000e\u0003\u0017\u0015sW/\\3sCRLwN\u001c\u0005\b+\u0002\u0001\r\u0011\"\u0001W\u0003)\u00118/T8eK~#S-\u001d\u000b\u0003K]Cq!\u000b+\u0002\u0002\u0003\u0007A\n\u0003\u0004Z\u0001\u0001\u0006K\u0001T\u0001\beNlu\u000eZ3!\u0011\u001dY\u0006A1A\u0005\u0006q\u000bQ\u0001Z3dCf,\u0012!X\b\u0002=\u0002Bq\b9\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0004a\u0001\u0001\u0006i!X\u0001\u0007I\u0016\u001c\u0017-\u001f\u0011\t\u000b\t\u0004A\u0011A2\u0002\u0013U\u0004H-\u0019;f\u0003Z<GCA\u0013e\u0011\u0015)\u0017\r1\u0001A\u0003\u00051\b\"B4\u0001\t\u0003A\u0017\u0001\u0002:fC\u0012$\"!J5\t\u000b)4\u0007\u0019A6\u0002\u0003Q\u0004\"\u0001\\9\u000e\u00035T!A\\8\u0002\u00079\u0014GO\u0003\u0002q\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003e6\u0014aB\u0014\"U)\u0006<7i\\7q_VtG\rC\u0003u\u0001\u0011\u0005Q/A\u0003xe&$X\r\u0006\u0002&m\")!n\u001da\u0001W\")\u0001\u0010\u0001C\u0001s\u0006\u0011\u0002.\u00198eY\u0016\u001cuN\u001c4jOB\u000b7m[3u)\t)#\u0010C\u0003|o\u0002\u0007A0A\u0001n!\ri\u0018\u0011A\u0007\u0002}*\u0011q\u0010B\u0001\b]\u0016$xo\u001c:l\u0013\r\t\u0019A \u0002\r\u001bN<w*\u001e;qkR\u001cemZ\u0004\n\u0003\u000f\u0011\u0011\u0011!E\u0001\u0003\u0013\t\u0011cT;uaV$8i\u001c8gS\u001e\u0004vn^3s!\ry\u00111\u0002\u0004\t\u0003\t\t\t\u0011#\u0001\u0002\u000eM!\u00111BA\b!\rQ\u0012\u0011C\u0005\u0004\u0003'Y\"AB!osJ+g\rC\u0004.\u0003\u0017!\t!a\u0006\u0015\u0005\u0005%\u0001BCA\u000e\u0003\u0017\t\n\u0011\"\u0001\u0002\u001e\u0005YB\u0005\\3tg&t\u0017\u000e\u001e\u0013he\u0016\fG/\u001a:%I\u00164\u0017-\u001e7uIE*\"!a\b+\u0007a\t\tc\u000b\u0002\u0002$A!\u0011QEA\u0018\u001b\t\t9C\u0003\u0003\u0002*\u0005-\u0012!C;oG\",7m[3e\u0015\r\ticG\u0001\u000bC:tw\u000e^1uS>t\u0017\u0002BA\u0019\u0003O\u0011\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0001")
public class OutputConfigPower extends OutputConfig implements OutputConfigRSControllable
{
    private String unit;
    private final String id;
    private double avg;
    private Enumeration.Value rsMode;
    private final double decay;
    
    public static String $lessinit$greater$default$1() {
        return OutputConfigPower$.MODULE$.$lessinit$greater$default$1();
    }
    
    public String unit() {
        return this.unit;
    }
    
    public void unit_$eq(final String x$1) {
        this.unit = x$1;
    }
    
    @Override
    public String id() {
        return this.id;
    }
    
    public double avg() {
        return this.avg;
    }
    
    public void avg_$eq(final double x$1) {
        this.avg = x$1;
    }
    
    @Override
    public Enumeration.Value rsMode() {
        return this.rsMode;
    }
    
    @Override
    public void rsMode_$eq(final Enumeration.Value x$1) {
        this.rsMode = x$1;
    }
    
    public final double decay() {
        return 0.5;
    }
    
    public void updateAvg(final double v) {
        this.avg_$eq(this.avg() * 0.5 + 0.5 * v);
    }
    
    @Override
    public void read(final NBTTagCompound t) {
        this.avg_$eq(t.func_74769_h("avg"));
        this.rsMode_$eq(RSMode$.MODULE$.apply(t.func_74762_e("rsMode")));
        this.unit_$eq(t.func_74779_i("unit"));
    }
    
    @Override
    public void write(final NBTTagCompound t) {
        t.func_74780_a("avg", this.avg());
        t.func_74768_a("rsMode", this.rsMode().id());
        t.func_74778_a("unit", this.unit());
    }
    
    @Override
    public void handleConfigPacket(final MsgOutputCfg m) {
        if (m instanceof MsgOutputCfgRSMode) {
            final Enumeration.Value r = ((MsgOutputCfgRSMode)m).rsMode();
            this.rsMode_$eq(r);
            final BoxedUnit unit = BoxedUnit.UNIT;
            return;
        }
        throw package$.MODULE$.error(new StringOps(Predef$.MODULE$.augmentString("Invalid output config packet %s to config %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { m, this })));
    }
    
    public OutputConfigPower(final String unit) {
        this.unit = unit;
        this.id = "power";
        this.avg = 0.0;
        this.rsMode = RSMode$.MODULE$.ALWAYS();
    }
}
