// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.repository;

import java.util.Iterator;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.Charsets;
import java.io.IOException;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import slimeknights.mantle.client.book.BookLoader;
import slimeknights.mantle.client.book.data.SectionData;
import java.util.List;

public class FileRepository extends BookRepository
{
    public final String location;
    
    public FileRepository(final String location) {
        this.location = location;
    }
    
    @Override
    public List<SectionData> getSections() {
        return new ArrayList<SectionData>((Collection<? extends SectionData>)Arrays.asList((Object[])BookLoader.GSON.fromJson(this.resourceToString(this.getResource(this.getResourceLocation("index.json"))), (Class)SectionData[].class)));
    }
    
    @Override
    public ResourceLocation getResourceLocation(final String path, final boolean safe) {
        if (path == null) {
            return safe ? new ResourceLocation("") : null;
        }
        if (!path.contains(":")) {
            String langPath = null;
            if (Minecraft.func_71410_x().func_135016_M() != null && Minecraft.func_71410_x().func_135016_M().func_135041_c() != null) {
                langPath = Minecraft.func_71410_x().func_135016_M().func_135041_c().func_135034_a();
            }
            final String defaultLangPath = "en_US";
            if (langPath != null) {
                final ResourceLocation res = new ResourceLocation(this.location + "/" + langPath + "/" + path);
                if (this.resourceExists(res)) {
                    return res;
                }
            }
            ResourceLocation res = new ResourceLocation(this.location + "/" + defaultLangPath + "/" + path);
            if (this.resourceExists(res)) {
                return res;
            }
            res = new ResourceLocation(this.location + "/" + path);
            if (this.resourceExists(res)) {
                return res;
            }
            return safe ? new ResourceLocation("") : null;
        }
        else {
            final ResourceLocation res2 = new ResourceLocation(path);
            if (this.resourceExists(res2)) {
                return res2;
            }
            return safe ? new ResourceLocation("") : null;
        }
    }
    
    @Override
    public IResource getResource(final ResourceLocation loc) {
        if (loc == null) {
            return null;
        }
        try {
            return Minecraft.func_71410_x().func_110442_L().func_110536_a(loc);
        }
        catch (final IOException e) {
            return null;
        }
    }
    
    @Override
    public boolean resourceExists(final ResourceLocation location) {
        if (location == null) {
            return false;
        }
        try {
            Minecraft.func_71410_x().func_110442_L().func_110536_a(location);
            return true;
        }
        catch (final IOException e) {
            return false;
        }
    }
    
    @Override
    public String resourceToString(final IResource resource, final boolean skipCommments) {
        if (resource == null) {
            return "";
        }
        try {
            final Iterator iterator = IOUtils.readLines(resource.func_110527_b(), Charsets.UTF_8).iterator();
            final StringBuilder builder = new StringBuilder();
            boolean isLongComment = false;
            while (iterator.hasNext()) {
                final String s = iterator.next().trim() + "\n";
                if (skipCommments) {
                    if (isLongComment) {
                        if (s.endsWith("*/")) {
                            isLongComment = false;
                            continue;
                        }
                        continue;
                    }
                    else {
                        if (s.startsWith("/*")) {
                            isLongComment = true;
                            continue;
                        }
                        if (s.startsWith("//")) {
                            continue;
                        }
                    }
                }
                builder.append(s);
            }
            return builder.toString().trim();
        }
        catch (final IOException e) {
            e.printStackTrace();
            return "";
        }
    }
}
