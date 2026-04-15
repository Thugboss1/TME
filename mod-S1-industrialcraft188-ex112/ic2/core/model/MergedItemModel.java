// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.model;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class MergedItemModel implements IBakedModel
{
    private static final int xDataIndex = 0;
    private static final int yDataIndex = 1;
    private static final int colorDataIndex = 3;
    private static final int uDataIndex = 4;
    private static final int vDataIndex = 5;
    private final IBakedModel parent;
    private final List<BakedQuad> mergedQuads;
    private final int retextureStart;
    private final int textureStride;
    private float[] currentUvs;
    private int[] currentColorMultipliers;
    
    public MergedItemModel(final IBakedModel parent, final List<BakedQuad> mergedQuads, final int retextureStart, final int textureStride) {
        this.parent = parent;
        this.mergedQuads = mergedQuads;
        this.retextureStart = retextureStart;
        this.textureStride = textureStride;
    }
    
    public MergedItemModel copy() {
        final List<BakedQuad> newMergedQuads = new ArrayList<BakedQuad>(this.mergedQuads);
        for (int i = this.retextureStart; i < this.mergedQuads.size(); ++i) {
            final BakedQuad oldQuad = this.mergedQuads.get(i);
            final int[] vertexData = Arrays.copyOf(oldQuad.func_178209_a(), oldQuad.func_178209_a().length);
            final BakedQuad newQuad = new BakedQuad(vertexData, oldQuad.func_178211_c(), oldQuad.func_178210_d(), oldQuad.func_187508_a(), oldQuad.shouldApplyDiffuseLighting(), oldQuad.getFormat());
            newMergedQuads.set(i, newQuad);
        }
        return new MergedItemModel(this.parent, newMergedQuads, this.retextureStart, this.textureStride);
    }
    
    public void setSprite(final TextureAtlasSprite sprite, final int colorMultiplier, final float uSShift, final float vSShift, final float uEShift, final float vEShift) {
        final boolean matchingUvs = this.currentUvs != null && this.currentUvs.length == 4 && this.currentUvs[0] == sprite.func_94209_e() && this.currentUvs[1] == sprite.func_94206_g() && this.currentUvs[2] == sprite.func_94212_f() && this.currentUvs[3] == sprite.func_94210_h();
        final boolean matchingColorMul = this.currentColorMultipliers != null && this.currentColorMultipliers[0] == colorMultiplier;
        if (!matchingUvs || !matchingColorMul) {
            if (!matchingUvs) {
                this.currentUvs = new float[] { sprite.func_94209_e(), sprite.func_94206_g(), sprite.func_94212_f(), sprite.func_94210_h() };
            }
            if (!matchingColorMul) {
                this.currentColorMultipliers = new int[] { colorMultiplier };
            }
            this.setSpriteUnchecked(uSShift, vSShift, uEShift, vEShift);
        }
    }
    
    public void setSprite(final float[] uvs, final int[] colorMultipliers, final float uSShift, final float vSShift, final float uEShift, final float vEShift) {
        final boolean matchingUvs = Arrays.equals(uvs, this.currentUvs);
        final boolean matchingColorMul = Arrays.equals(colorMultipliers, this.currentColorMultipliers);
        if (!matchingUvs || !matchingColorMul) {
            if (!matchingUvs) {
                this.currentUvs = uvs;
            }
            if (!matchingColorMul) {
                this.currentColorMultipliers = colorMultipliers;
            }
            this.setSpriteUnchecked(uSShift, vSShift, uEShift, vEShift);
        }
    }
    
    private void setSpriteUnchecked(final float uSShift, final float vSShift, final float uEShift, final float vEShift) {
        if (this.mergedQuads.size() - this.retextureStart > this.textureStride * this.currentColorMultipliers.length) {
            throw new IllegalStateException(String.format("mismatched size/stride/multipliers: retex-quads=%d, stride=%d, muls=%d", this.mergedQuads.size() - this.retextureStart, this.textureStride, this.currentColorMultipliers.length));
        }
        if (this.currentUvs.length != this.currentColorMultipliers.length * 4) {
            throw new IllegalStateException(String.format("mismatched uvs/multipliers: uvs=%d, muls=%d", this.currentUvs.length, this.currentColorMultipliers.length));
        }
        int texture = 0;
        for (int baseIdx = this.retextureStart; baseIdx < this.mergedQuads.size(); baseIdx += this.textureStride) {
            float uS = this.currentUvs[texture * 4];
            float vS = this.currentUvs[texture * 4 + 1];
            final float uE = this.currentUvs[texture * 4 + 2];
            final float vE = this.currentUvs[texture * 4 + 3];
            float du = uE - uS;
            float dv = vE - vS;
            du /= uEShift - uSShift;
            uS -= du * uSShift;
            dv /= vEShift - vSShift;
            vS -= dv * (1.0f - vEShift);
            final int colorMultiplier = mapColor(this.currentColorMultipliers[texture]);
            for (int i = 0; i < this.textureStride; ++i) {
                final int[] vertexData = this.mergedQuads.get(baseIdx + i).func_178209_a();
                for (int j = 0; j < 4; ++j) {
                    final int offset = j * VdUtil.dataStride;
                    vertexData[offset + 3] = colorMultiplier;
                    final float x = Float.intBitsToFloat(vertexData[offset + 0]);
                    final float y = Float.intBitsToFloat(vertexData[offset + 1]);
                    vertexData[offset + 4] = Float.floatToRawIntBits(uS + x * du);
                    vertexData[offset + 5] = Float.floatToRawIntBits(vS + y * dv);
                }
            }
            ++texture;
        }
    }
    
    private static int mapColor(final int color) {
        final int a = color >>> 24;
        if (a > 0) {
            return (color & 0xFF00FF00) | (color & 0xFF) << 16 | (color & 0xFF0000) >> 16;
        }
        return 0xFF000000 | (color & 0xFF00) | (color & 0xFF) << 16 | (color & 0xFF0000) >> 16;
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (side != null) {
            return this.parent.func_188616_a(state, side, rand);
        }
        return this.mergedQuads;
    }
    
    public boolean func_177555_b() {
        return this.parent.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.parent.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.parent.func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.parent.func_177554_e();
    }
    
    @Deprecated
    public ItemCameraTransforms func_177552_f() {
        return this.parent.func_177552_f();
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, this.parent.handlePerspective(cameraTransformType).getRight());
    }
    
    public ItemOverrideList func_188617_f() {
        return this.parent.func_188617_f();
    }
}
