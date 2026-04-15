// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.gui;

import net.minecraft.client.gui.FontRenderer;
import java.io.IOException;
import net.minecraft.util.text.TextFormatting;
import java.util.Iterator;
import java.util.ArrayList;
import org.lwjgl.input.Mouse;
import com.github.mrnerdy42.keywizard.util.KeyboardFactory;
import net.minecraft.client.resources.I18n;
import com.github.mrnerdy42.keywizard.util.KeybindUtils;
import com.github.mrnerdy42.keywizard.KeyWizardConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraft.client.settings.KeyBinding;
import com.github.mrnerdy42.keywizard.util.KeyboardLayout;
import net.minecraft.client.gui.GuiScreen;

public class GuiKeyWizard extends GuiScreen
{
    public KeyboardLayout layout;
    protected GuiKeyboard keyboard;
    private final GuiScreen parentScreen;
    private KeyboardLayout[] pages;
    private int pageNum;
    private int mouse;
    private int maxMouse;
    private KeyBinding selectedKeybind;
    private KeyModifier activeModifier;
    private String selectedCategory;
    private String searchText;
    private int guiWidth;
    private int guiStartX;
    private GuiCategorySelector categoryList;
    private GuiTextField searchBar;
    private GuiBindingList bindingList;
    private GuiButton buttonPage;
    private GuiButton buttonReset;
    private GuiButton buttonClear;
    private GuiButton buttonDone;
    private GuiButton buttonActiveModifier;
    private GuiButton buttonMouse;
    private GuiButton buttonMousePlus;
    private GuiButton buttonMouseMinus;
    
    public GuiKeyWizard(final Minecraft mcIn, final GuiScreen parentScreen) {
        this.layout = KeyWizardConfig.layout;
        this.pages = new KeyboardLayout[] { KeyWizardConfig.layout, KeyboardLayout.NUMPAD, KeyboardLayout.AUXILIARY };
        this.pageNum = 0;
        this.mouse = 0;
        this.maxMouse = KeyWizardConfig.maxMouseButtons - 1;
        this.activeModifier = KeyModifier.NONE;
        this.selectedCategory = "categories.all";
        this.searchText = "";
        this.field_146297_k = mcIn;
        this.parentScreen = parentScreen;
    }
    
