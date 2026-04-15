// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.client.renderer.block.model.ItemOverrideList;

public class PerspectiveAwareOverrideModel extends AbstractBakedPropertiesModel
{
    private final ItemOverrideList overrideList;
    private final List<BakedQuad> quads;
    
    public PerspectiveAwareOverrideModel(final ItemOverrideList overrideList, final ModelProperties.PerspectiveProperties properties) {
        this(overrideList, properties, new ArrayList<BakedQuad>());
    }
    
    public PerspectiveAwareOverrideModel(final ItemOverrideList overrideList, final ModelProperties.PerspectiveProperties properties, final List<BakedQuad> quads) {
        super(properties);
        this.overrideList = overrideList;
        this.quads = quads;
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (state == null && side == null) {
            return this.quads;
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    public ItemOverrideList func_188617_f() {
        return this.overrideList;
    }
}
