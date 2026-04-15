// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.loader.blockstate;

import net.minecraft.client.renderer.block.model.WeightedBakedModel;
import net.minecraftforge.client.model.Attributes;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.VertexFormat;
import com.google.common.collect.ImmutableSet;
import net.minecraftforge.client.model.MultiModelState;
import net.minecraftforge.common.model.TRSRTransformation;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ModelBakery;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.client.model.ICustomModelLoader;
import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import com.google.common.collect.Lists;
import java.util.Set;
import net.minecraft.client.renderer.block.model.multipart.Multipart;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraft.client.renderer.block.model.Variant;
import net.minecraft.client.renderer.block.model.VariantList;
import codechicken.lib.util.ArrayUtils;
import java.util.Collection;
import java.util.Arrays;
import com.google.gson.JsonElement;
import java.util.HashSet;
import net.minecraft.util.JsonUtils;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.FileNotFoundException;
import net.minecraft.client.resources.IResource;
import java.util.ArrayList;
import codechicken.lib.reflect.ReflectionManager;
import codechicken.lib.reflect.ObfMapping;
import com.google.common.base.Joiner;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.google.common.collect.HashMultimap;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.function.Function;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.event.ModelBakeEvent;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.common.ProgressManager;
import java.util.Comparator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Spliterator;
import java.util.stream.StreamSupport;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.block.statemap.BlockStateMapper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import codechicken.lib.util.TransformUtils;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.io.BufferedReader;
import java.nio.file.FileSystem;
import org.apache.commons.io.IOUtils;
import java.io.Closeable;
import java.io.IOException;
import codechicken.lib.internal.CCLLog;
import org.apache.logging.log4j.Level;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.FileSystems;
import net.minecraftforge.fml.common.ModContainer;
import java.util.function.Consumer;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.common.MinecraftForge;
import java.util.LinkedHashMap;
import java.util.HashMap;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.google.gson.Gson;

public class CCBlockStateLoader
{
    public static final Gson VARIANT_GSON;
    public static CCBlockStateLoader INSTANCE;
    public Map<ResourceLocation, ModelBlockDefinition> blockDefinitions;
    public Map<ModelResourceLocation, IModel> toBake;
    public VariantLoader VARIANT_LOADER;
    private Map<ResourceLocation, Exception> exceptions;
    private ModelLoader modelLoader;
    
    public CCBlockStateLoader() {
        this.blockDefinitions = new HashMap<ResourceLocation, ModelBlockDefinition>();
        this.toBake = new LinkedHashMap<ModelResourceLocation, IModel>();
        this.VARIANT_LOADER = new VariantLoader();
    }
    
    public static void initialize() {
        MinecraftForge.EVENT_BUS.register((Object)CCBlockStateLoader.INSTANCE);
        Loader.instance().getActiveModList().forEach(CCBlockStateLoader::loadFactories);
    }
    
    private static void loadFactories(final ModContainer mod) {
        FileSystem fs = null;
        BufferedReader reader = null;
        try {
            Path filePath = null;
            final String toResolve = "/assets/" + mod.getModId() + "/cc_blockstates/_factories.json";
            if (mod.getSource().isFile()) {
                fs = FileSystems.newFileSystem(mod.getSource().toPath(), null);
                filePath = fs.getPath(toResolve, new String[0]);
            }
            else if (mod.getSource().isDirectory()) {
                filePath = mod.getSource().toPath().resolve(toResolve);
            }
            if (filePath != null && Files.exists(filePath, new LinkOption[0])) {
                reader = Files.newBufferedReader(filePath);
                try {
                    final JsonParser parser = new JsonParser();
                    final JsonReader jsonReader = new JsonReader((Reader)reader);
                    jsonReader.setLenient(true);
                    jsonReader.setLenient(true);
                    final JsonObject object = parser.parse(jsonReader).getAsJsonObject();
                    parseFactory(mod, object);
                }
                catch (final Exception e) {
                    throw new RuntimeException("Failed to read Factories Json!", e);
                }
            }
        }
        catch (final IOException e2) {
            CCLLog.log(Level.ERROR, e2, "Failed to load Factories Json for mod %s!", mod.getModId());
        }
        finally {
            IOUtils.closeQuietly(new Closeable[] { fs, reader });
        }
    }
    
