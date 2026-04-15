// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import net.minecraft.block.properties.IProperty;
import appeng.block.crafting.BlockCraftingUnit;
import appeng.client.render.cablebus.CubeBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

class LightBakedModel extends CraftingCubeBakedModel
{
    private final TextureAtlasSprite baseTexture;
    private final TextureAtlasSprite lightTexture;
    
    LightBakedModel(final VertexFormat format, final TextureAtlasSprite ringCorner, final TextureAtlasSprite ringHor, final TextureAtlasSprite ringVer, final TextureAtlasSprite baseTexture, final TextureAtlasSprite lightTexture) {
        super(format, ringCorner, ringHor, ringVer);
        this.baseTexture = baseTexture;
        this.lightTexture = lightTexture;
    }
    
    @Override
    protected void addInnerCube(final EnumFacing facing, final IBlockState state, final CubeBuilder builder, final float x1, final float y1, final float z1, final float x2, final float y2, final float z2) {
        builder.setTexture(this.baseTexture);
        builder.addCube(x1, y1, z1, x2, y2, z2);
        final boolean powered = (boolean)state.func_177229_b((IProperty)BlockCraftingUnit.POWERED);
        builder.setRenderFullBright(powered);
        builder.setTexture(this.lightTexture);
        builder.addCube(x1, y1, z1, x2, y2, z2);
    }
}
