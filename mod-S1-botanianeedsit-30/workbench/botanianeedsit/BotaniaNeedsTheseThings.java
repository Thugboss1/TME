// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit;

import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import workbench.botanianeedsit.common.tile.ManaChargerTile;
import net.minecraft.item.ItemBlock;
import workbench.botanianeedsit.common.item.ManaCapacitorItem;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import workbench.botanianeedsit.common.block.ManaChargerBlock;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import workbench.botanianeedsit.common.lexicon.LexiconIntegration;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import workbench.botanianeedsit.common.core.proxy.IProxy;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botanianeedsit")
@Mod(modid = "botanianeedsit", name = "Botania Needs These Things!", dependencies = "required-after:botania@[r1.10,);", acceptedMinecraftVersions = "[1.12.2]")
public class BotaniaNeedsTheseThings
{
    public static final String MOD_ID = "botanianeedsit";
    public static final String MOD_NAME = "Botania Needs These Things!";
    @SidedProxy(serverSide = "workbench.botanianeedsit.common.core.proxy.CommonProxy", clientSide = "workbench.botanianeedsit.client.core.proxy.ClientProxy")
    public static IProxy proxy;
    
    @Mod.EventHandler
    public static void preInit(final FMLPreInitializationEvent event) {
        BotaniaNeedsTheseThings.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public static void init(final FMLInitializationEvent event) {
        LexiconIntegration.init();
    }
    
    @SubscribeEvent
    public static void init(final RegistryEvent.Register<Block> event) {
        event.getRegistry().register((IForgeRegistryEntry)((Block)new ManaChargerBlock().setRegistryName("botanianeedsit", "mana_charger")).func_149663_c("mana_charger").func_149647_a(ModObjects.creativeTab));
        registerTileEntities();
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        System.out.println(ModObjects.MANA_CHARGER_BLOCK);
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Item[] { ((Item)new ManaCapacitorItem(Config.manasteelManaCapacitorVolume).setRegistryName("botanianeedsit", "mana_capacitor_manasteel")).func_77655_b("mana_capacitor_manasteel").func_77637_a(ModObjects.creativeTab), ((Item)new ManaCapacitorItem(Config.elementiumManaCapacitorVolume).setRegistryName("botanianeedsit", "mana_capacitor_elementium")).func_77655_b("mana_capacitor_manasteel").func_77637_a(ModObjects.creativeTab), ((Item)new ManaCapacitorItem(Config.terrasteelManacapacitorVolume).setRegistryName("botanianeedsit", "mana_capacitor_terrasteel")).func_77655_b("mana_capacitor_terrasteel").func_77637_a(ModObjects.creativeTab), ((Item)new ItemBlock(ModObjects.MANA_CHARGER_BLOCK).setRegistryName(ModObjects.MANA_CHARGER_BLOCK.getRegistryName())).func_77655_b("mana_charger").func_77637_a(ModObjects.creativeTab) });
    }
    
    public static void registerTileEntities() {
        GameRegistry.registerTileEntity((Class)ManaChargerTile.class, new ResourceLocation("botanianeedsit", "mana_charger"));
    }
}
