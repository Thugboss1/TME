// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import net.minecraft.client.gui.ScaledResolution;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import java.util.Collection;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.Map;
import java.util.List;

public class BCProfiler
{
    public static ProfilerInstance RENDER;
    public static ProfilerInstance TICK;
    public static boolean enableProfiler;
    public static List<String> renderDebug;
    public static List<String> tickDebug;
    private String thread;
    private Map<String, PNode> nodes;
    private Map<String, long[]> timings;
    private PNode rootNode;
    private String mode;
    private PNode activeNode;
    private int timingIndex;
    private int timingTicks;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new BCProfiler());
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent event) {
        if (!BCProfiler.enableProfiler || event.phase != TickEvent.Phase.END) {
            return;
        }
        BCProfiler.tickDebug.clear();
        BCProfiler.TICK.dumpDebug(BCProfiler.tickDebug);
        BCProfiler.TICK.update();
    }
    
    @SubscribeEvent
    public void renderWorldLast(final RenderWorldLastEvent event) {
        if (!BCProfiler.enableProfiler) {
            return;
        }
        BCProfiler.renderDebug.clear();
        BCProfiler.RENDER.dumpDebug(BCProfiler.renderDebug);
        BCProfiler.RENDER.update();
    }
    
    @SubscribeEvent
    public void render(final RenderGameOverlayEvent.Post event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (!BCProfiler.enableProfiler || event.getType() != RenderGameOverlayEvent.ElementType.ALL || mc.field_71474_y.field_74330_P) {
            return;
        }
        final ScaledResolution res = event.getResolution();
        GlStateManager.func_179094_E();
        GlStateManager.func_179139_a(1.0 / res.func_78325_e(), 1.0 / res.func_78325_e(), 1.0);
        GlStateManager.func_179152_a(2.0f, 2.0f, 1.0f);
        int y = 0;
        final List<String> debug = new ArrayList<String>();
        debug.add(String.format("BCore Profiler: %smin time%s, %smax time%s, %saverage time%s - (Over " + this.timingTicks / 20 + " seconds)", TextFormatting.GREEN, TextFormatting.RESET, TextFormatting.RED, TextFormatting.RESET, TextFormatting.YELLOW, TextFormatting.RESET));
        debug.add("");
        debug.addAll(BCProfiler.tickDebug);
        debug.addAll(BCProfiler.renderDebug);
        for (final String s : debug) {
            GuiHelper.drawColouredRect(0, y, mc.field_71466_p.func_78256_a(s) + 5, 10, -1879048192);
            mc.field_71466_p.func_78276_b(s, 2, y + 1, 16777215);
            y += 10;
        }
        GlStateManager.func_179121_F();
    }
    
    private BCProfiler() {
        this.nodes = new HashMap<String, PNode>();
        this.timings = new HashMap<String, long[]>();
        this.timingIndex = 0;
        this.timingTicks = 100;
    }
    
    private BCProfiler(final String thread, final String mode) {
        this.nodes = new HashMap<String, PNode>();
        this.timings = new HashMap<String, long[]>();
        this.timingIndex = 0;
        this.timingTicks = 100;
        this.thread = thread;
        this.rootNode = new PNode(thread, this, null);
        this.mode = mode;
        this.activeNode = this.rootNode;
    }
    
    private void dumpTimigs(final List<String> list) {
        this.rootNode.dumpTimings(list, "");
    }
    
    private void startNode(final String name) {
        final String nodeName = ((this.activeNode == null) ? "" : (this.activeNode.name + ".")) + name;
        final PNode node = this.nodes.computeIfAbsent(nodeName, s -> new PNode(s, this, this.activeNode));
        (this.activeNode = node).start();
    }
    
    private void stopNode() {
        if (this.activeNode != null) {
            this.activeNode.stop();
            this.activeNode = this.activeNode.parent;
        }
    }
    
    private void update() {
        ++this.timingIndex;
        if (this.timingIndex == this.timingTicks) {
            this.timingIndex = 0;
        }
        for (final long[] times : this.timings.values()) {
            times[this.timingIndex] = 0L;
        }
        this.rootNode.update();
    }
    
    private void addTime(final String node, final long time) {
        final long[] array;
        final long[] times = array = this.timings.computeIfAbsent(node, s -> new long[this.timingTicks]);
        final int timingIndex = this.timingIndex;
        array[timingIndex] += time;
    }
    
    static {
        BCProfiler.RENDER = new ProfilerInstance("Render");
        BCProfiler.TICK = new ProfilerInstance("Tick");
        BCProfiler.enableProfiler = false;
        BCProfiler.renderDebug = new ArrayList<String>();
        BCProfiler.tickDebug = new ArrayList<String>();
    }
    
    public static class ProfilerInstance
    {
        private final Map<Thread, BCProfiler> threadProfilers;
        private String mode;
        
        ProfilerInstance(final String mode) {
            this.threadProfilers = Collections.synchronizedMap(new HashMap<Thread, BCProfiler>());
            this.mode = mode;
        }
        
        public synchronized void start(final String name) {
            if (!BCProfiler.enableProfiler) {
                return;
            }
            final Thread t = Thread.currentThread();
            this.threadProfilers.computeIfAbsent(t, thread -> new BCProfiler(thread.getName(), this.mode, null)).startNode(name);
        }
        
        public synchronized void stop() {
            if (!BCProfiler.enableProfiler) {
                return;
            }
            final Thread t = Thread.currentThread();
            final BCProfiler p = this.threadProfilers.get(t);
            if (p != null) {
                p.stopNode();
            }
        }
        
        private void update() {
            synchronized (this.threadProfilers) {
                this.threadProfilers.entrySet().removeIf(e -> !e.getKey().isAlive());
                this.threadProfilers.forEach((t, p) -> p.update());
            }
        }
        
        private void dumpDebug(final List<String> list) {
            synchronized (this.threadProfilers) {
                for (final BCProfiler p : this.threadProfilers.values()) {
                    p.dumpTimigs(list);
                }
            }
        }
    }
    
    private static class PNode
    {
        private String name;
        private BCProfiler profiler;
        private PNode parent;
        private List<PNode> children;
        private long startTime;
        private boolean isDead;
        
        public PNode(final String name, final BCProfiler profiler, final PNode parent) {
            this.children = new ArrayList<PNode>();
            this.startTime = -1L;
            this.isDead = false;
            this.name = name;
            this.profiler = profiler;
            this.parent = parent;
            if (parent != null) {
                parent.children.add(this);
            }
        }
        
        private void start() {
            this.startTime = System.nanoTime();
        }
        
        private void stop() {
            this.profiler.addTime(this.name, System.nanoTime() - this.startTime);
        }
        
        private void update() {
            this.children.forEach(PNode::update);
            this.children.removeIf(PNode::checkDead);
        }
        
        private boolean checkDead() {
            if (this.isDead) {
                this.profiler.nodes.remove(this.name);
            }
            return this.isDead;
        }
        
        private void dumpTimings(final List<String> list, final String inset) {
            final long[] times = this.profiler.timings.get(this.name);
            if (times == null) {
                list.add(inset + this.name + ": " + this.profiler.mode);
            }
            else {
                long min = Long.MAX_VALUE;
                long max = 0L;
                long average = 0L;
                for (final long time : times) {
                    if (time < min && time > 0L) {
                        min = time;
                    }
                    if (time > max) {
                        max = time;
                    }
                    average += time;
                }
                if (min == Long.MAX_VALUE) {
                    min = 0L;
                }
                this.isDead = (average == 0L);
                average /= times.length;
                list.add(inset + this.name.replace(this.parent.name + ".", "") + String.format(": (%s, %s, %s)", new StringBuilder().append(TextFormatting.GREEN).append(min / 1000.0).append("us").append(TextFormatting.RESET).toString(), new StringBuilder().append(TextFormatting.RED).append(max / 1000.0).append("us").append(TextFormatting.RESET).toString(), new StringBuilder().append(TextFormatting.YELLOW).append(average / 1000.0).append("us").append(TextFormatting.RESET).toString()));
            }
            this.children.forEach(pNode -> pNode.dumpTimings(list, inset + "  "));
        }
        
        @Override
        public int hashCode() {
            return this.name.hashCode();
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof PNode && ((PNode)obj).name.equals(this.name);
        }
    }
}
