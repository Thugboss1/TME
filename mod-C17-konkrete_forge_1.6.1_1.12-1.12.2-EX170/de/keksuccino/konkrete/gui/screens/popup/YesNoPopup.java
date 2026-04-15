// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.screens.popup;

import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.input.KeyboardData;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.function.Consumer;
import java.awt.Color;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.List;

public class YesNoPopup extends Popup
{
    private List<String> text;
    private AdvancedButton confirmButton;
    private AdvancedButton cancelButton;
    private int width;
    private Color color;
    private Consumer<Boolean> callback;
    
    public YesNoPopup(final int width, @Nullable final Color color, final int backgroundAlpha, @Nullable final Consumer<Boolean> callback, @Nonnull final String... text) {
        super(backgroundAlpha);
        this.color = new Color(76, 0, 128);
        this.setNotificationText(text);
        this.width = width;
        this.addButton(this.confirmButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.yesno.confirm", new String[0]), true, press -> {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(true);
            }
            return;
        }));
        this.addButton(this.cancelButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.yesno.cancel", new String[0]), true, press -> {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(false);
            }
            return;
        }));
        if (color != null) {
            this.color = color;
        }
        this.callback = callback;
        KeyboardHandler.addKeyPressedListener(this::onEnterPressed);
        KeyboardHandler.addKeyPressedListener(this::onEscapePressed);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        if (this.isDisplayed()) {
            int height = 50;
            for (int i = 0; i < this.text.size(); ++i) {
                height += 10;
            }
            GlStateManager.func_179147_l();
            Gui.func_73734_a(renderIn.field_146294_l / 2 - this.width / 2, renderIn.field_146295_m / 2 - height / 2, renderIn.field_146294_l / 2 + this.width / 2, renderIn.field_146295_m / 2 + height / 2, this.color.getRGB());
            GlStateManager.func_179084_k();
            int i = 0;
            for (final String s : this.text) {
                renderIn.func_73732_a(Minecraft.func_71410_x().field_71466_p, s, renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - height / 2 + 10 + i, Color.WHITE.getRGB());
                i += 10;
            }
            this.confirmButton.field_146128_h = renderIn.field_146294_l / 2 - this.confirmButton.field_146120_f - 20;
            this.confirmButton.field_146129_i = renderIn.field_146295_m / 2 + height / 2 - this.confirmButton.field_146121_g - 5;
            this.cancelButton.field_146128_h = renderIn.field_146294_l / 2 + 20;
            this.cancelButton.field_146129_i = renderIn.field_146295_m / 2 + height / 2 - this.cancelButton.field_146121_g - 5;
            this.renderButtons(mouseX, mouseY);
        }
    }
    
    public void setNotificationText(final String... text) {
        if (text != null) {
            final List<String> l = new ArrayList<String>();
            for (final String s : text) {
                if (s.contains("%n%")) {
                    for (final String s2 : s.split("%n%")) {
                        l.add(s2);
                    }
                }
                else {
                    l.add(s);
                }
            }
            this.text = l;
        }
    }
    
    public void onEnterPressed(final KeyboardData d) {
        if (d.keycode == 28 && this.isDisplayed()) {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(true);
            }
        }
    }
    
    public void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 1 && this.isDisplayed()) {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(false);
            }
        }
    }
}
