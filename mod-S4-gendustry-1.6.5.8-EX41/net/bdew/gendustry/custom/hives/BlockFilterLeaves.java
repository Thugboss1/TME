// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005;Q!\u0001\u0002\t\u00025\t\u0011C\u00117pG.4\u0015\u000e\u001c;fe2+\u0017M^3t\u0015\t\u0019A!A\u0003iSZ,7O\u0003\u0002\u0006\r\u000511-^:u_6T!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0001\"AD\b\u000e\u0003\t1Q\u0001\u0005\u0002\t\u0002E\u0011\u0011C\u00117pG.4\u0015\u000e\u001c;fe2+\u0017M^3t'\ry!\u0003\u0007\t\u0003'Yi\u0011\u0001\u0006\u0006\u0002+\u0005)1oY1mC&\u0011q\u0003\u0006\u0002\u0007\u0003:L(+\u001a4\u0011\u00059I\u0012B\u0001\u000e\u0003\u0005-\u0011En\\2l\r&dG/\u001a:\t\u000bqyA\u0011A\u000f\u0002\rqJg.\u001b;?)\u0005i\u0001\"B\u0010\u0010\t\u0003\u0002\u0013aB7bi\u000eDWm\u001d\u000b\u0004C\u0011j\u0003CA\n#\u0013\t\u0019CCA\u0004C_>dW-\u00198\t\u000b\u0015r\u0002\u0019\u0001\u0014\u0002\u000b]|'\u000f\u001c3\u0011\u0005\u001dZS\"\u0001\u0015\u000b\u0005\u0015J#B\u0001\u0016\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002-Q\t)qk\u001c:mI\")aF\ba\u0001_\u0005\u0019\u0001o\\:\u0011\u0005A*T\"A\u0019\u000b\u0005I\u001a\u0014\u0001B7bi\"T!\u0001N\u0015\u0002\tU$\u0018\u000e\\\u0005\u0003mE\u0012\u0001B\u00117pG.\u0004vn\u001d\u0005\u0006q=!\t%O\u0001\u000fO\u0016$H)Z:de&\u0004H/[8o+\u0005Q\u0004CA\u001e?\u001d\t\u0019B(\u0003\u0002>)\u00051\u0001K]3eK\u001aL!a\u0010!\u0003\rM#(/\u001b8h\u0015\tiD\u0003")
public final class BlockFilterLeaves
{
    public static String getDescription() {
        return BlockFilterLeaves$.MODULE$.getDescription();
    }
    
    public static boolean matches(final World world, final BlockPos pos) {
        return BlockFilterLeaves$.MODULE$.matches(world, pos);
    }
}
