// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TextureElement<T extends IElementGUI> extends Element<T>
{
    private ResourceLocation texture;
    private int u;
    private int v;
    
    public TextureElement(final T gui, final ResourceLocation texture, final float posX, final float posY, final int u, final int v, final int width, final int height) {
        super(gui, posX, posY, width, height);
        this.texture = texture;
        this.u = u;
        this.v = v;
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        this.gui.getTextureManager().func_110577_a(this.texture);
        this.gui.drawTexturedModalRect(this.getPosX(), this.getPosY(), this.u, this.v, this.getWidth(), this.getHeight());
    }
}
