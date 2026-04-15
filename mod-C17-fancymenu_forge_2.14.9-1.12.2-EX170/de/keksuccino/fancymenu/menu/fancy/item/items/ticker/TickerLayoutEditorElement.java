// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item.items.ticker;

import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionRegistry;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.actions.ManageActionsScreen;
import java.util.ArrayList;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.awt.Color;
import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.button.ButtonScriptEngine;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.api.item.CustomizationItem;
import de.keksuccino.fancymenu.api.item.CustomizationItemContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.api.item.LayoutEditorElement;

public class TickerLayoutEditorElement extends LayoutEditorElement
{
    public TickerLayoutEditorElement(final TickerCustomizationItemContainer parentContainer, final TickerCustomizationItem customizationItemInstance, final LayoutEditorScreen handler) {
        super(parentContainer, customizationItemInstance, true, handler, true);
    }
    
    @Override
    public void init() {
        this.supportsAdvancedPositioning = false;
        this.supportsAdvancedSizing = false;
        super.init();
        final TickerCustomizationItem i = (TickerCustomizationItem)this.object;
        final AdvancedButton manageActionsButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.editor.action.screens.manage_screen.manage", new String[0]), press -> {
            final List<ManageActionsScreen.ActionInstance> l = new ArrayList<ManageActionsScreen.ActionInstance>();
            for (final ButtonScriptEngine.ActionContainer c : i.actions) {
                final ButtonActionContainer bac = ButtonActionRegistry.getActionByName(c.action);
                if (bac != null) {
                    final ManageActionsScreen.ActionInstance i2 = new ManageActionsScreen.ActionInstance(bac, c.value);
                    l.add(i2);
                }
            }
            final ManageActionsScreen s = new ManageActionsScreen(this.handler, l, call -> {
                if (call != null) {
                    this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                    i.actions.clear();
                    call.iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final ManageActionsScreen.ActionInstance i3 = iterator2.next();
                        i.actions.add(new ButtonScriptEngine.ActionContainer(i3.action.getAction(), i3.value));
                    }
                }
                return;
            });
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
        });
        manageActionsButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.elements.ticker.manage_actions.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(manageActionsButton);
        this.rightclickMenu.addSeparator();
        final AdvancedButton tickDelayButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.customization.items.ticker.tick_delay", new String[0]), press -> {
            final FMTextInputPopup p = new FMTextInputPopup(new Color(0, 0, 0), Locals.localize("fancymenu.customization.items.ticker.tick_delay", new String[0]), CharacterFilter.getIntegerCharacterFiler(), 240, call -> {
                if (call != null) {
                    if (MathUtils.isLong(call)) {
                        final long delay = Long.parseLong(call);
                        if (i.tickDelayMs != delay) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.tickDelayMs = delay;
                    }
                    else if (call.replace(" ", "").equals("")) {
                        if (i.tickDelayMs != 0L) {
                            this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
                        }
                        i.tickDelayMs = 0L;
                    }
                }
                return;
            });
            p.setText("" + i.tickDelayMs);
            PopupHandler.displayPopup((Popup)p);
        });
        tickDelayButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.ticker.tick_delay.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(tickDelayButton);
        final AdvancedButton asyncButton = new AdvancedButton(0, 0, 0, 0, "", press -> {
            if (i.isAsync) {
                i.isAsync = false;
            }
            else {
                i.isAsync = true;
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (i.isAsync) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.ticker.async.on", new String[0]);
                }
                else {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.ticker.async.off", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        asyncButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.ticker.async.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(asyncButton);
        final AdvancedButton oneTickModeButton = new AdvancedButton(0, 0, 0, 0, "", press -> {
            if (i.tickMode == TickerCustomizationItem.TickMode.NORMAL) {
                i.tickMode = TickerCustomizationItem.TickMode.ONCE_PER_SESSION;
            }
            else if (i.tickMode == TickerCustomizationItem.TickMode.ONCE_PER_SESSION) {
                i.tickMode = TickerCustomizationItem.TickMode.ON_MENU_LOAD;
            }
            else if (i.tickMode == TickerCustomizationItem.TickMode.ON_MENU_LOAD) {
                i.tickMode = TickerCustomizationItem.TickMode.NORMAL;
            }
        }) {
            public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
                if (i.tickMode == TickerCustomizationItem.TickMode.NORMAL) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.ticker.tick_mode.normal", new String[0]);
                }
                else if (i.tickMode == TickerCustomizationItem.TickMode.ONCE_PER_SESSION) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.ticker.tick_mode.once_per_session", new String[0]);
                }
                else if (i.tickMode == TickerCustomizationItem.TickMode.ON_MENU_LOAD) {
                    this.field_146126_j = Locals.localize("fancymenu.customization.items.ticker.tick_mode.on_menu_load", new String[0]);
                }
                super.func_191745_a(mc, mouseX, mouseY, partialTicks);
            }
        };
        oneTickModeButton.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.customization.items.ticker.tick_mode.desc", new String[0]), "%n%"));
        this.rightclickMenu.addContent(oneTickModeButton);
    }
    
    @Override
    public SimplePropertiesSection serializeItem() {
        final TickerCustomizationItem i = (TickerCustomizationItem)this.object;
        final SimplePropertiesSection sec = new SimplePropertiesSection();
        sec.addEntry("is_async", "" + i.isAsync);
        sec.addEntry("tick_delay", "" + i.tickDelayMs);
        sec.addEntry("tick_mode", "" + i.tickMode.name);
        int index = 0;
        for (final ButtonScriptEngine.ActionContainer c : i.actions) {
            String v = c.value;
            if (v == null) {
                v = "";
            }
            sec.addEntry("tickeraction_" + index + "_" + c.action, v);
            ++index;
        }
        return sec;
    }
}
