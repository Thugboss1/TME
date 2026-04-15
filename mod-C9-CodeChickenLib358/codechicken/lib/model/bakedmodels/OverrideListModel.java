// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class OverrideListModel implements IBakedModel
{
    private final ItemOverrideList overrides;
    
    public OverrideListModel(final ItemOverrideList overrides) {
        this.overrides = overrides;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return new ArrayList<BakedQuad>();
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
        return null;
    }
    
    public ItemOverrideList func_188617_f() {
        return this.overrides;
    }
}
