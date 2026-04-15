// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import net.minecraft.client.gui.GuiScreen;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.gui.WidgetType;
import net.minecraft.command.ICommandSender;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.TextBox;
import com.feed_the_beast.ftblib.lib.gui.Button;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigValueInstance;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public class GuiEditConfigValue extends GuiBase
{
    private final ConfigValueInstance inst;
    private final ConfigValue value;
    private final IConfigValueEditCallback callback;
    private final Button buttonCancel;
    private final Button buttonAccept;
    private final TextBox textBox;
    
    public GuiEditConfigValue(final ConfigValueInstance val, final IConfigValueEditCallback c) {
        this.setSize(230, 54);
        this.inst = val;
        this.value = this.inst.getValue().copy();
        this.callback = c;
        final int bsize = this.width / 2 - 10;
        (this.buttonCancel = new SimpleTextButton(this, I18n.func_135052_a("gui.cancel", new Object[0]), Icon.EMPTY) {
            @Override
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                GuiEditConfigValue.this.callback.onCallback(GuiEditConfigValue.this.inst.getValue(), false);
            }
            
            @Override
            public boolean renderTitleInCenter() {
                return true;
            }
        }).setPosAndSize(8, this.height - 24, bsize, 16);
        (this.buttonAccept = new SimpleTextButton(this, I18n.func_135052_a("gui.accept", new Object[0]), Icon.EMPTY) {
            @Override
            public void onClicked(final MouseButton button) {
                GuiHelper.playClickSound();
                if (GuiEditConfigValue.this.value.setValueFromString((ICommandSender)Minecraft.func_71410_x().field_71439_g, GuiEditConfigValue.this.textBox.getText(), false)) {
                    GuiEditConfigValue.this.callback.onCallback(GuiEditConfigValue.this.value, true);
                }
                if (this.getGui().parent instanceof GuiBase) {
                    this.getGui().parent.closeContextMenu();
                }
            }
            
            @Override
            public WidgetType getWidgetType() {
                return (GuiEditConfigValue.this.inst.getCanEdit() && GuiEditConfigValue.this.textBox.isTextValid()) ? super.getWidgetType() : WidgetType.DISABLED;
            }
            
            @Override
            public boolean renderTitleInCenter() {
                return true;
            }
        }).setPosAndSize(this.width - bsize - 8, this.height - 24, bsize, 16);
        (this.textBox = new TextBox(this) {
            @Override
            public boolean allowInput() {
                return GuiEditConfigValue.this.inst.getCanEdit();
            }
            
            @Override
            public boolean isValid(final String txt) {
                return GuiEditConfigValue.this.value.setValueFromString((ICommandSender)Minecraft.func_71410_x().field_71439_g, txt, true);
            }
            
            @Override
            public void onTextChanged() {
                GuiEditConfigValue.this.textBox.textColor = GuiEditConfigValue.this.value.getColor();
            }
            
            @Override
            public void onEnterPressed() {
                if (GuiEditConfigValue.this.inst.getCanEdit()) {
                    GuiEditConfigValue.this.buttonAccept.onClicked(MouseButton.LEFT);
                }
            }
        }).setPosAndSize(8, 8, this.width - 16, 16);
        this.textBox.setText(this.value.getString());
        this.textBox.setCursorPosition(this.textBox.getText().length());
        this.textBox.setFocused(true);
    }
    
    public GuiEditConfigValue(final String name, final ConfigValue val, final IConfigValueEditCallback c) {
        this(new ConfigValueInstance(name, ConfigGroup.DEFAULT, val), c);
    }
    
    @Override
    public boolean onClosedByKey(final int key) {
        if (super.onClosedByKey(key)) {
            this.callback.onCallback(this.inst.getValue(), false);
            return false;
        }
        return false;
    }
    
    @Override
    public void addWidgets() {
        this.add(this.buttonCancel);
        this.add(this.buttonAccept);
        this.add(this.textBox);
    }
    
    @Override
    public boolean doesGuiPauseGame() {
        final GuiScreen screen = this.getPrevScreen();
        return screen != null && screen.func_73868_f();
    }
}
