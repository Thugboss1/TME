// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.Misc$;
import scala.Predef$;
import scala.runtime.RichFloat$;
import net.minecraft.item.ItemStack;
import net.bdew.lib.power.ItemPoweredBase;
import scala.reflect.ScalaSignature;
import net.darkhax.tesla.api.ITeslaHolder;
import net.darkhax.tesla.api.ITeslaConsumer;

@ScalaSignature(bytes = "\u0006\u0001=3A!\u0001\u0002\u0001\u0017\t\tB+Z:mC\u000e{gn];nKJLE/Z7\u000b\u0005\r!\u0011!\u00029po\u0016\u0014(BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\r)y\u0001\"!\u0004\n\u000e\u00039Q!a\u0004\t\u0002\t1\fgn\u001a\u0006\u0002#\u0005!!.\u0019<b\u0013\t\u0019bB\u0001\u0004PE*,7\r\u001e\t\u0003+qi\u0011A\u0006\u0006\u0003/a\t1!\u00199j\u0015\tI\"$A\u0003uKNd\u0017M\u0003\u0002\u001c\u0011\u00059A-\u0019:lQ\u0006D\u0018BA\u000f\u0017\u00059IE+Z:mC\u000e{gn];nKJ\u0004\"!F\u0010\n\u0005\u00012\"\u0001D%UKNd\u0017\rS8mI\u0016\u0014\b\u0002\u0003\u0012\u0001\u0005\u0003\u0005\u000b\u0011B\u0012\u0002\t%$X-\u001c\t\u0003I!j\u0011!\n\u0006\u0003\u0007\u0019R!a\n\u0004\u0002\u00071L'-\u0003\u0002*K\ty\u0011\n^3n!><XM]3e\u0005\u0006\u001cX\r\u0003\u0005,\u0001\t\u0005\t\u0015!\u0003-\u0003\u0015\u0019H/Y2l!\ti\u0013'D\u0001/\u0015\t\u0011sF\u0003\u00021\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003e9\u0012\u0011\"\u0013;f[N#\u0018mY6\t\u000bQ\u0002A\u0011A\u001b\u0002\rqJg.\u001b;?)\r1\u0004(\u000f\t\u0003o\u0001i\u0011A\u0001\u0005\u0006EM\u0002\ra\t\u0005\u0006WM\u0002\r\u0001\f\u0005\u0006w\u0001!\t\u0005P\u0001\u000fO\u0016$8\u000b^8sK\u0012\u0004vn^3s)\u0005i\u0004C\u0001 B\u001b\u0005y$\"\u0001!\u0002\u000bM\u001c\u0017\r\\1\n\u0005\t{$\u0001\u0002'p]\u001eDQ\u0001\u0012\u0001\u0005Bq\n1bZ3u\u0007\u0006\u0004\u0018mY5us\")a\t\u0001C!\u000f\u0006Iq-\u001b<f!><XM\u001d\u000b\u0004{!S\u0005\"B%F\u0001\u0004i\u0014AB1n_VtG\u000fC\u0003L\u000b\u0002\u0007A*A\u0005tS6,H.\u0019;fIB\u0011a(T\u0005\u0003\u001d~\u0012qAQ8pY\u0016\fg\u000e")
public class TeslaConsumerItem implements ITeslaConsumer, ITeslaHolder
{
    private final ItemPoweredBase item;
    private final ItemStack stack;
    
    public long getStoredPower() {
        return (long)(this.item.getCharge(this.stack) * Tesla$.MODULE$.ratio());
    }
    
    public long getCapacity() {
        return (long)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper(this.item.maxCharge() * Tesla$.MODULE$.ratio()));
    }
    
    public long givePower(final long amount, final boolean simulated) {
        final int charge = this.item.getCharge(this.stack);
        final int canCharge = (int)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(Misc$.MODULE$.clamp((Object)BoxesRunTime.boxToFloat(this.item.maxCharge() - (float)charge), (Object)BoxesRunTime.boxToFloat(0.0f), (Object)BoxesRunTime.boxToFloat(amount / Tesla$.MODULE$.ratio()), (Ordering)Ordering.Ordering$Float$.MODULE$))));
        if (!simulated) {
            this.item.setCharge(this.stack, charge + canCharge);
        }
        return (long)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper(canCharge * Tesla$.MODULE$.ratio()));
    }
    
    public TeslaConsumerItem(final ItemPoweredBase item, final ItemStack stack) {
        this.item = item;
        this.stack = stack;
    }
}
