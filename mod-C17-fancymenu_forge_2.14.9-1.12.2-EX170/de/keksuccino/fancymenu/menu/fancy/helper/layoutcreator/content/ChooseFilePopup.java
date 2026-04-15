// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.content;

import java.io.File;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import de.keksuccino.konkrete.gui.screens.popup.Popup;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMFilePickerPopup;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.konkrete.localization.Locals;
import java.awt.Color;
import java.util.function.Consumer;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMTextInputPopup;

public class ChooseFilePopup extends FMTextInputPopup
{
    protected AdvancedButton chooseFileBtn;
    private String[] fileTypes;
    
    public ChooseFilePopup(final Consumer<String> callback, final String... fileTypes) {
        super(new Color(0, 0, 0, 0), Locals.localize("helper.creator.choosefile.enterorchoose", new String[0]), null, 0, callback);
        this.fileTypes = fileTypes;
    }
    
    protected void init(final Color color, final String title, final CharacterFilter filter, final Consumer<String> callback) {
        super.init(color, title, filter, (Consumer)callback);
        this.addButton(this.chooseFileBtn = new AdvancedButton(0, 0, 100, 20, Locals.localize("helper.creator.choosefile.choose", new String[0]), true, press -> PopupHandler.displayPopup((Popup)new FMFilePickerPopup(Minecraft.func_71410_x().field_71412_D.getAbsoluteFile().getAbsolutePath().replace("\\", "/"), Minecraft.func_71410_x().field_71412_D.getAbsoluteFile().getAbsolutePath().replace("\\", "/"), (Popup)this, true, call -> {
            if (call != null) {
                String path = call.getAbsolutePath().replace("\\", "/");
                final File home = Minecraft.func_71410_x().field_71412_D;
                if (path.startsWith(home.getAbsolutePath().replace("\\", "/"))) {
                    path = path.replace(home.getAbsolutePath().replace("\\", "/"), "");
                    if (path.startsWith("\\") || path.startsWith("/")) {
                        path = path.substring(1);
                    }
                }
                final String path2 = path.replace("\\", "/");
                this.setText(path2);
            }
        }, this.fileTypes))));
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        if (!this.isDisplayed()) {
            return;
        }
        GlStateManager.func_179147_l();
        GuiScreen.func_73734_a(0, 0, renderIn.field_146294_l, renderIn.field_146295_m, new Color(0, 0, 0, 240).getRGB());
        GlStateManager.func_179084_k();
        renderIn.func_73732_a(Minecraft.func_71410_x().field_71466_p, this.title, renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 40, Color.WHITE.getRGB());
        this.textField.field_146209_f = renderIn.field_146294_l / 2 - this.textField.func_146200_o() / 2;
        this.textField.field_146210_g = renderIn.field_146295_m / 2 - this.textField.field_146219_i / 2;
        this.textField.func_146194_f();
        this.doneButton.field_146128_h = renderIn.field_146294_l / 2 - this.doneButton.field_146120_f / 2;
        this.doneButton.field_146129_i = renderIn.field_146295_m / 2 + 100 - this.doneButton.field_146121_g - 5;
        this.chooseFileBtn.field_146128_h = renderIn.field_146294_l / 2 - this.doneButton.field_146120_f / 2;
        this.chooseFileBtn.field_146129_i = renderIn.field_146295_m / 2 + 50 - this.doneButton.field_146121_g - 5;
        this.renderButtons(mouseX, mouseY);
    }
}
