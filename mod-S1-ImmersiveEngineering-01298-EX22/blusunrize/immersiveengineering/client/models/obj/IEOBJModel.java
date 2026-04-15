// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.obj;

import net.minecraftforge.client.model.IModel;
import com.google.common.collect.ImmutableMap;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.HashMap;
import blusunrize.immersiveengineering.client.models.IESmartObjModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import net.minecraft.util.ResourceLocation;
import java.lang.reflect.Field;
import net.minecraftforge.client.model.obj.OBJModel;

public class IEOBJModel extends OBJModel
{
    static Field f_modelLocation;
    static Field f_customData;
    
    public IEOBJModel(final OBJModel.MaterialLibrary matLib, final ResourceLocation modelLocation) {
        super(matLib, modelLocation);
    }
    
    public IEOBJModel(final OBJModel.MaterialLibrary matLib, final ResourceLocation modelLocation, final Object customData) {
        super(matLib, modelLocation);
        this.setCustomData(customData);
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        final IBakedModel preBaked = super.bake(state, format, (Function)bakedTextureGetter);
        return (IBakedModel)new IESmartObjModel(preBaked, this, state, format, IESmartObjModel.getTexturesForOBJModel(preBaked), null, false);
    }
    
    public IModel process(final ImmutableMap<String, String> customData) {
        final IEOBJModel ret = new IEOBJModel(this.getMatLib(), this.getResourceLocation(), this.getCustomData());
        return (IModel)ret;
    }
    
    public IModel retexture(final ImmutableMap<String, String> textures) {
        final IEOBJModel ret = new IEOBJModel(this.getMatLib().makeLibWithReplacements((ImmutableMap)textures), this.getResourceLocation(), this.getCustomData());
        return (IModel)ret;
    }
    
    public ResourceLocation getResourceLocation() {
        try {
            if (IEOBJModel.f_modelLocation == null) {
                (IEOBJModel.f_modelLocation = OBJModel.class.getDeclaredField("modelLocation")).setAccessible(true);
            }
            if (IEOBJModel.f_modelLocation != null) {
                return (ResourceLocation)IEOBJModel.f_modelLocation.get(this);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public Object getCustomData() {
        try {
            if (IEOBJModel.f_customData == null) {
                (IEOBJModel.f_customData = OBJModel.class.getDeclaredField("customData")).setAccessible(true);
            }
            if (IEOBJModel.f_customData != null) {
                return IEOBJModel.f_customData.get(this);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public void setCustomData(final Object data) {
        try {
            if (IEOBJModel.f_customData == null) {
                (IEOBJModel.f_customData = OBJModel.class.getDeclaredField("customData")).setAccessible(true);
            }
            if (IEOBJModel.f_customData != null) {
                IEOBJModel.f_customData.set(this, data);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
