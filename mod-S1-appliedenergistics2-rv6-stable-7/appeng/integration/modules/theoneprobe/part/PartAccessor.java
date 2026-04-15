// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.theoneprobe.part;

import appeng.api.parts.SelectedPart;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import appeng.api.parts.IPartHost;
import appeng.api.parts.IPart;
import java.util.Optional;
import mcjty.theoneprobe.api.IProbeHitData;
import net.minecraft.tileentity.TileEntity;

public final class PartAccessor
{
    public Optional<IPart> getMaybePart(final TileEntity te, final IProbeHitData data) {
        if (te instanceof IPartHost) {
            final BlockPos pos = data.getPos();
            final Vec3d position = data.getHitVec().func_72441_c((double)(-pos.func_177958_n()), (double)(-pos.func_177956_o()), (double)(-pos.func_177952_p()));
            final IPartHost host = (IPartHost)te;
            final SelectedPart sp = host.selectPart(position);
            if (sp.part != null) {
                return Optional.of(sp.part);
            }
        }
        return Optional.empty();
    }
}
