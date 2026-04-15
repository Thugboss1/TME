// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.loader.blockstate;

import com.google.gson.JsonParseException;
import com.google.gson.JsonObject;
import net.minecraft.util.JsonUtils;
import codechicken.lib.util.TransformUtils;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import com.google.common.base.MoreObjects;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.common.model.IModelState;
import java.util.Optional;
import net.minecraft.util.ResourceLocation;
import codechicken.lib.util.Copyable;

public class CCVariant implements Copyable<CCVariant>
{
    protected ResourceLocation model;
    protected Optional<IModelState> state;
    protected Optional<Boolean> uvLock;
    protected Optional<Boolean> smooth;
    protected Optional<Boolean> gui3d;
    protected Optional<Integer> weight;
    protected Map<String, String> textures;
    protected Map<String, String> customData;
    protected Map<String, Map<String, CCVariant>> subVariants;
    
    public CCVariant() {
        this.state = Optional.empty();
        this.uvLock = Optional.empty();
        this.smooth = Optional.empty();
        this.gui3d = Optional.empty();
        this.weight = Optional.empty();
        this.textures = new HashMap<String, String>();
        this.customData = new HashMap<String, String>();
        this.subVariants = new LinkedHashMap<String, Map<String, CCVariant>>();
    }
    
    public CCVariant(final CCVariant variant) {
        this.state = Optional.empty();
        this.uvLock = Optional.empty();
        this.smooth = Optional.empty();
        this.gui3d = Optional.empty();
        this.weight = Optional.empty();
        this.textures = new HashMap<String, String>();
        this.customData = new HashMap<String, String>();
        this.subVariants = new LinkedHashMap<String, Map<String, CCVariant>>();
        this.model = variant.model;
        this.state = variant.state;
        this.uvLock = variant.uvLock;
        this.smooth = variant.smooth;
        this.gui3d = variant.gui3d;
        this.weight = variant.weight;
        this.textures = new HashMap<String, String>(variant.textures);
        this.customData = new HashMap<String, String>(this.customData);
        this.subVariants = new LinkedHashMap<String, Map<String, CCVariant>>(variant.subVariants);
    }
    
    public CCVariant with(final CCVariant other) {
        if (this.model == null || other.model != null) {
            this.model = other.model;
        }
        if (other.state.isPresent()) {
            this.state = other.state;
        }
        if (other.uvLock.isPresent()) {
            this.uvLock = other.uvLock;
        }
        if (other.smooth.isPresent()) {
            this.smooth = other.smooth;
        }
        if (other.gui3d.isPresent()) {
            this.gui3d = other.gui3d;
        }
        if (other.weight.isPresent()) {
            this.weight = other.weight;
        }
        final HashMap<String, String> newTextures = new HashMap<String, String>();
        newTextures.putAll(this.textures);
        newTextures.putAll(other.textures);
        this.textures = new LinkedHashMap<String, String>(newTextures);
        final HashMap<String, String> newCustomData = new HashMap<String, String>();
        newCustomData.putAll(this.customData);
        newCustomData.putAll(other.customData);
        this.customData = new LinkedHashMap<String, String>(newCustomData);
        return this;
    }
    
    public boolean hasModel() {
        return this.model != null;
    }
    
    public boolean hasTextures() {
        return this.textures.size() != 0;
    }
    
    public boolean hasCustomData() {
        return this.customData.size() != 0;
    }
    
    public List<String> getPossibleVariantNames() {
        final List<String> variantNames = new ArrayList<String>();
        for (final String variantName : this.subVariants.keySet()) {
            variantNames.add(variantName);
            for (final CCVariant subVariant : this.subVariants.get(variantName).values()) {
                variantNames.addAll(subVariant.getPossibleVariantNames());
            }
        }
        return variantNames;
    }
    
    public List<String> getPossibleVariantValues(final String variant) {
        final List<String> variantValues = new ArrayList<String>();
        for (final String variantName : this.subVariants.keySet()) {
            if (variantName.equals(variant) && this.subVariants.containsKey(variant)) {
                variantValues.addAll(this.subVariants.get(variant).keySet());
            }
            for (final CCVariant subVariant : this.subVariants.get(variantName).values()) {
                variantValues.addAll(subVariant.getPossibleVariantValues(variant));
            }
        }
        return variantValues;
    }
    
