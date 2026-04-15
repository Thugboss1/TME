// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import java.util.HashMap;
import java.util.Collection;
import com.google.common.base.Optional;
import java.util.Locale;
import java.util.Iterator;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import forestry.core.blocks.properties.PropertyAllele;

public class PropertyTree extends PropertyAllele<IAlleleTreeSpecies>
{
    private static final Map<String, IAlleleTreeSpecies> namesMap;
    
    public PropertyTree(final String name) {
        super(name);
    }
    
    public Class<IAlleleTreeSpecies> func_177699_b() {
        return IAlleleTreeSpecies.class;
    }
    
    @Override
    public List<IAlleleTreeSpecies> getAllowedValues() {
        final List<IAlleleTreeSpecies> trees = new ArrayList<IAlleleTreeSpecies>();
        for (final IAllele allele : AlleleManager.alleleRegistry.getRegisteredAlleles().values()) {
            if (allele instanceof IAlleleTreeSpecies) {
                trees.add((IAlleleTreeSpecies)allele);
            }
        }
        return trees;
    }
    
    public String getName(final IAlleleTreeSpecies value) {
        return value.getUID().replace("forestry.tree", "").toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    public Optional<IAlleleTreeSpecies> func_185929_b(final String value) {
        if (PropertyTree.namesMap.isEmpty()) {
            final List<IAlleleTreeSpecies> allowedValues = this.getAllowedValues();
            for (final IAlleleTreeSpecies allowedValue : allowedValues) {
                final String propertyName = this.getName(allowedValue);
                PropertyTree.namesMap.put(propertyName, allowedValue);
            }
        }
        return (Optional<IAlleleTreeSpecies>)Optional.fromNullable((Object)PropertyTree.namesMap.get(value));
    }
    
    static {
        namesMap = new HashMap<String, IAlleleTreeSpecies>();
    }
}
