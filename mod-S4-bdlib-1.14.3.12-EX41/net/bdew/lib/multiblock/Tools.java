// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock;

import scala.collection.immutable.List;
import scala.collection.Iterable;
import scala.collection.immutable.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0015<Q!\u0001\u0002\t\u0002-\tQ\u0001V8pYNT!a\u0001\u0003\u0002\u00155,H\u000e^5cY>\u001c7N\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u00195i\u0011A\u0001\u0004\u0006\u001d\tA\ta\u0004\u0002\u0006)>|Gn]\n\u0003\u001bA\u0001\"!\u0005\u000b\u000e\u0003IQ\u0011aE\u0001\u0006g\u000e\fG.Y\u0005\u0003+I\u0011a!\u00118z%\u00164\u0007\"B\f\u000e\t\u0003A\u0012A\u0002\u001fj]&$h\bF\u0001\f\u0011\u0015QR\u0002\"\u0001\u001c\u0003)\u0019\u0017M\\\"p]:,7\r\u001e\u000b\u00059}A#\u0007\u0005\u0002\u0012;%\u0011aD\u0005\u0002\b\u0005>|G.Z1o\u0011\u0015\u0001\u0013\u00041\u0001\"\u0003\u00159xN\u001d7e!\t\u0011c%D\u0001$\u0015\t\u0001CE\u0003\u0002&\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003O\r\u0012QaV8sY\u0012DQ!K\rA\u0002)\nAaY8sKB\u00111\u0006M\u0007\u0002Y)\u0011QFL\u0001\u0005[\u0006$\bN\u0003\u00020I\u0005!Q\u000f^5m\u0013\t\tDF\u0001\u0005CY>\u001c7\u000eU8t\u0011\u0015\u0019\u0014\u00041\u00015\u0003\u0011Y\u0017N\u001c3\u0011\u0005UBdBA\t7\u0013\t9$#\u0001\u0004Qe\u0016$WMZ\u0005\u0003si\u0012aa\u0015;sS:<'BA\u001c\u0013\u0011\u0015aT\u0002\"\u0001>\u0003=1\u0017N\u001c3D_:tWm\u0019;j_:\u001cH\u0003\u0002 G\u000f&\u00032a\u0010#+\u001b\u0005\u0001%BA!C\u0003%IW.\\;uC\ndWM\u0003\u0002D%\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005\u0015\u0003%\u0001\u0002'jgRDQ\u0001I\u001eA\u0002\u0005BQ\u0001S\u001eA\u0002)\nQa\u001d;beRDQaM\u001eA\u0002QBQaS\u0007\u0005\u00021\u000bacZ3u\u0007>tg.Z2uK\u0012tU-[4iE>,(o\u001d\u000b\u0006\u001bF\u001bFK\u0016\t\u0004\u001d>SS\"\u0001\"\n\u0005A\u0013%\u0001C%uKJ\f'\r\\3\t\u000bIS\u0005\u0019A\u0011\u0002\u0003]DQ!\u000b&A\u0002)BQ!\u0016&A\u0002)\n1\u0001]8t\u0011\u00159&\n1\u0001Y\u0003\u0011\u0019X-\u001a8\u0011\u0007ec&&D\u0001[\u0015\tY&)A\u0004nkR\f'\r\\3\n\u0005uS&aA*fi\")q,\u0004C\u0001A\u0006!b-\u001b8e%\u0016\f7\r[1cY\u0016lu\u000eZ;mKN$2!Y2e!\r)$MK\u0005\u0003;jBQ\u0001\t0A\u0002\u0005BQ!\u000b0A\u0002)\u0002")
public final class Tools
{
    public static Set<BlockPos> findReachableModules(final World world, final BlockPos core) {
        return Tools$.MODULE$.findReachableModules(world, core);
    }
    
    public static Iterable<BlockPos> getConnectedNeighbours(final World w, final BlockPos core, final BlockPos pos, final scala.collection.mutable.Set<BlockPos> seen) {
        return Tools$.MODULE$.getConnectedNeighbours(w, core, pos, seen);
    }
    
    public static List<BlockPos> findConnections(final World world, final BlockPos start, final String kind) {
        return Tools$.MODULE$.findConnections(world, start, kind);
    }
    
    public static boolean canConnect(final World world, final BlockPos core, final String kind) {
        return Tools$.MODULE$.canConnect(world, core, kind);
    }
}
