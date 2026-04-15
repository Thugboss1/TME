// 
// Decompiled by Procyon v0.6.0
// 

package artifacts;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.client.event.ModelRegistryEvent;
import artifacts.common.init.ModItems;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import artifacts.common.init.ModSoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import artifacts.common.init.ModWorldGen;
import artifacts.common.init.ModLootTables;
import artifacts.common.init.ModRecipes;
import artifacts.common.init.ModNetworkHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import artifacts.common.init.ModEntities;
import artifacts.common.init.ModCompat;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import artifacts.common.IProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "artifacts", name = "Artifacts", version = "1.12.2-1.2.3", dependencies = "required-after:baubles;after:artemislib", updateJSON = "https://raw.githubusercontent.com/ochotonida/artifacts/1.12/update.json", acceptedMinecraftVersions = "[1.12.2]")
public class Artifacts
{
    public static final String MODID = "artifacts";
    public static final String MODNAME = "Artifacts";
    public static final String VERSION = "1.12.2-1.2.3";
    public static final CreativeTab CREATIVE_TAB;
    @Mod.Instance("artifacts")
    public static Artifacts instance;
    @SidedProxy(serverSide = "artifacts.common.ServerProxy", clientSide = "artifacts.client.ClientProxy")
    public static IProxy proxy;
    
    @Mod.EventHandler
    public static void preInit(final FMLPreInitializationEvent event) {
        Artifacts.proxy.preInit();
        ModCompat.preInit();
        ModEntities.init();
    }
    
    @Mod.EventHandler
    public static void init(final FMLInitializationEvent event) {
        Artifacts.proxy.init();
        ModNetworkHandler.init();
        ModRecipes.init();
        ModLootTables.init();
        ModWorldGen.init();
        ModCompat.init();
    }
    
    @Mod.EventHandler
    public static void postInit(final FMLInitializationEvent event) {
        Artifacts.proxy.postInit();
    }
    
    static {
        CREATIVE_TAB = new CreativeTab();
    }
    
    @Mod.EventBusSubscriber
    public static class RegistrationHandler
    {
        @SubscribeEvent
        public static void registerSoundEvents(final RegistryEvent.Register<SoundEvent> event) {
            ModSoundEvents.registerSoundEvents((IForgeRegistry<SoundEvent>)event.getRegistry());
        }
        
        @SubscribeEvent
        public static void registerItems(final RegistryEvent.Register<Item> event) {
            ModItems.registerItems((IForgeRegistry<Item>)event.getRegistry());
        }
        
        @SubscribeEvent
        public static void registerItemModels(final ModelRegistryEvent event) {
            ModItems.registerModels();
        }
    }
    
    public static class CreativeTab extends CreativeTabs
    {
        public CreativeTab() {
            super("artifacts.creativetab");
        }
        
        @Nonnull
        public ItemStack func_78016_d() {
            return new ItemStack((Item)ModItems.PANIC_NECKLACE);
        }
    }
}
