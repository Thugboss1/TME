// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget;

import de.keksuccino.fancymenu.mixin.client.IMixinGuiTextField;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.Screen;
import net.minecraft.util.math.MathHelper;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.SharedConstants;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.MouseInput;
import javax.annotation.Nullable;
import de.keksuccino.konkrete.input.CharacterFilter;
import net.minecraft.client.gui.FontRenderer;

public class AdvancedTextField extends de.keksuccino.konkrete.gui.content.AdvancedTextField
{
    public boolean shiftPressed;
    protected final FontRenderer font;
    protected final CharacterFilter filter;
    
    public AdvancedTextField(final FontRenderer fontRenderer, final int x, final int y, final int width, final int height, final boolean handleSelf, @Nullable final CharacterFilter filter) {
        super(fontRenderer, x, y, width, height, handleSelf, filter);
        this.shiftPressed = false;
        this.font = fontRenderer;
        this.filter = filter;
    }
    
    public String getValue() {
        return super.func_146179_b();
    }
    
    @Deprecated
    public final String func_146179_b() {
        return this.getValue();
    }
    
    public void setValue(final String value) {
        super.func_146180_a(value);
    }
    
    @Deprecated
    public final void func_146180_a(final String textIn) {
        this.setValue(textIn);
    }
    
    public void render(final int mouseX, final int mouseY, final float partial) {
        this.renderButton(mouseX, mouseY, partial);
    }
    
    public void renderButton(final int mouseX, final int mouseY, final float partial) {
        super.func_146194_f();
    }
    
    @Deprecated
    public final void func_146194_f() {
        this.render(MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_184121_ak());
    }
    
    public void tick() {
        super.func_146178_a();
    }
    
    @Deprecated
    public final void func_146178_a() {
        this.tick();
    }
    
    public void setTextColorUneditable(final int color) {
        super.func_146204_h(color);
    }
    
    @Deprecated
    public final void func_146204_h(final int color) {
        this.setTextColorUneditable(color);
    }
    
    public boolean isVisible() {
        return super.func_146176_q();
    }
    
    @Deprecated
    public final boolean func_146176_q() {
        return this.isVisible();
    }
    
    public void setMaxLength(final int i) {
        super.func_146203_f(i);
    }
    
    @Deprecated
    public final void func_146203_f(final int length) {
        this.setMaxLength(length);
    }
    
    public int getMaxLength() {
        return super.func_146208_g();
    }
    
    @Deprecated
    public final int func_146208_g() {
        return this.getMaxLength();
    }
    
    public void setX(final int x) {
        this.field_146209_f = x;
    }
    
    public int getX() {
        return this.field_146209_f;
    }
    
    public void setY(final int y) {
        this.field_146210_g = y;
    }
    
    public int getY() {
        return this.field_146210_g;
    }
    
    public void setWidth(final int width) {
        this.field_146218_h = width;
    }
    
    public int func_146200_o() {
        return this.field_146218_h;
    }
    
    public void setHeight(final int height) {
        this.field_146219_i = height;
    }
    
    public int getHeight() {
        return this.field_146219_i;
    }
    
    public int getInnerWidth() {
        return this.isBordered() ? (this.field_146218_h - 8) : this.field_146218_h;
    }
    
    public boolean isBordered() {
        return super.func_146181_i();
    }
    
    @Deprecated
    public final boolean func_146181_i() {
        return this.isBordered();
    }
    
    public void setBordered(final boolean bordered) {
        super.func_146185_a(bordered);
    }
    
    public boolean canConsumeInput() {
        return this.isVisible() && this.func_146206_l() && this.isEditable();
    }
    
    @Deprecated
    public final void func_146185_a(final boolean enableBackgroundDrawingIn) {
        this.setBordered(enableBackgroundDrawingIn);
    }
    
    public String getHighlighted() {
        return super.func_146207_c();
    }
    
    @Deprecated
    public final String func_146207_c() {
        return this.getHighlighted();
    }
    
