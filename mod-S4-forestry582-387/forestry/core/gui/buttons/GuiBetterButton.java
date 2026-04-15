// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.buttons;

import forestry.core.render.ForestryResource;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import forestry.core.gui.tooltips.ToolTip;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.tooltips.IToolTipProvider;
import net.minecraft.client.gui.GuiButton;

@SideOnly(Side.CLIENT)
public class GuiBetterButton extends GuiButton implements IToolTipProvider
{
    public static final ResourceLocation TEXTURE;
    protected IButtonTextureSet texture;
    @Nullable
    private ToolTip toolTip;
    private boolean useTexWidth;
    
    public GuiBetterButton(final int id, final int x, final int y, final IButtonTextureSet texture) {
        super(id, x, y, texture.getWidth(), texture.getHeight(), "");
        this.useTexWidth = false;
        this.texture = texture;
        this.useTexWidth = true;
    }
    
    public GuiBetterButton setTexture(final IButtonTextureSet texture) {
        this.texture = texture;
        this.field_146120_f = texture.getWidth();
        this.field_146121_g = texture.getHeight();
        return this;
    }
    
    public GuiBetterButton setUseTextureWidth() {
        this.useTexWidth = true;
        return this;
    }
    
    public GuiBetterButton setGuiWidth(final int width) {
        this.field_146120_f = width;
        this.useTexWidth = false;
        return this;
    }
    
    public GuiBetterButton setLabel(final String label) {
        this.field_146126_j = label;
        return this;
    }
    
    public int getWidth() {
        return this.field_146120_f;
    }
    
    public int getHeight() {
        return this.texture.getHeight();
    }
    
    public int getTextColor(final boolean mouseOver) {
        if (!this.field_146124_l) {
            return -6250336;
        }
        if (mouseOver) {
            return 16777120;
        }
        return 14737632;
    }
    
    public boolean isMouseOverButton(final int mouseX, final int mouseY) {
        return mouseX >= this.field_146128_h && mouseY >= this.field_146129_i && mouseX < this.field_146128_h + this.getWidth() && mouseY < this.field_146129_i + this.getHeight();
    }
    
    public void func_191745_a(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.field_146125_m) {
            return;
        }
        final FontRenderer fontrenderer = minecraft.field_71466_p;
        minecraft.func_110434_K().func_110577_a(GuiBetterButton.TEXTURE);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int xOffset = this.texture.getX();
        final int yOffset = this.texture.getY();
        final int h = this.texture.getHeight();
        final int w = this.texture.getWidth();
        final boolean mouseOver = this.isMouseOverButton(mouseX, mouseY);
        final int hoverState = this.func_146114_a(mouseOver);
        if (this.useTexWidth) {
            this.func_73729_b(this.field_146128_h, this.field_146129_i, xOffset, yOffset + hoverState * h, w, h);
        }
        else {
            this.func_73729_b(this.field_146128_h, this.field_146129_i, xOffset, yOffset + hoverState * h, this.field_146120_f / 2, h);
            this.func_73729_b(this.field_146128_h + this.field_146120_f / 2, this.field_146129_i, xOffset + w - this.field_146120_f / 2, yOffset + hoverState * h, this.field_146120_f / 2, h);
        }
        this.func_146119_b(minecraft, mouseX, mouseY);
        this.func_73732_a(fontrenderer, this.field_146126_j, this.field_146128_h + this.getWidth() / 2, this.field_146129_i + (h - 8) / 2, this.getTextColor(mouseOver));
    }
    
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        return this.toolTip;
    }
    
    public void setToolTip(final ToolTip tips) {
        this.toolTip = tips;
    }
    
    public boolean isToolTipVisible() {
        return this.field_146125_m;
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.isMouseOverButton(mouseX, mouseY);
    }
    
    static {
        TEXTURE = new ForestryResource("textures/gui/buttons.png");
    }
}
