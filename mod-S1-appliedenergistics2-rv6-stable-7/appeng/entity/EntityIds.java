// 
// Decompiled by Procyon v0.6.0
// 

package appeng.entity;

import net.minecraft.entity.Entity;

public final class EntityIds
{
    private static final int TINY_TNT = 10;
    private static final int SINGULARITY = 11;
    private static final int CHARGED_QUARTZ = 12;
    private static final int GROWING_CRYSTAL = 13;
    
    private EntityIds() {
    }
    
    public static int get(final Class<? extends Entity> droppedEntity) {
        if (droppedEntity == EntityTinyTNTPrimed.class) {
            return 10;
        }
        if (droppedEntity == EntitySingularity.class) {
            return 11;
        }
        if (droppedEntity == EntityChargedQuartz.class) {
            return 12;
        }
        if (droppedEntity == EntityGrowingCrystal.class) {
            return 13;
        }
        throw new IllegalStateException("Missing entity id: " + droppedEntity.getName());
    }
}
