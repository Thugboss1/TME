// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.client;

import javax.annotation.Nonnull;
import slimeknights.mantle.client.model.TRSRBakedModel;
import net.minecraftforge.common.property.IUnlistedProperty;
import slimeknights.tconstruct.shared.block.BlockTable;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import com.google.common.collect.Maps;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.client.model.BakedModelWrapper;

public class BakedChestModel extends BakedModelWrapper<IBakedModel>
{
    private final Map<EnumFacing, IBakedModel> cache;
    
    public BakedChestModel(final IBakedModel originalModel) {
        super(originalModel);
        this.cache = Maps.newEnumMap((Class)EnumFacing.class);
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        EnumFacing face = null;
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState extendedState = (IExtendedBlockState)state;
            if (extendedState.getUnlistedNames().contains(BlockTable.FACING)) {
                face = (EnumFacing)extendedState.getValue((IUnlistedProperty)BlockTable.FACING);
            }
        }
        IBakedModel out = this.originalModel;
        if (face != null) {
            out = this.cache.computeIfAbsent(face, facing -> new TRSRBakedModel(this.originalModel, facing));
        }
        return out.func_188616_a(state, side, rand);
    }
}
