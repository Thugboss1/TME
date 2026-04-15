// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.ticker;

import java.io.IOException;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import de.keksuccino.konkrete.math.MathUtils;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.menu.button.ButtonScriptEngine;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.item.items.IActionExecutorItem;
import de.keksuccino.fancymenu.api.item.CustomizationItem;

public class TickerCustomizationItem extends CustomizationItem implements IActionExecutorItem
{
    public volatile List<ButtonScriptEngine.ActionContainer> actions;
    public volatile long tickDelayMs;
    public volatile boolean isAsync;
    public volatile TickMode tickMode;
    protected volatile boolean ready;
    protected volatile boolean ticked;
    protected volatile long lastTick;
    protected volatile TickerItemThreadController asyncThreadController;
    
    public TickerCustomizationItem(final CustomizationItemContainer parentContainer, final PropertiesSection item) {
        super(parentContainer, item);
        this.actions = new ArrayList<ButtonScriptEngine.ActionContainer>();
        this.tickDelayMs = 0L;
        this.isAsync = false;
        this.tickMode = TickMode.NORMAL;
        this.ready = false;
        this.ticked = false;
        this.lastTick = -1L;
        this.asyncThreadController = null;
        final Map<Integer, ButtonScriptEngine.ActionContainer> tempActions = new HashMap<Integer, ButtonScriptEngine.ActionContainer>();
        for (final Map.Entry<String, String> m : item.getEntries().entrySet()) {
            if (m.getKey().startsWith("tickeraction_")) {
                final String index = m.getKey().split("_", 3)[1];
                final String tickerAction = m.getKey().split("_", 3)[2];
                final String actionValue = m.getValue();
                if (!MathUtils.isInteger(index)) {
                    continue;
                }
                tempActions.put(Integer.parseInt(index), new ButtonScriptEngine.ActionContainer(tickerAction, actionValue));
            }
        }
        final List<Integer> indexes = new ArrayList<Integer>();
        indexes.addAll(tempActions.keySet());
        Collections.sort(indexes);
        this.actions.clear();
        for (final int i : indexes) {
            this.actions.add(tempActions.get(i));
        }
        final String tickDelayMsString = item.getEntryValue("tick_delay");
        if (tickDelayMsString != null && MathUtils.isLong(tickDelayMsString)) {
            this.tickDelayMs = Long.parseLong(tickDelayMsString);
        }
        final String isAsyncString = item.getEntryValue("is_async");
        if (isAsyncString != null && isAsyncString.equalsIgnoreCase("true")) {
            this.isAsync = true;
        }
        final String tickModeString = item.getEntryValue("tick_mode");
        if (tickModeString != null) {
            final TickMode t = TickMode.getByName(tickModeString);
            if (t != null) {
                this.tickMode = t;
            }
        }
    }
    
    public void tick() {
        if (this.ready && this.shouldRender()) {
            if (this.ticked && this.tickMode == TickMode.ON_MENU_LOAD) {
                return;
            }
            if (this.tickMode == TickMode.ONCE_PER_SESSION && TickerCustomizationItemContainer.cachedOncePerSessionItems.contains(this.actionId)) {
                return;
            }
            if (this.tickMode == TickMode.ONCE_PER_SESSION) {
                TickerCustomizationItemContainer.cachedOncePerSessionItems.add(this.actionId);
            }
            else {
                TickerCustomizationItemContainer.cachedOncePerSessionItems.remove(this.actionId);
            }
            final long now = System.currentTimeMillis();
            if (this.tickDelayMs <= 0L || this.lastTick + this.tickDelayMs <= now) {
                this.lastTick = now;
                this.ticked = true;
                for (final ButtonScriptEngine.ActionContainer a : this.actions) {
                    a.execute();
                }
            }
        }
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        this.ready = true;
        if (isEditorActive()) {
            GlStateManager.func_179147_l();
            func_73734_a(this.getPosX(menu), this.getPosY(menu), this.getPosX(menu) + this.getWidth(), this.getPosY(menu) + this.getHeight(), Color.ORANGE.getRGB());
            this.func_73732_a(Minecraft.func_71410_x().field_71466_p, "§l" + Locals.localize("fancymenu.customization.items.ticker", new String[0]), this.getPosX(menu) + this.getWidth() / 2, this.getPosY(menu) + this.getHeight() / 2 - Minecraft.func_71410_x().field_71466_p.field_78288_b / 2, -1);
        }
        else if (!this.isAsync) {
            this.tick();
        }
        if (this.isAsync && (this.asyncThreadController == null || !this.asyncThreadController.running) && !CustomizationItemBase.isEditorActive()) {
            this.asyncThreadController = new TickerItemThreadController();
            TickerCustomizationItemContainer.cachedThreadControllers.add(this.asyncThreadController);
            new Thread(() -> {
                while (this.asyncThreadController != null && this.asyncThreadController.running && this.isAsync) {
                    this.tick();
                    try {
                        Thread.sleep(50L);
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
                return;
            }).start();
        }
        if (!this.isAsync && this.asyncThreadController != null) {
            this.asyncThreadController.running = false;
        }
    }
    
    @Override
    public List<ButtonScriptEngine.ActionContainer> getActionList() {
        return this.actions;
    }
    
    public static class TickerItemThreadController
    {
        public volatile boolean running;
        
        public TickerItemThreadController() {
            this.running = true;
        }
    }
    
    public enum TickMode
    {
        NORMAL("normal"), 
        ONCE_PER_SESSION("once_per_session"), 
        ON_MENU_LOAD("on_menu_load");
        
        public final String name;
        
        private TickMode(final String name) {
            this.name = name;
        }
        
        public static TickMode getByName(final String name) {
            for (final TickMode t : values()) {
                if (t.name.equals(name)) {
                    return t;
                }
            }
            return null;
        }
    }
}
