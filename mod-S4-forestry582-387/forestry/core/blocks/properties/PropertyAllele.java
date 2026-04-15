// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks.properties;

import java.util.Collection;
import java.util.List;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.AlleleManager;
import com.google.common.base.Optional;
import com.google.common.base.MoreObjects;
import net.minecraft.block.properties.IProperty;
import forestry.api.genetics.IAlleleProperty;

public abstract class PropertyAllele<A extends IAlleleProperty<A>> implements IProperty<A>
{
    protected final String name;
    
    public PropertyAllele(final String name) {
        this.name = name;
    }
    
    public String func_177701_a() {
        return this.name;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("name", (Object)this.name).add("clazz", (Object)this.func_177699_b()).add("values", (Object)this.getAllowedValues()).toString();
    }
    
    @Override
    public final int hashCode() {
        return 31 * this.func_177699_b().hashCode() + this.name.hashCode();
    }
    
    public Optional<A> func_185929_b(final String value) {
        final IAllele allele = AlleleManager.alleleRegistry.getAllele(value);
        final Class<A> valueClass = this.func_177699_b();
        if (valueClass.isInstance(allele)) {
            return (Optional<A>)Optional.of((Object)valueClass.cast(allele));
        }
        return (Optional<A>)Optional.absent();
    }
    
    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }
        if (object != null && this.getClass() == object.getClass()) {
            final PropertyAllele propertyAllele = (PropertyAllele)object;
            return this.name.equals(propertyAllele.name);
        }
        return false;
    }
    
    public abstract List<A> getAllowedValues();
}
