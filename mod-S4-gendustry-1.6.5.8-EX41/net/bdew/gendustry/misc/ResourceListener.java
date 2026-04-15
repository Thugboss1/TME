// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import net.minecraft.client.resources.IResourceManager;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\t;Q!\u0001\u0002\t\u0002-\t\u0001CU3t_V\u00148-\u001a'jgR,g.\u001a:\u000b\u0005\r!\u0011\u0001B7jg\u000eT!!\u0002\u0004\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011\u0001CU3t_V\u00148-\u001a'jgR,g.\u001a:\u0014\u00075\u0001\u0002\u0004\u0005\u0002\u0012-5\t!C\u0003\u0002\u0014)\u0005!A.\u00198h\u0015\u0005)\u0012\u0001\u00026bm\u0006L!a\u0006\n\u0003\r=\u0013'.Z2u!\tI\u0002%D\u0001\u001b\u0015\tYB$A\u0005sKN|WO]2fg*\u0011QDH\u0001\u0007G2LWM\u001c;\u000b\u0005}A\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\t#D\u0001\u0010J%\u0016\u001cx.\u001e:dK6\u000bg.Y4feJ+Gn\\1e\u0019&\u001cH/\u001a8fe\")1%\u0004C\u0001I\u00051A(\u001b8jiz\"\u0012a\u0003\u0005\u0006M5!\taJ\u0001\u0005S:LG\u000fF\u0001)!\tIC&D\u0001+\u0015\u0005Y\u0013!B:dC2\f\u0017BA\u0017+\u0005\u0011)f.\u001b;\t\u000b=jA\u0011\u0001\u0019\u0002\u00191|\u0017\r\u001a'b]\u001e4\u0015\u000e\\3\u0015\u0005!\n\u0004\"\u0002\u001a/\u0001\u0004\u0019\u0014\u0001\u00034jY\u0016t\u0015-\\3\u0011\u0005Q:dBA\u00156\u0013\t1$&\u0001\u0004Qe\u0016$WMZ\u0005\u0003qe\u0012aa\u0015;sS:<'B\u0001\u001c+\u0011\u0015YT\u0002\"\u0011=\u0003]ygNU3t_V\u00148-Z'b]\u0006<WM\u001d*fY>\fG\r\u0006\u0002){!)aH\u000fa\u0001\u007f\u0005\u0011!/\u001c\t\u00033\u0001K!!\u0011\u000e\u0003!%\u0013Vm]8ve\u000e,W*\u00198bO\u0016\u0014\b")
public final class ResourceListener
{
    public static void onResourceManagerReload(final IResourceManager rm) {
        ResourceListener$.MODULE$.func_110549_a(rm);
    }
    
    public static void loadLangFile(final String fileName) {
        ResourceListener$.MODULE$.loadLangFile(fileName);
    }
    
    public static void init() {
        ResourceListener$.MODULE$.init();
    }
}
