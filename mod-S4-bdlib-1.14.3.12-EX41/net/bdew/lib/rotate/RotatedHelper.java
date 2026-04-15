// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import net.minecraft.entity.EntityLivingBase;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]:Q!\u0001\u0002\t\u0002-\tQBU8uCR,G\rS3ma\u0016\u0014(BA\u0002\u0005\u0003\u0019\u0011x\u000e^1uK*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011QBU8uCR,G\rS3ma\u0016\u00148CA\u0007\u0011!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u0019\te.\u001f*fM\")q#\u0004C\u00011\u00051A(\u001b8jiz\"\u0012a\u0003\u0005\u000655!\taG\u0001\u0014O\u0016$h)Y2j]\u001e4%o\\7F]RLG/\u001f\u000b\u00059\u0011bS\u0007\u0005\u0002\u001eE5\taD\u0003\u0002 A\u0005!Q\u000f^5m\u0015\t\t\u0003\"A\u0005nS:,7M]1gi&\u00111E\b\u0002\u000b\u000b:,XNR1dS:<\u0007\"B\u0013\u001a\u0001\u00041\u0013aA3oiB\u0011qEK\u0007\u0002Q)\u0011\u0011\u0006I\u0001\u0007K:$\u0018\u000e^=\n\u0005-B#\u0001E#oi&$\u0018\u0010T5wS:<')Y:f\u0011\u0015i\u0013\u00041\u0001/\u000391\u0018\r\\5e%>$\u0018\r^5p]N\u00042aL\u001a\u001d\u001b\u0005\u0001$BA\u00102\u0015\u0005\u0011\u0014\u0001\u00026bm\u0006L!\u0001\u000e\u0019\u0003\u000f\u0015sW/\\*fi\")a'\u0007a\u00019\u00059A-\u001a4bk2$\b")
public final class RotatedHelper
{
    public static EnumFacing getFacingFromEntity(final EntityLivingBase ent, final EnumSet<EnumFacing> validRotations, final EnumFacing default1) {
        return RotatedHelper$.MODULE$.getFacingFromEntity(ent, validRotations, default1);
    }
}
