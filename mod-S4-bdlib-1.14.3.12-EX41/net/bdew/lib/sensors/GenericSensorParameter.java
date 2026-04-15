// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors;

import scala.collection.mutable.StringBuilder;
import net.bdew.lib.Misc$;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00193Q!\u0001\u0002\u0002\u0002-\u0011acR3oKJL7mU3og>\u0014\b+\u0019:b[\u0016$XM\u001d\u0006\u0003\u0007\u0011\tqa]3og>\u00148O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\n\u0003\u00011\u0001\"!\u0004\t\u000e\u00039Q\u0011aD\u0001\u0006g\u000e\fG.Y\u0005\u0003#9\u0011a!\u00118z%\u00164\u0007\u0002C\n\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u000b\u0002\rML8\u000f^3na\r)2$\n\t\u0005-]IB%D\u0001\u0003\u0013\tA\"A\u0001\u0007TK:\u001cxN]*zgR,W\u000e\u0005\u0002\u001b71\u0001A!\u0003\u000f\u0013\u0003\u0003\u0005\tQ!\u0001\u001e\u0005\ryF%M\t\u0003=\u0005\u0002\"!D\u0010\n\u0005\u0001r!a\u0002(pi\"Lgn\u001a\t\u0003\u001b\tJ!a\t\b\u0003\u0007\u0005s\u0017\u0010\u0005\u0002\u001bK\u0011IaEEA\u0001\u0002\u0003\u0015\t!\b\u0002\u0004?\u0012\u0012\u0004\"\u0002\u0015\u0001\t\u0003I\u0013A\u0002\u001fj]&$h\b\u0006\u0002+WA\u0011a\u0003\u0001\u0005\u0006'\u001d\u0002\r\u0001\f\u0019\u0004[=\n\u0004\u0003\u0002\f\u0018]A\u0002\"AG\u0018\u0005\u0013qY\u0013\u0011!A\u0001\u0006\u0003i\u0002C\u0001\u000e2\t%13&!A\u0001\u0002\u000b\u0005Q\u0004C\u00044\u0001\t\u0007i\u0011\u0001\u001b\u0002\u0007ULG-F\u00016!\t1\u0014H\u0004\u0002\u000eo%\u0011\u0001HD\u0001\u0007!J,G-\u001a4\n\u0005iZ$AB*ue&twM\u0003\u00029\u001d!)Q\b\u0001C\u0001}\u0005iAn\\2bY&TX\r\u001a(b[\u0016,\u0012a\u0010\t\u0003\u0001\u0016k\u0011!\u0011\u0006\u0003\u0005\u000e\u000bA\u0001\\1oO*\tA)\u0001\u0003kCZ\f\u0017B\u0001\u001eB\u0001")
public abstract class GenericSensorParameter
{
    private final SensorSystem<?, ?> system;
    
    public abstract String uid();
    
    public String localizedName() {
        return Misc$.MODULE$.toLocal(new StringBuilder().append((Object)this.system.localizationPrefix()).append((Object)".param.").append((Object)this.uid()).toString());
    }
    
    public GenericSensorParameter(final SensorSystem<?, ?> system) {
        this.system = system;
    }
}
