// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.bdew.lib.gui.DrawTarget;
import net.bdew.lib.gui.BaseRect;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import scala.collection.mutable.StringBuilder;
import net.bdew.lib.Misc$;
import scala.collection.Seq;
import scala.Predef$;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005}e!B\u0001\u0003\u0003\u0003Y!!E$f]\u0016\u0014\u0018nY*f]N|'\u000fV=qK*\u00111\u0001B\u0001\bg\u0016t7o\u001c:t\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001U\u0019AbG\u0013\u0014\u0005\u0001i\u0001C\u0001\b\u0012\u001b\u0005y!\"\u0001\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005Iy!AB!osJ+g\r\u0003\u0005\u0015\u0001\t\u0005\t\u0015!\u0003\u0016\u0003\u0019\u0019\u0018p\u001d;f[B!acF\r%\u001b\u0005\u0011\u0011B\u0001\r\u0003\u00051\u0019VM\\:peNK8\u000f^3n!\tQ2\u0004\u0004\u0001\u0005\rq\u0001\u0001R1\u0001\u001e\u0005\u0005!\u0016C\u0001\u0010\"!\tqq$\u0003\u0002!\u001f\t9aj\u001c;iS:<\u0007C\u0001\b#\u0013\t\u0019sBA\u0002B]f\u0004\"AG\u0013\u0005\r\u0019\u0002AQ1\u0001\u001e\u0005\u0005\u0011\u0006\"\u0002\u0015\u0001\t\u0003I\u0013A\u0002\u001fj]&$h\b\u0006\u0002+WA!a\u0003A\r%\u0011\u0015!r\u00051\u0001\u0016\u0011\u0015i\u0003A\"\u0001/\u0003\r)\u0018\u000eZ\u000b\u0002_A\u0011\u0001g\r\b\u0003\u001dEJ!AM\b\u0002\rA\u0013X\rZ3g\u0013\t!TG\u0001\u0004TiJLgn\u001a\u0006\u0003e=AQa\u000e\u0001\u0005\u0002a\n!bZ3u)>|G\u000e^5q)\tIT\tE\u0002;\u0005>r!a\u000f!\u000f\u0005qzT\"A\u001f\u000b\u0005yR\u0011A\u0002\u001fs_>$h(C\u0001\u0011\u0013\t\tu\"A\u0004qC\u000e\\\u0017mZ3\n\u0005\r#%\u0001\u0002'jgRT!!Q\b\t\u000b\u00193\u0004\u0019A\r\u0002\u0007=\u0014'\u000eC\u0003I\u0001\u0011\u0005\u0011*A\bhKR\u0004\u0016M]1n)>|G\u000e^5q)\rI$j\u0013\u0005\u0006\r\u001e\u0003\r!\u0007\u0005\u0006\u0019\u001e\u0003\r!T\u0001\u0006a\u0006\u0014\u0018-\u001c\t\u0003-9K!a\u0014\u0002\u0003-\u001d+g.\u001a:jGN+gn]8s!\u0006\u0014\u0018-\\3uKJDQ!\u0015\u0001\u0005\u0002I\u000bQ\u0002\\8dC2L'0\u001a3OC6,W#A*\u0011\u0005QKV\"A+\u000b\u0005Y;\u0016\u0001\u00027b]\u001eT\u0011\u0001W\u0001\u0005U\u00064\u0018-\u0003\u00025+\")1\f\u0001D\u00019\u0006\u0001B-\u001a4bk2$\b+\u0019:b[\u0016$XM]\u000b\u0002\u001b\")a\f\u0001D\u0001?\u0006a\u0001/\u0019:b[\u000ec\u0017nY6fIR1Q\n\u00192lgbDQ!Y/A\u00025\u000bqaY;se\u0016tG\u000fC\u0003d;\u0002\u0007A-\u0001\u0003ji\u0016l\u0007CA3j\u001b\u00051'BA2h\u0015\tA\u0007\"A\u0005nS:,7M]1gi&\u0011!N\u001a\u0002\n\u0013R,Wn\u0015;bG.DQ\u0001\\/A\u00025\f\u0011b\u00197jG.$\u0016\u0010]3\u0011\u00059\fX\"A8\u000b\u0005A<\u0017!C5om\u0016tGo\u001c:z\u0013\t\u0011xNA\u0005DY&\u001c7\u000eV=qK\")A/\u0018a\u0001k\u00061!-\u001e;u_:\u0004\"A\u0004<\n\u0005]|!aA%oi\")a)\u0018a\u00013!)!\u0010\u0001D\u0001w\u0006i1/\u0019<f!\u0006\u0014\u0018-\\3uKJ$B\u0001`@\u0002\u0004A\u0011a\"`\u0005\u0003}>\u0011A!\u00168ji\"1\u0011\u0011A=A\u00025\u000b\u0011\u0001\u001d\u0005\b\u0003\u000bI\b\u0019AA\u0004\u0003\r!\u0018m\u001a\t\u0005\u0003\u0013\ty!\u0004\u0002\u0002\f)\u0019\u0011QB4\u0002\u00079\u0014G/\u0003\u0003\u0002\u0012\u0005-!A\u0004(C)R\u000bwmQ8na>,h\u000e\u001a\u0005\b\u0003+\u0001a\u0011AA\f\u00035aw.\u00193QCJ\fW.\u001a;feR\u0019Q*!\u0007\t\u0011\u0005\u0015\u00111\u0003a\u0001\u0003\u000fAq!!\b\u0001\r\u0003\ty\"\u0001\tjgZ\u000bG.\u001b3QCJ\fW.\u001a;feR1\u0011\u0011EA\u0014\u0003S\u00012ADA\u0012\u0013\r\t)c\u0004\u0002\b\u0005>|G.Z1o\u0011\u001d\t\t!a\u0007A\u00025CaARA\u000e\u0001\u0004I\u0002bBA\u0017\u0001\u0019\u0005\u0011qF\u0001\nO\u0016$(+Z:vYR$R\u0001JA\u0019\u0003gAa\u0001TA\u0016\u0001\u0004i\u0005B\u0002$\u0002,\u0001\u0007\u0011\u0004C\u0004\u00028\u00011\t!!\u000f\u0002\u0015\u0011\u0014\u0018m^*f]N|'\u000fF\u0004}\u0003w\ty&a\u001b\t\u0011\u0005u\u0012Q\u0007a\u0001\u0003\u007f\tAA]3diB!\u0011\u0011IA-\u001d\u0011\t\u0019%!\u0016\u000f\t\u0005\u0015\u0013\u0011\u000b\b\u0005\u0003\u000f\nyE\u0004\u0003\u0002J\u00055cb\u0001\u001f\u0002L%\t\u0011\"\u0003\u0002\b\u0011%\u0011QAB\u0005\u0004\u0003'\"\u0011aA4vS&\u0019\u0011)a\u0016\u000b\u0007\u0005MC!\u0003\u0003\u0002\\\u0005u#\u0001\u0002*fGRT1!QA,\u0011!\t\t'!\u000eA\u0002\u0005\r\u0014A\u0002;be\u001e,G\u000f\u0005\u0003\u0002f\u0005\u001dTBAA,\u0013\u0011\tI'a\u0016\u0003\u0015\u0011\u0013\u0018m\u001e+be\u001e,G\u000f\u0003\u0004G\u0003k\u0001\r!\u0007\u0015\t\u0003k\ty'a!\u0002\u0006B!\u0011\u0011OA@\u001b\t\t\u0019H\u0003\u0003\u0002v\u0005]\u0014A\u0003:fY\u0006,hn\u00195fe*!\u0011\u0011PA>\u0003\r1W\u000e\u001c\u0006\u0004\u0003{B\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0005\u0003\u0003\u000b\u0019H\u0001\u0005TS\u0012,wJ\u001c7z\u0003\u00151\u0018\r\\;fI\t\t9)\u0003\u0003\u0002\n\u0006-\u0015AB\"M\u0013\u0016sEK\u0003\u0003\u0002\u000e\u0006M\u0014\u0001B*jI\u0016Dq!!%\u0001\r\u0003\t\u0019*A\u0007ee\u0006<\b+\u0019:b[\u0016$XM\u001d\u000b\ny\u0006U\u0015qSAM\u00037C\u0001\"!\u0010\u0002\u0010\u0002\u0007\u0011q\b\u0005\t\u0003C\ny\t1\u0001\u0002d!1a)a$A\u0002eAa\u0001TAH\u0001\u0004i\u0005\u0006CAH\u0003_\n\u0019)!\"")
public abstract class GenericSensorType<T, R>
{
    private final SensorSystem<T, R> system;
    
