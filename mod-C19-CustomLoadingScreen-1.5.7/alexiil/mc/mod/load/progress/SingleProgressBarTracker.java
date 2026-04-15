// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.progress;

import java.util.concurrent.locks.ReentrantLock;
import alexiil.mc.mod.load.CustomLoadingScreen;
import java.util.Iterator;
import alexiil.mc.mod.load.render.MainSplashRenderer;
import alexiil.mc.mod.load.Translation;
import java.util.ArrayList;
import java.util.Arrays;
import alexiil.mc.mod.load.ModLoadingListener;
import java.util.List;
import java.util.concurrent.locks.Lock;
import net.minecraftforge.fml.common.ProgressManager;

public class SingleProgressBarTracker
{
    public static final int MAX_PROGRESS = 1048576;
    public static final double MAX_PROGRESS_D = 1048576.0;
    private static final int MOD_STAGE_RELOAD = 524288;
    private static final int MOD_STAGE_POST = 943718;
    private static final int MOD_STAGE_COMPLETE = 1048576;
    private static final int RELOAD_COUNT;
    private static int reloadIndex;
    private static ReloadPart reloadPart;
    private static boolean isInReload;
    private static boolean reachedPost;
    private static ProgressManager.ProgressBar lastReloadBar;
    private static String status;
    private static String subStatus;
    private static int progress;
    private static final boolean needsLock;
    public static final Lock updateLock;
    private static final LockUnlocker lockUnlocker;
    private static final LockUnlocker no_opUnlocker;
    private static boolean hasExpected;
    private static ProgressSectionInfo[] expected;
    private static final List<ProgressSectionInfo> progressSections;
    private static ProgressSectionInfo currentInfo;
    
    public static LockUnlocker lockUpdate() {
        if (SingleProgressBarTracker.needsLock) {
            SingleProgressBarTracker.updateLock.lock();
            update();
            return SingleProgressBarTracker.lockUnlocker;
        }
        update();
        return SingleProgressBarTracker.no_opUnlocker;
    }
    
    private static void update() {
        if (!SingleProgressBarTracker.hasExpected) {
            SingleProgressBarTracker.hasExpected = true;
            final LongTermProgressTracker tracker = LongTermProgressTracker.load();
            if (tracker != null && Arrays.equals(tracker.modIds, ModLoadingListener.modIds.toArray(new String[0]))) {
                SingleProgressBarTracker.expected = tracker.infos;
            }
        }
        SingleProgressBarTracker.status = ModLoadingListener.LoaderStage.CONSTRUCT.translate();
        SingleProgressBarTracker.subStatus = "Custom Loading Screen";
        SingleProgressBarTracker.progress = 0;
        final ModLoadingListener.ModStage stage = ModLoadingListener.stage;
        boolean hasFinishedModLoad = false;
        if (stage != null) {
            SingleProgressBarTracker.status = stage.getDisplayText();
            SingleProgressBarTracker.subStatus = stage.getSubDisplayText();
            if (stage.state == ModLoadingListener.LoaderStage.POST_INIT && stage.index == 0) {
                SingleProgressBarTracker.isInReload = false;
                SingleProgressBarTracker.reloadIndex = -1;
                SingleProgressBarTracker.reloadPart = null;
            }
            int parts = 1;
            int part = 0;
            int from;
            int to;
            if (!stage.state.isAfterReload1) {
                from = 0;
                to = 524288;
                parts = 4;
                part = stage.state.ordinal();
            }
            else {
                from = 943718;
                to = 1048576;
                parts = 2;
                part = ((stage.state == ModLoadingListener.LoaderStage.LOAD_COMPLETE) ? 1 : 0);
                SingleProgressBarTracker.reachedPost = true;
            }
            int diff = to - from;
            final int subDiff = diff / parts;
            if (diff < 0) {
                diff = 0;
            }
            SingleProgressBarTracker.progress = from + subDiff * part + stage.getSubProgress(subDiff);
            hasFinishedModLoad = (stage.getNext() == stage);
        }
        final Iterator<ProgressManager.ProgressBar> i = ProgressManager.barIterator();
        final List<String> titles = new ArrayList<String>();
        while (i.hasNext()) {
            final ProgressManager.ProgressBar b = i.next();
            final String title = b.getTitle();
            titles.add(title);
            final ReloadPart part2 = getReloadPart(titles);
            if (part2 != null) {
                SingleProgressBarTracker.isInReload = true;
                SingleProgressBarTracker.lastReloadBar = b;
                if (SingleProgressBarTracker.reloadPart == part2) {
                    continue;
                }
                SingleProgressBarTracker.reloadPart = part2;
                ++SingleProgressBarTracker.reloadIndex;
            }
        }
        if (SingleProgressBarTracker.isInReload) {
            final int from2 = 524288;
            final int to2 = 943718;
            final int diff = (to2 - from2) / SingleProgressBarTracker.RELOAD_COUNT;
            SingleProgressBarTracker.progress = from2 + diff * SingleProgressBarTracker.reloadIndex;
            SingleProgressBarTracker.progress += (SingleProgressBarTracker.lastReloadBar.getStep() + 1) * diff / (SingleProgressBarTracker.lastReloadBar.getSteps() + 1);
            SingleProgressBarTracker.subStatus = SingleProgressBarTracker.lastReloadBar.getMessage();
            if (SingleProgressBarTracker.subStatus.length() > 30) {
                SingleProgressBarTracker.subStatus = SingleProgressBarTracker.subStatus.substring(0, 27) + "...";
            }
            SingleProgressBarTracker.status = SingleProgressBarTracker.reloadPart.translatedTitle;
        }
        else if (hasFinishedModLoad) {
            SingleProgressBarTracker.progress = 1048576;
            SingleProgressBarTracker.status = Translation.translate("customloadingscreen.finishing");
        }
        final long now = MainSplashRenderer.getTotalTime();
        if (SingleProgressBarTracker.currentInfo != null) {
            if (SingleProgressBarTracker.reloadPart != SingleProgressBarTracker.currentInfo.reloadPart) {
                SingleProgressBarTracker.currentInfo.time = now - SingleProgressBarTracker.currentInfo.time;
                SingleProgressBarTracker.progressSections.add(SingleProgressBarTracker.currentInfo);
                SingleProgressBarTracker.currentInfo = null;
            }
            else if (!SingleProgressBarTracker.isInReload && stage != null && (stage.state != SingleProgressBarTracker.currentInfo.modState || ModLoadingListener.modIds.get(stage.index) != SingleProgressBarTracker.currentInfo.modId)) {
                SingleProgressBarTracker.currentInfo.time = now - SingleProgressBarTracker.currentInfo.time;
                SingleProgressBarTracker.progressSections.add(SingleProgressBarTracker.currentInfo);
                SingleProgressBarTracker.currentInfo = null;
            }
        }
        if (SingleProgressBarTracker.currentInfo == null) {
            if (SingleProgressBarTracker.reloadPart != null) {
                SingleProgressBarTracker.currentInfo = new ProgressSectionInfo(SingleProgressBarTracker.reloadPart, now);
            }
            else if (stage != null) {
                final String modId = ModLoadingListener.modIds.get(stage.index);
                SingleProgressBarTracker.currentInfo = new ProgressSectionInfo(stage.state, modId, now);
            }
        }
    }
    
