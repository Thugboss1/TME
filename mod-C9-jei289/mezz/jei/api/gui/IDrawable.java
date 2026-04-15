// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import net.minecraft.client.Minecraft;

public interface IDrawable
{
    int getWidth();
    
    int getHeight();
    
    default void draw(final Minecraft minecraft) {
        this.draw(minecraft, 0, 0);
    }
    
    void draw(final Minecraft p0, final int p1, final int p2);
}
