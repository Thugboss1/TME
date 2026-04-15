// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.init;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import xyz.vsngamer.elevator.network.SyncConfig;
import xyz.vsngamer.elevator.network.NetworkHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import java.util.Iterator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.ItemBlock;
import xyz.vsngamer.elevator.blocks.BlockElevator;
import net.minecraft.item.EnumDyeColor;
import java.util.EnumMap;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "elevatorid")
public class Registry
{
    private static EnumMap<EnumDyeColor, BlockElevator> ELEVATOR_BLOCKS;
    public static EnumMap<EnumDyeColor, ItemBlock> ELEVATOR_ITEMBLOCKS;
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> e) {
        for (final EnumDyeColor color : EnumDyeColor.values()) {
            final BlockElevator block = new BlockElevator(color);
            e.getRegistry().register((IForgeRegistryEntry)block);
            Registry.ELEVATOR_BLOCKS.put(color, block);
        }
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> e) {
        for (final EnumDyeColor color : EnumDyeColor.values()) {
            final ItemBlock itemBlock = new ItemBlock((Block)Registry.ELEVATOR_BLOCKS.get(color));
            itemBlock.setRegistryName("elevator_" + color.func_176610_l());
            e.getRegistry().register((IForgeRegistryEntry)itemBlock);
            Registry.ELEVATOR_ITEMBLOCKS.put(color, itemBlock);
            OreDictionary.registerOre("blockElevator", (Item)itemBlock);
        }
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent e) {
        for (final ItemBlock itemBlock : Registry.ELEVATOR_ITEMBLOCKS.values()) {
            ModelLoader.setCustomModelResourceLocation((Item)itemBlock, 0, new ModelResourceLocation(itemBlock.getRegistryName(), "inventory"));
        }
    }
    
    @SubscribeEvent
    public static void configChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("elevatorid")) {
            ConfigManager.sync("elevatorid", Config.Type.INSTANCE);
            if (Minecraft.func_71410_x().func_71387_A()) {
                ModConfig.setClientConfig(ModConfig.serverConfig.sameColor, ModConfig.serverConfig.range);
            }
        }
    }
    
    @SubscribeEvent
    public static void syncServerConfig(final PlayerEvent.PlayerLoggedInEvent e) {
        final EntityPlayerMP player = (EntityPlayerMP)e.player;
        NetworkHandler.networkWrapper.sendTo((IMessage)new SyncConfig(ModConfig.serverConfig.sameColor, ModConfig.serverConfig.range), player);
    }
    
    static {
        Registry.ELEVATOR_BLOCKS = new EnumMap<EnumDyeColor, BlockElevator>(EnumDyeColor.class);
        Registry.ELEVATOR_ITEMBLOCKS = new EnumMap<EnumDyeColor, ItemBlock>(EnumDyeColor.class);
    }
}
