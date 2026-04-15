// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.machine;

import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001!2q!\u0001\u0002\u0011\u0002\u0007\u00051B\u0001\tQe>\u001cWm]:pe6\u000b7\r[5oK*\u00111\u0001B\u0001\b[\u0006\u001c\u0007.\u001b8f\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001\u0001\u0004\n\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PU3g!\t\u0019B#D\u0001\u0003\u0013\t)\"A\u0001\bQ_^,'/\u001a3NC\u000eD\u0017N\\3\t\u000b]\u0001A\u0011\u0001\r\u0002\r\u0011Jg.\u001b;%)\u0005I\u0002CA\u0007\u001b\u0013\tYbB\u0001\u0003V]&$\b\u0002C\u000f\u0001\u0011\u000b\u0007I\u0011\u0001\u0010\u0002\u00135T\u0007+\u001a:Ji\u0016lW#A\u0010\u0011\u00055\u0001\u0013BA\u0011\u000f\u0005\u00151En\\1u\u0011!\u0019\u0003\u0001#A!B\u0013y\u0012AC7k!\u0016\u0014\u0018\n^3nA!AQ\u0005\u0001EC\u0002\u0013\u0005a$\u0001\u0007q_^,'/V:f%\u0006$X\r\u0003\u0005(\u0001!\u0005\t\u0015)\u0003 \u00035\u0001xn^3s+N,'+\u0019;fA\u0001")
public interface ProcessorMachine extends PoweredMachine
{
    float mjPerItem();
    
    float powerUseRate();
}
