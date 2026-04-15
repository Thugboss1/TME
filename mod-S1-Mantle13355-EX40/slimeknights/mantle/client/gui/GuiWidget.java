// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class GuiWidget
{
    public int xPos;
    public int yPos;
    public int height;
    public int width;
    
    public abstract void draw();
    
    public void setPosition(final int x, final int y) {
        this.xPos = x;
        this.yPos = y;
    }
    
    public void setSize(final int width, final int height) {
        this.width = width;
        this.height = height;
    }
}
