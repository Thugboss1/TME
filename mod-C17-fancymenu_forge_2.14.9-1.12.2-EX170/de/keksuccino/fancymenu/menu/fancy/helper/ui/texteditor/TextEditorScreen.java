// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor;

import net.minecraft.client.gui.FontRenderer;
import org.apache.logging.log4j.LogManager;
import de.keksuccino.fancymenu.mixin.client.IMixinGuiTextField;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedTextField;
import java.lang.reflect.Array;
import net.minecraft.util.math.MathHelper;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderRegistry;
import java.util.LinkedHashMap;
import java.util.Map;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import java.util.Iterator;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.client.gui.ScaledResolution;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import java.util.Collection;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules.TextEditorFormattingRules;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import net.minecraft.util.text.ITextComponent;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollbar.ScrollBar;
import java.util.List;
import java.util.function.Consumer;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.gui.GuiScreen;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;

public class TextEditorScreen extends Screen
{
    private static final Logger LOGGER;
    public GuiScreen parentScreen;
    public CharacterFilter characterFilter;
    public Consumer<String> callback;
    public List<TextEditorLine> textFieldLines;
    public ScrollBar verticalScrollBar;
    public ScrollBar horizontalScrollBar;
    public ScrollBar verticalScrollBarPlaceholderMenu;
    public ScrollBar horizontalScrollBarPlaceholderMenu;
    public FMContextMenu rightClickContextMenu;
    public AdvancedButton cancelButton;
    public AdvancedButton doneButton;
    public AdvancedButton placeholderButton;
    public int lastCursorPosSetByUser;
    public boolean justSwitchedLineByWordDeletion;
    public boolean triggeredFocusedLineWasTooHighInCursorPosMethod;
    public int headerHeight;
    public int footerHeight;
    public int borderLeft;
    public int borderRight;
    public int lineHeight;
    public Color screenBackgroundColor;
    public Color editorAreaBorderColor;
    public Color editorAreaBackgroundColor;
    public Color textColor;
    public Color focusedLineColor;
    public Color scrollGrabberIdleColor;
    public Color scrollGrabberHoverColor;
    public Color sideBarColor;
    public Color lineNumberTextColorNormal;
    public Color lineNumberTextColorFocused;
    public Color multilineNotSupportedNotificationColor;
    public Color placeholderEntryBackgroundColorIdle;
    public Color placeholderEntryBackgroundColorHover;
    public Color placeholderEntryDotColorPlaceholder;
    public Color placeholderEntryDotColorCategory;
    public Color placeholderEntryLabelColor;
    public Color placeholderEntryBackToCategoriesLabelColor;
    public int currentLineWidth;
    public int lastTickFocusedLineIndex;
    public TextEditorLine startHighlightLine;
    public int startHighlightLineIndex;
    public int endHighlightLineIndex;
    public int overriddenTotalScrollHeight;
    public List<Runnable> lineNumberRenderQueue;
    public List<TextEditorFormattingRule> formattingRules;
    public int currentRenderCharacterIndexTotal;
    public static boolean showPlaceholderMenu;
    public int placeholderMenuWidth;
    public int placeholderMenuEntryHeight;
    public List<PlaceholderMenuEntry> placeholderMenuEntries;
    public boolean multilineMode;
    public long multilineNotSupportedNotificationDisplayStart;
    public boolean boldTitle;
    
    public TextEditorScreen(final GuiScreen parent, final CharacterFilter characterFilter, final Consumer<String> callback) {
        this(null, parent, characterFilter, callback);
    }
    
    public TextEditorScreen(final ITextComponent title, final GuiScreen parent, final CharacterFilter characterFilter, final Consumer<String> callback) {
        super((ITextComponent)((title != null) ? title : Component.literal("")));
        this.textFieldLines = new ArrayList<TextEditorLine>();
        this.verticalScrollBar = new ScrollBar(ScrollBar.ScrollBarDirection.VERTICAL, 5, 40, 0, 0, 0, 0, null, (Color)null);
        this.horizontalScrollBar = new ScrollBar(ScrollBar.ScrollBarDirection.HORIZONTAL, 40, 5, 0, 0, 0, 0, null, (Color)null);
        this.verticalScrollBarPlaceholderMenu = new ScrollBar(ScrollBar.ScrollBarDirection.VERTICAL, 5, 40, 0, 0, 0, 0, null, (Color)null);
        this.horizontalScrollBarPlaceholderMenu = new ScrollBar(ScrollBar.ScrollBarDirection.HORIZONTAL, 40, 5, 0, 0, 0, 0, null, (Color)null);
        this.lastCursorPosSetByUser = 0;
        this.justSwitchedLineByWordDeletion = false;
        this.triggeredFocusedLineWasTooHighInCursorPosMethod = false;
        this.headerHeight = 50;
        this.footerHeight = 50;
        this.borderLeft = 40;
        this.borderRight = 20;
        this.lineHeight = 14;
        this.screenBackgroundColor = UIBase.SCREEN_BACKGROUND_COLOR;
        this.editorAreaBorderColor = UIBase.ELEMENT_BORDER_COLOR_IDLE;
        this.editorAreaBackgroundColor = UIBase.AREA_BACKGROUND_COLOR;
        this.textColor = UIBase.TEXT_COLOR_GRAY_1;
        this.focusedLineColor = UIBase.ENTRY_COLOR_FOCUSED;
        this.scrollGrabberIdleColor = UIBase.SCROLL_GRABBER_IDLE_COLOR;
        this.scrollGrabberHoverColor = UIBase.SCROLL_GRABBER_HOVER_COLOR;
        this.sideBarColor = UIBase.SIDE_BAR_COLOR;
        this.lineNumberTextColorNormal = UIBase.TEXT_COLOR_GREY_2;
        this.lineNumberTextColorFocused = UIBase.TEXT_COLOR_GREY_3;
        this.multilineNotSupportedNotificationColor = UIBase.TEXT_COLOR_RED_1;
        this.placeholderEntryBackgroundColorIdle = UIBase.AREA_BACKGROUND_COLOR;
        this.placeholderEntryBackgroundColorHover = UIBase.ENTRY_COLOR_FOCUSED;
        this.placeholderEntryDotColorPlaceholder = UIBase.LISTING_DOT_BLUE;
        this.placeholderEntryDotColorCategory = UIBase.LISTING_DOT_RED;
        this.placeholderEntryLabelColor = UIBase.TEXT_COLOR_GRAY_1;
        this.placeholderEntryBackToCategoriesLabelColor = UIBase.TEXT_COLOR_ORANGE_1;
        this.lastTickFocusedLineIndex = -1;
        this.startHighlightLine = null;
        this.startHighlightLineIndex = -1;
        this.endHighlightLineIndex = -1;
        this.overriddenTotalScrollHeight = -1;
        this.lineNumberRenderQueue = new ArrayList<Runnable>();
        this.formattingRules = new ArrayList<TextEditorFormattingRule>();
        this.currentRenderCharacterIndexTotal = 0;
        this.placeholderMenuWidth = 120;
        this.placeholderMenuEntryHeight = 16;
        this.placeholderMenuEntries = new ArrayList<PlaceholderMenuEntry>();
        this.multilineMode = true;
        this.multilineNotSupportedNotificationDisplayStart = -1L;
        this.boldTitle = true;
        this.minecraft = Minecraft.func_71410_x();
        this.font = Minecraft.func_71410_x().field_71466_p;
        this.parentScreen = parent;
        this.characterFilter = characterFilter;
        this.callback = callback;
        this.addLine();
        this.getLine(0).func_146195_b(true);
        this.verticalScrollBar.setScrollWheelAllowed(true);
        this.verticalScrollBarPlaceholderMenu.setScrollWheelAllowed(true);
        this.updateRightClickContextMenu();
        this.formattingRules.addAll(TextEditorFormattingRules.getRules());
        this.updatePlaceholderEntries(null, true, true);
        this.updateCurrentLineWidth();
    }
    
