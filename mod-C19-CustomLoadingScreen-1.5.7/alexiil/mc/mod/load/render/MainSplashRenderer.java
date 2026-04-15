// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.render;

import alexiil.mc.mod.load.CLSLog;
import net.minecraft.client.Minecraft;
import org.lwjgl.LWJGLException;
import java.util.Iterator;
import net.minecraftforge.fml.common.ProgressManager;
import alexiil.mc.mod.load.progress.LongTermProgressTracker;
import alexiil.mc.mod.load.progress.SingleProgressBarTracker;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import net.minecraftforge.fml.client.SplashProgress;
import alexiil.mc.mod.load.CustomLoadingScreen;
import alexiil.mc.mod.load.ClsManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Lock;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;

public class MainSplashRenderer
{
    private static volatile boolean enableCustom;
    public static ResourceLocation fontLoc;
    public static volatile boolean pause;
    public static DummyTexture mojangLogoTex;
    private static FontRenderer fontRenderer;
    private static final Lock lock;
    private static final Semaphore mutex;
    private static long start;
    private static long diff;
    private static volatile boolean reachedConstruct;
    private static volatile boolean finishedLoading;
    private static final String SPLASH_ANIMATION_CLASS_NAME = "pl.asie.splashanimation.SplashAnimationRenderer";
    private static final boolean enableSplashAnimationCompat;
    private static final Field __SPLASH_ANIMATION_COMPAT__STAGE;
    private static final Method __SPLASH_ANIMATION_COMPAT__RUN;
    private static final Method __SPLASH_ANIMATION_COMPAT__FINISH;
    private static Thread mainThread;
    private static Thread monitorThread;
    private static volatile int blockedState;
    private static volatile boolean inDisplayUpdate;
    
    public static long getTotalTime() {
        return MainSplashRenderer.diff;
    }
    
    private static <T> T get(final Class<?> cls, final String name, final Class<T> type) {
        try {
            final Field fld = cls.getDeclaredField(name);
            fld.setAccessible(true);
            return type.cast(fld.get(null));
        }
        catch (final Throwable t) {
            throw new Error(t);
        }
    }
    
    private static int getSplashAnimationStage() {
        if (!MainSplashRenderer.enableSplashAnimationCompat) {
            return 3;
        }
        try {
            return MainSplashRenderer.__SPLASH_ANIMATION_COMPAT__STAGE.getInt(null);
        }
        catch (final IllegalArgumentException e) {
            return 3;
        }
        catch (final IllegalAccessException e2) {
            return 3;
        }
    }
    
    private static void invokeSplashAnimationRun() {
        if (MainSplashRenderer.enableSplashAnimationCompat) {
            try {
                MainSplashRenderer.__SPLASH_ANIMATION_COMPAT__RUN.invoke(null, new Object[0]);
            }
            catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {}
        }
    }
    
    private static void invokeSplashAnimationFinish() {
        if (MainSplashRenderer.enableSplashAnimationCompat) {
            try {
                MainSplashRenderer.__SPLASH_ANIMATION_COMPAT__FINISH.invoke(null, new Object[0]);
            }
            catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {}
        }
    }
    
