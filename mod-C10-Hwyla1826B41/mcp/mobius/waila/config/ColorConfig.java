// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.config;

import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonParseException;
import com.google.gson.JsonDeserializationContext;
import java.lang.reflect.Type;
import com.google.gson.JsonElement;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import java.util.ArrayList;
import java.io.Reader;
import java.io.FileReader;
import java.io.FileFilter;
import org.apache.commons.io.filefilter.FileFilterUtils;
import java.io.FileWriter;
import java.io.File;
import mcp.mobius.waila.Waila;
import net.minecraft.client.gui.GuiTextField;
import org.apache.commons.lang3.RandomStringUtils;
import java.awt.Color;
import java.util.List;

public class ColorConfig
{
    public static final List<ColorConfig> ACTIVE_CONFIGS;
    private static final ColorConfig DEFAULT_VANILLA;
    private static final ColorConfig DEFAULT_DARK;
    private final String name;
    private final Color background;
    private final Color gradientTop;
    private final Color gradientBottom;
    private final Color font;
    
    public ColorConfig(final String name, final Color background, final Color gradientTop, final Color gradientBottom, final Color font) {
        this.name = name;
        this.background = background;
        this.gradientTop = gradientTop;
        this.gradientBottom = gradientBottom;
        this.font = font;
    }
    
    public String getName() {
        return (this.name != null) ? this.name : RandomStringUtils.random(10);
    }
    
    public Color getBackground() {
        return this.background;
    }
    
    public Color getGradientTop() {
        return this.gradientTop;
    }
    
    public Color getGradientBottom() {
        return this.gradientBottom;
    }
    
    public Color getFont() {
        return this.font;
    }
    
    public void apply(final GuiTextField background, final GuiTextField gradientTop, final GuiTextField gradientBottom, final GuiTextField font) {
        background.func_146180_a(OverlayConfig.toHex(this.getBackground()));
        gradientTop.func_146180_a(OverlayConfig.toHex(this.getGradientTop()));
        gradientBottom.func_146180_a(OverlayConfig.toHex(this.getGradientBottom()));
        font.func_146180_a(OverlayConfig.toHex(this.getFont()));
    }
    
    public static void init() {
        try {
            if (!Waila.themeDir.exists() && Waila.themeDir.mkdirs()) {
                final String vanillaJson = OverlayConfig.GSON.toJson((Object)ColorConfig.DEFAULT_VANILLA);
                final FileWriter vanillaWriter = new FileWriter(new File(Waila.themeDir, "vanilla.json"));
                vanillaWriter.write(vanillaJson);
                vanillaWriter.close();
                final String darkJson = OverlayConfig.GSON.toJson((Object)ColorConfig.DEFAULT_DARK);
                final FileWriter darkWriter = new FileWriter(new File(Waila.themeDir, "dark.json"));
                darkWriter.write(darkJson);
                darkWriter.close();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        final File[] themeFiles = Waila.themeDir.listFiles((FileFilter)FileFilterUtils.suffixFileFilter(".json"));
        if (themeFiles != null) {
            try {
                for (final File file : themeFiles) {
                    final FileReader reader = new FileReader(file);
                    ColorConfig.ACTIVE_CONFIGS.add((ColorConfig)OverlayConfig.GSON.fromJson((Reader)reader, (Class)ColorConfig.class));
                    reader.close();
                }
            }
            catch (final Exception e2) {
                Waila.LOGGER.error("Error parsing theme files");
            }
        }
        ColorConfig.ACTIVE_CONFIGS.sort((config1, config2) -> config1.getName().equalsIgnoreCase("cfg.theme.vanilla") ? -1 : 0);
    }
    
    static {
        ACTIVE_CONFIGS = new ArrayList<ColorConfig>();
        DEFAULT_VANILLA = new ColorConfig("cfg.theme.vanilla", null, null, null, null);
        DEFAULT_DARK = new ColorConfig("cfg.theme.dark", Color.decode("#131313"), Color.decode("#383838"), Color.decode("#242424"), null);
    }
    
    public static class Serializer implements JsonSerializer<ColorConfig>, JsonDeserializer<ColorConfig>
    {
        public ColorConfig deserialize(final JsonElement json, final Type typeOfT, final JsonDeserializationContext context) throws JsonParseException {
            final String name = json.getAsJsonObject().get("name").getAsString();
            final String background = this.getOptionalString(json, "background", "#100010");
            final String gradientTop = this.getOptionalString(json, "gradientTop", "#5000FF");
            final String gradientBottom = this.getOptionalString(json, "gradientBottom", "#28007F");
            final String font = this.getOptionalString(json, "font", "#A0A0A0");
            return new ColorConfig(name, OverlayConfig.fromHex(background), OverlayConfig.fromHex(gradientTop), OverlayConfig.fromHex(gradientBottom), OverlayConfig.fromHex(font));
        }
        
        public JsonElement serialize(final ColorConfig src, final Type typeOfSrc, final JsonSerializationContext context) {
            final JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", (src.getName() != null) ? src.getName() : RandomStringUtils.random(10));
            jsonObject.addProperty("background", (src.getBackground() != null) ? OverlayConfig.toHex(src.getBackground()) : "#100010");
            jsonObject.addProperty("gradientTop", (src.getGradientTop() != null) ? OverlayConfig.toHex(src.getGradientTop()) : "#5000FF");
            jsonObject.addProperty("gradientBottom", (src.getGradientBottom() != null) ? OverlayConfig.toHex(src.getGradientBottom()) : "#28007F");
            jsonObject.addProperty("font", (src.getFont() != null) ? OverlayConfig.toHex(src.getFont()) : "#A0A0A0");
            return (JsonElement)jsonObject;
        }
        
        private String getOptionalString(final JsonElement jsonElement, final String memberName, final String default_) {
            if (jsonElement.getAsJsonObject().has(memberName)) {
                return jsonElement.getAsJsonObject().get(memberName).getAsString();
            }
            return default_;
        }
    }
}
