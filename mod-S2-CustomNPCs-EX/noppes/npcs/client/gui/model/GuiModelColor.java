// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.model;

import java.awt.image.BufferedImage;
import net.minecraft.client.resources.IResource;
import java.io.InputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiButton;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcTextField;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;
import noppes.npcs.client.gui.util.ITextfieldListener;
import noppes.npcs.client.gui.util.SubGuiInterface;

public class GuiModelColor extends SubGuiInterface implements ITextfieldListener
{
    private GuiScreen parent;
    private static final ResourceLocation colorPicker;
    private static final ResourceLocation colorgui;
    private int colorX;
    private int colorY;
    private GuiNpcTextField textfield;
    public int color;
    private ColorCallback callback;
    
    public GuiModelColor(final GuiScreen parent, final int color, final ColorCallback callback) {
        this.parent = parent;
        this.callback = callback;
        this.ySize = 230;
        this.closeOnEsc = false;
        this.background = GuiModelColor.colorgui;
        this.color = color;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.colorX = this.guiLeft + 4;
        this.colorY = this.guiTop + 50;
        this.addTextField(this.textfield = new GuiNpcTextField(0, this, this.guiLeft + 35, this.guiTop + 25, 60, 20, this.getColor()));
        this.addButton(new GuiNpcButton(66, this.guiLeft + 107, this.guiTop + 8, 20, 20, "X"));
        this.textfield.func_146193_g(this.color);
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) {
        if (guibutton.field_146127_k == 66) {
            this.close();
        }
    }
    
    @Override
    public void func_73869_a(final char c, final int i) {
        final String prev = this.textfield.func_146179_b();
        super.func_73869_a(c, i);
        final String newText = this.textfield.func_146179_b();
        if (newText.equals(prev)) {
            return;
        }
        try {
            this.color = Integer.parseInt(this.textfield.func_146179_b(), 16);
            this.callback.color(this.color);
            this.textfield.func_146193_g(this.color);
        }
        catch (final NumberFormatException e) {
            this.textfield.func_146180_a(prev);
        }
    }
    
    @Override
    public void func_73863_a(final int par1, final int par2, final float par3) {
        super.func_73863_a(par1, par2, par3);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiModelColor.colorPicker);
        this.func_73729_b(this.colorX, this.colorY, 0, 0, 120, 120);
    }
    
    @Override
    public void func_73864_a(final int i, final int j, final int k) {
        super.func_73864_a(i, j, k);
        if (i < this.colorX || i > this.colorX + 120 || j < this.colorY || j > this.colorY + 120) {
            return;
        }
        InputStream stream = null;
        try {
            final IResource resource = this.field_146297_k.func_110442_L().func_110536_a(GuiModelColor.colorPicker);
            final BufferedImage bufferedimage = ImageIO.read(stream = resource.func_110527_b());
            final int color = bufferedimage.getRGB((i - this.guiLeft - 4) * 4, (j - this.guiTop - 50) * 4) & 0xFFFFFF;
            if (color != 0) {
                this.color = color;
                this.callback.color(color);
                this.textfield.func_146193_g(color);
                this.textfield.func_146180_a(this.getColor());
            }
        }
        catch (final IOException ex) {}
        finally {
            if (stream != null) {
                try {
                    stream.close();
                }
                catch (final IOException ex2) {}
            }
        }
    }
    
    @Override
    public void unFocused(final GuiNpcTextField textfield) {
        try {
            this.color = Integer.parseInt(textfield.func_146179_b(), 16);
        }
        catch (final NumberFormatException e) {
            this.color = 0;
        }
        this.callback.color(this.color);
        textfield.func_146193_g(this.color);
    }
    
    public String getColor() {
        String str;
        for (str = Integer.toHexString(this.color); str.length() < 6; str = "0" + str) {}
        return str;
    }
    
    @Override
    public void save() {
    }
    
    static {
        colorPicker = new ResourceLocation("moreplayermodels:textures/gui/color.png");
        colorgui = new ResourceLocation("moreplayermodels:textures/gui/color_gui.png");
    }
    
    public interface ColorCallback
    {
        void color(final int p0);
    }
}
