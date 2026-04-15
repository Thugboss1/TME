// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.internal.EvaluationContext;
import de.keksuccino.konkrete.json.jsonpath.internal.function.latebinding.ILateBindingValue;
import de.keksuccino.konkrete.json.jsonpath.internal.Path;

public class Parameter
{
    private ParamType type;
    private Path path;
    private ILateBindingValue lateBinding;
    private Boolean evaluated;
    private String json;
    
    public Parameter() {
        this.evaluated = false;
    }
    
    public Parameter(final String json) {
        this.evaluated = false;
        this.json = json;
        this.type = ParamType.JSON;
    }
    
    public Parameter(final Path path) {
        this.evaluated = false;
        this.path = path;
        this.type = ParamType.PATH;
    }
    
    public Object getValue() {
        return this.lateBinding.get();
    }
    
    public void setLateBinding(final ILateBindingValue lateBinding) {
        this.lateBinding = lateBinding;
    }
    
    public Path getPath() {
        return this.path;
    }
    
    public void setEvaluated(final Boolean evaluated) {
        this.evaluated = evaluated;
    }
    
    public boolean hasEvaluated() {
        return this.evaluated;
    }
    
    public ParamType getType() {
        return this.type;
    }
    
    public void setType(final ParamType type) {
        this.type = type;
    }
    
    public void setPath(final Path path) {
        this.path = path;
    }
    
    public String getJson() {
        return this.json;
    }
    
    public void setJson(final String json) {
        this.json = json;
    }
    
    public ILateBindingValue getILateBingValue() {
        return this.lateBinding;
    }
    
    public static <T> List<T> toList(final Class<T> type, final EvaluationContext ctx, final List<Parameter> parameters) {
        final List<T> values = new ArrayList<T>();
        if (null != parameters) {
            for (final Parameter param : parameters) {
                consume(type, ctx, values, param.getValue());
            }
        }
        return values;
    }
    
    public static void consume(final Class expectedType, final EvaluationContext ctx, final Collection collection, final Object value) {
        if (ctx.configuration().jsonProvider().isArray(value)) {
            for (final Object o : ctx.configuration().jsonProvider().toIterable(value)) {
                if (o != null && expectedType.isAssignableFrom(o.getClass())) {
                    collection.add(o);
                }
                else {
                    if (o == null || expectedType != String.class) {
                        continue;
                    }
                    collection.add(o.toString());
                }
            }
        }
        else if (value != null && expectedType.isAssignableFrom(value.getClass())) {
            collection.add(value);
        }
        else if (value != null && expectedType == String.class) {
            collection.add(value.toString());
        }
    }
}
