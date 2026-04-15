// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.collection.immutable.Map;
import scala.Function0;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001!;Q!\u0001\u0002\t\u00025\t1cT;uaV$8i\u001c8gS\u001el\u0015M\\1hKJT!a\u0001\u0003\u0002\t\u0011\fG/\u0019\u0006\u0003\u000b\u0019\t!\"\\;mi&\u0014Gn\\2l\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001A\u0011abD\u0007\u0002\u0005\u0019)\u0001C\u0001E\u0001#\t\u0019r*\u001e;qkR\u001cuN\u001c4jO6\u000bg.Y4feN\u0011qB\u0005\t\u0003'Yi\u0011\u0001\u0006\u0006\u0002+\u0005)1oY1mC&\u0011q\u0003\u0006\u0002\u0007\u0003:L(+\u001a4\t\u000beyA\u0011\u0001\u000e\u0002\rqJg.\u001b;?)\u0005i\u0001b\u0002\u000f\u0010\u0001\u0004%\t!H\u0001\bY>\fG-\u001a:t+\u0005q\u0002\u0003B\u0010%M5j\u0011\u0001\t\u0006\u0003C\t\n\u0011\"[7nkR\f'\r\\3\u000b\u0005\r\"\u0012AC2pY2,7\r^5p]&\u0011Q\u0005\t\u0002\u0004\u001b\u0006\u0004\bCA\u0014+\u001d\t\u0019\u0002&\u0003\u0002*)\u00051\u0001K]3eK\u001aL!a\u000b\u0017\u0003\rM#(/\u001b8h\u0015\tIC\u0003E\u0002\u0014]AJ!a\f\u000b\u0003\u0013\u0019+hn\u0019;j_:\u0004\u0004C\u0001\b2\u0013\t\u0011$A\u0001\u0007PkR\u0004X\u000f^\"p]\u001aLw\rC\u00045\u001f\u0001\u0007I\u0011A\u001b\u0002\u00171|\u0017\rZ3sg~#S-\u001d\u000b\u0003me\u0002\"aE\u001c\n\u0005a\"\"\u0001B+oSRDqAO\u001a\u0002\u0002\u0003\u0007a$A\u0002yIEBa\u0001P\b!B\u0013q\u0012\u0001\u00037pC\u0012,'o\u001d\u0011\t\u000byzA\u0011A \u0002\u0011I,w-[:uKJ$2A\u000e!C\u0011\u0015\tU\b1\u0001'\u0003\tIG\rC\u0003D{\u0001\u0007Q&\u0001\u0004m_\u0006$WM\u001d\u0005\u0006\u000b>!\tAR\u0001\u0007GJ,\u0017\r^3\u0015\u0005A:\u0005\"B!E\u0001\u00041\u0003")
public final class OutputConfigManager
{
    public static OutputConfig create(final String id) {
        return OutputConfigManager$.MODULE$.create(id);
    }
    
    public static void register(final String id, final Function0<OutputConfig> loader) {
        OutputConfigManager$.MODULE$.register(id, loader);
    }
    
    public static void loaders_$eq(final Map<String, Function0<OutputConfig>> x$1) {
        OutputConfigManager$.MODULE$.loaders_$eq(x$1);
    }
    
    public static Map<String, Function0<OutputConfig>> loaders() {
        return OutputConfigManager$.MODULE$.loaders();
    }
}
