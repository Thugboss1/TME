// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.actions;

import de.keksuccino.fancymenu.api.buttonaction.ButtonActionContainer;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import net.minecraft.util.text.Style;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import net.minecraft.client.gui.ScaledResolution;
import de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator.LayoutEditorScreen;
import java.util.Iterator;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.ConfirmationScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry.ScrollAreaEntry;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.input.StringUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedButton;
import java.util.function.Consumer;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.ScrollArea;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;

public class ManageActionsScreen extends Screen
{
    protected GuiScreen parentScreen;
    protected List<ActionInstance> instances;
    protected ScrollArea actionsScrollArea;
    protected Consumer<List<ActionInstance>> callback;
    protected AdvancedButton addActionButton;
    protected AdvancedButton moveUpButton;
    protected AdvancedButton moveDownButton;
    protected AdvancedButton editButton;
    protected AdvancedButton removeButton;
    protected AdvancedButton doneButton;
    
    public ManageActionsScreen(final GuiScreen parentScreen, final List<ActionInstance> instances, final Consumer<List<ActionInstance>> callback) {
        super((ITextComponent)Component.literal(Locals.localize("fancymenu.editor.action.screens.manage_screen.manage", new String[0])));
        this.actionsScrollArea = new ScrollArea(0, 0, 0, 0);
        this.parentScreen = parentScreen;
        this.callback = callback;
        this.instances = instances;
        this.updateActionInstanceScrollArea(false);
        (this.addActionButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.action.screens.add_action", new String[0]), true, button -> {
            final BuildActionScreen s = new BuildActionScreen(this, null, call -> {
                if (call != null) {
                    this.instances.add(call);
                    this.updateActionInstanceScrollArea(false);
                }
                return;
            });
            Minecraft.func_71410_x().func_147108_a((GuiScreen)s);
            return;
        })).setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.add_action.desc", new String[0]), "%n%"));
        UIBase.applyDefaultButtonSkinTo(this.addActionButton);
        UIBase.applyDefaultButtonSkinTo(this.moveUpButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.action.screens.move_action_up", new String[0]), true, button -> {
            if (this.isInstanceSelected()) {
                final ActionInstance selected = this.getSelectedInstance();
                final int index = this.instances.indexOf(selected);
                if (index > 0) {
                    this.instances.remove(selected);
                    this.instances.add(index - 1, selected);
                    this.updateActionInstanceScrollArea(true);
                    this.actionsScrollArea.getEntries().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final ScrollAreaEntry e = iterator.next();
                        if (e instanceof ActionInstanceEntry && ((ActionInstanceEntry)e).instance == selected) {
                            e.setFocused(true);
                            break;
                        }
                    }
                }
            }
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                final ManageActionsScreen s = ManageActionsScreen.this;
                if (!s.isInstanceSelected()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.finish.no_action_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.move_action_up.desc", new String[0]), "%n%"));
                    this.field_146124_l = true;
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
        });
        UIBase.applyDefaultButtonSkinTo(this.moveDownButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.action.screens.move_action_down", new String[0]), true, button -> {
            if (this.isInstanceSelected()) {
                final ActionInstance selected2 = this.getSelectedInstance();
                final int index2 = this.instances.indexOf(selected2);
                if (index2 >= 0 && index2 <= this.instances.size() - 2) {
                    this.instances.remove(selected2);
                    this.instances.add(index2 + 1, selected2);
                    this.updateActionInstanceScrollArea(true);
                    this.actionsScrollArea.getEntries().iterator();
                    final Iterator iterator2;
                    while (iterator2.hasNext()) {
                        final ScrollAreaEntry e2 = iterator2.next();
                        if (e2 instanceof ActionInstanceEntry && ((ActionInstanceEntry)e2).instance == selected2) {
                            e2.setFocused(true);
                            break;
                        }
                    }
                }
            }
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                final ManageActionsScreen s = ManageActionsScreen.this;
                if (!s.isInstanceSelected()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.finish.no_action_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.move_action_down.desc", new String[0]), "%n%"));
                    this.field_146124_l = true;
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
        });
        UIBase.applyDefaultButtonSkinTo(this.editButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.action.screens.edit_action", new String[0]), true, button -> {
            if (this.isInstanceSelected()) {
                final BuildActionScreen s2 = new BuildActionScreen(this, this.getSelectedInstance(), call -> this.updateActionInstanceScrollArea(false));
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s2);
            }
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                final ManageActionsScreen s = ManageActionsScreen.this;
                if (!s.isInstanceSelected()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.finish.no_action_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.edit_action.desc", new String[0]), "%n%"));
                    this.field_146124_l = true;
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
        });
        UIBase.applyDefaultButtonSkinTo(this.removeButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.editor.action.screens.remove_action", new String[0]), true, button -> {
            if (this.isInstanceSelected()) {
                final ActionInstance i = this.getSelectedInstance();
                final Screen s3 = new ConfirmationScreen(this, call -> {
                    if (call) {
                        this.instances.remove(i);
                        this.updateActionInstanceScrollArea(false);
                    }
                    return;
                }, StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.remove_action.confirm", new String[0]), "%n%"));
                Minecraft.func_71410_x().func_147108_a((GuiScreen)s3);
            }
            return;
        }) {
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                final ManageActionsScreen s = ManageActionsScreen.this;
                if (!s.isInstanceSelected()) {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.finish.no_action_selected", new String[0]), "%n%"));
                    this.field_146124_l = false;
                }
                else {
                    this.setDescription(StringUtils.splitLines(Locals.localize("fancymenu.editor.action.screens.remove_action.desc", new String[0]), "%n%"));
                    this.field_146124_l = true;
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
        });
        UIBase.applyDefaultButtonSkinTo(this.doneButton = new AdvancedButton(0, 0, 150, 20, Locals.localize("fancymenu.guicomponents.done", new String[0]), true, button -> {
            Minecraft.func_71410_x().func_147108_a(this.parentScreen);
            this.callback.accept(this.instances);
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
        this.callback.accept(this.instances);
    }
    
    @Override
    public void render(final int mouseX, final int mouseY, final float partial) {
        Screen.fill(0, 0, this.field_146294_l, this.field_146295_m, UIBase.SCREEN_BACKGROUND_COLOR.getRGB());
        this.title.func_150256_b().func_150227_a(Boolean.valueOf(true));
        AbstractGui.drawFormattedString(this.font, this.title, 20, 20, -1);
        this.font.func_78276_b(Locals.localize("fancymenu.editor.action.screens.manage_screen.actions", new String[0]), 20, 50, -1);
        this.actionsScrollArea.setWidth(this.field_146294_l - 20 - 150 - 20 - 20, true);
        this.actionsScrollArea.setHeight(this.field_146295_m - 85, true);
        this.actionsScrollArea.setX(20, true);
        this.actionsScrollArea.setY(65, true);
        this.actionsScrollArea.render(mouseX, mouseY, partial);
        this.doneButton.setX(this.field_146294_l - 20 - this.doneButton.getWidth());
        this.doneButton.setY(this.field_146295_m - 20 - 20);
        this.doneButton.render(mouseX, mouseY, partial);
        this.removeButton.setX(this.field_146294_l - 20 - this.removeButton.getWidth());
        this.removeButton.setY(this.doneButton.getY() - 15 - 20);
        this.removeButton.render(mouseX, mouseY, partial);
        this.editButton.setX(this.field_146294_l - 20 - this.editButton.getWidth());
        this.editButton.setY(this.removeButton.getY() - 5 - 20);
        this.editButton.render(mouseX, mouseY, partial);
        this.moveDownButton.setX(this.field_146294_l - 20 - this.moveDownButton.getWidth());
        this.moveDownButton.setY(this.editButton.getY() - 5 - 20);
        this.moveDownButton.render(mouseX, mouseY, partial);
        this.moveUpButton.setX(this.field_146294_l - 20 - this.moveUpButton.getWidth());
        this.moveUpButton.setY(this.moveDownButton.getY() - 5 - 20);
        this.moveUpButton.render(mouseX, mouseY, partial);
        this.addActionButton.setX(this.field_146294_l - 20 - this.addActionButton.getWidth());
        this.addActionButton.setY(this.moveUpButton.getY() - 5 - 20);
        this.addActionButton.render(mouseX, mouseY, partial);
        super.render(mouseX, mouseY, partial);
    }
    
    protected ActionInstance getSelectedInstance() {
        final ScrollAreaEntry e = this.actionsScrollArea.getFocusedEntry();
        if (e instanceof ActionInstanceEntry) {
            return ((ActionInstanceEntry)e).instance;
        }
        return null;
    }
    
    protected boolean isInstanceSelected() {
        return this.getSelectedInstance() != null;
    }
    
    protected void updateActionInstanceScrollArea(final boolean keepScroll) {
        final float oldScrollVertical = this.actionsScrollArea.verticalScrollBar.getScroll();
        final float oldScrollHorizontal = this.actionsScrollArea.horizontalScrollBar.getScroll();
        this.actionsScrollArea.clearEntries();
        for (final ActionInstance i : this.instances) {
            final ActionInstanceEntry e = new ActionInstanceEntry(this.actionsScrollArea, i, 14);
            this.actionsScrollArea.addEntry(e);
        }
        if (keepScroll) {
            this.actionsScrollArea.verticalScrollBar.setScroll(oldScrollVertical);
            this.actionsScrollArea.horizontalScrollBar.setScroll(oldScrollHorizontal);
        }
    }
    
    public static class ActionInstanceEntry extends ScrollAreaEntry
    {
        public static final int HEADER_FOOTER_HEIGHT = 3;
        public ActionInstance instance;
        public final int lineHeight;
        public FontRenderer font;
        private ITextComponent displayNameComponent;
        private ITextComponent valueComponent;
        
        public ActionInstanceEntry(final ScrollArea parent, final ActionInstance instance, final int lineHeight) {
            super(parent, 100, 30);
            this.font = Minecraft.func_71410_x().field_71466_p;
            this.instance = instance;
            this.lineHeight = lineHeight;
            this.displayNameComponent = (ITextComponent)Component.literal(this.instance.action.getAction()).setStyle(new TextStyle().setColorRGB(ActionInstanceEntry.TEXT_COLOR_GRAY_1.getRGB()));
            final String valueString = (this.instance.value != null && this.instance.action.hasValue()) ? this.instance.value : Locals.localize("fancymenu.editor.action.screens.manage_screen.info.value.none", new String[0]);
            this.valueComponent = (ITextComponent)Component.literal(Locals.localize("fancymenu.editor.action.screens.manage_screen.info.value", new String[0]) + " ").setStyle(new TextStyle().setColorRGB(ActionInstanceEntry.TEXT_COLOR_GRAY_1.getRGB())).append((ITextComponent)Component.literal(valueString).setStyle(new TextStyle().setColorRGB(ActionInstanceEntry.TEXT_COLOR_GREY_4.getRGB())));
            this.setWidth(this.calculateWidth());
            this.setHeight(lineHeight * 2 + 6);
        }
        
        @Override
        public void render(final int mouseX, final int mouseY, final float partial) {
            super.render(mouseX, mouseY, partial);
            final int centerYLine1 = this.getY() + 3 + this.lineHeight / 2;
            final int centerYLine2 = this.getY() + 3 + this.lineHeight / 2 * 3;
            RenderSystem.func_179147_l();
            UIBase.renderListingDot(this.getX() + 5, centerYLine1 - 2, ActionInstanceEntry.LISTING_DOT_RED);
            AbstractGui.drawFormattedString(this.font, this.displayNameComponent, this.getX() + 5 + 4 + 3, centerYLine1 - this.font.field_78288_b / 2, -1);
            UIBase.renderListingDot(this.getX() + 5 + 4 + 3, centerYLine2 - 2, ActionInstanceEntry.LISTING_DOT_BLUE);
            AbstractGui.drawFormattedString(this.font, this.valueComponent, this.getX() + 5 + 4 + 3 + 4 + 3, centerYLine2 - this.font.field_78288_b / 2, -1);
        }
        
        private int calculateWidth() {
            int w = 12 + this.font.func_78256_a(this.displayNameComponent.func_150254_d()) + 5;
            final int w2 = 19 + this.font.func_78256_a(this.valueComponent.func_150254_d()) + 5;
            if (w2 > w) {
                w = w2;
            }
            return w;
        }
        
        @Override
        public void onClick(final ScrollAreaEntry entry) {
        }
    }
    
    public static class ActionInstance
    {
        public ButtonActionContainer action;
        public String value;
        
        public ActionInstance(final ButtonActionContainer action, final String value) {
            this.action = action;
            this.value = value;
        }
    }
}
