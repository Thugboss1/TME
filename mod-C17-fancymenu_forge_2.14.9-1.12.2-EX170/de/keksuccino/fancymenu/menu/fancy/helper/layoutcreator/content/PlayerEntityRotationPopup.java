// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.input.KeyboardData;
import de.keksuccino.konkrete.math.MathUtils;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.FontRenderer;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMPopup;

public class PlayerEntityRotationPopup extends FMPopup
{
    private LayoutEditorScreen handler;
    private LayoutPlayerEntity object;
    private AdvancedTextField bodyX;
    private AdvancedTextField bodyY;
    private AdvancedTextField headX;
    private AdvancedTextField headY;
    private AdvancedButton doneButton;
    private AdvancedButton applyButton;
    
    public PlayerEntityRotationPopup(final LayoutEditorScreen handler, final LayoutPlayerEntity object) {
        super(240);
        this.handler = handler;
        this.object = object;
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        (this.bodyX = new AdvancedTextField(font, 0, 0, 150, 20, true, CharacterFilter.getDoubleCharacterFiler())).func_146180_a("" + object.getObject().bodyRotationX);
        (this.bodyY = new AdvancedTextField(font, 0, 0, 150, 20, true, CharacterFilter.getDoubleCharacterFiler())).func_146180_a("" + object.getObject().bodyRotationY);
        (this.headX = new AdvancedTextField(font, 0, 0, 150, 20, true, CharacterFilter.getDoubleCharacterFiler())).func_146180_a("" + object.getObject().headRotationX);
        (this.headY = new AdvancedTextField(font, 0, 0, 150, 20, true, CharacterFilter.getDoubleCharacterFiler())).func_146180_a("" + object.getObject().headRotationY);
        this.colorizePopupButton(this.doneButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.done", new String[0]), true, call -> {
            this.updateValues();
            this.setDisplayed(false);
        }));
        this.addButton(this.doneButton);
        this.colorizePopupButton(this.applyButton = new AdvancedButton(0, 0, 100, 20, Locals.localize("popup.apply", new String[0]), true, call -> this.updateValues()));
        this.addButton(this.applyButton);
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEscapePressed);
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEnterPressed);
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final int midX = renderIn.field_146294_l / 2;
        final int midY = renderIn.field_146295_m / 2;
        this.func_73732_a(font, Locals.localize("helper.creator.items.playerentity.rotation.custom.bodyx", new String[0]), midX, midY - 83, Color.WHITE.getRGB());
        this.bodyX.field_146209_f = midX - this.bodyX.func_146200_o() / 2;
        this.bodyX.field_146210_g = midY - 70;
        this.bodyX.func_146194_f();
        this.func_73732_a(font, Locals.localize("helper.creator.items.playerentity.rotation.custom.bodyy", new String[0]), midX, midY - 43, Color.WHITE.getRGB());
        this.bodyY.field_146209_f = midX - this.bodyY.func_146200_o() / 2;
        this.bodyY.field_146210_g = midY - 30;
        this.bodyY.func_146194_f();
        this.func_73732_a(font, Locals.localize("helper.creator.items.playerentity.rotation.custom.headx", new String[0]), midX, midY - 3, Color.WHITE.getRGB());
        this.headX.field_146209_f = midX - this.headX.func_146200_o() / 2;
        this.headX.field_146210_g = midY + 10;
        this.headX.func_146194_f();
        this.func_73732_a(font, Locals.localize("helper.creator.items.playerentity.rotation.custom.heady", new String[0]), midX, midY + 37, Color.WHITE.getRGB());
        this.headY.field_146209_f = midX - this.headY.func_146200_o() / 2;
        this.headY.field_146210_g = midY + 50;
        this.headY.func_146194_f();
        this.doneButton.field_146128_h = midX - this.doneButton.field_146120_f - 5;
        this.doneButton.field_146129_i = midY + 80;
        this.applyButton.field_146128_h = midX + 5;
        this.applyButton.field_146129_i = midY + 80;
        this.renderButtons(mouseX, mouseY);
    }
    
    protected void updateValues() {
        this.handler.history.saveSnapshot(this.handler.history.createSnapshot());
        this.object.getObject().autoRotation = false;
        if (this.bodyX.func_146179_b() != null && MathUtils.isFloat(this.bodyX.func_146179_b())) {
            this.object.getObject().bodyRotationX = Float.parseFloat(this.bodyX.func_146179_b());
        }
        else {
            this.object.getObject().bodyRotationX = 0.0f;
        }
        if (this.bodyY.func_146179_b() != null && MathUtils.isFloat(this.bodyY.func_146179_b())) {
            this.object.getObject().bodyRotationY = Float.parseFloat(this.bodyY.func_146179_b());
        }
        else {
            this.object.getObject().bodyRotationY = 0.0f;
        }
        if (this.headX.func_146179_b() != null && MathUtils.isFloat(this.headX.func_146179_b())) {
            this.object.getObject().headRotationX = Float.parseFloat(this.headX.func_146179_b());
        }
        else {
            this.object.getObject().headRotationX = 0.0f;
        }
        if (this.headY.func_146179_b() != null && MathUtils.isFloat(this.headY.func_146179_b())) {
            this.object.getObject().headRotationY = Float.parseFloat(this.headY.func_146179_b());
        }
        else {
            this.object.getObject().headRotationY = 0.0f;
        }
    }
    
    protected void onEnterPressed(final KeyboardData d) {
        if (d.keycode == 28 && this.isDisplayed()) {
            this.updateValues();
            this.setDisplayed(false);
        }
    }
    
    protected void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 1 && this.isDisplayed()) {
            this.setDisplayed(false);
        }
    }
}
