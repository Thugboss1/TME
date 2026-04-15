// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import java.util.HashMap;
import java.util.Locale;
import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.WoodBlockKind;
import javax.annotation.Nullable;
import com.google.gson.JsonPrimitive;
import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonArray;
import java.util.Iterator;
import com.google.gson.JsonObject;
import java.io.InputStream;
import java.io.IOException;
import forestry.core.utils.Log;
import java.io.FileNotFoundException;
import com.google.gson.JsonElement;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class WoodTextureManager
{
    protected static final Map<String, WoodTexture> WOOD_TEXTURES;
    public static final String KIND_KEY = "kind";
    public static final String LOCATION = "/assets/forestry/textures/wood_textures.json";
    
    public static void parseFile() {
        try (final InputStream stream = WoodTextureManager.class.getResourceAsStream("/assets/forestry/textures/wood_textures.json")) {
            if (stream == null) {
                return;
            }
            try (final JsonReader reader = new JsonReader((Reader)new BufferedReader(new InputStreamReader(stream)))) {
                final JsonElement json = Streams.parse(reader);
                if (json.isJsonObject()) {
                    final JsonObject jsonObject = json.getAsJsonObject();
                    for (final Map.Entry<String, JsonElement> jsonEntry : jsonObject.entrySet()) {
                        final JsonElement element = jsonEntry.getValue();
                        if (element.isJsonObject()) {
                            addSingleTexture(jsonEntry.getKey(), element.getAsJsonObject());
                        }
                        else {
                            if (!element.isJsonArray()) {
                                continue;
                            }
                            addTextureMap(jsonEntry.getKey(), element.getAsJsonArray());
                        }
                    }
                }
            }
        }
        catch (final IOException e) {
            if (!(e instanceof FileNotFoundException)) {
                Log.error("Error finding wood textures.", e);
            }
        }
    }
    
    private static void addSingleTexture(final String key, final JsonObject object) {
        WoodTextureManager.WOOD_TEXTURES.put(key, createSimpleTexture(object));
    }
    
    private static void addTextureMap(final String key, final JsonArray jsonArray) {
        final ImmutableMap.Builder<String, WoodTexture.SimpleTexture> textures = (ImmutableMap.Builder<String, WoodTexture.SimpleTexture>)new ImmutableMap.Builder();
        for (final JsonElement elementEntry : jsonArray) {
            if (elementEntry.isJsonObject()) {
                final JsonObject obj = elementEntry.getAsJsonObject();
                final String kind = getKind(obj);
                if (kind == null) {
                    continue;
                }
                textures.put((Object)kind, (Object)createSimpleTexture(obj));
            }
        }
        WoodTextureManager.WOOD_TEXTURES.put(key, new WoodTexture.TextureMap((ImmutableMap<String, WoodTexture.SimpleTexture>)textures.build()));
    }
    
    @Nullable
    private static String getKind(final JsonObject obj) {
        if (!obj.has("kind")) {
            return null;
        }
        final JsonElement element = obj.get("kind");
        if (!element.isJsonPrimitive()) {
            return null;
        }
        final JsonPrimitive primative = element.getAsJsonPrimitive();
        if (!primative.isString()) {
            return null;
        }
        return primative.getAsString();
    }
    
    private static WoodTexture.SimpleTexture createSimpleTexture(final JsonObject obj) {
        final ImmutableMap.Builder<String, String> locations = (ImmutableMap.Builder<String, String>)new ImmutableMap.Builder();
        for (final Map.Entry<String, JsonElement> entry : obj.entrySet()) {
            final JsonElement element = entry.getValue();
            if (element.isJsonPrimitive()) {
                final JsonPrimitive primitive = element.getAsJsonPrimitive();
                if (!primitive.isString()) {
                    continue;
                }
                locations.put((Object)entry.getKey(), (Object)primitive.getAsString());
            }
        }
        return new WoodTexture.SimpleTexture((ImmutableMap<String, String>)locations.build());
    }
    
    @Nullable
    private static WoodTexture getKindTexture(final WoodBlockKind blockKind) {
        final String kindName = blockKind.getName();
        return WoodTextureManager.WOOD_TEXTURES.get(kindName);
    }
    
    @Nullable
    private static WoodTexture getTexture(final IWoodType woodType) {
        String woodName = woodType.func_176610_l();
        woodName = woodName.toLowerCase(Locale.ENGLISH);
        return WoodTextureManager.WOOD_TEXTURES.get(woodName);
    }
    
    public static ImmutableMap<String, String> getTextures(final IWoodType woodType, final WoodBlockKind blockKind) {
        final String kindName = blockKind.toString();
        final WoodTexture kindTexture = getKindTexture(blockKind);
        final WoodTexture tex = getTexture(woodType);
        final Map<String, String> locations = new HashMap<String, String>();
        if (kindTexture != null && kindTexture instanceof WoodTexture.SimpleTexture) {
            final WoodTexture.SimpleTexture texture = (WoodTexture.SimpleTexture)kindTexture;
            locations.putAll((Map<? extends String, ? extends String>)texture.getLocations(kindName));
        }
        if (tex != null) {
            locations.putAll((Map<? extends String, ? extends String>)tex.getLocations(kindName));
        }
        final ImmutableMap.Builder<String, String> texuresBuilder = (ImmutableMap.Builder<String, String>)new ImmutableMap.Builder();
        for (final Map.Entry<String, String> location : locations.entrySet()) {
            final String s;
            String texture2 = s = location.getValue();
            switch (s) {
                case "plank": {
                    texture2 = woodType.getPlankTexture();
                    break;
                }
                case "bark": {
                    texture2 = woodType.getBarkTexture();
                    break;
                }
                case "heart": {
                    texture2 = woodType.getHeartTexture();
                    break;
                }
                case "doorUp": {
                    texture2 = woodType.getDoorUpperTexture();
                    break;
                }
                case "doorLow": {
                    texture2 = woodType.getDoorLowerTexture();
                    break;
                }
                default: {
                    texuresBuilder.put((Object)location.getKey(), (Object)texture2.replace("%woodType", woodType.func_176610_l().toLowerCase(Locale.ENGLISH)));
                    continue;
                }
            }
            texuresBuilder.put((Object)location.getKey(), (Object)texture2);
        }
        return (ImmutableMap<String, String>)texuresBuilder.build();
    }
    
    static {
        WOOD_TEXTURES = new HashMap<String, WoodTexture>();
    }
}
