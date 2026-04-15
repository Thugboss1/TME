// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.common.property.IExtendedBlockState;
import appeng.api.util.AEColor;
import net.minecraft.block.properties.IProperty;
import appeng.block.crafting.BlockCraftingMonitor;
import appeng.client.render.cablebus.CubeBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

class MonitorBakedModel extends CraftingCubeBakedModel
{
    private final TextureAtlasSprite chassisTexture;
    private final TextureAtlasSprite baseTexture;
    private final TextureAtlasSprite lightDarkTexture;
    private final TextureAtlasSprite lightMediumTexture;
    private final TextureAtlasSprite lightBrightTexture;
    
    MonitorBakedModel(final VertexFormat format, final TextureAtlasSprite ringCorner, final TextureAtlasSprite ringHor, final TextureAtlasSprite ringVer, final TextureAtlasSprite chassisTexture, final TextureAtlasSprite baseTexture, final TextureAtlasSprite lightDarkTexture, final TextureAtlasSprite lightMediumTexture, final TextureAtlasSprite lightBrightTexture) {
        super(format, ringCorner, ringHor, ringVer);
        this.chassisTexture = chassisTexture;
        this.baseTexture = baseTexture;
        this.lightDarkTexture = lightDarkTexture;
        this.lightMediumTexture = lightMediumTexture;
        this.lightBrightTexture = lightBrightTexture;
    }
    
    @Override
    protected void addInnerCube(final EnumFacing side, final IBlockState state, final CubeBuilder builder, final float x1, final float y1, final float z1, final float x2, final float y2, final float z2) {
        final EnumFacing forward = getForward(state);
        if (side != forward) {
            builder.setTexture(this.chassisTexture);
            builder.addCube(x1, y1, z1, x2, y2, z2);
            return;
        }
        builder.setTexture(this.baseTexture);
        builder.addCube(x1, y1, z1, x2, y2, z2);
        final AEColor color = getColor(state);
        final boolean powered = (boolean)state.func_177229_b((IProperty)BlockCraftingMonitor.POWERED);
        builder.setRenderFullBright(powered);
        builder.setColorRGB(color.whiteVariant);
        builder.setTexture(this.lightBrightTexture);
        builder.addCube(x1, y1, z1, x2, y2, z2);
        builder.setColorRGB(color.mediumVariant);
        builder.setTexture(this.lightMediumTexture);
        builder.addCube(x1, y1, z1, x2, y2, z2);
        builder.setColorRGB(color.blackVariant);
        builder.setTexture(this.lightDarkTexture);
        builder.addCube(x1, y1, z1, x2, y2, z2);
    }
    
    private static AEColor getColor(final IBlockState state) {
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState extState = (IExtendedBlockState)state;
            final AEColor color = (AEColor)extState.getValue((IUnlistedProperty)BlockCraftingMonitor.COLOR);
            if (color != null) {
                return color;
            }
        }
        return AEColor.TRANSPARENT;
    }
    
    private static EnumFacing getForward(final IBlockState state) {
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState extState = (IExtendedBlockState)state;
            final EnumFacing forward = (EnumFacing)extState.getValue((IUnlistedProperty)BlockCraftingMonitor.FORWARD);
            if (forward != null) {
                return forward;
            }
        }
        return EnumFacing.NORTH;
    }
}
