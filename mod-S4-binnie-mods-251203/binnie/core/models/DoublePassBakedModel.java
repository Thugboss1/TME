// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.models;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.LinkedList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@SideOnly(Side.CLIENT)
public class DoublePassBakedModel implements IBakedModel
{
    private static final int c;
    private static final int v;
    private final IBakedModel mainModel;
    private int primaryColor;
    private int secondaryColor;
    
    public DoublePassBakedModel(final IBakedModel mainModel, final int primaryColor, final int secondaryColor) {
        this.primaryColor = -16777216;
        this.secondaryColor = -16777216;
        this.mainModel = mainModel;
        this.primaryColor |= Integer.reverseBytes(primaryColor) >> 8;
        this.secondaryColor |= Integer.reverseBytes(secondaryColor) >> 8;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        final List<BakedQuad> quads = this.mainModel.func_188616_a(state, side, rand);
        final List<BakedQuad> recolored = new LinkedList<BakedQuad>();
        quads.forEach(quad -> {
            if (quad.func_178212_b()) {
                if (quad.func_178211_c() == 0) {
                    recolored.add(this.recolorQuad(quad, this.primaryColor));
                }
                else {
                    recolored.add(this.recolorQuad(quad, this.secondaryColor));
                }
            }
            else {
                recolored.add(quad);
            }
            return;
        });
        return recolored;
    }
    
    public BakedQuad recolorQuad(final BakedQuad quad, final int color) {
        final int[] vertexData = quad.func_178209_a();
        for (int i = 0; i < 4; ++i) {
            vertexData[DoublePassBakedModel.v * i + DoublePassBakedModel.c] = color;
        }
        return quad;
    }
    
    public boolean func_177555_b() {
        return this.mainModel.func_177555_b();
    }
    
    public boolean func_177556_c() {
        return this.mainModel.func_177556_c();
    }
    
    public boolean func_188618_c() {
        return this.mainModel.func_188618_c();
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.mainModel.func_177554_e();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return this.mainModel.func_177552_f();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.mainModel.func_188617_f();
    }
    
    static {
        c = DefaultVertexFormats.field_176599_b.func_177340_e() / 4;
        v = DefaultVertexFormats.field_176599_b.func_177338_f() / 4;
    }
}
