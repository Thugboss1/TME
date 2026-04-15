// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.model;

import com.google.gson.JsonObject;
import io.github.phantamanta44.libnine.util.helper.ResourceUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;

public class L9Models
{
    public static void registerModels() {
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)new ParameterizedItemModelLoader());
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)new SumItemModel.Loader());
    }
    
    public static boolean isOfType(final ResourceLocation resource, final String type) {
        try {
            final JsonObject model = ResourceUtils.getAsJson(resource).getAsJsonObject();
            return model.has("9s") && model.get("9s").getAsString().equals(type);
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static ResourceLocation getRealModelLocation(final ResourceLocation resource) {
        return new ResourceLocation(resource.func_110624_b(), (resource.func_110623_a().startsWith("models/") ? resource.func_110623_a() : ("models/" + resource.func_110623_a())) + ".json");
    }
}
