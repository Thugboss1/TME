// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.vec.uv;

import java.util.Iterator;
import java.util.LinkedList;
import com.google.common.collect.UnmodifiableIterator;
import codechicken.lib.math.MathHelper;
import codechicken.lib.vec.ITransformation;
import codechicken.lib.vec.IrreversibleTransformationException;
import codechicken.lib.render.CCRenderState;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.apache.commons.lang3.tuple.Triple;
import com.google.common.collect.ImmutableList;

public class IconVertexRangeUVTransform extends UVTransformation
{
    private final ImmutableList<Triple<Integer, Integer, TextureAtlasSprite>> transformMap;
    
    private IconVertexRangeUVTransform(final List<Triple<Integer, Integer, TextureAtlasSprite>> transformMap) {
        this.transformMap = (ImmutableList<Triple<Integer, Integer, TextureAtlasSprite>>)ImmutableList.copyOf((Collection)transformMap);
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    @Override
    public void operate(final CCRenderState state) {
        final UV uv = state.vert.uv;
        final int index = state.vertexIndex;
        final TextureAtlasSprite sprite = this.getSpriteForVertexIndex(index);
        if (sprite == null) {
            return;
        }
        uv.u = sprite.func_94214_a(uv.u * 16.0);
        uv.v = sprite.func_94207_b(uv.v * 16.0);
        state.sprite = this.getSpriteForVertexIndex(state.vertexIndex);
    }
    
    @Override
    public void apply(final UV uv) {
    }
    
    @Override
    public UVTransformation inverse() {
        throw new IrreversibleTransformationException(this);
    }
    
    public TextureAtlasSprite getSpriteForVertexIndex(final int index) {
        for (final Triple<Integer, Integer, TextureAtlasSprite> entry : this.transformMap) {
            if (MathHelper.between((int)entry.getLeft(), index, (int)entry.getMiddle())) {
                return (TextureAtlasSprite)entry.getRight();
            }
        }
        return null;
    }
    
    public static class Builder
    {
        private LinkedList<Triple<Integer, Integer, TextureAtlasSprite>> transformMap;
        
        private Builder() {
            this.transformMap = new LinkedList<Triple<Integer, Integer, TextureAtlasSprite>>();
        }
        
        public IconVertexRangeUVTransform build() {
            return new IconVertexRangeUVTransform(this.transformMap, null);
        }
        
        public Builder addTransform(final int start, final int end, final TextureAtlasSprite sprite) {
            for (final Triple<Integer, Integer, TextureAtlasSprite> entry : this.transformMap) {
                if (MathHelper.between((int)entry.getLeft(), start, (int)entry.getMiddle()) || MathHelper.between((int)entry.getLeft(), end, (int)entry.getMiddle())) {
                    throw new IllegalArgumentException("Unable to have overlapping sprite transforms!");
                }
            }
            this.transformMap.add((Triple<Integer, Integer, TextureAtlasSprite>)Triple.of((Object)start, (Object)end, (Object)sprite));
            return this;
        }
    }
}
