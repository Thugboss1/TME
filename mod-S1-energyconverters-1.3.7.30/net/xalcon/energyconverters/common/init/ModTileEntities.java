// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.init;

import net.xalcon.energyconverters.common.tiles.TileEntityConsumerMj;
import net.xalcon.energyconverters.common.tiles.TileEntityProducerMj;
import net.xalcon.energyconverters.common.tiles.TileEntityConsumerRf;
import net.xalcon.energyconverters.common.tiles.TileEntityProducerRf;
import net.xalcon.energyconverters.common.tiles.TileEntityTeslaConsumer;
import net.xalcon.energyconverters.common.tiles.TileEntityTeslaProducer;
import net.xalcon.energyconverters.common.tiles.TileEntityConsumerEu;
import net.xalcon.energyconverters.common.tiles.TileEntityProducerEu;
import net.minecraftforge.fml.common.Loader;
import net.xalcon.energyconverters.common.tiles.TileEntityConsumerFe;
import net.xalcon.energyconverters.common.tiles.TileEntityProducerFe;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import net.xalcon.energyconverters.common.tiles.TileEntityEnergyBridge;

public class ModTileEntities
{
    public static void init() {
        GameRegistry.registerTileEntity((Class)TileEntityEnergyBridge.class, new ResourceLocation("energyconverters", "tileentity_energy_bridge"));
        GameRegistry.registerTileEntity((Class)TileEntityProducerFe.class, new ResourceLocation("energyconverters", "tileentity_producer_fe"));
        GameRegistry.registerTileEntity((Class)TileEntityConsumerFe.class, new ResourceLocation("energyconverters", "tileentity_consumer_fe"));
        if (Loader.isModLoaded("ic2")) {
            GameRegistry.registerTileEntity((Class)TileEntityProducerEu.class, new ResourceLocation("energyconverters", "tileentity_producer_eu"));
            GameRegistry.registerTileEntity((Class)TileEntityConsumerEu.class, new ResourceLocation("energyconverters", "tileentity_consumer_eu"));
        }
        if (Loader.isModLoaded("tesla")) {
            GameRegistry.registerTileEntity((Class)TileEntityTeslaProducer.class, new ResourceLocation("energyconverters", "tileentity_producer_tesla"));
            GameRegistry.registerTileEntity((Class)TileEntityTeslaConsumer.class, new ResourceLocation("energyconverters", "tileentity_consumer_tesla"));
        }
        if (Loader.isModLoaded("redstoneflux")) {
            GameRegistry.registerTileEntity((Class)TileEntityProducerRf.class, new ResourceLocation("energyconverters", "tileentity_producer_rf"));
            GameRegistry.registerTileEntity((Class)TileEntityConsumerRf.class, new ResourceLocation("energyconverters", "tileentity_consumer_rf"));
        }
        if (Loader.isModLoaded("buildcraftcore")) {
            GameRegistry.registerTileEntity((Class)TileEntityProducerMj.class, new ResourceLocation("energyconverters", "tileentity_producer_mj"));
            GameRegistry.registerTileEntity((Class)TileEntityConsumerMj.class, new ResourceLocation("energyconverters", "tileentity_consumer_mj"));
        }
    }
}
