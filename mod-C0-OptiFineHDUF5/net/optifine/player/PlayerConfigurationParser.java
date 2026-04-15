// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;
import net.optifine.http.HttpPipeline;
import net.optifine.http.HttpUtils;
import java.awt.image.BufferedImage;
import net.optifine.util.Json;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonElement;

public class PlayerConfigurationParser
{
    private String player;
    public static final String CONFIG_ITEMS = "items";
    public static final String ITEM_TYPE = "type";
    public static final String ITEM_ACTIVE = "active";
    
    public PlayerConfigurationParser(final String player) {
        this.player = null;
        this.player = player;
    }
    
    public PlayerConfiguration parsePlayerConfiguration(final JsonElement je) {
        if (je == null) {
            throw new JsonParseException("JSON object is null, player: " + this.player);
        }
        final JsonObject jo = (JsonObject)je;
        final PlayerConfiguration pc = new PlayerConfiguration();
        final JsonArray items = (JsonArray)jo.get("items");
        if (items != null) {
            for (int i = 0; i < items.size(); ++i) {
                final JsonObject item = (JsonObject)items.get(i);
                final boolean active = Json.getBoolean(item, "active", true);
                if (active) {
                    final String type = Json.getString(item, "type");
                    if (type == null) {
                        Config.warn("Item type is null, player: " + this.player);
                    }
                    else {
                        String modelPath = Json.getString(item, "model");
                        if (modelPath == null) {
                            modelPath = "items/" + type + "/model.cfg";
                        }
                        final PlayerItemModel model = this.downloadModel(modelPath);
                        if (model != null) {
                            if (!model.isUsePlayerTexture()) {
                                String texturePath = Json.getString(item, "texture");
                                if (texturePath == null) {
                                    texturePath = "items/" + type + "/users/" + this.player + ".png";
                                }
                                final BufferedImage image = this.downloadTextureImage(texturePath);
                                if (image == null) {
                                    continue;
                                }
                                model.setTextureImage(image);
                                final nf loc = new nf("optifine.net", texturePath);
                                model.setTextureLocation(loc);
                            }
                            pc.addPlayerItemModel(model);
                        }
                    }
                }
            }
        }
        return pc;
    }
    
    private BufferedImage downloadTextureImage(final String texturePath) {
        final String textureUrl = HttpUtils.getPlayerItemsUrl() + "/" + texturePath;
        try {
            final byte[] body = HttpPipeline.get(textureUrl, bib.z().M());
            final BufferedImage image = ImageIO.read(new ByteArrayInputStream(body));
            return image;
        }
        catch (final IOException e) {
            Config.warn("Error loading item texture " + texturePath + ": " + e.getClass().getName() + ": " + e.getMessage());
            return null;
        }
    }
    
    private PlayerItemModel downloadModel(final String modelPath) {
        final String modelUrl = HttpUtils.getPlayerItemsUrl() + "/" + modelPath;
        try {
            final byte[] bytes = HttpPipeline.get(modelUrl, bib.z().M());
            final String jsonStr = new String(bytes, "ASCII");
            final JsonParser jp = new JsonParser();
            final JsonObject jo = (JsonObject)jp.parse(jsonStr);
            final PlayerItemModel pim = PlayerItemParser.parseItemModel(jo);
            return pim;
        }
        catch (final Exception e) {
            Config.warn("Error loading item model " + modelPath + ": " + e.getClass().getName() + ": " + e.getMessage());
            return null;
        }
    }
}
