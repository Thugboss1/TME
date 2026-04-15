// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.path;

import java.util.Iterator;
import java.util.ArrayList;
import de.keksuccino.konkrete.json.jsonpath.PathNotFoundException;
import de.keksuccino.konkrete.json.jsonpath.Option;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import de.keksuccino.konkrete.json.jsonpath.internal.PathRef;
import de.keksuccino.konkrete.json.jsonpath.InvalidPathException;
import java.util.List;

class PropertyPathToken extends PathToken
{
    private final List<String> properties;
    private final String stringDelimiter;
    
    public PropertyPathToken(final List<String> properties, final char stringDelimiter) {
        if (properties.isEmpty()) {
            throw new InvalidPathException("Empty properties");
        }
        this.properties = properties;
        this.stringDelimiter = Character.toString(stringDelimiter);
    }
    
    public List<String> getProperties() {
        return this.properties;
    }
    
    public boolean singlePropertyCase() {
        return this.properties.size() == 1;
    }
    
    public boolean multiPropertyMergeCase() {
        return this.isLeaf() && this.properties.size() > 1;
    }
    
    public boolean multiPropertyIterationCase() {
        return !this.isLeaf() && this.properties.size() > 1;
    }
    
    @Override
    public void evaluate(final String currentPath, final PathRef parent, final Object model, final EvaluationContextImpl ctx) {
        assert Utils.onlyOneIsTrueNonThrow(this.singlePropertyCase(), this.multiPropertyMergeCase(), this.multiPropertyIterationCase());
        if (!ctx.jsonProvider().isMap(model)) {
            if (!this.isUpstreamDefinite() || ctx.options().contains(Option.SUPPRESS_EXCEPTIONS)) {
                return;
            }
            final String m = (model == null) ? "null" : model.getClass().getName();
            throw new PathNotFoundException(String.format("Expected to find an object with property %s in path %s but found '%s'. This is not a json object according to the JsonProvider: '%s'.", this.getPathFragment(), currentPath, m, ctx.configuration().jsonProvider().getClass().getName()));
        }
        else {
            if (this.singlePropertyCase() || this.multiPropertyMergeCase()) {
                this.handleObjectProperty(currentPath, model, ctx, this.properties);
                return;
            }
            assert this.multiPropertyIterationCase();
            final List<String> currentlyHandledProperty = new ArrayList<String>(1);
            currentlyHandledProperty.add(null);
            for (final String property : this.properties) {
                currentlyHandledProperty.set(0, property);
                this.handleObjectProperty(currentPath, model, ctx, currentlyHandledProperty);
            }
        }
    }
    
    @Override
    public boolean isTokenDefinite() {
        return this.singlePropertyCase() || this.multiPropertyMergeCase();
    }
    
    public String getPathFragment() {
        return "[" + Utils.join(",", this.stringDelimiter, this.properties) + "]";
    }
}
