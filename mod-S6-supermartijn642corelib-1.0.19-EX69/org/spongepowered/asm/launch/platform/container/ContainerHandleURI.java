// 
// Decompiled by Procyon v0.6.0
// 

package org.spongepowered.asm.launch.platform.container;

import java.util.Collections;
import java.util.Collection;
import org.spongepowered.asm.launch.platform.MainAttributes;
import java.io.File;
import java.net.URI;

public class ContainerHandleURI implements IContainerHandle
{
    private final URI uri;
    private final File file;
    private final MainAttributes attributes;
    
    public ContainerHandleURI(final URI uri) {
        this.uri = uri;
        this.file = ((this.uri != null) ? new File(this.uri) : null);
        this.attributes = MainAttributes.of(uri);
    }
    
    public URI getURI() {
        return this.uri;
    }
    
    public File getFile() {
        return this.file;
    }
    
    @Override
    public String getAttribute(final String name) {
        return this.attributes.get(name);
    }
    
    @Override
    public Collection<IContainerHandle> getNestedContainers() {
        return (Collection<IContainerHandle>)Collections.emptyList();
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof ContainerHandleURI && this.uri.equals(((ContainerHandleURI)other).uri);
    }
    
    @Override
    public int hashCode() {
        return this.uri.hashCode();
    }
    
    @Override
    public String toString() {
        return String.format("ContainerHandleURI(%s)", this.uri);
    }
}
