// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.control;

import java.util.HashMap;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.lang.reflect.Field;
import net.minecraftforge.fml.common.ModContainer;
import com.google.common.eventbus.EventBus;
import net.minecraftforge.fml.common.FMLModContainer;
import net.minecraftforge.common.MinecraftForge;
import slimeknights.mantle.pulsar.pulse.Pulse;
import net.minecraftforge.fml.common.ICrashCallable;
import slimeknights.mantle.pulsar.internal.CrashHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import slimeknights.mantle.pulsar.flightpath.IExceptionHandler;
import slimeknights.mantle.pulsar.internal.BusExceptionHandler;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.Loader;
import slimeknights.mantle.pulsar.internal.Configuration;
import slimeknights.mantle.pulsar.flightpath.ISubscriberLocator;
import java.lang.annotation.Annotation;
import slimeknights.mantle.pulsar.flightpath.lib.AnnotationLocator;
import com.google.common.eventbus.Subscribe;
import java.util.LinkedHashMap;
import slimeknights.mantle.pulsar.config.IConfiguration;
import slimeknights.mantle.pulsar.flightpath.Flightpath;
import slimeknights.mantle.pulsar.pulse.PulseMeta;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class PulseManager
{
    private Logger log;
    private final boolean useConfig;
    private static final Map<String, Map<Object, PulseMeta>> ALL_PULSES;
    private final Map<Object, PulseMeta> pulses;
    private final Flightpath flightpath;
    private boolean blockNewRegistrations;
    private boolean configLoaded;
    private IConfiguration conf;
    private String id;
    
    public PulseManager(final String configName) {
        this.pulses = new LinkedHashMap<Object, PulseMeta>();
        this.flightpath = new Flightpath(new AnnotationLocator((Class<? extends Annotation>)Subscribe.class));
        this.blockNewRegistrations = false;
        this.configLoaded = false;
        this.init();
        this.useConfig = true;
        this.conf = new Configuration(configName, this.log);
    }
    
    public PulseManager(final IConfiguration config) {
        this.pulses = new LinkedHashMap<Object, PulseMeta>();
        this.flightpath = new Flightpath(new AnnotationLocator((Class<? extends Annotation>)Subscribe.class));
        this.blockNewRegistrations = false;
        this.configLoaded = false;
        this.init();
        this.useConfig = true;
        this.conf = config;
    }
    
    private void init() {
        final String modId = Loader.instance().activeModContainer().getModId();
        this.id = modId;
        this.log = LogManager.getLogger("Pulsar-" + modId);
        this.flightpath.setExceptionHandler(new BusExceptionHandler(modId));
        FMLCommonHandler.instance().registerCrashCallable((ICrashCallable)new CrashHandler(modId, this));
        PulseManager.ALL_PULSES.put(modId, this.pulses);
        this.attachToContainerEventBus(this);
    }
    
    public void setPulseExceptionHandler(final IExceptionHandler handler) {
        this.flightpath.setExceptionHandler(handler);
    }
    
    public void registerPulse(final Object pulse) {
        if (this.blockNewRegistrations) {
            throw new RuntimeException("A mod tried to register a plugin after preinit! Pulse: " + pulse);
        }
        if (!this.configLoaded) {
            this.conf.load();
            this.configLoaded = true;
        }
        boolean missingDeps = false;
        String id;
        String description;
        String deps;
        String pulseDeps;
        boolean forced;
        boolean enabled;
        boolean defaultEnabled;
        try {
            final Pulse p = pulse.getClass().getAnnotation(Pulse.class);
            id = p.id();
            description = p.description();
            deps = p.modsRequired();
            pulseDeps = p.pulsesRequired();
            forced = p.forced();
            enabled = p.defaultEnable();
            defaultEnabled = p.defaultEnable();
        }
        catch (final NullPointerException ex) {
            throw new RuntimeException("Could not parse @Pulse annotation for Pulse: " + pulse);
        }
        if (description.equals("")) {
            description = null;
        }
        if (!deps.equals("")) {
            final String[] split;
            final String[] parsedDeps = split = deps.split(";");
            for (final String s : split) {
                if (!Loader.isModLoaded(s)) {
                    this.log.info("Skipping Pulse " + id + "; missing dependency: " + s);
                    missingDeps = true;
                    enabled = false;
                    break;
                }
            }
        }
        final PulseMeta meta = new PulseMeta(id, description, forced, enabled, defaultEnabled);
        meta.setMissingDeps(missingDeps || !this.hasRequiredPulses(meta, pulseDeps));
        meta.setEnabled(this.getEnabledFromConfig(meta));
        if (meta.isEnabled()) {
            this.pulses.put(pulse, meta);
            this.flightpath.register(pulse);
            MinecraftForge.EVENT_BUS.register(pulse);
        }
    }
    
    private void attachToContainerEventBus(final Object obj) {
        final ModContainer cnt = Loader.instance().activeModContainer();
        this.log.debug("Attaching [" + obj + "] to event bus for container [" + cnt + "]");
        try {
            final FMLModContainer mc = (FMLModContainer)cnt;
            final Field ebf = mc.getClass().getDeclaredField("eventBus");
            final boolean access = ebf.isAccessible();
            ebf.setAccessible(true);
            final EventBus eb = (EventBus)ebf.get(mc);
            ebf.setAccessible(access);
            eb.register(obj);
        }
        catch (final NoSuchFieldException nsfe) {
            throw new RuntimeException("Pulsar >> Incompatible FML mod container (missing eventBus field) - wrong Forge version?");
        }
        catch (final IllegalAccessException iae) {
            throw new RuntimeException("Pulsar >> Security Manager blocked access to eventBus on mod container. Cannot continue.");
        }
        catch (final ClassCastException cce) {
            throw new RuntimeException("Pulsar >> Something in the mod container had the wrong type? " + cce.getMessage());
        }
    }
    
    @Subscribe
    public void propagateEvent(final Object evt) {
        if (evt instanceof FMLPreInitializationEvent) {
            this.preInit((FMLPreInitializationEvent)evt);
        }
        this.flightpath.post(evt);
    }
    
    private boolean getEnabledFromConfig(final PulseMeta meta) {
        return meta.isForced() || !this.useConfig || this.conf.isModuleEnabled(meta);
    }
    
    private void preInit(final FMLPreInitializationEvent evt) {
        if (!this.blockNewRegistrations) {
            this.conf.flush();
        }
        this.blockNewRegistrations = true;
    }
    
    private boolean hasRequiredPulses(final PulseMeta meta, final String deps) {
        if (!deps.equals("")) {
            final String[] split;
            final String[] parsedDeps = split = deps.split(";");
            for (final String s : split) {
                if (!this.isPulseLoaded(s)) {
                    this.log.info("Skipping Pulse " + meta.getId() + "; missing pulse: " + s);
                    return false;
                }
            }
        }
        return true;
    }
    
    public boolean isPulseLoaded(final String pulseId) {
        if (pulseId.contains(":")) {
            return isPulseLoadedGlobal(pulseId);
        }
        return isPulseLoaded(this.pulses, pulseId);
    }
    
    public static boolean isPulseLoadedGlobal(final String pulseId) {
        final ResourceLocation loc = new ResourceLocation(pulseId);
        final Map<Object, PulseMeta> pulses = PulseManager.ALL_PULSES.get(loc.func_110624_b());
        return pulses != null && isPulseLoaded(pulses, loc.func_110623_a());
    }
    
    private static boolean isPulseLoaded(final Map<Object, PulseMeta> pulses, final String pulseId) {
        for (final Map.Entry<Object, PulseMeta> entry : pulses.entrySet()) {
            if (entry.getValue().getId().equalsIgnoreCase(pulseId)) {
                return true;
            }
        }
        return false;
    }
    
    public Collection<PulseMeta> getAllPulseMetadata() {
        return this.pulses.values();
    }
    
    @Override
    public String toString() {
        return "PulseManager[" + this.id + "]";
    }
    
    static {
        ALL_PULSES = new HashMap<String, Map<Object, PulseMeta>>();
    }
}
