// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.configurate.loader;

import java.util.Collection;
import java.io.IOException;
import java.util.Optional;
import java.io.BufferedReader;

public interface CommentHandler
{
    Optional<String> extractHeader(final BufferedReader p0) throws IOException;
    
    Collection<String> toComment(final Collection<String> p0);
}
