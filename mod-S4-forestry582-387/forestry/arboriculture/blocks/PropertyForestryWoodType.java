// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import com.google.common.base.Predicate;
import java.util.Collection;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import forestry.api.arboriculture.EnumForestryWoodType;

public class PropertyForestryWoodType extends PropertyWoodType<EnumForestryWoodType>
{
    public static PropertyForestryWoodType[] create(final String name, final int variantsPerBlock) {
        final int variantCount = (int)Math.ceil(EnumForestryWoodType.VALUES.length / (float)variantsPerBlock);
        final PropertyForestryWoodType[] variants = new PropertyForestryWoodType[variantCount];
        for (int variantNumber = 0; variantNumber < variantCount; ++variantNumber) {
            final WoodTypePredicate filter = new WoodTypePredicate(variantNumber, variantsPerBlock);
            final Collection<EnumForestryWoodType> allowedValues = Collections2.filter((Collection)Lists.newArrayList((Object[])EnumForestryWoodType.class.getEnumConstants()), (Predicate)filter);
            variants[variantNumber] = new PropertyForestryWoodType(name, EnumForestryWoodType.class, allowedValues);
        }
        return variants;
    }
    
    protected PropertyForestryWoodType(final String name, final Class<EnumForestryWoodType> valueClass, final Collection<EnumForestryWoodType> allowedValues) {
        super(name, valueClass, allowedValues);
    }
}
