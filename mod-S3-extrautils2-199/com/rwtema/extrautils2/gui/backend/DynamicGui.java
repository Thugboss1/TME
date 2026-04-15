// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.StringUtils;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nonnull;
import org.lwjgl.input.Mouse;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.client.renderer.RenderHelper;
import com.rwtema.extrautils2.utils.client.GLStateAttributes;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.FontRenderer;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import java.util.Set;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import gnu.trove.map.hash.TIntObjectHashMap;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.compatibility.GuiContainerCompat;

@SideOnly(Side.CLIENT)
public class DynamicGui extends GuiContainerCompat
{
    public static final ResourceLocation texWidgets;
    public final DynamicContainer container;
    public int mouseX;
    public int mouseY;
    TIntObjectHashMap<WidgetButton> buttonWidgets;
    
    public DynamicGui(final DynamicContainer container) {
        super(container);
        this.buttonWidgets = (TIntObjectHashMap<WidgetButton>)new TIntObjectHashMap();
        container.isClient = true;
        (this.container = container).loadGuiDimensions(this);
    }
    
    public int nextButtonID() {
        return this.field_146292_n.size();
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final int y = 0;
        for (final DynamicWindow dynamicWindow : this.container.getWindowWidgets().keySet()) {
            if (dynamicWindow != null) {
                final Set<IWidget> iWidgets = this.container.getWindowWidgets().get((Object)dynamicWindow);
                dynamicWindow.crop(iWidgets);
                if (dynamicWindow.side == DynamicWindow.WindowSide.LEFT) {
                    dynamicWindow.x = -dynamicWindow.w;
                }
                else {
                    dynamicWindow.x = this.container.width;
                }
                dynamicWindow.y = y;
                for (final IWidget widget : iWidgets) {
                    if (widget instanceof Slot) {
                        final Slot slot = (Slot)widget;
                        slot.field_75223_e = widget.getX() + dynamicWindow.x + 1;
                        slot.field_75221_f = widget.getY() + dynamicWindow.y + 1;
                    }
                }
            }
        }
        this.container.loadGuiDimensions(this);
        for (final IWidget widget2 : this.container.getWidgets()) {
            widget2.addToGui(this);
        }
    }
    
