// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content;

import net.minecraft.client.audio.SoundHandler;
import de.keksuccino.konkrete.resources.ExternalTextureResourceLocation;
import javax.annotation.Nullable;
import net.minecraft.client.gui.FontRenderer;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.rendering.animation.IAnimationRenderer;
import net.minecraft.util.ResourceLocation;
import java.awt.Color;
import net.minecraft.client.gui.GuiButton;

public class AdvancedButton extends GuiButton
{
    protected boolean handleClick;
    protected static boolean leftDown;
    protected boolean leftDownThis;
    protected boolean leftDownNotHovered;
    public boolean ignoreBlockedInput;
    public boolean ignoreLeftMouseDownClickBlock;
    public boolean enableRightclick;
    public float labelScale;
    protected boolean useable;
    protected boolean labelShadow;
    public float alpha;
    public boolean renderLabel;
    protected Color idleColor;
    protected Color hoveredColor;
    protected Color idleBorderColor;
    protected Color hoveredBorderColor;
    protected float borderWidth;
    protected ResourceLocation backgroundHover;
    protected ResourceLocation backgroundNormal;
    protected IAnimationRenderer backgroundAnimationNormal;
    protected IAnimationRenderer backgroundAnimationHover;
    public boolean loopBackgroundAnimations;
    public boolean restartBackgroundAnimationsOnHover;
    protected boolean lastHoverState;
    String clicksound;
    String[] description;
    protected IPressable press;
    
    public AdvancedButton(final int x, final int y, final int widthIn, final int heightIn, final String buttonText, final IPressable onPress) {
        super(MathUtils.getRandomNumberInRange(100, 999), x, y, widthIn, heightIn, buttonText);
        this.handleClick = false;
        this.leftDownThis = false;
        this.leftDownNotHovered = false;
        this.ignoreBlockedInput = false;
        this.ignoreLeftMouseDownClickBlock = false;
        this.enableRightclick = false;
        this.labelScale = 1.0f;
        this.useable = true;
        this.labelShadow = true;
        this.alpha = 1.0f;
        this.renderLabel = true;
        this.borderWidth = 2.0f;
        this.loopBackgroundAnimations = true;
        this.restartBackgroundAnimationsOnHover = true;
        this.lastHoverState = false;
        this.clicksound = null;
        this.description = null;
        this.press = onPress;
    }
    
    public AdvancedButton(final int x, final int y, final int widthIn, final int heightIn, final String buttonText, final boolean handleClick, final IPressable onPress) {
        super(MathUtils.getRandomNumberInRange(100, 999), x, y, widthIn, heightIn, buttonText);
        this.handleClick = false;
        this.leftDownThis = false;
        this.leftDownNotHovered = false;
        this.ignoreBlockedInput = false;
        this.ignoreLeftMouseDownClickBlock = false;
        this.enableRightclick = false;
        this.labelScale = 1.0f;
        this.useable = true;
        this.labelShadow = true;
        this.alpha = 1.0f;
        this.renderLabel = true;
        this.borderWidth = 2.0f;
        this.loopBackgroundAnimations = true;
        this.restartBackgroundAnimationsOnHover = true;
        this.lastHoverState = false;
        this.clicksound = null;
        this.description = null;
        this.handleClick = handleClick;
        this.press = onPress;
    }
    
