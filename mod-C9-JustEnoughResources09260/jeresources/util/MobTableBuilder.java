// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import java.lang.reflect.Constructor;
import javax.annotation.Nullable;
import java.util.HashMap;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class MobTableBuilder
{
    private final Map<ResourceLocation, EntityLivingBase> mobTables;
    private final World world;
    
    public MobTableBuilder(final World world) {
        this.mobTables = new HashMap<ResourceLocation, EntityLivingBase>();
        this.world = world;
    }
    
    public <T extends EntityLivingBase> void add(final ResourceLocation resourceLocation, final Class<T> entityClass) {
        this.add(resourceLocation, entityClass, null);
    }
    
    public <T extends EntityLivingBase> void add(final ResourceLocation resourceLocation, final Class<T> entityClass, @Nullable final EntityPropertySetter<T> entityPropertySetter) {
        final T entityLivingBase = construct(this.world, entityClass);
        if (entityLivingBase != null) {
            if (entityPropertySetter != null) {
                entityPropertySetter.setProperties(entityLivingBase);
            }
            this.mobTables.put(resourceLocation, entityLivingBase);
        }
    }
    
    @Nullable
    private static <T extends EntityLivingBase> T construct(final World world, final Class<T> entityClass) {
        final Constructor<T> constructor = getConstructor(entityClass);
        if (constructor != null) {
            try {
                return constructor.newInstance(world);
            }
            catch (final ReflectiveOperationException | RuntimeException e) {
                LogHelper.warn("Could not create entity " + entityClass, e);
                return null;
            }
        }
        return null;
    }
    
    @Nullable
    private static <T extends EntityLivingBase> Constructor<T> getConstructor(final Class<T> entityClass) {
        try {
            return entityClass.getConstructor(World.class);
        }
        catch (final NoSuchMethodException e) {
            LogHelper.warn("Could not find constructor for entity " + entityClass, new Object[0]);
            return null;
        }
    }
    
    public Map<ResourceLocation, EntityLivingBase> getMobTables() {
        return this.mobTables;
    }
    
    public interface EntityPropertySetter<T extends EntityLivingBase>
    {
        void setProperties(final T p0);
    }
}
