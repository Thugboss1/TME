// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollbar;

import java.util.Collections;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.MouseInput;
import java.util.List;
import org.apache.logging.log4j.Logger;

public class ScrollBarHandler
{
    private static final Logger LOGGER;
    private static boolean initialized;
    private static final List<ScrollBar> scrollBars;
    
    protected static void init() {
        if (!ScrollBarHandler.initialized) {
            MouseInput.registerMouseListener((Consumer)ScrollBarHandler::onMouseScrollPre);
            MinecraftForge.EVENT_BUS.register((Object)new ScrollBarHandler());
            ScrollBarHandler.initialized = true;
        }
    }
    
    public static void handleScrollBar(final ScrollBar scrollBar) {
        init();
        if (scrollBar.active) {
            scrollBar.lastTick = System.currentTimeMillis();
            if (!ScrollBarHandler.scrollBars.contains(scrollBar)) {
                ScrollBarHandler.scrollBars.add(scrollBar);
            }
        }
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent e) {
        if (e.phase == TickEvent.Phase.END) {
            final List<ScrollBar> old = new ArrayList<ScrollBar>(ScrollBarHandler.scrollBars);
            for (final ScrollBar b : old) {
                final long now = System.currentTimeMillis();
                if (b.lastTick + 3000L < now) {
                    ScrollBarHandler.scrollBars.remove(b);
                }
            }
        }
    }
    
    public static void onMouseScrollPre(final MouseInput.MouseData e) {
        if (e.deltaZ != 0) {
            final List<ScrollBar> bars = new ArrayList<ScrollBar>(ScrollBarHandler.scrollBars);
            for (final ScrollBar b : bars) {
                b.handleWheelScrolling(e);
            }
        }
    }
    
    static {
        LOGGER = LogManager.getLogger();
        ScrollBarHandler.initialized = false;
        scrollBars = Collections.synchronizedList(new ArrayList<ScrollBar>());
    }
}
