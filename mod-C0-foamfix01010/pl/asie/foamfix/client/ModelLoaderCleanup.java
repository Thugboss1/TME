// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client;

import pl.asie.foamfix.FoamFix;
import pl.asie.foamfix.util.MethodHandleHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.client.model.ModelLoader;
import java.lang.invoke.MethodHandle;

public class ModelLoaderCleanup
{
    private static final MethodHandle LOADING_EXCEPTIONS_GETTER;
    private static final MethodHandle STATE_MODELS_GETTER;
    private final Ticker ticker;
    private ModelLoader loader;
    
    public ModelLoaderCleanup() {
        this.ticker = new Ticker();
    }
    
    public void tick() {
        this.ticker.onClientTick(null);
    }
    
    @SubscribeEvent
    public void onModelBake(final ModelBakeEvent event) {
        this.loader = event.getModelLoader();
        MinecraftForge.EVENT_BUS.register((Object)this.ticker);
    }
    
    static {
        LOADING_EXCEPTIONS_GETTER = MethodHandleHelper.findFieldGetter(ModelLoader.class, "loadingExceptions");
        STATE_MODELS_GETTER = MethodHandleHelper.findFieldGetter(ModelLoader.class, "stateModels");
    }
    
    public class Ticker
    {
        @SubscribeEvent
        public void onClientTick(final TickEvent.ClientTickEvent event) {
            if (ModelLoaderCleanup.this.loader != null) {
                FoamFix.logger.info("Cleaning up ModelLoader...");
                try {
                    ModelLoaderCleanup.LOADING_EXCEPTIONS_GETTER.invoke(ModelLoaderCleanup.this.loader).clear();
                }
                catch (final Throwable t) {
                    t.printStackTrace();
                }
                try {
                    ModelLoaderCleanup.STATE_MODELS_GETTER.invoke(ModelLoaderCleanup.this.loader).clear();
                }
                catch (final Throwable t) {
                    t.printStackTrace();
                }
                ModelLoaderCleanup.this.loader = null;
                MinecraftForge.EVENT_BUS.unregister((Object)this);
            }
        }
    }
}
