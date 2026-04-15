// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery.sub;

import codechicken.lib.model.bakery.ModelBakery;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import java.util.Map;
import codechicken.lib.model.bakery.key.IItemStackKeyGenerator;

public class SubItemStackKeyGenerator implements IItemStackKeyGenerator
{
    private final Map<Integer, IItemStackKeyGenerator> subKeyGenMap;
    
    public SubItemStackKeyGenerator() {
        this.subKeyGenMap = new HashMap<Integer, IItemStackKeyGenerator>();
    }
    
    public void register(final int meta, final IItemStackKeyGenerator subGenerator) {
        this.subKeyGenMap.put(meta, subGenerator);
    }
    
    @Override
    public String generateKey(final ItemStack stack) {
        final int meta = stack.func_77960_j();
        if (this.subKeyGenMap.containsKey(meta)) {
            final IItemStackKeyGenerator generator = this.subKeyGenMap.get(meta);
            return generator.generateKey(stack);
        }
        return ModelBakery.defaultItemKeyGenerator.generateKey(stack);
    }
}
