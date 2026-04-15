// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.FontRenderer;
import slimeknights.mantle.client.book.data.element.ImageData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ElementImage extends SizedBookElement
{
    public ImageData image;
    public int colorMultiplier;
    
    public ElementImage(final ImageData image) {
        this(image, 16777215);
    }
    
    public ElementImage(final ImageData image, final int colorMultiplier) {
        this(image.x, image.y, image.width, image.height, image, colorMultiplier);
    }
    
    public ElementImage(final int x, final int y, final int width, final int height, final ImageData image) {
        this(x, y, width, height, image, image.colorMultiplier);
    }
    
    public ElementImage(int x, int y, int width, int height, final ImageData image, int colorMultiplier) {
        super(x, y, width, height);
        this.image = image;
        if (image.x != -1) {
            x = image.x;
        }
        if (image.y != -1) {
            y = image.y;
        }
        if (image.width != -1) {
            width = image.width;
        }
        if (image.height != -1) {
            height = image.height;
        }
        if (image.colorMultiplier != 16777215) {
            colorMultiplier = image.colorMultiplier;
        }
        this.x = ((x == -1) ? 0 : x);
        this.y = ((y == -1) ? 0 : y);
        this.width = width;
        this.height = height;
        this.colorMultiplier = colorMultiplier;
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        final float r = (this.colorMultiplier >> 16 & 0xFF) / 255.0f;
        final float g = (this.colorMultiplier >> 8 & 0xFF) / 255.0f;
        final float b = (this.colorMultiplier & 0xFF) / 255.0f;
        GlStateManager.func_179124_c(r, g, b);
        if (this.image.item == null) {
            this.renderEngine.func_110577_a(this.image.location);
            func_152125_a(this.x, this.y, (float)this.image.u, (float)this.image.v, this.image.uw, this.image.vh, this.width, this.height, (float)this.image.texWidth, (float)this.image.texHeight);
        }
        else {
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a((float)this.width, (float)this.height, 1.0f);
            RenderHelper.func_74520_c();
            this.mc.func_175599_af().func_180450_b((ItemStack)this.image.item.getItems().get(0), this.x, this.y);
            RenderHelper.func_74518_a();
            GlStateManager.func_179121_F();
        }
    }
}
