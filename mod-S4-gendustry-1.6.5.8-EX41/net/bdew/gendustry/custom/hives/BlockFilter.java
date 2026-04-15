// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]2q!\u0001\u0002\u0011\u0002G\u0005QBA\u0006CY>\u001c7NR5mi\u0016\u0014(BA\u0002\u0005\u0003\u0015A\u0017N^3t\u0015\t)a!\u0001\u0004dkN$x.\u001c\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0003\u00019\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007\"B\u000b\u0001\r\u00031\u0012aB7bi\u000eDWm\u001d\u000b\u0004/i\u0019\u0003CA\b\u0019\u0013\tI\u0002CA\u0004C_>dW-\u00198\t\u000bm!\u0002\u0019\u0001\u000f\u0002\u000b]|'\u000f\u001c3\u0011\u0005u\tS\"\u0001\u0010\u000b\u0005my\"B\u0001\u0011\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002#=\t)qk\u001c:mI\")A\u0005\u0006a\u0001K\u0005\u0019\u0001o\\:\u0011\u0005\u0019ZS\"A\u0014\u000b\u0005!J\u0013\u0001B7bi\"T!AK\u0010\u0002\tU$\u0018\u000e\\\u0005\u0003Y\u001d\u0012\u0001B\u00117pG.\u0004vn\u001d\u0005\u0006]\u00011\taL\u0001\u000fO\u0016$H)Z:de&\u0004H/[8o+\u0005\u0001\u0004CA\u00195\u001d\ty!'\u0003\u00024!\u00051\u0001K]3eK\u001aL!!\u000e\u001c\u0003\rM#(/\u001b8h\u0015\t\u0019\u0004\u0003")
public interface BlockFilter
{
    boolean matches(final World p0, final BlockPos p1);
    
    String getDescription();
}
