// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.compat;

import forestry.api.genetics.ISpeciesRoot;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001q:Q!\u0001\u0002\t\u0002-\taBR8sKN$(/\u001f%fYB,'O\u0003\u0002\u0004\t\u000511m\\7qCRT!!\u0002\u0004\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011aBR8sKN$(/\u001f%fYB,'o\u0005\u0002\u000e!A\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t1\u0011I\\=SK\u001aDQaF\u0007\u0005\u0002a\ta\u0001P5oSRtD#A\u0006\t\u000biiA\u0011A\u000e\u0002\u0011!\fg/\u001a*p_R$\"\u0001H\u0010\u0011\u0005Ei\u0012B\u0001\u0010\u0013\u0005\u001d\u0011un\u001c7fC:DQ\u0001I\rA\u0002\u0005\nAA]8piB\u0011!%\n\b\u0003#\rJ!\u0001\n\n\u0002\rA\u0013X\rZ3g\u0013\t1sE\u0001\u0004TiJLgn\u001a\u0006\u0003IIAQ!K\u0007\u0005\u0002)\nqaZ3u%>|G\u000f\u0006\u0002,kA\u0011AfM\u0007\u0002[)\u0011afL\u0001\tO\u0016tW\r^5dg*\u0011\u0001'M\u0001\u0004CBL'\"\u0001\u001a\u0002\u0011\u0019|'/Z:uefL!\u0001N\u0017\u0003\u0019%\u001b\u0006/Z2jKN\u0014vn\u001c;\t\u000b\u0001B\u0003\u0019A\u0011\t\u000b]jA\u0011\u0001\u001d\u0002#1|w-\u0011<bS2\f'\r\\3S_>$8\u000fF\u0001:!\t\t\"(\u0003\u0002<%\t!QK\\5u\u0001")
public final class ForestryHelper
{
    public static void logAvailableRoots() {
        ForestryHelper$.MODULE$.logAvailableRoots();
    }
    
    public static ISpeciesRoot getRoot(final String root) {
        return ForestryHelper$.MODULE$.getRoot(root);
    }
    
    public static boolean haveRoot(final String root) {
        return ForestryHelper$.MODULE$.haveRoot(root);
    }
}
