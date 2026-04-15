// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import net.minecraft.util.ResourceLocation;
import mekanism.common.Mekanism;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.api.EnumColor;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.FontRenderer;
import java.util.List;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.io.IOException;
import net.minecraft.inventory.Slot;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import java.util.HashSet;
import net.minecraft.inventory.Container;
import mekanism.client.gui.element.GuiElement;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public abstract class GuiMekanism extends GuiContainer implements IGuiWrapper
{
    private Set<GuiElement> guiElements;
    
    public GuiMekanism(final Container container) {
        super(container);
        this.guiElements = new HashSet<GuiElement>();
    }
    
    public static boolean isTextboxKey(final char c, final int i) {
        return i == 14 || i == 211 || i == 203 || i == 205 || i == 207 || i == 199 || func_175278_g(i) || func_175280_f(i) || func_175279_e(i) || func_175277_d(i);
    }
    
    public Set<GuiElement> getGuiElements() {
        return this.guiElements;
    }
    
    protected float getNeededScale(final String text, final int maxX) {
        final int length = this.field_146289_q.func_78256_a(text);
        return (length <= maxX) ? 1.0f : (maxX / (float)length);
    }
    
    protected void addGuiElement(final GuiElement element) {
        this.guiElements.add(element);
    }
    
    public void renderScaledText(final String text, final int x, final int y, final int color, final int maxX) {
        final int length = this.field_146289_q.func_78256_a(text);
        if (length <= maxX) {
            this.field_146289_q.func_78276_b(text, x, y, color);
        }
        else {
            final float scale = maxX / (float)length;
            final float reverse = 1.0f / scale;
            final float yAdd = 4.0f - scale * 8.0f / 2.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(scale, scale, scale);
            this.field_146289_q.func_78276_b(text, (int)(x * reverse), (int)(y * reverse + yAdd), color);
            GlStateManager.func_179121_F();
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        MekanismRenderer.resetColor();
        this.guiElements.forEach(element -> element.renderForeground(xAxis, yAxis));
    }
    
    protected boolean func_146981_a(final Slot slot, final int mouseX, final int mouseY) {
        return this.func_146978_c(slot.field_75223_e, slot.field_75221_f, 16, 16, mouseX, mouseY);
    }
    
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
    }
    
    protected void func_146976_a(final float partialTick, final int mouseX, final int mouseY) {
        MekanismRenderer.resetColor();
        this.field_146297_k.field_71446_o.func_110577_a(this.getGuiLocation());
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        this.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.guiElements.forEach(element -> element.renderBackground(xAxis, yAxis, this.field_147003_i, this.field_147009_r));
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        this.guiElements.forEach(element -> element.preMouseClicked(xAxis, yAxis, button));
        super.func_73864_a(mouseX, mouseY, button);
        this.guiElements.forEach(element -> element.mouseClicked(xAxis, yAxis, button));
    }
    
    public void drawTexturedRect(final int x, final int y, final int u, final int v, final int w, final int h) {
        this.func_73729_b(x, y, u, v, w, h);
    }
    
    public void drawTexturedRectFromIcon(final int x, final int y, final TextureAtlasSprite icon, final int w, final int h) {
        this.func_175175_a(x, y, icon, w, h);
    }
    
    public void displayTooltip(final String s, final int x, final int y) {
        this.func_146279_a(s, x, y);
        RenderHelper.func_74518_a();
    }
    
    public void displayTooltips(final List<String> list, final int xAxis, final int yAxis) {
        this.func_146283_a((List)list, xAxis, yAxis);
        RenderHelper.func_74518_a();
    }
    
    public FontRenderer getFont() {
        return this.field_146289_q;
    }
    
    protected void func_146273_a(final int mouseX, final int mouseY, final int button, final long ticks) {
        super.func_146273_a(mouseX, mouseY, button, ticks);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        this.guiElements.forEach(element -> element.mouseClickMove(xAxis, yAxis, button, ticks));
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int type) {
        super.func_146286_b(mouseX, mouseY, type);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        this.guiElements.forEach(element -> element.mouseReleased(xAxis, yAxis, type));
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int delta = Mouse.getEventDWheel();
        if (delta != 0) {
            final int xAxis = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c - this.field_147003_i;
            final int yAxis = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1 - this.field_147009_r;
            this.guiElements.forEach(element -> element.mouseWheel(xAxis, yAxis, delta));
        }
    }
    
    protected FontRenderer getFontRenderer() {
        return this.field_146289_q;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void renderCenteredText(final int leftMargin, final int areaWidth, final int y, final int color, final String text) {
        final int textWidth = this.field_146289_q.func_78256_a(text);
        final int centerX = leftMargin + areaWidth / 2 - textWidth / 2;
        this.field_146289_q.func_78276_b(text, centerX, y, color);
    }
    
    protected void drawColorIcon(final int x, final int y, final EnumColor color, final float alpha) {
        if (color != null) {
            func_73734_a(x, y, x + 16, y + 16, MekanismRenderer.getColorARGB(color, alpha));
            MekanismRenderer.resetColor();
        }
    }
    
    protected void renderItem(@Nonnull final ItemStack stack, final int xAxis, final int yAxis) {
        this.renderItem(stack, xAxis, yAxis, 1.0f);
    }
    
    protected void renderItem(@Nonnull final ItemStack stack, final int xAxis, final int yAxis, final float scale) {
        if (!stack.func_190926_b()) {
            try {
                GlStateManager.func_179094_E();
                GlStateManager.func_179126_j();
                RenderHelper.func_74520_c();
                if (scale != 1.0f) {
                    GlStateManager.func_179152_a(scale, scale, scale);
                }
                this.field_146296_j.func_180450_b(stack, xAxis, yAxis);
                RenderHelper.func_74518_a();
                GlStateManager.func_179097_i();
                GlStateManager.func_179121_F();
            }
            catch (final Exception e) {
                Mekanism.logger.error("Failed to render stack into gui: " + stack, (Throwable)e);
            }
        }
    }
    
    protected abstract ResourceLocation getGuiLocation();
}
