// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.model;

import net.minecraftforge.common.model.TRSRTransformation;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import com.mojang.authlib.GameProfile;
import java.util.concurrent.ExecutionException;
import appeng.core.AELog;
import appeng.api.implementations.items.IBiometricCard;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import appeng.api.util.AEColor;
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
import net.minecraft.client.renderer.block.model.IBakedModel;

class BiometricCardBakedModel implements IBakedModel
{
    private final VertexFormat format;
    private final IBakedModel baseModel;
    private final TextureAtlasSprite texture;
    private final int hash;
    private final Cache<Integer, BiometricCardBakedModel> modelCache;
    private final ImmutableList<BakedQuad> generalQuads;
    
    BiometricCardBakedModel(final VertexFormat format, final IBakedModel baseModel, final TextureAtlasSprite texture) {
        this(format, baseModel, texture, 0, createCache());
    }
    
    private BiometricCardBakedModel(final VertexFormat format, final IBakedModel baseModel, final TextureAtlasSprite texture, final int hash, final Cache<Integer, BiometricCardBakedModel> modelCache) {
        this.format = format;
        this.baseModel = baseModel;
        this.texture = texture;
        this.hash = hash;
        this.generalQuads = (ImmutableList<BakedQuad>)ImmutableList.copyOf((Collection)this.buildGeneralQuads());
        this.modelCache = modelCache;
    }
    
    private static Cache<Integer, BiometricCardBakedModel> createCache() {
        return (Cache<Integer, BiometricCardBakedModel>)CacheBuilder.newBuilder().maximumSize(100L).build();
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
        AEColor col = AEColor.values()[Math.abs(3 + this.hash) % AEColor.values().length];
        if (this.hash == 0) {
            col = AEColor.BLACK;
        }
        for (int x = 0; x < 8; ++x) {
            for (int y = 0; y < 6; ++y) {
                final boolean isLit = x != 0 && y != 0 && x != 7 && y != 5 && ((this.hash & 1 << x) != 0x0 || (this.hash & 1 << y) != 0x0);
                if (isLit) {
                    builder.setColorRGB(col.mediumVariant);
                }
                else {
                    final float scale = 0.0011764707f;
                    builder.setColorRGB((col.blackVariant >> 16 & 0xFF) * 0.0011764707f, (col.blackVariant >> 8 & 0xFF) * 0.0011764707f, (col.blackVariant & 0xFF) * 0.0011764707f);
                }
                builder.addCube((float)(4 + x), (float)(6 + y), 7.5f, (float)(4 + x + 1), (float)(6 + y + 1), 8.5f);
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
                String username = "";
                if (stack.func_77973_b() instanceof IBiometricCard) {
                    final GameProfile gp = ((IBiometricCard)stack.func_77973_b()).getProfile(stack);
                    if (gp != null) {
                        if (gp.getId() != null) {
                            username = gp.getId().toString();
                        }
                        else {
                            username = gp.getName();
                        }
                    }
                }
                final int hash = username.isEmpty() ? 0 : username.hashCode();
                if (hash == 0) {
                    return (IBakedModel)BiometricCardBakedModel.this;
                }
                try {
                    return (IBakedModel)BiometricCardBakedModel.this.modelCache.get((Object)hash, () -> new BiometricCardBakedModel(BiometricCardBakedModel.this.format, BiometricCardBakedModel.this.baseModel, BiometricCardBakedModel.this.texture, hash, BiometricCardBakedModel.this.modelCache, null));
                }
                catch (final ExecutionException e) {
                    AELog.error(e);
                    return (IBakedModel)BiometricCardBakedModel.this;
                }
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
}
