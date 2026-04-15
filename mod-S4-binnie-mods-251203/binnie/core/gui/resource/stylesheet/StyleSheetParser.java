// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.resource.stylesheet;

import com.google.gson.JsonParseException;
import binnie.core.gui.geometry.Area;
import binnie.core.gui.geometry.Border;
import binnie.core.resource.IBinnieTexture;
import java.util.Iterator;
import com.google.gson.JsonArray;
import binnie.core.util.Log;
import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.Collections;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.gui.resource.textures.Texture;
import java.util.Map;
import com.google.gson.JsonObject;
import net.minecraft.client.resources.IResource;
import java.io.IOException;
import org.apache.commons.io.IOUtils;
import com.google.gson.JsonParser;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import com.google.common.base.Charsets;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;

public class StyleSheetParser
{
    public static final String SHEETS_KEY = "texture-sheets";
    public static final String NAME_KEY = "name";
    public static final String MODID_KEY = "modid";
    public static final String PATH_KEY = "path";
    public static final String SHEET_KEY = "sheet";
    public static final String UV_KEY = "uv";
    public static final String BORDER_KEY = "border";
    public static final String PADDING_KEY = "padding";
    public static final String TEXTURES_KEY = "textures";
    
    @SideOnly(Side.CLIENT)
    public static StyleSheet parseSheet(final IResourceManager manager, final ResourceLocation location) {
        try {
            final IResource res = manager.func_110536_a(location);
            final BufferedReader bufferedreader = new BufferedReader(new InputStreamReader(res.func_110527_b(), Charsets.UTF_8));
            final JsonParser jsonParser = new JsonParser();
            final JsonObject jsonObject = jsonParser.parse((Reader)bufferedreader).getAsJsonObject();
            final Map<String, ParsedTextureSheet> textureSheets = parseTextureSheets(jsonObject);
            final Map<String, Texture> textures = parseTextures(jsonObject, textureSheets);
            IOUtils.closeQuietly((Reader)bufferedreader);
            return new StyleSheet(textures);
        }
        catch (final IOException e) {
            throw new RuntimeException("Failed to load default stylesheet for Binnie's Mods.", e);
        }
    }
    
    private static Map<String, ParsedTextureSheet> parseTextureSheets(final JsonObject jsonObject) {
        final JsonArray textureSheetsArray = JsonUtils.func_151214_t(jsonObject, "texture-sheets");
        if (textureSheetsArray == null) {
            return Collections.emptyMap();
        }
        final Map<String, ParsedTextureSheet> textureSheets = new HashMap<String, ParsedTextureSheet>();
        for (final JsonElement element : textureSheetsArray) {
            if (!element.isJsonObject()) {
                continue;
            }
            try {
                final JsonObject sheetJson = (JsonObject)element;
                final String name = JsonUtils.func_151200_h(sheetJson, "name");
                final String modid = JsonUtils.func_151200_h(sheetJson, "modid");
                final String path = JsonUtils.func_151200_h(sheetJson, "path");
                final ParsedTextureSheet textureSheet = new ParsedTextureSheet(modid, path);
                textureSheets.put(name, textureSheet);
            }
            catch (final Exception e) {
                Log.warning("Failed to load stylesheet for Binnie's Mods.", e);
            }
        }
        return textureSheets;
    }
    
    private static Map<String, Texture> parseTextures(final JsonObject jsonObject, final Map<String, ParsedTextureSheet> textureSheets) {
        final JsonArray texturesJson = JsonUtils.func_151214_t(jsonObject, "textures");
        if (texturesJson == null) {
            return Collections.emptyMap();
        }
        final Map<String, Texture> textures = new HashMap<String, Texture>();
        for (final JsonElement element : texturesJson) {
            if (!element.isJsonObject()) {
                continue;
            }
            try {
                final JsonObject sheetJson = element.getAsJsonObject();
                final String name = JsonUtils.func_151200_h(sheetJson, "name");
                final String sheet = JsonUtils.func_151200_h(sheetJson, "sheet");
                final JsonArray uvArray = JsonUtils.func_151214_t(sheetJson, "uv");
                final IBinnieTexture textureSheet = textureSheets.get(sheet);
                final Area uv = parseArea(uvArray);
                Border border = Border.ZERO;
                Border padding = Border.ZERO;
                if (sheetJson.has("border")) {
                    final JsonArray array = JsonUtils.func_151214_t(sheetJson, "border");
                    border = parseBorder(array);
                }
                if (sheetJson.has("padding")) {
                    final JsonArray array = JsonUtils.func_151214_t(sheetJson, "padding");
                    padding = parseBorder(array);
                }
                final Texture texture = new Texture(uv, padding, border, textureSheet);
                textures.put(name, texture);
            }
            catch (final Exception e) {
                Log.warning("Failed to load stylesheet for Binnie's Mods.", e);
            }
        }
        return textures;
    }
    
    private static Area parseArea(final JsonArray uvArray) {
        final int[] ints = new int[uvArray.size()];
        if (ints.length < 1 || ints.length > 4) {
            throw new JsonParseException("Parameter must have between one and four numbers");
        }
        for (int i = 0; i < uvArray.size(); ++i) {
            final JsonElement object = uvArray.get(i);
            ints[i] = JsonUtils.func_151215_f(object, "uv" + i);
        }
        if (ints.length == 1) {
            return new Area(ints[0]);
        }
        if (ints.length == 2) {
            return new Area(ints[0], ints[1]);
        }
        if (ints.length == 3) {
            return new Area(ints[0], ints[1], ints[2]);
        }
        return new Area(ints[0], ints[1], ints[2], ints[3]);
    }
    
    private static Border parseBorder(final JsonArray array) {
        final int[] ints = new int[array.size()];
        if (ints.length < 1 || ints.length > 4) {
            throw new JsonParseException("Parameter must have between one and four numbers");
        }
        for (int i = 0; i < array.size(); ++i) {
            final JsonElement object = array.get(i);
            ints[i] = JsonUtils.func_151215_f(object, "uv" + i);
        }
        if (ints.length == 1) {
            return new Border(ints[0]);
        }
        if (ints.length == 2) {
            return new Border(ints[0], ints[1]);
        }
        if (ints.length == 3) {
            return new Border(ints[0], ints[1], ints[2]);
        }
        return new Border(ints[0], ints[1], ints[2], ints[3]);
    }
}
