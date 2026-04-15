// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.loadingrequirement;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.Style;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.TextListScrollAreaEntry;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.ScrollAreaEntry;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import net.minecraft.client.gui.ScaledResolution;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.ConfirmationScreen;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementGroup;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.input.StringUtils;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementInstance;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.ScrollArea;
import java.util.function.Consumer;
import de.keksuccino.fancymenu.menu.loadingrequirement.v2.internal.LoadingRequirementContainer;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;

public class ManageRequirementsScreen extends Screen
{
    protected GuiScreen parentScreen;
    protected LoadingRequirementContainer container;
    protected Consumer<LoadingRequirementContainer> callback;
    protected ScrollArea requirementsScrollArea;
    protected AdvancedButton addRequirementButton;
    protected AdvancedButton addGroupButton;
    protected AdvancedButton editButton;
    protected AdvancedButton removeButton;
    protected AdvancedButton doneButton;
    
    public ManageRequirementsScreen(final GuiScreen parentScreen, final LoadingRequirementContainer container, final Consumer<LoadingRequirementContainer> callback) {
        super((ITextComponent)Component.literal(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.manage", new String[0])));
        this.requirementsScrollArea = new ScrollArea(0, 0, 0, 0);
        this.parentScreen = parentScreen;
        this.container = container;
        this.callback = callback;
        this.updateRequirementsScrollArea();
        (this.addRequirementButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.loading_requirement.screens.add_requirement", new String[0]), true, button -> {
            final BuildRequirementScreen s = new BuildRequirementScreen(this, this.container, null, call -> {
                if (call != null) {
                    this.container.addInstance(call);
                    this.updateRequirementsScrollArea();
                }
                return;
            });
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            return;
        })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.add_requirement.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.addRequirementButton);
        (this.addGroupButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.loading_requirement.screens.add_group", new String[0]), true, button -> {
            final BuildRequirementGroupScreen s2 = new BuildRequirementGroupScreen(this, this.container, null, call -> {
                if (call != null) {
                    this.container.addGroup(call);
                    this.updateRequirementsScrollArea();
                }
                return;
            });
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s2);
            return;
        })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.add_group.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.addGroupButton);
        UIBase.applyDefaultButtonSkinTo(this.editButton = new AdvancedButton(0, 0, 150, 20, "", true, button -> {
            Screen s3 = null;
            if (this.isInstanceSelected()) {
                s3 = new BuildRequirementScreen(this, this.container, this.getSelectedInstance(), call -> {
                    if (call != null) {
                        this.updateRequirementsScrollArea();
                    }
                    return;
                });
            }
            else if (this.isGroupSelected()) {
                s3 = new BuildRequirementGroupScreen(this, this.container, this.getSelectedGroup(), call -> {
                    if (call != null) {
                        this.updateRequirementsScrollArea();
                    }
                    return;
                });
            }
            if (s3 != null) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s3);
            }
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                final ManageRequirementsScreen s = ManageRequirementsScreen.this;
                if (!s.isInstanceSelected() && !s.isGroupSelected()) {
                    this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.edit.generic", new String[0]));
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.no_entry_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    if (s.isInstanceSelected()) {
                        this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.edit_requirement", new String[0]));
                    }
                    else {
                        this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.edit_group", new String[0]));
                    }
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.edit.desc", new String[0]), "%n%"));
                    this.field_146124_l = true;
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
        });
        UIBase.applyDefaultButtonSkinTo(this.removeButton = new AdvancedButton(0, 0, 150, 20, "", true, button -> {
            Screen s4 = null;
            if (this.isInstanceSelected()) {
                final LoadingRequirementInstance i = this.getSelectedInstance();
                s4 = new ConfirmationScreen(this, call -> {
                    if (call) {
                        this.container.removeInstance(i);
                        this.updateRequirementsScrollArea();
                    }
                    return;
                }, StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.remove_requirement.confirm", new String[0]), "%n%"));
            }
            else if (this.isGroupSelected()) {
                final LoadingRequirementGroup g = this.getSelectedGroup();
                s4 = new ConfirmationScreen(this, call -> {
                    if (call) {
                        this.container.removeGroup(g);
                        this.updateRequirementsScrollArea();
                    }
                    return;
                }, StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.remove_group.confirm", new String[0]), "%n%"));
            }
            if (s4 != null) {
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s4);
            }
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                final ManageRequirementsScreen s = ManageRequirementsScreen.this;
                if (!s.isInstanceSelected() && !s.isGroupSelected()) {
                    this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.remove.generic", new String[0]));
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.no_entry_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    if (s.isInstanceSelected()) {
                        this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.remove_requirement", new String[0]));
                    }
                    else {
                        this.setMessage(Locals.localize("fancymenu.editor.loading_requirement.screens.remove_group", new String[0]));
                    }
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.remove.desc", new String[0]), "%n%"));
                    this.field_146124_l = true;
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
        });
        UIBase.applyDefaultButtonSkinTo(this.doneButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.guicomponents.done", new String[0]), true, button -> {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            this.callback.accept(this.container);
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
        this.callback.accept(this.container);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partial) {
        Screen.fill(0, 0, this.field_146294_l, this.field_146295_m, UIBase.SCREEN_BACKGROUND_COLOR.getRGB());
        this.title.func_150256_b().func_150227_a(Boolean.valueOf(true));
        AbstractGui.drawFormattedString(this.font, this.title, 20, 20, -1);
        this.font.func_78276_b(Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.requirements_and_groups", new String[0]), 20, 50, -1);
        this.requirementsScrollArea.setWidth(this.field_146294_l - 20 - 150 - 20 - 20, true);
        this.requirementsScrollArea.setHeight(this.field_146295_m - 85, true);
        this.requirementsScrollArea.setX(20, true);
        this.requirementsScrollArea.setY(65, true);
        this.requirementsScrollArea.render(mouseX, mouseY, partial);
        this.doneButton.setX(this.field_146294_l - 20 - this.doneButton.getWidth());
        this.doneButton.setY(this.field_146295_m - 20 - 20);
        this.doneButton.render(mouseX, mouseY, partial);
        this.removeButton.setX(this.field_146294_l - 20 - this.removeButton.getWidth());
        this.removeButton.setY(this.doneButton.getY() - 15 - 20);
        this.removeButton.render(mouseX, mouseY, partial);
        this.editButton.setX(this.field_146294_l - 20 - this.editButton.getWidth());
        this.editButton.setY(this.removeButton.getY() - 5 - 20);
        this.editButton.render(mouseX, mouseY, partial);
        this.addGroupButton.setX(this.field_146294_l - 20 - this.addGroupButton.getWidth());
        this.addGroupButton.setY(this.editButton.getY() - 5 - 20);
        this.addGroupButton.render(mouseX, mouseY, partial);
        this.addRequirementButton.setX(this.field_146294_l - 20 - this.addRequirementButton.getWidth());
        this.addRequirementButton.setY(this.addGroupButton.getY() - 5 - 20);
        this.addRequirementButton.render(mouseX, mouseY, partial);
        super.render(mouseX, mouseY, partial);
    }
    
    protected LoadingRequirementInstance getSelectedInstance() {
        final ScrollAreaEntry e = this.requirementsScrollArea.getFocusedEntry();
        if (e instanceof RequirementInstanceEntry) {
            return ((RequirementInstanceEntry)e).instance;
        }
        return null;
    }
    
    protected boolean isInstanceSelected() {
        return this.getSelectedInstance() != null;
    }
    
    protected LoadingRequirementGroup getSelectedGroup() {
        final ScrollAreaEntry e = this.requirementsScrollArea.getFocusedEntry();
        if (e instanceof RequirementGroupEntry) {
            return ((RequirementGroupEntry)e).group;
        }
        return null;
    }
    
    protected boolean isGroupSelected() {
        return this.getSelectedGroup() != null;
    }
    
    protected void updateRequirementsScrollArea() {
        this.requirementsScrollArea.clearEntries();
        for (final LoadingRequirementGroup g : this.container.getGroups()) {
            final RequirementGroupEntry e = new RequirementGroupEntry(this.requirementsScrollArea, g);
            this.requirementsScrollArea.addEntry(e);
        }
        for (final LoadingRequirementInstance i : this.container.getInstances()) {
            final RequirementInstanceEntry e2 = new RequirementInstanceEntry(this.requirementsScrollArea, i, 14);
            this.requirementsScrollArea.addEntry(e2);
        }
    }
    
    public static class RequirementGroupEntry extends TextListScrollAreaEntry
    {
        public static final int HEADER_FOOTER_HEIGHT = 3;
        public LoadingRequirementGroup group;
        
        public RequirementGroupEntry(final ScrollArea parent, final LoadingRequirementGroup group) {
            super(parent, (ITextComponent)Component.literal(group.identifier).setStyle(new TextStyle().setColorRGB(RequirementGroupEntry.TEXT_COLOR_GRAY_1.getRGB())).append((ITextComponent)Component.literal(" (" + Locals.localize("fancymenu.editor.loading_requirement.screens.manage_screen.group.info", new String[] { "" + group.getInstances().size() }) + ")").setStyle(new TextStyle().setColorRGB(RequirementGroupEntry.TEXT_COLOR_GREY_4.getRGB()))), RequirementGroupEntry.LISTING_DOT_ORANGE, entry -> {});
            this.group = group;
            this.setHeight(this.getHeight() + 6);
        }
    }
    
    public static class RequirementInstanceEntry extends ScrollAreaEntry
    {
        public static final int HEADER_FOOTER_HEIGHT = 3;
        public LoadingRequirementInstance instance;
        public final int lineHeight;
        public FontRenderer font;
        private ITextComponent displayNameComponent;
        private ITextComponent modeComponent;
        private ITextComponent valueComponent;
        
        public RequirementInstanceEntry(final ScrollArea parent, final LoadingRequirementInstance instance, final int lineHeight) {
            super(parent, 100, 30);
            this.font = Minecraft.func_71410_x().field_71466_p;
            this.instance = instance;
            this.lineHeight = lineHeight;
            this.displayNameComponent = (ITextComponent)Component.literal(this.instance.requirement.getDisplayName()).setStyle(new TextStyle().setColorRGB(RequirementInstanceEntry.TEXT_COLOR_GRAY_1.getRGB()));
            final String modeString = (this.instance.mode == LoadingRequirementInstance.RequirementMode.IF) ? Locals.localize("fancymenu.editor.loading_requirement.screens.requirement.info.mode.normal", new String[0]) : Locals.localize("fancymenu.editor.loading_requirement.screens.requirement.info.mode.opposite", new String[0]);
            this.modeComponent = (ITextComponent)Component.literal(Locals.localize("fancymenu.editor.loading_requirement.screens.requirement.info.mode", new String[0]) + " ").setStyle(new TextStyle().setColorRGB(RequirementInstanceEntry.TEXT_COLOR_GRAY_1.getRGB())).append((ITextComponent)Component.literal(modeString).setStyle(new TextStyle().setColorRGB(RequirementInstanceEntry.TEXT_COLOR_GREY_4.getRGB())));
            final String valueString = (this.instance.value != null) ? this.instance.value : Locals.localize("fancymenu.editor.loading_requirement.screens.requirement.info.value.none", new String[0]);
            this.valueComponent = (ITextComponent)Component.literal(Locals.localize("fancymenu.editor.loading_requirement.screens.requirement.info.value", new String[0]) + " ").setStyle(new TextStyle().setColorRGB(RequirementInstanceEntry.TEXT_COLOR_GRAY_1.getRGB())).append((ITextComponent)Component.literal(valueString).setStyle(new TextStyle().setColorRGB(RequirementInstanceEntry.TEXT_COLOR_GREY_4.getRGB())));
            this.setWidth(this.calculateWidth());
            this.setHeight(lineHeight * 3 + 6);
        }
        
        @Override
        public void render(final int mouseX, final int mouseY, final float partial) {
            super.render(mouseX, mouseY, partial);
            final int centerYLine1 = this.getY() + 3 + this.lineHeight / 2;
            final int centerYLine2 = this.getY() + 3 + this.lineHeight / 2 * 3;
            final int centerYLine3 = this.getY() + 3 + this.lineHeight / 2 * 5;
            RenderSystem.func_179147_l();
            UIBase.renderListingDot(this.getX() + 5, centerYLine1 - 2, RequirementInstanceEntry.LISTING_DOT_RED);
            AbstractGui.drawFormattedString(this.font, this.displayNameComponent, this.getX() + 5 + 4 + 3, centerYLine1 - this.font.field_78288_b / 2, -1);
            UIBase.renderListingDot(this.getX() + 5 + 4 + 3, centerYLine2 - 2, RequirementInstanceEntry.LISTING_DOT_BLUE);
            AbstractGui.drawFormattedString(this.font, this.modeComponent, this.getX() + 5 + 4 + 3 + 4 + 3, centerYLine2 - this.font.field_78288_b / 2, -1);
            UIBase.renderListingDot(this.getX() + 5 + 4 + 3, centerYLine3 - 2, RequirementInstanceEntry.LISTING_DOT_BLUE);
            AbstractGui.drawFormattedString(this.font, this.valueComponent, this.getX() + 5 + 4 + 3 + 4 + 3, centerYLine3 - this.font.field_78288_b / 2, -1);
        }
        
        private int calculateWidth() {
            int w = 12 + this.font.func_78256_a(this.displayNameComponent.func_150254_d()) + 5;
            final int w2 = 19 + this.font.func_78256_a(this.modeComponent.func_150254_d()) + 5;
            final int w3 = 19 + this.font.func_78256_a(this.valueComponent.func_150254_d()) + 5;
            if (w2 > w) {
                w = w2;
            }
            if (w3 > w) {
                w = w3;
            }
            return w;
        }
        
        @Override
        public void onClick(final ScrollAreaEntry entry) {
        }
    }
}
