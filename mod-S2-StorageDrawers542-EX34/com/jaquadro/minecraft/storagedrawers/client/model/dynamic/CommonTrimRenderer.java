// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.model.dynamic;

import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import com.jaquadro.minecraft.chameleon.render.helpers.ModularBoxRenderer;
import com.jaquadro.minecraft.chameleon.render.ChamRender;
import com.jaquadro.minecraft.chameleon.render.helpers.PanelBoxRenderer;

public class CommonTrimRenderer
{
    private final PanelBoxRenderer panelRenderer;
    
    public CommonTrimRenderer(final ChamRender renderer) {
        this.panelRenderer = new PanelBoxRenderer(renderer);
    }
    
    private void start() {
        this.panelRenderer.setTrimWidth(0.0625);
        this.panelRenderer.setTrimDepth(0.0);
        this.panelRenderer.setTrimColor(ModularBoxRenderer.COLOR_WHITE);
        this.panelRenderer.setPanelColor(ModularBoxRenderer.COLOR_WHITE);
    }
    
    public void render(final IBlockAccess world, final IBlockState state, final BlockPos pos, final TextureAtlasSprite iconSide, final TextureAtlasSprite iconTrim) {
        this.start();
        this.panelRenderer.setTrimIcon(iconTrim);
        this.panelRenderer.setPanelIcon(iconSide);
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            this.panelRenderer.renderFacePanel(dir, world, state, pos, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
            this.panelRenderer.renderFaceTrim(dir, world, state, pos, 0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
        }
    }
}
