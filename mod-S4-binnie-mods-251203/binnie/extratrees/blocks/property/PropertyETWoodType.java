// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.property;

import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import binnie.extratrees.wood.planks.ExtraTreePlanks;
import java.util.Collection;
import binnie.extratrees.wood.EnumETLog;
import forestry.arboriculture.blocks.PropertyWoodType;

public class PropertyETWoodType extends PropertyWoodType<EnumETLog>
{
    protected PropertyETWoodType(final String name, final Class<EnumETLog> valueClass, final Collection<EnumETLog> allowedValues) {
        super(name, (Class)valueClass, (Collection)allowedValues);
    }
    
    public static PropertyETWoodType[] create(final String name, final int variantsPerBlock) {
        return create(name, variantsPerBlock, false);
    }
    
    public static PropertyETWoodType[] create(final String name, final int variantsPerBlock, final boolean isLog) {
        int length;
        if (isLog) {
            length = EnumETLog.VALUES.length;
        }
        else {
            length = ExtraTreePlanks.VALUES.length;
        }
        final int variantCount = (int)Math.ceil(length / (float)variantsPerBlock);
        final PropertyETWoodType[] variants = new PropertyETWoodType[variantCount];
        for (int variantNumber = 0; variantNumber < variantCount; ++variantNumber) {
            final ETWoodTypePredicate filter = new ETWoodTypePredicate(variantNumber, variantsPerBlock, isLog);
            final Collection<EnumETLog> allowedValues = Collections2.filter((Collection)Lists.newArrayList((Object[])EnumETLog.class.getEnumConstants()), (Predicate)filter);
            variants[variantNumber] = new PropertyETWoodType(name, EnumETLog.class, allowedValues);
        }
        return variants;
    }
}
