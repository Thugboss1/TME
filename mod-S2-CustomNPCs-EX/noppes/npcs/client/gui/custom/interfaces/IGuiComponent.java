// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.custom.interfaces;

import noppes.npcs.api.gui.ICustomGuiComponent;
import net.minecraft.client.Minecraft;

public interface IGuiComponent
{
    int getID();
    
    void onRender(final Minecraft p0, final int p1, final int p2, final int p3, final float p4);
    
    ICustomGuiComponent toComponent();
}
