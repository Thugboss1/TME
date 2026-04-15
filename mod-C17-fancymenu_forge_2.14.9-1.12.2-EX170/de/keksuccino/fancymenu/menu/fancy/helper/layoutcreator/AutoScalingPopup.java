// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator;

import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.input.KeyboardData;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.math.MathUtils;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.function.Consumer;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMPopup;

public class AutoScalingPopup extends FMPopup
{
    private LayoutEditorScreen parent;
    private AdvancedButton cancelButton;
    private AdvancedButton doneButton;
    private AdvancedTextField widthTextField;
    private AdvancedTextField heightTextField;
    protected Consumer<Boolean> callback;
    
    public AutoScalingPopup(final LayoutEditorScreen parent, @Nullable final Consumer<Boolean> callback) {
        super(240);
        this.callback = null;
        this.callback = callback;
        this.parent = parent;
        this.addButton(this.cancelButton = new AdvancedButton(0, 0, 80, 20, Locals.localize("popup.yesno.cancel", new String[0]), true, press -> this.onCancelButtonPressed()));
        this.addButton(this.doneButton = new AdvancedButton(0, 0, 80, 20, Locals.localize("popup.done", new String[0]), true, press -> this.onDoneButtonPressed()));
        (this.widthTextField = new AdvancedTextField(Minecraft.func_71410_x().field_71466_p, 0, 0, 200, 20, true, CharacterFilter.getIntegerCharacterFiler())).func_146180_a("" + Minecraft.func_71410_x().field_71443_c);
        (this.heightTextField = new AdvancedTextField(Minecraft.func_71410_x().field_71466_p, 0, 0, 200, 20, true, CharacterFilter.getIntegerCharacterFiler())).func_146180_a("" + Minecraft.func_71410_x().field_71440_d);
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEnterPressed);
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEscapePressed);
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        final float partial = Minecraft.func_71410_x().func_184121_ak();
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final int screenCenterX = renderIn.field_146294_l / 2;
        final int screenCenterY = renderIn.field_146295_m / 2;
        this.func_73732_a(font, Locals.localize("fancymenu.helper.editor.properties.autoscale.basesize.popup.desc.line1", new String[0]), screenCenterX, screenCenterY - 90, -1);
        this.func_73732_a(font, Locals.localize("fancymenu.helper.editor.properties.autoscale.basesize.popup.desc.line2", new String[0]), screenCenterX, screenCenterY - 80, -1);
        this.func_73732_a(font, Locals.localize("fancymenu.helper.editor.properties.autoscale.basesize.popup.desc.line3", new String[0]), screenCenterX, screenCenterY - 70, -1);
        this.func_73732_a(font, Locals.localize("general.width", new String[0]), screenCenterX, screenCenterY - 50, -1);
        this.widthTextField.field_146209_f = screenCenterX - this.widthTextField.func_146200_o() / 2;
        this.widthTextField.field_146210_g = screenCenterY - 35;
        this.widthTextField.func_146194_f();
        this.func_73732_a(font, Locals.localize("general.height", new String[0]), screenCenterX, screenCenterY - 5, -1);
        this.heightTextField.field_146209_f = screenCenterX - this.heightTextField.func_146200_o() / 2;
        this.heightTextField.field_146210_g = screenCenterY + 10;
        this.heightTextField.func_146194_f();
        this.func_73732_a(font, Locals.localize("helper.creator.windowsize.currentwidth", new String[0]) + ": " + Minecraft.func_71410_x().field_71443_c, screenCenterX, screenCenterY + 45, -1);
        this.func_73732_a(font, Locals.localize("helper.creator.windowsize.currentheight", new String[0]) + ": " + Minecraft.func_71410_x().field_71440_d, screenCenterX, screenCenterY + 55, -1);
        this.doneButton.field_146128_h = screenCenterX - this.doneButton.field_146120_f - 5;
        this.doneButton.field_146129_i = screenCenterY + 80;
        this.cancelButton.field_146128_h = screenCenterX + 5;
        this.cancelButton.field_146129_i = screenCenterY + 80;
        this.renderButtons(mouseX, mouseY);
    }
    
    protected void onDoneButtonPressed() {
        try {
            if (MathUtils.isInteger(this.widthTextField.func_146179_b()) && MathUtils.isInteger(this.heightTextField.func_146179_b())) {
                final int w = Integer.parseInt(this.widthTextField.func_146179_b());
                final int h = Integer.parseInt(this.heightTextField.func_146179_b());
                if (w > 0 && h > 0) {
                    this.parent.history.saveSnapshot(this.parent.history.createSnapshot());
                    this.parent.autoScalingWidth = w;
                    this.parent.autoScalingHeight = h;
                    this.answerCallback(true);
                }
                else {
                    this.answerCallback(false);
                    LayoutEditorScreen.displayNotification(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.properties.autoscale.error", new String[0]), "%n%"));
                }
            }
            else {
                this.answerCallback(false);
                LayoutEditorScreen.displayNotification(StringUtils.splitLines(Locals.localize("fancymenu.helper.editor.properties.autoscale.error", new String[0]), "%n%"));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        this.setDisplayed(false);
    }
    
    protected void onCancelButtonPressed() {
        this.answerCallback(false);
        this.setDisplayed(false);
    }
    
    protected void answerCallback(final boolean b) {
        if (this.callback != null) {
            this.callback.accept(b);
        }
    }
    
    public void onEnterPressed(final KeyboardData d) {
        if (d.keycode == 28 && this.isDisplayed() && this.doneButton != null && this.doneButton.field_146125_m) {
            this.onDoneButtonPressed();
        }
    }
    
    public void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 1 && this.isDisplayed()) {
            this.onCancelButtonPressed();
        }
    }
}
