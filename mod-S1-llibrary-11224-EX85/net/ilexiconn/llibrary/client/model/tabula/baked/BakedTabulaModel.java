// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula.baked;

import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@SideOnly(Side.CLIENT)
public class BakedTabulaModel implements IBakedModel
{
    private ImmutableList<BakedQuad> quads;
    private TextureAtlasSprite particle;
    private ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms;
    
    public BakedTabulaModel(final ImmutableList<BakedQuad> quads, final TextureAtlasSprite particle, final ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms) {
        this.quads = quads;
        this.particle = particle;
        this.transforms = transforms;
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return (List<BakedQuad>)((side == null) ? this.quads : Collections.emptyList());
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.particle;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType type) {
        return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, (ImmutableMap)this.transforms, type);
    }
}
