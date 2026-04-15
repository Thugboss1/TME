// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import java.util.Collection;
import net.minecraft.block.properties.PropertyEnum;
import forestry.api.arboriculture.IWoodType;

public abstract class PropertyWoodType<T extends Enum<T> & IWoodType> extends PropertyEnum<T>
{
    protected PropertyWoodType(final String name, final Class<T> valueClass, final Collection<T> allowedValues) {
        super(name, (Class)valueClass, (Collection)allowedValues);
    }
    
    public T getFirstType() {
        return this.func_177700_c().iterator().next();
    }
}
