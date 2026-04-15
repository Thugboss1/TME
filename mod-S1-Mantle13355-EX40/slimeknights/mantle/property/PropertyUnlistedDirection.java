// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.property;

import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import com.google.common.base.Predicate;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.PropertyDirection;

public class PropertyUnlistedDirection extends PropertyDirection implements IUnlistedProperty<EnumFacing>
{
    public PropertyUnlistedDirection(final String name, final Collection<EnumFacing> values) {
        super(name, (Collection)values);
    }
    
    public PropertyUnlistedDirection(final String name, final Predicate<EnumFacing> filter) {
        this(name, Collections2.filter((Collection)Lists.newArrayList((Object[])EnumFacing.values()), (Predicate)filter));
    }
    
    public boolean isValid(final EnumFacing value) {
        return true;
    }
    
    public Class<EnumFacing> getType() {
        return this.func_177699_b();
    }
    
    public String valueToString(final EnumFacing value) {
        return this.func_177702_a((Enum)value);
    }
}
