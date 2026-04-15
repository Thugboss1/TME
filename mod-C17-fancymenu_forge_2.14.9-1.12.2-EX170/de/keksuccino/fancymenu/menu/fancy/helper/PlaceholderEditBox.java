// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import de.keksuccino.konkrete.gui.content.ContextMenu;
import java.util.Map;
import java.util.ArrayList;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderRegistry;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;
import java.util.List;
import java.util.LinkedHashMap;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.FMContextMenu;
import de.keksuccino.konkrete.gui.content.AdvancedImageButton;
import de.keksuccino.konkrete.gui.content.AdvancedTextField;

public class PlaceholderEditBox extends AdvancedTextField
{
    private AdvancedImageButton variableButton;
    public FMContextMenu variableMenu;
    public boolean renderContextMenu;
    private static final ResourceLocation VARIABLES_BUTTON_RESOURCE;
    
    public PlaceholderEditBox(final FontRenderer font, final int x, final int y, final int width, final int height, final boolean handleTextField, final CharacterFilter filter) {
        super(font, x, y, width, height, handleTextField, filter);
        this.renderContextMenu = true;
        this.func_146203_f(10000);
        (this.variableMenu = new FMContextMenu()).setAutoclose(true);
        this.variableButton = new AdvancedImageButton(0, 0, height, height, PlaceholderEditBox.VARIABLES_BUTTON_RESOURCE, true, press -> UIBase.openScaledContextMenuAtMouse(this.variableMenu));
        this.variableButton.ignoreBlockedInput = true;
        this.variableButton.setDescription(StringUtils.splitLines(Locals.localize("helper.ui.dynamicvariabletextfield.variables.desc", new String[0]), "%n%"));
        UIBase.colorizeButton((AdvancedButton)this.variableButton);
        this.variableMenu.setParentButton((AdvancedButton)this.variableButton);
        final Map<String, List<Placeholder>> categories = new LinkedHashMap<String, List<Placeholder>>();
        for (final Placeholder p : PlaceholderRegistry.getPlaceholdersList()) {
            String category = p.getCategory();
            if (category == null) {
                category = Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]);
            }
            List<Placeholder> l = categories.get(category);
            if (l == null) {
                l = new ArrayList<Placeholder>();
                categories.put(category, l);
            }
            l.add(p);
        }
        final List<Placeholder> otherCategory = categories.get(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]));
        if (otherCategory != null) {
            categories.remove(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]));
            categories.put(Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]), otherCategory);
        }
        for (final Map.Entry<String, List<Placeholder>> m : categories.entrySet()) {
            final FMContextMenu categoryMenu = new FMContextMenu();
            categoryMenu.setAutoclose(true);
            this.variableMenu.addChild((ContextMenu)categoryMenu);
            final AdvancedButton customCategoryButton = new AdvancedButton(0, 0, 0, 0, (String)m.getKey(), true, press -> {
                categoryMenu.setParentButton((AdvancedButton)press);
                categoryMenu.openMenuAt(0, press.field_146129_i);
            });
            this.variableMenu.addContent(customCategoryButton);
            for (final Placeholder p2 : m.getValue()) {
                final AdvancedButton customPlaceholder = new AdvancedButton(0, 0, 0, 0, p2.getDisplayName(), true, press -> this.func_146191_b(p2.getDefaultPlaceholderString().toString()));
                final List<String> desc = p2.getDescription();
                if (desc != null) {
                    customPlaceholder.setDescription((String[])desc.toArray(new String[0]));
                }
                categoryMenu.addContent(customPlaceholder);
            }
        }
    }
    
    public void func_146194_f() {
        if (this.variableButton != null) {
            this.variableButton.field_146120_f = this.field_146219_i;
            this.variableButton.field_146121_g = this.field_146219_i;
            super.func_146194_f();
            this.variableButton.field_146128_h = this.field_146209_f + this.field_146218_h + 5;
            this.variableButton.field_146129_i = this.field_146210_g;
            this.variableButton.func_191745_a(Minecraft.func_71410_x(), MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_184121_ak());
            if (this.renderContextMenu) {
                this.renderContextMenu();
            }
        }
    }
    
    public void renderContextMenu() {
        final float scale = UIBase.getUIScale();
        MouseInput.setRenderScale(scale);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(scale, scale, scale);
        if (this.variableMenu != null) {
            this.variableMenu.render(MouseInput.getMouseX(), MouseInput.getMouseY());
        }
        GlStateManager.func_179121_F();
        MouseInput.resetRenderScale();
    }
    
    static {
        VARIABLES_BUTTON_RESOURCE = new ResourceLocation("keksuccino", "add_btn.png");
    }
}
