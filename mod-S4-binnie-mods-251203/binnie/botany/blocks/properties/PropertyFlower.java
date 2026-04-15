// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.blocks.properties;

import java.util.Collection;
import org.apache.commons.lang3.StringUtils;
import com.google.common.base.Optional;
import java.util.Locale;
import java.util.Iterator;
import binnie.botany.api.genetics.IAlleleFlowerSpecies;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.properties.PropertyHelper;
import binnie.botany.api.genetics.IFlowerType;

public class PropertyFlower<I extends IFlowerType<I>> extends PropertyHelper<I>
{
    public PropertyFlower(final String name, final Class<I> flowerTypeClass) {
        super(name, (Class)flowerTypeClass);
    }
    
    public List<I> getAllowedValues() {
        final List<I> flowerTypes = new ArrayList<I>();
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleFlowerSpecies) {
                final IFlowerType flowerType = ((IAlleleFlowerSpecies)allele).getType();
                if (flowerTypes.contains(flowerType)) {
                    continue;
                }
                flowerTypes.add((I)flowerType);
            }
        }
        return flowerTypes;
    }
    
    public String getName(final IFlowerType value) {
        return value.getName().toLowerCase(Locale.ENGLISH);
    }
    
    public Optional<I> func_185929_b(final String value) {
        final IAllele allele = AlleleManager.alleleRegistry.getAllele("botany.flower" + StringUtils.capitalize(value));
        if (allele instanceof IAlleleFlowerSpecies) {
            final IAlleleFlowerSpecies alleleValue = (IAlleleFlowerSpecies)allele;
            return (Optional<I>)Optional.of((Object)alleleValue.getType());
        }
        return (Optional<I>)Optional.absent();
    }
}
