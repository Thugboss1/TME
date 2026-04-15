// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import codechicken.lib.vec.uv.UVTransformation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.lighting.LightModel;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.vec.Rotation;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.Potentiometer;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.EnumFacing;
import codechicken.lib.vec.Transformation;
import codechicken.lib.vec.Translation;
import codechicken.lib.vec.Matrix4;
import net.minecraft.world.IBlockAccess;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.vec.uv.IconTransformation;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.BufferBuilder;
import codechicken.lib.vec.Vertex5;
import codechicken.lib.vec.uv.UV;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Cuboid6;
import codechicken.lib.render.CCModel;
import com.brandon3055.draconicevolution.blocks.tileentity.TilePotentiometer;
import net.minecraftforge.client.model.animation.FastTESR;

public class RenderTilePotentiometer extends FastTESR<TilePotentiometer>
{
    private static CCModel model;
    
    public RenderTilePotentiometer() {
        final double pxl = 0.0625;
        final double ls = pxl * 2.5;
        final double rs = pxl * 1.5;
        final double fe = pxl * 7.0;
        final double be = pxl * 0.0;
        final double bh = pxl * 3.0;
        final double fh = pxl * 0.5;
        int i = 24;
        (RenderTilePotentiometer.model = CCModel.quadModel(40)).generateBlock(0, new Cuboid6(0.0, 0.0, 0.0, pxl * 4.0, pxl, pxl * 4.0));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(ls, bh, be), new UV(ls, be));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(ls, fh, fe), new UV(ls, fe));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(rs, fh, fe), new UV(rs, fe));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(rs, bh, be), new UV(rs, be));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(ls, 0.0, fe), new UV(0.0, fe));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(ls, 0.0, be), new UV(0.0, be));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(ls, bh, be), new UV(bh, be));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(ls, fh, fe), new UV(fh, fe));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(rs, 0.0, fe), new UV(0.0, fe));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(rs, 0.0, be), new UV(0.0, be));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(rs, bh, be), new UV(bh, be));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(rs, fh, fe), new UV(fh, fe));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(ls, pxl, be), new UV(ls, 0.0));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(rs, pxl, be), new UV(rs, 0.0));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(rs, bh, be), new UV(rs, bh));
        RenderTilePotentiometer.model.verts[i++] = new Vertex5(new Vector3(ls, bh, be), new UV(ls, bh));
        RenderTilePotentiometer.model.computeNormals();
        RenderTilePotentiometer.model.computeLightCoords();
    }
    
    public void renderTileEntityFast(final TilePotentiometer te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial, final BufferBuilder buffer) {
        final TextureAtlasSprite stoneTex = TextureUtils.getBlockTexture("planks_oak");
        final UVTransformation iconTransform = (UVTransformation)new IconTransformation(stoneTex);
        final CCRenderState state = CCRenderState.instance();
        state.reset();
        state.bind(buffer);
        state.setBrightness((IBlockAccess)te.func_145831_w(), te.func_174877_v());
        final double pxl = 0.0625;
        final Matrix4 mat = new Matrix4();
        mat.apply((Transformation)new Translation(x, y, z));
        mat.apply(Rotation.sideOrientation(((EnumFacing)te.getState((Block)DEFeatures.potentiometer).func_177229_b((IProperty)Potentiometer.FACING)).func_176734_d().func_176745_a(), 0).at(Vector3.center));
        mat.apply((Transformation)new Translation(6.0 * pxl, pxl, 6.0 * pxl));
        mat.apply(new Rotation(te.POWER.value * 22.5 * -0.017453292519943, 0.0, 1.0, 0.0).at(new Vector3(pxl * 2.0, 0.0, pxl * 2.0)));
        RenderTilePotentiometer.model.render(state, new IVertexOperation[] { (IVertexOperation)LightModel.standardLightModel, (IVertexOperation)iconTransform, (IVertexOperation)mat });
    }
}
