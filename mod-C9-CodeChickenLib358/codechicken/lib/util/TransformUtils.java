// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import java.util.HashMap;
import java.lang.reflect.Type;
import net.minecraftforge.client.model.ForgeBlockStateV1;
import com.google.gson.GsonBuilder;
import codechicken.lib.vec.Matrix4;
import java.util.EnumMap;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.ModelRotation;
import net.minecraftforge.common.model.IModelState;
import java.util.Optional;
import com.google.gson.JsonArray;
import net.minecraft.util.JsonUtils;
import codechicken.lib.math.MathHelper;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import codechicken.lib.internal.CCLLog;
import org.apache.logging.log4j.Level;
import java.util.Iterator;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraftforge.fml.common.ModContainer;
import javax.vecmath.Quat4f;
import codechicken.lib.vec.Vector3;
import javax.vecmath.Vector3f;
import codechicken.lib.render.CCModelState;
import codechicken.lib.model.loader.blockstate.ITransformFactory;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import com.google.gson.Gson;
import net.minecraftforge.common.model.TRSRTransformation;

public class TransformUtils
{
    private static final TRSRTransformation flipX;
    public static final Gson GSON;
    @Deprecated
    private static Map<ResourceLocation, ITransformFactory> transformFactories;
    public static final CCModelState DEFAULT_BLOCK;
    public static final CCModelState DEFAULT_ITEM;
    public static final CCModelState DEFAULT_TOOL;
    public static final CCModelState DEFAULT_BOW;
    public static final CCModelState DEFAULT_HANDHELD_ROD;
    
    public static TRSRTransformation create(final float tx, final float ty, final float tz, final float rx, final float ry, final float rz, final float s) {
        return create(new Vector3f(tx / 16.0f, ty / 16.0f, tz / 16.0f), new Vector3f(rx, ry, rz), new Vector3f(s, s, s));
    }
    
    public static TRSRTransformation create(final Vector3 transform, final Vector3 rotation, final Vector3 scale) {
        return create(transform.vector3f(), rotation.vector3f(), scale.vector3f());
    }
    
    public static TRSRTransformation create(final Vector3f transform, final Vector3f rotation, final Vector3f scale) {
        return TRSRTransformation.blockCenterToCorner(new TRSRTransformation(transform, TRSRTransformation.quatFromXYZDegrees(rotation), scale, (Quat4f)null));
    }
    
    public static TRSRTransformation flipLeft(final TRSRTransformation transform) {
        return TRSRTransformation.blockCenterToCorner(TransformUtils.flipX.compose(TRSRTransformation.blockCornerToCenter(transform)).compose(TransformUtils.flipX));
    }
    
    public static void loadTransformFactory(final ModContainer mod, final JsonObject transforms) {
        for (final Map.Entry<String, JsonElement> entry : transforms.entrySet()) {
            if (!entry.getValue().isJsonPrimitive() || !entry.getValue().getAsJsonPrimitive().isString()) {
                throw new JsonParseException("transforms: Entry is expected to be a string and is not.. " + entry.getValue());
            }
            final String key = entry.getKey();
            final String value = entry.getValue().getAsString();
            try {
                final Class<?> clazz = Class.forName(value);
                if (!ITransformFactory.class.isAssignableFrom(clazz)) {
                    throw new JsonSyntaxException("Class '" + value + "' is not an instance of ITransformFactory");
                }
                registerTransformFactory(new ResourceLocation(mod.getModId(), key), (ITransformFactory)clazz.newInstance());
            }
            catch (final ClassNotFoundException e) {
                throw new JsonSyntaxException("Could not find class: '" + value + "'!", (Throwable)e);
            }
            catch (final InstantiationException | IllegalAccessException e2) {
                throw new JsonSyntaxException("Could not instantiate '" + value + "'!", (Throwable)e2);
            }
        }
    }
    
    @Deprecated
    public static void registerTransformFactory(final ResourceLocation type, final ITransformFactory factory) {
        if (TransformUtils.transformFactories.containsKey(type)) {
            CCLLog.big(Level.WARN, "Overriding already registered transform factory for type '%s', this may cause issues...", type);
        }
        TransformUtils.transformFactories.put(type, factory);
    }
    
