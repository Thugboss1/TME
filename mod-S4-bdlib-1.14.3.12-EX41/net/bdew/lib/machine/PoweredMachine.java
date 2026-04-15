// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.machine;

import net.bdew.lib.recipes.gencfg.ConfigSection;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001M2q!\u0001\u0002\u0011\u0002\u0007\u00051B\u0001\bQ_^,'/\u001a3NC\u000eD\u0017N\\3\u000b\u0005\r!\u0011aB7bG\"Lg.\u001a\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001a\u0001CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\rC\u0003\u0014\u0001\u0011\u0005A#\u0001\u0004%S:LG\u000f\n\u000b\u0002+A\u0011QBF\u0005\u0003/9\u0011A!\u00168ji\")\u0011\u0004\u0001D\u00015\u00051A/\u001e8j]\u001e,\u0012a\u0007\t\u00039\u0005j\u0011!\b\u0006\u0003=}\taaZ3oG\u001a<'B\u0001\u0011\u0005\u0003\u001d\u0011XmY5qKNL!AI\u000f\u0003\u001b\r{gNZ5h'\u0016\u001cG/[8o\u0011!!\u0003\u0001#b\u0001\n\u0003)\u0013!E7bqJ+7-Z5wK\u0012,e.\u001a:hsV\ta\u0005\u0005\u0002\u000eO%\u0011\u0001F\u0004\u0002\u0006\r2|\u0017\r\u001e\u0005\tU\u0001A\t\u0011)Q\u0005M\u0005\u0011R.\u0019=SK\u000e,\u0017N^3e\u000b:,'oZ=!\u0011!a\u0003\u0001#b\u0001\n\u0003)\u0013\u0001E1di&4\u0018\r^5p]\u0016sWM]4z\u0011!q\u0003\u0001#A!B\u00131\u0013!E1di&4\u0018\r^5p]\u0016sWM]4zA!A\u0001\u0007\u0001EC\u0002\u0013\u0005Q%A\bnCb\u001cFo\u001c:fI\u0016sWM]4z\u0011!\u0011\u0004\u0001#A!B\u00131\u0013\u0001E7bqN#xN]3e\u000b:,'oZ=!\u0001")
public interface PoweredMachine
{
    ConfigSection tuning();
    
    float maxReceivedEnergy();
    
    float activationEnergy();
    
    float maxStoredEnergy();
}
