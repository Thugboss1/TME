// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui;

import binnie.core.gui.resource.stylesheet.StyleSheetManager;
import binnie.core.gui.renderer.TextureRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class CraftGUI
{
    public static final TextureRenderer RENDER;
    public static StyleSheetManager styleSheetManager;
    
    static {
        RENDER = new TextureRenderer();
    }
}
