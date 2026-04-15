// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import org.lwjgl.util.Rectangle;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;

public class GuiComp
{
    protected static final Minecraft minecraft;
    protected static final FontRenderer fontRenderer;
    private final Rectangle rect;
    
    public GuiComp() {
        this.rect = new Rectangle();
    }
    
    public Rectangle getRect() {
        return this.rect;
    }
    
    static {
        minecraft = Minecraft.func_71410_x();
        fontRenderer = GuiComp.minecraft.field_71466_p;
    }
}
