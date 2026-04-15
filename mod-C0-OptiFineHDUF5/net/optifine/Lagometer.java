// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import org.lwjgl.opengl.GL11;

public class Lagometer
{
    private static bib mc;
    private static bid gameSettings;
    private static rl profiler;
    public static boolean active;
    public static TimerNano timerTick;
    public static TimerNano timerScheduledExecutables;
    public static TimerNano timerChunkUpload;
    public static TimerNano timerChunkUpdate;
    public static TimerNano timerVisibility;
    public static TimerNano timerTerrain;
    public static TimerNano timerServer;
    private static long[] timesFrame;
    private static long[] timesTick;
    private static long[] timesScheduledExecutables;
    private static long[] timesChunkUpload;
    private static long[] timesChunkUpdate;
    private static long[] timesVisibility;
    private static long[] timesTerrain;
    private static long[] timesServer;
    private static boolean[] gcs;
    private static int numRecordedFrameTimes;
    private static long prevFrameTimeNano;
    private static long renderTimeNano;
    private static long memTimeStartMs;
    private static long memStart;
    private static long memTimeLast;
    private static long memLast;
    private static long memTimeDiffMs;
    private static long memDiff;
    private static int memMbSec;
    
    public static boolean updateMemoryAllocation() {
        final long timeNowMs = System.currentTimeMillis();
        final long memNow = getMemoryUsed();
        boolean gc = false;
        if (memNow < Lagometer.memLast) {
            final double memDiffMb = Lagometer.memDiff / 1000000.0;
            final double timeDiffSec = Lagometer.memTimeDiffMs / 1000.0;
            final int mbSec = (int)(memDiffMb / timeDiffSec);
            if (mbSec > 0) {
                Lagometer.memMbSec = mbSec;
            }
            Lagometer.memTimeStartMs = timeNowMs;
            Lagometer.memStart = memNow;
            Lagometer.memTimeDiffMs = 0L;
            Lagometer.memDiff = 0L;
            gc = true;
        }
        else {
            Lagometer.memTimeDiffMs = timeNowMs - Lagometer.memTimeStartMs;
            Lagometer.memDiff = memNow - Lagometer.memStart;
        }
        Lagometer.memTimeLast = timeNowMs;
        Lagometer.memLast = memNow;
        return gc;
    }
    
    private static long getMemoryUsed() {
        final Runtime r = Runtime.getRuntime();
        return r.totalMemory() - r.freeMemory();
    }
    
    public static void updateLagometer() {
        if (Lagometer.mc == null) {
            Lagometer.mc = bib.z();
            Lagometer.gameSettings = Lagometer.mc.t;
            Lagometer.profiler = Lagometer.mc.B;
        }
        if (!Lagometer.gameSettings.ax || (!Lagometer.gameSettings.ofLagometer && !Lagometer.gameSettings.az)) {
            Lagometer.active = false;
            Lagometer.prevFrameTimeNano = -1L;
            return;
        }
        Lagometer.active = true;
        final long timeNowNano = System.nanoTime();
        if (Lagometer.prevFrameTimeNano == -1L) {
            Lagometer.prevFrameTimeNano = timeNowNano;
            return;
        }
        final int frameIndex = Lagometer.numRecordedFrameTimes & Lagometer.timesFrame.length - 1;
        ++Lagometer.numRecordedFrameTimes;
        final boolean gc = updateMemoryAllocation();
        Lagometer.timesFrame[frameIndex] = timeNowNano - Lagometer.prevFrameTimeNano - Lagometer.renderTimeNano;
        Lagometer.timesTick[frameIndex] = Lagometer.timerTick.timeNano;
        Lagometer.timesScheduledExecutables[frameIndex] = Lagometer.timerScheduledExecutables.timeNano;
        Lagometer.timesChunkUpload[frameIndex] = Lagometer.timerChunkUpload.timeNano;
        Lagometer.timesChunkUpdate[frameIndex] = Lagometer.timerChunkUpdate.timeNano;
        Lagometer.timesVisibility[frameIndex] = Lagometer.timerVisibility.timeNano;
        Lagometer.timesTerrain[frameIndex] = Lagometer.timerTerrain.timeNano;
        Lagometer.timesServer[frameIndex] = Lagometer.timerServer.timeNano;
        Lagometer.gcs[frameIndex] = gc;
        Lagometer.timerTick.reset();
        Lagometer.timerScheduledExecutables.reset();
        Lagometer.timerVisibility.reset();
        Lagometer.timerChunkUpdate.reset();
        Lagometer.timerChunkUpload.reset();
        Lagometer.timerTerrain.reset();
        Lagometer.timerServer.reset();
        Lagometer.prevFrameTimeNano = System.nanoTime();
    }
    