    public CCVariant applySubOverrides(final CCVariant parent, final Map<String, String> kvArray) {
        CCVariant finalVariant = parent;
        for (final Map.Entry<String, String> entry : kvArray.entrySet()) {
            for (final Map.Entry<String, Map<String, CCVariant>> variantsEntry : this.subVariants.entrySet()) {
                if (entry.getKey().equals(variantsEntry.getKey())) {
                    final Map<String, CCVariant> variantMap = variantsEntry.getValue();
                    if (!variantMap.containsKey(entry.getValue())) {
                        continue;
                    }
                    finalVariant = finalVariant.with(variantMap.get(entry.getValue()));
                }
            }
        }
        for (final Map.Entry<String, String> entry : kvArray.entrySet()) {
            for (final Map.Entry<String, Map<String, CCVariant>> variantsEntry : this.subVariants.entrySet()) {
                if (entry.getKey().equals(variantsEntry.getKey())) {
                    final Map<String, CCVariant> variantMap = variantsEntry.getValue();
                    if (!variantMap.containsKey(entry.getValue())) {
                        continue;
                    }
                    finalVariant = variantMap.get(entry.getValue()).applySubOverrides(finalVariant, kvArray);
                }
            }
        }
        return finalVariant;
    }
    
    @Override
    public CCVariant copy() {
        return new CCVariant(this);
    }
    
    @Override
    public String toString() {
        final MoreObjects.ToStringHelper helper = MoreObjects.toStringHelper("CCVariant");
        helper.add("Model", (Object)this.model);
        helper.add("IModelState", (Object)this.state);
        final Gson gson = new GsonBuilder().setPrettyPrinting().create();
        helper.add("Textures:", (Object)gson.toJson((Object)this.textures, (Type)Map.class));
        return helper.toString();
    }
    
    public static class Deserializer implements JsonDeserializer<CCVariant>
    {
        public static ResourceLocation getBlockLocation(final String location) {
            final ResourceLocation tmp = new ResourceLocation(location);
            return new ResourceLocation(tmp.func_110624_b(), "block/" + tmp.func_110623_a());
        }
        
        public CCVariant deserialize(final JsonElement element, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final CCVariant variant = new CCVariant();
            final JsonObject json = element.getAsJsonObject();
            if (json.has("model")) {
                final JsonElement modelElement = json.get("model");
                if (modelElement.isJsonNull()) {
                    variant.model = null;
                }
                else {
                    variant.model = getBlockLocation(modelElement.getAsString());
                }
            }
            if (json.has("textures")) {
                for (final Map.Entry<String, JsonElement> entry : json.get("textures").getAsJsonObject().entrySet()) {
                    if (entry.getValue().isJsonNull()) {
                        variant.textures.put(entry.getKey(), "");
                    }
                    else {
                        variant.textures.put(entry.getKey(), entry.getValue().getAsString());
                    }
                }
            }
            variant.state = TransformUtils.parseFromJson(json);
            if (json.has("uvlock")) {
                variant.uvLock = Optional.of(JsonUtils.func_151212_i(json, "uvlock"));
            }
            if (json.has("smooth_lighting")) {
                variant.smooth = Optional.of(JsonUtils.func_151212_i(json, "smooth_lighting"));
            }
            if (json.has("gui3d")) {
                variant.gui3d = Optional.of(JsonUtils.func_151212_i(json, "gui3d"));
            }
            if (json.has("weight")) {
                variant.weight = Optional.of(JsonUtils.func_151203_m(json, "weight"));
            }
            if (json.has("variants")) {
                variant.subVariants.putAll(CCBlockStateLoader.parseVariants(new LinkedHashMap<String, Map<String, CCVariant>>(), json.getAsJsonObject("variants")));
            }
            if (json.has("custom")) {
                for (final Map.Entry<String, JsonElement> e : json.get("custom").getAsJsonObject().entrySet()) {
                    if (e.getValue().isJsonNull()) {
                        variant.customData.put(e.getKey(), null);
                    }
                    else {
                        variant.customData.put(e.getKey(), e.getValue().toString());
                    }
                }
            }
            return variant;
        }
    }
}
