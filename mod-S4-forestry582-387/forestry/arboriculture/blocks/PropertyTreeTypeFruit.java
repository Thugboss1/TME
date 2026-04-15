// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import java.util.Objects;
import com.google.common.base.Optional;
import java.util.Iterator;
import java.util.HashMap;
import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import forestry.arboriculture.genetics.TreeDefinition;
import java.util.ArrayList;
import java.util.Map;
import java.util.Collection;
import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.block.properties.PropertyHelper;

public class PropertyTreeTypeFruit extends PropertyHelper<LeafVariant>
{
    @Nullable
    private static List<LeafVariant> definitions;
    private final Collection<LeafVariant> allowedValues;
    private final Map<String, LeafVariant> nameToValue;
    
    public static List<LeafVariant> getDefinitions() {
        if (PropertyTreeTypeFruit.definitions == null) {
            PropertyTreeTypeFruit.definitions = new ArrayList<LeafVariant>();
            int metadata = 0;
            for (final TreeDefinition definition : TreeDefinition.VALUES) {
                if (definition.hasFruitLeaves()) {
                    PropertyTreeTypeFruit.definitions.add(new LeafVariant(definition, metadata++));
                }
            }
        }
        return PropertyTreeTypeFruit.definitions;
    }
    
    public static LeafVariant getVariant(final int metadata) {
        return getDefinitions().get(metadata);
    }
    
    public static int getBlockCount(final int variantsPerBlock) {
        return (int)Math.ceil(getDefinitions().size() / (float)variantsPerBlock);
    }
    
    public static PropertyTreeTypeFruit create(final String name, final int blockNumber, final int variantsPerBlock) {
        final LeafPredicate filter = new LeafPredicate(blockNumber, variantsPerBlock);
        final Collection<LeafVariant> allowedValues = Collections2.filter((Collection)getDefinitions(), (Predicate)filter);
        return new PropertyTreeTypeFruit(name, allowedValues);
    }
    
    protected PropertyTreeTypeFruit(final String name, final Collection<LeafVariant> allowedValues) {
        super(name, (Class)LeafVariant.class);
        this.nameToValue = new HashMap<String, LeafVariant>();
        this.allowedValues = allowedValues;
        for (final LeafVariant t : allowedValues) {
            final String s = t.definition.func_176610_l();
            if (this.nameToValue.containsKey(s)) {
                throw new IllegalArgumentException("Multiple values have the same name '" + s + "'");
            }
            this.nameToValue.put(s, t);
        }
    }
    
    public Collection<LeafVariant> func_177700_c() {
        return this.allowedValues;
    }
    
    public Optional<LeafVariant> func_185929_b(final String value) {
        return (Optional<LeafVariant>)Optional.fromNullable((Object)this.nameToValue.get(value));
    }
    
    public String getName(final LeafVariant value) {
        return value.definition.func_176610_l();
    }
    
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof PropertyTreeTypeFruit && super.equals(o)) {
            final PropertyTreeTypeFruit property = (PropertyTreeTypeFruit)o;
            return this.allowedValues.equals(property.allowedValues) && this.nameToValue.equals(property.nameToValue);
        }
        return false;
    }
    
    public LeafVariant getFirstType() {
        return this.func_177700_c().iterator().next();
    }
    
    static {
        PropertyTreeTypeFruit.definitions = null;
    }
    
    public static class LeafVariant implements Comparable<LeafVariant>
    {
        public final TreeDefinition definition;
        public final int metadata;
        
        public LeafVariant(final TreeDefinition definition, final int metadata) {
            this.definition = definition;
            this.metadata = metadata;
        }
        
        @Override
        public int compareTo(final LeafVariant o) {
            return this.metadata - o.metadata;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final LeafVariant that = (LeafVariant)o;
            return this.metadata == that.metadata && this.definition == that.definition;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.definition, this.metadata);
        }
    }
    
    private static class LeafPredicate implements Predicate<LeafVariant>
    {
        private final int minMeta;
        private final int maxMeta;
        
        public LeafPredicate(final int blockNumber, final int variantsPerBlock) {
            this.minMeta = blockNumber * variantsPerBlock;
            this.maxMeta = this.minMeta + variantsPerBlock - 1;
        }
        
        public boolean apply(@Nullable final LeafVariant variant) {
            return variant != null && variant.metadata >= this.minMeta && variant.metadata <= this.maxMeta;
        }
    }
}