    public static void showLagometer(final bit scaledResolution) {
        if (Lagometer.gameSettings == null) {
            return;
        }
        if (!Lagometer.gameSettings.ofLagometer && !Lagometer.gameSettings.az) {
            return;
        }
        final long timeRenderStartNano = System.nanoTime();
        bus.m(256);
        bus.n(5889);
        bus.G();
        bus.h();
        bus.F();
        bus.a(0.0, (double)Lagometer.mc.d, (double)Lagometer.mc.e, 0.0, 1000.0, 3000.0);
        bus.n(5888);
        bus.G();
        bus.F();
        bus.c(0.0f, 0.0f, -2000.0f);
        GL11.glLineWidth(1.0f);
        bus.z();
        final bve tess = bve.a();
        final buk tessellator = tess.c();
        tessellator.a(1, cdy.f);
        for (int frameNum = 0; frameNum < Lagometer.timesFrame.length; ++frameNum) {
            int lum = (frameNum - Lagometer.numRecordedFrameTimes & Lagometer.timesFrame.length - 1) * 100 / Lagometer.timesFrame.length;
            lum += 155;
            float baseHeight = (float)Lagometer.mc.e;
            long heightFrame = 0L;
            if (Lagometer.gcs[frameNum]) {
                heightFrame = renderTime(frameNum, Lagometer.timesFrame[frameNum], lum, lum / 2, 0, baseHeight, tessellator);
            }
            else {
                heightFrame = renderTime(frameNum, Lagometer.timesFrame[frameNum], lum, lum, lum, baseHeight, tessellator);
                baseHeight -= renderTime(frameNum, Lagometer.timesServer[frameNum], lum / 2, lum / 2, lum / 2, baseHeight, tessellator);
                baseHeight -= renderTime(frameNum, Lagometer.timesTerrain[frameNum], 0, lum, 0, baseHeight, tessellator);
                baseHeight -= renderTime(frameNum, Lagometer.timesVisibility[frameNum], lum, lum, 0, baseHeight, tessellator);
                baseHeight -= renderTime(frameNum, Lagometer.timesChunkUpdate[frameNum], lum, 0, 0, baseHeight, tessellator);
                baseHeight -= renderTime(frameNum, Lagometer.timesChunkUpload[frameNum], lum, 0, lum, baseHeight, tessellator);
                baseHeight -= renderTime(frameNum, Lagometer.timesScheduledExecutables[frameNum], 0, 0, lum, baseHeight, tessellator);
                baseHeight -= renderTime(frameNum, Lagometer.timesTick[frameNum], 0, lum, lum, baseHeight, tessellator);
            }
        }
        renderTimeDivider(0, Lagometer.timesFrame.length, 33333333L, 196, 196, 196, (float)Lagometer.mc.e, tessellator);
        renderTimeDivider(0, Lagometer.timesFrame.length, 16666666L, 196, 196, 196, (float)Lagometer.mc.e, tessellator);
        tess.b();
        bus.y();
        final int y60 = Lagometer.mc.e - 80;
        final int y61 = Lagometer.mc.e - 160;
        Lagometer.mc.k.a("30", 2, y61 + 1, -8947849);
        Lagometer.mc.k.a("30", 1, y61, -3881788);
        Lagometer.mc.k.a("60", 2, y60 + 1, -8947849);
        Lagometer.mc.k.a("60", 1, y60, -3881788);
        bus.n(5889);
        bus.H();
        bus.n(5888);
        bus.H();
        bus.y();
        float lumMem = 1.0f - (float)((System.currentTimeMillis() - Lagometer.memTimeStartMs) / 1000.0);
        lumMem = Config.limit(lumMem, 0.0f, 1.0f);
        final int memColR = (int)(170.0f + lumMem * 85.0f);
        final int memColG = (int)(100.0f + lumMem * 55.0f);
        final int memColB = (int)(10.0f + lumMem * 10.0f);
        final int colMem = memColR << 16 | memColG << 8 | memColB;
        final int posX = 512 / scaledResolution.e() + 2;
        final int posY = Lagometer.mc.e / scaledResolution.e() - 8;
        final biq q = Lagometer.mc.q;
        biq.a(posX - 1, posY - 1, posX + 50, posY + 10, -1605349296);
        Lagometer.mc.k.a(" " + Lagometer.memMbSec + " MB/s", posX, posY, colMem);
        Lagometer.renderTimeNano = System.nanoTime() - timeRenderStartNano;
    }
    
