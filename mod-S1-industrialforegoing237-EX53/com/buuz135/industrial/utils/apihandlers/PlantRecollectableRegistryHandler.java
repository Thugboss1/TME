// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.buuz135.industrial.utils.apihandlers.plant.ChorusFruitRecollectable;
import com.buuz135.industrial.utils.apihandlers.plant.TreePlantRecollectable;
import com.buuz135.industrial.utils.apihandlers.plant.PumpkinMelonPlantRecollectable;
import com.buuz135.industrial.utils.apihandlers.plant.DoubleTallPlantRecollectable;
import com.buuz135.industrial.utils.apihandlers.plant.BlockNetherWartRecollectable;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.buuz135.industrial.utils.apihandlers.plant.BlockCropPlantRecollectable;
import com.buuz135.industrial.api.plant.PlantRecollectable;
import net.minecraftforge.event.RegistryEvent;

public class PlantRecollectableRegistryHandler
{
    @SubscribeEvent
    public void onEvent(final RegistryEvent.Register<PlantRecollectable> iPlantRecollectables) {
        iPlantRecollectables.getRegistry().register((IForgeRegistryEntry)new BlockCropPlantRecollectable());
        iPlantRecollectables.getRegistry().register((IForgeRegistryEntry)new BlockNetherWartRecollectable());
        iPlantRecollectables.getRegistry().register((IForgeRegistryEntry)new DoubleTallPlantRecollectable());
        iPlantRecollectables.getRegistry().register((IForgeRegistryEntry)new PumpkinMelonPlantRecollectable());
        iPlantRecollectables.getRegistry().register((IForgeRegistryEntry)new TreePlantRecollectable());
        iPlantRecollectables.getRegistry().register((IForgeRegistryEntry)new ChorusFruitRecollectable());
    }
}
