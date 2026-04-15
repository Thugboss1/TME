// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual.gui;

import java.util.HashMap;
import java.util.Locale;
import java.io.IOException;
import org.lwjgl.input.Mouse;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.TextFormatting;
import blusunrize.lib.manual.ManualUtils;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import blusunrize.lib.manual.IManualPage;
import org.lwjgl.input.Keyboard;
import java.util.Collection;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiTextField;
import blusunrize.lib.manual.ManualInstance;
import java.util.Stack;
import net.minecraft.client.gui.GuiButton;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;

public class GuiManual extends GuiScreen
{
    int xSize;
    int ySize;
    int guiLeft;
    int guiTop;
    int manualTick;
    List<GuiButton> pageButtons;
    public String selectedCategory;
    private String selectedEntry;
    public Stack<String> previousSelectedEntry;
    public int page;
    public static GuiManual activeManual;
    ManualInstance manual;
    String texture;
    String[] headers;
    boolean buttonHeld;
    int[] lastClick;
    int[] lastDrag;
    GuiTextField searchField;
    int hasSuggestions;
    String[] suggestionHeaders;
    int prevGuiScale;
    
    public GuiManual(final ManualInstance manual, final String texture) {
        this.xSize = 186;
        this.ySize = 198;
        this.manualTick = 0;
        this.pageButtons = new ArrayList<GuiButton>();
        this.previousSelectedEntry = new Stack<String>();
        this.headers = new String[0];
        this.buttonHeld = false;
        this.hasSuggestions = -1;
        this.suggestionHeaders = new String[0];
        this.prevGuiScale = -1;
        this.manual = manual;
        this.texture = texture;
        this.prevGuiScale = Minecraft.func_71410_x().field_71474_y.field_74335_Z;
        if (this.prevGuiScale != 0 && this.prevGuiScale != 2 && manual.allowGuiRescale()) {
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = 2;
        }
        GuiManual.activeManual = this;
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    public String getSelectedEntry() {
        return this.selectedEntry;
    }
    
    public void setSelectedEntry(final String string) {
        this.selectedEntry = string;
        if (string != null) {
            this.manual.openEntry(string);
        }
    }
    
    public ManualInstance getManual() {
        return this.manual;
    }
    
    public void func_73866_w_() {
        if (Minecraft.func_71410_x().field_71474_y.field_74335_Z == 1) {
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = 2;
            final ScaledResolution res = new ScaledResolution(this.field_146297_k);
            this.field_146294_l = res.func_78326_a();
            this.field_146295_m = res.func_78328_b();
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = 1;
        }
        this.manual.openManual();
        this.guiLeft = (this.field_146294_l - this.xSize) / 2;
        this.guiTop = (this.field_146295_m - this.ySize) / 2;
        boolean textField = false;
        this.field_146292_n.clear();
        this.pageButtons.clear();
        this.headers = new String[0];
        this.suggestionHeaders = new String[0];
        this.hasSuggestions = -1;
        if (this.manual.getEntry(this.selectedEntry) != null) {
            final ManualInstance.ManualEntry entry = this.manual.getEntry(this.selectedEntry);
            final IManualPage mPage = (this.page < 0 || this.page >= entry.getPages().length) ? null : entry.getPages()[this.page];
            if (mPage != null) {
                mPage.initPage(this, this.guiLeft + 32, this.guiTop + 28, this.pageButtons);
            }
            this.field_146292_n.addAll(this.pageButtons);
        }
        else if (this.manual.getSortedCategoryList() == null || this.manual.getSortedCategoryList().length <= 1) {
            final ArrayList<String> lHeaders = new ArrayList<String>();
            for (final ManualInstance.ManualEntry e : this.manual.manualContents.values()) {
                if (this.manual.showEntryInList(e)) {
                    lHeaders.add(e.getName());
                }
            }
            this.headers = lHeaders.toArray(new String[lHeaders.size()]);
            this.field_146292_n.add(new GuiClickableList(this, 0, this.guiLeft + 40, this.guiTop + 20, 100, 168, 1.0f, 1, this.headers));
            textField = true;
        }
        else if (this.manual.manualContents.containsKey((Object)this.selectedCategory)) {
            final ArrayList<String> lHeaders = new ArrayList<String>();
            for (final ManualInstance.ManualEntry e : this.manual.manualContents.get((Object)this.selectedCategory)) {
                if (this.manual.showEntryInList(e)) {
                    lHeaders.add(e.getName());
                }
            }
            this.headers = lHeaders.toArray(new String[lHeaders.size()]);
            this.field_146292_n.add(new GuiClickableList(this, 0, this.guiLeft + 40, this.guiTop + 20, 100, 168, 1.0f, 1, this.headers));
            textField = true;
        }
        else {
            final ArrayList<String> lHeaders = new ArrayList<String>();
            for (final String cat : this.manual.getSortedCategoryList()) {
                if (this.manual.showCategoryInList(cat)) {
                    lHeaders.add(cat);
                }
            }
            this.headers = lHeaders.toArray(new String[lHeaders.size()]);
            this.field_146292_n.add(new GuiClickableList(this, 0, this.guiLeft + 40, this.guiTop + 20, 100, 168, 1.0f, 0, this.headers));
            textField = true;
        }
        if (this.manual.manualContents.containsKey((Object)this.selectedCategory) || this.manual.getEntry(this.selectedEntry) != null) {
            this.field_146292_n.add(new GuiButtonManualNavigation(this, 1, this.guiLeft + 24, this.guiTop + 10, 10, 10, 0));
        }
        if (textField) {
            Keyboard.enableRepeatEvents(true);
            (this.searchField = new GuiTextField(99, this.field_146289_q, this.guiLeft + 166, this.guiTop + 78, 120, 12)).func_146193_g(-1);
            this.searchField.func_146204_h(-1);
            this.searchField.func_146185_a(false);
            this.searchField.func_146203_f(17);
            this.searchField.func_146195_b(true);
            this.searchField.func_146205_d(false);
        }
        else if (this.searchField != null) {
            this.searchField = null;
        }
    }
    
    public void func_73863_a(int mx, int my, final float f) {
        ++this.manualTick;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final boolean uni = this.manual.fontRenderer.func_82883_a();
        this.manual.fontRenderer.func_78264_a(true);
        this.manual.entryRenderPre();
        ManualUtils.bindTexture(this.texture);
        this.func_73729_b(this.guiLeft, this.guiTop, 0, 0, this.xSize, this.ySize);
        if (this.searchField != null) {
            final int l = (this.searchField.func_146179_b() != null) ? (this.searchField.func_146179_b().length() * 6) : 0;
            if (l > 20) {
                this.func_73729_b(this.guiLeft + 166, this.guiTop + 74, 136 + (120 - l), 238, l, 18);
            }
            if (this.hasSuggestions != -1 && this.hasSuggestions < this.field_146292_n.size()) {
                this.func_73729_b(this.guiLeft + 174, this.guiTop + 100, 214, 212, 16, 26);
                final int h = this.field_146292_n.get(this.hasSuggestions).getFontHeight() * Math.min(this.field_146292_n.get(this.hasSuggestions).perPage, this.field_146292_n.get(this.hasSuggestions).entries.length);
                final int w = 76;
                this.func_73729_b(this.guiLeft + 174, this.guiTop + 116, 230, 212, 16, 16);
                this.func_73729_b(this.guiLeft + 174, this.guiTop + 132 + h, 230, 228, 16, 10);
                this.func_73729_b(this.guiLeft + 190 + w, this.guiTop + 116, 246, 212, 10, 16);
                this.func_73729_b(this.guiLeft + 190 + w, this.guiTop + 132 + h, 246, 228, 10, 10);
                for (int hh = 0; hh < h; ++hh) {
                    this.func_73729_b(this.guiLeft + 174, this.guiTop + 132 + hh, 230, 228, 16, 1);
                    for (int ww = 0; ww < w; ++ww) {
                        this.func_73729_b(this.guiLeft + 190 + ww, this.guiTop + 132 + hh, 246, 228, 1, 1);
                    }
                    this.func_73729_b(this.guiLeft + 190 + w, this.guiTop + 132 + hh, 246, 228, 10, 1);
                }
                for (int ww2 = 0; ww2 < w; ++ww2) {
                    this.func_73729_b(this.guiLeft + 190 + ww2, this.guiTop + 116, 246, 212, 1, 16);
                    this.func_73729_b(this.guiLeft + 190 + ww2, this.guiTop + 132 + h, 246, 228, 1, 10);
                }
            }
        }
        if (this.manual.getEntry(this.selectedEntry) != null) {
            final ManualInstance.ManualEntry entry = this.manual.getEntry(this.selectedEntry);
            mx -= this.guiLeft;
            my -= this.guiTop;
            final boolean b0 = mx > 32 && mx < 49 && my > 179 && my < 189;
            final boolean b2 = mx > 135 && mx < 152 && my > 179 && my < 189;
            GlStateManager.func_179147_l();
            if (this.page > 0) {
                this.func_73729_b(this.guiLeft + 32, this.guiTop + 179, 0, 216 + (b0 ? 20 : 0), 16, 10);
            }
            if (this.page < entry.getPages().length - 1) {
                this.func_73729_b(this.guiLeft + 136, this.guiTop + 179, 0, 226 + (b2 ? 20 : 0), 16, 10);
            }
            this.manual.titleRenderPre();
            this.drawCenteredStringScaled(this.manual.fontRenderer, TextFormatting.BOLD + this.manual.formatEntryName(entry.getName()), this.guiLeft + this.xSize / 2, this.guiTop + 14, this.manual.getTitleColour(), 1.0f, true);
            this.drawCenteredStringScaled(this.manual.fontRenderer, this.manual.formatEntrySubtext(entry.getName()), this.guiLeft + this.xSize / 2, this.guiTop + 22, this.manual.getSubTitleColour(), 1.0f, true);
            this.drawCenteredStringScaled(this.manual.fontRenderer, TextFormatting.BOLD.toString() + (this.page + 1), this.guiLeft + this.xSize / 2, this.guiTop + 183, this.manual.getPagenumberColour(), 1.0f, false);
            this.manual.titleRenderPost();
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            final IManualPage mPage = (this.page < 0 || this.page >= entry.getPages().length) ? null : entry.getPages()[this.page];
            if (mPage != null) {
                mPage.renderPage(this, this.guiLeft + 32, this.guiTop + 28, mx + this.guiLeft, my + this.guiTop);
            }
            mx += this.guiLeft;
            my += this.guiTop;
        }
        else {
            final String title = this.manual.manualContents.containsKey((Object)this.selectedCategory) ? this.manual.formatCategoryName(this.selectedCategory) : this.manual.getManualName();
            this.manual.titleRenderPre();
            this.drawCenteredStringScaled(this.manual.fontRenderer, TextFormatting.BOLD + title, this.guiLeft + this.xSize / 2, this.guiTop + 12, this.manual.getTitleColour(), 1.0f, true);
            this.manual.titleRenderPost();
        }
        if (this.searchField != null) {
            this.manual.fontRenderer.func_78264_a(true);
            this.searchField.func_146194_f();
            if (this.hasSuggestions != -1 && this.hasSuggestions < this.field_146292_n.size()) {
                this.manual.fontRenderer.func_175065_a("It looks like you meant:", (float)(this.guiLeft + 180), (float)(this.guiTop + 128), this.manual.getTextColour(), false);
            }
        }
        this.manual.fontRenderer.func_78264_a(uni);
        super.func_73863_a(mx, my, f);
        GlStateManager.func_179147_l();
        this.manual.entryRenderPost();
    }
    
    public void func_146281_b() {
        this.manual.closeManual();
        super.func_146281_b();
        if (this.prevGuiScale != -1 && this.manual.allowGuiRescale()) {
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = this.prevGuiScale;
        }
    }
    
    public void func_146284_a(final GuiButton button) {
        if (this.buttonHeld) {
            return;
        }
        if (button.field_146127_k == 0) {
            final int sel = ((GuiClickableList)button).selectedOption;
            if (sel >= 0 && sel < this.headers.length) {
                if (((GuiClickableList)button).translationType == 0) {
                    this.selectedCategory = this.headers[sel];
                }
                else {
                    this.previousSelectedEntry.clear();
                    this.setSelectedEntry(this.headers[sel]);
                }
            }
            ((GuiClickableList)button).selectedOption = -1;
            this.func_73866_w_();
        }
        else if (button.field_146127_k == 11) {
            final int sel = ((GuiClickableList)button).selectedOption;
            if (sel >= 0 && sel < this.suggestionHeaders.length) {
                this.setSelectedEntry(this.suggestionHeaders[sel]);
            }
            ((GuiClickableList)button).selectedOption = -1;
            this.func_73866_w_();
        }
        else if (button.field_146127_k == 1) {
            if (this.selectedEntry != null) {
                this.setSelectedEntry(this.previousSelectedEntry.isEmpty() ? null : this.previousSelectedEntry.pop());
            }
            else if (this.selectedCategory != null) {
                this.selectedCategory = null;
            }
            this.page = 0;
            this.func_73866_w_();
        }
        else if (this.pageButtons.contains(button) && this.manual.getEntry(this.selectedEntry) != null) {
            final ManualInstance.ManualEntry entry = this.manual.getEntry(this.selectedEntry);
            final IManualPage mPage = (this.page < 0 || this.page >= entry.getPages().length) ? null : entry.getPages()[this.page];
            if (mPage != null) {
                mPage.buttonPressed(this, button);
            }
        }
        this.buttonHeld = true;
    }
    
    public void drawCenteredStringScaled(final FontRenderer fr, final String s, final int x, final int y, final int colour, final float scale, final boolean shadow) {
        final int xx = (int)Math.floor(x / scale - fr.func_78256_a(s) / 2);
        final int yy = (int)Math.floor(y / scale - fr.field_78288_b / 2);
        if (scale != 1.0f) {
            GlStateManager.func_179152_a(scale, scale, scale);
        }
        fr.func_175065_a(s, (float)xx, (float)yy, colour, shadow);
        if (scale != 1.0f) {
            GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
        }
    }
    
    public void func_73733_a(final int x1, final int y1, final int x2, final int y2, final int colour1, final int colour2) {
        super.func_73733_a(x1, y1, x2, y2, colour1, colour2);
        GlStateManager.func_179147_l();
    }
    
    public void func_146285_a(final ItemStack stack, final int x, final int y) {
        super.func_146285_a(stack, x, y);
    }
    
    public List<String> func_191927_a(final ItemStack stack) {
        final List<String> tooltip = super.func_191927_a(stack);
        final ManualInstance.ManualEntry entry = this.manual.getEntry(this.selectedEntry);
        if (entry != null) {
            final IManualPage mPage = (this.page < 0 || this.page >= entry.getPages().length) ? null : entry.getPages()[this.page];
            if (mPage != null && mPage.getHighlightedStack() == stack) {
                final ManualInstance.ManualLink link = this.manual.getManualLink(stack);
                if (link != null) {
                    tooltip.add(this.manual.formatLink(link));
                }
            }
        }
        return tooltip;
    }
    
    public void drawHoveringText(final List text, final int x, final int y, final FontRenderer font) {
        this.manual.tooltipRenderPre();
        super.drawHoveringText(text, x, y, font);
        this.manual.tooltipRenderPost();
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int wheel = Mouse.getEventDWheel();
        if (wheel != 0 && this.manual.getEntry(this.selectedEntry) != null) {
            final ManualInstance.ManualEntry entry = this.manual.getEntry(this.selectedEntry);
            if (wheel > 0 && this.page > 0) {
                --this.page;
                this.func_73866_w_();
            }
            else if (wheel < 0 && this.page < entry.getPages().length - 1) {
                ++this.page;
                this.func_73866_w_();
            }
        }
    }
    
    public void func_73864_a(int mx, int my, final int button) throws IOException {
        super.func_73864_a(mx, my, button);
        if (button == 0 && this.manual.getEntry(this.selectedEntry) != null) {
            final ManualInstance.ManualEntry entry = this.manual.getEntry(this.selectedEntry);
            mx -= this.guiLeft;
            my -= this.guiTop;
            if (this.page > 0 && mx > 32 && mx < 49 && my > 179 && my < 189) {
                --this.page;
                this.func_73866_w_();
            }
            else if (this.page < entry.getPages().length - 1 && mx > 135 && mx < 152 && my > 179 && my < 189) {
                ++this.page;
                this.func_73866_w_();
            }
            else {
                final IManualPage mPage = (this.page < 0 || this.page >= entry.getPages().length) ? null : entry.getPages()[this.page];
                if (mPage != null) {
                    final ItemStack highlighted = mPage.getHighlightedStack();
                    if (!highlighted.func_190926_b()) {
                        final ManualInstance.ManualLink link = this.getManual().getManualLink(highlighted);
                        if (link != null) {
                            link.changePage(this);
                        }
                    }
                }
            }
        }
        else if (button == 1) {
            if (this.searchField != null && this.searchField.func_146179_b() != null && !this.searchField.func_146179_b().isEmpty()) {
                this.searchField.func_146180_a("");
            }
            else if (this.selectedEntry != null) {
                this.setSelectedEntry(this.previousSelectedEntry.isEmpty() ? null : this.previousSelectedEntry.pop());
            }
            else if (this.selectedCategory != null) {
                this.selectedCategory = null;
            }
            this.page = 0;
            this.func_73866_w_();
        }
        this.lastClick = new int[] { mx, my };
        if (this.searchField != null) {
            this.searchField.func_146192_a(mx, my, button);
        }
    }
    
    protected void func_146286_b(final int mx, final int my, final int action) {
        super.func_146286_b(mx, my, action);
        if (this.buttonHeld && (action == 0 || action == 1)) {
            this.buttonHeld = false;
        }
        this.lastClick = null;
        this.lastDrag = null;
    }
    
    protected void func_146273_a(final int mx, final int my, final int button, final long time) {
        if (this.lastClick != null && this.manual.getEntry(this.selectedEntry) != null && this.page < this.manual.getEntry(this.selectedEntry).getPages().length) {
            final ManualInstance.ManualEntry entry = this.manual.getEntry(this.selectedEntry);
            if (this.lastDrag == null) {
                this.lastDrag = new int[] { mx - this.guiLeft, my - this.guiTop };
            }
            entry.getPages()[this.page].mouseDragged(this.guiLeft + 32, this.guiTop + 28, this.lastClick[0], this.lastClick[1], mx - this.guiLeft, my - this.guiTop, this.lastDrag[0], this.lastDrag[1], button);
            this.lastDrag = new int[] { mx - this.guiLeft, my - this.guiTop };
        }
    }
    
    protected void func_73869_a(final char c, final int i) throws IOException {
        if (this.searchField != null && this.searchField.func_146201_a(c, i)) {
            String search = this.searchField.func_146179_b();
            if (search == null || search.trim().isEmpty()) {
                this.hasSuggestions = -1;
                this.func_73866_w_();
            }
            else {
                search = search.toLowerCase(Locale.ENGLISH);
                final ArrayList<String> lHeaders = new ArrayList<String>();
                final HashMap<String, String> lSpellcheck = new HashMap<String, String>();
                for (final ManualInstance.ManualEntry e : this.manual.manualContents.values()) {
                    if (this.manual.showEntryInList(e)) {
                        if (this.manual.formatEntryName(e.getName()).toLowerCase(Locale.ENGLISH).contains(search)) {
                            lHeaders.add(e.getName());
                        }
                        else {
                            lSpellcheck.put(this.manual.formatEntryName(e.getName()), e.getName());
                        }
                    }
                }
                final ArrayList<String> lCorrections = ManualUtils.getPrimitiveSpellingCorrections(search, lSpellcheck.keySet().toArray(new String[lSpellcheck.keySet().size()]), 4);
                for (final String key : lSpellcheck.keySet()) {
                    if (!lCorrections.contains(key)) {
                        final ManualInstance.ManualEntry e2 = this.manual.getEntry(lSpellcheck.get(key));
                        for (final IManualPage page : e2.getPages()) {
                            if (page.listForSearch(search)) {
                                lHeaders.add(e2.getName());
                                break;
                            }
                        }
                    }
                }
                this.headers = lHeaders.toArray(new String[lHeaders.size()]);
                this.field_146292_n.set(0, new GuiClickableList(this, 0, this.guiLeft + 40, this.guiTop + 20, 100, 148, 1.0f, 1, this.headers));
                if (!lCorrections.isEmpty()) {
                    final GuiClickableList suggestions = new GuiClickableList(this, 11, this.guiLeft + 180, this.guiTop + 138, 100, 80, 1.0f, -1, (String[])lCorrections.toArray(new String[0]));
                    if (this.hasSuggestions != -1) {
                        this.field_146292_n.set(this.hasSuggestions, suggestions);
                    }
                    else {
                        this.hasSuggestions = this.field_146292_n.size();
                        this.field_146292_n.add(suggestions);
                    }
                    this.suggestionHeaders = new String[lCorrections.size()];
                    for (int j = 0; j < this.suggestionHeaders.length; ++j) {
                        this.suggestionHeaders[j] = lSpellcheck.get(lCorrections.get(j));
                    }
                }
                else if (this.hasSuggestions != -1) {
                    this.field_146292_n.remove(this.hasSuggestions);
                    this.hasSuggestions = -1;
                }
            }
        }
        else {
            super.func_73869_a(c, i);
        }
    }
}
