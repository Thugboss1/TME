// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.init;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.xalcon.energyconverters.common.blocks.BlockConsumerMj;
import net.xalcon.energyconverters.common.blocks.BlockProducerMj;
import net.xalcon.energyconverters.common.blocks.BlockConsumerFe;
import net.xalcon.energyconverters.common.blocks.BlockProducerFe;
import net.xalcon.energyconverters.common.blocks.BlockConsumerTesla;
import net.xalcon.energyconverters.common.blocks.BlockProducerTesla;
import net.xalcon.energyconverters.common.blocks.BlockConsumerRf;
import net.xalcon.energyconverters.common.blocks.BlockProducerRf;
import net.xalcon.energyconverters.common.blocks.BlockConsumerEu;
import net.xalcon.energyconverters.common.blocks.BlockProducerEu;
import net.xalcon.energyconverters.common.blocks.BlockEnergyBridge;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
@GameRegistry.ObjectHolder("energyconverters")
public class ModBlocks
{
    @GameRegistry.ObjectHolder("energy_bridge")
    private static BlockEnergyBridge energyBridge;
    @GameRegistry.ObjectHolder("energy_producer_eu")
    private static BlockProducerEu producerEu;
    @GameRegistry.ObjectHolder("energy_consumer_eu")
    private static BlockConsumerEu consumerEu;
    @GameRegistry.ObjectHolder("energy_producer_rf")
    private static BlockProducerRf producerRf;
    @GameRegistry.ObjectHolder("energy_consumer_rf")
    private static BlockConsumerRf consumerRf;
    @GameRegistry.ObjectHolder("energy_producer_tesla")
    private static BlockProducerTesla producerTesla;
    @GameRegistry.ObjectHolder("energy_consumer_tesla")
    private static BlockConsumerTesla consumerTesla;
    @GameRegistry.ObjectHolder("energy_producer_fe")
    private static BlockProducerFe producerFe;
    @GameRegistry.ObjectHolder("energy_consumer_fe")
    private static BlockConsumerFe consumerFe;
    @GameRegistry.ObjectHolder("energy_producer_mj")
    private static BlockProducerMj producerMj;
    @GameRegistry.ObjectHolder("energy_consumer_mj")
    private static BlockConsumerMj consumerMj;
    
    @SubscribeEvent
    public static void onRegisterBlocks(final RegistryEvent.Register<Block> event) {
        event.getRegistry().register((IForgeRegistryEntry)new BlockEnergyBridge());
        event.getRegistry().register((IForgeRegistryEntry)new BlockProducerFe());
        event.getRegistry().register((IForgeRegistryEntry)new BlockConsumerFe());
        if (Loader.isModLoaded("ic2")) {
            event.getRegistry().register((IForgeRegistryEntry)new BlockProducerEu());
            event.getRegistry().register((IForgeRegistryEntry)new BlockConsumerEu());
        }
        if (Loader.isModLoaded("tesla")) {
            event.getRegistry().register((IForgeRegistryEntry)new BlockProducerTesla());
            event.getRegistry().register((IForgeRegistryEntry)new BlockConsumerTesla());
        }
        if (Loader.isModLoaded("redstoneflux")) {
            event.getRegistry().register((IForgeRegistryEntry)new BlockProducerRf());
            event.getRegistry().register((IForgeRegistryEntry)new BlockConsumerRf());
        }
        if (Loader.isModLoaded("buildcraftcore")) {
            event.getRegistry().register((IForgeRegistryEntry)new BlockProducerMj());
            event.getRegistry().register((IForgeRegistryEntry)new BlockConsumerMj());
        }
    }
    
    @SubscribeEvent
    public static void onRegisterItems(final RegistryEvent.Register<Item> event) {
        event.getRegistry().register((IForgeRegistryEntry)ModBlocks.energyBridge.createItemBlock());
        event.getRegistry().register((IForgeRegistryEntry)ModBlocks.producerFe.createItemBlock());
        event.getRegistry().register((IForgeRegistryEntry)ModBlocks.consumerFe.createItemBlock());
        if (Loader.isModLoaded("ic2")) {
            event.getRegistry().register((IForgeRegistryEntry)ModBlocks.producerEu.createItemBlock());
            event.getRegistry().register((IForgeRegistryEntry)ModBlocks.consumerEu.createItemBlock());
        }
        if (Loader.isModLoaded("tesla")) {
            event.getRegistry().register((IForgeRegistryEntry)ModBlocks.consumerTesla.createItemBlock());
            event.getRegistry().register((IForgeRegistryEntry)ModBlocks.producerTesla.createItemBlock());
        }
        if (Loader.isModLoaded("redstoneflux")) {
            event.getRegistry().register((IForgeRegistryEntry)ModBlocks.producerRf.createItemBlock());
            event.getRegistry().register((IForgeRegistryEntry)ModBlocks.consumerRf.createItemBlock());
        }
        if (Loader.isModLoaded("buildcraftcore")) {
            event.getRegistry().register((IForgeRegistryEntry)ModBlocks.producerMj.createItemBlock());
            event.getRegistry().register((IForgeRegistryEntry)ModBlocks.consumerMj.createItemBlock());
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onRegisterModels(final ModelRegistryEvent event) {
        ModBlocks.energyBridge.registerItemModel(Item.func_150898_a((Block)ModBlocks.energyBridge));
        ModBlocks.producerFe.registerItemModel(Item.func_150898_a((Block)ModBlocks.producerFe));
        ModBlocks.consumerFe.registerItemModel(Item.func_150898_a((Block)ModBlocks.consumerFe));
        if (Loader.isModLoaded("ic2")) {
            ModBlocks.producerEu.registerItemModel(Item.func_150898_a((Block)ModBlocks.producerEu));
            ModBlocks.consumerEu.registerItemModel(Item.func_150898_a((Block)ModBlocks.consumerEu));
        }
        if (Loader.isModLoaded("tesla")) {
            ModBlocks.consumerTesla.registerItemModel(Item.func_150898_a((Block)ModBlocks.consumerTesla));
            ModBlocks.producerTesla.registerItemModel(Item.func_150898_a((Block)ModBlocks.producerTesla));
        }
        if (Loader.isModLoaded("redstoneflux")) {
            ModBlocks.producerRf.registerItemModel(Item.func_150898_a((Block)ModBlocks.producerRf));
            ModBlocks.consumerRf.registerItemModel(Item.func_150898_a((Block)ModBlocks.consumerRf));
        }
        if (Loader.isModLoaded("buildcraftcore")) {
            ModBlocks.producerMj.registerItemModel(Item.func_150898_a((Block)ModBlocks.producerMj));
            ModBlocks.consumerMj.registerItemModel(Item.func_150898_a((Block)ModBlocks.consumerMj));
        }
    }
    
    public static BlockEnergyBridge getEnergyBridge() {
        return ModBlocks.energyBridge;
    }
}