    @Deprecated
    public static ITransformFactory getTransformFactory(final ResourceLocation type) {
        if (!TransformUtils.transformFactories.containsKey(type)) {
            throw new IllegalArgumentException(String.format("Unable to get TransformFactory for unregistered type{%s}!", type));
        }
        return TransformUtils.transformFactories.get(type);
    }
    
    @Deprecated
    public static void registerDefaultFactories() {
        registerTransformFactory(new ResourceLocation("minecraft:default"), new ITransformFactory.IStandardTransformFactory() {
            @Override
            public TRSRTransformation getTransform(final ItemCameraTransforms.TransformType type, final JsonObject object) {
                final Vector3 rot = this.parseVec3(object, "rotation", Vector3.zero.copy());
                final Vector3 trans = this.parseVec3(object, "translation", Vector3.zero.copy());
                trans.multiply(0.0625);
                trans.x = MathHelper.clip(trans.x, -5.0, 5.0);
                trans.y = MathHelper.clip(trans.y, -5.0, 5.0);
                trans.z = MathHelper.clip(trans.z, -5.0, 5.0);
                final Vector3 scale = this.parseVec3(object, "scale", Vector3.one);
                scale.x = MathHelper.clip(scale.x, -4.0, 4.0);
                scale.y = MathHelper.clip(scale.y, -4.0, 4.0);
                scale.z = MathHelper.clip(scale.z, -4.0, 4.0);
                return TransformUtils.create(trans, rot, scale);
            }
            
            private Vector3 parseVec3(final JsonObject object, final String key, final Vector3 defaultValue) {
                if (!object.has(key)) {
                    return defaultValue;
                }
                final JsonArray array = JsonUtils.func_151214_t(object, key);
                if (array.size() == 3) {
                    final float[] floats = new float[3];
                    for (int i = 0; i < 3; ++i) {
                        floats[i] = JsonUtils.func_151220_d(array.get(i), key + "[ " + i + " ]");
                    }
                    return new Vector3(floats);
                }
                throw new JsonParseException("Expected 3 " + key + " values, found: " + array.size());
            }
        });
    }
    
