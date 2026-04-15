// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.math.Vec3i;
import vazkii.botania.api.mana.IManaReceiver;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensMagnet extends Lens
{
    private static final String TAG_MAGNETIZED = "Botania:Magnetized";
    private static final String TAG_MAGNETIZED_X = "Botania:MagnetizedX";
    private static final String TAG_MAGNETIZED_Y = "Botania:MagnetizedY";
    private static final String TAG_MAGNETIZED_Z = "Botania:MagnetizedZ";
    
    @Override
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
        final BlockPos basePos = new BlockPos((Entity)entity);
        final boolean magnetized = entity.getEntityData().func_74764_b("Botania:Magnetized");
        final int range = 3;
        for (final BlockPos pos : BlockPos.func_177980_a(basePos.func_177982_a(-range, -range, -range), basePos.func_177982_a(range, range, range))) {
            if (entity.field_70170_p.func_175625_s(pos) instanceof IManaReceiver) {
                final TileEntity tile = entity.field_70170_p.func_175625_s(pos);
                if (magnetized) {
                    final int magX = entity.getEntityData().func_74762_e("Botania:MagnetizedX");
                    final int magY = entity.getEntityData().func_74762_e("Botania:MagnetizedY");
                    final int magZ = entity.getEntityData().func_74762_e("Botania:MagnetizedZ");
                    if (tile.func_174877_v().func_177958_n() != magX || tile.func_174877_v().func_177956_o() != magY) {
                        continue;
                    }
                    if (tile.func_174877_v().func_177952_p() != magZ) {
                        continue;
                    }
                }
                final IManaReceiver receiver = (IManaReceiver)tile;
                final BlockPos srcCoords = burst.getBurstSourceBlockPos();
                if (tile.func_174877_v().func_177951_i((Vec3i)srcCoords) > 9.0 && receiver.canRecieveManaFromBursts() && !receiver.isFull()) {
                    final Vector3 burstVec = Vector3.fromEntity((Entity)entity);
                    final Vector3 tileVec = Vector3.fromTileEntityCenter(tile).add(0.0, -0.1, 0.0);
                    final Vector3 motionVec = new Vector3(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y);
                    final Vector3 normalMotionVec = motionVec.normalize();
                    final Vector3 magnetVec = tileVec.subtract(burstVec).normalize();
                    final Vector3 differenceVec = normalMotionVec.subtract(magnetVec).multiply(motionVec.mag() * 0.1);
                    Vector3 finalMotionVec = motionVec.subtract(differenceVec);
                    if (!magnetized) {
                        finalMotionVec = finalMotionVec.multiply(0.75);
                        entity.getEntityData().func_74757_a("Botania:Magnetized", true);
                        entity.getEntityData().func_74768_a("Botania:MagnetizedX", tile.func_174877_v().func_177958_n());
                        entity.getEntityData().func_74768_a("Botania:MagnetizedY", tile.func_174877_v().func_177956_o());
                        entity.getEntityData().func_74768_a("Botania:MagnetizedZ", tile.func_174877_v().func_177952_p());
                    }
                    burst.setMotion(finalMotionVec.x, finalMotionVec.y, finalMotionVec.z);
                    break;
                }
                continue;
            }
        }
    }
}