    public void func_73866_w_() {
        int maxBindingLength = 0;
        for (final KeyBinding binding : KeybindUtils.ALL_BINDINGS) {
            if (binding.getDisplayName().length() > maxBindingLength) {
                maxBindingLength = binding.getDisplayName().length();
            }
        }
        final int bindingListWidth = maxBindingLength * 11;
        this.bindingList = new GuiBindingList(this, 10, this.field_146295_m - 30, bindingListWidth, this.field_146295_m - 40, this.field_146289_q.field_78288_b * 3 + 10);
        (this.searchBar = new GuiTextField(0, this.field_146289_q, 10, this.field_146295_m - 20, bindingListWidth, 14)).func_146195_b(true);
        this.searchBar.func_146205_d(false);
        this.guiStartX = bindingListWidth + 15;
        this.guiWidth = this.field_146294_l - this.guiStartX;
        final ArrayList<String> categories = KeybindUtils.getCategories();
        categories.add(0, "categories.conflicts");
        categories.add(0, "categories.unbound");
        categories.add(0, "categories.all");
        int maxCategoryLength = 0;
        for (final String s : categories) {
            if (I18n.func_135052_a(s, new Object[0]).length() > maxCategoryLength) {
                maxCategoryLength = s.length();
            }
        }
        this.categoryList = new GuiCategorySelector(this, this.guiStartX, 5, maxCategoryLength * 9, categories);
        this.selectedCategory = this.categoryList.getSelctedCategory();
        this.keyboard = KeyboardFactory.makeKeyboard(this.pages[this.pageNum], this, this.guiStartX, this.field_146295_m / 2 - 90, this.guiWidth - 5, this.field_146295_m);
        this.buttonPage = new GuiButton(0, this.field_146294_l - 110, 5, 100, 20, I18n.func_135052_a("gui.page", new Object[0]) + ": " + this.pages[this.pageNum].getDisplayName());
        this.buttonReset = new GuiButton(0, this.guiStartX, this.field_146295_m - 40, 75, 20, I18n.func_135052_a("gui.resetBinding", new Object[0]));
        this.buttonClear = new GuiButton(0, this.guiStartX + 76, this.field_146295_m - 40, 75, 20, I18n.func_135052_a("gui.clearBinding", new Object[0]));
        this.buttonDone = new GuiButton(0, this.field_146294_l - 90, this.field_146295_m - 40, 87, 20, I18n.func_135052_a("gui.done", new Object[0]));
        this.buttonActiveModifier = new GuiButton(1, this.guiStartX, this.field_146295_m - 63, 150, 20, I18n.func_135052_a("gui.activeModifier", new Object[0]) + ": " + this.activeModifier.toString());
        this.buttonMouse = new GuiButton(0, this.guiStartX + 25, this.field_146295_m - 85, 100, 20, I18n.func_135052_a("gui.mouse", new Object[0]) + ": " + Mouse.getButtonName(this.mouse));
        this.buttonMousePlus = new GuiButton(0, this.guiStartX + 126, this.field_146295_m - 85, 25, 20, "+");
        this.buttonMouseMinus = new GuiButton(0, this.guiStartX, this.field_146295_m - 85, 25, 20, "-");
        this.setSelectedKeybind(this.bindingList.getSelectedKeybind());
        this.field_146292_n.add(this.buttonPage);
        this.field_146292_n.add(this.buttonReset);
        this.field_146292_n.add(this.buttonClear);
        this.field_146292_n.add(this.buttonDone);
        this.field_146292_n.add(this.buttonActiveModifier);
        this.field_146292_n.add(this.buttonMouse);
        this.field_146292_n.add(this.buttonMousePlus);
        this.field_146292_n.add(this.buttonMouseMinus);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.bindingList.drawScreen(mouseX, mouseY, partialTicks);
        this.searchBar.func_146194_f();
        this.keyboard.draw(this.field_146297_k, mouseX, mouseY, partialTicks);
        this.categoryList.drawList(this.field_146297_k, mouseX, mouseY, partialTicks);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.searchBar.func_146178_a();
        if (this.buttonReset != null) {
            this.buttonReset.field_146124_l = !this.selectedKeybind.isSetToDefaultValue();
        }
        if (this.buttonClear != null) {
            this.buttonClear.field_146124_l = (this.selectedKeybind.func_151463_i() != 0);
        }
        if (this.categoryList != null) {
            this.selectedCategory = this.categoryList.getSelctedCategory();
        }
        if (!this.searchBar.func_146179_b().equals(this.searchText)) {
            this.searchText = this.searchBar.func_146179_b();
        }
        if (this.activeModifier != null) {
            final String string = this.activeModifier.toString();
            switch (string) {
                case "CONTROL": {
                    this.keyboard.disableKey(29);
                    this.keyboard.disableKey(157);
                    this.keyboard.enableKey(56);
                    this.keyboard.enableKey(184);
                    this.keyboard.enableKey(42);
                    this.keyboard.enableKey(54);
                    break;
                }
                case "ALT": {
                    this.keyboard.disableKey(56);
                    this.keyboard.disableKey(184);
                    this.keyboard.enableKey(29);
                    this.keyboard.enableKey(157);
                    this.keyboard.enableKey(42);
                    this.keyboard.enableKey(54);
                    break;
                }
                case "SHIFT": {
                    this.keyboard.disableKey(42);
                    this.keyboard.disableKey(54);
                    this.keyboard.enableKey(29);
                    this.keyboard.enableKey(157);
                    this.keyboard.enableKey(56);
                    this.keyboard.enableKey(184);
                    break;
                }
                case "NONE": {
                    this.keyboard.enableKey(29);
                    this.keyboard.enableKey(157);
                    this.keyboard.enableKey(56);
                    this.keyboard.enableKey(184);
                    this.keyboard.enableKey(42);
                    this.keyboard.enableKey(54);
                    break;
                }
            }
        }
        switch (KeybindUtils.getNumBindings(-100 + this.mouse, this.activeModifier)) {
            case 0: {
                this.buttonMouse.field_146126_j = I18n.func_135052_a("gui.mouse", new Object[0]) + ": " + Mouse.getButtonName(this.mouse);
                break;
            }
            case 1: {
                this.buttonMouse.field_146126_j = I18n.func_135052_a("gui.mouse", new Object[0]) + ": " + TextFormatting.GREEN + Mouse.getButtonName(this.mouse);
                break;
            }
            default: {
                this.buttonMouse.field_146126_j = I18n.func_135052_a("gui.mouse", new Object[0]) + ": " + TextFormatting.RED + Mouse.getButtonName(this.mouse);
                break;
            }
        }
        this.buttonPage.field_146126_j = I18n.func_135052_a("gui.page", new Object[0]) + ": " + this.pages[this.pageNum].getDisplayName();
        this.bindingList.updateList();
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (!this.categoryList.getExtended()) {
            if (button == this.buttonReset) {
                this.selectedKeybind.setToDefault();
                KeyBinding.func_74508_b();
                this.buttonReset.field_146124_l = !this.selectedKeybind.isSetToDefaultValue();
                return;
            }
            if (button == this.buttonClear) {
                this.selectedKeybind.setKeyModifierAndCode(KeyModifier.NONE, 0);
                KeyBinding.func_74508_b();
                this.buttonClear.field_146124_l = (this.selectedKeybind.func_151463_i() != 0);
            }
            if (button == this.buttonDone) {
                if (this.parentScreen != null) {
                    this.field_146297_k.func_147108_a(this.parentScreen);
                }
                else {
                    this.field_146297_k.func_147108_a((GuiScreen)null);
                }
            }
            if (button == this.buttonActiveModifier) {
                this.changeActiveModifier();
            }
            if (button == this.buttonPage) {
                ++this.pageNum;
                if (this.pageNum > this.pages.length - 1) {
                    this.pageNum = 0;
                }
                this.keyboard = KeyboardFactory.makeKeyboard(this.pages[this.pageNum], this, this.guiStartX, this.field_146295_m / 2 - 90, this.guiWidth - 5, this.field_146295_m);
            }
            if (button == this.buttonMouse) {
                this.selectedKeybind.setKeyModifierAndCode(this.activeModifier, -100 + this.mouse);
                this.field_146297_k.field_71474_y.func_151440_a(this.selectedKeybind, -100 + this.mouse);
                KeyBinding.func_74508_b();
            }
            if (button == this.buttonMousePlus) {
                if (this.mouse >= this.maxMouse) {
                    this.mouse = 0;
                }
                else {
                    ++this.mouse;
                }
            }
            if (button == this.buttonMouseMinus) {
                if (this.mouse <= 0) {
                    this.mouse = this.maxMouse;
                }
                else {
                    --this.mouse;
                }
            }
            this.buttonReset.field_146124_l = !this.selectedKeybind.isSetToDefaultValue();
        }
    }
    
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        super.func_73864_a(x, y, button);
        this.searchBar.func_146192_a(x, y, button);
        this.categoryList.mouseClicked(this.field_146297_k, x, y, button);
        this.keyboard.mouseClicked(this.field_146297_k, x, y, button);
    }
    
    protected void func_73869_a(final char c, final int keyCode) throws IOException {
        super.func_73869_a(c, keyCode);
        this.searchBar.func_146201_a(c, keyCode);
    }
    
    private void changeActiveModifier() {
        if (this.activeModifier == KeyModifier.NONE) {
            this.activeModifier = KeyModifier.ALT;
        }
        else if (this.activeModifier == KeyModifier.ALT) {
            this.activeModifier = KeyModifier.CONTROL;
        }
        else if (this.activeModifier == KeyModifier.CONTROL) {
            this.activeModifier = KeyModifier.SHIFT;
        }
        else {
            this.activeModifier = KeyModifier.NONE;
        }
        this.buttonActiveModifier.field_146126_j = I18n.func_135052_a("gui.activeModifier", new Object[0]) + ": " + this.activeModifier.toString();
    }
    
    public Minecraft getClient() {
        return this.field_146297_k;
    }
    
    public FontRenderer getFontRenderer() {
        return this.field_146289_q;
    }
    
    public String getSearchText() {
        return this.searchText;
    }
    
    public void setSearchText(final String s) {
        this.searchText = s;
        this.searchBar.func_146180_a(s);
    }
    
    public String getSelectedCategory() {
        return this.selectedCategory;
    }
    
    public KeyModifier getActiveModifier() {
        return this.activeModifier;
    }
    
    public KeyBinding getSelectedKeybind() {
        return this.selectedKeybind;
    }
    
    protected void setSelectedKeybind(final KeyBinding binding) {
        this.selectedKeybind = binding;
    }
    
    public boolean getCategoryListExtended() {
        return this.categoryList.getExtended();
    }
}
