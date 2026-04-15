// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.mana.IThrottledPacket;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.api.mana.IDirectioned;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensRedirect extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, final boolean dead, final ItemStack stack) {
        final BlockPos coords = burst.getBurstSourceBlockPos();
        if (!entity.field_70170_p.field_72995_K && pos.field_72308_g == null && coords.func_177956_o() != -1 && (pos.func_178782_a() == null || !pos.func_178782_a().equals((Object)coords))) {
            final TileEntity tile = entity.field_70170_p.func_175625_s(pos.func_178782_a());
            if (tile instanceof IDirectioned && !burst.isFake()) {
                final IDirectioned redir = (IDirectioned)tile;
                final Vector3 tileVec = Vector3.fromTileEntityCenter(tile);
                Vector3 sourceVec = new Vector3(coords.func_177958_n() + 0.5, coords.func_177956_o() + 0.5, coords.func_177952_p() + 0.5);
                AxisAlignedBB axis = entity.field_70170_p.func_180495_p(coords).func_185890_d((IBlockAccess)entity.field_70170_p, coords).func_186670_a(coords);
                if (axis == null) {
                    axis = new AxisAlignedBB(coords, coords.func_177982_a(1, 1, 1));
                }
                if (!sourceVec.isInside(axis)) {
                    sourceVec = new Vector3(axis.field_72340_a + (axis.field_72336_d - axis.field_72340_a) / 2.0, axis.field_72338_b + (axis.field_72337_e - axis.field_72338_b) / 2.0, axis.field_72339_c + (axis.field_72334_f - axis.field_72339_c) / 2.0);
                }
                final Vector3 diffVec = sourceVec.subtract(tileVec);
                final Vector3 diffVec2D = new Vector3(diffVec.x, diffVec.z, 0.0);
                Vector3 rotVec = new Vector3(0.0, 1.0, 0.0);
                double angle = rotVec.angle(diffVec2D) / 3.141592653589793 * 180.0;
                if (sourceVec.x < tileVec.x) {
                    angle = -angle;
                }
                redir.setRotationX((float)angle + 90.0f);
                rotVec = new Vector3(diffVec.x, 0.0, diffVec.z);
                angle = diffVec.angle(rotVec) * 180.0 / 3.141592653589793;
                if (sourceVec.y < tileVec.y) {
                    angle = -angle;
                }
                redir.setRotationY((float)angle);
                redir.commitRedirection();
                if (redir instanceof IThrottledPacket) {
                    ((IThrottledPacket)redir).markDispatchable();
                }
            }
        }
        return dead;
    }
}