    private static long renderTime(final int frameNum, final long time, final int r, final int g, final int b, final float baseHeight, final buk tessellator) {
        final long heightTime = time / 200000L;
        if (heightTime < 3L) {
            return 0L;
        }
        tessellator.b((double)(frameNum + 0.5f), (double)(baseHeight - heightTime + 0.5f), 0.0).b(r, g, b, 255).d();
        tessellator.b((double)(frameNum + 0.5f), (double)(baseHeight + 0.5f), 0.0).b(r, g, b, 255).d();
        return heightTime;
    }
    
    private static long renderTimeDivider(final int frameStart, final int frameEnd, final long time, final int r, final int g, final int b, final float baseHeight, final buk tessellator) {
        final long heightTime = time / 200000L;
        if (heightTime < 3L) {
            return 0L;
        }
        tessellator.b((double)(frameStart + 0.5f), (double)(baseHeight - heightTime + 0.5f), 0.0).b(r, g, b, 255).d();
        tessellator.b((double)(frameEnd + 0.5f), (double)(baseHeight - heightTime + 0.5f), 0.0).b(r, g, b, 255).d();
        return heightTime;
    }
    
    public static boolean isActive() {
        return Lagometer.active;
    }
    
    static {
        Lagometer.active = false;
        Lagometer.timerTick = new TimerNano();
        Lagometer.timerScheduledExecutables = new TimerNano();
        Lagometer.timerChunkUpload = new TimerNano();
        Lagometer.timerChunkUpdate = new TimerNano();
        Lagometer.timerVisibility = new TimerNano();
        Lagometer.timerTerrain = new TimerNano();
        Lagometer.timerServer = new TimerNano();
        Lagometer.timesFrame = new long[512];
        Lagometer.timesTick = new long[512];
        Lagometer.timesScheduledExecutables = new long[512];
        Lagometer.timesChunkUpload = new long[512];
        Lagometer.timesChunkUpdate = new long[512];
        Lagometer.timesVisibility = new long[512];
        Lagometer.timesTerrain = new long[512];
        Lagometer.timesServer = new long[512];
        Lagometer.gcs = new boolean[512];
        Lagometer.numRecordedFrameTimes = 0;
        Lagometer.prevFrameTimeNano = -1L;
        Lagometer.renderTimeNano = 0L;
        Lagometer.memTimeStartMs = System.currentTimeMillis();
        Lagometer.memStart = getMemoryUsed();
        Lagometer.memTimeLast = Lagometer.memTimeStartMs;
        Lagometer.memLast = Lagometer.memStart;
        Lagometer.memTimeDiffMs = 1L;
        Lagometer.memDiff = 0L;
        Lagometer.memMbSec = 0;
    }
    
    public static class TimerNano
    {
        public long timeStartNano;
        public long timeNano;
        
        public TimerNano() {
            this.timeStartNano = 0L;
            this.timeNano = 0L;
        }
        
        public void start() {
            if (!Lagometer.active) {
                return;
            }
            if (this.timeStartNano == 0L) {
                this.timeStartNano = System.nanoTime();
            }
        }
        
        public void end() {
            if (!Lagometer.active) {
                return;
            }
            if (this.timeStartNano != 0L) {
                this.timeNano += System.nanoTime() - this.timeStartNano;
                this.timeStartNano = 0L;
            }
        }
        
        private void reset() {
            this.timeNano = 0L;
            this.timeStartNano = 0L;
        }
    }
}
