// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana.spark;

import com.google.common.base.Predicates;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import java.util.List;
import net.minecraft.world.World;

public final class SparkHelper
{
    public static final int SPARK_SCAN_RANGE = 12;
    
    public static List<ISparkEntity> getSparksAround(final World world, final double x, final double y, final double z) {
        return getEntitiesAround((Class<? extends ISparkEntity>)ISparkEntity.class, world, x, y, z);
    }
    
    public static <T> List<T> getEntitiesAround(final Class<? extends T> clazz, final World world, final double x, final double y, final double z) {
        final int r = 12;
        final List entities = world.func_175647_a((Class)Entity.class, new AxisAlignedBB(x - r, y - r, z - r, x + r, y + r, z + r), Predicates.instanceOf((Class)clazz));
        return entities;
    }
}
