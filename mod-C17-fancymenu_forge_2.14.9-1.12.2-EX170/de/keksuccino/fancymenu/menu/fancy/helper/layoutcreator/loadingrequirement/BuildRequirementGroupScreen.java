// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.loadingrequirement;

import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.ScrollAreaEntry;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import net.minecraft.client.gui.ScaledResolution;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.ConfirmationScreen;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementInstance;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.input.StringUtils;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedTextField;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.ScrollArea;
import java.util.function.Consumer;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementGroup;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;

public class BuildRequirementGroupScreen extends Screen
{
    protected GuiScreen parentScreen;
    protected LoadingRequirementContainer parent;
    protected LoadingRequirementGroup group;
    protected boolean isEdit;
    protected Consumer<LoadingRequirementGroup> callback;
    protected ScrollArea requirementsScrollArea;
    protected AdvancedButton groupModeButton;
    protected AdvancedButton addRequirementButton;
    protected AdvancedButton removeRequirementButton;
    protected AdvancedButton editRequirementButton;
    protected AdvancedButton doneButton;
    protected AdvancedButton cancelButton;
    protected AdvancedTextField groupIdentifierTextField;
    
    public BuildRequirementGroupScreen(final GuiScreen parentScreen, final LoadingRequirementContainer parent, final LoadingRequirementGroup groupToEdit, final Consumer<LoadingRequirementGroup> callback) {
        super((ITextComponent)((groupToEdit != null) ? Component.literal(Locals.localize("fancymenu.editor.loading_requirement.screens.edit_group", new String[0])) : Component.literal(Locals.localize("fancymenu.editor.loading_requirement.screens.add_group", new String[0]))));
        this.requirementsScrollArea = new ScrollArea(0, 0, 0, 0);
        this.parentScreen = parentScreen;
        this.parent = parent;
        this.group = ((groupToEdit != null) ? groupToEdit : new LoadingRequirementGroup("group_" + System.currentTimeMillis(), LoadingRequirementGroup.GroupMode.AND, parent));
        this.callback = callback;
        this.isEdit = (groupToEdit != null);
        this.updateRequirementsScrollArea();
        this.groupIdentifierTextField = new AdvancedTextField(Minecraft.func_71410_x().field_71466_p, 0, 0, 150, 20, true, CharacterFilter.getBasicFilenameCharacterFilter()) {
            @Override
            public void render(final int mouseX, final int mouseY, final float partial) {
                super.render(mouseX, mouseY, partial);
                BuildRequirementGroupScreen.this.group.identifier = this.getValue();
            }
        };
        if (this.group.identifier != null) {
            this.groupIdentifierTextField.setValue(this.group.identifier);
        }
        (this.groupModeButton = new AdvancedButton(0, 0, 150, 20, "", true, button -> {
            if (this.group.mode == LoadingRequirementGroup.GroupMode.AND) {
                this.group.mode = LoadingRequirementGroup.GroupMode.OR;
            }
            else {
                this.group.mode = LoadingRequirementGroup.GroupMode.AND;
            }
            return;
        }) {
            @Override
            public void render(final int mouseX, final int mouseY, final float partial) {
                if (BuildRequirementGroupScreen.this.group.mode == LoadingRequirementGroup.GroupMode.AND) {
                    this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.mode.and", new String[0]));
                }
                else {
                    this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.mode.or", new String[0]));
                }
                super.render(mouseX, mouseY, partial);
            }
        }).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.mode.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.groupModeButton);
        (this.addRequirementButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.loading_requirement.screens.add_requirement", new String[0]), true, button -> {
            final BuildRequirementScreen s = new BuildRequirementScreen(this, this.parent, null, call -> {
                if (call != null) {
                    this.group.addInstance(call);
                    this.updateRequirementsScrollArea();
                }
                return;
            });
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            return;
        })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.add_requirement.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.addRequirementButton);
        (this.editRequirementButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.loading_requirement.screens.edit_requirement", new String[0]), true, button -> {
            final LoadingRequirementInstance i = this.getSelectedInstance();
            if (i != null) {
                final BuildRequirementScreen s2 = new BuildRequirementScreen(this, this.parent, i, call -> {
                    if (call != null) {
                        this.updateRequirementsScrollArea();
                    }
                    return;
                });
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s2);
            }
            return;
        }) {
            @Override
            public void render(final int mouseX, final int mouseY, final float partial) {
                if (BuildRequirementGroupScreen.this.getSelectedInstance() == null) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.no_requirement_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    this.setDescription((String[])null);
                    this.field_146124_l = true;
                }
                super.render(mouseX, mouseY, partial);
            }
        }).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.edit_requirement.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.editRequirementButton);
        (this.removeRequirementButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.loading_requirement.screens.remove_requirement", new String[0]), true, button -> {
            final LoadingRequirementInstance j = this.getSelectedInstance();
            if (j != null) {
                final ConfirmationScreen s3 = new ConfirmationScreen(this, call -> {
                    if (call) {
                        this.group.removeInstance(i);
                        this.updateRequirementsScrollArea();
                    }
                    return;
                }, StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.remove_requirement.confirm", new String[0]), "%n%"));
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s3);
            }
            return;
        }) {
            @Override
            public void render(final int mouseX, final int mouseY, final float partial) {
                if (BuildRequirementGroupScreen.this.getSelectedInstance() == null) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.no_requirement_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    this.setDescription((String[])null);
                    this.field_146124_l = true;
                }
                super.render(mouseX, mouseY, partial);
            }
        }).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.remove_requirement.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.removeRequirementButton);
        UIBase.applyDefaultButtonSkinTo(this.doneButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.guicomponents.done", new String[0]), true, button -> {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            this.callback.accept(this.group);
            return;
        }) {
            @Override
            public void renderButton(final int mouseX, final int mouseY, final float partialTicks) {
                final BuildRequirementGroupScreen s = BuildRequirementGroupScreen.this;
                if (s.group.getInstances().isEmpty()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.finish.no_requirements_added", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else if (s.parent.getGroup(s.group.identifier) != null && s.parent.getGroup(s.group.identifier) != s.group) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.finish.identifier_already_used", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else if (s.group.identifier == null || s.group.identifier.replace(" ", "").length() == 0) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.finish.identifier_too_short", new String[0]), "%n%"));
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
                this.callback.accept(this.group);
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
    }
    
    @Override
    public void onClose() {
        Minecraft.func_71410_x().func_147108_a(this.parentScreen);
        if (this.isEdit) {
            this.callback.accept(this.group);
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
        this.font.func_78276_b(Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.group_requirements", new String[0]), 20, 50, -1);
        this.requirementsScrollArea.setWidth(this.field_146294_l - 20 - 150 - 20 - 20, true);
        this.requirementsScrollArea.setHeight(this.field_146295_m - 85, true);
        this.requirementsScrollArea.setX(20, true);
        this.requirementsScrollArea.setY(65, true);
        this.requirementsScrollArea.render(mouseX, mouseY, partial);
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
        this.removeRequirementButton.setX(this.field_146294_l - 20 - this.removeRequirementButton.getWidth());
        this.removeRequirementButton.setY((this.isEdit ? this.doneButton.getY() : this.cancelButton.getY()) - 15 - 20);
        this.removeRequirementButton.render(mouseX, mouseY, partial);
        this.editRequirementButton.setX(this.field_146294_l - 20 - this.editRequirementButton.getWidth());
        this.editRequirementButton.setY(this.removeRequirementButton.getY() - 5 - 20);
        this.editRequirementButton.render(mouseX, mouseY, partial);
        this.addRequirementButton.setX(this.field_146294_l - 20 - this.addRequirementButton.getWidth());
        this.addRequirementButton.setY(this.editRequirementButton.getY() - 5 - 20);
        this.addRequirementButton.render(mouseX, mouseY, partial);
        this.groupModeButton.setX(this.field_146294_l - 20 - this.groupModeButton.getWidth());
        this.groupModeButton.setY(this.addRequirementButton.getY() - 5 - 20);
        this.groupModeButton.render(mouseX, mouseY, partial);
        this.groupIdentifierTextField.setX(this.field_146294_l - 20 - this.groupIdentifierTextField.func_146200_o());
        this.groupIdentifierTextField.setY(this.groupModeButton.getY() - 15 - 20);
        this.groupIdentifierTextField.render(mouseX, mouseY, partial);
        final String idLabel = Locals.localize("fancymenu.editor.loading_requirement.screens.build_group_screen.group_identifier", new String[0]);
        final int idLabelWidth = this.font.func_78256_a(idLabel);
        this.font.func_78276_b(idLabel, this.field_146294_l - 20 - idLabelWidth, this.groupIdentifierTextField.getY() - 15, -1);
        super.render(mouseX, mouseY, partial);
    }
    
    protected LoadingRequirementInstance getSelectedInstance() {
        final ScrollAreaEntry e = this.requirementsScrollArea.getFocusedEntry();
        if (e instanceof ManageRequirementsScreen.RequirementInstanceEntry) {
            return ((ManageRequirementsScreen.RequirementInstanceEntry)e).instance;
        }
        return null;
    }
    
    protected void updateRequirementsScrollArea() {
        this.requirementsScrollArea.clearEntries();
        for (final LoadingRequirementInstance i : this.group.getInstances()) {
            final ManageRequirementsScreen.RequirementInstanceEntry e = new ManageRequirementsScreen.RequirementInstanceEntry(this.requirementsScrollArea, i, 14);
            this.requirementsScrollArea.addEntry(e);
        }
    }
}
