// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget;

import net.minecraft.client.gui.GuiButton;
import javax.annotation.Nonnull;
import net.minecraft.client.audio.SoundHandler;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;
import net.minecraft.util.math.MathHelper;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.component.Component;
import java.util.function.Consumer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.ITextComponent;

public class AdvancedButton extends de.keksuccino.konkrete.gui.content.AdvancedButton
{
    protected ITextComponent message;
    protected FontRenderer font;
    protected String lastDisplayString;
    
    public AdvancedButton(final int x, final int y, final int widthIn, final int heightIn, final String buttonText, final Consumer<AdvancedButton> onPress) {
        super(x, y, widthIn, heightIn, buttonText, b -> onPress.accept(b));
        this.message = (ITextComponent)Component.literal("");
        this.font = Minecraft.func_71410_x().field_71466_p;
        this.lastDisplayString = null;
        if (buttonText != null) {
            this.message = (ITextComponent)Component.literal(buttonText);
        }
    }
    
    public AdvancedButton(final int x, final int y, final int widthIn, final int heightIn, final String buttonText, final boolean handleClick, final Consumer<AdvancedButton> onPress) {
        super(x, y, widthIn, heightIn, buttonText, handleClick, b -> onPress.accept(b));
        this.message = (ITextComponent)Component.literal("");
        this.font = Minecraft.func_71410_x().field_71466_p;
        this.lastDisplayString = null;
        if (buttonText != null) {
            this.message = (ITextComponent)Component.literal(buttonText);
        }
    }
    
    public void render(final int mouseX, final int mouseY, final float partial) {
        this.renderButton(mouseX, mouseY, partial);
    }
    
    public void renderButton(final int mouseX, final int mouseY, final float partial) {
        super.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, partial);
    }
    
    @Deprecated
    public final void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        this.renderButton(MouseInput.getMouseX(), MouseInput.getMouseY(), Minecraft.func_71410_x().func_184121_ak());
    }
    
    protected void renderLabel() {
        if (this.lastDisplayString != null && this.field_146126_j != null && !this.lastDisplayString.equals(this.field_146126_j)) {
            this.setMessage(this.field_146126_j);
        }
        if (this.renderLabel) {
            final int stringWidth = this.font.func_78256_a(this.getMessage().func_150254_d());
            final int stringHeight = 8;
            final int pX = (int)((this.field_146128_h + this.field_146120_f / 2 - stringWidth * this.labelScale / 2.0f) / this.labelScale);
            final int pY = (int)((this.field_146129_i + this.field_146121_g / 2 - stringHeight * this.labelScale / 2.0f) / this.labelScale);
            RenderSystem.func_179094_E();
            RenderSystem.func_179152_a(this.labelScale, this.labelScale, this.labelScale);
            if (this.labelShadow) {
                AbstractGui.drawFormattedStringWithShadow(this.font, this.message, pX, pY, this.getFGColor() | MathHelper.func_76123_f(this.alpha * 255.0f) << 24);
            }
            else {
                AbstractGui.drawFormattedString(this.font, this.message, pX, pY, this.getFGColor() | MathHelper.func_76123_f(this.alpha * 255.0f) << 24);
            }
            RenderSystem.func_179121_F();
        }
    }
    
    protected int getFGColor() {
        return this.field_146124_l ? 16777215 : 10526880;
    }
    
    public void setX(final int x) {
        this.field_146128_h = x;
    }
    
    public int getX() {
        return this.field_146128_h;
    }
    
    public void setY(final int y) {
        this.field_146129_i = y;
    }
    
    public int getY() {
        return this.field_146129_i;
    }
    
    public void func_175211_a(final int width) {
        this.field_146120_f = width;
    }
    
    public int getWidth() {
        return this.field_146120_f;
    }
    
    public void setHeight(final int height) {
        this.field_146121_g = height;
    }
    
    public int getHeight() {
        return this.field_146121_g;
    }
    
    public boolean isHovered() {
        return super.func_146115_a();
    }
    
    @Deprecated
    public final boolean func_146115_a() {
        return this.isHovered();
    }
    
    public void playDownSound(final SoundHandler handler) {
        super.func_146113_a(handler);
    }
    
    @Deprecated
    public final void func_146113_a(final SoundHandler soundHandlerIn) {
        this.playDownSound(soundHandlerIn);
    }
    
    public void onClick(final double mouseX, final double mouseY) {
        super.func_146116_c(Minecraft.func_71410_x(), (int)mouseX, (int)mouseY);
    }
    
    @Deprecated
    public final boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        this.onClick(mouseX, mouseY);
        return true;
    }
    
    public void setMessage(@Nonnull final String msg) {
        this.message = (ITextComponent)Component.literal(msg);
        this.field_146126_j = msg;
        this.lastDisplayString = msg;
    }
    
    public void setMessage(@Nonnull final ITextComponent msg) {
        this.message = msg;
        this.field_146126_j = msg.func_150254_d();
        this.lastDisplayString = this.field_146126_j;
    }
    
    public ITextComponent getMessage() {
        return this.message;
    }
}
