// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import net.minecraft.util.math.MathHelper;
import com.google.common.collect.Iterables;
import com.rwtema.extrautils2.utils.helpers.NullHelper;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import com.google.common.collect.Lists;
import com.rwtema.extrautils2.utils.client.GLState;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.block.model.IBakedModel;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.EnumMap;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.rwtema.extrautils2.compatibility.ICompatPerspectiveAwareModel;

public class MutableModel implements ICompatPerspectiveAwareModel
{
    public final List<BakedQuad> generalQuads;
    public final ImmutableList<ArrayList<BakedQuad>> sidedQuads;
    public final EnumMap<ItemCameraTransforms.TransformType, Pair<? extends IBakedModel, Matrix4f>> transformMap;
    public boolean ambientOcclusion;
    public TextureAtlasSprite tex;
    public boolean isGui3D;
    ItemOverrideList overrideList;
    private List<GLState<?>> states;
    
    public MutableModel(final EnumMap<ItemCameraTransforms.TransformType, Matrix4f> type) {
        this.generalQuads = Lists.newArrayList();
        this.sidedQuads = (ImmutableList<ArrayList<BakedQuad>>)ImmutableList.of((Object)Lists.newArrayList(), (Object)Lists.newArrayList(), (Object)Lists.newArrayList(), (Object)Lists.newArrayList(), (Object)Lists.newArrayList(), (Object)Lists.newArrayList());
        this.overrideList = new ItemOverrideList((List)ImmutableList.of()) {
            @Nonnull
            public IBakedModel handleItemState(@Nonnull final IBakedModel originalModel, final ItemStack stack, @Nonnull final World world, @Nonnull final EntityLivingBase entity) {
                return originalModel;
            }
        };
        this.transformMap = Transforms.createMap((IBakedModel)this, type);
    }
    
    public void clear() {
        this.tex = null;
        this.states = null;
        this.generalQuads.clear();
        for (final ArrayList<BakedQuad> sidedQuad : this.sidedQuads) {
            sidedQuad.clear();
        }
        for (final Pair<? extends IBakedModel, Matrix4f> pair : this.transformMap.values()) {
            final IBakedModel model = (IBakedModel)pair.getKey();
            if (model instanceof MutableModel && model != this) {
                ((MutableModel)model).clear();
            }
        }
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (side == null) {
            return (List<BakedQuad>)ImmutableList.copyOf((Collection)this.generalQuads);
        }
        return (List<BakedQuad>)ImmutableList.copyOf((Collection)this.sidedQuads.get(side.func_176745_a()));
    }
    
    public boolean func_177555_b() {
        return this.ambientOcclusion;
    }
    
    public void addGLState(final GLState<?> state) {
        if (this.states == null) {
            this.states = new ArrayList<GLState<?>>();
        }
        this.states.add(state);
    }
    
    public boolean func_177556_c() {
        return this.isGui3D;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        TextureAtlasSprite tex = this.tex;
        if (tex == null) {
            for (final BakedQuad quad : this.generalQuads) {
                if ((tex = NullHelper.nullable(quad.func_187508_a())) != null) {
                    return tex;
                }
            }
            for (final ArrayList<BakedQuad> sidedQuad : this.sidedQuads) {
                for (final BakedQuad quad2 : sidedQuad) {
                    if ((tex = NullHelper.nullable(quad2.func_187508_a())) != null) {
                        return tex;
                    }
                }
            }
        }
        return (tex == null) ? Textures.MISSING_SPRITE : tex;
    }
    
    @Nonnull
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        this.handleGLStates();
        return this.transformMap.get(cameraTransformType);
    }
    
    public void handleGLStates() {
        if (this.states != null && "Client thread".equals(Thread.currentThread().getName())) {
            for (final GLState<?> state : this.states) {
                state.setValue();
            }
        }
    }
    
    public Iterable<BakedQuad> getAllQuads() {
        return Iterables.concat((Iterable)this.generalQuads, Iterables.concat((Iterable)this.sidedQuads));
    }
    
    public void rotateY(final float x, final float z, final float t) {
        final float c = MathHelper.func_76134_b(t);
        final float s = MathHelper.func_76126_a(t);
        for (final BakedQuad quad : this.getAllQuads()) {
            final int[] data = quad.func_178209_a();
            for (int i = 0; i < 28; i += 7) {
                final float ax = Float.intBitsToFloat(data[i]) - x;
                final float az = Float.intBitsToFloat(data[i + 2]) - z;
                data[i] = Float.floatToRawIntBits(x + ax * c - az * s);
                data[i + 2] = Float.floatToRawIntBits(z + ax * s + az * c);
            }
        }
    }
}
