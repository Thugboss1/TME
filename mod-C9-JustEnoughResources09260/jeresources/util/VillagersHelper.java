// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import net.minecraft.entity.passive.EntityVillager;
import java.util.List;
import java.util.Iterator;
import jeresources.entry.VillagerEntry;
import net.minecraftforge.registries.GameData;
import jeresources.registry.VillagerRegistry;

public class VillagersHelper
{
    public static void initRegistry(final VillagerRegistry reg) {
        int professionId = 0;
        for (final net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession profession : GameData.getWrapper((Class)net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession.class)) {
            for (final net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerCareer career : getCareers(profession)) {
                try {
                    reg.addVillagerEntry(new VillagerEntry(career.getName(), professionId, getId(career), getTrades(career)));
                }
                catch (final Exception e) {
                    LogHelper.warn("Failed loading villager {} registered at {}", career.getName(), profession.getRegistryName().toString());
                    LogHelper.warn("Exception caught when registering villager", e);
                }
            }
            ++professionId;
        }
    }
    
    private static List<net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerCareer> getCareers(final net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession profession) {
        return (List)ReflectionHelper.getPrivateValue((Class)net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerProfession.class, (Object)profession, "careers");
    }
    
    private static List<List<EntityVillager.ITradeList>> getTrades(final net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerCareer career) {
        return (List)ReflectionHelper.getPrivateValue((Class)net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerCareer.class, (Object)career, "trades");
    }
    
    private static int getId(final net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerCareer career) {
        return (int)ReflectionHelper.getPrivateValue((Class)net.minecraftforge.fml.common.registry.VillagerRegistry.VillagerCareer.class, (Object)career, "id");
    }
}
