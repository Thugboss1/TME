// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal;

import java.util.Collection;
import java.util.List;
import de.keksuccino.konkrete.json.jsonpath.Configuration;

public interface EvaluationContext
{
    Configuration configuration();
    
    Object rootDocument();
    
     <T> T getValue();
    
     <T> T getValue(final boolean p0);
    
     <T> T getPath();
    
    List<String> getPathList();
    
    Collection<PathRef> updateOperations();
}
