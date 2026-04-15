// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator;

import net.minecraft.client.gui.GuiButton;
import de.keksuccino.konkrete.input.KeyboardData;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiBase;
import java.util.ArrayList;
import java.io.File;
import de.keksuccino.konkrete.file.FileUtils;
import de.keksuccino.fancymenu.FancyMenu;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.fancymenu.menu.fancy.guicreator.CustomGuiLoader;
import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.popup.FMPopup;

public class CreateCustomGuiPopup extends FMPopup
{
    private AdvancedButton cancelButton;
    private AdvancedButton doneButton;
    private AdvancedTextField identifierText;
    private AdvancedTextField titleText;
    private AdvancedButton allowEscButton;
    private AdvancedButton doNotAllowEscButton;
    private boolean allowEsc;
    
    public CreateCustomGuiPopup() {
        super(240);
        this.allowEsc = true;
        this.addButton(this.cancelButton = new AdvancedButton(0, 0, 80, 20, Locals.localize("popup.yesno.cancel", new String[0]), true, press -> this.setDisplayed(false)));
        this.addButton(this.doneButton = new AdvancedButton(0, 0, 80, 20, Locals.localize("helper.buttons.tools.creategui.create", new String[0]), true, press -> this.onDoneButtonPressed()));
        this.identifierText = new AdvancedTextField(Minecraft.func_71410_x().field_71466_p, 0, 0, 200, 20, true, (CharacterFilter)null);
        this.titleText = new AdvancedTextField(Minecraft.func_71410_x().field_71466_p, 0, 0, 200, 20, true, (CharacterFilter)null);
        this.addButton(this.allowEscButton = new AdvancedButton(0, 0, 120, 20, "§a" + Locals.localize("helper.buttons.tools.creategui.allowesc", new String[0]), true, press -> {
            press.field_146126_j = "§a" + Locals.localize("helper.buttons.tools.creategui.allowesc", new String[0]);
            this.doNotAllowEscButton.field_146126_j = Locals.localize("helper.buttons.tools.creategui.donotallowesc", new String[0]);
            this.allowEsc = true;
        }));
        this.addButton(this.doNotAllowEscButton = new AdvancedButton(0, 0, 120, 20, Locals.localize("helper.buttons.tools.creategui.donotallowesc", new String[0]), true, press -> {
            press.field_146126_j = "§a" + Locals.localize("helper.buttons.tools.creategui.donotallowesc", new String[0]);
            this.allowEscButton.field_146126_j = Locals.localize("helper.buttons.tools.creategui.allowesc", new String[0]);
            this.allowEsc = false;
        }));
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEnterPressed);
        KeyboardHandler.addKeyPressedListener((Consumer)this::onEscapePressed);
    }
    
    public void render(final int mouseX, final int mouseY, final GuiScreen renderIn) {
        super.render(mouseX, mouseY, renderIn);
        final String id = this.identifierText.func_146179_b();
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        renderIn.func_73732_a(font, "§l" + Locals.localize("helper.buttons.tools.creategui", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 110, Color.WHITE.getRGB());
        renderIn.func_73732_a(font, Locals.localize("helper.buttons.tools.creategui.menuidentifier", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 80, Color.WHITE.getRGB());
        this.identifierText.field_146209_f = renderIn.field_146294_l / 2 - this.identifierText.func_146200_o() / 2;
        this.identifierText.field_146210_g = renderIn.field_146295_m / 2 - 65;
        this.identifierText.func_146194_f();
        renderIn.func_73732_a(font, Locals.localize("helper.buttons.tools.creategui.menutitle", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 - 37, Color.WHITE.getRGB());
        this.titleText.field_146209_f = renderIn.field_146294_l / 2 - this.titleText.func_146200_o() / 2;
        this.titleText.field_146210_g = renderIn.field_146295_m / 2 - 22;
        this.titleText.func_146194_f();
        renderIn.func_73732_a(font, Locals.localize("helper.buttons.tools.creategui.allowescdesc", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 + 5, Color.WHITE.getRGB());
        this.allowEscButton.field_146128_h = renderIn.field_146294_l / 2 - this.allowEscButton.field_146120_f - 5;
        this.allowEscButton.field_146129_i = renderIn.field_146295_m / 2 + 20;
        this.doNotAllowEscButton.field_146128_h = renderIn.field_146294_l / 2 + 5;
        this.doNotAllowEscButton.field_146129_i = renderIn.field_146295_m / 2 + 20;
        this.cancelButton.field_146128_h = renderIn.field_146294_l / 2 - this.cancelButton.field_146120_f / 2;
        this.cancelButton.field_146129_i = renderIn.field_146295_m / 2 + 55;
        if (id != null && id.length() > 0 && !id.contains(" ")) {
            final List<String> l = CustomGuiLoader.getCustomGuis();
            if (!l.contains(id)) {
                this.doneButton.field_146128_h = renderIn.field_146294_l / 2 - this.doneButton.field_146120_f / 2;
                this.doneButton.field_146129_i = renderIn.field_146295_m / 2 + 80;
                this.doneButton.field_146125_m = true;
            }
            else {
                this.doneButton.field_146125_m = false;
                renderIn.func_73732_a(font, Locals.localize("helper.buttons.tools.creategui.identifieralreadyused", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 + 85, Color.WHITE.getRGB());
            }
        }
        else {
            this.doneButton.field_146125_m = false;
            renderIn.func_73732_a(font, Locals.localize("helper.buttons.tools.creategui.invalididentifier", new String[0]), renderIn.field_146294_l / 2, renderIn.field_146295_m / 2 + 85, Color.WHITE.getRGB());
        }
        this.renderButtons(mouseX, mouseY);
    }
    
    private void onDoneButtonPressed() {
        try {
            String name = "";
            if (this.identifierText.func_146179_b() != null) {
                name = FileUtils.generateAvailableFilename(FancyMenu.getCustomGuiPath().getPath(), this.identifierText.func_146179_b(), "txt");
                final File f = new File(FancyMenu.getCustomGuiPath().getPath() + "/" + name);
                if (!f.exists()) {
                    f.createNewFile();
                }
                final List<String> l = new ArrayList<String>();
                l.add("identifier = " + this.identifierText.func_146179_b());
                if (this.titleText.func_146179_b() != null) {
                    l.add("title = " + this.titleText.func_146179_b());
                }
                l.add("allowesc = " + this.allowEsc);
                FileUtils.writeTextToFile(f, false, (String[])l.toArray(new String[0]));
                this.setDisplayed(false);
                CustomGuiLoader.loadCustomGuis();
                final CustomGuiBase gui = CustomGuiLoader.getGui(this.identifierText.func_146179_b(), Minecraft.func_71410_x().field_71462_r, null);
                if (gui != null) {
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)gui);
                    Minecraft.func_71410_x().func_147108_a((GuiScreen)new LayoutEditorScreen(gui));
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void onEnterPressed(final KeyboardData d) {
        if (d.keycode == 28 && this.isDisplayed() && this.doneButton != null && this.doneButton.field_146125_m) {
            this.setDisplayed(false);
            this.onDoneButtonPressed();
        }
    }
    
    public void onEscapePressed(final KeyboardData d) {
        if (d.keycode == 1 && this.isDisplayed()) {
            this.setDisplayed(false);
        }
    }
}
