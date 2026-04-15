// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.entity.EntityList;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import forestry.api.core.ForestryAPI;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.World;

public abstract class EntityUtil
{
    @Nullable
    public static <E extends EntityLiving> E spawnEntity(final World world, final Class<E> entityClass, final double x, final double y, final double z) {
        final E entityLiving = createEntity(world, entityClass);
        if (entityLiving == null) {
            return null;
        }
        return spawnEntity(world, entityLiving, x, y, z);
    }
    
    public static <E extends EntityLiving> E spawnEntity(final World world, final E living, final double x, final double y, final double z) {
        living.func_70012_b(x, y, z, MathHelper.func_76142_g(world.field_73012_v.nextFloat() * 360.0f), 0.0f);
        living.field_70759_as = living.field_70177_z;
        living.field_70761_aq = living.field_70177_z;
        living.func_180482_a(world.func_175649_E(new BlockPos(x, y, z)), (IEntityLivingData)null);
        world.func_72838_d((Entity)living);
        living.func_70642_aH();
        return living;
    }
    
    public static void registerEntity(final ResourceLocation registryName, final Class<? extends Entity> entityClass, final String ident, final int id, final int eggForeground, final int eggBackground, final int trackingRange, final int updateFrequency, final boolean sendVelocity) {
        EntityRegistry.registerModEntity(registryName, (Class)entityClass, ident, id, ForestryAPI.instance, trackingRange, updateFrequency, sendVelocity);
        Log.debug("Registered entity {} ({}) with id {}.", ident, entityClass.toString(), id);
    }
    
    @Nullable
    private static <E extends EntityLiving> E createEntity(final World world, final Class<E> entityClass) {
        final ResourceLocation name = EntityList.func_191306_a((Class)entityClass);
        if (name == null) {
            return null;
        }
        final Entity entity = EntityList.func_188429_b(name, world);
        return entityClass.cast(entity);
    }
}
