// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.models;

import com.google.gson.JsonParser;
import java.util.Iterator;
import com.google.gson.JsonElement;
import java.util.Collection;
import java.util.Map;
import com.google.common.collect.ImmutableSet;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import javax.annotation.Nullable;
import net.minecraftforge.client.model.IModel;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonObject;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;

public class ModelData
{
    @Nonnull
    public final ResourceLocation location;
    @Nonnull
    public final JsonObject data;
    @Nonnull
    public final ImmutableMap<String, String> textures;
    @Nullable
    private IModel model;
    
    public ModelData(@Nonnull final ResourceLocation location, @Nonnull final JsonObject data, @Nonnull final ImmutableMap<String, String> textures) {
        this.location = location;
        this.data = data;
        this.textures = textures;
    }
    
    public void attemptToLoad(final boolean throwError) {
        try {
            this.model = ModelLoaderRegistry.getModel(this.location);
            this.model = this.model.retexture((ImmutableMap)this.textures).process((ImmutableMap)asMap(this.data, false));
        }
        catch (final Exception e) {
            if (throwError) {
                throw new RuntimeException(e);
            }
        }
    }
    
    @Nullable
    public IModel getModel() {
        return this.model;
    }
    
    public static ModelData fromMap(final ImmutableMap<String, String> customData, final ImmutableSet<String> ownKeys, final String base, final ImmutableMap<String, String> texReplacements) {
        return fromJson(asJsonObject((Map<String, String>)customData), (Collection<String>)ownKeys, base, texReplacements);
    }
    
    public static ModelData fromJson(final JsonObject customData, final Collection<String> ownKeys, final ImmutableMap<String, String> texReplacements) {
        return fromJson(customData, ownKeys, "model", texReplacements);
    }
    
    public static ModelData fromJson(final JsonObject customData, final Collection<String> knownKeys, final String modelKey, ImmutableMap<String, String> texReplacements) {
        final String baseLocStr = customData.get(modelKey).getAsString();
        final ResourceLocation baseLoc = new ResourceLocation(baseLocStr);
        JsonObject customBase = new JsonObject();
        if (customData.has("custom")) {
            customBase = customData.get("custom").getAsJsonObject();
        }
        for (final Map.Entry<String, JsonElement> e : customData.entrySet()) {
            if (!knownKeys.contains(e.getKey()) && !customBase.has((String)e.getKey())) {
                customBase.add((String)e.getKey(), (JsonElement)e.getValue());
            }
        }
        if (customData.has("textures")) {
            final JsonObject obj = customData.get("textures").getAsJsonObject();
            final ImmutableMap.Builder<String, String> b = (ImmutableMap.Builder<String, String>)ImmutableMap.builder();
            b.putAll((Map)texReplacements);
            b.putAll((Map)asMap(obj, true));
            texReplacements = (ImmutableMap<String, String>)b.build();
        }
        return new ModelData(baseLoc, customBase, texReplacements);
    }
    
    public static JsonObject asJsonObject(final Map<String, String> map) {
        final JsonObject ret = new JsonObject();
        final JsonParser parser = new JsonParser();
        for (final Map.Entry<String, String> e : map.entrySet()) {
            ret.add((String)e.getKey(), parser.parse((String)e.getValue()));
        }
        return ret;
    }
    
    public static ImmutableMap<String, String> asMap(final JsonObject obj, final boolean cleanStrings) {
        final ImmutableMap.Builder<String, String> ret = (ImmutableMap.Builder<String, String>)new ImmutableMap.Builder();
        for (final Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            if (cleanStrings && entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()) {
                ret.put((Object)entry.getKey(), (Object)entry.getValue().getAsString());
            }
            else {
                ret.put((Object)entry.getKey(), (Object)entry.getValue().toString());
            }
        }
        return (ImmutableMap<String, String>)ret.build();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ModelData modelData = (ModelData)o;
        return this.location.equals((Object)modelData.location) && this.data.equals((Object)modelData.data) && this.textures.equals((Object)modelData.textures);
    }
    
    @Override
    public int hashCode() {
        int result = this.location.hashCode();
        result = 31 * result + this.data.hashCode();
        result = 31 * result + this.textures.hashCode();
        return result;
    }
}
