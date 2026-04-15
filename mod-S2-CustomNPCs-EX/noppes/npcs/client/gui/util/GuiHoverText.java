// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import java.util.List;
import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;

public class GuiHoverText extends GuiScreen
{
    private int x;
    private int y;
    public int id;
    protected static final ResourceLocation buttonTextures;
    private String text;
    
    public GuiHoverText(final int id, final String text, final int x, final int y) {
        this.text = text;
        this.id = id;
        this.x = x;
        this.y = y;
    }
    
    public void func_73863_a(final int par1, final int par2, final float par3) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiHoverText.buttonTextures);
        this.func_73729_b(this.x, this.y, 0, 0, 12, 12);
        if (this.inArea(this.x, this.y, 12, 12, par1, par2)) {
            final List<String> lines = new ArrayList<String>();
            lines.add(this.text);
            this.drawHoveringText((List)lines, this.x + 8, this.y + 6, this.field_146289_q);
            GlStateManager.func_179140_f();
        }
    }
    
    public boolean inArea(final int x, final int y, final int width, final int height, final int mouseX, final int mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
    
    static {
        buttonTextures = new ResourceLocation("customnpcs:textures/gui/info.png");
    }
}
