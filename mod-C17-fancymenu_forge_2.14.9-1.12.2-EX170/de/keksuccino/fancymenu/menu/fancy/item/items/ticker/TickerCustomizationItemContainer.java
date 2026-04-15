// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.ticker;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.api.item.LayoutEditorElement;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerBase;
import java.util.Collection;
import de.keksuccino.fancymenu.menu.fancy.item.CustomizationItemBase;
import de.keksuccino.fancymenu.menu.fancy.menuhandler.MenuHandlerRegistry;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;

public class TickerCustomizationItemContainer extends CustomizationItemContainer
{
    private static final Logger LOGGER;
    public static volatile List<TickerCustomizationItem.TickerItemThreadController> cachedThreadControllers;
    public static volatile List<String> cachedOncePerSessionItems;
    
    public TickerCustomizationItemContainer() {
        super("fancymenu_customization_item_ticker");
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent e) {
        if (e.phase == TickEvent.Phase.END) {
            final List<TickerCustomizationItem.TickerItemThreadController> activeControllers = new ArrayList<TickerCustomizationItem.TickerItemThreadController>();
            if (Minecraft.func_71410_x().field_71462_r != null) {
                final MenuHandlerBase m = MenuHandlerRegistry.getHandlerFor(Minecraft.func_71410_x().field_71462_r);
                if (m != null) {
                    final List<CustomizationItemBase> items = new ArrayList<CustomizationItemBase>();
                    items.addAll(m.backgroundRenderItems);
                    items.addAll(m.frontRenderItems);
                    for (final CustomizationItemBase i : items) {
                        if (i instanceof TickerCustomizationItem && ((TickerCustomizationItem)i).asyncThreadController != null) {
                            activeControllers.add(((TickerCustomizationItem)i).asyncThreadController);
                        }
                    }
                }
            }
            final List<TickerCustomizationItem.TickerItemThreadController> keep = new ArrayList<TickerCustomizationItem.TickerItemThreadController>();
            for (final TickerCustomizationItem.TickerItemThreadController c : TickerCustomizationItemContainer.cachedThreadControllers) {
                if (!activeControllers.contains(c)) {
                    c.running = false;
                }
                else {
                    keep.add(c);
                }
            }
            TickerCustomizationItemContainer.cachedThreadControllers = keep;
        }
    }
    
    @SubscribeEvent
    public void onMenuReload(final MenuReloadedEvent e) {
        TickerCustomizationItemContainer.cachedOncePerSessionItems.clear();
        TickerCustomizationItemContainer.LOGGER.info("[FancyMenu] Successfully cleared cached once-per-session ticker elements.");
    }
    
    @Override
    public CustomizationItem constructDefaultItemInstance() {
        final TickerCustomizationItem i = new TickerCustomizationItem(this, new PropertiesSection("dummy"));
        i.width = 70;
        i.height = 70;
        return i;
    }
    
    @Override
    public CustomizationItem constructCustomizedItemInstance(final PropertiesSection serializedItem) {
        return new TickerCustomizationItem(this, serializedItem);
    }
    
    @Override
    public LayoutEditorElement constructEditorElementInstance(final CustomizationItem item, final LayoutEditorScreen handler) {
        return new TickerLayoutEditorElement(this, (TickerCustomizationItem)item, handler);
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.customization.items.ticker", new String[0]);
    }
    
    @Override
    public String[] getDescription() {
        return StringUtils.splitLines(Locals.localize("fancymenu.customization.items.ticker.desc", new String[0]), "%n%");
    }
    
    static {
        LOGGER = LogManager.getLogger();
        TickerCustomizationItemContainer.cachedThreadControllers = new ArrayList<TickerCustomizationItem.TickerItemThreadController>();
        TickerCustomizationItemContainer.cachedOncePerSessionItems = new ArrayList<String>();
    }
}
