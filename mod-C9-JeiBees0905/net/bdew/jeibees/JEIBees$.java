// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees;

import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.collection.Seq;
import java.io.File;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "jeibees", version = "0.9.0.5", name = "jeibees", dependencies = "required-after:forestry;required-after:jei", modLanguage = "scala", acceptedMinecraftVersions = "[1.12,1.12.2]")
public final class JEIBees$
{
    public static final JEIBees$ MODULE$;
    private Logger log;
    private File configDir;
    private final String modId;
    
    static {
        new JEIBees$();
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
    
    public final String modId() {
        return "jeibees";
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
        this.configDir_$eq(event.getModConfigurationDirectory());
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        Config$.MODULE$.load(new File(this.configDir(), "jeibees.cfg"));
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
    }
    
    private JEIBees$() {
        MODULE$ = this;
    }
}
