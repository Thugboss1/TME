// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import vazkii.botania.api.subtile.SubTileFunctional;
import vazkii.botania.api.subtile.SubTileGenerating;
import javax.annotation.Nonnull;
import vazkii.botania.api.subtile.SubTileEntity;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.api.subtile.ISubTileContainer;
import net.minecraft.util.math.Vec3i;
import vazkii.botania.api.mana.IManaCollector;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class ItemObedienceStick extends ItemMod
{
    public ItemObedienceStick() {
        super("obedienceStick");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xs, final float ys, final float zs) {
        final TileEntity tileAt = world.func_175625_s(pos);
        if (tileAt != null && (tileAt instanceof IManaPool || tileAt instanceof IManaCollector)) {
            final boolean pool = tileAt instanceof IManaPool;
            final Actuator act = pool ? Actuator.functionalActuator : Actuator.generatingActuator;
            final int range = pool ? 10 : 6;
            for (final BlockPos pos_ : BlockPos.func_177980_a(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range, range, range))) {
                if (pos_.func_177951_i((Vec3i)pos) > range * range) {
                    continue;
                }
                final TileEntity tile = world.func_175625_s(pos_);
                if (!(tile instanceof ISubTileContainer)) {
                    continue;
                }
                final SubTileEntity subtile = ((ISubTileContainer)tile).getSubTile();
                if (!act.actuate(subtile, tileAt)) {
                    continue;
                }
                final Vector3 orig = new Vector3(pos_.func_177958_n() + 0.5, pos_.func_177956_o() + 0.5, pos_.func_177952_p() + 0.5);
                final Vector3 end = new Vector3(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
                ItemTwigWand.doParticleBeam(world, orig, end);
            }
            if (player.field_70170_p.field_72995_K) {
                player.func_184609_a(hand);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public abstract static class Actuator
    {
        public static final Actuator generatingActuator;
        public static final Actuator functionalActuator;
        
        public abstract boolean actuate(final SubTileEntity p0, final TileEntity p1);
        
        static {
            generatingActuator = new Actuator() {
                @Override
                public boolean actuate(final SubTileEntity flower, final TileEntity tile) {
                    if (flower instanceof SubTileGenerating) {
                        ((SubTileGenerating)flower).linkToForcefully(tile);
                        return true;
                    }
                    return false;
                }
            };
            functionalActuator = new Actuator() {
                @Override
                public boolean actuate(final SubTileEntity flower, final TileEntity tile) {
                    if (flower instanceof SubTileFunctional) {
                        ((SubTileFunctional)flower).linkToForcefully(tile);
                        return true;
                    }
                    return false;
                }
            };
        }
    }
}
