// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client;

import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import java.util.HashMap;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

public class IECustomStateMapper extends StateMapperBase
{
    public static HashMap<String, StateMapperBase> stateMappers;
    
    public static StateMapperBase getStateMapper(final IEBlockInterfaces.IIEMetaBlock metaBlock) {
        final String key = metaBlock.getIEBlockName();
        StateMapperBase mapper = IECustomStateMapper.stateMappers.get(key);
        if (mapper == null) {
            mapper = metaBlock.getCustomMapper();
            if (mapper == null) {
                mapper = new IECustomStateMapper();
            }
            IECustomStateMapper.stateMappers.put(key, mapper);
        }
        return mapper;
    }
    
    protected ModelResourceLocation func_178132_a(final IBlockState state) {
        try {
            ResourceLocation rl = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)state.func_177230_c());
            final IEBlockInterfaces.IIEMetaBlock metaBlock = (IEBlockInterfaces.IIEMetaBlock)state.func_177230_c();
            final String custom = metaBlock.getCustomStateMapping(state.func_177230_c().func_176201_c(state), false);
            if (custom != null) {
                rl = new ResourceLocation(rl.toString() + "_" + custom);
            }
            final String prop = metaBlock.appendPropertiesToState() ? this.func_178131_a((Map)state.func_177228_b()) : null;
            return new ModelResourceLocation(rl, prop);
        }
        catch (final Exception e) {
            e.printStackTrace();
            final ResourceLocation rl2 = (ResourceLocation)Block.field_149771_c.func_177774_c((Object)state.func_177230_c());
            return new ModelResourceLocation(rl2, this.func_178131_a((Map)state.func_177228_b()));
        }
    }
    
    static {
        IECustomStateMapper.stateMappers = new HashMap<String, StateMapperBase>();
    }
}
