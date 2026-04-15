// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.state;

import java.util.Objects;
import com.google.common.base.Predicates;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import net.minecraftforge.common.property.IUnlistedProperty;

public class PropertyObject<T> implements IUnlistedProperty<T>
{
    private final String name;
    private final Class<T> clazz;
    private final Predicate<T> validator;
    private final Function<T, String> stringFunction;
    
    public PropertyObject(final String name, final Class<T> clazz, final Predicate<T> validator, final Function<T, String> stringFunction) {
        this.name = name;
        this.clazz = clazz;
        this.validator = validator;
        this.stringFunction = stringFunction;
    }
    
    public PropertyObject(final String name, final Class<T> clazz) {
        this(name, (Class)clazz, Predicates.alwaysTrue(), (Function)new Function<T, String>() {
            public String apply(final T input) {
                return Objects.toString(input);
            }
        });
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isValid(final T value) {
        return this.validator.apply((Object)value);
    }
    
    public Class<T> getType() {
        return this.clazz;
    }
    
    public String valueToString(final T value) {
        return (String)this.stringFunction.apply((Object)value);
    }
}
