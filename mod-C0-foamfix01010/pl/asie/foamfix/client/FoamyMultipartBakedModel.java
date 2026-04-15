// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client;

import pl.asie.foamfix.util.MethodHandleHelper;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Collection;
import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.client.renderer.block.model.MultipartBakedModel;
import com.google.common.base.Predicate;
import java.lang.invoke.MethodHandle;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class FoamyMultipartBakedModel implements IBakedModel
{
    private static final MethodHandle SELECTORS_GETTER;
    private final Predicate[] predicates;
    private final IBakedModel[] models;
    
    public FoamyMultipartBakedModel(final MultipartBakedModel parent) {
        try {
            final Map<Predicate<IBlockState>, IBakedModel> map = FoamyMultipartBakedModel.SELECTORS_GETTER.invoke(parent);
            this.predicates = new Predicate[map.size()];
            this.models = new IBakedModel[this.predicates.length];
            int i = 0;
            for (final Map.Entry<Predicate<IBlockState>, IBakedModel> entry : map.entrySet()) {
                this.predicates[i] = entry.getKey();
                this.models[i++] = entry.getValue();
            }
        }
        catch (final Throwable t) {
            throw new RuntimeException(t);
        }
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, long rand) {
        if (state == null) {
            return (List<BakedQuad>)ImmutableList.of();
        }
        final List<BakedQuad> list = Lists.newArrayList();
        for (int i = 0; i < this.predicates.length; ++i) {
            if (this.predicates[i].apply((Object)state)) {
                list.addAll(this.models[i].func_188616_a(state, side, rand++));
            }
        }
        return list;
    }
    
    public boolean func_177555_b() {
        return this.models[0].func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.models[0].func_177556_c();
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.models[0].func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.models[0].func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.models[0].func_188617_f();
    }
    
    static {
        SELECTORS_GETTER = MethodHandleHelper.findFieldGetter(MultipartBakedModel.class, "selectors", "field_188626_f");
    }
}
