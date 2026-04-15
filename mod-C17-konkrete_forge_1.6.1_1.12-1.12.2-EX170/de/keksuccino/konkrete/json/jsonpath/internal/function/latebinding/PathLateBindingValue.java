// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.function.latebinding;

import java.util.Objects;
import de.keksuccino.konkrete.json.jsonpath.Configuration;
import de.keksuccino.konkrete.json.jsonpath.internal.Path;

public class PathLateBindingValue implements ILateBindingValue
{
    private final Path path;
    private final String rootDocument;
    private final Configuration configuration;
    private final Object result;
    
    public PathLateBindingValue(final Path path, final Object rootDocument, final Configuration configuration) {
        this.path = path;
        this.rootDocument = rootDocument.toString();
        this.configuration = configuration;
        this.result = path.evaluate(rootDocument, rootDocument, configuration).getValue();
    }
    
    @Override
    public Object get() {
        return this.result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PathLateBindingValue that = (PathLateBindingValue)o;
        return Objects.equals(this.path, that.path) && this.rootDocument.equals(that.rootDocument) && Objects.equals(this.configuration, that.configuration);
    }
}