    public void func_191745_a(final Minecraft mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.field_146125_m) {
            this.field_146123_n = (mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.field_146120_f && mouseY < this.field_146129_i + this.field_146121_g);
            if (this.lastHoverState != this.func_146115_a() && this.func_146115_a() && this.restartBackgroundAnimationsOnHover) {
                if (this.backgroundAnimationNormal != null) {
                    this.backgroundAnimationNormal.resetAnimation();
                }
                if (this.backgroundAnimationHover != null) {
                    this.backgroundAnimationHover.resetAnimation();
                }
            }
            this.lastHoverState = this.func_146115_a();
            GlStateManager.func_179147_l();
            if (this.hasColorBackground()) {
                Color border;
                if (!this.field_146123_n) {
                    func_73734_a(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g, this.idleColor.getRGB() | MathHelper.func_76123_f(this.alpha * 255.0f) << 24);
                    border = this.idleBorderColor;
                }
                else if (this.field_146124_l) {
                    func_73734_a(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g, this.hoveredColor.getRGB() | MathHelper.func_76123_f(this.alpha * 255.0f) << 24);
                    border = this.hoveredBorderColor;
                }
                else {
                    func_73734_a(this.field_146128_h, this.field_146129_i, this.field_146128_h + this.field_146120_f, this.field_146129_i + this.field_146121_g, this.idleColor.getRGB() | MathHelper.func_76123_f(this.alpha * 255.0f) << 24);
                    border = this.idleBorderColor;
                }
                if (this.hasBorder()) {
                    RenderUtils.fill((float)this.field_146128_h, (float)this.field_146129_i, (float)(this.field_146128_h + this.field_146120_f), this.field_146129_i + this.borderWidth, border.getRGB(), this.alpha);
                    RenderUtils.fill((float)this.field_146128_h, this.field_146129_i + this.field_146121_g - this.borderWidth, (float)(this.field_146128_h + this.field_146120_f), (float)(this.field_146129_i + this.field_146121_g), border.getRGB(), this.alpha);
                    RenderUtils.fill((float)this.field_146128_h, this.field_146129_i + this.borderWidth, this.field_146128_h + this.borderWidth, this.field_146129_i + this.field_146121_g - this.borderWidth, border.getRGB(), this.alpha);
                    RenderUtils.fill(this.field_146128_h + this.field_146120_f - this.borderWidth, this.field_146129_i + this.borderWidth, (float)(this.field_146128_h + this.field_146120_f), this.field_146129_i + this.field_146121_g - this.borderWidth, border.getRGB(), this.alpha);
                }
            }
            else {
                this.renderBackgroundNormal();
                this.renderBackgroundHover();
            }
            this.func_146119_b(mc, mouseX, mouseY);
            this.renderLabel();
            if (this.func_146115_a()) {
                AdvancedButtonHandler.setActiveDescriptionButton(this);
            }
        }
        if (!this.func_146115_a() && MouseInput.isLeftMouseDown()) {
            this.leftDownNotHovered = true;
        }
        if (!MouseInput.isLeftMouseDown()) {
            this.leftDownNotHovered = false;
        }
        if (this.handleClick && this.useable) {
            if (this.func_146115_a() && (MouseInput.isLeftMouseDown() || (this.enableRightclick && MouseInput.isRightMouseDown())) && (!AdvancedButton.leftDown || this.ignoreLeftMouseDownClickBlock) && !this.leftDownNotHovered && !this.isInputBlocked() && this.field_146124_l && this.field_146125_m && !this.leftDownThis) {
                this.press.onPress(this);
                this.func_146113_a(Minecraft.func_71410_x().func_147118_V());
                AdvancedButton.leftDown = true;
                this.leftDownThis = true;
            }
            if (!MouseInput.isLeftMouseDown() && (!MouseInput.isRightMouseDown() || !this.enableRightclick)) {
                AdvancedButton.leftDown = false;
                this.leftDownThis = false;
            }
        }
    }
    
    protected void renderBackgroundHover() {
        try {
            if (this.func_146115_a()) {
                if (this.field_146124_l) {
                    if (this.hasCustomBackgroundHover()) {
                        if (this.backgroundHover != null) {
                            RenderUtils.bindTexture(this.backgroundHover);
                            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.alpha);
                            func_146110_a(this.field_146128_h, this.field_146129_i, 0.0f, 0.0f, this.field_146120_f, this.field_146121_g, (float)this.field_146120_f, (float)this.field_146121_g);
                        }
                        else {
                            final int aniX = this.backgroundAnimationHover.getPosX();
                            final int aniY = this.backgroundAnimationHover.getPosY();
                            final int aniWidth = this.backgroundAnimationHover.getWidth();
                            final int aniHeight = this.backgroundAnimationHover.getHeight();
                            final boolean aniLoop = this.backgroundAnimationHover.isGettingLooped();
                            this.backgroundAnimationHover.setPosX(this.field_146128_h);
                            this.backgroundAnimationHover.setPosY(this.field_146129_i);
                            this.backgroundAnimationHover.setWidth(this.field_146120_f);
                            this.backgroundAnimationHover.setHeight(this.field_146121_g);
                            this.backgroundAnimationHover.setLooped(this.loopBackgroundAnimations);
                            this.backgroundAnimationHover.setOpacity(this.alpha);
                            this.backgroundAnimationHover.render();
                            this.backgroundAnimationHover.setPosX(aniX);
                            this.backgroundAnimationHover.setPosY(aniY);
                            this.backgroundAnimationHover.setWidth(aniWidth);
                            this.backgroundAnimationHover.setHeight(aniHeight);
                            this.backgroundAnimationHover.setLooped(aniLoop);
                            this.backgroundAnimationHover.setOpacity(1.0f);
                        }
                    }
                    else {
                        this.renderDefaultBackground();
                    }
                }
                else {
                    this.renderBackgroundNormal();
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void renderBackgroundNormal() {
        try {
            if (!this.func_146115_a()) {
                if (this.hasCustomBackgroundNormal()) {
                    if (this.backgroundNormal != null) {
                        RenderUtils.bindTexture(this.backgroundNormal);
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.alpha);
                        func_146110_a(this.field_146128_h, this.field_146129_i, 0.0f, 0.0f, this.field_146120_f, this.field_146121_g, (float)this.field_146120_f, (float)this.field_146121_g);
                    }
                    else {
                        final int aniX = this.backgroundAnimationNormal.getPosX();
                        final int aniY = this.backgroundAnimationNormal.getPosY();
                        final int aniWidth = this.backgroundAnimationNormal.getWidth();
                        final int aniHeight = this.backgroundAnimationNormal.getHeight();
                        final boolean aniLoop = this.backgroundAnimationNormal.isGettingLooped();
                        this.backgroundAnimationNormal.setPosX(this.field_146128_h);
                        this.backgroundAnimationNormal.setPosY(this.field_146129_i);
                        this.backgroundAnimationNormal.setWidth(this.field_146120_f);
                        this.backgroundAnimationNormal.setHeight(this.field_146121_g);
                        this.backgroundAnimationNormal.setLooped(this.loopBackgroundAnimations);
                        this.backgroundAnimationNormal.setOpacity(this.alpha);
                        this.backgroundAnimationNormal.render();
                        this.backgroundAnimationNormal.setPosX(aniX);
                        this.backgroundAnimationNormal.setPosY(aniY);
                        this.backgroundAnimationNormal.setWidth(aniWidth);
                        this.backgroundAnimationNormal.setHeight(aniHeight);
                        this.backgroundAnimationNormal.setLooped(aniLoop);
                        this.backgroundAnimationNormal.setOpacity(1.0f);
                    }
                }
                else {
                    this.renderDefaultBackground();
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void renderDefaultBackground() {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(AdvancedButton.field_146122_a);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, this.alpha);
        final int i = this.func_146114_a(this.field_146123_n);
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        this.func_73729_b(this.field_146128_h, this.field_146129_i, 0, 46 + i * 20, this.field_146120_f / 2, this.field_146121_g);
        this.func_73729_b(this.field_146128_h + this.field_146120_f / 2, this.field_146129_i, 200 - this.field_146120_f / 2, 46 + i * 20, this.field_146120_f / 2, this.field_146121_g);
    }
    
    protected void renderLabel() {
        if (!this.renderLabel) {
            return;
        }
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        final int stringWidth = font.func_78256_a(this.field_146126_j);
        final int stringHeight = 8;
        final int pX = (int)((this.field_146128_h + this.field_146120_f / 2 - stringWidth * this.labelScale / 2.0f) / this.labelScale);
        final int pY = (int)((this.field_146129_i + this.field_146121_g / 2 - stringHeight * this.labelScale / 2.0f) / this.labelScale);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(this.labelScale, this.labelScale, this.labelScale);
        if (this.labelShadow) {
            font.func_175063_a(this.field_146126_j, (float)pX, (float)pY, this.getFGColor() | MathHelper.func_76123_f(this.alpha * 255.0f) << 24);
        }
        else {
            font.func_78276_b(this.field_146126_j, pX, pY, this.getFGColor() | MathHelper.func_76123_f(this.alpha * 255.0f) << 24);
        }
        GlStateManager.func_179121_F();
    }
    
    protected int getFGColor() {
        int j = 14737632;
        if (this.packedFGColour != 0) {
            j = this.packedFGColour;
        }
        else if (!this.field_146124_l) {
            j = 10526880;
        }
        else if (this.field_146123_n) {
            j = 16777120;
        }
        return j;
    }
    
    protected boolean isInputBlocked() {
        return !this.ignoreBlockedInput && MouseInput.isVanillaInputBlocked();
    }
    
    public void setBackgroundColor(@Nullable final Color idle, @Nullable final Color hovered, @Nullable final Color idleBorder, @Nullable final Color hoveredBorder, float borderWidth) {
        this.idleColor = idle;
        this.hoveredColor = hovered;
        this.hoveredBorderColor = hoveredBorder;
        this.idleBorderColor = idleBorder;
        if (borderWidth >= 0.0f) {
            this.borderWidth = borderWidth;
        }
        else {
            borderWidth = 0.0f;
        }
    }
    
    public void setBackgroundColor(@Nullable final Color idle, @Nullable final Color hovered, @Nullable final Color idleBorder, @Nullable final Color hoveredBorder, final int borderWidth) {
        this.setBackgroundColor(idle, hovered, idleBorder, hoveredBorder, (float)borderWidth);
    }
    
    @Deprecated
    public void setBackgroundTexture(final ResourceLocation normal, final ResourceLocation hovered) {
        this.backgroundNormal = normal;
        this.backgroundHover = hovered;
    }
    
    @Deprecated
    public void setBackgroundTexture(final ExternalTextureResourceLocation normal, final ExternalTextureResourceLocation hovered) {
        if (normal != null) {
            if (!normal.isReady()) {
                normal.loadTexture();
            }
            this.backgroundNormal = normal.getResourceLocation();
        }
        else {
            this.backgroundNormal = null;
        }
        if (hovered != null) {
            if (!hovered.isReady()) {
                hovered.loadTexture();
            }
            this.backgroundHover = hovered.getResourceLocation();
        }
        else {
            this.backgroundHover = null;
        }
    }
    
    public void setBackgroundNormal(final ResourceLocation texture) {
        this.backgroundNormal = texture;
    }
    
    public void setBackgroundNormal(final IAnimationRenderer animation) {
        if (animation != null && !animation.isReady()) {
            animation.prepareAnimation();
        }
        this.backgroundAnimationNormal = animation;
    }
    
    public void setBackgroundHover(final ResourceLocation texture) {
        this.backgroundHover = texture;
    }
    
    public void setBackgroundHover(final IAnimationRenderer animation) {
        if (animation != null && !animation.isReady()) {
            animation.prepareAnimation();
        }
        this.backgroundAnimationHover = animation;
    }
    
    public boolean hasBorder() {
        return this.hasColorBackground() && this.idleBorderColor != null && this.hoveredBorderColor != null;
    }
    
    public boolean hasColorBackground() {
        return this.idleColor != null && this.hoveredColor != null;
    }
    
    @Deprecated
    public boolean hasCustomTextureBackground() {
        return this.hasCustomBackground();
    }
    
    public boolean hasCustomBackground() {
        return (this.backgroundHover != null || this.backgroundAnimationHover != null) && (this.backgroundNormal != null || this.backgroundAnimationNormal != null);
    }
    
    public boolean hasCustomBackgroundNormal() {
        return this.backgroundNormal != null || this.backgroundAnimationNormal != null;
    }
    
    public boolean hasCustomBackgroundHover() {
        return this.backgroundHover != null || this.backgroundAnimationHover != null;
    }
    
    public boolean func_146116_c(final Minecraft mc, final int mouseX, final int mouseY) {
        if (!this.handleClick && this.useable) {
            if (this.func_146115_a()) {
                this.press.onPress(this);
            }
            return super.func_146116_c(mc, mouseX, mouseY);
        }
        return false;
    }
    
    public void func_146113_a(final SoundHandler soundHandlerIn) {
        if (this.clicksound == null) {
            super.func_146113_a(soundHandlerIn);
        }
        else {
            de.keksuccino.konkrete.sound.SoundHandler.resetSound(this.clicksound);
            de.keksuccino.konkrete.sound.SoundHandler.playSound(this.clicksound);
        }
    }
    
    public void setUseable(final boolean b) {
        this.useable = b;
    }
    
    public boolean isUseable() {
        return this.useable;
    }
    
    public void setHandleClick(final boolean b) {
        this.handleClick = b;
    }
    
    public void setPressAction(final IPressable press) {
        this.press = press;
    }
    
    public void setClickSound(@Nullable final String key) {
        this.clicksound = key;
    }
    
    public void setDescription(final String... desc) {
        this.description = desc;
    }
    
    public String[] getDescription() {
        return this.description;
    }
    
    public void setLabelShadow(final boolean shadow) {
        this.labelShadow = shadow;
    }
    
    public static boolean isAnyButtonLeftClicked() {
        return AdvancedButton.leftDown;
    }
    
    static {
        AdvancedButton.leftDown = false;
    }
    
    public interface IPressable
    {
        void onPress(final GuiButton p0);
    }
}
