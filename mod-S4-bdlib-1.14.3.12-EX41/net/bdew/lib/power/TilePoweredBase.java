// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import net.bdew.lib.machine.PoweredMachine;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u000112q!\u0001\u0002\u0011\u0002\u0007\u00051BA\bUS2,\u0007k\\<fe\u0016$')Y:f\u0015\t\u0019A!A\u0003q_^,'O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\t\u000e\u00039Q!a\u0004\u0003\u0002\tQLG.Z\u0005\u0003#9\u0011A\u0002V5mK\u0016CH/\u001a8eK\u0012DQa\u0005\u0001\u0005\u0002Q\ta\u0001J5oSR$C#A\u000b\u0011\u0005YIR\"A\f\u000b\u0003a\tQa]2bY\u0006L!AG\f\u0003\tUs\u0017\u000e\u001e\u0005\u0006\u0007\u00011\t\u0001H\u000b\u0002;A\u0011adH\u0007\u0002\u0005%\u0011\u0001E\u0001\u0002\u000e\t\u0006$\u0018m\u00157piB{w/\u001a:\t\u000b\t\u0002A\u0011A\u0012\u0002\u001d\r|gNZ5hkJ,\u0007k\\<feR\u0011Q\u0003\n\u0005\u0006K\u0005\u0002\rAJ\u0001\u0004G\u001a<\u0007CA\u0014+\u001b\u0005A#BA\u0015\u0005\u0003\u001di\u0017m\u00195j]\u0016L!a\u000b\u0015\u0003\u001dA{w/\u001a:fI6\u000b7\r[5oK\u0002")
public interface TilePoweredBase
{
    DataSlotPower power();
    
    void configurePower(final PoweredMachine p0);
}
