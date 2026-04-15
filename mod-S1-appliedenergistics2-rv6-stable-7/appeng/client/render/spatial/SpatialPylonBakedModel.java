// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.spatial;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraftforge.common.property.IUnlistedProperty;
import appeng.block.spatial.BlockSpatialPylon;
import net.minecraftforge.common.property.IExtendedBlockState;
import appeng.client.render.cablebus.CubeBuilder;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;

class SpatialPylonBakedModel implements IBakedModel
{
    private final Map<SpatialPylonTextureType, TextureAtlasSprite> textures;
    private final VertexFormat format;
    
    SpatialPylonBakedModel(final VertexFormat format, final Map<SpatialPylonTextureType, TextureAtlasSprite> textures) {
        this.textures = (Map<SpatialPylonTextureType, TextureAtlasSprite>)ImmutableMap.copyOf((Map)textures);
        this.format = format;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final int flags = this.getFlags(state);
        final CubeBuilder builder = new CubeBuilder(this.format);
        if (flags != 0) {
            EnumFacing ori = null;
            final int displayAxis = flags & 0xC;
            if (displayAxis == 4) {
                ori = EnumFacing.EAST;
                if ((flags & 0x3) == 0x2) {
                    builder.setUvRotation(EnumFacing.SOUTH, 1);
                    builder.setUvRotation(EnumFacing.NORTH, 1);
                    builder.setUvRotation(EnumFacing.UP, 2);
                    builder.setUvRotation(EnumFacing.DOWN, 2);
                }
                else if ((flags & 0x3) == 0x1) {
                    builder.setUvRotation(EnumFacing.SOUTH, 2);
                    builder.setUvRotation(EnumFacing.NORTH, 2);
                    builder.setUvRotation(EnumFacing.UP, 1);
                    builder.setUvRotation(EnumFacing.DOWN, 1);
                }
                else {
                    builder.setUvRotation(EnumFacing.SOUTH, 1);
                    builder.setUvRotation(EnumFacing.NORTH, 1);
                    builder.setUvRotation(EnumFacing.UP, 1);
                    builder.setUvRotation(EnumFacing.DOWN, 1);
                }
            }
            else if (displayAxis == 8) {
                ori = EnumFacing.UP;
                if ((flags & 0x3) == 0x2) {
                    builder.setUvRotation(EnumFacing.NORTH, 3);
                    builder.setUvRotation(EnumFacing.SOUTH, 3);
                    builder.setUvRotation(EnumFacing.EAST, 3);
                    builder.setUvRotation(EnumFacing.WEST, 3);
                }
            }
            else if (displayAxis == 12) {
                ori = EnumFacing.NORTH;
                if ((flags & 0x3) == 0x2) {
                    builder.setUvRotation(EnumFacing.EAST, 2);
                    builder.setUvRotation(EnumFacing.WEST, 1);
                }
                else if ((flags & 0x3) == 0x1) {
                    builder.setUvRotation(EnumFacing.EAST, 1);
                    builder.setUvRotation(EnumFacing.WEST, 2);
                    builder.setUvRotation(EnumFacing.UP, 3);
                    builder.setUvRotation(EnumFacing.DOWN, 3);
                }
                else {
                    builder.setUvRotation(EnumFacing.EAST, 1);
                    builder.setUvRotation(EnumFacing.WEST, 2);
                }
            }
            builder.setTextures(this.textures.get(getTextureTypeFromSideOutside(flags, ori, EnumFacing.UP)), this.textures.get(getTextureTypeFromSideOutside(flags, ori, EnumFacing.DOWN)), this.textures.get(getTextureTypeFromSideOutside(flags, ori, EnumFacing.NORTH)), this.textures.get(getTextureTypeFromSideOutside(flags, ori, EnumFacing.SOUTH)), this.textures.get(getTextureTypeFromSideOutside(flags, ori, EnumFacing.EAST)), this.textures.get(getTextureTypeFromSideOutside(flags, ori, EnumFacing.WEST)));
            builder.addCube(0.0f, 0.0f, 0.0f, 16.0f, 16.0f, 16.0f);
            if ((flags & 0x20) == 0x20) {
                builder.setRenderFullBright(true);
            }
            builder.setTextures(this.textures.get(getTextureTypeFromSideInside(flags, ori, EnumFacing.UP)), this.textures.get(getTextureTypeFromSideInside(flags, ori, EnumFacing.DOWN)), this.textures.get(getTextureTypeFromSideInside(flags, ori, EnumFacing.NORTH)), this.textures.get(getTextureTypeFromSideInside(flags, ori, EnumFacing.SOUTH)), this.textures.get(getTextureTypeFromSideInside(flags, ori, EnumFacing.EAST)), this.textures.get(getTextureTypeFromSideInside(flags, ori, EnumFacing.WEST)));
            builder.addCube(0.0f, 0.0f, 0.0f, 16.0f, 16.0f, 16.0f);
        }
        else {
            builder.setTexture(this.textures.get(SpatialPylonTextureType.BASE));
            builder.addCube(0.0f, 0.0f, 0.0f, 16.0f, 16.0f, 16.0f);
            builder.setTexture(this.textures.get(SpatialPylonTextureType.DIM));
            builder.addCube(0.0f, 0.0f, 0.0f, 16.0f, 16.0f, 16.0f);
        }
        return builder.getOutput();
    }
    
    private int getFlags(final IBlockState state) {
        if (!(state instanceof IExtendedBlockState)) {
            return 0;
        }
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        return (int)extState.getValue((IUnlistedProperty)BlockSpatialPylon.STATE);
    }
    
    private static SpatialPylonTextureType getTextureTypeFromSideOutside(final int flags, final EnumFacing ori, final EnumFacing dir) {
        if (ori == dir || ori.func_176734_d() == dir) {
            return SpatialPylonTextureType.BASE;
        }
        if ((flags & 0x3) == 0x3) {
            return SpatialPylonTextureType.BASE_SPANNED;
        }
        if ((flags & 0x3) == 0x1) {
            return SpatialPylonTextureType.BASE_END;
        }
        if ((flags & 0x3) == 0x2) {
            return SpatialPylonTextureType.BASE_END;
        }
        return SpatialPylonTextureType.BASE;
    }
    
    private static SpatialPylonTextureType getTextureTypeFromSideInside(final int flags, final EnumFacing ori, final EnumFacing dir) {
        final boolean good = (flags & 0x10) == 0x10;
        if (ori == dir || ori.func_176734_d() == dir) {
            return good ? SpatialPylonTextureType.DIM : SpatialPylonTextureType.RED;
        }
        if ((flags & 0x3) == 0x3) {
            return good ? SpatialPylonTextureType.DIM_SPANNED : SpatialPylonTextureType.RED_SPANNED;
        }
        if ((flags & 0x3) == 0x1) {
            return good ? SpatialPylonTextureType.DIM_END : SpatialPylonTextureType.RED_END;
        }
        if ((flags & 0x3) == 0x2) {
            return good ? SpatialPylonTextureType.DIM_END : SpatialPylonTextureType.RED_END;
        }
        return SpatialPylonTextureType.BASE;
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
        return this.textures.get(SpatialPylonTextureType.DIM);
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
