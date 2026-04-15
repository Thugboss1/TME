// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import com.google.common.base.Predicate;
import java.util.Collection;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import forestry.api.arboriculture.EnumVanillaWoodType;

public class PropertyVanillaWoodType extends PropertyWoodType<EnumVanillaWoodType>
{
    public static PropertyVanillaWoodType[] create(final String name, final int variantsPerBlock) {
        final int variantCount = (int)Math.ceil(EnumVanillaWoodType.VALUES.length / (float)variantsPerBlock);
        final PropertyVanillaWoodType[] variants = new PropertyVanillaWoodType[variantCount];
        for (int variantNumber = 0; variantNumber < variantCount; ++variantNumber) {
            final WoodTypePredicate filter = new WoodTypePredicate(variantNumber, variantsPerBlock);
            final Collection<EnumVanillaWoodType> allowedValues = Collections2.filter((Collection)Lists.newArrayList((Object[])EnumVanillaWoodType.class.getEnumConstants()), (Predicate)filter);
            variants[variantNumber] = new PropertyVanillaWoodType(name, EnumVanillaWoodType.class, allowedValues);
        }
        return variants;
    }
    
    protected PropertyVanillaWoodType(final String name, final Class<EnumVanillaWoodType> valueClass, final Collection<EnumVanillaWoodType> allowedValues) {
        super(name, valueClass, allowedValues);
    }
}
