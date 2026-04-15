// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic;

import net.minecraftforge.fluids.FluidRegistry;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.core.registry.OrbRegistry;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.Loader;
import com.google.common.collect.Lists;
import net.minecraft.launchwrapper.Launch;
import WayofTime.bloodmagic.util.handler.IMCHandler;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.command.ICommand;
import WayofTime.bloodmagic.command.CommandBloodMagic;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLModIdMappingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import WayofTime.bloodmagic.registry.ModCorruptionBlocks;
import net.minecraftforge.fml.common.network.IGuiHandler;
import WayofTime.bloodmagic.client.gui.GuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import WayofTime.bloodmagic.registry.ModArmourTrackers;
import WayofTime.bloodmagic.meteor.MeteorConfigHandler;
import WayofTime.bloodmagic.registry.ModRituals;
import WayofTime.bloodmagic.registry.ModRecipes;
import WayofTime.bloodmagic.network.BloodMagicPacketHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import WayofTime.bloodmagic.structures.ModDungeons;
import WayofTime.bloodmagic.registry.ModTranquilityHandlers;
import java.util.Collection;
import WayofTime.bloodmagic.util.PluginUtil;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.io.File;
import net.minecraftforge.fml.common.SidedProxy;
import WayofTime.bloodmagic.proxy.CommonProxy;
import net.minecraft.creativetab.CreativeTabs;
import WayofTime.bloodmagic.ritual.RitualManager;
import WayofTime.bloodmagic.api.BloodMagicPlugin;
import WayofTime.bloodmagic.api.IBloodMagicPlugin;
import org.apache.commons.lang3.tuple.Pair;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "bloodmagic", name = "Blood Magic: Alchemical Wizardry", version = "1.12.2-2.4.3-105", dependencies = "required-after:guideapi;", guiFactory = "WayofTime.bloodmagic.client.gui.GuiBloodMagicConfig$Factory", acceptedMinecraftVersions = "[1.12.2]")
public class BloodMagic
{
    public static final String MODID = "bloodmagic";
    public static final String NAME = "Blood Magic: Alchemical Wizardry";
    public static final String VERSION = "1.12.2-2.4.3-105";
    public static final String DEPEND = "required-after:guideapi;";
    public static final boolean IS_DEV;
    public static final List<Pair<IBloodMagicPlugin, BloodMagicPlugin>> PLUGINS;
    public static final RitualManager RITUAL_MANAGER;
    public static final CreativeTabs TAB_BM;
    public static CreativeTabs TAB_TOMES;
    @SidedProxy(serverSide = "WayofTime.bloodmagic.proxy.CommonProxy", clientSide = "WayofTime.bloodmagic.proxy.ClientProxy")
    public static CommonProxy proxy;
    @Mod.Instance("bloodmagic")
    public static BloodMagic instance;
    private File configDir;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        this.configDir = new File(event.getModConfigurationDirectory(), "bloodmagic");
        BloodMagic.PLUGINS.addAll(PluginUtil.gatherPlugins(event.getAsmData()));
        PluginUtil.injectAPIInstances(PluginUtil.gatherInjections(event.getAsmData()));
        ModTranquilityHandlers.init();
        ModDungeons.init();
        BloodMagic.RITUAL_MANAGER.discover(event.getAsmData());
        BloodMagic.proxy.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        BloodMagicPacketHandler.init();
        PluginUtil.handlePluginStep(PluginUtil.RegistrationStep.PLUGIN_REGISTER);
        ModRecipes.init();
        ModRituals.initHarvestHandlers();
        ModRituals.initCuttingFluids();
        MeteorConfigHandler.init(new File(this.configDir, "meteors"));
        ModArmourTrackers.init();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)BloodMagic.instance, (IGuiHandler)new GuiHandler());
        ModCorruptionBlocks.init();
        BloodMagic.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ModRecipes.addCompressionHandlers();
        BloodMagic.proxy.postInit();
    }
    
    @Mod.EventHandler
    public void modMapping(final FMLModIdMappingEvent event) {
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandBloodMagic());
    }
    
    @Mod.EventHandler
    public void onIMCRecieved(final FMLInterModComms.IMCEvent event) {
        IMCHandler.handleIMC(event);
    }
    
    static {
        IS_DEV = Launch.blackboard.get("fml.deobfuscatedEnvironment");
        PLUGINS = Lists.newArrayList();
        RITUAL_MANAGER = new RitualManager(new Configuration(new File(Loader.instance().getConfigDir(), "bloodmagic/rituals.cfg")));
        TAB_BM = new CreativeTabs("bloodmagic.creativeTab") {
            public ItemStack func_78016_d() {
                return OrbRegistry.getOrbStack(RegistrarBloodMagic.ORB_WEAK);
            }
        };
        BloodMagic.TAB_TOMES = new CreativeTabs("bloodmagic.creativeTabTome") {
            public ItemStack func_78016_d() {
                return new ItemStack(RegistrarBloodMagicItems.UPGRADE_TOME);
            }
            
            public boolean hasSearchBar() {
                return true;
            }
        }.func_78014_h().func_78025_a("item_search.png");
        FluidRegistry.enableUniversalBucket();
    }
}
