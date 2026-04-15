// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model.tabula;

import com.google.gson.JsonParseException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import com.google.gson.JsonElement;
import net.minecraft.client.resources.IResource;
import net.minecraftforge.common.model.TRSRTransformation;
import com.google.common.collect.ImmutableMap;
import net.ilexiconn.llibrary.client.model.tabula.baked.VanillaTabulaModel;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaCubeGroupContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaCubeContainer;
import java.io.Reader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.InputStream;
import net.ilexiconn.llibrary.client.model.tabula.container.TabulaModelContainer;
import net.ilexiconn.llibrary.LLibrary;
import java.util.Locale;
import java.util.HashSet;
import net.ilexiconn.llibrary.client.model.tabula.baked.deserializer.ItemCameraTransformsDeserializer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.lang.reflect.Type;
import net.ilexiconn.llibrary.client.model.tabula.baked.deserializer.ItemTransformVec3fDeserializer;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import com.google.gson.GsonBuilder;
import java.util.Set;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.block.model.ModelBlock;
import com.google.gson.JsonParser;
import com.google.gson.Gson;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.gson.JsonDeserializationContext;
import net.minecraftforge.client.model.ICustomModelLoader;

@SideOnly(Side.CLIENT)
public enum TabulaModelHandler implements ICustomModelLoader, JsonDeserializationContext
{
    INSTANCE;
    
    private Gson gson;
    private JsonParser parser;
    private ModelBlock.Deserializer modelBlockDeserializer;
    private IResourceManager manager;
    private final Set<String> enabledDomains;
    
    private TabulaModelHandler() {
        this.gson = new GsonBuilder().registerTypeAdapter((Type)ItemTransformVec3f.class, (Object)new ItemTransformVec3fDeserializer()).registerTypeAdapter((Type)ItemCameraTransforms.class, (Object)new ItemCameraTransformsDeserializer()).create();
        this.parser = new JsonParser();
        this.modelBlockDeserializer = new ModelBlock.Deserializer();
        this.enabledDomains = new HashSet<String>();
    }
    
    public void addDomain(final String domain) {
        this.enabledDomains.add(domain.toLowerCase(Locale.ROOT));
        LLibrary.LOGGER.info("TabulaModelHandler: Domain {} has been added.", (Object)domain.toLowerCase(Locale.ROOT));
    }
    
    public TabulaModelContainer loadTabulaModel(String path) throws IOException {
        if (!path.startsWith("/")) {
            path = "/" + path;
        }
        if (!path.endsWith(".tbl")) {
            path += ".tbl";
        }
        final InputStream stream = TabulaModelHandler.class.getResourceAsStream(path);
        return TabulaModelHandler.INSTANCE.loadTabulaModel(this.getModelJsonStream(path, stream));
    }
    
    public TabulaModelContainer loadTabulaModel(final InputStream stream) {
        return (TabulaModelContainer)this.gson.fromJson((Reader)new InputStreamReader(stream), (Class)TabulaModelContainer.class);
    }
    
    public TabulaCubeContainer getCubeByName(final String name, final TabulaModelContainer model) {
        final List<TabulaCubeContainer> allCubes = this.getAllCubes(model);
        for (final TabulaCubeContainer cube : allCubes) {
            if (cube.getName().equals(name)) {
                return cube;
            }
        }
        return null;
    }
    
    public TabulaCubeContainer getCubeByIdentifier(final String identifier, final TabulaModelContainer model) {
        final List<TabulaCubeContainer> allCubes = this.getAllCubes(model);
        for (final TabulaCubeContainer cube : allCubes) {
            if (cube.getIdentifier().equals(identifier)) {
                return cube;
            }
        }
        return null;
    }
    
