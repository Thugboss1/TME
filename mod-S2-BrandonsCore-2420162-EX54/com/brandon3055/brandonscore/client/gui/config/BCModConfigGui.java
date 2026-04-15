// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.config;

import java.util.Iterator;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.common.config.ConfigCategory;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.client.config.HoverChecker;
import net.minecraftforge.fml.client.config.GuiCheckBox;
import net.minecraftforge.fml.client.config.GuiUnicodeGlyphButton;
import net.minecraftforge.fml.client.config.GuiButtonExt;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import java.util.List;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class BCModConfigGui extends GuiConfig
{
    public BCModConfigGui(final GuiScreen parent, final ModContainer mod) {
        super(parent, (List)getConfigElements(mod.getModId()), mod.getModId(), false, false, mod.getName() + " Configuration");
        this.entryList = new BCGuiConfigEntries(this, Minecraft.func_71410_x());
        this.initEntries.clear();
        this.initEntries.addAll(new ArrayList(this.entryList.listEntries));
    }
    
    public BCModConfigGui(final GuiScreen parentScreen, final List<IConfigElement> configElements, final String modID, final boolean allRequireWorldRestart, final boolean allRequireMcRestart, final String title, final String titleLine2) {
        super(parentScreen, (List)configElements, modID, (String)null, allRequireWorldRestart, allRequireMcRestart, title, titleLine2);
    }
    
    public void func_73866_w_() {
        Keyboard.enableRepeatEvents(true);
        if (this.entryList == null || this.needsRefresh) {
            this.entryList = new BCGuiConfigEntries(this, this.field_146297_k);
            this.needsRefresh = false;
        }
        final int undoGlyphWidth = this.field_146297_k.field_71466_p.func_78256_a("\u21b6") * 2;
        final int resetGlyphWidth = this.field_146297_k.field_71466_p.func_78256_a("\u2604") * 2;
        final int doneWidth = Math.max(this.field_146297_k.field_71466_p.func_78256_a(I18n.func_135052_a("gui.done", new Object[0])) + 20, 100);
        final int undoWidth = this.field_146297_k.field_71466_p.func_78256_a(" " + I18n.func_135052_a("fml.configgui.tooltip.undoChanges", new Object[0])) + undoGlyphWidth + 20;
        final int resetWidth = this.field_146297_k.field_71466_p.func_78256_a(" " + I18n.func_135052_a("fml.configgui.tooltip.resetToDefault", new Object[0])) + resetGlyphWidth + 20;
        final int checkWidth = this.field_146297_k.field_71466_p.func_78256_a(I18n.func_135052_a("fml.configgui.applyGlobally", new Object[0])) + 13;
        final int buttonWidthHalf = (doneWidth + 5 + undoWidth + 5 + resetWidth + 5 + checkWidth) / 2;
        this.field_146292_n.add(new GuiButtonExt(2000, this.field_146294_l / 2 - buttonWidthHalf, this.field_146295_m - 29, doneWidth, 20, I18n.func_135052_a("gui.done", new Object[0])));
        this.field_146292_n.add(this.btnDefaultAll = (GuiButtonExt)new GuiUnicodeGlyphButton(2001, this.field_146294_l / 2 - buttonWidthHalf + doneWidth + 5 + undoWidth + 5, this.field_146295_m - 29, resetWidth, 20, " " + I18n.func_135052_a("fml.configgui.tooltip.resetToDefault", new Object[0]), "\u2604", 2.0f));
        this.field_146292_n.add(this.btnUndoAll = (GuiButtonExt)new GuiUnicodeGlyphButton(2002, this.field_146294_l / 2 - buttonWidthHalf + doneWidth + 5, this.field_146295_m - 29, undoWidth, 20, " " + I18n.func_135052_a("fml.configgui.tooltip.undoChanges", new Object[0]), "\u21b6", 2.0f));
        this.field_146292_n.add(this.chkApplyGlobally = new GuiCheckBox(2003, this.field_146294_l / 2 - buttonWidthHalf + doneWidth + 5 + undoWidth + 5 + resetWidth + 5, this.field_146295_m - 24, I18n.func_135052_a("fml.configgui.applyGlobally", new Object[0]), false));
        this.undoHoverChecker = new HoverChecker((GuiButton)this.btnUndoAll, 800);
        this.resetHoverChecker = new HoverChecker((GuiButton)this.btnDefaultAll, 800);
        this.checkBoxHoverChecker = new HoverChecker((GuiButton)this.chkApplyGlobally, 800);
        ((BCGuiConfigEntries)this.entryList).initOverride();
    }
    
    private static List<IConfigElement> getConfigElements(final String modid) {
        final List<IConfigElement> configElements = new ArrayList<IConfigElement>();
        if (ModConfigParser.getModCategories(modid).size() <= 1) {
            LogHelperBC.dev((Object)("Single Cat Mode: " + ModConfigParser.getModCategories(modid)));
            ModConfigParser.getModProperties(modid).forEach(property -> configElements.add(new BCConfigElement(property)));
        }
        else {
            LogHelperBC.dev((Object)"Detected Multi-Cat");
            ModConfigParser.getModCategories(modid).forEach(category -> configElements.add(new BCConfigElement(category)));
        }
        return configElements;
    }
    
    public static class BCConfigElement extends ConfigElement
    {
        private Property theProp;
        private ConfigCategory category;
        private boolean categoriesFirst;
        
        public BCConfigElement(final ConfigCategory category) {
            super(category);
            this.theProp = null;
            this.category = null;
            this.categoriesFirst = true;
            this.category = category;
        }
        
        public BCConfigElement(final Property prop) {
            super(prop);
            this.theProp = null;
            this.category = null;
            this.categoriesFirst = true;
            this.theProp = prop;
        }
        
        public Property getProp() {
            return this.theProp;
        }
        
        public ConfigElement listCategoriesFirst(final boolean categoriesFirst) {
            this.categoriesFirst = categoriesFirst;
            return super.listCategoriesFirst(categoriesFirst);
        }
        
        public List<IConfigElement> getChildElements() {
            if (!this.isProperty()) {
                final List<IConfigElement> elements = new ArrayList<IConfigElement>();
                final Iterator<ConfigCategory> ccI = this.category.getChildren().iterator();
                final Iterator<Property> pI = this.category.getOrderedValues().iterator();
                final int index = 0;
                if (this.categoriesFirst) {
                    while (ccI.hasNext()) {
                        final ConfigElement temp = new BCConfigElement(ccI.next());
                        if (temp.showInGui()) {
                            elements.add((IConfigElement)temp);
                        }
                    }
                }
                while (pI.hasNext()) {
                    final ConfigElement temp = new BCConfigElement(pI.next());
                    if (temp.showInGui()) {
                        elements.add((IConfigElement)temp);
                    }
                }
                if (!this.categoriesFirst) {
                    while (ccI.hasNext()) {
                        final ConfigElement temp = new BCConfigElement(ccI.next());
                        if (temp.showInGui()) {
                            elements.add((IConfigElement)temp);
                        }
                    }
                }
                return elements;
            }
            return null;
        }
    }
}
