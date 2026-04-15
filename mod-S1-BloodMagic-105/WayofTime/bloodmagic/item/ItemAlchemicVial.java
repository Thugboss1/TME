// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import WayofTime.bloodmagic.item.types.AlchemicVialType;

public class ItemAlchemicVial extends Variant<AlchemicVialType>
{
    public ItemAlchemicVial() {
        super(AlchemicVialType.class, "alchemic_vial");
    }
    
    @Override
    public void gatherVariants(final Int2ObjectMap<String> variants) {
        for (final AlchemicVialType type : (AlchemicVialType[])this.types) {
            variants.put(type.ordinal(), (Object)"type=normal");
        }
    }
}
