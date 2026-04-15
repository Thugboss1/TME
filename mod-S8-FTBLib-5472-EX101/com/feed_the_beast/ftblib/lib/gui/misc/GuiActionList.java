// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import java.util.Comparator;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import java.util.function.Consumer;
import com.feed_the_beast.ftblib.lib.data.Action;
import java.util.ArrayList;

public class GuiActionList extends GuiButtonListBase
{
    private final ArrayList<Action.Inst> actions;
    private final Consumer<ResourceLocation> callback;
    
    public GuiActionList(final String title, final Collection<Action.Inst> a, final Consumer<ResourceLocation> c) {
        this.setTitle(title);
        (this.actions = new ArrayList<Action.Inst>(a)).sort(null);
        this.callback = c;
    }
    
    @Override
    public void addButtons(final Panel panel) {
        for (final Action.Inst a : this.actions) {
            panel.add(new ActionButton(panel, a));
        }
    }
    
    private class ActionButton extends SimpleTextButton
    {
        private final Action.Inst action;
        
        private ActionButton(final Panel panel, final Action.Inst a) {
            super(panel, a.title.func_150254_d(), a.icon);
            this.action = a;
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            if (this.action.requiresConfirm) {
                final String key = "team_action." + this.action.id.func_110624_b() + "." + this.action.id.func_110623_a() + ".confirmation";
                GuiActionList.this.openYesNo(this.action.title.func_150254_d() + "?", I18n.func_188566_a(key) ? (TextFormatting.RED + I18n.func_135052_a(key, new Object[0])) : "", () -> GuiActionList.this.callback.accept(this.action.id));
            }
            else {
                GuiActionList.this.callback.accept(this.action.id);
            }
        }
        
        @Override
        public boolean renderTitleInCenter() {
            return false;
        }
        
        @Override
        public WidgetType getWidgetType() {
            return this.action.enabled ? WidgetType.mouseOver(this.isMouseOver()) : WidgetType.DISABLED;
        }
    }
}
