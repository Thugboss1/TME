// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile;

import net.bdew.lib.Event0;
import scala.reflect.ScalaSignature;
import net.minecraft.util.ITickable;

@ScalaSignature(bytes = "\u0006\u0001A2q!\u0001\u0002\u0011\u0002\u0007\u00051BA\u0006US2,G+[2lS:<'BA\u0002\u0005\u0003\u0011!\u0018\u000e\\3\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\r\u0001A\u0002\u0005\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011A\u0002V5mK\u0016CH/\u001a8eK\u0012\u0004\"!\u0005\f\u000e\u0003IQ!a\u0005\u000b\u0002\tU$\u0018\u000e\u001c\u0006\u0003+!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005]\u0011\"!C%US\u000e\\\u0017M\u00197f\u0011\u0015I\u0002\u0001\"\u0001\u001b\u0003\u0019!\u0013N\\5uIQ\t1\u0004\u0005\u0002\u001d?5\tQDC\u0001\u001f\u0003\u0015\u00198-\u00197b\u0013\t\u0001SD\u0001\u0003V]&$\bb\u0002\u0012\u0001\u0005\u0004%\taI\u0001\u000bG2LWM\u001c;US\u000e\\W#\u0001\u0013\u0011\u0005\u00152S\"\u0001\u0003\n\u0005\u001d\"!AB#wK:$\b\u0007\u0003\u0004*\u0001\u0001\u0006I\u0001J\u0001\fG2LWM\u001c;US\u000e\\\u0007\u0005C\u0004,\u0001\t\u0007I\u0011A\u0012\u0002\u0015M,'O^3s)&\u001c7\u000e\u0003\u0004.\u0001\u0001\u0006I\u0001J\u0001\fg\u0016\u0014h/\u001a:US\u000e\\\u0007\u0005C\u00030\u0001\u0011\u0015#$\u0001\u0004va\u0012\fG/\u001a")
public interface TileTicking extends ITickable
{
    void net$bdew$lib$tile$TileTicking$_setter_$clientTick_$eq(final Event0 p0);
    
    void net$bdew$lib$tile$TileTicking$_setter_$serverTick_$eq(final Event0 p0);
    
    Event0 clientTick();
    
    Event0 serverTick();
    
    void func_73660_a();
}
