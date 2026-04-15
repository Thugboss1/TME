// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]2q!\u0001\u0002\u0011\u0002G\u0005QB\u0001\nISZ,7\u000b]1x]\u000e{g\u000eZ5uS>t'BA\u0002\u0005\u0003\u0015A\u0017N^3t\u0015\t)a!\u0001\u0004dkN$x.\u001c\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0003\u00019\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007\"B\u000b\u0001\r\u00031\u0012aD5t-\u0006d\u0017\u000e\u001a'pG\u0006$\u0018n\u001c8\u0015\u0007]Q2\u0005\u0005\u0002\u00101%\u0011\u0011\u0004\u0005\u0002\b\u0005>|G.Z1o\u0011\u0015YB\u00031\u0001\u001d\u0003\u00159xN\u001d7e!\ti\u0012%D\u0001\u001f\u0015\tYrD\u0003\u0002!\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003Ey\u0011QaV8sY\u0012DQ\u0001\n\u000bA\u0002\u0015\n1\u0001]8t!\t13&D\u0001(\u0015\tA\u0013&\u0001\u0003nCRD'B\u0001\u0016 \u0003\u0011)H/\u001b7\n\u00051:#\u0001\u0003\"m_\u000e\\\u0007k\\:\t\u000b9\u0002a\u0011A\u0018\u0002\u001d\u001d,G\u000fR3tGJL\u0007\u000f^5p]V\t\u0001\u0007\u0005\u00022i9\u0011qBM\u0005\u0003gA\ta\u0001\u0015:fI\u00164\u0017BA\u001b7\u0005\u0019\u0019FO]5oO*\u00111\u0007\u0005")
public interface HiveSpawnCondition
{
    boolean isValidLocation(final World p0, final BlockPos p1);
    
    String getDescription();
}
