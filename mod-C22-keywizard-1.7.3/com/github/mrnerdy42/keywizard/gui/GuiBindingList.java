// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.gui;

import java.util.Arrays;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.Tessellator;
import com.github.mrnerdy42.keywizard.util.KeybindUtils;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.GuiScrollingList;

public class GuiBindingList extends GuiScrollingList
{
    private GuiKeyWizard parent;
    private KeyBinding[] bindings;
    private String searchText;
    private String selectedCategory;
    private KeyBinding selectedKeybind;
    private int selectedKeybindId;
    
    public GuiBindingList(final GuiKeyWizard parent, final int left, final int bottom, final int width, final int height, final int entryHeight) {
        super(parent.getClient(), width, height, bottom - height, bottom, left, entryHeight, parent.field_146294_l, parent.field_146295_m);
        this.parent = parent;
        this.bindings = KeybindUtils.ALL_BINDINGS;
        this.searchText = this.parent.getSearchText();
        this.selectedCategory = this.parent.getSelectedCategory();
        this.selectKeybind(0);
    }
    
    protected int getSize() {
        return this.bindings.length;
    }
    
    protected void elementClicked(final int index, final boolean doubleClick) {
        this.selectKeybind(index);
    }
    
    protected boolean isSelected(final int index) {
        return this.selectedKeybindId == index;
    }
    
    protected void drawBackground() {
    }
    
    protected void drawSlot(final int slotIdx, final int entryRight, final int slotTop, final int slotBuffer, final Tessellator tess) {
        final FontRenderer fontRender = this.parent.getFontRenderer();
        final KeyBinding currentBinding = this.bindings[slotIdx];
        fontRender.func_175063_a(I18n.func_135052_a(currentBinding.func_151464_g(), new Object[0]), (float)(this.left + 3), (float)slotTop, 16777215);
        fontRender.func_175063_a("(" + I18n.func_135052_a(currentBinding.func_151466_e(), new Object[0]) + ")", (float)(this.left + 3), (float)(slotTop + fontRender.field_78288_b + 2), 4473924);
        int color = 0;
        if (currentBinding.func_151463_i() == 0 || KeybindUtils.getNumConficts(currentBinding) > 0) {
            color = 10040115;
        }
        else if (!currentBinding.isSetToDefaultValue()) {
            color = 3381555;
        }
        else {
            color = 10066329;
        }
        fontRender.func_175063_a(currentBinding.getDisplayName(), (float)(this.left + 3), (float)(slotTop + fontRender.field_78288_b * 2 + 3), color);
    }
    
    protected void updateList() {
        if (!this.searchText.equals(this.parent.getSearchText()) || !this.selectedCategory.equals(this.parent.getSelectedCategory())) {
            this.searchText = this.parent.getSearchText();
            this.selectedCategory = this.parent.getSelectedCategory();
            KeyBinding[] bindingsNew = this.bindingsByCategory(this.selectedCategory);
            final String[] words = this.searchText.split("\\s+");
            if (words.length != 0) {
                if (words[0].length() > 0 && words[0].charAt(0) == '@') {
                    bindingsNew = this.filterBindingsByKey(bindingsNew, words[0].substring(1, words[0].length()));
                    words[0] = "";
                }
                bindingsNew = this.filterBindingsByName(bindingsNew, words);
            }
            this.bindings = bindingsNew;
            if (this.bindings.length != 0) {
                this.selectKeybind(0);
            }
        }
    }
    
    private void selectKeybind(final int id) {
        this.selectedKeybindId = id;
        this.selectedKeybind = this.bindings[id];
        this.parent.setSelectedKeybind(this.selectedKeybind);
    }
    
    private KeyBinding[] bindingsByCategory(final String category) {
        final KeyBinding[] bindings = KeybindUtils.ALL_BINDINGS;
        switch (category) {
            case "categories.all": {
                return bindings;
            }
            case "categories.conflicts": {
                return Arrays.stream(bindings).filter(binding -> KeybindUtils.getNumConficts(binding) >= 1 && binding.func_151463_i() != 0).toArray(KeyBinding[]::new);
            }
            case "categories.unbound": {
                return Arrays.stream(bindings).filter(binding -> binding.func_151463_i() == 0).toArray(KeyBinding[]::new);
            }
            default: {
                return Arrays.stream(bindings).filter(binding -> binding.func_151466_e() == category).toArray(KeyBinding[]::new);
            }
        }
    }
    
    private KeyBinding[] filterBindingsByName(final KeyBinding[] bindings, final String[] words) {
        KeyBinding[] filtered = new KeyBinding[0];
        filtered = Arrays.stream(bindings).filter(binding -> {
            boolean flag = true;
            int i = 0;
            for (int length = words.length; i < length; ++i) {
                final String w = words[i];
                flag = (flag && I18n.func_135052_a(binding.func_151464_g(), new Object[0]).toLowerCase().contains(w.toLowerCase()));
            }
            return flag;
        }).toArray(KeyBinding[]::new);
        return filtered;
    }
    
    private KeyBinding[] filterBindingsByKey(final KeyBinding[] bindings, final String keyName) {
        KeyBinding[] filtered = new KeyBinding[0];
        filtered = Arrays.stream(bindings).filter(binding -> binding.getDisplayName().toLowerCase().contains(keyName.toLowerCase())).toArray(KeyBinding[]::new);
        return filtered;
    }
    
    public KeyBinding getSelectedKeybind() {
        return this.selectedKeybind;
    }
}
