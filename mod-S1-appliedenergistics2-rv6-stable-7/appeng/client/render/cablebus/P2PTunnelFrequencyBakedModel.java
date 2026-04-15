// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import com.google.common.cache.CacheBuilder;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import appeng.api.util.AEColor;
import appeng.util.Platform;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import java.util.concurrent.ExecutionException;
import java.util.Collections;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import appeng.api.parts.IPartBakedModel;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class P2PTunnelFrequencyBakedModel implements IBakedModel, IPartBakedModel
{
    private final VertexFormat format;
    private final TextureAtlasSprite texture;
    private static final Cache<Long, List<BakedQuad>> modelCache;
    private static final int[][] QUAD_OFFSETS;
    
    public P2PTunnelFrequencyBakedModel(final VertexFormat format, final TextureAtlasSprite texture) {
        this.format = format;
        this.texture = texture;
    }
    
    public List<BakedQuad> getPartQuads(final Long partFlags, final long rand) {
        try {
            return (List)P2PTunnelFrequencyBakedModel.modelCache.get((Object)partFlags, () -> {
                short frequency = 0;
                boolean active = false;
                if (partFlags != null) {
                    frequency = (short)((long)partFlags & 0xFFFFL);
                    active = (((long)partFlags & 0x10000L) != 0x0L);
                }
                return this.getQuadsForFrequency(frequency, active);
            });
        }
        catch (final ExecutionException e) {
            return Collections.emptyList();
        }
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        if (side != null) {
            return Collections.emptyList();
        }
        return this.getPartQuads(null, rand);
    }
    
    private List<BakedQuad> getQuadsForFrequency(final short frequency, final boolean active) {
        final AEColor[] colors = Platform.p2p().toColors(frequency);
        final CubeBuilder cb = new CubeBuilder(this.format);
        cb.setTexture(this.texture);
        cb.useStandardUV();
        cb.setRenderFullBright(active);
        for (int i = 0; i < 4; ++i) {
            final int[] offs = P2PTunnelFrequencyBakedModel.QUAD_OFFSETS[i];
            for (int j = 0; j < 4; ++j) {
                final AEColor c = colors[j];
                if (active) {
                    cb.setColorRGB(c.dye.func_193350_e());
                }
                else {
                    final float[] cv = c.dye.func_193349_f();
                    cb.setColorRGB(cv[0] * 0.5f, cv[1] * 0.5f, cv[2] * 0.5f);
                }
                final int startx = j % 2;
                final int starty = 1 - j / 2;
                cb.addCube((float)(offs[0] + startx), (float)(offs[1] + starty), (float)offs[2], (float)(offs[0] + startx + 1), (float)(offs[1] + starty + 1), (float)(offs[2] + 1));
            }
        }
        return cb.getOutput();
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return true;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.texture;
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
    
    static {
        modelCache = CacheBuilder.newBuilder().maximumSize(100L).build();
        QUAD_OFFSETS = new int[][] { { 4, 10, 2 }, { 10, 10, 2 }, { 4, 4, 2 }, { 10, 4, 2 } };
    }
}
