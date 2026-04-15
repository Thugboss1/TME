// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.lib.machine.Machine;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001i9Q!\u0001\u0002\t\u0002-\t\u0001\"T1dQ&tWm\u001d\u0006\u0003\u0007\u0011\taaY8oM&<'BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!\u0001C'bG\"Lg.Z:\u0014\u00055\u0001\u0002CA\t\u0016\u001b\u0005\u0011\"BA\u0002\u0014\u0015\t!b!A\u0002mS\nL!A\u0006\n\u0003\u001d5\u000b7\r[5oK6\u000bg.Y4fe\")\u0001$\u0004C\u00013\u00051A(\u001b8jiz\"\u0012a\u0003")
public final class Machines
{
    public static void load() {
        Machines$.MODULE$.load();
    }
    
    public static <R extends Machine<?>> R registerMachine(final R r) {
        return (R)Machines$.MODULE$.registerMachine((Machine)r);
    }
    
    public static ConfigSection tuning() {
        return Machines$.MODULE$.tuning();
    }
}
