// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.widgets;

import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.gui.GuiButton;

public class GuiTabButton extends GuiButton implements ITooltip
{
    private final RenderItem itemRenderer;
    private final String message;
    private int hideEdge;
    private int myIcon;
    private ItemStack myItem;
    
    public GuiTabButton(final int x, final int y, final int ico, final String message, final RenderItem ir) {
        super(0, 0, 16, "");
        this.hideEdge = 0;
        this.myIcon = -1;
        this.field_146128_h = x;
        this.field_146129_i = y;
        this.field_146120_f = 22;
        this.field_146121_g = 22;
        this.myIcon = ico;
        this.message = message;
        this.itemRenderer = ir;
    }
    
    public GuiTabButton(final int x, final int y, final ItemStack ico, final String message, final RenderItem ir) {
        super(0, 0, 16, "");
        this.hideEdge = 0;
        this.myIcon = -1;
        this.field_146128_h = x;
        this.field_146129_i = y;
        this.field_146120_f = 22;
        this.field_146121_g = 22;
        this.myItem = ico;
        this.message = message;
        this.itemRenderer = ir;
    }
    
    public void func_191745_a(final Minecraft minecraft, final int x, final int y, final float partial) {
        if (this.field_146125_m) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            minecraft.field_71446_o.func_110577_a(new ResourceLocation("appliedenergistics2", "textures/guis/states.png"));
            this.field_146123_n = (x >= this.field_146128_h && y >= this.field_146129_i && x < this.field_146128_h + this.field_146120_f && y < this.field_146129_i + this.field_146121_g);
            int uv_x = (this.hideEdge > 0) ? 11 : 13;
            final int offsetX = (this.hideEdge > 0) ? 1 : 0;
            this.func_73729_b(this.field_146128_h, this.field_146129_i, uv_x * 16, 0, 25, 22);
            if (this.myIcon >= 0) {
                final int uv_y = (int)Math.floor(this.myIcon / 16);
                uv_x = this.myIcon - uv_y * 16;
                this.func_73729_b(offsetX + this.field_146128_h + 3, this.field_146129_i + 3, uv_x * 16, uv_y * 16, 16, 16);
            }
            this.func_146119_b(minecraft, x, y);
            if (this.myItem != null) {
                this.field_73735_i = 100.0f;
                this.itemRenderer.field_77023_b = 100.0f;
                GlStateManager.func_179126_j();
                RenderHelper.func_74520_c();
                this.itemRenderer.func_180450_b(this.myItem, offsetX + this.field_146128_h + 3, this.field_146129_i + 3);
                GlStateManager.func_179097_i();
                this.itemRenderer.field_77023_b = 0.0f;
                this.field_73735_i = 0.0f;
            }
        }
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public int xPos() {
        return this.field_146128_h;
    }
    
    public int yPos() {
        return this.field_146129_i;
    }
    
    public int getWidth() {
        return 22;
    }
    
    public int getHeight() {
        return 22;
    }
    
    public boolean isVisible() {
        return this.field_146125_m;
    }
    
    public int getHideEdge() {
        return this.hideEdge;
    }
    
    public void setHideEdge(final int hideEdge) {
        this.hideEdge = hideEdge;
    }
}
