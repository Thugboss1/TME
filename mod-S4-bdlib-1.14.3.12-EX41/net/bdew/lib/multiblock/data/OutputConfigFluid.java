// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.collection.mutable.Queue$;
import scala.collection.Seq;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.sys.package$;
import scala.runtime.BoxedUnit;
import net.bdew.lib.multiblock.network.MsgOutputCfg;
import scala.collection.Iterable;
import net.minecraft.nbt.NBTTagList;
import scala.collection.TraversableOnce;
import net.bdew.lib.nbt.Type$;
import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichNBTTagCompound$;
import net.minecraft.nbt.NBTTagCompound;
import scala.runtime.BoxesRunTime;
import scala.math.Numeric;
import scala.Enumeration;
import scala.collection.mutable.Queue;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]4A!\u0001\u0002\u0001\u001b\t\tr*\u001e;qkR\u001cuN\u001c4jO\u001acW/\u001b3\u000b\u0005\r!\u0011\u0001\u00023bi\u0006T!!\u0002\u0004\u0002\u00155,H\u000e^5cY>\u001c7N\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0004\u00019\u0011\u0002CA\b\u0011\u001b\u0005\u0011\u0011BA\t\u0003\u00051yU\u000f\u001e9vi\u000e{gNZ5h!\ty1#\u0003\u0002\u0015\u0005\tQr*\u001e;qkR\u001cuN\u001c4jOJ\u001b6i\u001c8ue>dG.\u00192mK\")a\u0003\u0001C\u0001/\u00051A(\u001b8jiz\"\u0012\u0001\u0007\t\u0003\u001f\u0001AQA\u0007\u0001\u0005Bm\t!!\u001b3\u0016\u0003q\u0001\"!\b\u0012\u000e\u0003yQ!a\b\u0011\u0002\t1\fgn\u001a\u0006\u0002C\u0005!!.\u0019<b\u0013\t\u0019cD\u0001\u0004TiJLgn\u001a\u0005\bK\u0001\u0011\r\u0011\"\u0001'\u0003\u00191\u0018\r\\;fgV\tq\u0005E\u0002)_Ej\u0011!\u000b\u0006\u0003U-\nq!\\;uC\ndWM\u0003\u0002-[\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\u000b\u00039\nQa]2bY\u0006L!\u0001M\u0015\u0003\u000bE+X-^3\u0011\u0005I\u001aT\"A\u0017\n\u0005Qj#A\u0002#pk\ndW\r\u0003\u00047\u0001\u0001\u0006IaJ\u0001\bm\u0006dW/Z:!\u0011\u001dA\u0004\u00011A\u0005\u0002e\naA]:N_\u0012,W#\u0001\u001e\u0011\u0005mrdBA\b=\u0013\ti$!\u0001\u0004S'6{G-Z\u0005\u0003\u007f\u0001\u0013QAV1mk\u0016L!!Q\u0017\u0003\u0017\u0015sW/\\3sCRLwN\u001c\u0005\b\u0007\u0002\u0001\r\u0011\"\u0001E\u0003)\u00118/T8eK~#S-\u001d\u000b\u0003\u000b\"\u0003\"A\r$\n\u0005\u001dk#\u0001B+oSRDq!\u0013\"\u0002\u0002\u0003\u0007!(A\u0002yIEBaa\u0013\u0001!B\u0013Q\u0014a\u0002:t\u001b>$W\r\t\u0005\b\u001b\u0002\u0011\r\u0011\"\u0002O\u0003\u0015!\u0018nY6t+\u0005yu\"\u0001)\u001e\u0003QAaA\u0015\u0001!\u0002\u001by\u0015A\u0002;jG.\u001c\b\u0005C\u0003U\u0001\u0011\u0005Q+A\u0002bm\u001e,\u0012!\r\u0005\u0006/\u0002!\t\u0001W\u0001\nkB$\u0017\r^3Bm\u001e$\"!R-\t\u000bi3\u0006\u0019A\u0019\u0002\u0003YDQ\u0001\u0018\u0001\u0005\u0002u\u000bAA]3bIR\u0011QI\u0018\u0005\u0006?n\u0003\r\u0001Y\u0001\u0002iB\u0011\u0011MZ\u0007\u0002E*\u00111\rZ\u0001\u0004]\n$(BA3\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002hE\nqaJ\u0011+UC\u001e\u001cu.\u001c9pk:$\u0007\"B5\u0001\t\u0003Q\u0017!B<sSR,GCA#l\u0011\u0015y\u0006\u000e1\u0001a\u0011\u0015i\u0007\u0001\"\u0001o\u0003IA\u0017M\u001c3mK\u000e{gNZ5h!\u0006\u001c7.\u001a;\u0015\u0005\u0015{\u0007\"\u00029m\u0001\u0004\t\u0018!A7\u0011\u0005I,X\"A:\u000b\u0005Q$\u0011a\u00028fi^|'o[\u0005\u0003mN\u0014A\"T:h\u001fV$\b/\u001e;DM\u001e\u0004")
public class OutputConfigFluid extends OutputConfig implements OutputConfigRSControllable
{
    private final Queue<Object> values;
    private Enumeration.Value rsMode;
    private final int ticks;
    
    @Override
    public String id() {
        return "fluid";
    }
    
    public Queue<Object> values() {
        return this.values;
    }
    
    @Override
    public Enumeration.Value rsMode() {
        return this.rsMode;
    }
    
    @Override
    public void rsMode_$eq(final Enumeration.Value x$1) {
        this.rsMode = x$1;
    }
    
    public final int ticks() {
        return 20;
    }
    
    public double avg() {
        return BoxesRunTime.unboxToDouble(this.values().sum((Numeric)Numeric.Numeric$DoubleIsFractional$.MODULE$)) / this.values().size();
    }
    
    public void updateAvg(final double v) {
        this.values().$plus$eq((Object)BoxesRunTime.boxToDouble(v));
        if (this.values().size() > 20) {
            this.values().dequeue();
        }
    }
    
    @Override
    public void read(final NBTTagCompound t) {
        this.values().clear();
        this.values().$plus$plus$eq((TraversableOnce)RichNBTTagCompound$.MODULE$.getList$extension(PimpVanilla$.MODULE$.pimpNBT(t), "values", Type$.MODULE$.TDouble()));
        this.rsMode_$eq(RSMode$.MODULE$.apply(t.func_74762_e("rsMode")));
    }
    
    @Override
    public void write(final NBTTagCompound t) {
        final NBTTagList l = new NBTTagList();
        RichNBTTagCompound$.MODULE$.setList$extension(PimpVanilla$.MODULE$.pimpNBT(t), "values", (scala.collection.Iterable<Object>)this.values(), Type$.MODULE$.TDouble());
        t.func_74768_a("rsMode", this.rsMode().id());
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
    
    public OutputConfigFluid() {
        this.values = (Queue<Object>)Queue$.MODULE$.empty();
        this.rsMode = RSMode$.MODULE$.ALWAYS();
    }
}
