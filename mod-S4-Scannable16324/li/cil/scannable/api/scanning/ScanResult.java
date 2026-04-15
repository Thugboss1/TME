// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.api.scanning;

import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;

public interface ScanResult
{
    Vec3d getPosition();
    
    @Nullable
    AxisAlignedBB getRenderBounds();
}