    private static void parseFactory(final ModContainer mod, final JsonObject object) {
        if (object.has("transforms")) {
            TransformUtils.loadTransformFactory(mod, object.getAsJsonObject("transforms"));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onTextureStitchPre(final TextureStitchEvent.Pre event) {
        if (!event.getMap().getBasePath().equals("textures")) {
            CCLLog.log(Level.WARN, (Object)"Someone is calling the TextureStitchEvent.Pre for a texture map that is NOT vanillas.");
            CCLLog.log(Level.WARN, (Object)"This is a bug. There is no sense of different atlas's in vanilla so this event is NOT generic and specific to the vanilla atlas.");
            CCLLog.log(Level.WARN, (Object)"Im catching this so things don't explode. Fix your shit!");
            CCLLog.big(Level.WARN, 100, "", new Object[0]);
            return;
        }
        this.grabLoader();
        this.loadBakery(this.modelLoader.field_177610_k.func_178120_a(), this.modelLoader.field_177598_f);
        this.toBake.values().forEach(model -> model.getTextures().forEach(event.getMap()::func_174942_a));
    }
    
    public void loadBakery(final BlockStateMapper mapper, final IResourceManager manager) {
        this.blockDefinitions.clear();
        this.toBake.clear();
        Block block = null;
        final List<Block> blocks = StreamSupport.stream((Spliterator<Object>)ForgeRegistries.BLOCKS.spliterator(), false).filter(block -> block.getRegistryName() != null).collect((Collector<? super Object, ?, List<Block>>)Collectors.toList());
        blocks.sort(Comparator.comparing(b -> b.getRegistryName().toString()));
        ProgressManager.ProgressBar bar = ProgressManager.push("CCL ModelLoading: Blocks", blocks.size());
        final Iterator<Block> iterator = blocks.iterator();
        while (iterator.hasNext()) {
            block = iterator.next();
            bar.step(block.getRegistryName().toString());
            for (final ResourceLocation location : mapper.func_188182_a(block)) {
                if (canLoad(manager, location)) {
                    final ModelBlockDefinition definition = this.getMBD(location);
                    if (definition == null) {
                        continue;
                    }
                    if (definition.func_188002_b()) {
                        throw new RuntimeException("BlockState file parsed by CCL appears to have Multipart data.. " + location.toString());
                    }
                    final Map<IBlockState, ModelResourceLocation> map = mapper.func_188181_b(block);
                    for (final Map.Entry<IBlockState, ModelResourceLocation> entry : map.entrySet()) {
                        final ModelResourceLocation modelLocation = entry.getValue();
                        if (location.equals((Object)modelLocation)) {
                            final WrappedMRL wrapped = WrappedMRL.from(modelLocation);
                            IModel model;
                            try {
                                model = this.VARIANT_LOADER.loadModel(wrapped);
                            }
                            catch (final Exception e) {
                                model = ModelLoaderRegistry.getMissingModel();
                                this.storeException((ResourceLocation)modelLocation, e);
                            }
                            this.toBake.put(modelLocation, model);
                        }
                    }
                }
            }
        }
        ProgressManager.pop(bar);
        final List<Item> items = StreamSupport.stream((Spliterator<Object>)ForgeRegistries.ITEMS.spliterator(), false).filter(block -> block.getRegistryName() != null).collect((Collector<? super Object, ?, List<Item>>)Collectors.toList());
        Item item = null;
        items.sort(Comparator.comparing(item -> item.getRegistryName().toString()));
        bar = ProgressManager.push("CCL ModelLoading: Items", items.size());
        final Iterator<Item> iterator4 = items.iterator();
        while (iterator4.hasNext()) {
            item = iterator4.next();
            bar.step(item.getRegistryName().toString());
            for (final String s : this.modelLoader.func_177596_a(item)) {
                final ModelResourceLocation invLoc = ModelLoader.getInventoryVariant(s);
                if (canLoad(manager, (ResourceLocation)invLoc)) {
                    final WrappedMRL wrapped2 = WrappedMRL.from(invLoc);
                    IModel model2;
                    try {
                        model2 = this.VARIANT_LOADER.loadModel(wrapped2);
                    }
                    catch (final Exception e2) {
                        model2 = ModelLoaderRegistry.getMissingModel();
                        this.storeException(wrapped2, e2);
                    }
                    this.toBake.put(wrapped2.to(), model2);
                }
            }
        }
        ProgressManager.pop(bar);
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onModelBake(final ModelBakeEvent event) {
        final IModel missingIModel = ModelLoaderRegistry.getMissingModel();
        final IBakedModel missingModel = missingIModel.bake(missingIModel.getDefaultState(), DefaultVertexFormats.field_176599_b, (Function)TextureUtils.bakedTextureGetter);
        final Map<IModel, IBakedModel> bakedModels = new HashMap<IModel, IBakedModel>();
        final HashMultimap<IModel, ModelResourceLocation> models = (HashMultimap<IModel, ModelResourceLocation>)HashMultimap.create();
        Multimaps.invertFrom((Multimap)Multimaps.forMap((Map)this.toBake), (Multimap)models);
        final ProgressManager.ProgressBar bar = ProgressManager.push("CCL ModelLoading: Baking", models.keySet().size());
        for (final IModel model : models.keySet()) {
            bar.step(String.format("[%s]", Joiner.on(", ").join((Iterable)models.get((Object)model))));
            if (model == missingIModel) {
                bakedModels.put(model, missingModel);
            }
            else {
                bakedModels.put(model, model.bake(model.getDefaultState(), DefaultVertexFormats.field_176599_b, (Function)TextureUtils.bakedTextureGetter));
            }
        }
        ProgressManager.pop(bar);
        for (final Map.Entry<ModelResourceLocation, IModel> entry : this.toBake.entrySet()) {
            event.getModelRegistry().func_82595_a((Object)entry.getKey(), (Object)bakedModels.get(entry.getValue()));
        }
        this.modelLoader = null;
        this.exceptions = null;
        this.toBake.clear();
    }
    
    private void storeException(final ResourceLocation location, final Exception exception) {
        this.exceptions.put(location, exception);
    }
    
    private void grabLoader() {
        ObfMapping mapping = new ObfMapping("net/minecraftforge/client/model/ModelLoader$VanillaLoader", "INSTANCE");
        final Object object = ReflectionManager.getField(mapping, null, Object.class);
        mapping = new ObfMapping("net/minecraftforge/client/model/ModelLoader$VanillaLoader", "getLoader", "()Lnet/minecraftforge/client/model/ModelLoader;");
        this.modelLoader = ReflectionManager.callMethod(mapping, ModelLoader.class, object, new Object[0]);
        mapping = new ObfMapping("net/minecraftforge/client/model/ModelLoader", "loadingExceptions");
        this.exceptions = ReflectionManager.getField(mapping, this.modelLoader, Map.class);
    }
    
    private static ResourceLocation getBlockStateLocation(final ResourceLocation location) {
        return new ResourceLocation(location.func_110624_b(), "cc_blockstates/" + location.func_110623_a() + ".json");
    }
    
    private static boolean canLoad(final IResourceManager resourceManager, final ResourceLocation location) {
        final ResourceLocation fileLocation = getBlockStateLocation(location);
        if (!fileLocation.toString().endsWith("_factories.json")) {
            try {
                resourceManager.func_135056_b(fileLocation);
            }
            catch (final Exception e) {
                return false;
            }
        }
        return true;
    }
    
    public ModelBlockDefinition getMBD(final ResourceLocation location) {
        return this.blockDefinitions.computeIfAbsent(getBlockStateLocation(location), this::loadMBD);
    }
    
    public ModelBlockDefinition loadMBD(final ResourceLocation file) {
        final List<ModelBlockDefinition> list = new ArrayList<ModelBlockDefinition>();
        try {
            for (final IResource resource : this.modelLoader.field_177598_f.func_135056_b(file)) {
                list.add(load(resource.func_110527_b()));
            }
        }
        catch (final FileNotFoundException ex) {}
        catch (final IOException e) {
            throw new RuntimeException("Encountered an exception when loading model definition of model " + file, e);
        }
        if (list.isEmpty()) {
            return null;
        }
        return new ModelBlockDefinition((List)list);
    }
    
    public static ModelBlockDefinition load(final InputStream stream) {
        try {
            final JsonParser parser = new JsonParser();
            final JsonReader reader = new JsonReader((Reader)new InputStreamReader(stream));
            reader.setLenient(true);
            final JsonObject object = parser.parse(reader).getAsJsonObject();
            if (JsonUtils.func_151204_g(object, "ccl_marker")) {
                final int marker = JsonUtils.func_151203_m(object, "ccl_marker");
                if (marker == 1) {
                    final Set<String> variantSets = new HashSet<String>();
                    final Set<String> missingVariants = new HashSet<String>();
                    final Map<String, Map<String, CCVariant>> variants = new LinkedHashMap<String, Map<String, CCVariant>>();
                    final Map<String, Map<String, Map<String, CCVariant>>> subModels = new LinkedHashMap<String, Map<String, Map<String, CCVariant>>>();
                    final Map<String, CCVariant> compiledVariants = new LinkedHashMap<String, CCVariant>();
                    final Map<String, Map<String, CCVariant>> compiledSubModelVariants = new LinkedHashMap<String, Map<String, CCVariant>>();
                    final Set<String> possibleCombos = new HashSet<String>();
                    for (final JsonElement element : object.getAsJsonArray("variant_sets")) {
                        variantSets.add(element.getAsString());
                    }
                    if (object.has("missing_variants")) {
                        for (final JsonElement element : object.getAsJsonArray("missing_variants")) {
                            missingVariants.add(element.getAsString());
                        }
                    }
                    String textureDomain = "";
                    if (object.has("texture_domain")) {
                        textureDomain = object.get("texture_domain").getAsString();
                    }
                    CCVariant defaultVariant = null;
                    if (object.has("defaults")) {
                        defaultVariant = (CCVariant)CCBlockStateLoader.VARIANT_GSON.fromJson(object.get("defaults"), (Class)CCVariant.class);
                    }
                    for (final String variant : missingVariants) {
                        final String[] split = variant.split("=");
                        final Map<String, CCVariant> valueMap = variants.computeIfAbsent(split[0], s -> new LinkedHashMap());
                        valueMap.put(split[1], new CCVariant());
                    }
                    parseVariants(variants, object.getAsJsonObject("variants"));
                    subModels.putAll(parseSubModels(object.getAsJsonObject("sub_model")));
                    for (final String variantSet : variantSets) {
                        final Map<String, List<String>> variantValueMap = generateVariantValueMap(Arrays.asList(variantSet.split(",")), variants, subModels);
                        possibleCombos.addAll(generatePossibleCombos(variantValueMap));
                    }
                    for (final String var : possibleCombos) {
                        final Map<String, String> kvArray = ArrayUtils.convertKeyValueArrayToMap(var.split(","));
                        CCVariant finalVariant = new CCVariant();
                        if (defaultVariant != null) {
                            finalVariant = defaultVariant.copy();
                        }
                        compiledVariants.put(var, compileVariant(finalVariant.copy(), kvArray, variants));
                    }
                    for (final Map.Entry<String, Map<String, Map<String, CCVariant>>> subModelVariantEntry : subModels.entrySet()) {
                        final Map<String, CCVariant> compiledVariants2 = new LinkedHashMap<String, CCVariant>();
                        for (final String var2 : possibleCombos) {
                            final Map<String, String> kvArray2 = ArrayUtils.convertKeyValueArrayToMap(var2.split(","));
                            CCVariant finalVariant2 = new CCVariant();
                            if (defaultVariant != null) {
                                finalVariant2 = defaultVariant.copy();
                            }
                            compiledVariants2.put(var2, compileVariant(finalVariant2.copy(), kvArray2, subModelVariantEntry.getValue()));
                        }
                        compiledSubModelVariants.put(subModelVariantEntry.getKey(), compiledVariants2);
                    }
                    final Map<String, VariantList> variantList = new HashMap<String, VariantList>();
                    for (final Map.Entry<String, CCVariant> entry : compiledVariants.entrySet()) {
                        final Map<String, CCVariant> subModelVariants = getSubModelsForKey(entry.getKey(), compiledSubModelVariants);
                        final List<Variant> vars = new ArrayList<Variant>();
                        final CCVariant variant2 = entry.getValue();
                        final boolean hasSubModels = subModelVariants.size() != 0;
                        final boolean uvLock = variant2.uvLock.orElse(false);
                        final boolean smooth = variant2.smooth.orElse(true);
                        final boolean gui3d = variant2.gui3d.orElse(true);
                        final int weight = variant2.weight.orElse(1);
                        if (variant2.hasModel() && !hasSubModels && !variant2.hasTextures() && !variant2.hasCustomData() && variant2.state.get() instanceof ModelRotation) {
                            vars.add(new Variant(variant2.model, (ModelRotation)variant2.state.get(), uvLock, weight));
                        }
                        else if (!hasSubModels) {
                            vars.add(new CCFinalVariant(variant2.model, variant2.state, uvLock, smooth, gui3d, weight, variant2.textures, textureDomain, variant2.customData));
                        }
                        else {
                            vars.add(new CCFinalMultiVariant(variant2, textureDomain, subModelVariants));
                        }
                        variantList.put(entry.getKey(), new VariantList((List)vars));
                    }
                    return new ModelBlockDefinition((Map)variantList, (Multipart)null);
                }
            }
        }
        catch (final RuntimeException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new RuntimeException(e2);
        }
        return null;
    }
    
    public static Map<String, Map<String, CCVariant>> parseVariants(final Map<String, Map<String, CCVariant>> variants, final JsonObject variantElement) {
        for (final Map.Entry<String, JsonElement> variantsEntry : variantElement.entrySet()) {
            final String variantName = variantsEntry.getKey();
            final Map<String, CCVariant> variantValues = variants.computeIfAbsent(variantName, k -> new LinkedHashMap());
            for (final Map.Entry<String, JsonElement> variantEntry : variantsEntry.getValue().getAsJsonObject().entrySet()) {
                final String variantValue = variantEntry.getKey();
                final CCVariant variant = (CCVariant)CCBlockStateLoader.VARIANT_GSON.fromJson((JsonElement)variantEntry.getValue(), (Class)CCVariant.class);
                variantValues.put(variantValue, variant);
            }
        }
        return variants;
    }
    
    public static Map<String, Map<String, Map<String, CCVariant>>> parseSubModels(final JsonObject object) {
        final Map<String, Map<String, Map<String, CCVariant>>> subModels = new LinkedHashMap<String, Map<String, Map<String, CCVariant>>>();
        if (object != null) {
            for (final Map.Entry<String, JsonElement> subModelEntry : object.entrySet()) {
                final JsonObject variantObject = subModelEntry.getValue().getAsJsonObject();
                final Map<String, Map<String, CCVariant>> variants = subModels.computeIfAbsent(subModelEntry.getKey(), s -> new LinkedHashMap());
                subModels.put(subModelEntry.getKey(), parseVariants(variants, variantObject.getAsJsonObject("variants")));
            }
        }
        return subModels;
    }
    
    public static CCVariant compileVariant(CCVariant finalVariant, final Map<String, String> kvArray, final Map<String, Map<String, CCVariant>> variants) {
        for (final Map.Entry<String, String> entry : kvArray.entrySet()) {
            for (final Map.Entry<String, Map<String, CCVariant>> variantsEntry : variants.entrySet()) {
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
            for (final Map.Entry<String, Map<String, CCVariant>> variantsEntry : variants.entrySet()) {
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
    
    public static Map<String, CCVariant> getSubModelsForKey(final String key, final Map<String, Map<String, CCVariant>> subModels) {
        final Map<String, CCVariant> subModelVariants = new LinkedHashMap<String, CCVariant>();
        for (final Map.Entry<String, Map<String, CCVariant>> subModelEntry : subModels.entrySet()) {
            for (final Map.Entry<String, CCVariant> variantEntry : subModelEntry.getValue().entrySet()) {
                if (variantEntry.getKey().equals(key)) {
                    subModelVariants.put(subModelEntry.getKey(), variantEntry.getValue());
                }
            }
        }
        return subModelVariants;
    }
    
    public static Set<String> generatePossibleCombos(final Map<String, List<String>> variantValueMap) {
        final Set<String> possibleCombos = new HashSet<String>();
        final List<String> keys = Lists.newArrayList((Iterable)variantValueMap.keySet());
        int comboCount = 1;
        for (final String key : variantValueMap.keySet()) {
            comboCount *= variantValueMap.get(key).size();
        }
        final int[] indexes = new int[variantValueMap.size()];
        for (int l = 0; l < comboCount; ++l) {
            for (int in = 0; in < indexes.length; ++in) {
                final int[] array = indexes;
                final int n = in;
                ++array[n];
                if (indexes[in] < variantValueMap.get(keys.get(in)).size()) {
                    break;
                }
                indexes[in] = 0;
            }
            final StringBuilder combo = new StringBuilder();
            for (int i = 0; i < indexes.length; ++i) {
                combo.append(keys.get(i)).append("=").append(variantValueMap.get(keys.get(i)).get(indexes[i])).append(",");
            }
            possibleCombos.add(combo.substring(0, combo.length() - 1));
        }
        return possibleCombos;
    }
    
    public static Map<String, List<String>> generateVariantValueMap(final List<String> keys, final Map<String, Map<String, CCVariant>> variants, final Map<String, Map<String, Map<String, CCVariant>>> subModels) {
        final Map<String, List<String>> variantValueMap = new LinkedHashMap<String, List<String>>();
        for (final String variant : keys) {
            final List<String> variantValues = new ArrayList<String>();
            for (final String variantName : variants.keySet()) {
                if (variantName.equals(variant) && variants.containsKey(variant)) {
                    variantValues.addAll(variants.get(variant).keySet());
                }
                for (final CCVariant subVariant : variants.get(variantName).values()) {
                    variantValues.addAll(subVariant.getPossibleVariantValues(variant));
                }
            }
            for (final Map<String, Map<String, CCVariant>> subModelVariants : subModels.values()) {
                for (final String variantName2 : subModelVariants.keySet()) {
                    if (variantName2.equals(variant) && subModelVariants.containsKey(variant)) {
                        variantValues.addAll(subModelVariants.get(variant).keySet());
                    }
                    for (final CCVariant subVariant2 : subModelVariants.get(variantName2).values()) {
                        variantValues.addAll(subVariant2.getPossibleVariantValues(variant));
                    }
                }
            }
            variantValueMap.put(variant, variantValues);
        }
        return variantValueMap;
    }
    
    static {
        VARIANT_GSON = new GsonBuilder().registerTypeAdapter((Type)CCVariant.class, (Object)new CCVariant.Deserializer()).create();
        CCBlockStateLoader.INSTANCE = new CCBlockStateLoader();
    }
    
    private static class WrappedMRL extends ResourceLocation
    {
        private final String variant;
        
        public WrappedMRL(final ModelResourceLocation modelResourceLocation) {
            super(modelResourceLocation.func_110624_b(), modelResourceLocation.func_110623_a());
            this.variant = modelResourceLocation.func_177518_c();
        }
        
        public ModelResourceLocation to() {
            return new ModelResourceLocation(this.func_110624_b() + ":" + this.func_110623_a(), this.variant);
        }
        
        public static WrappedMRL from(final ModelResourceLocation loc) {
            return new WrappedMRL(loc);
        }
        
        public String getVariant() {
            return this.variant;
        }
        
        public boolean equals(final Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof ModelResourceLocation && super.equals(other)) {
                final ModelResourceLocation modelresourcelocation = (ModelResourceLocation)other;
                return this.variant.equals(modelresourcelocation.func_177518_c());
            }
            if (other instanceof WrappedMRL && super.equals(other)) {
                final WrappedMRL modelResourceLocation = (WrappedMRL)other;
                return this.variant.equalsIgnoreCase(modelResourceLocation.variant);
            }
            return false;
        }
        
        public int hashCode() {
            return 31 * super.hashCode() + this.variant.hashCode();
        }
        
        public String toString() {
            return super.toString() + '#' + this.variant;
        }
    }
    
    private class VariantLoader implements ICustomModelLoader
    {
        public void func_110549_a(final IResourceManager resourceManager) {
        }
        
        public boolean accepts(final ResourceLocation modelLocation) {
            return modelLocation instanceof WrappedMRL;
        }
        
        public IModel loadModel(final ResourceLocation modelLocation) throws Exception {
            final ModelResourceLocation location = ((WrappedMRL)modelLocation).to();
            final ModelBlockDefinition definition = CCBlockStateLoader.this.getMBD((ResourceLocation)location);
            final VariantList variants = definition.func_188004_c(location.func_177518_c());
            return (IModel)new WeightedRandomModel(variants);
        }
    }
    
    public static final class WeightedRandomModel implements IModel
    {
        private final List<Variant> variants;
        private final List<ResourceLocation> locations;
        private final Set<ResourceLocation> textures;
        private final List<IModel> models;
        private final IModelState defaultState;
        
        public WeightedRandomModel(final VariantList variants) throws Exception {
            this.locations = new ArrayList<ResourceLocation>();
            this.textures = Sets.newHashSet();
            this.models = new ArrayList<IModel>();
            this.variants = variants.func_188114_a();
            final ImmutableList.Builder<Pair<IModel, IModelState>> builder = (ImmutableList.Builder<Pair<IModel, IModelState>>)ImmutableList.builder();
            for (final Variant v : this.variants) {
                final ResourceLocation loc = v.func_188046_a();
                this.locations.add(loc);
                IModel model;
                if (loc.equals((Object)ModelBakery.field_177604_a)) {
                    model = ModelLoaderRegistry.getMissingModel();
                }
                else {
                    model = ModelLoaderRegistry.getModel(loc);
                }
                model = v.process(model);
                for (final ResourceLocation location : model.getDependencies()) {
                    ModelLoaderRegistry.getModelOrMissing(location);
                }
                this.textures.addAll(model.getTextures());
                this.models.add(model);
                builder.add((Object)Pair.of((Object)model, (Object)v.getState()));
            }
            if (this.models.size() == 0) {
                final IModel missing = ModelLoaderRegistry.getMissingModel();
                this.models.add(missing);
                builder.add((Object)Pair.of((Object)missing, (Object)TRSRTransformation.identity()));
            }
            this.defaultState = (IModelState)new MultiModelState(builder.build());
        }
        
        public Collection<ResourceLocation> getDependencies() {
            return (Collection<ResourceLocation>)ImmutableList.copyOf((Collection)this.locations);
        }
        
        public Collection<ResourceLocation> getTextures() {
            return (Collection<ResourceLocation>)ImmutableSet.copyOf((Collection)this.textures);
        }
        
        public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
            if (!Attributes.moreSpecific(format, Attributes.DEFAULT_BAKED_FORMAT)) {
                throw new IllegalArgumentException("can't bake vanilla weighted models to the format that doesn't fit into the default one: " + format);
            }
            if (this.variants.size() == 1) {
                final IModel model = this.models.get(0);
                return model.bake(MultiModelState.getPartState(state, model, 0), format, (Function)bakedTextureGetter);
            }
            final WeightedBakedModel.Builder builder = new WeightedBakedModel.Builder();
            for (int i = 0; i < this.variants.size(); ++i) {
                final IModel model2 = this.models.get(i);
                builder.func_177677_a(model2.bake(MultiModelState.getPartState(state, model2, i), format, (Function)bakedTextureGetter), this.variants.get(i).func_188047_d());
            }
            return (IBakedModel)builder.func_177676_a();
        }
        
        public IModelState getDefaultState() {
            return this.defaultState;
        }
    }
}
