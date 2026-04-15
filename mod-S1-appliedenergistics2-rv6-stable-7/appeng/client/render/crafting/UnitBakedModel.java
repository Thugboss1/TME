// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.crafting;

import appeng.client.render.cablebus.CubeBuilder;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

class UnitBakedModel extends CraftingCubeBakedModel
{
    private final TextureAtlasSprite unitTexture;
    
    UnitBakedModel(final VertexFormat format, final TextureAtlasSprite ringCorner, final TextureAtlasSprite ringHor, final TextureAtlasSprite ringVer, final TextureAtlasSprite unitTexture) {
        super(format, ringCorner, ringHor, ringVer);
        this.unitTexture = unitTexture;
    }
    
    @Override
    protected void addInnerCube(final EnumFacing facing, final IBlockState state, final CubeBuilder builder, final float x1, final float y1, final float z1, final float x2, final float y2, final float z2) {
        builder.setTexture(this.unitTexture);
        builder.addCube(x1, y1, z1, x2, y2, z2);
    }
}
