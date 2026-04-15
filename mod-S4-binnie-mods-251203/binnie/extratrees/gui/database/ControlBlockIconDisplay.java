// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.gui.database;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Point;
import binnie.core.api.gui.IWidget;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import binnie.core.gui.controls.core.Control;

public class ControlBlockIconDisplay extends Control
{
    private final TextureAtlasSprite icon;
    
    public ControlBlockIconDisplay(final IWidget parent, final int x, final int y, final TextureAtlasSprite icon) {
        super(parent, x, y, 18, 18);
        this.icon = icon;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        RenderUtil.drawSprite(Point.ZERO, this.icon);
    }
}
