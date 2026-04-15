// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.gui;

import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.lwjgl.BufferUtils;
import net.minecraft.client.renderer.OpenGlHelper;
import java.awt.image.RenderedImage;
import javax.imageio.ImageIO;
import net.minecraft.util.text.TextFormatting;
import java.util.Arrays;
import java.awt.image.BufferedImage;
import java.awt.Dimension;
import org.lwjgl.opengl.GL11;
import codechicken.nei.util.helper.GuiHelper;
import net.minecraft.item.ItemStack;
import codechicken.nei.widget.ItemPanel;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.gui.GuiDraw;
import codechicken.nei.util.LogHelper;
import java.io.IOException;
import net.minecraft.util.text.TextComponentTranslation;
import codechicken.nei.util.NEIClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import codechicken.lib.util.CommonUtils;
import java.nio.IntBuffer;
import java.io.File;
import codechicken.nei.config.Option;
import net.minecraft.client.gui.GuiScreen;

public class GuiItemIconDumper extends GuiScreen
{
    static final int[] illegalChars;
    private Option opt;
    private int drawIndex;
    private int parseIndex;
    private File dir;
    private int iconSize;
    private int borderSize;
    private int boxSize;
    private IntBuffer pixelBuffer;
    private int[] pixelValues;
    
    public GuiItemIconDumper(final Option opt, final int iconSize) {
        this.dir = new File(CommonUtils.getMinecraftDir(), "dumps/itempanel_icons");
        this.opt = opt;
        this.iconSize = iconSize;
        this.borderSize = iconSize / 16;
        this.boxSize = iconSize + this.borderSize * 2;
        if (this.dir.exists()) {
            for (final File f : this.dir.listFiles()) {
                if (f.isFile()) {
                    f.delete();
                }
            }
        }
        else {
            this.dir.mkdirs();
        }
    }
    
    private void returnScreen(final ITextComponent msg) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)this.opt.slot.getGui());
        NEIClientUtils.printChatMessage(msg);
    }
    
    protected void func_73869_a(final char c, final int keycode) throws IOException {
        if (keycode == 1 || keycode == 14) {
            this.returnScreen((ITextComponent)new TextComponentTranslation(this.opt.fullName() + ".icon.cancelled", new Object[0]));
            return;
        }
        super.func_73869_a(c, keycode);
    }
    
    public void func_73863_a(final int mousex, final int mousey, final float frame) {
        try {
            this.drawItems();
            this.exportItems();
        }
        catch (final Exception e) {
            LogHelper.errorError("Error dumping item icons", e);
        }
    }
    
    private void drawItems() {
        final Dimension d = GuiDraw.getDisplayRes();
        GlStateManager.func_179128_n(5889);
        GlStateManager.func_179096_D();
        GlStateManager.func_179130_a(0.0, d.width * 16.0 / this.iconSize, d.height * 16.0 / this.iconSize, 0.0, 1000.0, 3000.0);
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179082_a(0.0f, 0.0f, 0.0f, 0.0f);
        GlStateManager.func_179086_m(16640);
        final int rows = d.height / this.boxSize;
        final int cols = d.width / this.boxSize;
        final int fit = rows * cols;
        RenderHelper.func_74520_c();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (int i = 0; this.drawIndex < ItemPanel.items.size() && i < fit; ++i) {
            final int x = i % cols * 18;
            final int y = i / cols * 18;
            GuiHelper.drawItem(x + 1, y + 1, ItemPanel.items.get(this.drawIndex));
            ++this.drawIndex;
        }
        GL11.glFlush();
    }
    
    private void exportItems() throws IOException {
        final BufferedImage img = this.screenshot();
        final int rows = img.getHeight() / this.boxSize;
        final int cols = img.getWidth() / this.boxSize;
        for (int fit = rows * cols, i = 0; this.parseIndex < ItemPanel.items.size() && i < fit; ++i) {
            final int x = i % cols * this.boxSize;
            final int y = i / cols * this.boxSize;
            this.exportImage(this.dir, img.getSubimage(x + this.borderSize, y + this.borderSize, this.iconSize, this.iconSize), ItemPanel.items.get(this.parseIndex));
            ++this.parseIndex;
        }
        if (this.parseIndex >= ItemPanel.items.size()) {
            this.returnScreen((ITextComponent)new TextComponentTranslation(this.opt.fullName() + ".icon.dumped", new Object[] { "dumps/itempanel_icons" }));
        }
    }
    
    public static String cleanFileName(final String name) {
        final StringBuilder cleanName = new StringBuilder();
        for (int i = 0; i < name.length(); ++i) {
            final int c = name.charAt(i);
            if (Arrays.binarySearch(GuiItemIconDumper.illegalChars, c) < 0) {
                cleanName.append((char)c);
            }
            else {
                cleanName.append('_');
            }
        }
        return cleanName.toString();
    }
    
    private void exportImage(final File dir, final BufferedImage img, final ItemStack stack) throws IOException {
        String name = TextFormatting.func_110646_a(GuiHelper.itemDisplayNameShort(stack));
        name = cleanFileName(name);
        File file = new File(dir, name + ".png");
        for (int i = 2; file.exists(); file = new File(dir, name + '_' + i + ".png"), ++i) {}
        ImageIO.write(img, "png", file);
    }
    
    private BufferedImage screenshot() {
        final Framebuffer fb = Minecraft.func_71410_x().func_147110_a();
        Dimension texSize;
        final Dimension mcSize = texSize = GuiDraw.getDisplayRes();
        if (OpenGlHelper.func_148822_b()) {
            texSize = new Dimension(fb.field_147622_a, fb.field_147620_b);
        }
        final int k = texSize.width * texSize.height;
        if (this.pixelBuffer == null || this.pixelBuffer.capacity() < k) {
            this.pixelBuffer = BufferUtils.createIntBuffer(k);
            this.pixelValues = new int[k];
        }
        GL11.glPixelStorei(3333, 1);
        GL11.glPixelStorei(3317, 1);
        this.pixelBuffer.clear();
        if (OpenGlHelper.func_148822_b()) {
            GlStateManager.func_179144_i(fb.field_147617_g);
            GL11.glGetTexImage(3553, 0, 32993, 33639, this.pixelBuffer);
        }
        else {
            GL11.glReadPixels(0, 0, texSize.width, texSize.height, 32993, 33639, this.pixelBuffer);
        }
        this.pixelBuffer.get(this.pixelValues);
        TextureUtil.func_147953_a(this.pixelValues, texSize.width, texSize.height);
        final BufferedImage img = new BufferedImage(mcSize.width, mcSize.height, 2);
        if (OpenGlHelper.func_148822_b()) {
            final int yOff = texSize.height - mcSize.height;
            for (int y = 0; y < mcSize.height; ++y) {
                for (int x = 0; x < mcSize.width; ++x) {
                    img.setRGB(x, y, this.pixelValues[(y + yOff) * texSize.width + x]);
                }
            }
        }
        else {
            img.setRGB(0, 0, texSize.width, this.field_146295_m, this.pixelValues, 0, texSize.width);
        }
        return img;
    }
    
    static {
        Arrays.sort(illegalChars = new int[] { 34, 60, 62, 124, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 58, 42, 63, 92, 47 });
    }
}
