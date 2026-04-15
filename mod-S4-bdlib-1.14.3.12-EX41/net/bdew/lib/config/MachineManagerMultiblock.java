// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.config;

import scala.Tuple2;
import scala.collection.immutable.Map;
import net.bdew.lib.multiblock.block.BlockModule;
import scala.runtime.TraitSetter;
import net.bdew.lib.multiblock.MachineCore;
import scala.collection.immutable.Set;
import net.bdew.lib.machine.Machine;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]4q!\u0001\u0002\u0011\u0002\u0007\u00051B\u0001\rNC\u000eD\u0017N\\3NC:\fw-\u001a:Nk2$\u0018N\u00197pG.T!a\u0001\u0003\u0002\r\r|gNZ5h\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001\u0001\u0004\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011a\"T1dQ&tW-T1oC\u001e,'\u000fC\u0003\u0012\u0001\u0011\u0005!#\u0001\u0004%S:LG\u000f\n\u000b\u0002'A\u0011AcF\u0007\u0002+)\ta#A\u0003tG\u0006d\u0017-\u0003\u0002\u0019+\t!QK\\5u\u0011\u001dQ\u0002\u00011A\u0005\u0002m\t1bY8oiJ|G\u000e\\3sgV\tA\u0004E\u0002\u001eE\u0011j\u0011A\b\u0006\u0003?\u0001\n\u0011\"[7nkR\f'\r\\3\u000b\u0005\u0005*\u0012AC2pY2,7\r^5p]&\u00111E\b\u0002\u0004'\u0016$\bCA\u0013)\u001b\u00051#BA\u0014\u0005\u0003)iW\u000f\u001c;jE2|7m[\u0005\u0003S\u0019\u00121\"T1dQ&tWmQ8sK\"91\u0006\u0001a\u0001\n\u0003a\u0013aD2p]R\u0014x\u000e\u001c7feN|F%Z9\u0015\u0005Mi\u0003b\u0002\u0018+\u0003\u0003\u0005\r\u0001H\u0001\u0004q\u0012\n\u0004B\u0002\u0019\u0001A\u0003&A$\u0001\u0007d_:$(o\u001c7mKJ\u001c\b\u0005C\u00033\u0001\u0011\u00053'A\bsK\u001eL7\u000f^3s\u001b\u0006\u001c\u0007.\u001b8f+\t!t\u0007\u0006\u00026\u0017B\u0011ag\u000e\u0007\u0001\t\u0015A\u0014G1\u0001:\u0005\u0005\u0011\u0016C\u0001\u001e>!\t!2(\u0003\u0002=+\t9aj\u001c;iS:<\u0007G\u0001 F!\ry$\tR\u0007\u0002\u0001*\u0011\u0011\tB\u0001\b[\u0006\u001c\u0007.\u001b8f\u0013\t\u0019\u0005IA\u0004NC\u000eD\u0017N\\3\u0011\u0005Y*E!\u0003$8\u0003\u0003\u0005\tQ!\u0001H\u0005\ryFEM\t\u0003u!\u0003\"\u0001F%\n\u0005)+\"aA!os\")\u0011)\ra\u0001k!)Q\n\u0001C\u0001\u001d\u0006\u0019r-\u001a;NC\u000eD\u0017N\\3t\r>\u0014(\t\\8dWR\u0011q\n\u0018\t\u0005!N#cK\u0004\u0002\u0015#&\u0011!+F\u0001\u0007!J,G-\u001a4\n\u0005Q+&aA'ba*\u0011!+\u0006\t\u0005)]K\u0016,\u0003\u0002Y+\t1A+\u001e9mKJ\u0002\"\u0001\u0006.\n\u0005m+\"aA%oi\")Q\f\u0014a\u0001=\u0006\t!\r\r\u0002`MB\u0019\u0001mY3\u000e\u0003\u0005T!A\u0019\u0014\u0002\u000b\tdwnY6\n\u0005\u0011\f'a\u0003\"m_\u000e\\Wj\u001c3vY\u0016\u0004\"A\u000e4\u0005\u0013\u001dd\u0016\u0011!A\u0001\u0006\u00039%aA0%g!Y\u0011\u000e\u0001I\u0001\u0004\u0003\u0005I\u0011\u00026v\u0003U\u0019X\u000f]3sII,w-[:uKJl\u0015m\u00195j]\u0016,\"a[7\u0015\u000514\bC\u0001\u001cn\t\u0015A\u0004N1\u0001o#\tQt\u000e\r\u0002qeB\u0019qHQ9\u0011\u0005Y\u0012H!C:u\u0003\u0003\u0005\tQ!\u0001H\u0005\ryF%\r\u0003\u0006q)\u0011\rA\\\u0005\u0003e9AQ!\u00115A\u00021\u0004")
public interface MachineManagerMultiblock
{
    Set<MachineCore> controllers();
    
    @TraitSetter
    void controllers_$eq(final Set<MachineCore> p0);
    
     <R extends Machine<?>> R registerMachine(final R p0);
    
    Map<MachineCore, Tuple2<Object, Object>> getMachinesForBlock(final BlockModule<?> p0);
}
