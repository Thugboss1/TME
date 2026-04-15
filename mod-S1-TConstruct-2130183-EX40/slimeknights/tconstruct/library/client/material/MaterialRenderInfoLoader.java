// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.client.material;

import com.google.gson.JsonObject;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import com.google.common.collect.Maps;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import slimeknights.tconstruct.library.Util;
import java.io.Reader;
import net.minecraftforge.fml.common.ModContainer;
import java.util.List;
import java.util.Iterator;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.FileNotFoundException;
import slimeknights.tconstruct.library.client.MaterialRenderInfo;
import slimeknights.tconstruct.library.client.model.ModelHelper;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.Lists;
import slimeknights.tconstruct.library.materials.Material;
import slimeknights.tconstruct.library.TinkerRegistry;
import java.util.Map;
import net.minecraft.client.resources.IResourceManager;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import org.apache.logging.log4j.Logger;
import net.minecraft.client.resources.IResourceManagerReloadListener;

public class MaterialRenderInfoLoader implements IResourceManagerReloadListener
{
    public static final MaterialRenderInfoLoader INSTANCE;
    private static Logger log;
    private static final Type TYPE;
    private static final Gson GSON;
    private IResourceManager resourceManager;
    static Map<String, Class<? extends IMaterialRenderInfoDeserializer>> renderInfoDeserializers;
    
    public static void addRenderInfo(final String id, final Class<? extends IMaterialRenderInfoDeserializer> clazz) {
        MaterialRenderInfoLoader.renderInfoDeserializers.put(id, clazz);
    }
    
    public void loadRenderInfo() {
        for (final Material material : TinkerRegistry.getAllMaterials()) {
            final List<String> domains = Lists.newArrayList();
            final ModContainer registeredBy = TinkerRegistry.getTrace(material);
            if (!"tconstruct".equals(registeredBy.getModId())) {
                domains.add(registeredBy.getModId().toLowerCase());
            }
            domains.add("tconstruct");
            domains.add("minecraft");
            for (final String domain : domains) {
                final ResourceLocation location = new ResourceLocation(domain, "materials/" + material.getIdentifier());
                try {
                    final Reader reader = ModelHelper.getReaderForResource(location, this.resourceManager);
                    final IMaterialRenderInfoDeserializer deserializer = (IMaterialRenderInfoDeserializer)MaterialRenderInfoLoader.GSON.fromJson(reader, MaterialRenderInfoLoader.TYPE);
                    if (deserializer == null) {
                        continue;
                    }
                    (material.renderInfo = deserializer.getMaterialRenderInfo()).setTextureSuffix(deserializer.getSuffix());
                }
                catch (final FileNotFoundException e) {
                    if (material.renderInfo != null) {
                        continue;
                    }
                    material.renderInfo = new MaterialRenderInfo.Default(material.materialTextColor);
                    MaterialRenderInfoLoader.log.warn("Material " + material.getIdentifier() + " has no rendering info. Substituting default");
                }
                catch (final IOException | JsonParseException e2) {
                    MaterialRenderInfoLoader.log.error("Exception when loading render info for material " + material.getIdentifier() + " from file " + location.toString(), (Throwable)e2);
                }
            }
        }
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        this.resourceManager = resourceManager;
        this.loadRenderInfo();
    }
    
    static {
        INSTANCE = new MaterialRenderInfoLoader();
        MaterialRenderInfoLoader.log = Util.getLogger("RenderInfoLoader");
        TYPE = new TypeToken<IMaterialRenderInfoDeserializer>() {}.getType();
        GSON = new GsonBuilder().registerTypeAdapter(MaterialRenderInfoLoader.TYPE, (Object)new MaterialInfoDeserializerDeserializer()).create();
        MaterialRenderInfoLoader.renderInfoDeserializers = Maps.newHashMap();
    }
    
    private static class MaterialInfoDeserializerDeserializer implements JsonDeserializer<IMaterialRenderInfoDeserializer>
    {
        public IMaterialRenderInfoDeserializer deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final JsonObject jsonObject = json.getAsJsonObject();
            final String type = jsonObject.get("type").getAsString();
            final Class<? extends IMaterialRenderInfoDeserializer> deserializerClass = MaterialRenderInfoLoader.renderInfoDeserializers.get(type);
            if (deserializerClass == null) {
                throw new JsonParseException("Unknown material texture type: " + type);
            }
            final JsonElement parameters = jsonObject.get("parameters");
            final IMaterialRenderInfoDeserializer deserializer = (IMaterialRenderInfoDeserializer)MaterialRenderInfoLoader.GSON.fromJson(parameters, (Class)deserializerClass);
            if (deserializer != null && jsonObject.has("suffix")) {
                deserializer.setSuffix(jsonObject.get("suffix").getAsString());
            }
            return deserializer;
        }
    }
}
