// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.loadingrequirement;

import java.awt.Color;
import java.util.LinkedHashMap;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.TextListScrollAreaEntry;
import net.minecraft.util.text.Style;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;
import java.util.List;
import java.util.Map;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirementRegistry;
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
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.LoadingRequirement;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.ScrollArea;
import java.util.function.Consumer;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementInstance;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;

public class BuildRequirementScreen extends Screen
{
    protected GuiScreen parentScreen;
    protected LoadingRequirementContainer parent;
    protected final LoadingRequirementInstance instance;
    protected boolean isEdit;
    protected Consumer<LoadingRequirementInstance> callback;
    protected ScrollArea requirementsListScrollArea;
    protected ScrollArea requirementDescriptionScrollArea;
    protected AdvancedButton requirementModeButton;
    protected AdvancedButton editValueButton;
    protected AdvancedButton doneButton;
    protected AdvancedButton cancelButton;
    
    public BuildRequirementScreen(final GuiScreen parentScreen, final LoadingRequirementContainer parent, final LoadingRequirementInstance instanceToEdit, final Consumer<LoadingRequirementInstance> callback) {
        super((ITextComponent)((instanceToEdit != null) ? Component.literal(Locals.localize("fancymenu.editor.loading_requirement.screens.edit_requirement", new String[0])) : Component.literal(Locals.localize("fancymenu.editor.loading_requirement.screens.add_requirement", new String[0]))));
        this.requirementsListScrollArea = new ScrollArea(0, 0, 0, 0);
        this.requirementDescriptionScrollArea = new ScrollArea(0, 0, 0, 0);
        this.parentScreen = parentScreen;
        this.parent = parent;
        this.instance = ((instanceToEdit != null) ? instanceToEdit : new LoadingRequirementInstance(null, null, LoadingRequirementInstance.RequirementMode.IF, parent));
        this.isEdit = (instanceToEdit != null);
        this.callback = callback;
        this.setContentOfRequirementsList(null);
        if (this.instance.requirement != null) {
            this.setContentOfRequirementsList(this.instance.requirement.getCategory());
            for (final ScrollAreaEntry e : this.requirementsListScrollArea.getEntries()) {
                if (e instanceof RequirementScrollEntry && ((RequirementScrollEntry)e).requirement == this.instance.requirement) {
                    e.setFocused(true);
                    break;
                }
            }
        }
        UIBase.applyDefaultButtonSkinTo(this.editValueButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.edit_value", new String[0]), true, button -> {
            final TextEditorScreen s = new TextEditorScreen(button.getMessage(), this, null, call -> {
                if (call != null) {
                    this.instance.value = call;
                }
                return;
            });
            if (this.instance.requirement != null && this.instance.requirement.getValueFormattingRules() != null) {
                s.formattingRules.addAll(this.instance.requirement.getValueFormattingRules());
            }
            s.multilineMode = false;
            if (this.instance.value != null) {
                s.setText(this.instance.value);
            }
            else if (this.instance.requirement != null) {
                s.setText(this.instance.requirement.getValuePreset());
            }
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                final LoadingRequirement r = BuildRequirementScreen.this.instance.requirement;
                if (r != null && !r.hasValue()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.edit_value.desc.no_value", new String[0]), "%n%"));
                }
                else {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.edit_value.desc.normal", new String[0]), "%n%"));
                }
                if (r == null || !r.hasValue()) {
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
                if (BuildRequirementScreen.this.instance.requirement == null) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.finish.desc.no_requirement_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else if (BuildRequirementScreen.this.instance.value == null && BuildRequirementScreen.this.instance.requirement.hasValue()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.finish.desc.no_value_set", new String[0]), "%n%"));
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
            return;
        }));
        (this.requirementModeButton = new AdvancedButton(0, 0, 150, 20, "", true, button -> {
            if (this.instance.mode == LoadingRequirementInstance.RequirementMode.IF) {
                this.instance.mode = LoadingRequirementInstance.RequirementMode.IF_NOT;
            }
            else {
                this.instance.mode = LoadingRequirementInstance.RequirementMode.IF;
            }
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                if (BuildRequirementScreen.this.instance.mode == LoadingRequirementInstance.RequirementMode.IF) {
                    this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.requirement_mode.normal", new String[0]));
                }
                else {
                    this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.requirement_mode.opposite", new String[0]));
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
        }).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.requirement_mode.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.requirementModeButton);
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
        this.setDescription(this.instance.requirement);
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
        this.font.func_78276_b(Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.available_requirements", new String[0]), 20, 50, -1);
        this.requirementsListScrollArea.setWidth(this.field_146294_l / 2 - 40, true);
        this.requirementsListScrollArea.setHeight(this.field_146295_m - 85, true);
        this.requirementsListScrollArea.setX(20, true);
        this.requirementsListScrollArea.setY(65, true);
        this.requirementsListScrollArea.render(mouseX, mouseY, partial);
        final String descLabelString = Locals.localize("fancymenu.editor.loading_requirement.screens.build_screen.requirement_description", new String[0]);
        final int descLabelWidth = this.font.func_78256_a(descLabelString);
        this.font.func_78276_b(descLabelString, this.field_146294_l - 20 - descLabelWidth, 50, -1);
        this.requirementDescriptionScrollArea.setWidth(this.field_146294_l / 2 - 40, true);
        this.requirementDescriptionScrollArea.setHeight(Math.max(40, this.field_146295_m / 2 - 50 - 25), true);
        this.requirementDescriptionScrollArea.setX(this.field_146294_l - 20 - this.requirementDescriptionScrollArea.getWidthWithBorder(), true);
        this.requirementDescriptionScrollArea.setY(65, true);
        this.requirementDescriptionScrollArea.render(mouseX, mouseY, partial);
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
        this.requirementModeButton.setX(this.field_146294_l - 20 - this.cancelButton.getWidth());
        this.requirementModeButton.setY(this.editValueButton.getY() - 5 - 20);
        this.requirementModeButton.render(mouseX, mouseY, partial);
        super.render(mouseX, mouseY, partial);
    }
    
    protected void setDescription(final LoadingRequirement requirement) {
        this.requirementDescriptionScrollArea.clearEntries();
        if (requirement != null && requirement.getDescription() != null) {
            for (final String s : requirement.getDescription()) {
                final TextScrollAreaEntry e = new TextScrollAreaEntry(this.requirementDescriptionScrollArea, (ITextComponent)Component.literal(s), entry -> {});
                e.setFocusable(false);
                e.setBackgroundColorHover(e.getBackgroundColorIdle());
                e.setPlayClickSound(false);
                this.requirementDescriptionScrollArea.addEntry(e);
            }
        }
    }
    
    protected void setContentOfRequirementsList(final String category) {
        this.requirementsListScrollArea.clearEntries();
        final LinkedHashMap<String, List<LoadingRequirement>> categories = LoadingRequirementRegistry.getRequirementsOrderedByCategories();
        if (category == null) {
            for (final Map.Entry<String, List<LoadingRequirement>> m : categories.entrySet()) {
                final ITextComponent label = (ITextComponent)Component.literal(m.getKey()).setStyle(new TextStyle().setColorRGB(UIBase.TEXT_COLOR_GRAY_1.getRGB()));
                final TextListScrollAreaEntry e = new TextListScrollAreaEntry(this.requirementsListScrollArea, label, UIBase.LISTING_DOT_RED, entry -> {
                    this.setContentOfRequirementsList(m.getKey());
                    this.setDescription(this.instance.requirement = null);
                    return;
                });
                e.setFocusable(false);
                this.requirementsListScrollArea.addEntry(e);
            }
            for (final LoadingRequirement r : LoadingRequirementRegistry.getRequirementsWithoutCategory()) {
                final ITextComponent label = (ITextComponent)Component.literal(r.getDisplayName()).setStyle(new TextStyle().setColorRGB(UIBase.TEXT_COLOR_GRAY_1.getRGB()));
                final RequirementScrollEntry e2 = new RequirementScrollEntry(this.requirementsListScrollArea, label, UIBase.LISTING_DOT_BLUE, entry -> this.setDescription(this.instance.requirement = r));
                e2.requirement = r;
                this.requirementsListScrollArea.addEntry(e2);
            }
        }
        else {
            final ITextComponent backLabel = (ITextComponent)Component.literal(Locals.localize("fancymenu.editor.loading_requirement.screens.lists.back", new String[0])).setStyle(new TextStyle().setColorRGB(UIBase.TEXT_COLOR_ORANGE_1.getRGB()));
            final TextListScrollAreaEntry backEntry = new TextListScrollAreaEntry(this.requirementsListScrollArea, backLabel, UIBase.LISTING_DOT_RED, entry -> {
                this.setContentOfRequirementsList(null);
                this.setDescription(this.instance.requirement = null);
                return;
            });
            backEntry.setFocusable(false);
            this.requirementsListScrollArea.addEntry(backEntry);
            final List<LoadingRequirement> l = categories.get(category);
            if (l != null) {
                for (final LoadingRequirement r2 : l) {
                    final ITextComponent label2 = (ITextComponent)Component.literal(r2.getDisplayName()).setStyle(new TextStyle().setColorRGB(UIBase.TEXT_COLOR_GRAY_1.getRGB()));
                    final LoadingRequirement r;
                    final RequirementScrollEntry e3 = new RequirementScrollEntry(this.requirementsListScrollArea, label2, UIBase.LISTING_DOT_BLUE, entry -> this.setDescription(this.instance.requirement = r));
                    e3.requirement = r2;
                    this.requirementsListScrollArea.addEntry(e3);
                }
            }
        }
    }
    
    public static class RequirementScrollEntry extends TextListScrollAreaEntry
    {
        public LoadingRequirement requirement;
        
        public RequirementScrollEntry(final ScrollArea parent, final ITextComponent text, final Color listDotColor, final Consumer<TextListScrollAreaEntry> onClick) {
            super(parent, text, listDotColor, onClick);
        }
    }
}