    public void addButton(final WidgetButton widgetButton, final GuiButton button) {
        this.buttonWidgets.put(button.field_146127_k, (Object)widgetButton);
        this.field_146292_n.add(button);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        for (final IWidgetClientTick clientTick : this.container.getWidgetClientTick()) {
            clientTick.updateClient();
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        super.func_146284_a(button);
        if (button.field_146124_l) {
            final WidgetButton widgetButton = (WidgetButton)this.buttonWidgets.get(button.field_146127_k);
            if (widgetButton != null) {
                widgetButton.onClientClick();
            }
        }
    }
    
    public float getZLevel() {
        return this.field_73735_i;
    }
    
    public int getXSize() {
        return this.field_146999_f;
    }
    
    public int getYSize() {
        return this.field_147000_g;
    }
    
    public FontRenderer getFontRenderer() {
        return super.field_146289_q;
    }
    
    public ResourceLocation getWidgetTexture() {
        return DynamicGui.texWidgets;
    }
    
    public void drawScaledBox(final ResourceLocation location, final int x, final int y, final int w, final int h) {
        this.field_146297_k.field_71446_o.func_110577_a(location);
        final int dx = w / 2;
        final int dy = h / 2;
        this.func_73729_b(this.field_147003_i + x, this.field_147009_r + y, 0, 0, dx, dy);
        this.func_73729_b(this.field_147003_i + x + dx, this.field_147009_r + y, 256 - dx, 0, dx, dy);
        this.func_73729_b(this.field_147003_i + x, this.field_147009_r + y + dy, 0, 256 - dy, dx, dy);
        this.func_73729_b(this.field_147003_i + x + dx, this.field_147009_r + y + dy, 256 - dx, 256 - dy, dx, dy);
    }
    
    protected void func_146976_a(final float f, final int a, final int b) {
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        for (final DynamicWindow dynamicWindow : this.container.getWindowWidgets().keySet()) {
            if (dynamicWindow == null) {
                if (!this.container.drawBackgroundOverride(this)) {
                    this.field_146297_k.field_71446_o.func_110577_a(DynamicContainer.texBackground);
                    this.drawBasicBackground(this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g);
                }
                this.field_146297_k.field_71446_o.func_110577_a(this.getWidgetTexture());
                GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                final GLStateAttributes glStateAttributes = GLStateAttributes.loadStates();
                for (final IWidget widget : this.container.getWindowWidgets().get((Object)null)) {
                    widget.renderBackground(this.field_146297_k.field_71446_o, this, this.field_147003_i, this.field_147009_r);
                    glStateAttributes.restore();
                }
            }
            else {
                if (!dynamicWindow.drawBackgroundOverride(this, this.container)) {
                    this.field_146297_k.field_71446_o.func_110577_a(DynamicContainer.texBackground);
                    GlStateManager.func_179124_c(dynamicWindow.r, dynamicWindow.g, dynamicWindow.b);
                    this.drawBasicBackground(this.field_147003_i + dynamicWindow.x, this.field_147009_r + dynamicWindow.y, dynamicWindow.w, dynamicWindow.h);
                }
                this.field_146297_k.field_71446_o.func_110577_a(this.getWidgetTexture());
                GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
                final GLStateAttributes glStateAttributes = GLStateAttributes.loadStates();
                for (final IWidget widget : this.container.getWindowWidgets().get((Object)dynamicWindow)) {
                    widget.renderBackground(this.field_146297_k.field_71446_o, this, this.field_147003_i + dynamicWindow.x, this.field_147009_r + dynamicWindow.y);
                    glStateAttributes.restore();
                }
            }
        }
    }
    
    public void drawBasicBackground(final int x, final int y, final int w, final int h) {
        final int w2 = w >> 1;
        final int h2 = h >> 1;
        final int w3 = w - w2;
        final int h3 = h - h2;
        this.func_73729_b(x, y, 0, 0, w2, h2);
        this.func_73729_b(x + w2, y, 256 - w3, 0, w3, h2);
        this.func_73729_b(x, y + h2, 0, 256 - h3, w2, h3);
        this.func_73729_b(x + w2, y + h2, 256 - w3, 256 - h3, w3, h3);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        List<String> tooltip = null;
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final GLStateAttributes glStateAttributes = GLStateAttributes.loadStates();
        for (final DynamicWindow dynamicWindow : this.container.getWindowWidgets().keySet()) {
            if (dynamicWindow == null) {
                tooltip = this.renderForeground(mouseX, mouseY, tooltip, null, this.field_147003_i, this.field_147009_r);
            }
            else {
                tooltip = this.renderForeground(mouseX, mouseY, tooltip, dynamicWindow, this.field_147003_i + dynamicWindow.x, this.field_147009_r + dynamicWindow.y);
            }
            glStateAttributes.restore();
        }
        if (tooltip != null) {
            final FontRenderer fontRenderer = this.getFontRenderer();
            final ArrayList<String> strings = new ArrayList<String>();
            final int w = 1000;
            for (final String s : tooltip) {
                strings.addAll(fontRenderer.func_78271_c(s, w));
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(-this.field_147003_i), (float)(-this.field_147009_r), 0.0f);
            this.drawHoveringText((List)strings, mouseX, mouseY, fontRenderer);
            GlStateManager.func_179121_F();
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
        }
        RenderHelper.func_74520_c();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179091_B();
    }
    
    private List<String> renderForeground(final int mouseX, final int mouseY, List<String> tooltip, final DynamicWindow dynamicWindow, final int guiX, final int guiY) {
        for (final IWidget widget : this.container.getWindowWidgets().get((Object)dynamicWindow)) {
            this.field_146297_k.field_71446_o.func_110577_a(this.getWidgetTexture());
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            widget.renderForeground(this.field_146297_k.field_71446_o, this, guiX - this.field_147003_i, guiY - this.field_147009_r);
            if (this.isInArea(mouseX, mouseY, widget)) {
                final List<String> t = widget.getToolTip();
                if (t == null) {
                    continue;
                }
                if (tooltip == null) {
                    tooltip = new ArrayList<String>();
                }
                tooltip.addAll(t);
            }
        }
        return tooltip;
    }
    
    public boolean isInArea(int x, int y, final IWidget w) {
        final DynamicWindow dynamicWindow = this.container.getWindowOwner().get(w);
        if (dynamicWindow == null) {
            x -= this.field_147003_i;
            y -= this.field_147009_r;
        }
        else {
            x -= dynamicWindow.x + this.field_147003_i;
            y -= dynamicWindow.y + this.field_147009_r;
        }
        return x >= w.getX() && x < w.getX() + w.getW() && y >= w.getY() && y < w.getY() + w.getH();
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        for (final IWidgetKeyInput input : this.container.getWidgetKeyInputs()) {
            if (input.keyTyped(typedChar, keyCode)) {
                return;
            }
        }
        super.func_73869_a(typedChar, keyCode);
    }
    
    public void func_146274_d() throws IOException {
        this.mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
        this.mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
        final int x = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c;
        final int y = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1;
        for (final IWidgetMouseInput widgetMouseInput : this.container.getWidgetMouseInputs()) {
            widgetMouseInput.mouseTick(x, y, this.isInArea(x, y, widgetMouseInput));
        }
        super.func_146274_d();
        final int i = Mouse.getEventDWheel();
        for (final IWidgetMouseInput widgetMouseInput2 : this.container.getWidgetMouseInputs()) {
            widgetMouseInput2.mouseWheelScroll(i, this.isInArea(x, y, widgetMouseInput2));
        }
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int mouseButton) {
        super.func_146286_b(mouseX, mouseY, mouseButton);
        for (final IWidgetMouseInput mouseInput : this.container.getWidgetMouseInputs()) {
            mouseInput.mouseReleased(mouseX, mouseY, mouseButton, this.isInArea(mouseX, mouseY, mouseInput));
        }
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int clickedMouseButton, final long timeSinceLastClick) {
        super.func_146273_a(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
        for (final IWidgetMouseInput mouseInput : this.container.getWidgetMouseInputs()) {
            mouseInput.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick, this.isInArea(mouseX, mouseY, mouseInput));
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        for (final IWidgetMouseInput mouseInput : this.container.getWidgetMouseInputs()) {
            mouseInput.mouseClicked(mouseX, mouseY, mouseButton, this.isInArea(mouseX, mouseY, mouseInput));
        }
    }
    
    public void func_73730_a(final int startX, final int endX, final int y, final int color) {
        super.func_73730_a(startX, endX, y, color);
    }
    
    public void func_73728_b(final int x, final int startY, final int endY, final int color) {
        super.func_73728_b(x, startY, endY, color);
    }
    
    public void func_73733_a(final int left, final int top, final int right, final int bottom, final int startColor, final int endColor) {
        super.func_73733_a(left, top, right, bottom, startColor, endColor);
    }
    
    public void func_73732_a(final FontRenderer fontRendererIn, @Nonnull final String text, final int x, final int y, final int color) {
        super.func_73732_a(fontRendererIn, text, x, y, color);
    }
    
    public void func_73731_b(final FontRenderer fontRendererIn, @Nonnull final String text, final int x, final int y, final int color) {
        super.func_73731_b(fontRendererIn, text, x, y, color);
    }
    
    public void func_73729_b(final int x, final int y, final int textureX, final int textureY, final int width, final int height) {
        super.func_73729_b(x, y, textureX, textureY, width, height);
    }
    
    public void func_175174_a(final float xCoord, final float yCoord, final int minU, final int minV, final int maxU, final int maxV) {
        super.func_175174_a(xCoord, yCoord, minU, minV, maxU, maxV);
    }
    
    public void func_175175_a(final int xCoord, final int yCoord, final TextureAtlasSprite textureSprite, final int widthIn, final int heightIn) {
        super.func_175175_a(xCoord, yCoord, textureSprite, widthIn, heightIn);
    }
    
    public void drawTexturedModalRect(final double xCoord, final double yCoord, final float w, final float h, final double minU, final double minV, final double maxU, final double maxV) {
        final float f = 1.0f;
        final float f2 = 1.0f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final IVertexBuffer vertexbuffer = CompatClientHelper.wrap(tessellator.func_178180_c());
        vertexbuffer.begin(7, DefaultVertexFormats.field_181707_g);
        vertexbuffer.pos(xCoord + 0.0, yCoord + h, this.field_73735_i).tex(minU * f, maxV * f2).endVertex();
        vertexbuffer.pos(xCoord + w, yCoord + h, this.field_73735_i).tex(maxU * f, maxV * f2).endVertex();
        vertexbuffer.pos(xCoord + w, yCoord + 0.0, this.field_73735_i).tex(maxU * f, minV * f2).endVertex();
        vertexbuffer.pos(xCoord + 0.0, yCoord + 0.0, this.field_73735_i).tex(minU * f, minV * f2).endVertex();
        tessellator.func_78381_a();
    }
    
    public void renderStack(final ItemStack stack, final int x, final int y, final String altText) {
        if (StackHelper.isNull(stack)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 32.0f);
        this.field_73735_i = 200.0f;
        this.field_146296_j.field_77023_b = 200.0f;
        FontRenderer font = stack.func_77973_b().getFontRenderer(stack);
        if (font == null) {
            font = this.field_146289_q;
        }
        this.field_146296_j.func_180450_b(stack, x, y);
        this.field_146296_j.func_180453_a(font, stack, x, y, altText);
        this.field_73735_i = 0.0f;
        this.field_146296_j.field_77023_b = 0.0f;
        GlStateManager.func_179121_F();
    }
    
    public void drawRectangle(final int x, final int y, final int w, final int h, final int color) {
        func_73734_a(x, y, x + w, y + h, color);
    }
    
    public void drawSlotBackground(final int x, final int y) {
        this.func_73729_b(x, y, 0, 0, 18, 18);
    }
    
    public void renderSmallStackText(final ItemStack stack, final String s, final int x, final int y) {
        if (StackHelper.isNull(stack)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 32.0f);
        this.field_73735_i = 200.0f;
        this.field_146296_j.field_77023_b = 200.0f;
        FontRenderer font = stack.func_77973_b().getFontRenderer(stack);
        if (font == null) {
            font = this.field_146289_q;
        }
        this.field_146296_j.func_180450_b(stack, x, y);
        this.field_146296_j.func_180453_a(font, stack, x, y, "");
        if (!StringUtils.func_151246_b(s)) {
            GlStateManager.func_179140_f();
            GlStateManager.func_179097_i();
            GlStateManager.func_179084_k();
            float scale;
            float scaledFontWidth;
            for (scale = 2.0f; (scaledFontWidth = this.field_146289_q.func_78256_a(s) / scale) >= 15.0f; ++scale) {}
            GlStateManager.func_179109_b(x + 16 - scaledFontWidth, y + 17 - 9.0f / scale, 0.0f);
            GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
            this.field_146289_q.func_175063_a(s, 0.0f, 0.0f, 16777215);
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
        }
        this.field_73735_i = 0.0f;
        this.field_146296_j.field_77023_b = 0.0f;
        GlStateManager.func_179121_F();
    }
    
    public void renderFluidTiled(final FluidStack fluidStack, final TextureManager manager, final int x, final int y, final int w, final int h) {
        if (fluidStack == null) {
            return;
        }
        final Fluid fluid = fluidStack.getFluid();
        if (w == 0 || h == 0) {
            return;
        }
        final ResourceLocation fluidStill = fluid.getStill(fluidStack);
        if (fluidStill == null) {
            return;
        }
        TextureAtlasSprite sprite = null;
        sprite = Minecraft.func_71410_x().func_147117_R().getTextureExtry(fluidStill.toString());
        if (sprite == null) {
            sprite = Textures.MISSING_SPRITE;
        }
        manager.func_110577_a(TextureMap.field_110575_b);
        final int color = fluid.getColor(fluidStack);
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179124_c(red, green, blue);
        for (int dx1 = x; dx1 < x + w; dx1 += 16) {
            for (int dy1 = y; dy1 < y + h; dy1 += 16) {
                final int dx2 = Math.min(dx1 + 16, x + w);
                final int dy2 = Math.min(dy1 + 16, y + h);
                final int w2 = dx2 - dx1;
                final int h2 = dy2 - dy1;
                this.drawTexturedModalRect(dx1, dy1, (float)w2, (float)h2, sprite.func_94209_e(), sprite.func_94206_g(), sprite.func_94214_a((double)w2), sprite.func_94207_b((double)h2));
            }
        }
    }
    
    public void setWidthHeight(final int width, final int height) {
        this.field_146999_f = width;
        this.field_147000_g = height;
        this.field_147003_i = (this.field_146294_l - this.field_146999_f) / 2;
        this.field_147009_r = (this.field_146295_m - this.field_147000_g) / 2;
    }
    
    static {
        texWidgets = new ResourceLocation("extrautils2", "textures/gui_widget.png");
    }
}
