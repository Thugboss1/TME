// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.collection.mutable.StringBuilder;
import scala.reflect.ScalaSignature;
import net.minecraft.util.ResourceLocation;

@ScalaSignature(bytes = "\u0006\u0001A3A!\u0001\u0002\u0001\u0017\t12kY1mK\u0012\u0014Vm]8ve\u000e,Gj\\2bi&|gN\u0003\u0002\u0004\t\u0005\u0019q-^5\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\t\u0001A\u0002\u0005\u0002\u000e%5\taB\u0003\u0002\u0010!\u0005!Q\u000f^5m\u0015\t\t\u0002\"A\u0005nS:,7M]1gi&\u00111C\u0004\u0002\u0011%\u0016\u001cx.\u001e:dK2{7-\u0019;j_:D\u0001\"\u0006\u0001\u0003\u0002\u0003\u0006IAF\u0001\u0005a\u0006$\b\u000e\u0005\u0002\u0018;9\u0011\u0001dG\u0007\u00023)\t!$A\u0003tG\u0006d\u0017-\u0003\u0002\u001d3\u00051\u0001K]3eK\u001aL!AH\u0010\u0003\rM#(/\u001b8h\u0015\ta\u0012\u0004\u0003\u0005\"\u0001\t\u0015\r\u0011\"\u0001#\u0003\u0015\u00198-\u00197f+\u0005\u0019\u0003C\u0001\r%\u0013\t)\u0013DA\u0002J]RD\u0001b\n\u0001\u0003\u0002\u0003\u0006IaI\u0001\u0007g\u000e\fG.\u001a\u0011\t\u000b%\u0002A\u0011\u0001\u0016\u0002\rqJg.\u001b;?)\rYSF\f\t\u0003Y\u0001i\u0011A\u0001\u0005\u0006+!\u0002\rA\u0006\u0005\bC!\u0002\n\u00111\u0001$\u0011\u0015I\u0003\u0001\"\u00011)\u0011Y\u0013g\r\u001b\t\u000bIz\u0003\u0019\u0001\f\u0002\r\u0011|W.Y5o\u0011\u0015)r\u00061\u0001\u0017\u0011\u0015\ts\u00061\u0001$\u0011\u0015I\u0003\u0001\"\u00017)\rYs\u0007\u000f\u0005\u0006eU\u0002\rA\u0006\u0005\u0006+U\u0002\rAF\u0004\bu\t\t\t\u0011#\u0001<\u0003Y\u00196-\u00197fIJ+7o\\;sG\u0016dunY1uS>t\u0007C\u0001\u0017=\r\u001d\t!!!A\t\u0002u\u001a\"\u0001\u0010 \u0011\u0005ay\u0014B\u0001!\u001a\u0005\u0019\te.\u001f*fM\")\u0011\u0006\u0010C\u0001\u0005R\t1\bC\u0004EyE\u0005I\u0011A#\u00027\u0011bWm]:j]&$He\u001a:fCR,'\u000f\n3fM\u0006,H\u000e\u001e\u00133+\u00051%FA\u0012HW\u0005A\u0005CA%O\u001b\u0005Q%BA&M\u0003%)hn\u00195fG.,GM\u0003\u0002N3\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005=S%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\u0002")
public class ScaledResourceLocation extends ResourceLocation
{
    private final int scale;
    
    public static int $lessinit$greater$default$2() {
        return ScaledResourceLocation$.MODULE$.$lessinit$greater$default$2();
    }
    
    public int scale() {
        return this.scale;
    }
    
    public ScaledResourceLocation(final String path, final int scale) {
        this.scale = scale;
        super(path);
    }
    
    public ScaledResourceLocation(final String domain, final String path, final int scale) {
        this(new StringBuilder().append((Object)domain).append((Object)":").append((Object)path).toString(), scale);
    }
    
    public ScaledResourceLocation(final String domain, final String path) {
        this(new StringBuilder().append((Object)domain).append((Object)":").append((Object)path).toString(), 256);
    }
}
