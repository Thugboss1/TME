// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models.obj;

import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.client.model.IModel;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.util.IELogger;
import java.util.Locale;
import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.ICustomModelLoader;

public class IEOBJLoader implements ICustomModelLoader
{
    private IResourceManager manager;
    private final Set<String> enabledDomains;
    private final Map<ResourceLocation, IEOBJModel> cache;
    private final Map<ResourceLocation, Exception> errors;
    public static IEOBJLoader instance;
    
    public IEOBJLoader() {
        this.enabledDomains = new HashSet<String>();
        this.cache = new HashMap<ResourceLocation, IEOBJModel>();
        this.errors = new HashMap<ResourceLocation, Exception>();
    }
    
    public void addDomain(final String domain) {
        this.enabledDomains.add(domain.toLowerCase(Locale.ENGLISH));
        IELogger.info((Object)("Custom OBJLoader: Domain has been added: " + domain.toLowerCase(Locale.ENGLISH)));
    }
    
    public boolean accepts(@Nonnull final ResourceLocation modelLocation) {
        return this.enabledDomains.contains(modelLocation.func_110624_b()) && modelLocation.func_110623_a().endsWith(".obj.ie");
    }
    
    @Nonnull
    public IModel loadModel(@Nonnull final ResourceLocation modelLocation) throws Exception {
        if (!this.cache.containsKey(modelLocation)) {
            final IModel model = OBJLoader.INSTANCE.loadModel(modelLocation);
            if (model instanceof OBJModel) {
                final IEOBJModel ieobj = new IEOBJModel(((OBJModel)model).getMatLib(), modelLocation);
                this.cache.put(modelLocation, ieobj);
            }
        }
        final IEOBJModel model2 = this.cache.get(modelLocation);
        if (model2 == null) {
            return ModelLoaderRegistry.getMissingModel();
        }
        return (IModel)model2;
    }
    
    public void func_110549_a(@Nonnull final IResourceManager resourceManager) {
        this.manager = resourceManager;
        this.cache.clear();
        this.errors.clear();
    }
    
    static {
        IEOBJLoader.instance = new IEOBJLoader();
    }
}
