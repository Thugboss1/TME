// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.model;

import com.google.common.collect.Sets;
import net.minecraft.client.renderer.texture.TextureUtil;
import java.awt.image.BufferedImage;
import javax.annotation.Nullable;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.MetadataSerializer;
import java.io.IOException;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Set;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.IResourceManager;
import java.util.Iterator;
import com.google.common.collect.Table;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import java.util.Map;
import com.google.common.collect.Tables;
import java.util.HashMap;
import java.util.NoSuchElementException;
import io.github.phantamanta44.libnine.util.helper.ResourceUtils;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.ICustomModelLoader;

public class ParameterizedItemModelLoader implements ICustomModelLoader
{
    private final ResourceInjector resourceInjector;
    
    public ParameterizedItemModelLoader() {
        this.resourceInjector = new ResourceInjector();
        Minecraft.func_71410_x().field_110449_ao.add(this.resourceInjector);
    }
    
    public boolean accepts(final ResourceLocation resource) {
        return L9Models.isOfType(L9Models.getRealModelLocation(resource), "pi");
    }
    
    public IModel loadModel(final ResourceLocation resource) throws Exception {
        final JsonObject model = ResourceUtils.getAsJson(L9Models.getRealModelLocation(resource)).getAsJsonObject();
        final JsonObject archetype = model.getAsJsonObject("archetype");
        if (archetype == null) {
            throw new NoSuchElementException("No archetype for PI model: " + resource);
        }
        final JsonObject mutations = model.getAsJsonObject("mutations");
        Table<String, String, JsonElement> mutationTable = null;
        if (mutations != null) {
            mutationTable = (Table<String, String, JsonElement>)Tables.newCustomTable((Map)new HashMap(), HashMap::new);
            for (final Map.Entry<String, JsonElement> mKey : mutations.entrySet()) {
                for (final Map.Entry<String, JsonElement> mValue : mKey.getValue().getAsJsonObject().entrySet()) {
                    mutationTable.put((Object)mKey.getKey(), (Object)mValue.getKey(), (Object)mValue.getValue());
                }
            }
        }
        return (IModel)new ParameterizedItemModel(this.resourceInjector, archetype, mutationTable);
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        this.resourceInjector.flush();
    }
    
    static class ResourceInjector implements IResourcePack
    {
        private static final String RESOURCE_DOMAIN = "libnine_pi";
        private static final Set<String> RESOURCE_DOMAINS;
        private final Map<String, String> resources;
        private long resourceIndex;
        
        ResourceInjector() {
            this.resources = new HashMap<String, String>();
            this.resourceIndex = 0L;
        }
        
        public InputStream func_110590_a(final ResourceLocation location) throws IOException {
            final String resource = this.resources.get(location.func_110623_a());
            if (resource == null) {
                throw new FileNotFoundException("Unknown PI resource: " + location.func_110623_a());
            }
            return new ByteArrayInputStream(resource.getBytes(StandardCharsets.UTF_8));
        }
        
        public boolean func_110589_b(final ResourceLocation location) {
            return this.resources.containsKey(location.func_110623_a());
        }
        
        public Set<String> func_110587_b() {
            return ResourceInjector.RESOURCE_DOMAINS;
        }
        
        @Nullable
        public <T extends IMetadataSection> T func_135058_a(final MetadataSerializer metadataSerializer, final String metadataSectionName) {
            return null;
        }
        
        public BufferedImage func_110586_a() throws IOException {
            return TextureUtil.func_177053_a(this.func_110590_a(new ResourceLocation("textures/misc/unknown_pack.png")));
        }
        
        public String func_130077_b() {
            return "libnine magic pi pack";
        }
        
        ResourceLocation injectResource(final String resource) {
            this.resources.put("models/" + this.resourceIndex + ".json", resource);
            return new ResourceLocation("libnine_pi", Long.toString(this.resourceIndex++));
        }
        
        void flush() {
            this.resources.clear();
        }
        
        static {
            RESOURCE_DOMAINS = Sets.newHashSet((Object[])new String[] { "libnine_pi" });
        }
    }
}
