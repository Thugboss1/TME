// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import java.lang.reflect.Method;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.common.config.Configuration;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.audio.SoundHandler;
import alexiil.mc.mod.load.CLSLog;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.Minecraft;
import alexiil.mc.mod.load.json.JsonConfig;
import alexiil.mc.mod.load.ProgressDisplayer;

@Deprecated
public class MinecraftDisplayer implements ProgressDisplayer.IDisplayer
{
    private static String sound;
    private static String defaultSound;
    private JsonConfig toDisplay;
    private Minecraft mc;
    private IResourcePack myPack;
    private volatile boolean isOpen;
    private volatile boolean paused;
    private RenderingStatus status;
    
    public MinecraftDisplayer() {
        this.mc = null;
        this.isOpen = true;
        this.paused = false;
    }
    
    public static void playFinishedSound() {
        final SoundHandler soundHandler = Minecraft.func_71410_x().func_147118_V();
        ResourceLocation location = new ResourceLocation(MinecraftDisplayer.sound);
        SoundEventAccessor snd = soundHandler.func_184398_a(location);
        if (snd == null) {
            CLSLog.warn("The sound given (" + MinecraftDisplayer.sound + ") did not give a valid sound!");
            location = new ResourceLocation(MinecraftDisplayer.defaultSound);
            snd = soundHandler.func_184398_a(location);
        }
        if (snd == null) {
            CLSLog.warn("Default sound did not give a valid sound!");
        }
    }
    
    private List<IResourcePack> getOnlyList() {
        final Field[] declaredFields;
        final Field[] flds = declaredFields = this.mc.getClass().getDeclaredFields();
        for (final Field f : declaredFields) {
            if (f.getType().equals(List.class) && !Modifier.isStatic(f.getModifiers())) {
                f.setAccessible(true);
                try {
                    return (List)f.get(this.mc);
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }
    
    private static FunctionContext getDefaultMap() {
        final FunctionContext functions = new FunctionContext();
        functions.putVariableString("status").value = "Unknown";
        functions.putVariableDouble("percentage").value = 0.34;
        functions.putVariableLong("screenwidth").value = 1280L;
        functions.putVariableLong("screenheight").value = 720L;
        functions.putVariableDouble("seconds").value = 1.5;
        return functions;
    }
    
    @Override
    public void open(final Configuration cfg) {
        this.mc = Minecraft.func_71410_x();
        final ScaledResolution res = new ScaledResolution(this.mc);
        this.status = new RenderingStatus(res.func_78326_a(), res.func_78326_a());
    }
    
    private void loadResourceLoader() {
        try {
            final Class<?> resLoaderClass = Class.forName("lumien.resourceloader.ResourceLoader");
            final Object instance = resLoaderClass.newInstance();
            resLoaderClass.getField("INSTANCE").set(null, instance);
            final Method m = resLoaderClass.getMethod("preInit", FMLPreInitializationEvent.class);
            m.invoke(instance, null);
        }
        catch (final ClassNotFoundException ex) {
            CLSLog.info("Resource loader not loaded, not initialising early");
        }
        catch (final Throwable t) {
            CLSLog.warn("Resource Loader Compat FAILED!", t);
        }
    }
    
    @Override
    public void updateProgress(final String text, final double percent) {
        this.status.progressState.changeFieldProgress(new RenderingStatus.ProgressPair(text, percent), this.status.getSeconds());
    }
    
    @Override
    public void close() {
        this.isOpen = false;
        this.getOnlyList().remove(this.myPack);
    }
    
    @Override
    public void pause() {
        this.paused = true;
    }
    
    @Override
    public void resume() {
        this.paused = false;
    }
    
    @Override
    public void pushProgress() {
        this.status.progressState.pushChild(new RenderingStatus.ProgressPair("", 0.0), this.status.getSeconds());
    }
    
    @Override
    public void popProgress() {
        this.status.progressState.popChild(this.status.getSeconds());
    }
    
    @Override
    public void addFuture(final String text, final double percent) {
    }
    
    public RenderingStatus status() {
        return this.status;
    }
    
    static {
        MinecraftDisplayer.defaultSound = "random.levelup";
    }
}
