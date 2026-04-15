// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.screens.popup;

import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.input.KeyboardData;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.CharacterFilter;
import java.awt.Color;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;
import java.util.function.Consumer;

public class TextInputPopup extends Popup
{
    protected Consumer<String> callback;
    protected String input;
    protected AdvancedTextField textField;
    protected AdvancedButton doneButton;
    protected Color color;
    protected int width;
    protected String title;
    
    public TextInputPopup(final Color color, final String title, final CharacterFilter filter, final int alpha) {
        super(alpha);
        this.input = null;
        this.width = 250;
        this.title = "";
        this.init(color, title, filter, null);
    }
    
    public TextInputPopup(final Color color, final String title, final CharacterFilter filter, final int backgroundAlpha, final Consumer<String> callback) {
        super(backgroundAlpha);
        this.input = null;
        this.width = 250;
        this.title = "";
        this.init(color, title, filter, callback);
    }
    
    protected void init(final Color color, final String title, final CharacterFilter filter, final Consumer<String> callback) {
        (this.textField = new AdvancedTextField(Minecraft.func_71410_x().field_71466_p, 0, 0, 200, 20, true, filter)).func_146205_d(true);
        this.textField.func_146195_b(false);
        this.textField.func_146203_f(1000);
        this.addButton(this.doneButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.done", new String[0]), true, press -> {
            this.input = this.textField.func_146179_b();
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(this.input);
            }
            return;
        }));
        if (title != null) {
            this.title = title;
        }
        this.color = color;
        this.callback = callback;
        KeyboardHandler.addKeyPressedListener(this::onEnterPressed);
        KeyboardHandler.addKeyPressedListener(this::onEscapePressed);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        if (this.isDisplayed()) {
            final int height = 100;
            GlStateManager.func_179147_l();
            Gui.func_73734_a(renderIn.field_146294_l / 2 - this.width / 2, renderIn.field_146295_m / 2 - height / 2, renderIn.field_146294_l / 2 + this.width / 2, renderIn.field_146295_m / 2 + height / 2, this.color.getRGB());
            GlStateManager.func_179084_k();
            renderIn.func_73732_a(Minecraft.func_71410_x().field_71466_p, this.title, renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - height / 2 + 10, Color.WHITE.getRGB());
            this.textField.field_146209_f = renderIn.field_146294_l / 2 - this.textField.field_146218_h / 2;
            this.textField.field_146210_g = renderIn.field_146295_m / 2 - this.textField.field_146219_i / 2;
            this.textField.func_146194_f();
            this.doneButton.field_146128_h = renderIn.field_146294_l / 2 - this.doneButton.field_146120_f / 2;
            this.doneButton.field_146129_i = renderIn.field_146295_m / 2 + height / 2 - this.doneButton.field_146121_g - 5;
            this.renderButtons(mouseX, mouseY);
        }
    }
    
    public void setText(final String text) {
        this.textField.func_146180_a("");
        this.textField.func_146191_b(text);
    }
    
    public String getInput() {
        return this.input;
    }
    
    public void onEnterPressed(final KeyboardData d) {
        if (d.keycode == 28 && this.isDisplayed()) {
            this.input = this.textField.func_146179_b().replace("\n", "").replace("\r", "");
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(this.input);
            }
        }
    }
    
    public void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 1 && this.isDisplayed()) {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(null);
            }
        }
    }
}
