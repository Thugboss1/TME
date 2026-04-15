// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.darkhax.tesla.api.ITeslaConsumer;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.darkhax.tesla.api.ITeslaHolder;
import net.minecraftforge.common.capabilities.Capability;
import net.bdew.lib.power.TilePoweredBase;
import net.bdew.lib.power.ItemPoweredBase;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rq!B\u0001\u0003\u0011\u0003Y\u0011!\u0002+fg2\f'BA\u0002\u0005\u0003\u0015\u0001xn^3s\u0015\t)a!A\u0005hK:$Wo\u001d;ss*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001!\taQ\"D\u0001\u0003\r\u0015q!\u0001#\u0001\u0010\u0005\u0015!Vm\u001d7b'\ti\u0001\u0003\u0005\u0002\u0012)5\t!CC\u0001\u0014\u0003\u0015\u00198-\u00197b\u0013\t)\"C\u0001\u0004B]f\u0014VM\u001a\u0005\u0006/5!\t\u0001G\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003-AqAG\u0007A\u0002\u0013\u00051$\u0001\u0005D\u001f:\u001bV+T#S+\u0005a\u0002cA\u000f%M5\taD\u0003\u0002 A\u0005a1-\u00199bE&d\u0017\u000e^5fg*\u0011\u0011EI\u0001\u0007G>lWn\u001c8\u000b\u0005\rB\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0003Ky\u0011!bQ1qC\nLG.\u001b;z!\t9c&D\u0001)\u0015\tI#&A\u0002ba&T!a\u000b\u0017\u0002\u000bQ,7\u000f\\1\u000b\u00055B\u0011a\u00023be.D\u0017\r_\u0005\u0003_!\u0012a\"\u0013+fg2\f7i\u001c8tk6,'\u000fC\u00042\u001b\u0001\u0007I\u0011\u0001\u001a\u0002\u0019\r{ejU+N\u000bJ{F%Z9\u0015\u0005M2\u0004CA\t5\u0013\t)$C\u0001\u0003V]&$\bbB\u001c1\u0003\u0003\u0005\r\u0001H\u0001\u0004q\u0012\n\u0004\u0006\u0002\u0019:\r\u001eS#AO\u001f\u0011\u0005uY\u0014B\u0001\u001f\u001f\u0005A\u0019\u0015\r]1cS2LG/_%oU\u0016\u001cGoK\u0001?!\tyD)D\u0001A\u0015\t\t%)\u0001\u0003nKR\f'BA\"\u0013\u0003)\tgN\\8uCRLwN\\\u0005\u0003\u000b\u0002\u0013aa]3ui\u0016\u0014\u0018!\u0002<bYV,7%\u0001\u0014\t\r%k\u0001\u0015)\u0003\u001d\u0003%\u0019uJT*V\u001b\u0016\u0013\u0006\u0005C\u0004L\u001b\u0001\u0007I\u0011\u0001'\u0002\r!{E\nR#S+\u0005i\u0005cA\u000f%\u001dB\u0011qeT\u0005\u0003!\"\u0012A\"\u0013+fg2\f\u0007j\u001c7eKJDqAU\u0007A\u0002\u0013\u00051+\u0001\u0006I\u001f2#UIU0%KF$\"a\r+\t\u000f]\n\u0016\u0011!a\u0001\u001b\"\"\u0011+\u000f$WG\u0005q\u0005B\u0002-\u000eA\u0003&Q*A\u0004I\u001f2#UI\u0015\u0011\t\u0011ik\u0001R1A\u0005\u0002m\u000bQA]1uS>,\u0012\u0001\u0018\t\u0003#uK!A\u0018\n\u0003\u000b\u0019cw.\u0019;\t\u0011\u0001l\u0001\u0012!Q!\nq\u000baA]1uS>\u0004\u0003\"\u00022\u000e\t\u0003\u0019\u0017aC5oU\u0016\u001cG\u000fV3tY\u0006$\"a\r3\t\u000b\u0015\f\u0007\u0019\u00014\u0002\tQLG.\u001a\n\u0004O&\u0004h\u0001\u00025\u000e\u0001\u0019\u0014A\u0002\u0010:fM&tW-\\3oiz\u0002\"A\u001b8\u000e\u0003-T!a\u00017\u000b\u000554\u0011a\u00017jE&\u0011qn\u001b\u0002\u0010)&dW\rU8xKJ,GMQ1tKB\u0011\u0011o]\u0007\u0002e*\u0011q\u0004\\\u0005\u0003iJ\u0014!cQ1qC\nLG.\u001b;z!J|g/\u001b3fe\")!-\u0004C\u0001mR\u00111g\u001e\u0005\u0006qV\u0004\r!_\u0001\u0005SR,WNE\u0002{wz4A\u0001[\u0007\u0001sB\u0011!\u000e`\u0005\u0003{.\u0014q\"\u0013;f[B{w/\u001a:fI\n\u000b7/\u001a\t\u0003c~L1!!\u0001s\u0005Y\u0019\u0015\r]1cS2LG/\u001f)s_ZLG-\u001a:Ji\u0016l\u0007")
public final class Tesla
{
    public static void injectTesla(final ItemPoweredBase item) {
        Tesla$.MODULE$.injectTesla(item);
    }
    
    public static void injectTesla(final TilePoweredBase tile) {
        Tesla$.MODULE$.injectTesla(tile);
    }
    
    public static float ratio() {
        return Tesla$.MODULE$.ratio();
    }
    
    @CapabilityInject(ITeslaHolder.class)
    public static void HOLDER_$eq(final Capability<ITeslaHolder> x$1) {
        Tesla$.MODULE$.HOLDER_$eq(x$1);
    }
    
    public static Capability<ITeslaHolder> HOLDER() {
        return Tesla$.MODULE$.HOLDER();
    }
    
    @CapabilityInject(ITeslaConsumer.class)
    public static void CONSUMER_$eq(final Capability<ITeslaConsumer> x$1) {
        Tesla$.MODULE$.CONSUMER_$eq(x$1);
    }
    
    public static Capability<ITeslaConsumer> CONSUMER() {
        return Tesla$.MODULE$.CONSUMER();
    }
}