    public static Optional<IModelState> parseFromJson(final JsonObject json) {
        Optional<IModelState> ret = Optional.empty();
        if (json.has("x") || json.has("y")) {
            final int x = JsonUtils.func_151208_a(json, "x", 0);
            final int y = JsonUtils.func_151208_a(json, "y", 0);
            final ModelRotation rot = ModelRotation.func_177524_a(x, y);
            ret = Optional.of((IModelState)new TRSRTransformation(rot));
            if (!ret.isPresent()) {
                throw new JsonParseException("Invalid BlockModelRotation x: " + x + " y: " + y);
            }
        }
        if (json.has("transform")) {
            final JsonElement transformElement = json.get("transform");
            if (transformElement.isJsonPrimitive() && transformElement.getAsJsonPrimitive().isString()) {
                final String asString;
                final String transform = asString = transformElement.getAsString();
                switch (asString) {
                    case "identity": {
                        ret = Optional.of((IModelState)TRSRTransformation.identity());
                        break;
                    }
                    case "ccl:default-block": {
                        ret = Optional.of((IModelState)TransformUtils.DEFAULT_BLOCK);
                        break;
                    }
                    case "ccl:default-item": {
                        ret = Optional.of((IModelState)TransformUtils.DEFAULT_ITEM);
                        break;
                    }
                    case "ccl:default-tool": {
                        ret = Optional.of((IModelState)TransformUtils.DEFAULT_TOOL);
                        break;
                    }
                    case "ccl:default-bow": {
                        ret = Optional.of((IModelState)TransformUtils.DEFAULT_BOW);
                        break;
                    }
                    case "ccl:default-handheld-rod": {
                        ret = Optional.of((IModelState)TransformUtils.DEFAULT_HANDHELD_ROD);
                        break;
                    }
                }
            }
            else {
                if (!transformElement.isJsonObject()) {
                    try {
                        final TRSRTransformation base = (TRSRTransformation)TransformUtils.GSON.fromJson(transformElement, (Class)TRSRTransformation.class);
                        ret = Optional.of((IModelState)TRSRTransformation.blockCenterToCorner(base));
                        return ret;
                    }
                    catch (final JsonParseException e) {
                        throw new JsonParseException("transform: expected a string, object or valid base transformation, got: " + transformElement);
                    }
                }
                final JsonObject transform2 = transformElement.getAsJsonObject();
                if (transform2.has("type")) {
                    final JsonElement typeElement = transform2.get("type");
                    if (!typeElement.isJsonPrimitive() || !typeElement.getAsJsonPrimitive().isString()) {
                        throw new JsonParseException("type: expected as string but was not a string. got: " + typeElement);
                    }
                    final ResourceLocation type = new ResourceLocation(typeElement.getAsString());
                    try {
                        final ITransformFactory factory = getTransformFactory(type);
                        ret = Optional.of(factory.getModelState(transform2));
                    }
                    catch (final IllegalArgumentException e2) {
                        throw new JsonParseException("Unregistered type!" + type, (Throwable)e2);
                    }
                }
                else {
                    final EnumMap<ItemCameraTransforms.TransformType, TRSRTransformation> transforms = Maps.newEnumMap((Class)ItemCameraTransforms.TransformType.class);
                    if (transform2.has("thirdperson")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("thirdperson"), (Class)TRSRTransformation.class);
                        transform2.remove("thirdperson");
                        transforms.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("thirdperson_righthand")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("thirdperson_righthand"), (Class)TRSRTransformation.class);
                        transform2.remove("thirdperson_righthand");
                        transforms.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("thirdperson_lefthand")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("thirdperson_lefthand"), (Class)TRSRTransformation.class);
                        transform2.remove("thirdperson_lefthand");
                        transforms.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("firstperson")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("firstperson"), (Class)TRSRTransformation.class);
                        transform2.remove("firstperson");
                        transforms.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("firstperson_righthand")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("firstperson_righthand"), (Class)TRSRTransformation.class);
                        transform2.remove("firstperson_righthand");
                        transforms.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("firstperson_lefthand")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("firstperson_lefthand"), (Class)TRSRTransformation.class);
                        transform2.remove("firstperson_lefthand");
                        transforms.put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("head")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("head"), (Class)TRSRTransformation.class);
                        transform2.remove("head");
                        transforms.put(ItemCameraTransforms.TransformType.HEAD, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("gui")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("gui"), (Class)TRSRTransformation.class);
                        transform2.remove("gui");
                        transforms.put(ItemCameraTransforms.TransformType.GUI, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("ground")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("ground"), (Class)TRSRTransformation.class);
                        transform2.remove("ground");
                        transforms.put(ItemCameraTransforms.TransformType.GROUND, TRSRTransformation.blockCenterToCorner(t));
                    }
                    if (transform2.has("fixed")) {
                        final TRSRTransformation t = (TRSRTransformation)TransformUtils.GSON.fromJson(transform2.get("fixed"), (Class)TRSRTransformation.class);
                        transform2.remove("fixed");
                        transforms.put(ItemCameraTransforms.TransformType.FIXED, TRSRTransformation.blockCenterToCorner(t));
                    }
                    int k = transform2.entrySet().size();
                    if (transform2.has("matrix")) {
                        --k;
                    }
                    if (transform2.has("translation")) {
                        --k;
                    }
                    if (transform2.has("rotation")) {
                        --k;
                    }
                    if (transform2.has("scale")) {
                        --k;
                    }
                    if (transform2.has("post-rotation")) {
                        --k;
                    }
                    if (k > 0) {
                        throw new JsonParseException("transform: allowed keys: 'thirdperson', 'firstperson', 'gui', 'head', 'matrix', 'translation', 'rotation', 'scale', 'post-rotation'");
                    }
                    TRSRTransformation base2 = TRSRTransformation.identity();
                    if (!transform2.entrySet().isEmpty()) {
                        base2 = (TRSRTransformation)TransformUtils.GSON.fromJson((JsonElement)transform2, (Class)TRSRTransformation.class);
                        base2 = TRSRTransformation.blockCenterToCorner(base2);
                    }
                    IModelState state;
                    if (transforms.isEmpty()) {
                        state = (IModelState)base2;
                    }
                    else {
                        state = (IModelState)new CCModelState((Map<ItemCameraTransforms.TransformType, TRSRTransformation>)Maps.immutableEnumMap((Map)transforms), Optional.of(base2));
                    }
                    ret = Optional.of(state);
                }
            }
        }
        return ret;
    }
    
    public static TRSRTransformation fromMatrix4(final Matrix4 matrix4) {
        return new TRSRTransformation(matrix4.toMatrix4f());
    }
    
    static {
        flipX = new TRSRTransformation((Vector3f)null, (Quat4f)null, new Vector3f(-1.0f, 1.0f, 1.0f), (Quat4f)null);
        GSON = new GsonBuilder().registerTypeAdapter((Type)TRSRTransformation.class, (Object)ForgeBlockStateV1.TRSRDeserializer.INSTANCE).create();
        TransformUtils.transformFactories = new HashMap<ResourceLocation, ITransformFactory>();
        Map<ItemCameraTransforms.TransformType, TRSRTransformation> map = new HashMap<ItemCameraTransforms.TransformType, TRSRTransformation>();
        TRSRTransformation thirdPerson = create(0.0f, 2.5f, 0.0f, 75.0f, 45.0f, 0.0f, 0.375f);
        map.put(ItemCameraTransforms.TransformType.GUI, create(0.0f, 0.0f, 0.0f, 30.0f, 225.0f, 0.0f, 0.625f));
        map.put(ItemCameraTransforms.TransformType.GROUND, create(0.0f, 3.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.25f));
        map.put(ItemCameraTransforms.TransformType.FIXED, create(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, thirdPerson);
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, flipLeft(thirdPerson));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, create(0.0f, 0.0f, 0.0f, 0.0f, 45.0f, 0.0f, 0.4f));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, create(0.0f, 0.0f, 0.0f, 0.0f, 225.0f, 0.0f, 0.4f));
        DEFAULT_BLOCK = new CCModelState(map);
        map = new HashMap<ItemCameraTransforms.TransformType, TRSRTransformation>();
        thirdPerson = create(0.0f, 3.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.55f);
        final TRSRTransformation firstPerson = create(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f);
        map.put(ItemCameraTransforms.TransformType.GROUND, create(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        map.put(ItemCameraTransforms.TransformType.HEAD, create(0.0f, 13.0f, 7.0f, 0.0f, 180.0f, 0.0f, 1.0f));
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, thirdPerson);
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, flipLeft(thirdPerson));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, firstPerson);
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, flipLeft(firstPerson));
        DEFAULT_ITEM = new CCModelState(map);
        map = new HashMap<ItemCameraTransforms.TransformType, TRSRTransformation>();
        map.put(ItemCameraTransforms.TransformType.GROUND, create(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, create(0.0f, 4.0f, 0.5f, 0.0f, -90.0f, 55.0f, 0.85f));
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, create(0.0f, 4.0f, 0.5f, 0.0f, 90.0f, -55.0f, 0.85f));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, create(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, create(1.13f, 3.2f, 1.13f, 0.0f, 90.0f, -25.0f, 0.68f));
        DEFAULT_TOOL = new CCModelState(map);
        map = new HashMap<ItemCameraTransforms.TransformType, TRSRTransformation>();
        map.put(ItemCameraTransforms.TransformType.GROUND, create(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, create(-1.0f, -2.0f, 2.5f, -80.0f, 260.0f, -40.0f, 0.9f));
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, create(-1.0f, -2.0f, 2.5f, -80.0f, -280.0f, 40.0f, 0.9f));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, create(1.13f, 3.2f, 1.13f, 0.0f, -90.0f, 25.0f, 0.68f));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, create(1.13f, 3.2f, 1.13f, 0.0f, 90.0f, -25.0f, 0.68f));
        DEFAULT_BOW = new CCModelState(map);
        map = new HashMap<ItemCameraTransforms.TransformType, TRSRTransformation>();
        map.put(ItemCameraTransforms.TransformType.GROUND, create(0.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.5f));
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, create(0.0f, 4.0f, 2.5f, 0.0f, 90.0f, 55.0f, 0.85f));
        map.put(ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, create(0.0f, 4.0f, 2.5f, 0.0f, -90.0f, -55.0f, 0.85f));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_RIGHT_HAND, create(0.0f, 1.6f, 0.8f, 0.0f, 90.0f, 25.0f, 0.68f));
        map.put(ItemCameraTransforms.TransformType.FIRST_PERSON_LEFT_HAND, create(0.0f, 1.6f, 0.8f, 0.0f, -90.0f, -25.0f, 0.68f));
        DEFAULT_HANDHELD_ROD = new CCModelState(map);
        registerDefaultFactories();
    }
}
