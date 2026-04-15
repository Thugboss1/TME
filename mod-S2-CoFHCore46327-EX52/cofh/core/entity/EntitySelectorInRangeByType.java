// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.entity;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;

public class EntitySelectorInRangeByType implements Predicate<Entity>
{
    private final double origX;
    private final double origY;
    private final double origZ;
    private final double distance;
    private final Class<?>[] types;
    
    public EntitySelectorInRangeByType(final Entity origin, final double distance, final Class<?>... types) {
        this(origin.field_70165_t, origin.field_70163_u, origin.field_70161_v, distance, types);
    }
    
    public EntitySelectorInRangeByType(final double originX, final double originY, final double originZ, final double distance, final Class<?>... types) {
        this.origX = originX;
        this.origY = originY;
        this.origZ = originZ;
        this.distance = distance;
        this.types = types;
    }
    
    public boolean apply(@Nullable final Entity entity) {
        if (entity == null) {
            return false;
        }
        if (entity.func_70092_e(this.origX, this.origY, this.origZ) > this.distance * this.distance) {
            return false;
        }
        if (this.types == null) {
            return true;
        }
        for (final Class<?> type : this.types) {
            if (type.isAssignableFrom(entity.getClass())) {
                return true;
            }
        }
        return false;
    }
}