    public void insertText(String text) {
        if (this.filter != null) {
            text = this.filter.filterForAllowedChars(text);
        }
        final int i = (this.func_146198_h() < this.getAccessor().getHighlightPosFancyMenu()) ? this.func_146198_h() : this.getAccessor().getHighlightPosFancyMenu();
        final int j = (this.func_146198_h() < this.getAccessor().getHighlightPosFancyMenu()) ? this.getAccessor().getHighlightPosFancyMenu() : this.func_146198_h();
        final int k = this.getMaxLength() - this.getValue().length() - (i - j);
        String s = SharedConstants.filterText(text);
        int l = s.length();
        if (k < l) {
            s = s.substring(0, k);
            l = k;
        }
        final String s2 = new StringBuilder(this.getValue()).replace(i, j, s).toString();
        if (this.getAccessor().getValidatorFancyMenu().apply((Object)s2)) {
            this.getAccessor().setValueFieldFancyMenu(s2);
            this.func_146190_e(i + l);
            this.setHighlightPos(this.func_146198_h());
        }
    }
    
    @Deprecated
    public final void func_146191_b(final String textToWrite) {
        this.insertText(textToWrite);
    }
    
    public void moveCursorToEnd() {
        super.func_146202_e();
    }
    
    @Deprecated
    public final void func_146202_e() {
        this.moveCursorToEnd();
    }
    
    public void moveCursorToStart() {
        super.func_146196_d();
    }
    
    @Deprecated
    public final void func_146196_d() {
        this.moveCursorToStart();
    }
    
    public void setHighlightPos(final int pos) {
        final int i = this.getValue().length();
        this.getAccessor().setHighlightPosFancyMenu(MathHelper.func_76125_a(pos, 0, i));
        if (this.font != null) {
            if (this.getAccessor().getDisplayPosFancyMenu() > i) {
                this.getAccessor().setDisplayPosFancyMenu(i);
            }
            final int j = this.getInnerWidth();
            final String s = this.font.func_78269_a(this.getValue().substring(this.getAccessor().getDisplayPosFancyMenu()), j);
            final int k = s.length() + this.getAccessor().getDisplayPosFancyMenu();
            if (this.getAccessor().getHighlightPosFancyMenu() == this.getAccessor().getDisplayPosFancyMenu()) {
                this.getAccessor().setDisplayPosFancyMenu(this.getAccessor().getDisplayPosFancyMenu() - this.font.func_78262_a(this.getValue(), j, true).length());
            }
            if (this.getAccessor().getHighlightPosFancyMenu() > k) {
                this.getAccessor().setDisplayPosFancyMenu(this.getAccessor().getDisplayPosFancyMenu() + this.getAccessor().getHighlightPosFancyMenu() - k);
            }
            else if (this.getAccessor().getHighlightPosFancyMenu() <= this.getAccessor().getDisplayPosFancyMenu()) {
                this.getAccessor().setDisplayPosFancyMenu(this.getAccessor().getDisplayPosFancyMenu() - (this.getAccessor().getDisplayPosFancyMenu() - this.getAccessor().getHighlightPosFancyMenu()));
            }
            this.getAccessor().setDisplayPosFancyMenu(MathHelper.func_76125_a(this.getAccessor().getDisplayPosFancyMenu(), 0, i));
        }
    }
    
    @Deprecated
    public final void func_146199_i(final int position) {
        this.setHighlightPos(position);
    }
    
    public int getWordPosition(final int i) {
        return super.func_146187_c(i);
    }
    
    @Deprecated
    public final int func_146187_c(final int numWords) {
        return this.getWordPosition(numWords);
    }
    
    public void deleteChars(final int i) {
        super.func_146175_b(i);
    }
    
    @Deprecated
    public final void func_146175_b(final int num) {
        this.deleteChars(num);
    }
    
