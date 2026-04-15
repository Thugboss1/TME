// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.property;

import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.Collection;
import binnie.extratrees.genetics.ETTreeDefinition;
import net.minecraft.block.properties.PropertyEnum;

public class PropertyETType extends PropertyEnum<ETTreeDefinition>
{
    protected PropertyETType(final String name, final Class<ETTreeDefinition> valueClass, final Collection<ETTreeDefinition> allowedValues) {
        super(name, (Class)valueClass, (Collection)allowedValues);
    }
    
    public static int getBlockCount(final int variantsPerBlock) {
        return (int)Math.ceil(ETTreeDefinition.VALUES.length / (float)variantsPerBlock);
    }
    
    public static PropertyETType create(final String name, final int blockNumber, final int variantsPerBlock) {
        final TreeTypePredicate filter = new TreeTypePredicate(blockNumber, variantsPerBlock);
        final Collection<ETTreeDefinition> allowedValues = Collections2.filter((Collection)Lists.newArrayList((Object[])ETTreeDefinition.class.getEnumConstants()), (Predicate)filter);
        return new PropertyETType(name, ETTreeDefinition.class, allowedValues);
    }
    
    public ETTreeDefinition getFirstType() {
        return this.func_177700_c().iterator().next();
    }
}
