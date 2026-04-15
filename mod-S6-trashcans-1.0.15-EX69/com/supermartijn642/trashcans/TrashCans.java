// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans;

import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.tileentity.TileEntity;
import java.util.function.Supplier;
import net.minecraftforge.event.RegistryEvent;
import com.supermartijn642.trashcans.compat.Compatibility;
import com.supermartijn642.trashcans.filter.IFilterManager;
import com.supermartijn642.trashcans.filter.LiquidTrashCanFilters;
import com.supermartijn642.trashcans.filter.FluidFilterManager;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.supermartijn642.trashcans.packet.PacketChangeLiquidFilter;
import com.supermartijn642.trashcans.packet.PacketChangeItemFilter;
import com.supermartijn642.trashcans.packet.PacketChangeEnergyLimit;
import com.supermartijn642.trashcans.packet.PacketToggleEnergyLimit;
import com.supermartijn642.trashcans.packet.PacketToggleLiquidWhitelist;
import net.minecraftforge.fml.relauncher.Side;
import com.supermartijn642.trashcans.packet.PacketToggleItemWhitelist;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "trashcans", name = "Trash Cans", version = "1.0.14", dependencies = "required-after:supermartijn642corelib@[1.0.16,1.1.0)")
public class TrashCans
{
    public static final String MODID = "trashcans";
    public static final String NAME = "Trash Cans";
    public static final String VERSION = "1.0.14";
    public static final String DEPENDENCIES = "required-after:supermartijn642corelib@[1.0.16,1.1.0)";
    @Mod.Instance
    public static TrashCans instance;
    public static SimpleNetworkWrapper channel;
    @GameRegistry.ObjectHolder("trashcans:item_trash_can")
    public static Block item_trash_can;
    @GameRegistry.ObjectHolder("trashcans:liquid_trash_can")
    public static Block liquid_trash_can;
    @GameRegistry.ObjectHolder("trashcans:energy_trash_can")
    public static Block energy_trash_can;
    @GameRegistry.ObjectHolder("trashcans:ultimate_trash_can")
    public static Block ultimate_trash_can;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
        (TrashCans.channel = NetworkRegistry.INSTANCE.newSimpleChannel("trashcans")).registerMessage((Class)PacketToggleItemWhitelist.class, (Class)PacketToggleItemWhitelist.class, 0, Side.SERVER);
        TrashCans.channel.registerMessage((Class)PacketToggleLiquidWhitelist.class, (Class)PacketToggleLiquidWhitelist.class, 1, Side.SERVER);
        TrashCans.channel.registerMessage((Class)PacketToggleEnergyLimit.class, (Class)PacketToggleEnergyLimit.class, 2, Side.SERVER);
        TrashCans.channel.registerMessage((Class)PacketChangeEnergyLimit.class, (Class)PacketChangeEnergyLimit.class, 3, Side.SERVER);
        TrashCans.channel.registerMessage((Class)PacketChangeItemFilter.class, (Class)PacketChangeItemFilter.class, 4, Side.SERVER);
        TrashCans.channel.registerMessage((Class)PacketChangeLiquidFilter.class, (Class)PacketChangeLiquidFilter.class, 5, Side.SERVER);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent e) {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new GuiHandler());
        LiquidTrashCanFilters.register(new FluidFilterManager(), "fluid");
        Compatibility.init();
    }
    
    @Mod.EventBusSubscriber
    public static class RegistryEvents
    {
        @SubscribeEvent
        public static void onBlockRegistry(final RegistryEvent.Register<Block> e) {
            e.getRegistry().register((IForgeRegistryEntry)new TrashCanBlock("item_trash_can", (Supplier<? extends TileEntity>)TrashCanTile.ItemTrashCanTile::new, 0));
            e.getRegistry().register((IForgeRegistryEntry)new TrashCanBlock("liquid_trash_can", (Supplier<? extends TileEntity>)TrashCanTile.LiquidTrashCanTile::new, 1));
            e.getRegistry().register((IForgeRegistryEntry)new TrashCanBlock("energy_trash_can", (Supplier<? extends TileEntity>)TrashCanTile.EnergyTrashCanTile::new, 2));
            e.getRegistry().register((IForgeRegistryEntry)new TrashCanBlock("ultimate_trash_can", (Supplier<? extends TileEntity>)TrashCanTile.UltimateTrashCanTile::new, 3));
            GameRegistry.registerTileEntity((Class)TrashCanTile.ItemTrashCanTile.class, new ResourceLocation("trashcans", "itemtrashcan"));
            GameRegistry.registerTileEntity((Class)TrashCanTile.LiquidTrashCanTile.class, new ResourceLocation("trashcans", "liquidtrashcan"));
            GameRegistry.registerTileEntity((Class)TrashCanTile.EnergyTrashCanTile.class, new ResourceLocation("trashcans", "energytrashcan"));
            GameRegistry.registerTileEntity((Class)TrashCanTile.UltimateTrashCanTile.class, new ResourceLocation("trashcans", "ultimatetrashcan"));
        }
        
        @SubscribeEvent
        public static void onItemRegistry(final RegistryEvent.Register<Item> e) {
            e.getRegistry().register(new ItemBlock(TrashCans.item_trash_can).setRegistryName("item_trash_can"));
            e.getRegistry().register(new ItemBlock(TrashCans.liquid_trash_can).setRegistryName("liquid_trash_can"));
            e.getRegistry().register(new ItemBlock(TrashCans.energy_trash_can).setRegistryName("energy_trash_can"));
            e.getRegistry().register(new ItemBlock(TrashCans.ultimate_trash_can).setRegistryName("ultimate_trash_can"));
        }
    }
}
