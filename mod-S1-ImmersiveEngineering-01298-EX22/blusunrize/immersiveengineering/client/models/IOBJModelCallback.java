// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.Optional;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.common.property.IUnlistedProperty;

public interface IOBJModelCallback<T>
{
    public static final IUnlistedProperty<IOBJModelCallback> PROPERTY = new IUnlistedProperty<IOBJModelCallback>() {
        public String getName() {
            return "obj_model_callback";
        }
        
        public boolean isValid(final IOBJModelCallback value) {
            return true;
        }
        
        public Class<IOBJModelCallback> getType() {
            return IOBJModelCallback.class;
        }
        
        public String valueToString(final IOBJModelCallback value) {
            return value.toString();
        }
    };
    public static final String[][] EMPTY_STRING_A = new String[0][];
    
    @SideOnly(Side.CLIENT)
    default TextureAtlasSprite getTextureReplacement(final T object, final String material) {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    default boolean shouldRenderGroup(final T object, final String group) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    default Optional<TRSRTransformation> applyTransformations(final T object, final String group, final Optional<TRSRTransformation> transform) {
        return transform;
    }
    
    @SideOnly(Side.CLIENT)
    default Matrix4 handlePerspective(final T Object, final ItemCameraTransforms.TransformType cameraTransformType, final Matrix4 perspective, @Nullable final EntityLivingBase entity) {
        return perspective;
    }
    
    @SideOnly(Side.CLIENT)
    default int getRenderColour(final T object, final String group) {
        return -1;
    }
    
    @SideOnly(Side.CLIENT)
    default List<BakedQuad> modifyQuads(final T object, final List<BakedQuad> quads) {
        return quads;
    }
    
    @SideOnly(Side.CLIENT)
    default String getCacheKey(final T object) {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    default String[][] getSpecialGroups(final ItemStack stack, final ItemCameraTransforms.TransformType transform, final EntityLivingBase entity) {
        return IOBJModelCallback.EMPTY_STRING_A;
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    default Matrix4 getTransformForGroups(final ItemStack stack, final String[] groups, final ItemCameraTransforms.TransformType transform, final EntityLivingBase entity, final Matrix4 mat, final float partialTicks) {
        return mat.setIdentity();
    }
    
    @SideOnly(Side.CLIENT)
    default boolean areGroupsFullbright(final ItemStack stack, final String[] groups) {
        return false;
    }
}
