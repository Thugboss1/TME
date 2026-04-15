// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.carpentry;

import java.util.LinkedHashMap;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import binnie.design.api.IDesignMaterial;
import java.util.Map;
import binnie.extratrees.api.ICarpentryInterface;

public class CarpentryInterface implements ICarpentryInterface
{
    private static final Map<Integer, IDesignMaterial> woodMap;
    
    @Override
    public boolean registerCarpentryWood(final int index, final IDesignMaterial wood) {
        return CarpentryInterface.woodMap.put(index, wood) == null;
    }
    
    @Override
    public int getCarpentryWoodIndex(final IDesignMaterial wood) {
        for (final Integer integer : CarpentryInterface.woodMap.keySet()) {
            if (CarpentryInterface.woodMap.get(integer).equals(wood)) {
                return integer;
            }
        }
        return -1;
    }
    
    @Override
    public IDesignMaterial getWoodMaterial(final int index) {
        return CarpentryInterface.woodMap.get(index);
    }
    
    @Nullable
    @Override
    public IDesignMaterial getWoodMaterial(final ItemStack stack) {
        for (final Map.Entry<Integer, IDesignMaterial> entry : CarpentryInterface.woodMap.entrySet()) {
            for (final boolean fireproof : new boolean[] { true, false }) {
                final ItemStack key = entry.getValue().getStack(fireproof);
                if (key.func_77969_a(stack)) {
                    return entry.getValue();
                }
            }
        }
        return null;
    }
    
    static {
        woodMap = new LinkedHashMap<Integer, IDesignMaterial>();
    }
}
