// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator;

import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.input.KeyboardData;
import java.util.ArrayList;
import java.util.Iterator;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.localization.Locals;
import java.util.function.Consumer;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.List;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMPopup;

public class EditSingleLayoutSavePopup extends FMPopup
{
    private List<String> text;
    private AdvancedButton saveAndDisableOthersButton;
    private AdvancedButton saveAndKeepOthersButton;
    private AdvancedButton overrideButton;
    private AdvancedButton cancelButton;
    private Consumer<Integer> callback;
    
    public EditSingleLayoutSavePopup(final Consumer<Integer> callback) {
        super(240);
        this.callback = callback;
        this.setNotificationText("§c§l" + Locals.localize("helper.creator.messages.sure", new String[0]), "", Locals.localize("helper.creator.savefile", new String[0]));
        this.addButton(this.overrideButton = new AdvancedButton(0, 0, 260, 20, Locals.localize("helper.creator.editlayout.single.override", new String[0]), true, press -> {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(1);
            }
        }));
        this.addButton(this.saveAndKeepOthersButton = new AdvancedButton(0, 0, 260, 20, Locals.localize("helper.creator.editlayout.single.asnew.keep", new String[0]), true, press -> {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(2);
            }
        }));
        this.addButton(this.saveAndDisableOthersButton = new AdvancedButton(0, 0, 260, 20, Locals.localize("helper.creator.editlayout.single.asnew.disable", new String[0]), true, press -> {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(3);
            }
        }));
        this.addButton(this.cancelButton = new AdvancedButton(0, 0, 80, 20, Locals.localize("helper.creator.savefile.cancel", new String[0]), true, press -> {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(4);
            }
        }));
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEscapePressed);
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        if (this.isDisplayed()) {
            int i = 0;
            for (final String s : this.text) {
                renderIn.func_73732_a(Minecraft.func_71410_x().field_71466_p, s, renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 50 + i, Color.WHITE.getRGB());
                i += 10;
            }
            this.overrideButton.field_146128_h = renderIn.field_146294_l / 2 - this.overrideButton.field_146120_f / 2;
            this.overrideButton.field_146129_i = renderIn.field_146295_m / 2;
            this.saveAndKeepOthersButton.field_146128_h = renderIn.field_146294_l / 2 - this.saveAndKeepOthersButton.field_146120_f / 2;
            this.saveAndKeepOthersButton.field_146129_i = renderIn.field_146295_m / 2 + 25;
            this.saveAndDisableOthersButton.field_146128_h = renderIn.field_146294_l / 2 - this.saveAndDisableOthersButton.field_146120_f / 2;
            this.saveAndDisableOthersButton.field_146129_i = renderIn.field_146295_m / 2 + 50;
            this.cancelButton.field_146128_h = renderIn.field_146294_l / 2 - this.cancelButton.field_146120_f / 2;
            this.cancelButton.field_146129_i = renderIn.field_146295_m / 2 + 75;
            this.renderButtons(mouseX, mouseY);
        }
    }
    
    private void setNotificationText(final String... text) {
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
    
    public void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 1 && this.isDisplayed()) {
            this.setDisplayed(false);
            if (this.callback != null) {
                this.callback.accept(3);
            }
        }
    }
}