    public void init() {
        if (this.parentScreen != null && this.parentScreen instanceof LayoutEditorScreen && ((LayoutEditorScreen)this.parentScreen).oriscale != -1) {
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = ((LayoutEditorScreen)this.parentScreen).oriscale;
            ((LayoutEditorScreen)this.parentScreen).oriscale = -1;
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            this.field_146294_l = res.func_78326_a();
            this.field_146295_m = res.func_78328_b();
        }
        super.init();
        this.verticalScrollBar.scrollAreaStartX = this.getEditorAreaX() + 1;
        this.verticalScrollBar.scrollAreaStartY = this.getEditorAreaY() + 1;
        this.verticalScrollBar.scrollAreaEndX = this.getEditorAreaX() + this.getEditorAreaWidth() - 2;
        this.verticalScrollBar.scrollAreaEndY = this.getEditorAreaY() + this.getEditorAreaHeight() - this.horizontalScrollBar.grabberHeight - 2;
        this.horizontalScrollBar.scrollAreaStartX = this.getEditorAreaX() + 1;
        this.horizontalScrollBar.scrollAreaStartY = this.getEditorAreaY() + 1;
        this.horizontalScrollBar.scrollAreaEndX = this.getEditorAreaX() + this.getEditorAreaWidth() - this.verticalScrollBar.grabberWidth - 2;
        this.horizontalScrollBar.scrollAreaEndY = this.getEditorAreaY() + this.getEditorAreaHeight() - 1;
        final int placeholderAreaX = this.field_146294_l - this.borderRight - this.placeholderMenuWidth;
        final int placeholderAreaY = this.getEditorAreaY();
        this.verticalScrollBarPlaceholderMenu.scrollAreaStartX = placeholderAreaX + 1;
        this.verticalScrollBarPlaceholderMenu.scrollAreaStartY = placeholderAreaY + 1;
        this.verticalScrollBarPlaceholderMenu.scrollAreaEndX = placeholderAreaX + this.placeholderMenuWidth - 2;
        this.verticalScrollBarPlaceholderMenu.scrollAreaEndY = placeholderAreaY + this.getEditorAreaHeight() - this.horizontalScrollBarPlaceholderMenu.grabberHeight - 2;
        this.horizontalScrollBarPlaceholderMenu.scrollAreaStartX = placeholderAreaX + 1;
        this.horizontalScrollBarPlaceholderMenu.scrollAreaStartY = placeholderAreaY + 1;
        this.horizontalScrollBarPlaceholderMenu.scrollAreaEndX = placeholderAreaX + this.placeholderMenuWidth - this.verticalScrollBarPlaceholderMenu.grabberWidth - 2;
        this.horizontalScrollBarPlaceholderMenu.scrollAreaEndY = placeholderAreaY + this.getEditorAreaHeight() - 1;
        this.verticalScrollBar.idleBarColor = this.scrollGrabberIdleColor;
        this.verticalScrollBar.hoverBarColor = this.scrollGrabberHoverColor;
        this.horizontalScrollBar.idleBarColor = this.scrollGrabberIdleColor;
        this.horizontalScrollBar.hoverBarColor = this.scrollGrabberHoverColor;
        this.verticalScrollBarPlaceholderMenu.idleBarColor = this.scrollGrabberIdleColor;
        this.verticalScrollBarPlaceholderMenu.hoverBarColor = this.scrollGrabberHoverColor;
        this.horizontalScrollBarPlaceholderMenu.idleBarColor = this.scrollGrabberIdleColor;
        this.horizontalScrollBarPlaceholderMenu.hoverBarColor = this.scrollGrabberHoverColor;
        UIBase.applyDefaultButtonSkinTo(this.cancelButton = new AdvancedButton(this.field_146294_l - this.borderRight - 100 - 5 - 100, this.field_146295_m - 35, 100, 20, Locals.localize("fancymenu.guicomponents.cancel", new String[0]), true, button -> this.onClose()));
        UIBase.applyDefaultButtonSkinTo(this.doneButton = new AdvancedButton(this.field_146294_l - this.borderRight - 100, this.field_146295_m - 35, 100, 20, Locals.localize("fancymenu.guicomponents.done", new String[0]), true, button -> {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            if (this.callback != null) {
                this.callback.accept(this.getText());
            }
            return;
        }));
        (this.placeholderButton = new AdvancedButton(this.field_146294_l - this.borderRight - 100, this.headerHeight / 2 - 10, 100, 20, Locals.localize("fancymenu.ui.text_editor.placeholders", new String[0]), true, button -> {
            if (TextEditorScreen.showPlaceholderMenu) {
                TextEditorScreen.showPlaceholderMenu = false;
            }
            else {
                TextEditorScreen.showPlaceholderMenu = true;
            }
            this.init();
            return;
        })).setDescription(StringUtils.splitLines(Locals.localize("helper.ui.dynamicvariabletextfield.variables.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.placeholderButton);
        if (TextEditorScreen.showPlaceholderMenu) {
            this.placeholderButton.setBackgroundColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), this.editorAreaBorderColor, this.editorAreaBorderColor, 1);
            this.placeholderButton.setHeight(this.getEditorAreaY() - (this.headerHeight / 2 - 10));
        }
    }
    
    public void updateRightClickContextMenu() {
        final TextEditorLine hoveredLine = this.getHoveredLine();
        if (this.rightClickContextMenu != null) {
            this.rightClickContextMenu.closeMenu();
        }
        this.rightClickContextMenu = new FMContextMenu();
        final AdvancedButton cutButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.ui.text_editor.cut", new String[0]), true, press -> {
            Screen.func_146275_d(this.cutHighlightedText());
            this.rightClickContextMenu.closeMenu();
            return;
        });
        this.rightClickContextMenu.addContent(cutButton);
        if (hoveredLine == null || !hoveredLine.isHighlightedHovered()) {
            cutButton.field_146124_l = false;
        }
        final AdvancedButton copyButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.ui.text_editor.copy", new String[0]), true, press -> {
            Screen.func_146275_d(this.getHighlightedText());
            this.rightClickContextMenu.closeMenu();
            return;
        });
        this.rightClickContextMenu.addContent(copyButton);
        if (hoveredLine == null || !hoveredLine.isHighlightedHovered()) {
            copyButton.field_146124_l = false;
        }
        final AdvancedButton pasteButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.ui.text_editor.paste", new String[0]), true, press -> {
            this.pasteText(Screen.func_146277_j());
            this.rightClickContextMenu.closeMenu();
            return;
        });
        this.rightClickContextMenu.addContent(pasteButton);
        this.rightClickContextMenu.addSeparator();
        final AdvancedButton selectAllButton = new AdvancedButton(0, 0, 0, 0, Locals.localize("fancymenu.ui.text_editor.select_all", new String[0]), true, press -> {
            this.textFieldLines.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final TextEditorLine t4 = iterator.next();
                t4.setHighlightPos(0);
                t4.func_146190_e(t4.getValue().length());
            }
            this.setFocusedLine(this.getLineCount() - 1);
            this.startHighlightLineIndex = 0;
            this.endHighlightLineIndex = this.getLineCount() - 1;
            this.rightClickContextMenu.closeMenu();
            return;
        });
        this.rightClickContextMenu.addContent(selectAllButton);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partial) {
        if (this.currentLineWidth <= this.getEditorAreaWidth()) {
            this.horizontalScrollBar.setScroll(0.0f);
        }
        if (this.getTotalLineHeight() <= this.getEditorAreaHeight()) {
            this.verticalScrollBar.setScroll(0.0f);
        }
        this.justSwitchedLineByWordDeletion = false;
        this.updateCurrentLineWidth();
        this.verticalScrollBar.setWheelScrollSpeed(1.0f / (this.getTotalScrollHeight() / 500.0f));
        this.renderScreenBackground();
        this.renderEditorAreaBackground();
        final ScaledResolution res = new ScaledResolution(this.field_146297_k);
        final double scaleW = this.field_146297_k.field_71443_c / res.func_78327_c();
        final double scaleH = this.field_146297_k.field_71440_d / res.func_78324_d();
        final int sciBottomY = this.field_146295_m - this.footerHeight;
        RenderSystem.enableScissor((int)(this.borderLeft * scaleW), (int)(this.field_146297_k.field_71440_d - sciBottomY * scaleH), (int)(this.getEditorAreaWidth() * scaleW), (int)(this.getEditorAreaHeight() * scaleH));
        this.formattingRules.forEach(rule -> rule.resetRule(this));
        this.currentRenderCharacterIndexTotal = 0;
        this.lineNumberRenderQueue.clear();
        this.updateLines(line -> {
            if (line.isInEditorArea()) {
                this.lineNumberRenderQueue.add(() -> this.renderLineNumber(line));
            }
            line.render(mouseX, mouseY, partial);
            return;
        });
        RenderSystem.disableScissor();
        this.renderLineNumberBackground(this.borderLeft);
        RenderSystem.enableScissor(0, (int)(this.field_146297_k.field_71440_d - sciBottomY * scaleH), (int)(this.borderLeft * scaleW), (int)(this.getEditorAreaHeight() * scaleH));
        for (final Runnable r : this.lineNumberRenderQueue) {
            r.run();
        }
        RenderSystem.disableScissor();
        this.lastTickFocusedLineIndex = this.getFocusedLineIndex();
        this.triggeredFocusedLineWasTooHighInCursorPosMethod = false;
        UIBase.renderBorder(this.borderLeft - 1, this.headerHeight - 1, this.getEditorAreaX() + this.getEditorAreaWidth(), this.field_146295_m - this.footerHeight + 1, 1, this.editorAreaBorderColor, true, true, true, true);
        this.verticalScrollBar.render();
        this.horizontalScrollBar.render();
        this.renderPlaceholderMenu(mouseX, mouseY, partial);
        this.cancelButton.render(mouseX, mouseY, partial);
        this.doneButton.render(mouseX, mouseY, partial);
        this.renderMultilineNotSupportedNotification(mouseX, mouseY, partial);
        UIBase.renderScaledContextMenu(this.rightClickContextMenu);
        this.tickMouseHighlighting();
        this.title.func_150256_b().func_150227_a(Boolean.valueOf(this.boldTitle));
        AbstractGui.drawFormattedString(this.font, this.title, this.borderLeft, this.headerHeight / 2 - this.font.field_78288_b / 2, -1);
    }
    
    protected void renderMultilineNotSupportedNotification(final int mouseX, final int mouseY, final float partial) {
        final long now = System.currentTimeMillis();
        if (!this.multilineMode && this.multilineNotSupportedNotificationDisplayStart + 3000L >= now) {
            int a = 255;
            final int diff = (int)(this.multilineNotSupportedNotificationDisplayStart + 3000L - now);
            if (diff <= 1000) {
                final float f = diff / 1000.0f;
                a = Math.max(10, (int)(255.0f * f));
            }
            final Color c = new Color(this.multilineNotSupportedNotificationColor.getRed(), this.multilineNotSupportedNotificationColor.getGreen(), this.multilineNotSupportedNotificationColor.getBlue(), a);
            this.font.func_78276_b(Locals.localize("fancymenu.ui.text_editor.error.multiline_support", new String[0]), this.borderLeft, this.headerHeight - this.font.field_78288_b - 5, c.getRGB());
        }
    }
    
    protected void renderPlaceholderMenu(final int mouseX, final int mouseY, final float partial) {
        if (TextEditorScreen.showPlaceholderMenu) {
            if (this.getTotalPlaceholderEntriesWidth() <= this.placeholderMenuWidth) {
                this.horizontalScrollBarPlaceholderMenu.setScroll(0.0f);
            }
            if (this.getTotalPlaceholderEntriesHeight() <= this.getEditorAreaHeight()) {
                this.verticalScrollBarPlaceholderMenu.setScroll(0.0f);
            }
            Screen.fill(this.field_146294_l - this.borderRight - this.placeholderMenuWidth, this.getEditorAreaY(), this.field_146294_l - this.borderRight, this.getEditorAreaY() + this.getEditorAreaHeight(), this.editorAreaBackgroundColor.getRGB());
            final ScaledResolution res = new ScaledResolution(this.field_146297_k);
            final double scaleW = this.field_146297_k.field_71443_c / res.func_78327_c();
            final double scaleH = this.field_146297_k.field_71440_d / res.func_78324_d();
            final int sciBottom = this.field_146295_m - this.footerHeight;
            RenderSystem.enableScissor((int)((this.field_146294_l - this.borderRight - this.placeholderMenuWidth) * scaleW), (int)(this.field_146297_k.field_71440_d - sciBottom * scaleH), (int)(this.placeholderMenuWidth * scaleW), (int)(this.getEditorAreaHeight() * scaleH));
            final List<PlaceholderMenuEntry> entries = new ArrayList<PlaceholderMenuEntry>();
            entries.addAll(this.placeholderMenuEntries);
            int index = 0;
            for (final PlaceholderMenuEntry e : entries) {
                e.x = this.field_146294_l - this.borderRight - this.placeholderMenuWidth + this.getPlaceholderEntriesRenderOffsetX();
                e.y = this.getEditorAreaY() + this.placeholderMenuEntryHeight * index + this.getPlaceholderEntriesRenderOffsetY();
                e.render(mouseX, mouseY, partial);
                ++index;
            }
            RenderSystem.disableScissor();
            UIBase.renderBorder(this.field_146294_l - this.borderRight - this.placeholderMenuWidth - 1, this.headerHeight - 1, this.field_146294_l - this.borderRight, this.field_146295_m - this.footerHeight + 1, 1, this.editorAreaBorderColor, true, true, true, true);
            this.verticalScrollBarPlaceholderMenu.render();
            this.horizontalScrollBarPlaceholderMenu.render();
        }
        this.placeholderButton.render(mouseX, mouseY, partial);
    }
    
    public int getTotalPlaceholderEntriesHeight() {
        return this.placeholderMenuEntryHeight * this.placeholderMenuEntries.size();
    }
    
    public int getTotalPlaceholderEntriesWidth() {
        int i = this.placeholderMenuWidth;
        for (final PlaceholderMenuEntry e : this.placeholderMenuEntries) {
            if (e.getWidth() > i) {
                i = e.getWidth();
            }
        }
        return i;
    }
    
    public int getPlaceholderEntriesRenderOffsetX() {
        final int totalScrollWidth = Math.max(0, this.getTotalPlaceholderEntriesWidth() - this.placeholderMenuWidth);
        return -(int)(totalScrollWidth / 100.0f * (this.horizontalScrollBarPlaceholderMenu.getScroll() * 100.0f));
    }
    
    public int getPlaceholderEntriesRenderOffsetY() {
        final int totalScrollHeight = Math.max(0, this.getTotalPlaceholderEntriesHeight() - this.getEditorAreaHeight());
        return -(int)(totalScrollHeight / 100.0f * (this.verticalScrollBarPlaceholderMenu.getScroll() * 100.0f));
    }
    
    public void updatePlaceholderEntries(final String category, final boolean clearList, final boolean addBackButton) {
        if (clearList) {
            this.placeholderMenuEntries.clear();
        }
        final Map<String, List<Placeholder>> categories = this.getPlaceholdersOrderedByCategories();
        if (!categories.isEmpty()) {
            final List<Placeholder> otherCategory = categories.get(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]));
            if (otherCategory != null) {
                if (category == null) {
                    for (final Map.Entry<String, List<Placeholder>> m : categories.entrySet()) {
                        if (m.getValue() != otherCategory) {
                            final PlaceholderMenuEntry entry = new PlaceholderMenuEntry(this, (ITextComponent)Component.literal(m.getKey()), () -> this.updatePlaceholderEntries(m.getKey(), true, true));
                            entry.dotColor = this.placeholderEntryDotColorCategory;
                            entry.entryLabelColor = this.placeholderEntryLabelColor;
                            this.placeholderMenuEntries.add(entry);
                        }
                    }
                    this.updatePlaceholderEntries(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]), false, false);
                }
                else {
                    if (addBackButton) {
                        final PlaceholderMenuEntry backToCategoriesEntry = new PlaceholderMenuEntry(this, (ITextComponent)Component.literal(Locals.localize("fancymenu.ui.text_editor.placeholders.back_to_categories", new String[0])), () -> this.updatePlaceholderEntries(null, true, true));
                        backToCategoriesEntry.dotColor = this.placeholderEntryDotColorCategory;
                        backToCategoriesEntry.entryLabelColor = this.placeholderEntryBackToCategoriesLabelColor;
                        this.placeholderMenuEntries.add(backToCategoriesEntry);
                    }
                    final List<Placeholder> placeholders = categories.get(category);
                    if (placeholders != null) {
                        for (final Placeholder p : placeholders) {
                            final PlaceholderMenuEntry entry2 = new PlaceholderMenuEntry(this, (ITextComponent)Component.literal(p.getDisplayName()), () -> this.pasteText(p.getDefaultPlaceholderString().toString()));
                            final List<String> desc = p.getDescription();
                            if (desc != null) {
                                entry2.setDescription((String[])desc.toArray(new String[0]));
                            }
                            entry2.dotColor = this.placeholderEntryDotColorPlaceholder;
                            entry2.entryLabelColor = this.placeholderEntryLabelColor;
                            this.placeholderMenuEntries.add(entry2);
                        }
                    }
                }
                for (final PlaceholderMenuEntry e : this.placeholderMenuEntries) {
                    e.backgroundColorIdle = this.placeholderEntryBackgroundColorIdle;
                    e.backgroundColorHover = this.placeholderEntryBackgroundColorHover;
                }
                this.verticalScrollBarPlaceholderMenu.setScroll(0.0f);
                this.horizontalScrollBarPlaceholderMenu.setScroll(0.0f);
            }
        }
    }
    
    protected Map<String, List<Placeholder>> getPlaceholdersOrderedByCategories() {
        final Map<String, List<Placeholder>> categories = new LinkedHashMap<String, List<Placeholder>>();
        for (final Placeholder p : PlaceholderRegistry.getPlaceholdersList()) {
            String cat = p.getCategory();
            if (cat == null) {
                cat = Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]);
            }
            List<Placeholder> l = categories.get(cat);
            if (l == null) {
                l = new ArrayList<Placeholder>();
                categories.put(cat, l);
            }
            l.add(p);
        }
        final List<Placeholder> otherCategory = categories.get(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]));
        if (otherCategory != null) {
            categories.remove(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]));
            categories.put(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]), otherCategory);
        }
        return categories;
    }
    
    protected void renderLineNumberBackground(final int width) {
        Screen.fill(this.getEditorAreaX(), this.getEditorAreaY() - 1, this.getEditorAreaX() - width - 1, this.getEditorAreaY() + this.getEditorAreaHeight() + 1, this.sideBarColor.getRGB());
    }
    
    protected void renderLineNumber(final TextEditorLine line) {
        final String lineNumberString = "" + (line.lineIndex + 1);
        final int lineNumberWidth = this.font.func_78256_a(lineNumberString);
        this.font.func_78276_b(lineNumberString, this.getEditorAreaX() - 3 - lineNumberWidth, line.getY() + line.getHeight() / 2 - this.font.field_78288_b / 2, line.func_146206_l() ? this.lineNumberTextColorFocused.getRGB() : this.lineNumberTextColorNormal.getRGB());
    }
    
    protected void renderEditorAreaBackground() {
        Screen.fill(this.getEditorAreaX(), this.getEditorAreaY(), this.getEditorAreaX() + this.getEditorAreaWidth(), this.getEditorAreaY() + this.getEditorAreaHeight(), this.editorAreaBackgroundColor.getRGB());
    }
    
    protected void renderScreenBackground() {
        Screen.fill(0, 0, this.field_146294_l, this.field_146295_m, this.screenBackgroundColor.getRGB());
    }
    
    protected void tickMouseHighlighting() {
        if (!MouseInput.isLeftMouseDown()) {
            this.startHighlightLine = null;
            for (final TextEditorLine t : this.textFieldLines) {
                t.isInMouseHighlightingMode = false;
            }
            return;
        }
        if (this.isInMouseHighlightingMode()) {
            final int mX = MouseInput.getMouseX();
            final int mY = MouseInput.getMouseY();
            final float speedMult = 0.008f;
            if (mX < this.borderLeft) {
                final float f = Math.max(0.01f, (this.borderLeft - mX) * speedMult);
                this.horizontalScrollBar.setScroll(this.horizontalScrollBar.getScroll() - f);
            }
            else if (mX > this.getEditorAreaX() + this.getEditorAreaWidth()) {
                final float f = Math.max(0.01f, (mX - (this.getEditorAreaX() + this.getEditorAreaWidth())) * speedMult);
                this.horizontalScrollBar.setScroll(this.horizontalScrollBar.getScroll() + f);
            }
            if (mY < this.headerHeight) {
                final float f = Math.max(0.01f, (this.headerHeight - mY) * speedMult);
                this.verticalScrollBar.setScroll(this.verticalScrollBar.getScroll() - f);
            }
            else if (mY > this.field_146295_m - this.footerHeight) {
                final float f = Math.max(0.01f, (mY - (this.field_146295_m - this.footerHeight)) * speedMult);
                this.verticalScrollBar.setScroll(this.verticalScrollBar.getScroll() + f);
            }
        }
        if (!this.isMouseInsideEditorArea()) {
            return;
        }
        final TextEditorLine first = this.startHighlightLine;
        final TextEditorLine hovered = this.getHoveredLine();
        if (hovered != null && !hovered.func_146206_l() && first != null) {
            final int firstIndex = this.getLineIndex(first);
            final int hoveredIndex = this.getLineIndex(hovered);
            final boolean firstIsBeforeHovered = hoveredIndex > firstIndex;
            final boolean firstIsAfterHovered = hoveredIndex < firstIndex;
            if (first.isInMouseHighlightingMode) {
                if (firstIsAfterHovered) {
                    this.setFocusedLine(this.getLineIndex(hovered));
                    if (!hovered.isInMouseHighlightingMode) {
                        hovered.isInMouseHighlightingMode = true;
                        hovered.shiftPressed = false;
                        hovered.moveCursorTo(hovered.getValue().length());
                    }
                }
                else if (firstIsBeforeHovered) {
                    this.setFocusedLine(this.getLineIndex(hovered));
                    if (!hovered.isInMouseHighlightingMode) {
                        hovered.isInMouseHighlightingMode = true;
                        hovered.shiftPressed = false;
                        hovered.moveCursorTo(0);
                    }
                }
                else if (first == hovered) {
                    this.setFocusedLine(this.getLineIndex(first));
                }
            }
            final int startIndex = Math.min(hoveredIndex, firstIndex);
            final int endIndex = Math.max(hoveredIndex, firstIndex);
            int index = 0;
            for (final TextEditorLine t2 : this.textFieldLines) {
                if (t2 != hovered && t2 != first) {
                    if (index > startIndex && index < endIndex) {
                        if (firstIsAfterHovered) {
                            t2.func_146190_e(0);
                            t2.setHighlightPos(t2.getValue().length());
                        }
                        else if (firstIsBeforeHovered) {
                            t2.func_146190_e(t2.getValue().length());
                            t2.setHighlightPos(0);
                        }
                    }
                    else {
                        t2.shiftPressed = false;
                        t2.moveCursorTo(0);
                        t2.isInMouseHighlightingMode = false;
                    }
                }
                ++index;
            }
            this.startHighlightLineIndex = startIndex;
            this.endHighlightLineIndex = endIndex;
            if (first != hovered) {
                first.shiftPressed = true;
                if (firstIsAfterHovered) {
                    first.moveCursorTo(0);
                }
                else if (firstIsBeforeHovered) {
                    first.moveCursorTo(first.getValue().length());
                }
                first.shiftPressed = false;
            }
        }
        final TextEditorLine focused = this.getFocusedLine();
        if (focused != null && focused.isInMouseHighlightingMode) {
            if (this.startHighlightLineIndex == -1 && this.endHighlightLineIndex == -1) {
                this.startHighlightLineIndex = this.getLineIndex(focused);
                this.endHighlightLineIndex = this.startHighlightLineIndex;
            }
            int i = MathHelper.func_76141_d((float)MouseInput.getMouseX()) - focused.getX();
            if (focused.getAsAccessor().getBorderedFancyMenu()) {
                i -= 4;
            }
            final String s = this.font.func_78269_a(focused.getValue().substring(focused.getAsAccessor().getDisplayPosFancyMenu()), focused.getInnerWidth());
            focused.shiftPressed = true;
            focused.moveCursorTo(this.font.func_78269_a(s, i).length() + focused.getAsAccessor().getDisplayPosFancyMenu());
            focused.shiftPressed = false;
            if (focused.getAsAccessor().getHighlightPosFancyMenu() == focused.func_146198_h() && this.startHighlightLineIndex == this.endHighlightLineIndex) {
                this.resetHighlighting();
            }
        }
    }
    
    public void updateLines(final Consumer<TextEditorLine> doAfterEachLineUpdate) {
        try {
            int index = 0;
            for (final TextEditorLine line : this.textFieldLines) {
                line.lineIndex = index;
                line.setY(this.headerHeight + this.lineHeight * index + this.getLineRenderOffsetY());
                line.setX(this.borderLeft + this.getLineRenderOffsetX());
                line.setWidth(this.currentLineWidth);
                line.setHeight(this.lineHeight);
                line.getAsAccessor().setDisplayPosFancyMenu(0);
                if (doAfterEachLineUpdate != null) {
                    doAfterEachLineUpdate.accept(line);
                }
                ++index;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void updateCurrentLineWidth() {
        int longestTextWidth = 0;
        for (final TextEditorLine f : this.textFieldLines) {
            if (f.textWidth > longestTextWidth) {
                longestTextWidth = f.textWidth;
            }
        }
        this.currentLineWidth = longestTextWidth + 30;
    }
    
    public int getLineRenderOffsetX() {
        return -(int)(this.getTotalScrollWidth() / 100.0f * (this.horizontalScrollBar.getScroll() * 100.0f));
    }
    
    public int getLineRenderOffsetY() {
        return -(int)(this.getTotalScrollHeight() / 100.0f * (this.verticalScrollBar.getScroll() * 100.0f));
    }
    
    public int getTotalLineHeight() {
        return this.lineHeight * this.textFieldLines.size();
    }
    
    public TextEditorLine addLineAtIndex(final int index) {
        if (!this.multilineMode && this.getLineCount() > 0) {
            this.multilineNotSupportedNotificationDisplayStart = System.currentTimeMillis();
            return null;
        }
        final TextEditorLine f = new TextEditorLine(Minecraft.func_71410_x().field_71466_p, 0, 0, 50, this.lineHeight, false, this.characterFilter, this);
        f.setMaxLength(Integer.MAX_VALUE);
        if ((f.lineIndex = index) > 0) {
            final TextEditorLine before = this.getLine(index - 1);
            if (before != null) {
                f.setY(before.getY() + this.lineHeight);
            }
        }
        this.textFieldLines.add(index, f);
        return f;
    }
    
    public TextEditorLine addLine() {
        return this.addLineAtIndex(this.getLineCount());
    }
    
    public void removeLineAtIndex(final int index) {
        if (index < 1) {
            return;
        }
        if (index <= this.getLineCount() - 1) {
            this.textFieldLines.remove(index);
        }
    }
    
    public void removeLastLine() {
        this.removeLineAtIndex(this.getLineCount() - 1);
    }
    
    public int getLineCount() {
        return this.textFieldLines.size();
    }
    
    public TextEditorLine getLine(final int index) {
        return this.textFieldLines.get(index);
    }
    
    public void setFocusedLine(final int index) {
        if (index <= this.getLineCount() - 1) {
            for (final TextEditorLine f : this.textFieldLines) {
                f.func_146195_b(false);
            }
            this.getLine(index).func_146195_b(true);
        }
    }
    
    public int getFocusedLineIndex() {
        int index = 0;
        for (final TextEditorLine f : this.textFieldLines) {
            if (f.func_146206_l()) {
                return index;
            }
            ++index;
        }
        return -1;
    }
    
    public TextEditorLine getFocusedLine() {
        final int index = this.getFocusedLineIndex();
        if (index != -1) {
            return this.getLine(index);
        }
        return null;
    }
    
    public boolean isLineFocused() {
        return this.getFocusedLineIndex() > -1;
    }
    
    public TextEditorLine getLineAfter(final TextEditorLine line) {
        final int index = this.getLineIndex(line);
        if (index > -1 && index < this.getLineCount() - 1) {
            return this.getLine(index + 1);
        }
        return null;
    }
    
    public TextEditorLine getLineBefore(final TextEditorLine line) {
        final int index = this.getLineIndex(line);
        if (index > 0) {
            return this.getLine(index - 1);
        }
        return null;
    }
    
    public boolean isAtLeastOneLineInHighlightMode() {
        for (final TextEditorLine t : this.textFieldLines) {
            if (t.isInMouseHighlightingMode) {
                return true;
            }
        }
        return false;
    }
    
    public List<TextEditorLine> getLinesBetweenIndexes(int startIndex, int endIndex) {
        startIndex = Math.min(Math.max(startIndex, 0), this.textFieldLines.size() - 1);
        endIndex = Math.min(Math.max(endIndex, 0), this.textFieldLines.size() - 1);
        final List<TextEditorLine> l = new ArrayList<TextEditorLine>();
        l.addAll(this.textFieldLines.subList(startIndex, endIndex));
        if (!l.isEmpty()) {
            l.remove(0);
        }
        return l;
    }
    
    public TextEditorLine getHoveredLine() {
        for (final TextEditorLine t : this.textFieldLines) {
            if (t.isHovered()) {
                return t;
            }
        }
        return null;
    }
    
    public int getLineIndex(final TextEditorLine inputBox) {
        return this.textFieldLines.indexOf(inputBox);
    }
    
    public void goUpLine() {
        if (this.isLineFocused()) {
            final int current = Math.max(0, this.getFocusedLineIndex());
            if (current > 0) {
                final TextEditorLine currentLine = this.getLine(current);
                this.setFocusedLine(current - 1);
                if (currentLine != null) {
                    this.getFocusedLine().moveCursorTo(this.lastCursorPosSetByUser);
                }
            }
        }
    }
    
    public void goDownLine(final boolean isNewLine) {
        if (this.isLineFocused()) {
            final int current = Math.max(0, this.getFocusedLineIndex());
            if (isNewLine) {
                this.addLineAtIndex(current + 1);
            }
            final TextEditorLine currentLine = this.getLine(current);
            this.setFocusedLine(current + 1);
            if (currentLine != null) {
                final TextEditorLine nextLine = this.getFocusedLine();
                if (isNewLine) {
                    final String textBeforeCursor = currentLine.getValue().substring(0, currentLine.func_146198_h());
                    final String textAfterCursor = currentLine.getValue().substring(currentLine.func_146198_h());
                    currentLine.setValue(textBeforeCursor);
                    nextLine.setValue(textAfterCursor);
                    nextLine.moveCursorTo(0);
                    if (textBeforeCursor.startsWith(" ")) {
                        int spaces = 0;
                        for (final char c : textBeforeCursor.toCharArray()) {
                            if (!String.valueOf(c).equals(" ")) {
                                break;
                            }
                            ++spaces;
                        }
                        nextLine.setValue(textBeforeCursor.substring(0, spaces) + nextLine.getValue());
                        nextLine.moveCursorTo(spaces);
                    }
                }
                else {
                    nextLine.moveCursorTo(this.lastCursorPosSetByUser);
                }
            }
        }
    }
    
    public List<TextEditorLine> getCopyOfLines() {
        final List<TextEditorLine> l = new ArrayList<TextEditorLine>();
        for (final TextEditorLine t : this.textFieldLines) {
            final TextEditorLine n = new TextEditorLine(this.font, 0, 0, 0, 0, false, this.characterFilter, this);
            n.setValue(t.getValue());
            n.func_146195_b(t.func_146206_l());
            n.moveCursorTo(t.func_146198_h());
            l.add(n);
        }
        return l;
    }
    
    public boolean isTextHighlighted() {
        return this.startHighlightLineIndex != -1 && this.endHighlightLineIndex != -1;
    }
    
    public boolean isHighlightedTextHovered() {
        if (this.isTextHighlighted()) {
            final List<TextEditorLine> highlightedLines = new ArrayList<TextEditorLine>();
            if (this.endHighlightLineIndex <= this.getLineCount() - 1) {
                highlightedLines.addAll(this.textFieldLines.subList(this.startHighlightLineIndex, this.endHighlightLineIndex + 1));
            }
            for (final TextEditorLine t : highlightedLines) {
                if (t.isHighlightedHovered()) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public String getHighlightedText() {
        try {
            if (this.startHighlightLineIndex != -1 && this.endHighlightLineIndex != -1) {
                final List<TextEditorLine> lines = new ArrayList<TextEditorLine>();
                lines.add(this.getLine(this.startHighlightLineIndex));
                if (this.startHighlightLineIndex != this.endHighlightLineIndex) {
                    lines.addAll(this.getLinesBetweenIndexes(this.startHighlightLineIndex, this.endHighlightLineIndex));
                    lines.add(this.getLine(this.endHighlightLineIndex));
                }
                final StringBuilder s = new StringBuilder();
                boolean b = false;
                for (final TextEditorLine t : lines) {
                    if (b) {
                        s.append("\n");
                    }
                    s.append(t.getHighlighted());
                    b = true;
                }
                final String ret = s.toString();
                return ret;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return "";
    }
    
    public String cutHighlightedText() {
        final String highlighted = this.getHighlightedText();
        this.deleteHighlightedText();
        return highlighted;
    }
    
    public void deleteHighlightedText() {
        int linesRemoved = 0;
        try {
            if (this.startHighlightLineIndex != -1 && this.endHighlightLineIndex != -1) {
                if (this.startHighlightLineIndex == this.endHighlightLineIndex) {
                    this.getLine(this.startHighlightLineIndex).insertText("");
                }
                else {
                    final TextEditorLine start = this.getLine(this.startHighlightLineIndex);
                    start.insertText("");
                    final TextEditorLine end = this.getLine(this.endHighlightLineIndex);
                    end.insertText("");
                    if (this.endHighlightLineIndex - this.startHighlightLineIndex > 1) {
                        for (final TextEditorLine line : this.getLinesBetweenIndexes(this.startHighlightLineIndex, this.endHighlightLineIndex)) {
                            this.removeLineAtIndex(this.getLineIndex(line));
                            ++linesRemoved;
                        }
                    }
                    final String oldStartValue = start.getValue();
                    start.func_146190_e(start.getValue().length());
                    start.setHighlightPos(start.func_146198_h());
                    start.insertText(end.getValue());
                    start.func_146190_e(oldStartValue.length());
                    start.setHighlightPos(start.func_146198_h());
                    this.removeLineAtIndex(this.getLineIndex(end));
                    ++linesRemoved;
                    this.setFocusedLine(this.startHighlightLineIndex);
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        this.correctYScroll(-linesRemoved);
        this.resetHighlighting();
    }
    
    public void resetHighlighting() {
        this.startHighlightLineIndex = -1;
        this.endHighlightLineIndex = -1;
        for (final TextEditorLine t : this.textFieldLines) {
            t.setHighlightPos(t.func_146198_h());
        }
    }
    
    public boolean isInMouseHighlightingMode() {
        return MouseInput.isLeftMouseDown() && this.startHighlightLine != null;
    }
    
    public void pasteText(final String text) {
        try {
            if (text != null && !text.equals("")) {
                int addedLinesCount = 0;
                if (this.isTextHighlighted()) {
                    this.deleteHighlightedText();
                }
                if (!this.isLineFocused()) {
                    this.setFocusedLine(this.getLineCount() - 1);
                    this.getFocusedLine().moveCursorToEnd();
                }
                final TextEditorLine focusedLine = this.getFocusedLine();
                String textBeforeCursor = "";
                String textAfterCursor = "";
                if (focusedLine.getValue().length() > 0) {
                    textBeforeCursor = focusedLine.getValue().substring(0, focusedLine.func_146198_h());
                    if (focusedLine.func_146198_h() < focusedLine.getValue().length()) {
                        textAfterCursor = this.getFocusedLine().getValue().substring(focusedLine.func_146198_h(), focusedLine.getValue().length());
                    }
                }
                focusedLine.setValue(textBeforeCursor);
                focusedLine.func_146190_e(textBeforeCursor.length());
                String[] lines = { text };
                if (text.contains("\n")) {
                    lines = text.split("\n", -1);
                }
                if (!this.multilineMode && lines.length > 1) {
                    lines = new String[] { lines[0] };
                    this.multilineNotSupportedNotificationDisplayStart = System.currentTimeMillis();
                }
                Array.set(lines, lines.length - 1, lines[lines.length - 1] + textAfterCursor);
                if (lines.length == 1) {
                    this.getFocusedLine().insertText(lines[0]);
                }
                else if (lines.length > 1) {
                    int index = -1;
                    for (final String s : lines) {
                        if (index == -1) {
                            index = this.getFocusedLineIndex();
                        }
                        else {
                            this.addLineAtIndex(index);
                            ++addedLinesCount;
                        }
                        this.getLine(index).insertText(s);
                        ++index;
                    }
                    this.setFocusedLine(index - 1);
                    this.getFocusedLine().func_146190_e(Math.max(0, this.getFocusedLine().getValue().length() - textAfterCursor.length()));
                    this.getFocusedLine().setHighlightPos(this.getFocusedLine().func_146198_h());
                }
                this.correctYScroll(addedLinesCount);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        this.resetHighlighting();
    }
    
    public void setText(final String text) {
        final TextEditorLine t = this.getLine(0);
        this.textFieldLines.clear();
        this.textFieldLines.add(t);
        this.setFocusedLine(0);
        t.setValue("");
        t.moveCursorTo(0);
        this.pasteText(text);
        this.setFocusedLine(0);
        t.moveCursorTo(0);
        this.verticalScrollBar.setScroll(0.0f);
    }
    
    public String getText() {
        final StringBuilder s = new StringBuilder();
        boolean b = false;
        for (final TextEditorLine t : this.textFieldLines) {
            if (b) {
                s.append("\n");
            }
            s.append(t.getValue());
            b = true;
        }
        return s.toString();
    }
    
    public String getTextBeforeCursor() {
        if (!this.isLineFocused()) {
            return null;
        }
        final int focusedLineIndex = this.getFocusedLineIndex();
        final List<TextEditorLine> lines = new ArrayList<TextEditorLine>();
        if (focusedLineIndex == 0) {
            lines.add(this.getLine(0));
        }
        else if (focusedLineIndex > 0) {
            lines.addAll(this.textFieldLines.subList(0, focusedLineIndex + 1));
        }
        final TextEditorLine lastLine = lines.get(lines.size() - 1);
        final StringBuilder s = new StringBuilder();
        boolean b = false;
        for (final TextEditorLine t : lines) {
            if (b) {
                s.append("\n");
            }
            if (t != lastLine) {
                s.append(t.getValue());
            }
            else {
                s.append(t.getValue().substring(0, t.func_146198_h()));
            }
            b = true;
        }
        return s.toString();
    }
    
    public String getTextAfterCursor() {
        if (!this.isLineFocused()) {
            return null;
        }
        final int focusedLineIndex = this.getFocusedLineIndex();
        final List<TextEditorLine> lines = new ArrayList<TextEditorLine>();
        if (focusedLineIndex == this.getLineCount() - 1) {
            lines.add(this.getLine(this.getLineCount() - 1));
        }
        else if (focusedLineIndex < this.getLineCount() - 1) {
            lines.addAll(this.textFieldLines.subList(focusedLineIndex, this.getLineCount()));
        }
        final TextEditorLine firstLine = lines.get(0);
        final StringBuilder s = new StringBuilder();
        boolean b = false;
        for (final TextEditorLine t : lines) {
            if (b) {
                s.append("\n");
            }
            if (t != firstLine) {
                s.append(t.getValue());
            }
            else {
                s.append(t.getValue().substring(t.func_146198_h(), t.getValue().length()));
            }
            b = true;
        }
        return s.toString();
    }
    
    @Override
    public boolean charTyped(final char character, final int keyCode) {
        for (final TextEditorLine l : this.textFieldLines) {
            l.charTyped(character, keyCode);
        }
        return super.charTyped(character, keyCode);
    }
    
    public boolean keyPressed(final int keycode, final int i1, final int i2) {
        for (final TextEditorLine l : this.textFieldLines) {
            l.keyPressed(keycode, i1, i2);
        }
        if (keycode == 28) {
            if (!this.isInMouseHighlightingMode() && this.multilineMode && this.isLineFocused()) {
                this.resetHighlighting();
                this.goDownLine(true);
                this.correctYScroll(1);
            }
            if (!this.multilineMode) {
                this.multilineNotSupportedNotificationDisplayStart = System.currentTimeMillis();
            }
            return true;
        }
        if (keycode == 200) {
            if (!this.isInMouseHighlightingMode()) {
                this.resetHighlighting();
                this.goUpLine();
                this.correctYScroll(0);
            }
            return true;
        }
        if (keycode == 208) {
            if (!this.isInMouseHighlightingMode()) {
                this.resetHighlighting();
                this.goDownLine(false);
                this.correctYScroll(0);
            }
            return true;
        }
        if (keycode == 14) {
            if (!this.isInMouseHighlightingMode()) {
                if (this.isTextHighlighted()) {
                    this.deleteHighlightedText();
                }
                else if (this.isLineFocused()) {
                    final TextEditorLine focused = this.getFocusedLine();
                    focused.shiftPressed = false;
                    focused.deleteText(-1);
                    focused.shiftPressed = Screen.hasShiftDown();
                }
                this.resetHighlighting();
            }
            return true;
        }
        if (Screen.isCopy(keycode)) {
            Screen.func_146275_d(this.getHighlightedText());
            return true;
        }
        if (Screen.isPaste(keycode)) {
            this.pasteText(Screen.func_146277_j());
            return true;
        }
        if (Screen.isSelectAll(keycode)) {
            for (final TextEditorLine t : this.textFieldLines) {
                t.setHighlightPos(0);
                t.func_146190_e(t.getValue().length());
            }
            this.setFocusedLine(this.getLineCount() - 1);
            this.startHighlightLineIndex = 0;
            this.endHighlightLineIndex = this.getLineCount() - 1;
            return true;
        }
        if (Screen.isCut(keycode)) {
            Screen.func_146275_d(this.cutHighlightedText());
            this.resetHighlighting();
            return true;
        }
        if (keycode == 203 || keycode == 205) {
            this.resetHighlighting();
            return true;
        }
        return super.keyPressed(keycode, i1, i2);
    }
    
    @Override
    public boolean keyReleased(final int i1, final int i2, final int i3) {
        for (final TextEditorLine l : this.textFieldLines) {
            l.keyReleased(i1, i2, i3);
        }
        return super.keyReleased(i1, i2, i3);
    }
    
    @Override
    public boolean mouseClicked(final double mouseX, final double mouseY, final int button) {
        if (!this.isMouseInteractingWithGrabbers()) {
            for (final TextEditorLine l : this.textFieldLines) {
                l.mouseClicked(mouseX, mouseY, button);
            }
            if (this.isMouseInsideEditorArea()) {
                if (button == 1) {
                    this.rightClickContextMenu.closeMenu();
                }
                if (button == 0 || button == 1) {
                    final boolean isHighlightedHovered = this.isHighlightedTextHovered();
                    final TextEditorLine hoveredLine = this.getHoveredLine();
                    if (!this.rightClickContextMenu.isOpen()) {
                        if (button == 0 || !isHighlightedHovered) {
                            this.resetHighlighting();
                        }
                        if (hoveredLine == null) {
                            TextEditorLine focus = this.getLine(this.getLineCount() - 1);
                            for (final TextEditorLine t : this.textFieldLines) {
                                if (MouseInput.getMouseY() >= t.field_146210_g && MouseInput.getMouseY() <= t.field_146210_g + t.getHeight()) {
                                    focus = t;
                                    break;
                                }
                            }
                            this.setFocusedLine(this.getLineIndex(focus));
                            this.getFocusedLine().moveCursorToEnd();
                            this.correctYScroll(0);
                        }
                        else if (button == 1 && !isHighlightedHovered) {
                            this.setFocusedLine(this.getLineIndex(hoveredLine));
                            final String s = this.font.func_78269_a(hoveredLine.getValue().substring(hoveredLine.getAsAccessor().getDisplayPosFancyMenu()), hoveredLine.getInnerWidth());
                            hoveredLine.moveCursorTo(this.font.func_78269_a(s, MouseInput.getMouseX() - hoveredLine.getX()).length() + hoveredLine.getAsAccessor().getDisplayPosFancyMenu());
                        }
                    }
                    if (button == 1) {
                        this.updateRightClickContextMenu();
                        UIBase.openScaledContextMenuAtMouse(this.rightClickContextMenu);
                    }
                    else if (this.rightClickContextMenu.isOpen() && !this.rightClickContextMenu.isHovered()) {
                        this.rightClickContextMenu.closeMenu();
                        this.textFieldLines.forEach(line -> line.mouseClicked(mouseX, mouseY, button));
                        this.mouseClicked(mouseX, mouseY, button);
                    }
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
    
    @Override
    public void tick() {
        for (final TextEditorLine l : this.textFieldLines) {
            l.tick();
        }
        super.tick();
    }
    
    @Override
    public void onClose() {
        if (this.parentScreen != null) {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
        }
        else {
            super.onClose();
        }
        if (this.callback != null) {
            this.callback.accept(null);
        }
    }
    
    public boolean isMouseInteractingWithGrabbers() {
        return this.verticalScrollBar.isGrabberGrabbed() || this.verticalScrollBar.isGrabberHovered() || this.horizontalScrollBar.isGrabberGrabbed() || this.horizontalScrollBar.isGrabberHovered();
    }
    
    public boolean isMouseInteractingWithPlaceholderGrabbers() {
        return this.verticalScrollBarPlaceholderMenu.isGrabberGrabbed() || this.verticalScrollBarPlaceholderMenu.isGrabberHovered() || this.horizontalScrollBarPlaceholderMenu.isGrabberGrabbed() || this.horizontalScrollBarPlaceholderMenu.isGrabberHovered();
    }
    
    public int getEditBoxCursorX(final AdvancedTextField editBox) {
        try {
            final IMixinGuiTextField b = (IMixinGuiTextField)editBox;
            final String s = this.font.func_78269_a(editBox.getValue().substring(b.getDisplayPosFancyMenu()), editBox.getInnerWidth());
            final int j = editBox.func_146198_h() - b.getDisplayPosFancyMenu();
            final boolean flag = j >= 0 && j <= s.length();
            final boolean flag2 = editBox.func_146198_h() < editBox.getValue().length() || editBox.getValue().length() >= b.getMaxLengthFancyMenu();
            int j2;
            final int l = j2 = (b.getBorderedFancyMenu() ? (editBox.field_146209_f + 4) : editBox.field_146209_f);
            if (!s.isEmpty()) {
                final String s2 = flag ? s.substring(0, j) : s;
                j2 += this.font.func_78256_a(s2);
            }
            int k1 = j2;
            if (!flag) {
                k1 = ((j > 0) ? (l + editBox.func_146200_o()) : l);
            }
            else if (flag2) {
                k1 = j2 - 1;
                --j2;
            }
            return k1;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public void scrollToLine(final int lineIndex, final boolean bottom) {
        if (bottom) {
            this.scrollToLine(lineIndex, -Math.max(0, this.getEditorAreaHeight() - this.lineHeight));
        }
        else {
            this.scrollToLine(lineIndex, 0);
        }
    }
    
    public void scrollToLine(final int lineIndex, final int offset) {
        final int totalLineHeight = this.getTotalScrollHeight();
        float f = Math.max(0, (lineIndex + 1) * this.lineHeight - this.lineHeight) / (float)totalLineHeight;
        if (offset != 0) {
            if (offset > 0) {
                f += offset / (float)totalLineHeight;
            }
            else {
                f -= Math.abs(offset) / (float)totalLineHeight;
            }
        }
        this.verticalScrollBar.setScroll(f);
    }
    
    public int getTotalScrollHeight() {
        if (this.overriddenTotalScrollHeight != -1) {
            return this.overriddenTotalScrollHeight;
        }
        return this.getTotalLineHeight();
    }
    
    public int getTotalScrollWidth() {
        return this.currentLineWidth;
    }
    
    public void correctYScroll(final int lineCountOffsetAfterRemovingAdding) {
        if (this.isInMouseHighlightingMode() || !this.isLineFocused()) {
            return;
        }
        final int minY = this.getEditorAreaY();
        final int maxY = this.getEditorAreaY() + this.getEditorAreaHeight();
        final int currentLineY = this.getFocusedLine().getY();
        if (currentLineY < minY) {
            this.scrollToLine(this.getFocusedLineIndex(), false);
        }
        else if (currentLineY + this.lineHeight > maxY) {
            this.scrollToLine(this.getFocusedLineIndex(), true);
        }
        else if (lineCountOffsetAfterRemovingAdding != 0) {
            this.overriddenTotalScrollHeight = -1;
            final int removedAddedLineCount = Math.abs(lineCountOffsetAfterRemovingAdding);
            if (lineCountOffsetAfterRemovingAdding > 0) {
                this.overriddenTotalScrollHeight = this.getTotalScrollHeight() - this.lineHeight * removedAddedLineCount;
            }
            else if (lineCountOffsetAfterRemovingAdding < 0) {
                this.overriddenTotalScrollHeight = this.getTotalScrollHeight() + this.lineHeight * removedAddedLineCount;
            }
            this.updateLines(null);
            this.overriddenTotalScrollHeight = -1;
            final int diffToTop = Math.max(0, this.getFocusedLine().getY() - this.getEditorAreaY());
            this.scrollToLine(this.getFocusedLineIndex(), -diffToTop);
            this.correctYScroll(0);
        }
        if (this.getTotalLineHeight() <= this.getEditorAreaHeight()) {
            this.verticalScrollBar.setScroll(0.0f);
        }
    }
    
    public void correctXScroll(final TextEditorLine line) {
        if (this.isInMouseHighlightingMode()) {
            return;
        }
        if (this.isLineFocused() && this.getFocusedLine() == line) {
            final int oldX = line.field_146209_f;
            this.updateCurrentLineWidth();
            this.updateLines(null);
            final int newX = line.field_146209_f;
            final String oldValue = line.lastTickValue;
            final String newValue = line.getValue();
            int cursorWidth = 2;
            if (line.func_146198_h() >= newValue.length()) {
                cursorWidth = 6;
            }
            final int editorAreaCenterX = this.getEditorAreaX() + this.getEditorAreaWidth() / 2;
            int cursorX = this.getEditBoxCursorX(line);
            if (cursorX > editorAreaCenterX) {
                cursorX += cursorWidth + 5;
            }
            else if (cursorX < editorAreaCenterX) {
                cursorX -= cursorWidth + 5;
            }
            final int maxToRight = this.getEditorAreaX() + this.getEditorAreaWidth();
            final int maxToLeft = this.getEditorAreaX();
            final float currentScrollX = this.horizontalScrollBar.getScroll();
            final int currentLineW = this.getTotalScrollWidth();
            final boolean textGotDeleted = oldValue.length() > newValue.length();
            final boolean textGotAdded = oldValue.length() < newValue.length();
            if (cursorX > maxToRight) {
                final float f = (cursorX - maxToRight) / (float)currentLineW;
                this.horizontalScrollBar.setScroll(currentScrollX + f);
            }
            else if (cursorX < maxToLeft) {
                float f = (maxToLeft - cursorX) / (float)currentLineW;
                if (textGotDeleted) {
                    f = (maxToRight - maxToLeft) / (float)currentLineW;
                }
                this.horizontalScrollBar.setScroll(currentScrollX - f);
            }
            else if (textGotDeleted && oldX < newX) {
                final float f = (newX - oldX) / (float)currentLineW;
                this.horizontalScrollBar.setScroll(currentScrollX + f);
            }
            else if (textGotAdded && oldX > newX) {
                final float f = (oldX - newX) / (float)currentLineW;
                this.horizontalScrollBar.setScroll(currentScrollX - f);
            }
            if (line.func_146198_h() == 0) {
                this.horizontalScrollBar.setScroll(0.0f);
            }
        }
    }
    
    public boolean isMouseInsideEditorArea() {
        final int xStart = this.borderLeft;
        final int yStart = this.headerHeight;
        final int xEnd = this.getEditorAreaX() + this.getEditorAreaWidth();
        final int yEnd = this.field_146295_m - this.footerHeight;
        final int mX = MouseInput.getMouseX();
        final int mY = MouseInput.getMouseY();
        return mX >= xStart && mX <= xEnd && mY >= yStart && mY <= yEnd;
    }
    
    public int getEditorAreaWidth() {
        int i = this.field_146294_l - this.borderRight - this.borderLeft;
        if (TextEditorScreen.showPlaceholderMenu) {
            i = i - this.placeholderMenuWidth - 15;
        }
        return i;
    }
    
    public int getEditorAreaHeight() {
        return this.field_146295_m - this.footerHeight - this.headerHeight;
    }
    
    public int getEditorAreaX() {
        return this.borderLeft;
    }
    
    public int getEditorAreaY() {
        return this.headerHeight;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        TextEditorScreen.showPlaceholderMenu = false;
    }
    
    public static class PlaceholderMenuEntry extends UIBase
    {
        public TextEditorScreen parent;
        public final ITextComponent label;
        public Runnable clickAction;
        public int x;
        public int y;
        public final int labelWidth;
        public Color backgroundColorIdle;
        public Color backgroundColorHover;
        public Color dotColor;
        public Color entryLabelColor;
        public AdvancedButton buttonBase;
        public FontRenderer font;
        
        public PlaceholderMenuEntry(final TextEditorScreen parent, final ITextComponent label, final Runnable clickAction) {
            this.backgroundColorIdle = Color.GRAY;
            this.backgroundColorHover = Color.LIGHT_GRAY;
            this.dotColor = Color.BLUE;
            this.entryLabelColor = Color.WHITE;
            this.font = Minecraft.func_71410_x().field_71466_p;
            this.parent = parent;
            this.label = label;
            this.clickAction = clickAction;
            this.labelWidth = this.font.func_78256_a(this.label.func_150254_d());
            this.buttonBase = new AdvancedButton(0, 0, this.getWidth(), this.getHeight(), "", true, button -> this.clickAction.run()) {
                @Override
                public boolean isHovered() {
                    return !PlaceholderMenuEntry.this.parent.isMouseInteractingWithPlaceholderGrabbers() && super.isHovered();
                }
                
                @Override
                public void onClick(final double p_93371_, final double p_93372_) {
                    if (PlaceholderMenuEntry.this.parent.isMouseInteractingWithPlaceholderGrabbers()) {
                        return;
                    }
                    super.onClick(p_93371_, p_93372_);
                }
                
                @Override
                public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                    if (PlaceholderMenuEntry.this.parent.isMouseInteractingWithPlaceholderGrabbers()) {
                        this.field_146123_n = false;
                    }
                    super.render(p_93658_, p_93659_, p_93660_);
                }
            };
        }
        
        public void render(final int mouseX, final int mouseY, final float partial) {
            this.buttonBase.setBackgroundColor(this.backgroundColorIdle, this.backgroundColorHover, this.backgroundColorIdle, this.backgroundColorHover, 1);
            this.buttonBase.field_146128_h = this.x;
            this.buttonBase.field_146129_i = this.y;
            final int yCenter = this.y + this.getHeight() / 2;
            this.buttonBase.render(mouseX, mouseY, partial);
            UIBase.renderListingDot(this.x + 5, yCenter - 2, this.dotColor);
            AbstractGui.drawFormattedString(this.font, this.label, this.x + 5 + 4 + 3, yCenter - this.font.field_78288_b / 2, this.entryLabelColor.getRGB());
        }
        
        public int getWidth() {
            return Math.max(this.parent.placeholderMenuWidth, 12 + this.labelWidth + 5);
        }
        
        public int getHeight() {
            return this.parent.placeholderMenuEntryHeight;
        }
        
        public boolean isHovered() {
            return this.buttonBase.isHovered();
        }
        
        public void setDescription(final String... desc) {
            this.buttonBase.setDescription(desc);
        }
    }
}
