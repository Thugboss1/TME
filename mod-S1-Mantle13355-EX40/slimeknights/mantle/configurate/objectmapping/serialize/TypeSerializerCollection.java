// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.objectmapping.serialize;

import java.util.Iterator;
import com.google.common.base.Preconditions;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import com.google.common.reflect.TypeToken;
import java.util.Map;

public class TypeSerializerCollection
{
    private final TypeSerializerCollection parent;
    private final Map<TypeToken<?>, TypeSerializer<?>> typeMatches;
    private final Map<Predicate<TypeToken<?>>, TypeSerializer<?>> functionMatches;
    
    TypeSerializerCollection(final TypeSerializerCollection parent) {
        this.typeMatches = new ConcurrentHashMap<TypeToken<?>, TypeSerializer<?>>();
        this.functionMatches = new ConcurrentHashMap<Predicate<TypeToken<?>>, TypeSerializer<?>>();
        this.parent = parent;
    }
    
    public <T> TypeSerializer<T> get(TypeToken<T> type) {
        Preconditions.checkNotNull((Object)type, (Object)"type");
        type = (TypeToken<T>)type.wrap();
        TypeSerializer<?> serial = this.typeMatches.get(type);
        if (serial == null) {
            for (final Map.Entry<TypeToken<?>, TypeSerializer<?>> ent : this.typeMatches.entrySet()) {
                if (ent.getKey().isSupertypeOf((TypeToken)type)) {
                    serial = ent.getValue();
                    this.typeMatches.put(type, serial);
                    break;
                }
            }
        }
        if (serial == null) {
            for (final Map.Entry<Predicate<TypeToken<?>>, TypeSerializer<?>> ent2 : this.functionMatches.entrySet()) {
                if (ent2.getKey().test((Object)type)) {
                    serial = ent2.getValue();
                    this.typeMatches.put(type, serial);
                    break;
                }
            }
        }
        if (serial == null && this.parent != null) {
            serial = this.parent.get((com.google.common.reflect.TypeToken<?>)type);
        }
        return (TypeSerializer<T>)serial;
    }
    
    public <T> TypeSerializerCollection registerType(final TypeToken<T> type, final TypeSerializer<? super T> serializer) {
        Preconditions.checkNotNull((Object)type, (Object)"type");
        Preconditions.checkNotNull((Object)serializer, (Object)"serializer");
        this.typeMatches.put(type, serializer);
        return this;
    }
    
    public <T> TypeSerializerCollection registerPredicate(final Predicate<TypeToken<T>> type, final TypeSerializer<? super T> serializer) {
        Preconditions.checkNotNull((Object)type, (Object)"type");
        Preconditions.checkNotNull((Object)serializer, (Object)"serializer");
        this.functionMatches.put((Predicate<TypeToken<?>>)type, serializer);
        return this;
    }
    
    public TypeSerializerCollection newChild() {
        return new TypeSerializerCollection(this);
    }
}
