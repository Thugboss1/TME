// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.registry;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.RegistryBuilder;
import com.buuz135.industrial.api.plant.PlantRecollectable;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import com.buuz135.industrial.api.straw.StrawHandler;
import net.minecraftforge.registries.ForgeRegistry;

public class IFRegistries
{
    public static final ForgeRegistry<StrawHandler> STRAW_HANDLER_REGISTRY;
    public static final ForgeRegistry<ConveyorUpgradeFactory> CONVEYOR_UPGRADE_REGISTRY;
    public static final ForgeRegistry<PlantRecollectable> PLANT_RECOLLECTABLES_REGISTRY;
    
    public static void poke() {
    }
    
    static {
        STRAW_HANDLER_REGISTRY = (ForgeRegistry)new RegistryBuilder().setName(new ResourceLocation("industrialforegoing", "straw")).setIDRange(1, 2147483646).setType((Class)StrawHandler.class).disableSaving().create();
        CONVEYOR_UPGRADE_REGISTRY = (ForgeRegistry)new RegistryBuilder().setName(new ResourceLocation("industrialforegoing", "conveyor_upgrade")).setIDRange(1, 2147483646).setType((Class)ConveyorUpgradeFactory.class).create();
        PLANT_RECOLLECTABLES_REGISTRY = (ForgeRegistry)new RegistryBuilder().setName(new ResourceLocation("industrialforegoing", "plant_recollectable")).setIDRange(1, 2147483646).setType((Class)PlantRecollectable.class).disableSaving().create();
    }
}
