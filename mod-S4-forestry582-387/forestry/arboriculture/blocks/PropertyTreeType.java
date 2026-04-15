// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import com.google.common.base.Predicate;
import java.util.Collection;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraft.block.properties.PropertyEnum;

public class PropertyTreeType extends PropertyEnum<TreeDefinition>
{
    public static int getBlockCount(final int variantsPerBlock) {
        return (int)Math.ceil(TreeDefinition.VALUES.length / (float)variantsPerBlock);
    }
    
    public static PropertyTreeType create(final String name, final int blockNumber, final int variantsPerBlock) {
        final TreeTypePredicate filter = new TreeTypePredicate(blockNumber, variantsPerBlock);
        final Collection<TreeDefinition> allowedValues = Collections2.filter((Collection)Lists.newArrayList((Object[])TreeDefinition.class.getEnumConstants()), (Predicate)filter);
        return new PropertyTreeType(name, TreeDefinition.class, allowedValues);
    }
    
    protected PropertyTreeType(final String name, final Class<TreeDefinition> valueClass, final Collection<TreeDefinition> allowedValues) {
        super(name, (Class)valueClass, (Collection)allowedValues);
    }
    
    public TreeDefinition getFirstType() {
        return this.func_177700_c().iterator().next();
    }
}
