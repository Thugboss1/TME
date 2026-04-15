// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.blocks;

import java.util.HashMap;
import java.util.Collection;
import com.google.common.base.Optional;
import java.util.Iterator;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import forestry.api.lepidopterology.IAlleleButterflyCocoon;
import forestry.core.blocks.properties.PropertyAllele;

public class PropertyCocoon extends PropertyAllele<IAlleleButterflyCocoon>
{
    private static final Map<String, IAlleleButterflyCocoon> namesMap;
    
    public PropertyCocoon(final String name) {
        super(name);
    }
    
    public Class<IAlleleButterflyCocoon> func_177699_b() {
        return IAlleleButterflyCocoon.class;
    }
    
    @Override
    public List<IAlleleButterflyCocoon> getAllowedValues() {
        final List<IAlleleButterflyCocoon> trees = new ArrayList<IAlleleButterflyCocoon>();
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleButterflyCocoon) {
                trees.add((IAlleleButterflyCocoon)allele);
            }
        }
        return trees;
    }
    
    public String getName(final IAlleleButterflyCocoon value) {
        return value.getCocoonName();
    }
    
    @Override
    public Optional<IAlleleButterflyCocoon> func_185929_b(final String value) {
        if (PropertyCocoon.namesMap.isEmpty()) {
            final List<IAlleleButterflyCocoon> allowedValues = this.getAllowedValues();
            for (final IAlleleButterflyCocoon allowedValue : allowedValues) {
                final String propertyName = this.getName(allowedValue);
                PropertyCocoon.namesMap.put(propertyName, allowedValue);
            }
        }
        return (Optional<IAlleleButterflyCocoon>)Optional.fromNullable((Object)PropertyCocoon.namesMap.get(value));
    }
    
    static {
        namesMap = new HashMap<String, IAlleleButterflyCocoon>();
    }
}
