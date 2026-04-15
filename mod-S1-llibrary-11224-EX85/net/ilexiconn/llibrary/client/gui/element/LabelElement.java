// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.ilexiconn.llibrary.LLibrary;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class LabelElement<T extends IElementGUI> extends Element<T>
{
    private String text;
    
    public LabelElement(final T handler, final String text, final float posX, final float posY) {
        super(handler, posX, posY, 0, 0);
        this.text = text;
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        this.gui.getFontRenderer().func_175065_a(this.text, this.getPosX(), this.getPosY(), LLibrary.CONFIG.getTextColor(), false);
    }
}
