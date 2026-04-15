// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.automation;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Collections;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import appeng.client.render.cablebus.CubeBuilder;
import java.util.ArrayList;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class PlaneBakedModel implements IBakedModel
{
    private final TextureAtlasSprite frontTexture;
    private final List<BakedQuad> quads;
    
    PlaneBakedModel(final VertexFormat format, final TextureAtlasSprite frontTexture, final TextureAtlasSprite sidesTexture, final TextureAtlasSprite backTexture, final PlaneConnections connections) {
        this.frontTexture = frontTexture;
        final List<BakedQuad> quads = new ArrayList<BakedQuad>(24);
        final CubeBuilder builder = new CubeBuilder(format, quads);
        builder.setTextures(sidesTexture, sidesTexture, frontTexture, backTexture, sidesTexture, sidesTexture);
        final int minX = connections.isRight() ? 0 : 1;
        final int maxX = connections.isLeft() ? 16 : 15;
        final int minY = connections.isDown() ? 0 : 1;
        final int maxY = connections.isUp() ? 16 : 15;
        builder.addCube((float)minX, (float)minY, 0.0f, (float)maxX, (float)maxY, 1.0f);
        this.quads = (List<BakedQuad>)ImmutableList.copyOf((Collection)quads);
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side == null) {
            return this.quads;
        }
        return Collections.emptyList();
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.frontTexture;
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
