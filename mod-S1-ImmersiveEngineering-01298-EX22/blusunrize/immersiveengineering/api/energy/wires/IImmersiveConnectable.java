// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.wires;

import java.util.Map;
import net.minecraft.entity.Entity;
import com.google.common.collect.ImmutableSet;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.Set;
import net.minecraft.util.math.Vec3d;
import java.util.function.Consumer;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.api.TargetingInfo;
import javax.annotation.Nullable;

public interface IImmersiveConnectable
{
    boolean canConnect();
    
    boolean isEnergyOutput();
    
    int outputEnergy(final int p0, final boolean p1, final int p2);
    
    BlockPos getConnectionMaster(@Nullable final WireType p0, final TargetingInfo p1);
    
    @Deprecated
    default boolean canConnectCable(final WireType cableType, final TargetingInfo target) {
        return false;
    }
    
    default boolean canConnectCable(final WireType cableType, final TargetingInfo target, final Vec3i offset) {
        return this.canConnectCable(cableType, target);
    }
    
    default void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other, @Nullable final Vec3i offset) {
        this.connectCable(cableType, target, other);
    }
    
    default void connectCable(final WireType cableType, final TargetingInfo target, final IImmersiveConnectable other) {
        this.connectCable(cableType, target, other, null);
    }
    
    WireType getCableLimiter(final TargetingInfo p0);
    
    boolean allowEnergyToPass(final ImmersiveNetHandler.Connection p0);
    
    default void onEnergyPassthrough(final int amount) {
    }
    
    default void onEnergyPassthrough(final double amount) {
        this.onEnergyPassthrough((int)amount);
    }
    
    default void addAvailableEnergy(final float amount, final Consumer<Float> consume) {
    }
    
    void removeCable(@Nullable final ImmersiveNetHandler.Connection p0);
    
    @Deprecated
    default Vec3d getRaytraceOffset(final IImmersiveConnectable link) {
        return new Vec3d(0.5, 0.5, 0.5);
    }
    
    Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection p0);
    
    default Vec3d getConnectionOffset(final ImmersiveNetHandler.Connection con, final TargetingInfo target, final Vec3i offsetLink) {
        return this.getConnectionOffset(con);
    }
    
    default Set<BlockPos> getIgnored(final IImmersiveConnectable other) {
        return (Set<BlockPos>)ImmutableSet.of((Object)ApiUtils.toBlockPos(this));
    }
    
    default float getDamageAmount(final Entity e, final ImmersiveNetHandler.Connection c) {
        return 0.0f;
    }
    
    default void processDamage(final Entity e, final float amount, final ImmersiveNetHandler.Connection c) {
    }
    
    default void onConnectivityUpdate(final BlockPos pos, final int dimension) {
        if (ImmersiveNetHandler.INSTANCE.indirectConnections.containsKey(dimension)) {
            ((Map)ImmersiveNetHandler.INSTANCE.indirectConnections.get(dimension)).remove(pos);
        }
        if (ImmersiveNetHandler.INSTANCE.indirectConnectionsIgnoreOut.containsKey(dimension)) {
            ((Map)ImmersiveNetHandler.INSTANCE.indirectConnectionsIgnoreOut.get(dimension)).remove(pos);
        }
    }
    
    default boolean moveConnectionTo(final ImmersiveNetHandler.Connection c, final BlockPos newEnd) {
        return false;
    }
}
