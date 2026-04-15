// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import vazkii.botania.api.internal.IManaBurst;

public interface IManaTrigger
{
    void onBurstCollision(final IManaBurst p0, final World p1, final BlockPos p2);
}
