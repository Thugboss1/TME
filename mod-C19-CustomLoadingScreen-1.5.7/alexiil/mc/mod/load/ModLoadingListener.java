// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load;

import java.util.ArrayList;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.google.common.eventbus.Subscribe;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import java.lang.reflect.Field;
import java.util.Iterator;
import com.google.common.eventbus.EventBus;
import net.minecraftforge.fml.common.FMLModContainer;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import java.util.List;

public class ModLoadingListener
{
    public static volatile ModStage stage;
    public static final List<String> modIds;
    private static final List<ModLoadingListener> listeners;
    private final ModContainer mod;
    
    public static void setup() {
        for (final ModContainer mod : Loader.instance().getActiveModList()) {
            if (mod instanceof FMLModContainer) {
                EventBus bus = null;
                try {
                    final Field f = FMLModContainer.class.getDeclaredField("eventBus");
                    f.setAccessible(true);
                    bus = (EventBus)f.get(mod);
                }
                catch (final Throwable t) {
                    t.printStackTrace();
                }
                if (bus == null) {
                    continue;
                }
                bus.register((Object)new ModLoadingListener(mod));
            }
        }
    }
    
    public ModLoadingListener(final ModContainer mod) {
        this.mod = mod;
        ModLoadingListener.modIds.add(mod.getModId());
        ModLoadingListener.listeners.add(this);
    }
    
    @Subscribe
    public void construct(final FMLConstructionEvent event) {
        doProgress(LoaderStage.CONSTRUCT, this);
    }
    
    @Subscribe
    public void preinit(final FMLPreInitializationEvent event) {
        doProgress(LoaderStage.PRE_INIT, this);
    }
    
    @Subscribe
    public void init(final FMLInitializationEvent event) {
        doProgress(LoaderStage.INIT, this);
    }
    
    @Subscribe
    public void postinit(final FMLPostInitializationEvent event) {
        doProgress(LoaderStage.POST_INIT, this);
    }
    
    @Subscribe
    public void loadComplete(final FMLLoadCompleteEvent event) {
        doProgress(LoaderStage.LOAD_COMPLETE, this);
    }
    
    private static void doProgress(final LoaderStage state, final ModLoadingListener mod) {
        ModStage ms = ModLoadingListener.stage;
        if (ms == null) {
            if (mod == null) {
                ms = new ModStage(state, 0);
            }
            else {
                ms = new ModStage(state, ModLoadingListener.listeners.indexOf(mod));
            }
        }
        ModLoadingListener.stage = ms.getNext();
        try {
            Thread.sleep(20L);
        }
        catch (final InterruptedException ex) {}
    }
    
    static {
        ModLoadingListener.stage = null;
        modIds = new ArrayList<String>();
        listeners = new ArrayList<ModLoadingListener>();
    }
    
    public enum LoaderStage
    {
        CONSTRUCT("construction", 0), 
        PRE_INIT("pre_initialization", 0), 
        LITE_LOADER_INIT("lite", true, true, 0), 
        INIT("initialization", 0), 
        POST_INIT("post_initialization", 1), 
        LOAD_COMPLETE("completed", 1);
        
        public final boolean isAfterReload1;
        private String translatedName;
        final String name;
        final boolean isLoneState;
        final boolean shouldSkip;
        
        private LoaderStage(final String name, final boolean loneState, final boolean skip, final int state) {
            this.translatedName = null;
            this.isAfterReload1 = (state > 0);
            this.isLoneState = loneState;
            this.name = name;
            this.shouldSkip = skip;
        }
        
        private LoaderStage(final String name, final int state) {
            this(name, false, false, state);
        }
        
        public String translate() {
            if (this.translatedName != null) {
                return this.translatedName;
            }
            return this.translatedName = Translation.translate("customloadingscreen.modstate." + this.name);
        }
    }
    
    public static class ModStage
    {
        public final LoaderStage state;
        public final int index;
        
        @Override
        public String toString() {
            return "ModStage [state=" + this.state + ", index=" + this.index + "]";
        }
        
        public ModStage(final LoaderStage state, final int index) {
            this.state = state;
            this.index = index;
        }
        
        public ModStage getNext() {
            int ind = this.index + 1;
            LoaderStage s = this.state;
            if (ind == ModLoadingListener.listeners.size() || s.isLoneState) {
                ind = 0;
                final int ord = s.ordinal() + 1;
                if (ord == LoaderStage.values().length) {
                    return this;
                }
                s = LoaderStage.values()[ord];
                if (s.shouldSkip) {
                    return new ModStage(s, ind).getNext();
                }
            }
            return new ModStage(s, ind);
        }
        
        public String getDisplayText() {
            return this.state.translate();
        }
        
        public String getSubDisplayText() {
            if (this.state.isLoneState) {
                return "";
            }
            return ModLoadingListener.listeners.get(this.index).mod.getName();
        }
        
        public int getSubProgress(final int max) {
            return this.index * max / ModLoadingListener.listeners.size();
        }
    }
}
