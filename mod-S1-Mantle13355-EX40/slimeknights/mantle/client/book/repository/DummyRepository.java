// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.repository;

import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;
import slimeknights.mantle.client.book.data.SectionData;
import java.util.List;

public class DummyRepository extends BookRepository
{
    @Override
    public List<SectionData> getSections() {
        return null;
    }
    
    @Override
    public ResourceLocation getResourceLocation(final String path, final boolean safe) {
        return null;
    }
    
    @Override
    public IResource getResource(final ResourceLocation loc) {
        return null;
    }
    
    @Override
    public boolean resourceExists(final ResourceLocation location) {
        return false;
    }
    
    @Override
    public String resourceToString(final IResource resource, final boolean skipCommments) {
        return null;
    }
}
