// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.IBakedModel;

class ColorApplicatorBakedModel implements IBakedModel
{
    private final IBakedModel baseModel;
    private final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    private final EnumMap<EnumFacing, List<BakedQuad>> quadsBySide;
    private final List<BakedQuad> generalQuads;
    
    ColorApplicatorBakedModel(final IBakedModel baseModel, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> map, final TextureAtlasSprite texDark, final TextureAtlasSprite texMedium, final TextureAtlasSprite texBright) {
        this.baseModel = baseModel;
        this.transforms = map;
        this.generalQuads = this.fixQuadTint(null, texDark, texMedium, texBright);
        this.quadsBySide = new EnumMap<EnumFacing, List<BakedQuad>>(EnumFacing.class);
        for (final EnumFacing facing : EnumFacing.values()) {
            this.quadsBySide.put(facing, this.fixQuadTint(facing, texDark, texMedium, texBright));
        }
    }
    
    private List<BakedQuad> fixQuadTint(final EnumFacing facing, final TextureAtlasSprite texDark, final TextureAtlasSprite texMedium, final TextureAtlasSprite texBright) {
        final List<BakedQuad> quads = this.baseModel.func_188616_a((IBlockState)null, facing, 0L);
        final List<BakedQuad> result = new ArrayList<BakedQuad>(quads.size());
        for (final BakedQuad quad : quads) {
            int tint;
            if (quad.func_187508_a() == texDark) {
                tint = 1;
            }
            else if (quad.func_187508_a() == texMedium) {
                tint = 2;
            }
            else {
                if (quad.func_187508_a() != texBright) {
                    result.add(quad);
                    continue;
                }
                tint = 3;
            }
            final BakedQuad newQuad = new BakedQuad(quad.func_178209_a(), tint, quad.func_178210_d(), quad.func_187508_a(), quad.shouldApplyDiffuseLighting(), quad.getFormat());
            result.add(newQuad);
        }
        return result;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side == null) {
            return this.generalQuads;
        }
        return this.quadsBySide.get(side);
    }
    
    public boolean func_177555_b() {
        return this.baseModel.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.baseModel.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.baseModel.func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.baseModel.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.baseModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.baseModel.func_188617_f();
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType type) {
        return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, type);
    }
}
