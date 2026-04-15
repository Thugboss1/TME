// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.repository;

import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import slimeknights.mantle.client.book.data.SectionData;
import java.util.List;

public abstract class BookRepository
{
    public static final BookRepository DUMMY;
    
    public abstract List<SectionData> getSections();
    
    public ResourceLocation getResourceLocation(final String path) {
        return this.getResourceLocation(path, false);
    }
    
    public abstract ResourceLocation getResourceLocation(final String p0, final boolean p1);
    
    public abstract IResource getResource(final ResourceLocation p0);
    
    public boolean resourceExists(final String location) {
        return this.resourceExists(new ResourceLocation(location));
    }
    
    public abstract boolean resourceExists(final ResourceLocation p0);
    
    public String resourceToString(final IResource resource) {
        return this.resourceToString(resource, true);
    }
    
    public abstract String resourceToString(final IResource p0, final boolean p1);
    
    static {
        DUMMY = new DummyRepository();
    }
}
