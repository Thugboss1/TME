// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.client.model.component;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.jaquadro.minecraft.chameleon.Chameleon;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawers;
import com.jaquadro.minecraft.chameleon.render.ChamRender;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.ResourceLocation;
import com.jaquadro.minecraft.chameleon.model.WrappedChamModel;

public class DrawerSealedModel extends WrappedChamModel
{
    public static final ResourceLocation iconTapeCover;
    
    public DrawerSealedModel(final IBakedModel model, final IBlockState state, final boolean mergeLayers) {
        super(model, state, mergeLayers, new Object[0]);
    }
    
    protected void renderMippedLayer(final ChamRender renderer, final IBlockState state, final Object... args) {
        if (!(state.func_177230_c() instanceof BlockDrawers)) {
            return;
        }
        final BlockDrawers block = (BlockDrawers)state.func_177230_c();
        final float depth = block.isHalfDepth(state) ? 0.5f : 1.0f;
        final TextureAtlasSprite iconTape = Chameleon.instance.iconRegistry.getIcon(DrawerSealedModel.iconTapeCover);
        renderer.startBaking(DefaultVertexFormats.field_176599_b, 0);
        renderer.setRenderBounds(0.0, 0.0, (double)(0.995f - depth), 1.0, 1.0, 1.0);
        renderer.bakeFace(ChamRender.FACE_ZNEG, state, iconTape, false);
        renderer.stopBaking();
    }
    
    static {
        iconTapeCover = new ResourceLocation("storagedrawers:blocks/tape");
    }
}
