// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.minecraft.control;

import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Point;
import binnie.core.api.gui.IBinnieSprite;
import binnie.core.BinnieCore;
import net.minecraft.util.ResourceLocation;
import binnie.core.api.gui.IWidget;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.controls.core.Control;

@SideOnly(Side.CLIENT)
public class ControlIconDisplay extends Control
{
    private final TextureAtlasSprite sprite;
    
    public ControlIconDisplay(final IWidget parent, final int x, final int y) {
        super(parent, x, y, 16, 16);
        this.sprite = null;
    }
    
    public ControlIconDisplay(final IWidget parent, final int x, final int y, final ResourceLocation icon) {
        super(parent, x, y, 16, 16);
        this.sprite = BinnieCore.getBinnieProxy().getTextureAtlasSprite(icon);
    }
    
    public ControlIconDisplay(final IWidget parent, final int x, final int y, final IBinnieSprite sprite) {
        super(parent, x, y, 16, 16);
        this.sprite = sprite.getSprite();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderForeground(final int guiWidth, final int guiHeight) {
        RenderUtil.drawSprite(Point.ZERO, this.sprite);
    }
}
