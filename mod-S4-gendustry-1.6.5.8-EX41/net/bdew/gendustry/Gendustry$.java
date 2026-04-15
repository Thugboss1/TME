// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry;

import net.bdew.gendustry.misc.CommandDumpAlleles;
import net.bdew.gendustry.misc.CommandGiveSample;
import net.minecraft.command.ICommand;
import net.bdew.gendustry.misc.CommandGiveTemplate;
import net.minecraft.command.CommandHandler;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.bdew.gendustry.custom.CustomHives$;
import net.bdew.gendustry.custom.CustomFlowerAlleles$;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.bdew.gendustry.custom.CustomContent$;
import net.bdew.gendustry.recipes.ChargeRecipe$;
import net.bdew.gendustry.config.Tuning$;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.bdew.gendustry.recipes.GeneRecipe$;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.bdew.gendustry.config.Config$;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.bdew.gendustry.machines.apiary.upgrades.Upgrades$;
import net.bdew.gendustry.config.Machines$;
import net.bdew.gendustry.config.Items$;
import net.bdew.gendustry.config.Blocks$;
import net.bdew.gendustry.config.Fluids$;
import net.bdew.gendustry.machines.apiary.GendustryErrorStates$;
import net.bdew.gendustry.compat.ForestryHelper$;
import net.bdew.gendustry.compat.PowerProxy$;
import net.bdew.gendustry.config.loader.TuningLoader$;
import net.bdew.gendustry.apiimpl.RegistriesApiImpl$;
import net.bdew.gendustry.apiimpl.BlockApiImpl$;
import net.bdew.gendustry.api.GendustryAPI;
import net.bdew.gendustry.apiimpl.ItemApiImpl$;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.collection.Seq;
import java.io.File;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "gendustry", version = "1.6.5.8", name = "Gendustry", dependencies = "required-after:forestry;after:ic2;after:redstoneflux;after:tesla;required-after:bdlib@[1.14.3.9,)", modLanguage = "scala", acceptedMinecraftVersions = "[1.12,1.12.2]")
public final class Gendustry$
{
    public static final Gendustry$ MODULE$;
    private Logger log;
    private Gendustry$ instance;
    private final String modId;
    private final String channel;
    private File configDir;
    
    static {
        new Gendustry$();
    }
    
    public Logger log() {
        return this.log;
    }
    
    public void log_$eq(final Logger x$1) {
        this.log = x$1;
    }
    
    public Gendustry$ instance() {
        return this.instance;
    }
    
    public void instance_$eq(final Gendustry$ x$1) {
        this.instance = x$1;
    }
    
    public final String modId() {
        return "gendustry";
    }
    
    public final String channel() {
        return "bdew.gendustry";
    }
    
    public File configDir() {
        return this.configDir;
    }
    
    public void configDir_$eq(final File x$1) {
        this.configDir = x$1;
    }
    
    public void logDebug(final String msg, final Seq<Object> args) {
        this.log().debug(new StringOps(Predef$.MODULE$.augmentString(msg)).format((Seq)args));
    }
    
    public void logInfo(final String msg, final Seq<Object> args) {
        this.log().info(new StringOps(Predef$.MODULE$.augmentString(msg)).format((Seq)args));
    }
    
    public void logWarn(final String msg, final Seq<Object> args) {
        this.log().warn(new StringOps(Predef$.MODULE$.augmentString(msg)).format((Seq)args));
    }
    
    public void logError(final String msg, final Seq<Object> args) {
        this.log().error(new StringOps(Predef$.MODULE$.augmentString(msg)).format((Seq)args));
    }
    
    public void logWarnException(final String msg, final Throwable t, final Seq<Object> args) {
        this.log().warn(new StringOps(Predef$.MODULE$.augmentString(msg)).format((Seq)args), t);
    }
    
    public void logErrorException(final String msg, final Throwable t, final Seq<Object> args) {
        this.log().error(new StringOps(Predef$.MODULE$.augmentString(msg)).format((Seq)args), t);
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        this.log_$eq(event.getModLog());
        GendustryAPI.Items = ItemApiImpl$.MODULE$;
        GendustryAPI.Blocks = BlockApiImpl$.MODULE$;
        GendustryAPI.Registries = RegistriesApiImpl$.MODULE$;
        GendustryAPI.ConfigLoader = TuningLoader$.MODULE$;
        PowerProxy$.MODULE$.logModVersions();
        ForestryHelper$.MODULE$.logAvailableRoots();
        this.configDir_$eq(new File(event.getModConfigurationDirectory(), "gendustry"));
        TuningLoader$.MODULE$.loadConfigFiles();
        GendustryErrorStates$.MODULE$.init();
        Fluids$.MODULE$.load();
        Blocks$.MODULE$.load();
        Items$.MODULE$.load();
        Machines$.MODULE$.load();
        Upgrades$.MODULE$.init();
        final Side side = event.getSide();
        final Side client = Side.CLIENT;
        if (side == null) {
            if (client != null) {
                return;
            }
        }
        else if (!side.equals(client)) {
            return;
        }
        GendustryClient$.MODULE$.preInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        if (event.getSide().isClient()) {
            Config$.MODULE$.load(new File(this.configDir(), "client.config"));
        }
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)Config$.MODULE$.guiHandler());
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)GeneRecipe$.MODULE$);
        if (Tuning$.MODULE$.getSection("Power").getSection("RedstoneCharging").getBoolean("Enabled")) {
            ForgeRegistries.RECIPES.register((IForgeRegistryEntry)ChargeRecipe$.MODULE$);
        }
        if (ForestryHelper$.MODULE$.haveRoot("Bees")) {
            CustomContent$.MODULE$.registerBranches();
            CustomContent$.MODULE$.registerSpecies();
        }
        else {
            this.logInfo("Apiculture module seems to be disabled in Forestry, not registering custom bees", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        }
        final Side side = event.getSide();
        final Side client = Side.CLIENT;
        Label_0166: {
            if (side == null) {
                if (client != null) {
                    break Label_0166;
                }
            }
            else if (!side.equals(client)) {
                break Label_0166;
            }
            GendustryClient$.MODULE$.init();
        }
        FMLInterModComms.sendMessage("waila", "register", "net.bdew.gendustry.waila.WailaHandler.loadCallback");
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        TuningLoader$.MODULE$.loadDelayed();
        if (ForestryHelper$.MODULE$.haveRoot("Bees")) {
            CustomFlowerAlleles$.MODULE$.registerAlleles();
            CustomContent$.MODULE$.registerTemplates();
            CustomContent$.MODULE$.registerMutations();
            CustomHives$.MODULE$.registerHives();
        }
        final Side side = event.getSide();
        final Side client = Side.CLIENT;
        Label_0075: {
            if (side == null) {
                if (client != null) {
                    break Label_0075;
                }
            }
            else if (!side.equals(client)) {
                break Label_0075;
            }
            GendustryClient$.MODULE$.postInit();
        }
        RegistriesApiImpl$.MODULE$.mergeToMainRegistry();
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        final CommandHandler commandHandler = (CommandHandler)event.getServer().func_71187_D();
        commandHandler.func_71560_a((ICommand)new CommandGiveTemplate());
        commandHandler.func_71560_a((ICommand)new CommandGiveSample());
        commandHandler.func_71560_a((ICommand)new CommandDumpAlleles());
    }
    
    private Gendustry$() {
        MODULE$ = this;
        this.instance = this;
    }
}
