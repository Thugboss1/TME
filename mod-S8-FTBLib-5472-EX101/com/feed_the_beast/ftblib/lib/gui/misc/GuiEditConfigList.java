// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.icon.MutableColor4I;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.gui.SimpleButton;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import net.minecraft.client.resources.I18n;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.gui.PanelScrollBar;
import com.feed_the_beast.ftblib.lib.gui.Button;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigList;
import com.feed_the_beast.ftblib.lib.config.ConfigValueInstance;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public class GuiEditConfigList extends GuiBase
{
    private final ConfigValueInstance originalConfigList;
    private final Runnable callback;
    private final ConfigList<ConfigValue> configList;
    private final String title;
    private final Panel configPanel;
    private final Button buttonAccept;
    private final Button buttonCancel;
    private final PanelScrollBar scroll;
    
    public GuiEditConfigList(final ConfigValueInstance c, final Runnable cb) {
        this.originalConfigList = c;
        this.callback = cb;
        this.configList = (ConfigList)this.originalConfigList.getValue().copy();
        final ITextComponent title0 = this.originalConfigList.getDisplayName().func_150259_f();
        title0.func_150256_b().func_150227_a(Boolean.valueOf(true));
        this.title = title0.func_150254_d();
        this.configPanel = new Panel(this) {
            @Override
            public void addWidgets() {
                for (int i = 0; i < GuiEditConfigList.this.configList.list.size(); ++i) {
                    this.add(new ButtonConfigValue(this, i, new ConfigValueInstance(Integer.toString(i), ConfigGroup.DEFAULT, GuiEditConfigList.this.configList.list.get(i))));
                }
                if (GuiEditConfigList.this.originalConfigList.getCanEdit()) {
                    this.add(new ButtonAddValue(this));
                }
            }
            
            @Override
            public void alignWidgets() {
                for (final Widget w : this.widgets) {
                    w.setWidth(this.width - 16);
                }
                GuiEditConfigList.this.scroll.setMaxValue(this.align(WidgetLayout.VERTICAL));
            }
        };
        this.scroll = new PanelScrollBar(this, this.configPanel);
        this.buttonAccept = new SimpleButton(this, I18n.func_135052_a("gui.accept", new Object[0]), GuiIcons.ACCEPT, (widget, button) -> {
            widget.getGui().closeGui();
            this.originalConfigList.getValue().setValueFromOtherValue(this.configList);
            this.callback.run();
            return;
        });
        this.buttonCancel = new SimpleButton(this, I18n.func_135052_a("gui.cancel", new Object[0]), GuiIcons.CANCEL, (widget, button) -> widget.getGui().closeGui());
    }
    
    @Override
    public boolean onInit() {
        for (final Widget widget : this.configPanel.widgets) {
            if (widget instanceof ButtonConfigValue) {
                ((ButtonConfigValue)widget).valueString = null;
            }
        }
        return this.setFullscreen();
    }
    
    @Override
    public void addWidgets() {
        this.add(this.buttonAccept);
        this.add(this.buttonCancel);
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
    }
    
    @Override
    public boolean onClosedByKey(final int key) {
        if (super.onClosedByKey(key)) {
            this.buttonCancel.onClicked(MouseButton.LEFT);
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
    
    public class ButtonConfigValue extends Button
    {
        public final int index;
        public final ConfigValueInstance inst;
        private String valueString;
        
        public ButtonConfigValue(final Panel panel, final int i, final ConfigValueInstance v) {
            super(panel);
            this.valueString = null;
            this.index = i;
            this.setHeight(12);
            this.inst = v;
        }
        
        public String getValueString() {
            if (this.valueString == null) {
                this.valueString = this.getGui().getTheme().trimStringToWidth(this.inst.getValue().getStringForGUI().func_150254_d(), this.width);
            }
            return this.valueString;
        }
        
        @Override
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            final boolean mouseOver = this.getMouseY() >= 20 && this.isMouseOver();
            final MutableColor4I textCol = this.inst.getValue().getColor().mutable();
            textCol.setAlpha(255);
            if (mouseOver) {
                textCol.addBrightness(60);
                Color4I.WHITE.withAlpha(33).draw(x, y, w, h);
                if (this.getMouseX() >= x + w - 19) {
                    Color4I.WHITE.withAlpha(33).draw(x + w - 19, y, 19, h);
                }
            }
            theme.drawString(this.getValueString(), x + 4, y + 2, textCol, 0);
            if (mouseOver) {
                theme.drawString("[-]", x + w - 16, y + 2, Color4I.WHITE, 0);
            }
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            if (this.getMouseX() >= this.getX() + this.width - 19) {
                if (GuiEditConfigList.this.originalConfigList.getCanEdit()) {
                    GuiEditConfigList.this.configList.list.remove(this.index);
                    this.parent.refreshWidgets();
                }
            }
            else {
                this.inst.getValue().onClicked(this.getGui(), this.inst, button, () -> {});
            }
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
            if (this.getMouseX() >= this.getX() + this.width - 19) {
                list.add(I18n.func_135052_a("selectServer.delete", new Object[0]));
            }
            else {
                this.inst.getValue().addInfo(this.inst, list);
            }
        }
    }
    
    public class ButtonAddValue extends Button
    {
        public ButtonAddValue(final Panel panel) {
            super(panel);
            this.setHeight(12);
            this.setTitle("+ " + I18n.func_135052_a("gui.add", new Object[0]));
        }
        
        @Override
        public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
            final boolean mouseOver = this.getMouseY() >= 20 && this.isMouseOver();
            if (mouseOver) {
                Color4I.WHITE.withAlpha(33).draw(x, y, w, h);
            }
            theme.drawString(this.getTitle(), x + 4, y + 2, theme.getContentColor(this.getWidgetType()), 2);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            GuiEditConfigList.this.configList.add(GuiEditConfigList.this.configList.type);
            this.parent.refreshWidgets();
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
        }
    }
}
