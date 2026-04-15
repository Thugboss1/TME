// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes;

import com.google.gson.GsonBuilder;
import appeng.recipes.handlers.GrinderHandler;
import appeng.recipes.handlers.SmeltingHandler;
import appeng.recipes.handlers.InscriberHandler;
import com.google.gson.JsonSyntaxException;
import java.io.BufferedReader;
import org.apache.commons.io.IOUtils;
import java.io.IOException;
import com.google.gson.JsonParseException;
import net.minecraftforge.fml.common.FMLLog;
import java.io.Reader;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonObject;
import java.nio.file.Files;
import org.apache.commons.io.FilenameUtils;
import java.nio.file.Path;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.fml.common.Loader;
import java.util.HashMap;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.google.gson.Gson;

public class AERecipeLoader
{
    private static final String AERECIPE_BASE = "/aerecipes";
    private static Gson GSON;
    private final Map<ResourceLocation, IAERecipeFactory> factories;
    private final ModContainer mod;
    private final JsonContext ctx;
    
    public AERecipeLoader() {
        this.factories = new HashMap<ResourceLocation, IAERecipeFactory>();
        this.mod = Loader.instance().getIndexedModList().get("appliedenergistics2");
        this.ctx = new JsonContext("appliedenergistics2");
        this.initFactories();
    }
    
    public boolean loadProcessingRecipes() {
        return CraftingHelper.findFiles(this.mod, "assets/appliedenergistics2/aerecipes", (Function)this::preprocess, (BiFunction)this::process, true, true);
    }
    
    private boolean preprocess(final Path root) {
        return true;
    }
    
    private boolean process(final Path root, final Path file) {
        final String relative = root.relativize(file).toString();
        if (!"json".equals(FilenameUtils.getExtension(file.toString())) || relative.startsWith("_")) {
            return true;
        }
        final String name = FilenameUtils.removeExtension(relative).replaceAll("\\\\", "/");
        final ResourceLocation key = new ResourceLocation(this.ctx.getModId(), name);
        BufferedReader reader = null;
        try {
            reader = Files.newBufferedReader(file);
            final JsonObject json = (JsonObject)JsonUtils.func_193839_a(AERecipeLoader.GSON, (Reader)reader, (Class)JsonObject.class);
            if (json.has("conditions") && !CraftingHelper.processConditions(JsonUtils.func_151214_t(json, "conditions"), this.ctx)) {
                return true;
            }
            this.register(json);
            return true;
        }
        catch (final JsonParseException e) {
            FMLLog.log.error("Parsing error loading recipe {}", (Object)key, (Object)e);
            return false;
        }
        catch (final IOException e2) {
            FMLLog.log.error("Couldn't read recipe {} from {}", (Object)key, (Object)file, (Object)e2);
            return false;
        }
        finally {
            IOUtils.closeQuietly((Reader)reader);
        }
        return true;
    }
    
    private void register(final JsonObject json) {
        if (json == null || json.isJsonNull()) {
            throw new JsonSyntaxException("Json cannot be null");
        }
        final String type = this.ctx.appendModId(JsonUtils.func_151200_h(json, "type"));
        if (type.isEmpty()) {
            throw new JsonSyntaxException("Recipe type can not be an empty string");
        }
        final IAERecipeFactory factory = this.factories.get(new ResourceLocation(type));
        if (factory == null) {
            throw new JsonSyntaxException("Unknown recipe type: " + type);
        }
        factory.register(json, this.ctx);
    }
    
    private void initFactories() {
        this.factories.put(new ResourceLocation("appliedenergistics2", "inscriber"), new InscriberHandler());
        this.factories.put(new ResourceLocation("appliedenergistics2", "smelt"), new SmeltingHandler());
        this.factories.put(new ResourceLocation("appliedenergistics2", "grinder"), new GrinderHandler());
    }
    
    static {
        AERecipeLoader.GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    }
}
