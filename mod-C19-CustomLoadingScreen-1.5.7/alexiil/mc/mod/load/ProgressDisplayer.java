// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load;

import com.google.common.collect.Queues;
import java.util.ArrayList;
import java.util.Iterator;
import alexiil.mc.mod.load.render.MinecraftDisplayerWrapper;
import net.minecraftforge.fml.client.FMLFileResourcePack;
import net.minecraftforge.fml.common.DummyModContainer;
import net.minecraftforge.fml.common.ModMetadata;
import java.util.Deque;
import net.minecraftforge.fml.common.ModContainer;
import java.io.File;
import net.minecraftforge.common.config.Configuration;
import java.util.List;

@Deprecated
public class ProgressDisplayer
{
    private static List<IDisplayer> displayers;
    private static int clientState;
    public static Configuration cfg;
    public static File coreModLocation;
    public static ModContainer modContainer;
    private static Deque<Integer> stepsQueue;
    private static Deque<Integer> stepsCurrent;
    
    public static boolean isClient() {
        if (ProgressDisplayer.clientState < 1000) {
            return true;
        }
        if (ProgressDisplayer.clientState != -1) {
            return ProgressDisplayer.clientState == 1;
        }
        final StackTraceElement[] stackTrace;
        final StackTraceElement[] steArr = stackTrace = Thread.currentThread().getStackTrace();
        for (final StackTraceElement ste : stackTrace) {
            if (ste.getClassName().startsWith("net.minecraft.server")) {
                ProgressDisplayer.clientState = 0;
                return false;
            }
        }
        ProgressDisplayer.clientState = 1;
        return true;
    }
    
    public static void start(final File coremodLocation) {
        ProgressDisplayer.coreModLocation = coremodLocation;
        if (ProgressDisplayer.coreModLocation == null) {
            ProgressDisplayer.coreModLocation = new File("./../bin/");
        }
        final ModMetadata md = new ModMetadata();
        md.name = "Custom Loading Screen";
        md.modId = "customloadingscreen";
        ProgressDisplayer.modContainer = (ModContainer)new DummyModContainer(md) {
            public Class<?> getCustomResourcePackClass() {
                return FMLFileResourcePack.class;
            }
            
            public File getSource() {
                return ProgressDisplayer.coreModLocation;
            }
            
            public String getModId() {
                return "customloadingscreen";
            }
        };
        ProgressDisplayer.cfg = CustomLoadingScreen.CONFIG;
        boolean useMinecraft = isClient();
        if (useMinecraft) {
            String comment = "Whether or not to use minecraft's display to show the progress. This looks better, but there is a possibilty of not being ";
            comment += "compatible, so if you do have any strange crash reports or compatability issues, try setting this to false";
            useMinecraft = ProgressDisplayer.cfg.getBoolean("useMinecraft", "general", true, comment);
        }
        String comment = "Whether or not to show a window seperate to minecraft to show the loading time -this will automatically display above all windows, so you can see it even if you alt-tab to another window.";
        final boolean showFrame = ProgressDisplayer.cfg.getBoolean("showFrame", "general", false, comment);
        if (useMinecraft) {
            ProgressDisplayer.displayers.add(new MinecraftDisplayerWrapper());
        }
        for (final IDisplayer displayer : ProgressDisplayer.displayers) {
            displayer.open(ProgressDisplayer.cfg);
        }
        ProgressDisplayer.cfg.save();
    }
    
    public static void displayProgress(final String text, final double percent) {
        for (final IDisplayer displayer : ProgressDisplayer.displayers) {
            displayer.updateProgress(text, percent);
        }
    }
    
    public static void close() {
        for (final IDisplayer displayer : ProgressDisplayer.displayers) {
            displayer.close();
        }
        ProgressDisplayer.displayers.clear();
    }
    
    public static void minecraftDisplayFirstProgress() {
    }
    
    public static void minecraftDisplayAfterForge() {
    }
    
    public static void pause() {
        for (final IDisplayer displayer : ProgressDisplayer.displayers) {
            if (displayer != null) {
                displayer.pause();
            }
        }
    }
    
    public static void resume() {
        for (final IDisplayer displayer : ProgressDisplayer.displayers) {
            if (displayer != null) {
                displayer.resume();
            }
        }
    }
    
    public static void pushProgress() {
        for (final IDisplayer displayer : ProgressDisplayer.displayers) {
            if (displayer != null) {
                displayer.pushProgress();
            }
        }
    }
    
    public static void popProgress() {
        for (final IDisplayer displayer : ProgressDisplayer.displayers) {
            if (displayer != null) {
                displayer.popProgress();
            }
        }
    }
    
    public static void forgeHook_ProgressManager_Push(final String title, final int steps, final boolean timeEachStep) {
        pushProgress();
        ProgressDisplayer.stepsQueue.push(steps);
        ProgressDisplayer.stepsCurrent.push(0);
        displayProgress(title, 0.0);
    }
    
    public static void forgeHook_ProgressManager_Pop() {
        popProgress();
        ProgressDisplayer.stepsQueue.pop();
        ProgressDisplayer.stepsCurrent.pop();
    }
    
    public static void forgeHook_ProgressManager_ProgressBar_Step(final String message) {
        int current = ProgressDisplayer.stepsCurrent.pop() + 1;
        ProgressDisplayer.stepsCurrent.push(current);
        final double numSteps = ProgressDisplayer.stepsQueue.peek();
        if (current > numSteps) {
            CLSLog.warn("Current (" + current + ") was greater than num steps(" + numSteps + ")!");
            current = (int)numSteps;
        }
        displayProgress(message, current / numSteps);
    }
    
    static {
        ProgressDisplayer.displayers = new ArrayList<IDisplayer>();
        ProgressDisplayer.clientState = -1;
        ProgressDisplayer.stepsQueue = Queues.newArrayDeque();
        ProgressDisplayer.stepsCurrent = Queues.newArrayDeque();
    }
    
    @Deprecated
    public interface IDisplayer
    {
        void open(final Configuration p0);
        
        void updateProgress(final String p0, final double p1);
        
        void addFuture(final String p0, final double p1);
        
        void pushProgress();
        
        void popProgress();
        
        void close();
        
        void pause();
        
        void resume();
    }
}
