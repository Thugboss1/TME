// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import scala.Predef$;
import scala.runtime.RichFloat$;
import net.bdew.lib.power.TilePoweredBase;
import scala.reflect.ScalaSignature;
import net.darkhax.tesla.api.ITeslaHolder;
import net.darkhax.tesla.api.ITeslaConsumer;

@ScalaSignature(bytes = "\u0006\u0001\u00153A!\u0001\u0002\u0001\u0017\t\tB+Z:mC\u000e{gn];nKJ$\u0016\u000e\\3\u000b\u0005\r!\u0011!\u00029po\u0016\u0014(BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\r)y\u0001\"!\u0004\n\u000e\u00039Q!a\u0004\t\u0002\t1\fgn\u001a\u0006\u0002#\u0005!!.\u0019<b\u0013\t\u0019bB\u0001\u0004PE*,7\r\u001e\t\u0003+qi\u0011A\u0006\u0006\u0003/a\t1!\u00199j\u0015\tI\"$A\u0003uKNd\u0017M\u0003\u0002\u001c\u0011\u00059A-\u0019:lQ\u0006D\u0018BA\u000f\u0017\u00059IE+Z:mC\u000e{gn];nKJ\u0004\"!F\u0010\n\u0005\u00012\"\u0001D%UKNd\u0017\rS8mI\u0016\u0014\b\u0002\u0003\u0012\u0001\u0005\u0003\u0005\u000b\u0011B\u0012\u0002\tQLG.\u001a\t\u0003I!j\u0011!\n\u0006\u0003\u0007\u0019R!a\n\u0004\u0002\u00071L'-\u0003\u0002*K\tyA+\u001b7f!><XM]3e\u0005\u0006\u001cX\rC\u0003,\u0001\u0011\u0005A&\u0001\u0004=S:LGO\u0010\u000b\u0003[=\u0002\"A\f\u0001\u000e\u0003\tAQA\t\u0016A\u0002\rBQ!\r\u0001\u0005BI\nabZ3u'R|'/\u001a3Q_^,'\u000fF\u00014!\t!t'D\u00016\u0015\u00051\u0014!B:dC2\f\u0017B\u0001\u001d6\u0005\u0011auN\\4\t\u000bi\u0002A\u0011\t\u001a\u0002\u0017\u001d,GoQ1qC\u000eLG/\u001f\u0005\u0006y\u0001!\t%P\u0001\nO&4X\rU8xKJ$2a\r A\u0011\u0015y4\b1\u00014\u0003\u0019\tWn\\;oi\")\u0011i\u000fa\u0001\u0005\u0006I1/[7vY\u0006$X\r\u001a\t\u0003i\rK!\u0001R\u001b\u0003\u000f\t{w\u000e\\3b]\u0002")
public class TeslaConsumerTile implements ITeslaConsumer, ITeslaHolder
{
    private final TilePoweredBase tile;
    
    public long getStoredPower() {
        return (long)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper(this.tile.power().stored() * Tesla$.MODULE$.ratio()));
    }
    
    public long getCapacity() {
        return (long)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper(this.tile.power().capacity() * Tesla$.MODULE$.ratio()));
    }
    
    public long givePower(final long amount, final boolean simulated) {
        return (long)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper(this.tile.power().inject((float)(amount / (double)Tesla$.MODULE$.ratio()), simulated) * Tesla$.MODULE$.ratio()));
    }
    
    public TeslaConsumerTile(final TilePoweredBase tile) {
        this.tile = tile;
    }
}
