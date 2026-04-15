// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item;

import com.google.common.collect.ImmutableMap;
import javax.vecmath.Quat4f;
import javax.vecmath.Vector3f;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@SideOnly(Side.CLIENT)
public class ItemLayerWrapper implements IBakedModel
{
    private final IBakedModel internal;
    private ItemCameraTransforms.TransformType transform;
    public static Map<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    
    public ItemLayerWrapper(final IBakedModel internal) {
        this.transform = ItemCameraTransforms.TransformType.NONE;
        this.internal = internal;
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return this.internal.func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        return this.internal.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.internal.func_177556_c();
    }
    
    public IBakedModel getInternal() {
        return this.internal;
    }
    
    public boolean func_188618_c() {
        return true;
    }
    
    @Nonnull
    public TextureAtlasSprite func_177554_e() {
        return this.internal.func_177554_e();
    }
    
    @Nonnull
    @Deprecated
    public ItemCameraTransforms func_177552_f() {
        return this.internal.func_177552_f();
    }
    
    @Nonnull
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    @Nonnull
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(@Nonnull final ItemCameraTransforms.TransformType type) {
        this.transform = type;
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, (Object)ItemLayerWrapper.transforms.get(type).getMatrix());
    }
    
    @Nonnull
    public ItemCameraTransforms.TransformType getTransform() {
        return this.transform;
    }
    
    private static TRSRTransformation get(final float tx, final float ty, final float tz, final float ax, final float ay, final float az, final float s) {
        return new TRSRTransformation(new Vector3f(tx / 16.0f, ty / 16.0f, tz / 16.0f), TRSRTransformation.quatFromXYZDegrees(new Vector3f(ax, ay, az)), new Vector3f(s, s, s), (Quat4f)null);
    }
    
    static {
        ItemLayerWrapper.transforms = (Map<ItemCameraTransforms.TransformType, TRSRTransformation>)ImmutableMap.builder().put((Object)ItemCameraTransforms.TransformType.GUI, (Object)get(0.0f, 0.0f, 0.0f, 30.0f, 225.0f, 0.0f, 0.625f)).put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, (Object)get(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f)).put((Object)ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, (Object)get(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f)).put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 45.0f, 0.0f, 0.4f)).put((Object)ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 225.0f, 0.0f, 0.4f)).put((Object)ItemCameraTransforms.TransformType.GROUND, (Object)get(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.25f)).put((Object)ItemCameraTransforms.TransformType.HEAD, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f)).put((Object)ItemCameraTransforms.TransformType.FIXED, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f)).put((Object)ItemCameraTransforms.TransformType.NONE, (Object)get(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f)).build();
    }
}