    public static void onReachConstruct() {
        if (!MainSplashRenderer.reachedConstruct) {
            MainSplashRenderer.mainThread = Thread.currentThread();
            (MainSplashRenderer.monitorThread = new Thread("CLS Monitor") {
                @Override
                public void run() {
                    Thread t;
                    while ((t = MainSplashRenderer.mainThread) != null) {
                        final State state = t.getState();
                        if (state == State.BLOCKED && MainSplashRenderer.inDisplayUpdate) {
                            MainSplashRenderer.blockedState = (MainSplashRenderer.blockedState * 7000 + 30000000) / 10000;
                        }
                        else {
                            MainSplashRenderer.blockedState = MainSplashRenderer.blockedState * 9900 / 10000;
                        }
                        try {
                            Thread.sleep(5L);
                        }
                        catch (final InterruptedException ex) {}
                    }
                }
            }).setDaemon(true);
            MainSplashRenderer.monitorThread.start();
            try {
                MainSplashRenderer.enableCustom = ClsManager.load();
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
            MainSplashRenderer.reachedConstruct = true;
        }
    }
    
    public static void finish() {
        CustomLoadingScreen.finish();
        MainSplashRenderer.finishedLoading = true;
        MainSplashRenderer.lock.lock();
        MainSplashRenderer.mainThread = null;
        MainSplashRenderer.monitorThread = null;
    }
    
    public static void run() {
        MainSplashRenderer.fontRenderer = get(SplashProgress.class, "fontRenderer", FontRenderer.class);
        boolean transitionOutDone = false;
        MainSplashRenderer.start = System.currentTimeMillis();
        while (!transitionOutDone) {
            if (CustomLoadingScreen.darkMode) {
                GL11.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            }
            else {
                GL11.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
            }
            GL11.glClear(16384);
            final int w = Display.getWidth();
            final int h = Display.getHeight();
            GL11.glViewport(0, 0, w, h);
            GL11.glMatrixMode(5889);
            GL11.glLoadIdentity();
            GL11.glOrtho((double)(-w / 2), (double)(w / 2), (double)(h / 2), (double)(-h / 2), -1.0, 1.0);
            GL11.glMatrixMode(5888);
            GL11.glLoadIdentity();
            MainSplashRenderer.diff = System.currentTimeMillis() - MainSplashRenderer.start;
            if (MainSplashRenderer.diff < 2500L || !MainSplashRenderer.reachedConstruct) {
                renderMojangFrame();
            }
            else if (!MainSplashRenderer.finishedLoading) {
                final int splashAnimationStage = getSplashAnimationStage();
                if (splashAnimationStage >= 3) {
                    renderFrame();
                }
                else {
                    invokeSplashAnimationRun();
                }
            }
            else {
                transitionOutDone = renderTransitionFrame();
            }
            int fpsLimit = CustomLoadingScreen.fpsLimit;
            if (MainSplashRenderer.blockedState > 8000) {
                fpsLimit = 6;
            }
            else if (MainSplashRenderer.blockedState > 4000) {
                fpsLimit = 12;
            }
            else if (MainSplashRenderer.blockedState > 1000) {
                fpsLimit = 24;
            }
            MainSplashRenderer.mutex.acquireUninterruptibly();
            MainSplashRenderer.inDisplayUpdate = true;
            Display.update();
            MainSplashRenderer.mutex.release();
            GL11.glFlush();
            MainSplashRenderer.inDisplayUpdate = false;
            if (MainSplashRenderer.finishedLoading && !MainSplashRenderer.reachedConstruct) {
                break;
            }
            final boolean grabUngrab = MainSplashRenderer.pause;
            if (grabUngrab) {
                clearGL();
            }
            Display.sync(fpsLimit);
            if (!grabUngrab) {
                continue;
            }
            setGL();
        }
        LongTermProgressTracker.save(SingleProgressBarTracker.getProgressSections());
        if (MainSplashRenderer.enableCustom) {
            ClsManager.finish();
        }
        clearGL();
        invokeSplashAnimationFinish();
    }
    
    private static void renderMojangFrame() {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(3553);
        MainSplashRenderer.mojangLogoTex.bind();
        GL11.glBegin(7);
        MainSplashRenderer.mojangLogoTex.texCoord(0, 0.0f, 0.0f);
        GL11.glVertex2f(-256.0f, -256.0f);
        MainSplashRenderer.mojangLogoTex.texCoord(0, 0.0f, 1.0f);
        GL11.glVertex2f(-256.0f, 256.0f);
        MainSplashRenderer.mojangLogoTex.texCoord(0, 1.0f, 1.0f);
        GL11.glVertex2f(256.0f, 256.0f);
        MainSplashRenderer.mojangLogoTex.texCoord(0, 1.0f, 0.0f);
        GL11.glVertex2f(256.0f, -256.0f);
        GL11.glEnd();
        GL11.glDisable(3553);
    }
    
    private static void renderFrame() {
        if (MainSplashRenderer.enableCustom) {
            ClsManager.renderFrame();
        }
        else {
            String status;
            String subStatus;
            double progress;
            try (final SingleProgressBarTracker.LockUnlocker u = SingleProgressBarTracker.lockUpdate()) {
                status = SingleProgressBarTracker.getStatusText();
                subStatus = SingleProgressBarTracker.getSubStatus();
                progress = SingleProgressBarTracker.getProgress() / 1048576.0;
            }
            int y = 0;
            GL11.glColor3d(0.0, 0.0, 0.0);
            GL11.glPushMatrix();
            GL11.glScalef(2.0f, 2.0f, 1.0f);
            GL11.glEnable(3553);
            final int fontColour = CustomLoadingScreen.darkMode ? -1 : 0;
            String s = MainSplashRenderer.diff / 100L / 10.0 + "s";
            MainSplashRenderer.fontRenderer.func_78276_b(s, 0, -10, fontColour);
            s = status + " - " + subStatus;
            MainSplashRenderer.fontRenderer.func_78276_b(s, -MainSplashRenderer.fontRenderer.func_78256_a(s) / 2, -40, fontColour);
            String bar = getProgress(12, progress);
            MainSplashRenderer.fontRenderer.func_78276_b(bar, -MainSplashRenderer.fontRenderer.func_78256_a(bar) / 2, -30, fontColour);
            final Iterator<ProgressManager.ProgressBar> i = ProgressManager.barIterator();
            while (i.hasNext()) {
                final ProgressManager.ProgressBar b = i.next();
                final int startWidth = MainSplashRenderer.fontRenderer.func_78256_a(b.getTitle() + " ");
                MainSplashRenderer.fontRenderer.func_78276_b(b.getTitle() + " ", -startWidth, y, fontColour);
                MainSplashRenderer.fontRenderer.func_78276_b("- " + b.getMessage(), 0, y, fontColour);
                bar = getProgress(b);
                MainSplashRenderer.fontRenderer.func_78276_b(bar, -MainSplashRenderer.fontRenderer.func_78256_a(bar) / 2, y + 14, fontColour);
                y += 30;
            }
            final long max = Runtime.getRuntime().maxMemory();
            final long total = Runtime.getRuntime().totalMemory();
            final long free = Runtime.getRuntime().freeMemory();
            final long used = total - free;
            final String[] list = { String.format("Mem: % 2d%% %03d/%03dMB", used * 100L / max, bytesToMb(used), bytesToMb(max)), String.format("Allocated: % 2d%% %03dMB", total * 100L / max, bytesToMb(total)) };
            final int w = Display.getWidth();
            final int h = Display.getHeight();
            final int x = -w / 4;
            y = -h / 4;
            for (final String s2 : list) {
                MainSplashRenderer.fontRenderer.func_78276_b(s2, x, y, fontColour);
                y += 20;
            }
            GL11.glDisable(3553);
            GL11.glPopMatrix();
        }
    }
    
    private static long bytesToMb(final long bytes) {
        return bytes / 1024L / 1024L;
    }
    
    private static boolean renderTransitionFrame() {
        if (MainSplashRenderer.enableCustom) {
            return ClsManager.renderTransitionFrame();
        }
        renderFrame();
        return true;
    }
    
    private static String getProgress(final ProgressManager.ProgressBar bar) {
        return getProgress(8, bar.getStep() / (double)bar.getSteps());
    }
    
    private static String getProgress(final int gaps, final double perc) {
        String s = "[";
        final double val = gaps * perc;
        int count = (int)val;
        final boolean endBig = val % 1.0 > 0.5;
        for (int i = 0; i < count; ++i) {
            s += "=";
        }
        if (endBig & count < gaps) {
            ++count;
            s += ">";
        }
        for (int i = count; i < gaps; ++i) {
            s += "-";
        }
        return s + "]";
    }
    
    private static void setGL() {
        MainSplashRenderer.lock.lock();
        try {
            Display.getDrawable().makeCurrent();
        }
        catch (final LWJGLException e) {
            e.printStackTrace();
            throw new RuntimeException((Throwable)e);
        }
        GL11.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(2896);
        GL11.glDisable(2929);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
    }
    
    private static void clearGL() {
        final Minecraft mc = Minecraft.func_71410_x();
        mc.field_71443_c = Display.getWidth();
        mc.field_71440_d = Display.getHeight();
        mc.func_71370_a(mc.field_71443_c, mc.field_71440_d);
        GL11.glClearColor(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(2929);
        GL11.glDepthFunc(515);
        GL11.glEnable(3008);
        GL11.glAlphaFunc(516, 0.1f);
        try {
            Display.getDrawable().releaseContext();
        }
        catch (final LWJGLException e) {
            e.printStackTrace();
            throw new RuntimeException((Throwable)e);
        }
        finally {
            MainSplashRenderer.lock.unlock();
        }
    }
    
    static {
        MainSplashRenderer.enableCustom = false;
        MainSplashRenderer.pause = false;
        MainSplashRenderer.reachedConstruct = false;
        MainSplashRenderer.finishedLoading = false;
        MainSplashRenderer.mainThread = null;
        MainSplashRenderer.monitorThread = null;
        MainSplashRenderer.blockedState = 0;
        MainSplashRenderer.inDisplayUpdate = false;
        lock = get(SplashProgress.class, "lock", Lock.class);
        mutex = get(SplashProgress.class, "mutex", Semaphore.class);
        Field stage = null;
        Method run = null;
        Method finish = null;
        try {
            final Class<?> clazz = Class.forName("pl.asie.splashanimation.SplashAnimationRenderer");
            stage = clazz.getDeclaredField("stage");
            stage.setAccessible(true);
            run = clazz.getDeclaredMethod("run", (Class<?>[])new Class[0]);
            run.setAccessible(true);
            finish = clazz.getDeclaredMethod("finish", (Class<?>[])new Class[0]);
            finish.setAccessible(true);
        }
        catch (final ClassNotFoundException cnfe) {
            CLSLog.info("Not loading compat for SplashAnimation, as we didn't find 'pl.asie.splashanimation.SplashAnimationRenderer'");
        }
        catch (final ReflectiveOperationException roe) {
            CLSLog.warn("Not loading compat for SplashAnimation, as some other error prevented us from using it:", roe);
        }
        __SPLASH_ANIMATION_COMPAT__STAGE = stage;
        __SPLASH_ANIMATION_COMPAT__RUN = run;
        __SPLASH_ANIMATION_COMPAT__FINISH = finish;
        enableSplashAnimationCompat = (stage != null && run != null && finish != null);
    }
    
    public static class DummyTexture
    {
        public void bind() {
        }
        
        public void texCoord(final int i, final float f, final float f2) {
        }
    }
}
