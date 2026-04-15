// 
// Decompiled by Procyon v0.6.0
// 

package bl4ckscor3.mod.particleculling;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "particleculling", name = "Particle Culling", version = "v1.4.3", clientSideOnly = true, acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber(modid = "particleculling")
public class ParticleCulling
{
    public static final String MODID = "particleculling";
    public static final Logger LOGGER;
    public static Class<?> particleClass;
    public static CullThread cullThread;
    
    @Mod.EventHandler
    public void onLoadComplete(final FMLLoadCompleteEvent event) {
        updateIgnoredParticles();
        (ParticleCulling.cullThread = new CullThread()).start();
    }
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("particleculling")) {
            ConfigManager.sync("particleculling", Config.Type.INSTANCE);
            updateIgnoredParticles();
        }
    }
    
    private static void updateIgnoredParticles() {
        Configuration.ignoredParticleClasses = new ArrayList<Class<?>>();
        for (final String className : Configuration.ignoredParticles) {
            try {
                final Class<?> clazz = Class.forName(className);
                if (ParticleCulling.particleClass.isAssignableFrom(clazz)) {
                    Configuration.ignoredParticleClasses.add(clazz);
                }
                else {
                    ParticleCulling.LOGGER.warn("{} is not a particle class or does not extend the vanilla particle class!", (Object)className);
                }
            }
            catch (final ClassNotFoundException e) {
                ParticleCulling.LOGGER.warn("Could not find particle class {}. If the mod is not installed, this can be ignored.", (Object)className);
            }
        }
    }
    
    public static boolean isParticleIgnored(final Class<?> particleClass) {
        for (final Class<?> ignoredParticleClass : Configuration.ignoredParticleClasses) {
            if (ignoredParticleClass.isAssignableFrom(particleClass)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        LOGGER = LogManager.getLogger("particleculling");
        ParticleCulling.particleClass = null;
        try {
            ParticleCulling.particleClass = Class.forName("net.minecraft.client.particle.Particle");
        }
        catch (final ClassNotFoundException e) {
            ParticleCulling.LOGGER.error("Could not find vanilla particle class! Something is wrong.");
        }
    }
    
    @Config(modid = "particleculling")
    public static class Configuration
    {
        @Config.Comment({ "Set this to false if you do not want to cull particles that technically are in the player's view but are obstructed by blocks." })
        public static boolean cullBehindBlocks;
        @Config.Comment({ "Set this to true if you don't want particles to be rendered behind glass and other transparent blocks. This does nothing if \"cullBehindBlocks\" is turned off." })
        public static boolean cullBehindGlass;
        @Config.Comment({ "Set this to false to disable particle culling while being in spectator mode. This is useful to take screenshots without having particles removed." })
        public static boolean cullInSpectator;
        @Config.Comment({ "The minimum amount of blocks behind which particles start to get culled. Only effective if \"cullBehindBlocks\" is turned on." })
        @Config.RangeInt(min = 1, max = 50)
        public static int blockBuffer;
        @Config.Comment({ "Set this to false to disable all of particle culling's features." })
        public static boolean cullingEnabled;
        @Config.Comment({ "Add particle classes here that should be ignored by Particle Culling.", "Example: To ignore Minecraft's breaking particles and any derivates, add \"net.minecraft.client.particle.ParticleBreaking\" to the list" })
        public static String[] ignoredParticles;
        @Config.Ignore
        public static List<Class<?>> ignoredParticleClasses;
        
        static {
            Configuration.cullBehindBlocks = true;
            Configuration.cullBehindGlass = false;
            Configuration.cullInSpectator = true;
            Configuration.blockBuffer = 1;
            Configuration.cullingEnabled = true;
            Configuration.ignoredParticles = new String[] { "org.orecruncher.dsurround.client.fx.particle.mote.ParticleCollection", "com.TominoCZ.FBP.particle.FBPParticleBlock", "xzeroair.trinkets.client.particles.ParticleGreed", "thaumcraft.client.fx.beams.FXBolt", "net.minecraft.client.particle.ParticleItemPickup" };
        }
    }
}
