// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui;

import javax.vecmath.Tuple2d;
import javax.vecmath.Vector2d;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.util.SoundEvent;
import net.minecraft.client.audio.ISound;
import org.lwjgl.util.Color;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import java.util.List;
import com.creativemd.creativecore.common.gui.event.gui.GuiToolTipEvent;
import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import com.creativemd.creativecore.common.gui.container.GuiParent;
import com.creativemd.creativecore.common.gui.container.SubGui;
import net.minecraft.util.math.Vec3d;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import com.creativemd.creativecore.common.gui.client.style.Style;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class GuiControl extends CoreControl
{
    public static final ResourceLocation guiUtilsImage;
    public static Minecraft mc;
    public static FontRenderer font;
    public static Style defaultStyle;
    public int posX;
    public int posY;
    public int width;
    public int height;
    public float rotation;
    public boolean visible;
    protected Style style;
    protected int borderWidth;
    protected int marginWidth;
    protected ArrayList<String> customTooltip;
    private static final Rect screenRect;
    
    public GuiControl(final String name, final int x, final int y, final int width, final int height) {
        super(name);
        this.style = null;
        this.borderWidth = 1;
        this.marginWidth = 2;
        this.customTooltip = null;
        this.posX = x;
        this.posY = y;
        this.width = width + this.getContentOffset() * 2;
        this.height = height + this.getContentOffset() * 2;
        this.rotation = 0.0f;
        this.visible = true;
    }
    
    public GuiControl setDimension(final int width, final int height) {
        this.width = width + this.getContentOffset() * 2;
        this.height = height + this.getContentOffset() * 2;
        return this;
    }
    
    public GuiControl setRotation(final float rotation) {
        this.rotation = rotation;
        return this;
    }
    
    public GuiControl setStyle(final Style style) {
        this.style = style;
        return this;
    }
    
    public GuiControl setLangTooltip(final String key) {
        final String translate = CoreControl.translateOrNull(key);
        if (translate != null) {
            this.customTooltip = new ArrayList<String>(Arrays.asList(translate.split("\\n")));
        }
        return this;
    }
    
    public GuiControl setCustomTooltip(final String... lines) {
        this.customTooltip = new ArrayList<String>(Arrays.asList(lines));
        return this;
    }
    
    public GuiControl setVisible(final boolean value) {
        this.visible = value;
        return this;
    }
    
    @Override
    public boolean isInteractable() {
        return super.isInteractable() && this.visible;
    }
    
    public Vec3d getMousePos() {
        return this.getParent().getMousePos();
    }
    
    public Vec3d rotateMouseVec(final Vec3d mouse) {
        if (this.rotation == 0.0f) {
            return mouse;
        }
        final Vec3d centerOffset = this.getCenterOffset();
        return getRotationAround(-this.rotation, mouse, new Vec3d(this.posX + centerOffset.field_72450_a, this.posY + centerOffset.field_72448_b, 0.0));
    }
    
    public boolean isMouseOver() {
        final Vec3d mouse = this.getParent().getMousePos();
        final Vec3d pos = this.rotateMouseVec(mouse);
        return this.isInteractable() && this.visible && this.isMouseOver((int)pos.field_72450_a, (int)pos.field_72448_b);
    }
    
    public boolean isMouseOver(final int posX, final int posY) {
        return posX >= this.posX && posX < this.posX + this.width && posY >= this.posY && posY < this.posY + this.height;
    }
    
    public SubGui getGui() {
        if (this.parent != null) {
            return ((GuiControl)this.parent).getGui();
        }
        return (this instanceof SubGui) ? ((SubGui)this) : null;
    }
    
    public GuiParent getParent() {
        return (GuiParent)this.parent;
    }
    
    public Style getDefaultStyle() {
        return GuiControl.defaultStyle;
    }
    
    public boolean hasStyle() {
        return (this.parent != null && this.getParent().hasStyle()) || this.style != null;
    }
    
    public Style getStyle() {
        if (this.style != null) {
            return this.style;
        }
        if (this.parent != null && this.hasStyle()) {
            return this.getParent().getStyle();
        }
        return this.getDefaultStyle();
    }
    
    public DisplayStyle getBorderDisplay(final DisplayStyle display) {
        return display;
    }
    
    public boolean hasBorder() {
        return true;
    }
    
    public boolean hasBackground() {
        return true;
    }
    
    public boolean hasMouseOverEffect() {
        return true;
    }
    
    public boolean canOverlap() {
        return false;
    }
    
    public GuiToolTipEvent getToolTipEvent() {
        List<String> toolTip = this.getTooltip();
        if (this.customTooltip != null) {
            if (toolTip == null) {
                toolTip = new ArrayList<String>(this.customTooltip);
            }
            else {
                toolTip.addAll(this.customTooltip);
            }
        }
        if (toolTip != null && toolTip.size() > 0) {
            return new GuiToolTipEvent(toolTip, this);
        }
        return null;
    }
    
    public List<String> getTooltip() {
        return null;
    }
    
    public Vec3d getCenterOffset() {
        return new Vec3d(this.width / 2.0, this.height / 2.0, 0.0);
    }
    
    public int getContentOffset() {
        return this.borderWidth + this.marginWidth;
    }
    
    public boolean isVisibleInsideRect(final int x, final int y, final int width, final int height, final float scale) {
        return (this.posX + this.width) * scale >= x * scale && this.posX * scale <= x * scale + width && (this.posY + this.height) * scale >= y * scale && this.posY * scale <= y * scale + height;
    }
    
    public int getGuiScale() {
        final ScaledResolution resolution = new ScaledResolution(GuiControl.mc);
        return resolution.func_78325_e();
    }
    
    public int getPixelOffsetX() {
        int x = this.posX + this.getContentOffset();
        if (this.hasParent()) {
            if (this.parent instanceof GuiParent) {
                x += (int)((GuiParent)this.parent).getOffsetX();
            }
            x += ((GuiControl)this.parent).getPixelOffsetX();
        }
        return x;
    }
    
    public int getPixelOffsetY() {
        int y = this.posY + this.getContentOffset();
        if (this.hasParent()) {
            if (this.parent instanceof GuiParent) {
                y += (int)((GuiParent)this.parent).getOffsetY();
            }
            y += ((GuiControl)this.parent).getPixelOffsetY();
        }
        return y;
    }
    
    protected abstract void renderContent(final GuiRenderHelper p0, final Style p1, final int p2, final int p3);
    
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height, final Rect relativeMaximumRect) {
        this.renderContent(helper, style, width, height);
    }
    
    protected void renderBackground(final GuiRenderHelper helper, final Style style) {
        if (this.hasBorder()) {
            style.getBorder(this).renderStyle(helper, this.width, this.height);
        }
        GlStateManager.func_179109_b((float)this.borderWidth, (float)this.borderWidth, 0.0f);
        if (this.hasBackground()) {
            style.getBackground(this).renderStyle(helper, this.width - this.borderWidth * 2, this.height - this.borderWidth * 2);
        }
    }
    
    protected void renderForeground(final GuiRenderHelper helper, final Style style) {
        if (!this.enabled) {
            style.getDisableEffect(this).renderStyle(helper, this.width, this.height);
        }
    }
    
    protected Rect getRect() {
        return new Rect(0, 0, this.width - this.getContentOffset() * 2, this.height - this.getContentOffset() * 2);
    }
    
    protected void prepareContentStencil(final GuiRenderHelper helper, final Rect maximumRect) {
        final int spaceUsed = this.borderWidth + this.marginWidth;
        GL11.glClear(1024);
        GL11.glStencilOp(7681, 7681, 7681);
        GL11.glStencilFunc(514, 1, 1);
        GlStateManager.func_179135_a(false, false, false, false);
        maximumRect.renderRect(helper, new Color(0, 0, 0, 255));
        GlStateManager.func_179135_a(true, true, true, true);
    }
    
    public void renderControl(final GuiRenderHelper helper, final float scale, final Rect relativeMaximumRect) {
        if (!this.visible) {
            return;
        }
        final Style style = this.getStyle();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.posX, (float)this.posY, 0.0f);
        if (this.rotation != 0.0f) {
            final Vec3d centerOffset = this.getCenterOffset();
            GlStateManager.func_179137_b(centerOffset.field_72450_a, centerOffset.field_72448_b, 0.0);
            GlStateManager.func_179114_b(this.rotation, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179137_b(-centerOffset.field_72450_a, -centerOffset.field_72448_b, 0.0);
        }
        if (scale != 0.0f) {
            GlStateManager.func_179152_a(scale, scale, 1.0f);
        }
        this.renderBackground(helper, style);
        final int spaceUsed = this.getContentOffset();
        GlStateManager.func_179109_b((float)this.marginWidth, (float)this.marginWidth, 0.0f);
        if (!this.canOverlap()) {
            GL11.glEnable(2960);
            GL11.glStencilOp(7680, 7680, 7680);
            GL11.glStencilFunc(514, 1, 1);
        }
        else {
            GL11.glDisable(2960);
        }
        this.renderContent(helper, style, this.width - spaceUsed * 2, this.height - spaceUsed * 2, relativeMaximumRect);
        GL11.glDisable(2960);
        GlStateManager.func_179109_b((float)(-spaceUsed), (float)(-spaceUsed), 0.0f);
        this.renderForeground(helper, style);
        GlStateManager.func_179121_F();
    }
    
    public void onLoseFocus() {
    }
    
    public boolean mouseScrolled(final int x, final int y, final int scrolled) {
        return false;
    }
    
    public boolean mousePressed(final int x, final int y, final int button) {
        return false;
    }
    
    public void mouseMove(final int x, final int y, final int button) {
    }
    
    public void mouseReleased(final int x, final int y, final int button) {
    }
    
    public void mouseDragged(final int x, final int y, final int button, final long time) {
    }
    
    public boolean onKeyPressed(final char character, final int key) {
        return false;
    }
    
    public static Rect getScreenRect() {
        return GuiControl.screenRect;
    }
    
    public static void playSound(final ISound sound) {
        GuiControl.mc.func_147118_V().func_147682_a(sound);
    }
    
    public static void playSound(final SoundEvent event) {
        GuiControl.mc.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(event, 1.0f));
    }
    
    public static void playSound(final SoundEvent event, final float volume, final float pitch) {
        GuiControl.mc.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_194007_a(event, pitch, volume));
    }
    
    public static Vec3d getRotationAround(final double angle, final Vec3d pos, final Vec3d center) {
        final Vector2d result = new Vector2d(pos.field_72450_a, pos.field_72448_b);
        final Vector2d newCenter = new Vector2d(center.field_72450_a, center.field_72448_b);
        result.sub((Tuple2d)newCenter);
        final Vector2d temp = new Vector2d(result);
        result.x = Math.cos(Math.toRadians(angle)) * temp.x - Math.sin(Math.toRadians(angle)) * temp.y;
        result.y = Math.sin(Math.toRadians(angle)) * temp.x + Math.cos(Math.toRadians(angle)) * temp.y;
        result.add((Tuple2d)newCenter);
        return new Vec3d(result.x, result.y, 0.0);
    }
    
    static {
        guiUtilsImage = new ResourceLocation("creativecore", "textures/gui/utils.png");
        GuiControl.mc = Minecraft.func_71410_x();
        GuiControl.font = GuiControl.mc.field_71466_p;
        GuiControl.defaultStyle = Style.liteStyle;
        screenRect = new Rect(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
}
