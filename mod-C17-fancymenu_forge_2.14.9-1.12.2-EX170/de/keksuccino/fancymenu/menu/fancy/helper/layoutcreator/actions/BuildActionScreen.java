// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.actions;

import net.minecraft.util.text.Style;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.TextListScrollAreaEntry;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionRegistry;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.TextScrollAreaEntry;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import net.minecraft.client.gui.ScaledResolution;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.input.StringUtils;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorFormattingRule;
import java.util.Collection;
import de.keksuccino.konkrete.input.CharacterFilter;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.TextEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.ScrollAreaEntry;
import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.ScrollArea;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;

public class BuildActionScreen extends Screen
{
    protected GuiScreen parentScreen;
    protected final ManageActionsScreen.ActionInstance instance;
    protected boolean isEdit;
    protected Consumer<ManageActionsScreen.ActionInstance> callback;
    protected ScrollArea actionsListScrollArea;
    protected ScrollArea actionDescriptionScrollArea;
    protected AdvancedButton editValueButton;
    protected AdvancedButton doneButton;
    protected AdvancedButton cancelButton;
    
    public BuildActionScreen(final GuiScreen parentScreen, final ManageActionsScreen.ActionInstance instanceToEdit, final Consumer<ManageActionsScreen.ActionInstance> callback) {
        super((ITextComponent)((instanceToEdit != null) ? Component.literal(Locals.localize("fancymenu.editor.action.screens.edit_action", new String[0])) : Component.literal(Locals.localize("fancymenu.editor.action.screens.add_action", new String[0]))));
        this.actionsListScrollArea = new ScrollArea(0, 0, 0, 0);
        this.actionDescriptionScrollArea = new ScrollArea(0, 0, 0, 0);
        this.parentScreen = parentScreen;
        this.instance = ((instanceToEdit != null) ? instanceToEdit : new ManageActionsScreen.ActionInstance(null, null));
        this.callback = callback;
        this.isEdit = (instanceToEdit != null);
        this.setContentOfActionsList();
        if (this.instance.action != null) {
            for (final ScrollAreaEntry e : this.actionsListScrollArea.getEntries()) {
                if (e instanceof ActionScrollEntry && ((ActionScrollEntry)e).action == this.instance.action) {
                    e.setFocused(true);
                    break;
                }
            }
        }
        UIBase.applyDefaultButtonSkinTo(this.editValueButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.action.screens.build_screen.edit_value", new String[0]), true, button -> {
            final TextEditorScreen s = new TextEditorScreen((ITextComponent)Component.literal(this.instance.action.getValueDescription()), this, null, call -> {
                if (call != null) {
                    this.instance.value = call;
                }
                return;
            });
            if (this.instance.action != null && this.instance.action.getValueFormattingRules() != null) {
                s.formattingRules.addAll(this.instance.action.getValueFormattingRules());
            }
            s.multilineMode = false;
            if (this.instance.value != null) {
                s.setText(this.instance.value);
            }
            else if (this.instance.action != null) {
                s.setText(this.instance.action.getValueExample());
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                final ButtonActionContainer b = BuildActionScreen.this.instance.action;
                if (b != null && !b.hasValue()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.build_screen.edit_value.desc.no_value", new String[0]), "%n%"));
                }
                else {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.build_screen.edit_value.desc.normal", new String[0]), "%n%"));
                }
                if (b == null || !b.hasValue()) {
                    this.field_146124_l = false;
                }
                else {
                    this.field_146124_l = true;
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
        });
        UIBase.applyDefaultButtonSkinTo(this.doneButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.guicomponents.done", new String[0]), true, button -> {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            this.callback.accept(this.instance);
            return;
        }) {
            @Override
            public void renderButton(final int mouseX, final int mouseY, final float partialTicks) {
                if (BuildActionScreen.this.instance.action == null) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.finish.no_action_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else if (BuildActionScreen.this.instance.value == null && BuildActionScreen.this.instance.action.hasValue()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.build_screen.finish.no_value_set", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    this.setDescription((String[])null);
                    this.field_146124_l = true;
                }
                super.renderButton(mouseX, mouseY, partialTicks);
            }
        });
        UIBase.applyDefaultButtonSkinTo(this.cancelButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.guicomponents.cancel", new String[0]), true, button -> {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            if (this.isEdit) {
                this.callback.accept(this.instance);
            }
            else {
                this.callback.accept(null);
            }
        }));
    }
    
    @Override
    protected void init() {
        if (this.parentScreen != null && this.parentScreen instanceof LayoutEditorScreen && ((LayoutEditorScreen)this.parentScreen).oriscale != -1) {
            Minecraft.func_71410_x().field_71474_y.field_74335_Z = ((LayoutEditorScreen)this.parentScreen).oriscale;
            ((LayoutEditorScreen)this.parentScreen).oriscale = -1;
            final ScaledResolution res = new ScaledResolution(Minecraft.func_71410_x());
            this.field_146294_l = res.func_78326_a();
            this.field_146295_m = res.func_78328_b();
        }
        super.init();
        this.setDescription(this.instance.action);
    }
    
    @Override
    public void onClose() {
        Minecraft.func_71410_x().func_147108_a(this.parentScreen);
        if (this.isEdit) {
            this.callback.accept(this.instance);
        }
        else {
            this.callback.accept(null);
        }
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partial) {
        Screen.fill(0, 0, this.field_146294_l, this.field_146295_m, UIBase.SCREEN_BACKGROUND_COLOR.getRGB());
        this.title.func_150256_b().func_150227_a(Boolean.valueOf(true));
        AbstractGui.drawFormattedString(this.font, this.title, 20, 20, -1);
        this.font.func_78276_b(Locals.localize("fancymenu.editor.action.screens.build_screen.available_actions", new String[0]), 20, 50, -1);
        this.actionsListScrollArea.setWidth(this.field_146294_l / 2 - 40, true);
        this.actionsListScrollArea.setHeight(this.field_146295_m - 85, true);
        this.actionsListScrollArea.setX(20, true);
        this.actionsListScrollArea.setY(65, true);
        this.actionsListScrollArea.render(mouseX, mouseY, partial);
        final String descLabelString = Locals.localize("fancymenu.editor.action.screens.build_screen.action_description", new String[0]);
        final int descLabelWidth = this.font.func_78256_a(descLabelString);
        this.font.func_78276_b(descLabelString, this.field_146294_l - 20 - descLabelWidth, 50, -1);
        this.actionDescriptionScrollArea.setWidth(this.field_146294_l / 2 - 40, true);
        this.actionDescriptionScrollArea.setHeight(Math.max(40, this.field_146295_m / 2 - 50 - 25), true);
        this.actionDescriptionScrollArea.setX(this.field_146294_l - 20 - this.actionDescriptionScrollArea.getWidthWithBorder(), true);
        this.actionDescriptionScrollArea.setY(65, true);
        this.actionDescriptionScrollArea.render(mouseX, mouseY, partial);
        this.doneButton.setX(this.field_146294_l - 20 - this.doneButton.getWidth());
        this.doneButton.setY(this.field_146295_m - 20 - 20);
        this.doneButton.render(mouseX, mouseY, partial);
        if (!this.isEdit) {
            this.cancelButton.setX(this.field_146294_l - 20 - this.cancelButton.getWidth());
            this.cancelButton.setY(this.doneButton.getY() - 5 - 20);
            this.cancelButton.render(mouseX, mouseY, partial);
        }
        else {
            this.cancelButton.field_146124_l = false;
        }
        this.editValueButton.setX(this.field_146294_l - 20 - this.editValueButton.getWidth());
        this.editValueButton.setY((this.isEdit ? this.doneButton.getY() : this.cancelButton.getY()) - 15 - 20);
        this.editValueButton.render(mouseX, mouseY, partial);
        super.render(mouseX, mouseY, partial);
    }
    
    protected void setDescription(final ButtonActionContainer action) {
        this.actionDescriptionScrollArea.clearEntries();
        if (action != null && action.getActionDescription() != null) {
            for (final String s : StringUtils.splitLines(action.getActionDescription(), "%n%")) {
                final TextScrollAreaEntry e = new TextScrollAreaEntry(this.actionDescriptionScrollArea, (ITextComponent)Component.literal(s), entry -> {});
                e.setFocusable(false);
                e.setBackgroundColorHover(e.getBackgroundColorIdle());
                e.setPlayClickSound(false);
                this.actionDescriptionScrollArea.addEntry(e);
            }
        }
    }
    
    protected void setContentOfActionsList() {
        this.actionsListScrollArea.clearEntries();
        for (final ButtonActionContainer c : ButtonActionRegistry.getActions()) {
            final ActionScrollEntry e = new ActionScrollEntry(this.actionsListScrollArea, c, entry -> this.setDescription(this.instance.action = c));
            this.actionsListScrollArea.addEntry(e);
        }
    }
    
    public static class ActionScrollEntry extends TextListScrollAreaEntry
    {
        public ButtonActionContainer action;
        
        public ActionScrollEntry(final ScrollArea parent, final ButtonActionContainer action, final Consumer<TextListScrollAreaEntry> onClick) {
            super(parent, (ITextComponent)Component.literal(action.getAction()).setStyle(new TextStyle().setColorRGB(ActionScrollEntry.TEXT_COLOR_GRAY_1.getRGB())), ActionScrollEntry.LISTING_DOT_BLUE, onClick);
            this.action = action;
        }
    }
}
