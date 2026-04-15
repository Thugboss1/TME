// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\t2q!\u0001\u0002\u0011\u0002G\u00051BA\bSKN,H\u000e^\"p]Z,'\u000f^3s\u0015\t\u0019A!A\u0005d_6\u0004X\u000f^3sg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\u0007\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PU3g\u0011\u0015\u0019\u0002A\"\u0001\u0015\u0003\u0019)gnY8eKR\u0011A\"\u0006\u0005\u0006-I\u0001\raF\u0001\u0002mB\u0011\u0001$G\u0007\u0002\u0005%\u0011!D\u0001\u0002\u0007%\u0016\u001cX\u000f\u001c;\t\u000bq\u0001a\u0011A\u000f\u0002\t]\u0014\u0018\r\u001d\u000b\u0003=\u0005\u00022!D\u0010\r\u0013\t\u0001cBA\u0003BeJ\f\u0017\u0010C\u0003\u00177\u0001\u0007q\u0003")
public interface ResultConverter
{
    Object encode(final Result p0);
    
    Object[] wrap(final Result p0);
}
