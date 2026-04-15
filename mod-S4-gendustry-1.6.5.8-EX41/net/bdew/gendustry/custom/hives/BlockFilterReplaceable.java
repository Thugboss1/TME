// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005;Q!\u0001\u0002\t\u00025\taC\u00117pG.4\u0015\u000e\u001c;feJ+\u0007\u000f\\1dK\u0006\u0014G.\u001a\u0006\u0003\u0007\u0011\tQ\u0001[5wKNT!!\u0002\u0004\u0002\r\r,8\u000f^8n\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001!\tqq\"D\u0001\u0003\r\u0015\u0001\"\u0001#\u0001\u0012\u0005Y\u0011En\\2l\r&dG/\u001a:SKBd\u0017mY3bE2,7cA\b\u00131A\u00111CF\u0007\u0002))\tQ#A\u0003tG\u0006d\u0017-\u0003\u0002\u0018)\t1\u0011I\\=SK\u001a\u0004\"AD\r\n\u0005i\u0011!a\u0003\"m_\u000e\\g)\u001b7uKJDQ\u0001H\b\u0005\u0002u\ta\u0001P5oSRtD#A\u0007\t\u000b}yA\u0011\t\u0011\u0002\u000f5\fGo\u00195fgR\u0019\u0011\u0005J\u0017\u0011\u0005M\u0011\u0013BA\u0012\u0015\u0005\u001d\u0011un\u001c7fC:DQ!\n\u0010A\u0002\u0019\nQa^8sY\u0012\u0004\"aJ\u0016\u000e\u0003!R!!J\u0015\u000b\u0005)R\u0011!C7j]\u0016\u001c'/\u00194u\u0013\ta\u0003FA\u0003X_JdG\rC\u0003/=\u0001\u0007q&A\u0002q_N\u0004\"\u0001M\u001b\u000e\u0003ER!AM\u001a\u0002\t5\fG\u000f\u001b\u0006\u0003i%\nA!\u001e;jY&\u0011a'\r\u0002\t\u00052|7m\u001b)pg\")\u0001h\u0004C!s\u0005qq-\u001a;EKN\u001c'/\u001b9uS>tW#\u0001\u001e\u0011\u0005mrdBA\n=\u0013\tiD#\u0001\u0004Qe\u0016$WMZ\u0005\u0003\u007f\u0001\u0013aa\u0015;sS:<'BA\u001f\u0015\u0001")
public final class BlockFilterReplaceable
{
    public static String getDescription() {
        return BlockFilterReplaceable$.MODULE$.getDescription();
    }
    
    public static boolean matches(final World world, final BlockPos pos) {
        return BlockFilterReplaceable$.MODULE$.matches(world, pos);
    }
}
