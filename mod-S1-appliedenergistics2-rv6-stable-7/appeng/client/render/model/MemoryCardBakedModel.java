// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import java.util.Arrays;
import net.minecraftforge.common.model.TRSRTransformation;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import java.util.concurrent.ExecutionException;
import appeng.core.AELog;
import appeng.api.implementations.items.IMemoryCard;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import appeng.client.render.cablebus.CubeBuilder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import com.google.common.cache.CacheBuilder;
import java.util.Collection;
import net.minecraft.client.renderer.block.model.BakedQuad;
import com.google.common.collect.ImmutableList;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import appeng.api.util.AEColor;
import net.minecraft.client.renderer.block.model.IBakedModel;

class MemoryCardBakedModel implements IBakedModel
{
    private static final AEColor[] DEFAULT_COLOR_CODE;
    private final VertexFormat format;
    private final IBakedModel baseModel;
    private final TextureAtlasSprite texture;
    private final AEColor[] colorCode;
    private final Cache<CacheKey, MemoryCardBakedModel> modelCache;
    private final ImmutableList<BakedQuad> generalQuads;
    
    MemoryCardBakedModel(final VertexFormat format, final IBakedModel baseModel, final TextureAtlasSprite texture) {
        this(format, baseModel, texture, MemoryCardBakedModel.DEFAULT_COLOR_CODE, createCache());
    }
    
    private MemoryCardBakedModel(final VertexFormat format, final IBakedModel baseModel, final TextureAtlasSprite texture, final AEColor[] hash, final Cache<CacheKey, MemoryCardBakedModel> modelCache) {
        this.format = format;
        this.baseModel = baseModel;
        this.texture = texture;
        this.colorCode = hash;
        this.generalQuads = (ImmutableList<BakedQuad>)ImmutableList.copyOf((Collection)this.buildGeneralQuads());
        this.modelCache = modelCache;
    }
    
    private static Cache<CacheKey, MemoryCardBakedModel> createCache() {
        return (Cache<CacheKey, MemoryCardBakedModel>)CacheBuilder.newBuilder().maximumSize(100L).build();
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = this.baseModel.func_188616_a(state, side, rand);
        if (side != null) {
            return quads;
        }
        final List<BakedQuad> result = new ArrayList<BakedQuad>(quads.size() + this.generalQuads.size());
        result.addAll(quads);
        result.addAll((Collection<? extends BakedQuad>)this.generalQuads);
        return result;
    }
    
    private List<BakedQuad> buildGeneralQuads() {
        final CubeBuilder builder = new CubeBuilder(this.format);
        builder.setTexture(this.texture);
        for (int x = 0; x < 4; ++x) {
            for (int y = 0; y < 2; ++y) {
                final AEColor color = this.colorCode[x + y * 4];
                builder.setColorRGB(color.mediumVariant);
                builder.addCube((float)(7 + x), (float)(8 + (1 - y)), 7.5f, (float)(7 + x + 1), (float)(8 + (1 - y) + 1), 8.5f);
            }
        }
        return builder.getOutput();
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
        return new ItemOverrideList(Collections.emptyList()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                try {
                    if (stack.func_77973_b() instanceof IMemoryCard) {
                        final IMemoryCard memoryCard = (IMemoryCard)stack.func_77973_b();
                        final AEColor[] colors = memoryCard.getColorCode(stack);
                        return (IBakedModel)MemoryCardBakedModel.this.modelCache.get((Object)new CacheKey(colors), () -> new MemoryCardBakedModel(MemoryCardBakedModel.this.format, MemoryCardBakedModel.this.baseModel, MemoryCardBakedModel.this.texture, colors, MemoryCardBakedModel.this.modelCache, null));
                    }
                }
                catch (final ExecutionException e) {
                    AELog.error(e);
                }
                return (IBakedModel)MemoryCardBakedModel.this;
            }
        };
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType type) {
        if (this.baseModel instanceof IBakedModel) {
            final IBakedModel pam = this.baseModel;
            final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)pam.handlePerspective(type);
            return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, pair.getValue());
        }
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)TRSRTransformation.identity().getMatrix());
    }
    
    static {
        DEFAULT_COLOR_CODE = new AEColor[] { AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT, AEColor.TRANSPARENT };
    }
    
    private static class CacheKey
    {
        private final AEColor[] key;
        
        CacheKey(final AEColor[] key) {
            this.key = key;
        }
        
        @Override
        public int hashCode() {
            final int prime = 31;
            int result = 1;
            result = 31 * result + Arrays.hashCode(this.key);
            return result;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (this.getClass() != obj.getClass()) {
                return false;
            }
            final CacheKey other = (CacheKey)obj;
            return Arrays.equals(this.key, other.key);
        }
    }
}