    public static List<ProgressSectionInfo> getProgressSections() {
        if (SingleProgressBarTracker.currentInfo != null) {
            SingleProgressBarTracker.currentInfo.time = MainSplashRenderer.getTotalTime() - SingleProgressBarTracker.currentInfo.time;
            SingleProgressBarTracker.progressSections.add(SingleProgressBarTracker.currentInfo);
            SingleProgressBarTracker.currentInfo = null;
        }
        return SingleProgressBarTracker.progressSections;
    }
    
    private static ReloadPart getReloadPart(final List<String> titles) {
        for (final ReloadPart part : ReloadPart.values()) {
            if (part.matches(titles)) {
                return part;
            }
        }
        return null;
    }
    
    public static String getStatusText() {
        return SingleProgressBarTracker.status;
    }
    
    public static String getSubStatus() {
        return SingleProgressBarTracker.subStatus;
    }
    
    public static int getProgress() {
        return SingleProgressBarTracker.progress;
    }
    
    public static boolean isInReload() {
        return SingleProgressBarTracker.isInReload;
    }
    
    static {
        RELOAD_COUNT = ReloadPart.values().length;
        SingleProgressBarTracker.reloadIndex = -1;
        SingleProgressBarTracker.reloadPart = null;
        SingleProgressBarTracker.isInReload = false;
        SingleProgressBarTracker.reachedPost = false;
        SingleProgressBarTracker.lastReloadBar = null;
        needsLock = CustomLoadingScreen.useFrame;
        updateLock = new ReentrantLock(true);
        lockUnlocker = (() -> SingleProgressBarTracker.updateLock.unlock());
        no_opUnlocker = (() -> {});
        progressSections = new ArrayList<ProgressSectionInfo>();
    }
    
    public enum ReloadPart
    {
        MODEL_LOADER_BAKE("ModelLoader: baking", "modelloader.bake"), 
        MODEL_LOADER_BLOCKS("ModelLoader: blocks", "modelloader.blocks"), 
        MODEL_LOADER_ITEMS("ModelLoader: items", "modelloader.items"), 
        TEXTURE_LOADING("Texture stitching", "texture.load") {
            @Override
            public boolean matches(final List<String> titles) {
                for (final String s : titles) {
                    if ("Texture creation".equals(s)) {
                        return false;
                    }
                }
                return super.matches(titles);
            }
        }, 
        TEXTURE_STITCHING("Texture stitching", "texture.stitch") {
            @Override
            public boolean matches(final List<String> titles) {
                boolean foundCreation = false;
                for (final String s : titles) {
                    if ("Texture creation".equals(s)) {
                        foundCreation = true;
                        break;
                    }
                }
                return foundCreation && super.matches(titles);
            }
        };
        
        public final String barTitle;
        public final String translatedTitle;
        
        private ReloadPart(final String barTitle, final String translateKey) {
            this.barTitle = barTitle;
            this.translatedTitle = Translation.translate("customloadingscreen.mcstate." + translateKey);
        }
        
        public boolean matches(final List<String> titles) {
            return titles.get(titles.size() - 1).equals(this.barTitle);
        }
    }
    
    @FunctionalInterface
    public interface LockUnlocker extends AutoCloseable
    {
        void close();
    }
}
