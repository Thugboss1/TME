// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.resources.IResourceManager;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import net.minecraft.client.resources.IResource;

public class ResourceUtil
{
    private ResourceUtil() {
    }
    
    public static BufferedReader createReader(final IResource resource) {
        return new BufferedReader(new InputStreamReader(resource.func_110527_b(), StandardCharsets.UTF_8));
    }
    
    @Nullable
    public static IResource getResource(final ResourceLocation location) {
        try {
            final IResourceManager resourceManager = Minecraft.func_71410_x().func_110442_L();
            return resourceManager.func_110536_a(location);
        }
        catch (final IOException e) {
            return null;
        }
    }
    
    public static List<IResource> getResources(final ResourceLocation location) {
        try {
            final IResourceManager resourceManager = Minecraft.func_71410_x().func_110442_L();
            return resourceManager.func_135056_b(location);
        }
        catch (final IOException e) {
            return Collections.emptyList();
        }
    }
}
