// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.gui.GuiCCButton;

public class PatreonButton extends GuiCCButton
{
    public PatreonButton(final int x, final int y, final int width, final int height) {
        super(x, y, width, height, (String)null);
    }
    
    public void drawButtonTex(final int mousex, final int mousey) {
        super.drawButtonTex(mousex, mousey);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        TextureUtils.changeTexture("nei:textures/patreon_neon.png");
        final int texh = this.height - 4;
        final int texw = texh * 4;
        func_146110_a(this.x + this.width / 2 - texw / 2, this.y + this.height / 2 - texh / 2, 0.0f, 0.0f, texw, texh, (float)texw, (float)texh);
    }
}