    public List<TabulaCubeContainer> getAllCubes(final TabulaModelContainer model) {
        final List<TabulaCubeContainer> cubes = new ArrayList<TabulaCubeContainer>();
        for (final TabulaCubeGroupContainer cubeGroup : model.getCubeGroups()) {
            cubes.addAll(this.traverse(cubeGroup));
        }
        for (final TabulaCubeContainer cube : model.getCubes()) {
            cubes.addAll(this.traverse(cube));
        }
        return cubes;
    }
    
    private List<TabulaCubeContainer> traverse(final TabulaCubeGroupContainer group) {
        final List<TabulaCubeContainer> retCubes = new ArrayList<TabulaCubeContainer>();
        for (final TabulaCubeContainer child : group.getCubes()) {
            retCubes.addAll(this.traverse(child));
        }
        for (final TabulaCubeGroupContainer child2 : group.getCubeGroups()) {
            retCubes.addAll(this.traverse(child2));
        }
        return retCubes;
    }
    
    private List<TabulaCubeContainer> traverse(final TabulaCubeContainer cube) {
        final List<TabulaCubeContainer> retCubes = new ArrayList<TabulaCubeContainer>();
        retCubes.add(cube);
        for (final TabulaCubeContainer child : cube.getChildren()) {
            retCubes.addAll(this.traverse(child));
        }
        return retCubes;
    }
    
    public void func_110549_a(final IResourceManager manager) {
        this.manager = manager;
    }
    
    public boolean accepts(final ResourceLocation modelLocation) {
        return this.enabledDomains.contains(modelLocation.func_110624_b()) && modelLocation.func_110623_a().endsWith(".tbl");
    }
    
    public IModel loadModel(final ResourceLocation modelLocation) throws IOException {
        String modelPath = modelLocation.func_110623_a();
        modelPath = modelPath.substring(0, modelPath.lastIndexOf(46)) + ".json";
        final IResource resource = this.manager.func_110536_a(new ResourceLocation(modelLocation.func_110624_b(), modelPath));
        final InputStreamReader jsonStream = new InputStreamReader(resource.func_110527_b());
        final JsonElement json = this.parser.parse((Reader)jsonStream);
        jsonStream.close();
        final ModelBlock modelBlock = this.modelBlockDeserializer.deserialize(json, (Type)ModelBlock.class, (JsonDeserializationContext)this);
        final String tblLocationStr = json.getAsJsonObject().get("tabula").getAsString() + ".tbl";
        final ResourceLocation tblLocation = new ResourceLocation(tblLocationStr);
        final IResource tblResource = this.manager.func_110536_a(tblLocation);
        final InputStream modelStream = this.getModelJsonStream(tblLocation.toString(), tblResource.func_110527_b());
        final TabulaModelContainer modelJson = TabulaModelHandler.INSTANCE.loadTabulaModel(modelStream);
        modelStream.close();
        final ImmutableList.Builder<ResourceLocation> builder = (ImmutableList.Builder<ResourceLocation>)ImmutableList.builder();
        int layer = 0;
        String texture;
        while ((texture = modelBlock.field_178318_c.get("layer" + layer++)) != null) {
            builder.add((Object)new ResourceLocation(texture));
        }
        final String particle = modelBlock.field_178318_c.get("particle");
        return (IModel)new VanillaTabulaModel(modelJson, (particle != null) ? new ResourceLocation(particle) : null, (ImmutableList<ResourceLocation>)builder.build(), (ImmutableMap<ItemCameraTransforms.TransformType, TRSRTransformation>)PerspectiveMapWrapper.getTransforms(modelBlock.func_181682_g()));
    }
    
    private InputStream getModelJsonStream(final String name, final InputStream file) throws IOException {
        final ZipInputStream zip = new ZipInputStream(file);
        ZipEntry entry;
        while ((entry = zip.getNextEntry()) != null) {
            if (entry.getName().equals("model.json")) {
                return zip;
            }
        }
        throw new RuntimeException("No model.json present in " + name);
    }
    
    public <T> T deserialize(final JsonElement json, final Type type) throws JsonParseException {
        return (T)this.gson.fromJson(json, type);
    }
}
