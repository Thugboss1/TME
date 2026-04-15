// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery;

import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Rotation;
import codechicken.lib.vec.Cuboid6;
import com.google.common.collect.ImmutableList;
import codechicken.lib.util.VertexDataUtils;
import codechicken.lib.render.pipeline.IVertexOperation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.buffer.BakingVertexBuffer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import codechicken.lib.vec.uv.UVTransformation;
import org.apache.commons.lang3.tuple.Triple;
import net.minecraftforge.common.property.IExtendedBlockState;
import codechicken.lib.render.CCModel;
import codechicken.lib.texture.TextureUtils;
import codechicken.lib.model.bakery.generation.ISimpleBlockBakery;

public abstract class SimpleBlockRenderer implements ISimpleBlockBakery, TextureUtils.IIconRegister
{
    private static final CCModel[][] models;
    
    public abstract Triple<Integer, Integer, UVTransformation> getWorldTransforms(final IExtendedBlockState p0);
    
    public abstract Triple<Integer, Integer, UVTransformation> getItemTransforms(final ItemStack p0);
    
    public abstract boolean shouldCull();
    
    @Override
    public IExtendedBlockState handleState(final IExtendedBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state;
    }
    
    @Override
    public List<BakedQuad> bakeQuads(final EnumFacing face, final IExtendedBlockState state) {
        final BakingVertexBuffer buffer = BakingVertexBuffer.create();
        final Triple<Integer, Integer, UVTransformation> worldData = this.getWorldTransforms(state);
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.reset();
        ccrs.startDrawing(7, DefaultVertexFormats.field_176599_b, buffer);
        SimpleBlockRenderer.models[(int)worldData.getLeft()][(int)worldData.getMiddle()].render(ccrs, (IVertexOperation)worldData.getRight());
        buffer.func_178977_d();
        final List<BakedQuad> quads = buffer.bake();
        if (face == null && !this.shouldCull()) {
            return quads;
        }
        if (face != null) {
            return VertexDataUtils.sortFaceData(quads).get(face);
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    @Override
    public List<BakedQuad> bakeItemQuads(final EnumFacing face, final ItemStack stack) {
        final BakingVertexBuffer buffer = BakingVertexBuffer.create();
        final Triple<Integer, Integer, UVTransformation> worldData = this.getItemTransforms(stack);
        final CCRenderState ccrs = CCRenderState.instance();
        ccrs.reset();
        ccrs.startDrawing(7, DefaultVertexFormats.field_176599_b, buffer);
        SimpleBlockRenderer.models[(int)worldData.getLeft()][(int)worldData.getMiddle()].render(ccrs, (IVertexOperation)worldData.getRight());
        buffer.func_178977_d();
        final List<BakedQuad> quads = buffer.bake();
        if (face == null && !this.shouldCull()) {
            return quads;
        }
        if (face != null) {
            return VertexDataUtils.sortFaceData(quads).get(face);
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    static {
        models = new CCModel[6][4];
        final CCModel model = CCModel.quadModel(24).generateBlock(0, Cuboid6.full);
        for (int s = 0; s < 6; ++s) {
            for (int r = 0; r < 4; ++r) {
                final CCModel m = model.copy().apply(Rotation.sideOrientation(s, r).at(Vector3.center));
                m.computeNormals();
                m.shrinkUVs(5.0E-4);
                SimpleBlockRenderer.models[s][r] = m;
            }
        }
    }
}
