// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import net.minecraft.command.ICommand;
import net.minecraft.command.CommandHandler;
import net.bdew.lib.render.ColorHandlers$;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.bdew.lib.tooltip.TooltipHandler$;
import net.bdew.lib.capabilities.CapAdapters$;
import net.bdew.lib.multiblock.network.NetHandler$;
import net.bdew.lib.network.NetworkSecurityLoader$;
import net.bdew.lib.multiblock.network.MsgOutputCfgSlot;
import net.bdew.lib.multiblock.network.MsgOutputCfg;
import net.bdew.lib.multiblock.data.MsgOutputCfgRSMode;
import net.bdew.lib.network.BaseMessage;
import net.bdew.lib.network.SerializedMessageCodec$;
import net.minecraftforge.fml.common.ICrashCallable;
import net.minecraftforge.fml.common.FMLCommonHandler;
import scala.collection.mutable.StringBuilder;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.collection.Seq;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import java.io.File;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "bdlib", name = "BD lib", version = "1.14.3.12", modLanguage = "scala", acceptedMinecraftVersions = "[1.12,1.12.2]")
public final class BdLib$
{
    public static final BdLib$ MODULE$;
    private Logger log;
    private File configDir;
    private final Event1<FMLServerStartingEvent> onServerStarting;
    private final Event1<FMLServerStoppingEvent> onServerStopping;
    
    static {
        new BdLib$();
    }
    
    public Logger log() {
        return this.log;
    }
    
    public void log_$eq(final Logger x$1) {
        this.log = x$1;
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
    
    public Event1<FMLServerStartingEvent> onServerStarting() {
        return this.onServerStarting;
    }
    
    public Event1<FMLServerStoppingEvent> onServerStopping() {
        return this.onServerStopping;
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent ev) {
        this.log_$eq(ev.getModLog());
        this.log().info("bdlib 1.14.3.12 loaded");
        this.log().debug(new StringBuilder().append((Object)"List of loaded APIs: ").append((Object)ApiReporter$.MODULE$.APIs()).toString());
        FMLCommonHandler.instance().registerCrashCallable((ICrashCallable)ApiReporter$.MODULE$);
        this.configDir_$eq(new File(ev.getModConfigurationDirectory(), "bdlib"));
        SerializedMessageCodec$.MODULE$.addValidClass(BaseMessage.class);
        SerializedMessageCodec$.MODULE$.addValidClass(MsgOutputCfgRSMode.class);
        SerializedMessageCodec$.MODULE$.addValidClass(MsgOutputCfg.class);
        SerializedMessageCodec$.MODULE$.addValidClass(MsgOutputCfgSlot.class);
        NetworkSecurityLoader$.MODULE$.loadConfigFiles();
        NetHandler$.MODULE$.init();
        CapAdapters$.MODULE$.init();
        if (ev.getSide().isClient()) {
            TooltipHandler$.MODULE$.init();
        }
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent ev) {
        if (ev.getSide().isClient()) {
            ColorHandlers$.MODULE$.addDelayed();
        }
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        final CommandHandler commandHandler = (CommandHandler)event.getServer().func_71187_D();
        commandHandler.func_71560_a((ICommand)CommandDumpRegistry$.MODULE$);
        commandHandler.func_71560_a((ICommand)CommandOreDistribution$.MODULE$);
        this.onServerStarting().trigger(event);
    }
    
    @Mod.EventHandler
    public void serverStopping(final FMLServerStoppingEvent event) {
        this.onServerStopping().trigger(event);
    }
    
    private BdLib$() {
        MODULE$ = this;
        this.configDir = null;
        this.onServerStarting = Event$.MODULE$.apply();
        this.onServerStopping = Event$.MODULE$.apply();
    }
}
