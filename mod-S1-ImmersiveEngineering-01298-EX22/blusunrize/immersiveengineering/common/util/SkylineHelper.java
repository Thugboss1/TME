// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.world.GetCollisionBoxesEvent;
import net.minecraftforge.common.MinecraftForge;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Collection;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import net.minecraft.util.math.BlockPos;
import java.util.Objects;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.CapabilitySkyhookData;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.entities.EntitySkylineHook;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.util.EnumHand;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;

public class SkylineHelper
{
    private static final double LN_0_98;
    
    public static void spawnHook(final EntityLivingBase player, final TileEntity start, final ImmersiveNetHandler.Connection connection, final EnumHand hand, final boolean limitSpeed) {
        if (!player.field_70170_p.field_72995_K) {
            final BlockPos cc0 = (connection.end == Utils.toCC(start)) ? connection.start : connection.end;
            final BlockPos cc2 = (connection.end == Utils.toCC(start)) ? connection.end : connection.start;
            final IImmersiveConnectable iicStart = ApiUtils.toIIC(cc2, player.field_70170_p);
            final IImmersiveConnectable iicEnd = ApiUtils.toIIC(cc0, player.field_70170_p);
            Vec3d vStart = new Vec3d((Vec3i)cc2);
            Vec3d vEnd = new Vec3d((Vec3i)cc0);
            if (iicStart != null) {
                vStart = Utils.addVectors(vStart, iicStart.getConnectionOffset(connection));
            }
            if (iicEnd != null) {
                vEnd = Utils.addVectors(vEnd, iicEnd.getConnectionOffset(connection));
            }
            final Vec3d pos = player.func_174824_e(0.0f);
            final Vec3d across = new Vec3d(vEnd.field_72450_a - vStart.field_72450_a, vEnd.field_72448_b - vStart.field_72448_b, vEnd.field_72449_c - vStart.field_72449_c);
            final double linePos = Utils.getCoeffForMinDistance(pos, vStart, across);
            connection.getSubVertices(player.field_70170_p);
            final Vec3d playerMovement = new Vec3d(player.field_70159_w, player.field_70181_x, player.field_70179_y);
            final double slopeAtPos = connection.getSlopeAt(linePos);
            Vec3d extendedWire;
            if (connection.vertical) {
                extendedWire = new Vec3d(0.0, connection.horizontalLength, 0.0);
            }
            else {
                extendedWire = new Vec3d(connection.across.field_72450_a, slopeAtPos * connection.horizontalLength, connection.across.field_72449_c);
            }
            extendedWire = extendedWire.func_72432_b();
            final double totalSpeed = playerMovement.func_72430_b(extendedWire);
            final double horSpeed = totalSpeed / Math.sqrt(1.0 + slopeAtPos * slopeAtPos);
            final EntitySkylineHook hook = new EntitySkylineHook(player.field_70170_p, connection, linePos, hand, horSpeed, limitSpeed);
            IELogger.logger.info("Speed keeping: Player {}, wire {}, Pos: {}", (Object)playerMovement, (Object)extendedWire, (Object)hook.func_174791_d());
            if (hook.isValidPosition(hook.field_70165_t, hook.field_70163_u, hook.field_70161_v, player)) {
                final double vertSpeed = Math.sqrt(totalSpeed * totalSpeed - horSpeed * horSpeed);
                final double speedDiff = player.field_70181_x - vertSpeed;
                if (speedDiff < 0.0) {
                    player.func_180430_e(fallDistanceFromSpeed(speedDiff), 1.2f);
                    player.field_70143_R = 0.0f;
                }
                player.field_70170_p.func_72838_d((Entity)hook);
                final CapabilitySkyhookData.SkyhookUserData data = Objects.requireNonNull(player.getCapability((Capability)CapabilitySkyhookData.SKYHOOK_USER_DATA, EnumFacing.UP));
                data.startRiding();
                player.func_184220_m((Entity)(data.hook = hook));
            }
        }
    }
    
