// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.util;

import net.minecraft.client.Minecraft;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.math.Vec3d;
import thaumcraft.common.entities.EntityFluxRift;

public final class RiftHelper
{
    private RiftHelper() {
    }
    
    public static Vec3d getRiftCenter(final EntityFluxRift rift) {
        return rift.points.get(rift.points.size() / 2);
    }
    
    public static Vec3d getRiftCenter(final FluxRiftReconstructor rift) {
        return rift.getPoints()[rift.getPoints().length / 2];
    }
    
    public static Vec3d pickRandomPointOnRift(final EntityFluxRift rift) {
        return rift.points.get(ThreadLocalRandom.current().nextInt(rift.points.size()));
    }
    
    public static Vec3d pickRandomPointOnRift(final FluxRiftReconstructor rift) {
        return rift.getPoints()[ThreadLocalRandom.current().nextInt(rift.getPoints().length)];
    }
    
    public static Vec3d pickRandomPointOnRiftWithInstability(final EntityFluxRift rift, final int ticks) {
        final int index = ThreadLocalRandom.current().nextInt(rift.points.size());
        final Vec3d point = rift.points.get(index);
        float time = ticks + Minecraft.func_71410_x().func_184121_ak();
        if (index > rift.points.size() / 2) {
            time -= index * 10;
        }
        else if (index < rift.points.size() / 2) {
            time += index * 10;
        }
        final float stab = Math.max(Math.min(1.0f - rift.getRiftStability() / 50.0f, 1.5f), 0.0f);
        return point.func_72441_c(Math.sin(time / 50.0) * 0.10000000149011612 * stab, Math.sin(time / 60.0) * 0.10000000149011612 * stab, Math.sin(time / 70.0) * 0.10000000149011612 * stab);
    }
    
    public static Vec3d pickRandomPointOnRiftWithInstability(final EntityFluxRift rift, final int ticks, final float partialTicks) {
        final int index = ThreadLocalRandom.current().nextInt(rift.points.size());
        final Vec3d point = rift.points.get(index);
        float time = ticks + partialTicks;
        if (index > rift.points.size() / 2) {
            time -= index * 10;
        }
        else if (index < rift.points.size() / 2) {
            time += index * 10;
        }
        final float stab = Math.max(Math.min(1.0f - rift.getRiftStability() / 50.0f, 1.5f), 0.0f);
        return point.func_72441_c(Math.sin(time / 50.0) * 0.10000000149011612 * stab, Math.sin(time / 60.0) * 0.10000000149011612 * stab, Math.sin(time / 70.0) * 0.10000000149011612 * stab);
    }
    
    public static Vec3d pickRandomPointOnRiftWithInstability(final FluxRiftReconstructor rift, final float stability, final int ticks, final float partialTicks) {
        final int index = ThreadLocalRandom.current().nextInt(rift.points.length);
        final Vec3d point = rift.points[index];
        float time = ticks + partialTicks;
        if (index > rift.points.length / 2) {
            time -= index * 10;
        }
        else if (index < rift.points.length / 2) {
            time += index * 10;
        }
        final float stab = Math.max(Math.min(1.0f - stability / 50.0f, 1.5f), 0.0f);
        return point.func_72441_c(Math.sin(time / 50.0) * 0.10000000149011612 * stab, Math.sin(time / 60.0) * 0.10000000149011612 * stab, Math.sin(time / 70.0) * 0.10000000149011612 * stab);
    }
}
