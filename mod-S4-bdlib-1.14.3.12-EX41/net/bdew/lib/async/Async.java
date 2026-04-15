// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.async;

import scala.concurrent.Future;
import scala.Function0;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001q:Q!\u0001\u0002\t\u0002-\tQ!Q:z]\u000eT!a\u0001\u0003\u0002\u000b\u0005\u001c\u0018P\\2\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001!\taQ\"D\u0001\u0003\r\u0015q!\u0001#\u0001\u0010\u0005\u0015\t5/\u001f8d'\ti\u0001\u0003\u0005\u0002\u0012)5\t!CC\u0001\u0014\u0003\u0015\u00198-\u00197b\u0013\t)\"C\u0001\u0004B]f\u0014VM\u001a\u0005\u0006/5!\t\u0001G\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003-AQAG\u0007\u0005\u0002m\tQ\"\u001b8Pi\",'\u000f\u00165sK\u0006$WC\u0001\u000f&)\tib\u0006E\u0002\u001fC\rj\u0011a\b\u0006\u0003AI\t!bY8oGV\u0014(/\u001a8u\u0013\t\u0011sD\u0001\u0004GkR,(/\u001a\t\u0003I\u0015b\u0001\u0001B\u0003'3\t\u0007qEA\u0001U#\tA3\u0006\u0005\u0002\u0012S%\u0011!F\u0005\u0002\b\u001d>$\b.\u001b8h!\t\tB&\u0003\u0002.%\t\u0019\u0011I\\=\t\r=JB\u00111\u00011\u0003\u00051\u0007cA\t2G%\u0011!G\u0005\u0002\ty\tLh.Y7f}!)A'\u0004C\u0001k\u0005q\u0011N\\*feZ,'\u000f\u00165sK\u0006$WC\u0001\u001c:)\t9$\bE\u0002\u001fCa\u0002\"\u0001J\u001d\u0005\u000b\u0019\u001a$\u0019A\u0014\t\r=\u001aD\u00111\u0001<!\r\t\u0012\u0007\u000f")
public final class Async
{
    public static <T> Future<T> inServerThread(final Function0<T> f) {
        return Async$.MODULE$.inServerThread(f);
    }
    
    public static <T> Future<T> inOtherThread(final Function0<T> f) {
        return Async$.MODULE$.inOtherThread(f);
    }
}