    public static float fallDistanceFromSpeed(final double v) {
        final double fallTime = Math.log(v / 3.92 + 1.0) / SkylineHelper.LN_0_98;
        return -(float)(196.0 - 3.92 * fallTime - 194.04 * Math.pow(0.98, fallTime - 0.5));
    }
    
    public static List<AxisAlignedBB> getCollisionBoxes(@Nullable final Entity entityIn, final AxisAlignedBB aabb, final World w, final Collection<BlockPos> ignored) {
        final List<AxisAlignedBB> list = Lists.newArrayList();
        getBlockCollisionBoxes(entityIn, aabb, list, w, ignored);
        if (entityIn != null) {
            final List<Entity> entities = w.func_72839_b(entityIn, aabb.func_186662_g(0.25));
            for (final Entity entity : entities) {
                if (!entityIn.func_184223_x(entity)) {
                    AxisAlignedBB entityBB = entity.func_70046_E();
                    if (entityBB != null && entityBB.func_72326_a(aabb)) {
                        list.add(entityBB);
                    }
                    entityBB = entityIn.func_70114_g(entity);
                    if (entityBB == null || !entityBB.func_72326_a(aabb)) {
                        continue;
                    }
                    list.add(entityBB);
                }
            }
        }
        MinecraftForge.EVENT_BUS.post((Event)new GetCollisionBoxesEvent(w, entityIn, aabb, (List)list));
        return list;
    }
    
    public static void getBlockCollisionBoxes(@Nullable final Entity entityIn, final AxisAlignedBB aabb, @Nonnull final List<AxisAlignedBB> outList, final World w, final Collection<BlockPos> ignored) {
        final int minX = MathHelper.func_76128_c(aabb.field_72340_a) - 1;
        final int maxX = MathHelper.func_76143_f(aabb.field_72336_d) + 1;
        final int minY = MathHelper.func_76128_c(aabb.field_72338_b) - 1;
        final int maxY = MathHelper.func_76143_f(aabb.field_72337_e) + 1;
        final int minZ = MathHelper.func_76128_c(aabb.field_72339_c) - 1;
        final int maxZ = MathHelper.func_76143_f(aabb.field_72334_f) + 1;
        final WorldBorder worldborder = w.func_175723_af();
        final boolean outsideWorld = entityIn != null && entityIn.func_174832_aS();
        final boolean insideWorld = entityIn != null && w.func_191503_g(entityIn);
        final IBlockState outsideState = Blocks.field_150348_b.func_176223_P();
        final BlockPos.PooledMutableBlockPos mutPos = BlockPos.PooledMutableBlockPos.func_185346_s();
        try {
            for (int x = minX; x < maxX; ++x) {
                for (int z = minZ; z < maxZ; ++z) {
                    final boolean xBorder = x == minX || x == maxX - 1;
                    final boolean zBorder = z == minZ || z == maxZ - 1;
                    if ((!xBorder || !zBorder) && w.func_175667_e((BlockPos)mutPos.func_181079_c(x, 64, z))) {
                        for (int y = minY; y < maxY; ++y) {
                            if ((!xBorder && !zBorder) || y != maxY - 1) {
                                if (entityIn != null && outsideWorld == insideWorld) {
                                    entityIn.func_174821_h(!insideWorld);
                                }
                                mutPos.func_181079_c(x, y, z);
                                if (!ignored.contains(mutPos)) {
                                    IBlockState currState;
                                    if (!worldborder.func_177746_a((BlockPos)mutPos) && insideWorld) {
                                        currState = outsideState;
                                    }
                                    else {
                                        currState = w.func_180495_p((BlockPos)mutPos);
                                    }
                                    currState.func_185908_a(w, (BlockPos)mutPos, aabb, (List)outList, entityIn, false);
                                }
                            }
                        }
                    }
                }
            }
        }
        finally {
            mutPos.func_185344_t();
        }
    }
    
    static {
        LN_0_98 = Math.log(0.98);
    }
}
