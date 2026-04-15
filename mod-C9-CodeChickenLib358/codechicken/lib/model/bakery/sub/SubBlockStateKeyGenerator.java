// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery.sub;

import codechicken.lib.model.bakery.ModelBakery;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.HashMap;
import java.util.Map;
import codechicken.lib.model.bakery.key.IBlockStateKeyGenerator;

public class SubBlockStateKeyGenerator implements IBlockStateKeyGenerator
{
    private final Map<Integer, IBlockStateKeyGenerator> subKeyGenMap;
    
    public SubBlockStateKeyGenerator() {
        this.subKeyGenMap = new HashMap<Integer, IBlockStateKeyGenerator>();
    }
    
    public void register(final int meta, final IBlockStateKeyGenerator subGenerator) {
        this.subKeyGenMap.put(meta, subGenerator);
    }
    
    @Override
    public String generateKey(final IExtendedBlockState state) {
        final int meta = state.func_177230_c().func_176201_c((IBlockState)state);
        if (this.subKeyGenMap.containsKey(meta)) {
            final IBlockStateKeyGenerator keyGenerator = this.subKeyGenMap.get(meta);
            return keyGenerator.generateKey(state);
        }
        return ModelBakery.defaultBlockKeyGenerator.generateKey(state);
    }
}
