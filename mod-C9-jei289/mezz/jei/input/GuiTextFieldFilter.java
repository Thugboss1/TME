// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

import java.util.LinkedList;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import mezz.jei.config.KeyBindings;
import mezz.jei.gui.ingredients.IIngredientListElement;
import java.awt.Color;
import mezz.jei.config.Config;
import java.awt.Rectangle;
import mezz.jei.Internal;
import net.minecraft.client.Minecraft;
import mezz.jei.gui.elements.DrawableNineSliceTexture;
import mezz.jei.ingredients.IngredientFilter;
import net.minecraftforge.fml.client.config.HoverChecker;
import java.util.List;
import net.minecraft.client.gui.GuiTextField;

public class GuiTextFieldFilter extends GuiTextField
{
    private static final int MAX_HISTORY = 100;
    private static final int maxSearchLength = 128;
    private static final List<String> history;
    private final HoverChecker hoverChecker;
    private final IngredientFilter ingredientFilter;
    private boolean previousKeyboardRepeatEnabled;
    private final DrawableNineSliceTexture background;
    private boolean isDrawing;
    
    public GuiTextFieldFilter(final int componentId, final IngredientFilter ingredientFilter) {
        super(componentId, Minecraft.func_71410_x().field_71466_p, 0, 0, 0, 0);
        this.isDrawing = false;
        this.func_146203_f(128);
        this.hoverChecker = new HoverChecker(0, 0, 0, 0, 0);
        this.ingredientFilter = ingredientFilter;
        this.background = Internal.getHelpers().getGuiHelper().getSearchBackground();
    }
    
    public void updateBounds(final Rectangle area) {
        this.field_146209_f = area.x;
        this.field_146210_g = area.y;
        this.field_146218_h = area.width;
        this.field_146219_i = area.height;
        this.hoverChecker.updateBounds(area.y, area.y + area.height, area.x, area.x + area.width);
        this.func_146199_i(this.func_146198_h());
    }
    
    public void update() {
        final String filterText = Config.getFilterText();
        if (!filterText.equals(this.func_146179_b())) {
            this.func_146180_a(filterText);
        }
        final List<IIngredientListElement> ingredientList = this.ingredientFilter.getIngredientList();
        if (ingredientList.size() == 0) {
            this.func_146193_g(Color.red.getRGB());
        }
        else {
            this.func_146193_g(Color.white.getRGB());
        }
    }
    
    public boolean func_146201_a(final char typedChar, final int keyCode) {
        boolean handled = super.func_146201_a(typedChar, keyCode);
        if (!handled && !GuiTextFieldFilter.history.isEmpty()) {
            if (keyCode == 200) {
                final String currentText = this.func_146179_b();
                int historyIndex = GuiTextFieldFilter.history.indexOf(currentText);
                if (historyIndex < 0) {
                    if (this.saveHistory()) {
                        historyIndex = GuiTextFieldFilter.history.size() - 1;
                    }
                    else {
                        historyIndex = GuiTextFieldFilter.history.size();
                    }
                }
                if (historyIndex > 0) {
                    final String historyString = GuiTextFieldFilter.history.get(historyIndex - 1);
                    this.func_146180_a(historyString);
                    handled = true;
                }
            }
            else if (keyCode == 208) {
                final String currentText = this.func_146179_b();
                final int historyIndex = GuiTextFieldFilter.history.indexOf(currentText);
                if (historyIndex >= 0) {
                    String historyString;
                    if (historyIndex + 1 < GuiTextFieldFilter.history.size()) {
                        historyString = GuiTextFieldFilter.history.get(historyIndex + 1);
                    }
                    else {
                        historyString = "";
                    }
                    this.func_146180_a(historyString);
                    handled = true;
                }
            }
            else if (KeyBindings.isEnterKey(keyCode)) {
                this.saveHistory();
            }
        }
        return handled;
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.hoverChecker.checkHover(mouseX, mouseY);
    }
    
    public boolean handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseButton == 1) {
            this.func_146180_a("");
            return Config.setFilterText("");
        }
        super.func_146192_a(mouseX, mouseY, mouseButton);
        return false;
    }
    
    public void func_146195_b(final boolean keyboardFocus) {
        final boolean previousFocus = this.func_146206_l();
        super.func_146195_b(keyboardFocus);
        if (previousFocus != keyboardFocus) {
            if (keyboardFocus) {
                this.previousKeyboardRepeatEnabled = Keyboard.areRepeatEventsEnabled();
                Keyboard.enableRepeatEvents(true);
            }
            else {
                Keyboard.enableRepeatEvents(this.previousKeyboardRepeatEnabled);
            }
            this.saveHistory();
        }
    }
    
    private boolean saveHistory() {
        final String text = this.func_146179_b();
        if (text.length() > 0) {
            GuiTextFieldFilter.history.remove(text);
            GuiTextFieldFilter.history.add(text);
            if (GuiTextFieldFilter.history.size() > 100) {
                GuiTextFieldFilter.history.remove(0);
            }
            return true;
        }
        return false;
    }
    
    public boolean func_146181_i() {
        if (this.isDrawing) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final Minecraft minecraft = Minecraft.func_71410_x();
            this.background.draw(minecraft, this.field_146209_f, this.field_146210_g, this.field_146218_h, this.field_146219_i);
        }
        return false;
    }
    
    public int func_146200_o() {
        return this.field_146218_h - 8;
    }
    
    public void func_146194_f() {
        this.isDrawing = true;
        super.func_146194_f();
        this.isDrawing = false;
    }
    
    static {
        history = new LinkedList<String>();
    }
}
