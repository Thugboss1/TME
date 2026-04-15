// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.util.math.Vec3d;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.world.World;

@FunctionalInterface
public interface IShaderEffectFunction
{
    void execute(@Nonnull final World p0, @Nonnull final ItemStack p1, @Nullable final ItemStack p2, @Nonnull final String p3, @Nonnull final Vec3d p4, @Nullable final Vec3d p5, final float p6);
}