    public void deleteText(final int i) {
        if (Screen.hasControlDown()) {
            this.func_146177_a(i);
        }
        else {
            this.deleteChars(i);
        }
    }
    
    public void moveCursorTo(final int i) {
        this.func_146190_e(i);
        if (!this.shiftPressed) {
            this.setHighlightPos(this.func_146198_h());
        }
    }
    
    public void func_146190_e(final int pos) {
        this.getAccessor().setCursorPositionFieldFancyMenu(MathHelper.func_76125_a(pos, 0, this.getValue().length()));
    }
    
    public void moveCursor(final int by) {
        super.func_146182_d(by);
    }
    
    @Deprecated
    public final void func_146182_d(final int num) {
        this.moveCursor(num);
    }
    
    public boolean keyPressed(final int keycode, final int i1, final int i2) {
        if (!this.canConsumeInput()) {
            return false;
        }
        this.shiftPressed = Screen.hasShiftDown();
        if (Screen.isSelectAll(keycode)) {
            this.moveCursorToEnd();
            this.setHighlightPos(0);
            return true;
        }
        if (Screen.isCopy(keycode)) {
            Screen.func_146275_d(this.getHighlighted());
            return true;
        }
        if (Screen.isPaste(keycode)) {
            if (this.isEditable()) {
                this.insertText(Screen.func_146277_j());
            }
            return true;
        }
        if (Screen.isCut(keycode)) {
            Screen.func_146275_d(this.getHighlighted());
            if (this.isEditable()) {
                this.insertText("");
            }
            return true;
        }
        switch (keycode) {
            case 14: {
                if (this.isEditable()) {
                    this.shiftPressed = false;
                    this.deleteText(-1);
                    this.shiftPressed = Screen.hasShiftDown();
                }
                return true;
            }
            default: {
                return false;
            }
            case 211: {
                if (this.isEditable()) {
                    this.shiftPressed = false;
                    this.deleteText(1);
                    this.shiftPressed = Screen.hasShiftDown();
                }
                return true;
            }
            case 205: {
                if (Screen.hasControlDown()) {
                    this.moveCursorTo(this.getWordPosition(1));
                }
                else {
                    this.moveCursor(1);
                }
                return true;
            }
            case 203: {
                if (Screen.hasControlDown()) {
                    this.moveCursorTo(this.getWordPosition(-1));
                }
                else {
                    this.moveCursor(-1);
                }
                return true;
            }
            case 199: {
                this.moveCursorToStart();
                return true;
            }
            case 207: {
                this.moveCursorToEnd();
                return true;
            }
        }
    }
    
    public boolean keyReleased(final int button, final int i2, final int i3) {
        return false;
    }
    
    public boolean charTyped(final char character, final int i1) {
        if (!this.canConsumeInput()) {
            return false;
        }
        if (SharedConstants.isAllowedChatCharacter(character)) {
            if (this.isEditable()) {
                this.insertText(Character.toString(character));
            }
            return true;
        }
        return false;
    }
    
    @Deprecated
    public final boolean func_146201_a(final char typedChar, final int keyCode) {
        this.keyPressed(keyCode, 0, 0);
        this.charTyped(typedChar, keyCode);
        return false;
    }
    
    public boolean mouseClicked(final double mouseX, final double mouseY, final int mouseButton) {
        return super.func_146192_a((int)mouseX, (int)mouseY, mouseButton);
    }
    
    @Deprecated
    public final boolean func_146192_a(final int mouseX, final int mouseY, final int mouseButton) {
        return this.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public IMixinGuiTextField getAccessor() {
        return (IMixinGuiTextField)this;
    }
    
    public static void blit(final int x, final int y, final float u, final float v, final int width, final int height, final float textureWidth, final float textureHeight) {
        func_146110_a(x, y, u, v, width, height, textureWidth, textureHeight);
    }
    
    public static void fill(final int left, final int top, final int right, final int bottom, final int color) {
        func_73734_a(left, top, right, bottom, color);
    }
}
