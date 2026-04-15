// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import net.minecraftforge.common.model.IModelState;
import java.util.Map;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableMap;

public class PerspectiveAwareBakedModel extends AbstractBakedPropertiesModel
{
    private final ImmutableMap<EnumFacing, List<BakedQuad>> faceQuads;
    private final ImmutableList<BakedQuad> generalQuads;
    
    public PerspectiveAwareBakedModel(final Map<EnumFacing, List<BakedQuad>> faceQuads, final IModelState state, final ModelProperties properties) {
        this(faceQuads, (List<BakedQuad>)ImmutableList.of(), state, properties);
    }
    
    public PerspectiveAwareBakedModel(final List<BakedQuad> generalQuads, final IModelState state, final ModelProperties properties) {
        this((Map<EnumFacing, List<BakedQuad>>)ImmutableMap.of(), generalQuads, state, properties);
    }
    
    public PerspectiveAwareBakedModel(final Map<EnumFacing, List<BakedQuad>> faceQuads, final List<BakedQuad> generalQuads, final IModelState state, final ModelProperties properties) {
        this(faceQuads, generalQuads, new ModelProperties.PerspectiveProperties(state, properties));
    }
    
    public PerspectiveAwareBakedModel(final Map<EnumFacing, List<BakedQuad>> faceQuads, final ModelProperties.PerspectiveProperties properties) {
        this(faceQuads, (List<BakedQuad>)ImmutableList.of(), properties);
    }
    
    public PerspectiveAwareBakedModel(final List<BakedQuad> generalQuads, final ModelProperties.PerspectiveProperties properties) {
        this((Map<EnumFacing, List<BakedQuad>>)ImmutableMap.of(), generalQuads, properties);
    }
    
    public PerspectiveAwareBakedModel(final Map<EnumFacing, List<BakedQuad>> faceQuads, final List<BakedQuad> generalQuads, final ModelProperties.PerspectiveProperties properties) {
        super(properties);
        this.faceQuads = (ImmutableMap<EnumFacing, List<BakedQuad>>)ImmutableMap.copyOf((Map)faceQuads);
        this.generalQuads = (ImmutableList<BakedQuad>)ImmutableList.copyOf((Collection)generalQuads);
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        if (side == null) {
            return (List<BakedQuad>)this.generalQuads;
        }
        if (this.faceQuads.containsKey((Object)side)) {
            return (List)this.faceQuads.get((Object)side);
        }
        return (List<BakedQuad>)ImmutableList.of();
    }
    
    public ItemOverrideList func_188617_f() {
        return ItemOverrideList.field_188022_a;
    }
}
