// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import com.buuz135.industrial.proxy.block.upgrade.ConveyorSplittingUpgrade;
import com.buuz135.industrial.proxy.block.upgrade.ConveyorBlinkingUpgrade;
import com.buuz135.industrial.proxy.block.upgrade.ConveyorDroppingUpgrade;
import com.buuz135.industrial.proxy.block.upgrade.ConveyorBouncingUpgrade;
import com.buuz135.industrial.proxy.block.upgrade.ConveyorDetectorUpgrade;
import com.buuz135.industrial.proxy.block.upgrade.ConveyorInsertionUpgrade;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.buuz135.industrial.proxy.block.upgrade.ConveyorExtractionUpgrade;
import com.buuz135.industrial.api.conveyor.ConveyorUpgradeFactory;
import net.minecraftforge.event.RegistryEvent;

public class ConveyorRegistry
{
    @SubscribeEvent
    public void register(final RegistryEvent.Register<ConveyorUpgradeFactory> event) {
        final IForgeRegistry<ConveyorUpgradeFactory> registry = (IForgeRegistry<ConveyorUpgradeFactory>)event.getRegistry();
        registry.register((IForgeRegistryEntry)new ConveyorExtractionUpgrade.Factory());
        registry.register((IForgeRegistryEntry)new ConveyorInsertionUpgrade.Factory());
        registry.register((IForgeRegistryEntry)new ConveyorDetectorUpgrade.Factory());
        registry.register((IForgeRegistryEntry)new ConveyorBouncingUpgrade.Factory());
        registry.register((IForgeRegistryEntry)new ConveyorDroppingUpgrade.Factory());
        registry.register((IForgeRegistryEntry)new ConveyorBlinkingUpgrade.Factory());
        registry.register((IForgeRegistryEntry)new ConveyorSplittingUpgrade.Factory());
    }
}
