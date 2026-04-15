// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.IBakedModel;

public abstract class DelegateBakedModel implements IBakedModel
{
    private IBakedModel baseModel;
    
    protected DelegateBakedModel(final IBakedModel base) {
        this.baseModel = base;
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType type) {
        final Pair<? extends IBakedModel, Matrix4f> pair = (Pair<? extends IBakedModel, Matrix4f>)this.baseModel.handlePerspective(type);
        return (Pair<? extends IBakedModel, Matrix4f>)Pair.of((Object)this, pair.getValue());
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.baseModel.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.baseModel.func_177552_f();
    }
    
    public boolean func_177555_b() {
        return this.baseModel.func_177555_b();
    }
    
    public IBakedModel getBaseModel() {
        return this.baseModel;
    }
}
