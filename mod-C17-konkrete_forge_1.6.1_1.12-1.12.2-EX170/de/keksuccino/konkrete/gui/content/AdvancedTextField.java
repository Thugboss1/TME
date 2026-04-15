// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content;

import de.keksuccino.konkrete.input.KeyboardData;
import java.lang.reflect.Field;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.math.MathUtils;
import javax.annotation.Nullable;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.gui.GuiTextField;

public class AdvancedTextField extends GuiTextField
{
    private int tick;
    private boolean handleSelf;
    private CharacterFilter filter;
    private boolean leftDown;
    
    public AdvancedTextField(final FontRenderer fontRenderer, final int x, final int y, final int width, final int height, final boolean handleSelf, @Nullable final CharacterFilter filter) {
        super(MathUtils.getRandomNumberInRange(50, 400), fontRenderer, x, y, width, height);
        this.tick = 0;
        this.leftDown = false;
        this.handleSelf = handleSelf;
        this.filter = filter;
        if (this.handleSelf) {
            KeyboardHandler.addKeyPressedListener(this::onKeyPress);
        }
    }
    
    public void func_146194_f() {
        super.func_146194_f();
        if (this.handleSelf) {
            this.func_146178_a();
            if (MouseInput.isLeftMouseDown() && !this.leftDown) {
                this.func_146192_a(MouseInput.getMouseX(), MouseInput.getMouseY(), 0);
                this.leftDown = true;
            }
            if (!MouseInput.isLeftMouseDown()) {
                this.leftDown = false;
            }
        }
    }
    
    public void func_146191_b(String textToWrite) {
        if (this.filter != null) {
            textToWrite = this.filter.filterForAllowedChars(textToWrite);
        }
        super.func_146191_b(textToWrite);
    }
    
    public boolean isHovered() {
        final int mouseX = MouseInput.getMouseX();
        final int mouseY = MouseInput.getMouseY();
        return mouseX >= this.field_146209_f && mouseX <= this.field_146209_f + this.field_146218_h && mouseY >= this.field_146210_g && mouseY <= this.field_146210_g + this.field_146219_i;
    }
    
    public boolean isEditable() {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)GuiTextField.class, "field_146226_p");
            return f.getBoolean(this);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean isLeftClicked() {
        return this.isHovered() && MouseInput.isLeftMouseDown();
    }
    
    public void onKeyPress(final KeyboardData d) {
        this.func_146201_a(d.typedChar, d.keycode);
    }
    
    @Deprecated
    public boolean isEnabled() {
        return this.isEditable();
    }
}
