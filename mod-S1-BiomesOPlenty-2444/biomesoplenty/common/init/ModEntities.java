// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.world.World;
import biomesoplenty.common.command.BOPCommand;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraft.util.ResourceLocation;
import biomesoplenty.common.entities.EntityWasp;
import biomesoplenty.common.entities.item.EntityBOPBoat;
import net.minecraft.entity.Entity;
import biomesoplenty.common.entities.projectiles.EntityMudball;

public class ModEntities
{
    private static int nextBOPEntityId;
    
    public static void init() {
        registerBOPEntity((Class<? extends Entity>)EntityMudball.class, "mudball", 64, 10, true);
        registerBOPEntity((Class<? extends Entity>)EntityBOPBoat.class, "bop_boat", 80, 3, true);
        registerBOPEntityWithSpawnEgg((Class<? extends Entity>)EntityWasp.class, "wasp", 80, 3, true, 15052819, 3355188);
    }
    
    public static int registerBOPEntity(final Class<? extends Entity> entityClass, final String entityName, final int trackingRange, final int updateFrequency, final boolean sendsVelocityUpdates) {
        final int bopEntityId = ModEntities.nextBOPEntityId;
        ++ModEntities.nextBOPEntityId;
        EntityRegistry.registerModEntity(new ResourceLocation("biomesoplenty", entityName), (Class)entityClass, entityName, bopEntityId, (Object)BiomesOPlenty.instance, trackingRange, updateFrequency, sendsVelocityUpdates);
        ++BOPCommand.entityCount;
        return bopEntityId;
    }
    
    public static int registerBOPEntityWithSpawnEgg(final Class<? extends Entity> entityClass, final String entityName, final int trackingRange, final int updateFrequency, final boolean sendsVelocityUpdates, final int eggBackgroundColor, final int eggForegroundColor) {
        final int bopEntityId = registerBOPEntity(entityClass, entityName, trackingRange, updateFrequency, sendsVelocityUpdates);
        EntityRegistry.registerEgg(new ResourceLocation("biomesoplenty", entityName), eggBackgroundColor, eggForegroundColor);
        return bopEntityId;
    }
    
    public static Entity createEntityByID(final int bopEntityId, final World worldIn) {
        Entity entity = null;
        final ModContainer mc = FMLCommonHandler.instance().findContainerFor((Object)BiomesOPlenty.instance);
        final EntityRegistry.EntityRegistration er = EntityRegistry.instance().lookupModSpawn(mc, bopEntityId);
        if (er != null) {
            final Class<? extends Entity> clazz = er.getEntityClass();
            try {
                if (clazz != null) {
                    entity = (Entity)clazz.getConstructor(World.class).newInstance(worldIn);
                }
            }
            catch (final Exception exception) {
                exception.printStackTrace();
            }
        }
        if (entity == null) {
            BiomesOPlenty.logger.warn("Skipping BOP Entity with id " + bopEntityId);
        }
        return entity;
    }
    
    static {
        ModEntities.nextBOPEntityId = 1;
    }
}