    public abstract String uid();
    
    public List<String> getTooltip(final T obj) {
        return (List<String>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { this.localizedName() }));
    }
    
    public List<String> getParamTooltip(final T obj, final GenericSensorParameter param) {
        return (List<String>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { param.localizedName() }));
    }
    
    public String localizedName() {
        return Misc$.MODULE$.toLocal(new StringBuilder().append((Object)this.system.localizationPrefix()).append((Object)".").append((Object)this.uid()).toString());
    }
    
    public abstract GenericSensorParameter defaultParameter();
    
    public abstract GenericSensorParameter paramClicked(final GenericSensorParameter p0, final ItemStack p1, final ClickType p2, final int p3, final T p4);
    
    public abstract void saveParameter(final GenericSensorParameter p0, final NBTTagCompound p1);
    
    public abstract GenericSensorParameter loadParameter(final NBTTagCompound p0);
    
    public abstract boolean isValidParameter(final GenericSensorParameter p0, final T p1);
    
    public abstract R getResult(final GenericSensorParameter p0, final T p1);
    
    @SideOnly(Side.CLIENT)
    public abstract void drawSensor(final BaseRect<Object> p0, final DrawTarget p1, final T p2);
    
    @SideOnly(Side.CLIENT)
    public abstract void drawParameter(final BaseRect<Object> p0, final DrawTarget p1, final T p2, final GenericSensorParameter p3);
    
    public GenericSensorType(final SensorSystem<T, R> system) {
        this.system = system;
        system.register(this);
    }
}
