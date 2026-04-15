// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Objects;
import java.util.Collection;
import java.util.LinkedHashMap;
import mezz.jei.startup.StackHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.Internal;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Map;
import java.util.function.Function;
import java.util.AbstractSet;

public class IngredientSet<V> extends AbstractSet<V>
{
    private final Function<V, String> uidGenerator;
    private final Map<String, V> ingredients;
    
    public static <V> IngredientSet<V> create(final IIngredientType<V> ingredientType, final IIngredientHelper<V> ingredientHelper) {
        Function<V, String> uidGenerator;
        if (ingredientType == VanillaTypes.ITEM) {
            final StackHelper stackHelper = Internal.getStackHelper();
            uidGenerator = (Function<V, String>)(stack -> stackHelper.getUniqueIdentifierForStack((ItemStack)stack, StackHelper.UidMode.FULL));
        }
        else {
            uidGenerator = ingredientHelper::getUniqueId;
        }
        return new IngredientSet<V>(uidGenerator);
    }
    
    private IngredientSet(final Function<V, String> uidGenerator) {
        this.uidGenerator = uidGenerator;
        this.ingredients = new LinkedHashMap<String, V>();
    }
    
    @Override
    public boolean add(final V v) {
        final String uid = this.uidGenerator.apply(v);
        return this.ingredients.put(uid, v) == null;
    }
    
    @Override
    public boolean remove(final Object o) {
        final String uid = this.uidGenerator.apply((V)o);
        return this.ingredients.remove(uid) != null;
    }
    
    @Override
    public boolean removeAll(final Collection<?> c) {
        if (c instanceof IngredientSet) {
            return super.removeAll(c);
        }
        Objects.requireNonNull(c);
        boolean modified = false;
        for (final Object aC : c) {
            modified |= this.remove(aC);
        }
        return modified;
    }
    
    @Override
    public boolean contains(final Object o) {
        final String uid = this.uidGenerator.apply((V)o);
        return this.ingredients.containsKey(uid);
    }
    
    @Nullable
    public V getByUid(final String uid) {
        return this.ingredients.get(uid);
    }
    
    @Override
    public void clear() {
        this.ingredients.clear();
    }
    
    @Override
    public Iterator<V> iterator() {
        return this.ingredients.values().iterator();
    }
    
    @Override
    public int size() {
        return this.ingredients.size();
    }
}
