// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.icon.MutableColor4I;
import com.feed_the_beast.ftblib.lib.io.Bits;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import net.minecraft.command.ICommandSender;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.gui.SimpleButton;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import java.util.Iterator;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.gui.PanelScrollBar;
import com.feed_the_beast.ftblib.lib.gui.Button;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import java.util.List;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.config.ConfigValueInstance;
import java.util.Comparator;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public class GuiEditConfig extends GuiBase
{
    public static final Color4I COLOR_BACKGROUND;
    public static final Comparator<ConfigValueInstance> COMPARATOR;
    public static Theme THEME;
    private final ConfigGroup group;
    private final ConfigGroup originalGroup;
    private final IConfigCallback callback;
    private final String title;
    private final List<Widget> configEntryButtons;
    private final Panel configPanel;
    private final Button buttonAccept;
    private final Button buttonCancel;
    private final Button buttonCollapseAll;
    private final Button buttonExpandAll;
    private final PanelScrollBar scroll;
    private int shouldClose;
    private int groupSize;
    
    public GuiEditConfig(final ConfigGroup g, final IConfigCallback c) {
        this.shouldClose = 0;
        this.groupSize = 0;
        this.group = g;
        this.originalGroup = this.group.copy();
        this.callback = c;
        final ITextComponent title0 = g.getDisplayName().func_150259_f();
        title0.func_150256_b().func_150227_a(Boolean.valueOf(true));
        this.title = title0.func_150254_d();
        this.configEntryButtons = new ArrayList<Widget>();
        this.configPanel = new Panel(this) {
            @Override
            public void addWidgets() {
                for (final Widget w : GuiEditConfig.this.configEntryButtons) {
                    if (!(w instanceof ButtonConfigEntry) || !((ButtonConfigEntry)w).group.collapsed) {
                        this.add(w);
                    }
                }
            }
            
            @Override
            public void alignWidgets() {
                for (final Widget w : this.widgets) {
                    w.setWidth(this.width - 16);
                }
                GuiEditConfig.this.scroll.setMaxValue(this.align(WidgetLayout.VERTICAL));
            }
        };
        final List<ConfigValueInstance> list = new ArrayList<ConfigValueInstance>();
        this.collectAllConfigValues(this.group, list);
        if (!list.isEmpty()) {
            list.sort(GuiEditConfig.COMPARATOR);
            ButtonConfigGroup group = null;
            for (final ConfigValueInstance instance : list) {
                if (group == null || !group.group.equals(instance.getGroup())) {
                    group = new ButtonConfigGroup(this.configPanel, instance.getGroup());
                    this.configEntryButtons.add(group);
                    ++this.groupSize;
                }
                this.configEntryButtons.add(new ButtonConfigEntry(this.configPanel, group, instance));
            }
            if (this.groupSize == 1) {
                this.configEntryButtons.remove(group);
            }
        }
        this.scroll = new PanelScrollBar(this, this.configPanel);
        this.buttonAccept = new SimpleButton(this, I18n.func_135052_a("gui.close", new Object[0]), GuiIcons.ACCEPT, (widget, button) -> {
            this.shouldClose = 1;
            widget.getGui().closeGui();
            return;
        });
        this.buttonCancel = new SimpleButton(this, I18n.func_135052_a("gui.cancel", new Object[0]), GuiIcons.CANCEL, (widget, button) -> {
            this.shouldClose = 2;
            widget.getGui().closeGui();
            return;
        });
        this.buttonExpandAll = new SimpleButton(this, I18n.func_135052_a("gui.expand_all", new Object[0]), GuiIcons.ADD, (widget, button) -> {
            this.configEntryButtons.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final Widget w = iterator2.next();
                if (w instanceof ButtonConfigGroup) {
                    ((ButtonConfigGroup)w).setCollapsed(false);
                }
            }
            this.scroll.setValue(0);
            widget.getGui().refreshWidgets();
            return;
        });
        this.buttonCollapseAll = new SimpleButton(this, I18n.func_135052_a("gui.collapse_all", new Object[0]), GuiIcons.REMOVE, (widget, button) -> {
            this.configEntryButtons.iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final Widget w2 = iterator3.next();
                if (w2 instanceof ButtonConfigGroup) {
                    ((ButtonConfigGroup)w2).setCollapsed(true);
                }
            }
            this.scroll.setValue(0);
            widget.getGui().refreshWidgets();
        });
    }
    
    private void collectAllConfigValues(final ConfigGroup group, final List<ConfigValueInstance> list) {
        for (final ConfigValueInstance instance : group.getValues()) {
            if (!instance.getHidden()) {
                list.add(instance);
            }
        }
        for (final ConfigGroup group2 : group.getGroups()) {
            this.collectAllConfigValues(group2, list);
        }
    }
    
    @Override
    public boolean onInit() {
        for (final Widget widget : this.configEntryButtons) {
            if (widget instanceof ButtonConfigEntry) {
                ((ButtonConfigEntry)widget).valueString = null;
            }
        }
        return this.setFullscreen();
    }
    
    @Override
    public void addWidgets() {
        this.add(this.buttonAccept);
        this.add(this.buttonCancel);
        if (this.groupSize > 1) {
            this.add(this.buttonExpandAll);
            this.add(this.buttonCollapseAll);
        }
        this.add(this.configPanel);
        this.add(this.scroll);
    }
    
    @Override
    public void alignWidgets() {
        this.configPanel.setPosAndSize(0, 20, this.width, this.height - 20);
        this.configPanel.alignWidgets();
        this.scroll.setPosAndSize(this.width - 16, 20, 16, this.height - 20);
        this.buttonAccept.setPos(this.width - 18, 2);
        this.buttonCancel.setPos(this.width - 38, 2);
        if (this.groupSize > 1) {
            this.buttonExpandAll.setPos(this.width - 58, 2);
            this.buttonCollapseAll.setPos(this.width - 78, 2);
        }
    }
    
    @Override
    public void onClosed() {
        super.onClosed();
        if (this.shouldClose != 1) {
            this.group.deserializeNBT(this.originalGroup.serializeNBT());
        }
        this.callback.onConfigSaved(this.group, (ICommandSender)Minecraft.func_71410_x().field_71439_g);
    }
    
    @Override
    public boolean onClosedByKey(final int key) {
        if (super.onClosedByKey(key)) {
            this.shouldClose = 1;
            this.closeGui();
        }
        return false;
    }
    
    @Override
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        GuiEditConfig.COLOR_BACKGROUND.draw(0, 0, w, 20);
        theme.drawString(this.getTitle(), 6, 6, 2);
    }
    
    @Override
    public String getTitle() {
        return this.title;
    }
    
    @Override
    public Theme getTheme() {
        return GuiEditConfig.THEME;
    }
    
    static {
        COLOR_BACKGROUND = Color4I.rgba(-1724697805);
        COMPARATOR = ((o1, o2) -> {
            int i = o1.getGroup().getPath().compareToIgnoreCase(o2.getGroup().getPath());
            if (i == 0) {
                i = Integer.compare(o1.getOrder(), o2.getOrder());
            }
            if (i == 0) {
                i = o1.getDisplayName().func_150260_c().compareToIgnoreCase(o2.getDisplayName().func_150260_c());
            }
            return i;
        });
        GuiEditConfig.THEME = new Theme() {
            @Override
            public void drawScrollBarBackground(final int x, final int y, final int w, final int h, final WidgetType type) {
                Color4I.BLACK.withAlpha(70).draw(x, y, w, h);
            }
            
            @Override
            public void drawScrollBar(final int x, final int y, final int w, final int h, final WidgetType type, final boolean vertical) {
                this.getContentColor(WidgetType.NORMAL).withAlpha(100).withBorder(Color4I.GRAY.withAlpha(100), false).draw(x, y, w, h);
            }
        };
    }
    
    public class ButtonConfigGroup extends Button
    {
        public final ConfigGroup group;
        public String title;
        public String info;
        public boolean collapsed;
        
        public ButtonConfigGroup(final Panel panel, ConfigGroup g) {
            super(panel);
            this.collapsed = false;
            this.setHeight(12);
            this.group = g;
            if (this.group.parent != null) {
                final List<ConfigGroup> groups = new ArrayList<ConfigGroup>();
                g = this.group;
                do {
                    groups.add(g);
                    g = g.parent;
                } while (g != null);
                groups.remove(groups.size() - 1);
                final StringBuilder builder = new StringBuilder();
                for (int i = groups.size() - 1; i >= 0; --i) {
                    builder.append(groups.get(i).getDisplayName().func_150254_d());
                    if (i != 0) {
                        builder.append(" > ");
                    }
                }
                this.title = builder.toString();
            }
            else {
                this.title = I18n.func_135052_a("stat.generalButton", new Object[0]);
            }
            final String infoKey = this.group.getPath() + ".info";
            this.info = (I18n.func_188566_a(infoKey) ? I18n.func_135052_a(infoKey, new Object[0]) : "");
            this.setCollapsed(this.collapsed);
        }
        
        public void setCollapsed(final boolean v) {
            this.collapsed = v;
            this.setTitle((this.collapsed ? (TextFormatting.RED + "[-] ") : (TextFormatting.GREEN + "[v] ")) + TextFormatting.RESET + this.title);
        }
        
        @Override
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            GuiEditConfig.COLOR_BACKGROUND.draw(x, y, w, h);
            theme.drawString(this.getTitle(), x + 2, y + 2);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            if (this.isMouseOver()) {
                Color4I.WHITE.withAlpha(33).draw(x, y, w, h);
            }
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
            if (!this.info.isEmpty()) {
                list.add(this.info);
            }
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            this.setCollapsed(!this.collapsed);
            this.getGui().refreshWidgets();
        }
    }
    
    private class ButtonConfigEntry extends Button
    {
        public final ButtonConfigGroup group;
        public final ConfigValueInstance inst;
        public String keyText;
        private String valueString;
        
        public ButtonConfigEntry(final Panel panel, final ButtonConfigGroup g, final ConfigValueInstance i) {
            super(panel);
            this.valueString = null;
            this.setHeight(12);
            this.group = g;
            this.inst = i;
            if (!this.inst.getCanEdit()) {
                final ITextComponent c = this.inst.getDisplayName().func_150259_f();
                c.func_150256_b().func_150238_a(TextFormatting.GRAY);
                this.keyText = c.func_150254_d();
            }
            else {
                this.keyText = this.inst.getDisplayName().func_150254_d();
            }
        }
        
        public String getValueString() {
            if (this.valueString == null) {
                this.valueString = this.inst.getValue().getStringForGUI().func_150254_d();
            }
            return this.valueString;
        }
        
        @Override
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            final boolean mouseOver = this.getMouseY() >= 20 && this.isMouseOver();
            if (mouseOver) {
                Color4I.WHITE.withAlpha(33).draw(x, y, w, h);
            }
            theme.drawString(this.keyText, x + 4, y + 2, Bits.setFlag(0, 2, mouseOver));
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            String s = this.getValueString();
            int slen = theme.getStringWidth(s);
            if (slen > 150) {
                s = theme.trimStringToWidth(s, 150) + "...";
                slen = 152;
            }
            final MutableColor4I textCol = this.inst.getValue().getColor().mutable();
            textCol.setAlpha(255);
            if (mouseOver) {
                textCol.addBrightness(60);
                if (this.getMouseX() > x + w - slen - 9) {
                    Color4I.WHITE.withAlpha(33).draw(x + w - slen - 8, y, slen + 8, h);
                }
            }
            theme.drawString(s, this.getGui().width - (slen + 20), y + 2, textCol, 0);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            if (this.getMouseY() >= 20) {
                GuiHelper.playClickSound();
                this.inst.getValue().onClicked(GuiEditConfig.this, this.inst, button, () -> this.valueString = null);
            }
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
            if (this.getMouseY() > 18) {
                list.add(TextFormatting.UNDERLINE + this.keyText);
                final ITextComponent infoText = this.inst.getInfo();
                if (!(infoText instanceof TextComponentTranslation) || I18n.func_188566_a(((TextComponentTranslation)infoText).func_150268_i())) {
                    for (final String s : infoText.func_150254_d().split("\\\n")) {
                        list.add(TextFormatting.GRAY.toString() + TextFormatting.ITALIC + s);
                    }
                }
                list.add("");
                this.inst.getValue().addInfo(this.inst, list);
            }
        }
    }
}
