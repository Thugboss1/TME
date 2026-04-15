// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client;

import java.util.HashSet;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import com.google.common.cache.LoadingCache;
import com.google.common.cache.Cache;
import net.minecraft.client.renderer.Tessellator;
import com.google.common.base.Joiner;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraftforge.client.model.animation.ModelBlockAnimation;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.ModelManager;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.model.ModelLoader;
import com.google.common.collect.EnumBiMap;
import com.google.gson.GsonBuilder;
import com.google.gson.Gson;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Random;
import javax.vecmath.Matrix4f;
import javax.vecmath.Vector4f;
import javax.vecmath.Vector3f;
import java.lang.reflect.Method;
import net.minecraft.client.renderer.block.model.multipart.Multipart;
import net.minecraft.client.renderer.block.model.WeightedBakedModel;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentSelector;
import net.minecraft.util.text.TextComponentScore;
import net.minecraft.util.text.TextComponentKeybind;
import pl.asie.foamfix.util.MethodHandleHelper;
import java.util.EnumMap;
import java.lang.reflect.Field;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.base.Predicate;
import java.lang.reflect.Array;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.SortedSet;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.ImmutableBiMap;
import java.util.SortedMap;
import com.google.common.collect.Lists;
import com.google.common.collect.SortedSetMultimap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import java.util.List;
import net.minecraftforge.client.model.animation.AnimationItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.util.registry.IRegistry;
import org.apache.logging.log4j.Logger;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraftforge.client.model.BakedItemModel;
import net.minecraftforge.client.model.PerspectiveMapWrapper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.SimpleBakedModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.google.common.base.Strings;
import java.util.ArrayList;
import net.minecraftforge.common.model.TRSRTransformation;
import pl.asie.foamfix.shared.FoamFixShared;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.Sets;
import pl.asie.foamfix.util.DeduplicatingStorageTrove;
import pl.asie.foamfix.util.HashingStrategies;
import java.util.IdentityHashMap;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import java.util.Optional;
import net.minecraft.util.text.Style;
import java.lang.invoke.MethodHandle;
import java.util.Map;
import java.util.Set;

public class Deduplicator
{
    private static final Set<Class> DEDUP0_CLASS;
    private static final Set<Class> BLACKLIST_CLASS;
    private static final Set<Class> IMMUTABLE_CLASS;
    private static final Set<Class> TRIM_ARRAYS_CLASSES;
    private static final Map<Class, Set<MethodHandle[]>> CLASS_FIELDS;
    private static final Map<Class, MethodHandle> COLLECTION_CONSTRUCTORS;
    private static final Style STYLE_EMPTY;
    private static final MethodHandle EM_KEY_UNIVERSE_GETTER;
    private static final MethodHandle EM_KEY_UNIVERSE_SETTER;
    private static final MethodHandle FIELD_UNPACKED_DATA_GETTER;
    private static final MethodHandle FIELD_UNPACKED_DATA_SETTER;
    private static final MethodHandle IPAM_MW_TRANSFORMS_GETTER;
    private static final MethodHandle IPAM_MW_TRANSFORMS_SETTER;
    private static final MethodHandle BIM_TRANSFORMS_GETTER;
    private static final MethodHandle BIM_TRANSFORMS_SETTER;
    private static final MethodHandle IOL_OVERRIDES_GETTER;
    private static final MethodHandle IOL_OVERRIDES_SETTER;
    public int successfulTrims;
    public int successfuls;
    public int maxRecursion;
    private final Map<Object, Optional> JAVA_OPTIONALS;
    private final Map<Object, com.google.common.base.Optional> GUAVA_OPTIONALS;
    private final IDeduplicatingStorage<float[]> FLOATA_STORAGE;
    private final IDeduplicatingStorage<float[][]> FLOATAA_STORAGE;
    private final IDeduplicatingStorage<Object> OBJECT_STORAGE;
    private final IDeduplicatingStorage<ItemCameraTransforms> ICT_STORAGE;
    private final Set<Object> deduplicatedObjects;
    private static final Set<Class> cSet;
    private static final boolean cSetProp;
    
    public Deduplicator() {
        this.successfulTrims = 0;
        this.successfuls = 0;
        this.maxRecursion = 0;
        this.JAVA_OPTIONALS = new IdentityHashMap<Object, Optional>();
        this.GUAVA_OPTIONALS = new IdentityHashMap<Object, com.google.common.base.Optional>();
        this.FLOATA_STORAGE = new DeduplicatingStorageTrove<float[]>(HashingStrategies.FLOAT_ARRAY);
        this.FLOATAA_STORAGE = new DeduplicatingStorageTrove<float[][]>(HashingStrategies.FLOAT_ARRAY_ARRAY);
        this.OBJECT_STORAGE = new DeduplicatingStorageTrove<Object>(HashingStrategies.GENERIC);
        this.ICT_STORAGE = new DeduplicatingStorageTrove<ItemCameraTransforms>(HashingStrategies.ITEM_CAMERA_TRANSFORMS);
        this.deduplicatedObjects = Sets.newIdentityHashSet();
    }
    
    private static void addClassFromName(final Set<Class> set, final String className) {
        try {
            set.add(Class.forName(className));
        }
        catch (final ClassNotFoundException ex) {}
    }
    
    private boolean shouldCheckClass(final Class c) {
        if (Deduplicator.BLACKLIST_CLASS.contains(c)) {
            return false;
        }
        if (c.isPrimitive() || c.isEnum() || (c.isArray() && !this.shouldCheckClass(c.getComponentType()))) {
            Deduplicator.BLACKLIST_CLASS.add(c);
            return false;
        }
        return true;
    }
    
    public void addObject(final Object o) {
        this.OBJECT_STORAGE.deduplicate(o);
    }
    
    public void addObjects(final Collection coll) {
        for (final Object o : coll) {
            this.OBJECT_STORAGE.deduplicate(o);
        }
    }
    
    public Object deduplicate0(final Object o) {
        Object n = o;
        int size = 0;
        if (o instanceof float[]) {
            size = 24 + ((float[])o).length * 4;
            n = this.FLOATA_STORAGE.deduplicate((float[])o);
        }
        else if (o instanceof float[][]) {
            size = 16 + ((float[][])o).length * 4;
            final float[][] arr = this.FLOATAA_STORAGE.deduplicate((float[][])o);
            if (arr != o) {
                n = arr;
                this.successfuls += arr.length;
            }
            else {
                for (int i = 0; i < arr.length; ++i) {
                    arr[i] = (float[])this.deduplicate0(arr[i]);
                }
            }
        }
        else if (o instanceof float[][][]) {
            final float[][][] arr2 = (float[][][])o;
            for (int i = 0; i < arr2.length; ++i) {
                arr2[i] = (float[][])this.deduplicate0(arr2[i]);
            }
        }
        else if (o instanceof ImmutableList || o instanceof ImmutableSet || o instanceof ImmutableMap) {
            n = this.OBJECT_STORAGE.deduplicate(o);
        }
        else {
            final Class c = o.getClass();
            if (o instanceof ResourceLocation) {
                if (ResourceLocation.class != c && ModelResourceLocation.class != c) {
                    return o;
                }
                size = 16;
                n = this.OBJECT_STORAGE.deduplicate(o);
            }
            else if (Vec3d.class == c || Vec3i.class == c || BlockPos.class == c) {
                size = 16;
                n = this.OBJECT_STORAGE.deduplicate(o);
            }
            else if (Style.class == c) {
                if (!FoamFixShared.isCoremod) {
                    return o;
                }
                n = this.deduplicateStyleIfCoremodPresent((Style)o);
            }
            else if (TRSRTransformation.class == c) {
                size = 257;
                n = this.OBJECT_STORAGE.deduplicate(o);
            }
            else {
                if (ItemCameraTransforms.class != c) {
                    throw new RuntimeException("Unsupported: " + c);
                }
                size = 80;
                n = this.ICT_STORAGE.deduplicate((ItemCameraTransforms)o);
            }
        }
        if (n != o) {
            ++this.successfuls;
            FoamFixShared.ramSaved += size;
        }
        return n;
    }
    
    private Style deduplicateStyleIfCoremodPresent(Style s) {
        while (s.field_150248_c == null && s.field_150245_d == null && s.field_150244_g == null && s.field_150243_f == null && s.field_150246_e == null && s.field_150251_h == null && s.field_150252_i == null && s.field_150247_b == null && s.field_179990_j == null) {
            s = s.field_150249_a;
            if (s == null) {
                return Deduplicator.STYLE_EMPTY;
            }
        }
        return s;
    }
    
    private boolean trimArray(final Object o) {
        if (o instanceof ArrayList) {
            ((ArrayList)o).trimToSize();
            ++this.successfulTrims;
            return true;
        }
        return false;
    }
    
    public Object deduplicateObject(Object o, final int recursion) {
        if (o == null || recursion > this.maxRecursion) {
            return o;
        }
        Class c = o.getClass();
        if (!this.shouldCheckClass(c)) {
            return o;
        }
        if (!this.deduplicatedObjects.add(o)) {
            return o;
        }
        if (Deduplicator.cSetProp && Deduplicator.cSet.add(c)) {
            System.out.println("-" + Strings.repeat("-", recursion) + " " + c.getName());
        }
        if (o instanceof IBakedModel) {
            if (c == SimpleBakedModel.class) {
                for (final EnumFacing facing : EnumFacing.field_82609_l) {
                    final List l = ((IBakedModel)o).func_188616_a((IBlockState)null, facing, 0L);
                    this.trimArray(l);
                }
            }
            if (o instanceof PerspectiveMapWrapper) {
                try {
                    final Object to = Deduplicator.IPAM_MW_TRANSFORMS_GETTER.invoke(o);
                    final Object toD = this.deduplicate0(to);
                    if (toD != null && to != toD) {
                        Deduplicator.IPAM_MW_TRANSFORMS_SETTER.invoke(o, toD);
                    }
                }
                catch (final Throwable t) {
                    t.printStackTrace();
                }
            }
            else if (c == BakedItemModel.class) {
                try {
                    final Object to = Deduplicator.BIM_TRANSFORMS_GETTER.invoke(o);
                    final Object toD = this.deduplicate0(to);
                    if (toD != null && to != toD) {
                        Deduplicator.BIM_TRANSFORMS_SETTER.invoke(o, toD);
                    }
                }
                catch (final Throwable t) {
                    t.printStackTrace();
                }
            }
        }
        else {
            if (c == BlockPartFace.class) {
                ((BlockPartFace)o).field_178243_e.field_178351_a = (float[])this.deduplicate0(((BlockPartFace)o).field_178243_e.field_178351_a);
                return o;
            }
            if (o instanceof BakedQuad) {
                if (c == BakedQuad.class && FoamFixShared.config.expUnpackBakedQuads) {
                    final BakedQuad quad = (BakedQuad)o;
                    final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(quad.getFormat());
                    quad.pipe((IVertexConsumer)builder);
                    o = builder.build();
                    c = UnpackedBakedQuad.class;
                }
                if (c == UnpackedBakedQuad.class) {
                    try {
                        final float[][][] array = Deduplicator.FIELD_UNPACKED_DATA_GETTER.invokeExact((UnpackedBakedQuad)o);
                        this.deduplicate0(array);
                    }
                    catch (final Throwable t) {
                        t.printStackTrace();
                    }
                }
                return o;
            }
            if (o instanceof ResourceLocation || Deduplicator.DEDUP0_CLASS.contains(c)) {
                return this.deduplicate0(o);
            }
            if (o instanceof Item || o instanceof Block || o instanceof World || o instanceof Entity || o instanceof Logger || o instanceof IRegistry || o instanceof SimpleReloadableResourceManager || o instanceof IResourcePack || o instanceof IRecipe || o instanceof Ingredient || o instanceof LanguageManager || o instanceof BlockPos.MutableBlockPos) {
                Deduplicator.BLACKLIST_CLASS.add(c);
                return o;
            }
            if (o instanceof ItemOverrideList && o != ItemOverrideList.field_188022_a) {
                try {
                    final List list = Deduplicator.IOL_OVERRIDES_GETTER.invokeExact((ItemOverrideList)o);
                    if (list.isEmpty()) {
                        if (c == ItemOverrideList.class) {
                            ++this.successfuls;
                            return ItemOverrideList.field_188022_a;
                        }
                        if (c == AnimationItemOverrideList.class) {
                            Deduplicator.IOL_OVERRIDES_SETTER.invokeExact((ItemOverrideList)o, (List)ImmutableList.of());
                            ++this.successfuls;
                        }
                    }
                }
                catch (final Throwable t4) {}
                return o;
            }
            if (o instanceof Optional) {
                final Optional opt = (Optional)o;
                if (!opt.isPresent()) {
                    return opt;
                }
                final Object b = this.deduplicateObject(opt.get(), recursion + 1);
                if (b != null) {
                    if (this.JAVA_OPTIONALS.containsKey(b)) {
                        ++this.successfuls;
                        return this.JAVA_OPTIONALS.get(b);
                    }
                    if (b != opt.get()) {
                        final Optional opt2 = Optional.of(b);
                        this.JAVA_OPTIONALS.put(b, opt2);
                        return opt2;
                    }
                    this.JAVA_OPTIONALS.put(opt.get(), opt);
                    return opt;
                }
            }
            else if (o instanceof com.google.common.base.Optional) {
                final com.google.common.base.Optional opt3 = (com.google.common.base.Optional)o;
                if (!opt3.isPresent()) {
                    return opt3;
                }
                final Object b = this.deduplicateObject(opt3.get(), recursion + 1);
                if (b != null) {
                    if (this.GUAVA_OPTIONALS.containsKey(b)) {
                        ++this.successfuls;
                        return this.GUAVA_OPTIONALS.get(b);
                    }
                    if (b != opt3.get()) {
                        final com.google.common.base.Optional opt4 = com.google.common.base.Optional.of(b);
                        this.GUAVA_OPTIONALS.put(b, opt4);
                        return opt4;
                    }
                    this.GUAVA_OPTIONALS.put(opt3.get(), opt3);
                    return opt3;
                }
            }
            else {
                if (o instanceof Multimap) {
                    if (o instanceof ImmutableMultimap || o instanceof SortedSetMultimap) {
                        for (final Object value : ((Multimap)o).values()) {
                            this.deduplicateObject(value, recursion + 1);
                        }
                    }
                    else {
                        for (final Object key : ((Multimap)o).keySet()) {
                            final List i = Lists.newArrayList((Iterable)((Multimap)o).values());
                            for (int j = 0; j < i.size(); ++j) {
                                i.set(j, this.deduplicateObject(i.get(j), recursion + 1));
                            }
                            ((Multimap)o).replaceValues(key, (Iterable)i);
                        }
                    }
                    return o;
                }
                if (o instanceof Map) {
                    for (final Object v : ((Map)o).keySet()) {
                        this.deduplicateObject(v, recursion + 1);
                    }
                    if (o instanceof SortedMap || Deduplicator.IMMUTABLE_CLASS.contains(c)) {
                        for (final Object v : ((Map)o).values()) {
                            this.deduplicateObject(v, recursion + 1);
                        }
                    }
                    else {
                        if (o instanceof ImmutableMap) {
                            final ImmutableMap im = (ImmutableMap)o;
                            final ImmutableMap.Builder newMap = (ImmutableMap.Builder)((o instanceof ImmutableBiMap) ? ImmutableBiMap.builder() : ImmutableMap.builder());
                            boolean deduplicated = false;
                            for (final Object key2 : im.keySet()) {
                                final Object a = im.get(key2);
                                final Object b2 = this.deduplicateObject(a, recursion + 1);
                                newMap.put(key2, (b2 != null) ? b2 : a);
                                if (b2 != null && b2 != a) {
                                    deduplicated = true;
                                }
                            }
                            return deduplicated ? newMap.build() : o;
                        }
                        try {
                            for (final Object key : ((Map)o).keySet()) {
                                final Object value2 = ((Map)o).get(key);
                                final Object valueD = this.deduplicateObject(value2, recursion + 1);
                                if (valueD != null && value2 != valueD) {
                                    ((Map)o).put(key, valueD);
                                }
                            }
                        }
                        catch (final UnsupportedOperationException e) {
                            Deduplicator.IMMUTABLE_CLASS.add(c);
                            for (final Object v2 : ((Map)o).values()) {
                                this.deduplicateObject(v2, recursion + 1);
                            }
                        }
                    }
                    return o;
                }
                if (o instanceof Collection) {
                    if (o instanceof List) {
                        if (Deduplicator.IMMUTABLE_CLASS.contains(c)) {
                            final List k = (List)o;
                            for (int m = 0; m < k.size(); ++m) {
                                this.deduplicateObject(k.get(m), recursion + 1);
                            }
                        }
                        else if (o instanceof ImmutableList) {
                            final ImmutableList il = (ImmutableList)o;
                            final ImmutableList.Builder builder2 = ImmutableList.builder();
                            boolean deduplicated = false;
                            for (int j = 0; j < il.size(); ++j) {
                                final Object a2 = il.get(j);
                                final Object b3 = this.deduplicateObject(a2, recursion + 1);
                                builder2.add((b3 != null) ? b3 : a2);
                                if (b3 != null && b3 != a2) {
                                    deduplicated = true;
                                }
                            }
                            if (deduplicated) {
                                return builder2.build();
                            }
                        }
                        else {
                            final List k = (List)o;
                            try {
                                for (int m = 0; m < k.size(); ++m) {
                                    k.set(m, this.deduplicateObject(k.get(m), recursion + 1));
                                }
                            }
                            catch (final UnsupportedOperationException e2) {
                                Deduplicator.IMMUTABLE_CLASS.add(c);
                                for (int i2 = 0; i2 < k.size(); ++i2) {
                                    this.deduplicateObject(k.get(i2), recursion + 1);
                                }
                            }
                        }
                        return o;
                    }
                    if (o instanceof ImmutableSet) {
                        if (!(o instanceof ImmutableSortedSet)) {
                            final ImmutableSet.Builder builder3 = new ImmutableSet.Builder();
                            for (final Object o2 : (Set)o) {
                                builder3.add(this.deduplicateObject(o2, recursion + 1));
                            }
                            o = builder3.build();
                        }
                        else {
                            for (final Object o3 : (Set)o) {
                                this.deduplicateObject(o3, recursion + 1);
                            }
                        }
                        return o;
                    }
                    if (o instanceof Set && !(o instanceof SortedSet)) {
                        if (!Deduplicator.COLLECTION_CONSTRUCTORS.containsKey(c)) {
                            try {
                                Deduplicator.COLLECTION_CONSTRUCTORS.put(c, MethodHandles.publicLookup().findConstructor(c, MethodType.methodType(Void.TYPE)));
                            }
                            catch (final Exception e3) {
                                Deduplicator.COLLECTION_CONSTRUCTORS.put(c, null);
                            }
                        }
                        final MethodHandle constructor = Deduplicator.COLLECTION_CONSTRUCTORS.get(c);
                        if (constructor != null) {
                            try {
                                final Collection nc = constructor.invoke();
                                if (nc != null) {
                                    for (final Object o4 : (Collection)o) {
                                        nc.add(this.deduplicateObject(o4, recursion + 1));
                                    }
                                    return nc;
                                }
                            }
                            catch (final Throwable t2) {
                                Deduplicator.COLLECTION_CONSTRUCTORS.put(c, null);
                            }
                        }
                    }
                    for (final Object o3 : (Collection)o) {
                        this.deduplicateObject(o3, recursion + 1);
                    }
                    return o;
                }
                else if (c.isArray()) {
                    for (int i3 = 0; i3 < Array.getLength(o); ++i3) {
                        final Object entry = Array.get(o, i3);
                        final Object entryD = this.deduplicateObject(entry, recursion + 1);
                        if (entryD != null && entry != entryD) {
                            Array.set(o, i3, entryD);
                        }
                    }
                    return o;
                }
            }
        }
        final boolean canTrim = o instanceof Predicate || Deduplicator.TRIM_ARRAYS_CLASSES.contains(c);
        for (final MethodHandle[] mh : Deduplicator.CLASS_FIELDS.computeIfAbsent(c, cl -> {
            final ImmutableSet.Builder<MethodHandle[]> fsBuilder = (ImmutableSet.Builder<MethodHandle[]>)ImmutableSet.builder();
            Class cc = cl;
            Class superclass;
            do {
                cc.getDeclaredFields();
                final Field[] array2;
                int n2 = 0;
                for (int length2 = array2.length; n2 < length2; ++n2) {
                    final Field f = array2[n2];
                    if ((f.getModifiers() & 0x8) == 0x0) {
                        if (this.shouldCheckClass(f.getType())) {
                            try {
                                f.setAccessible((boolean)(1 != 0));
                                fsBuilder.add((Object)new MethodHandle[] { MethodHandles.lookup().unreflectGetter(f), MethodHandles.lookup().unreflectSetter(f) });
                            }
                            catch (final IllegalAccessException e4) {
                                e4.printStackTrace();
                            }
                        }
                    }
                }
                superclass = cc.getSuperclass();
            } while ((cc = superclass) != Object.class);
            return fsBuilder.build();
        })) {
            try {
                final Object value3 = mh[0].invoke(o);
                final Object valueD2 = this.deduplicateObject(value3, recursion + 1);
                if (valueD2 == null) {
                    continue;
                }
                if (canTrim) {
                    this.trimArray(valueD2);
                }
                if (valueD2 == value3) {
                    continue;
                }
                mh[1].invoke(o, valueD2);
            }
            catch (final IllegalAccessException ex) {}
            catch (final Throwable t3) {
                t3.printStackTrace();
            }
        }
        return o;
    }
    
    static {
        DEDUP0_CLASS = Sets.newIdentityHashSet();
        BLACKLIST_CLASS = Sets.newIdentityHashSet();
        IMMUTABLE_CLASS = Sets.newIdentityHashSet();
        TRIM_ARRAYS_CLASSES = Sets.newIdentityHashSet();
        CLASS_FIELDS = new IdentityHashMap<Class, Set<MethodHandle[]>>();
        COLLECTION_CONSTRUCTORS = new IdentityHashMap<Class, MethodHandle>();
        STYLE_EMPTY = new Style();
        EM_KEY_UNIVERSE_GETTER = MethodHandleHelper.findFieldGetter(EnumMap.class, "keyUniverse");
        EM_KEY_UNIVERSE_SETTER = MethodHandleHelper.findFieldSetter(EnumMap.class, "keyUniverse");
        FIELD_UNPACKED_DATA_GETTER = MethodHandleHelper.findFieldGetter(UnpackedBakedQuad.class, "unpackedData");
        FIELD_UNPACKED_DATA_SETTER = MethodHandleHelper.findFieldSetter(UnpackedBakedQuad.class, "unpackedData");
        IPAM_MW_TRANSFORMS_GETTER = MethodHandleHelper.findFieldGetter(PerspectiveMapWrapper.class, "transforms");
        IPAM_MW_TRANSFORMS_SETTER = MethodHandleHelper.findFieldSetter(PerspectiveMapWrapper.class, "transforms");
        BIM_TRANSFORMS_GETTER = MethodHandleHelper.findFieldGetter("net.minecraftforge.client.model.BakedItemModel", "transforms");
        BIM_TRANSFORMS_SETTER = MethodHandleHelper.findFieldSetter("net.minecraftforge.client.model.BakedItemModel", "transforms");
        IOL_OVERRIDES_GETTER = MethodHandleHelper.findFieldGetter(ItemOverrideList.class, "overrides", "field_188023_b");
        IOL_OVERRIDES_SETTER = MethodHandleHelper.findFieldSetter(ItemOverrideList.class, "overrides", "field_188023_b");
        Deduplicator.DEDUP0_CLASS.add(TRSRTransformation.class);
        Deduplicator.DEDUP0_CLASS.add(Style.class);
        Deduplicator.DEDUP0_CLASS.add(Vec3d.class);
        Deduplicator.DEDUP0_CLASS.add(Vec3i.class);
        Deduplicator.DEDUP0_CLASS.add(BlockPos.class);
        Deduplicator.DEDUP0_CLASS.add(ItemCameraTransforms.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(TextComponentKeybind.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(TextComponentScore.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(TextComponentSelector.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(TextComponentString.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(TextComponentTranslation.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(VertexFormat.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(ModelBlock.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(ItemOverrideList.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(FoamyItemLayerModel.DynamicItemModel.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(SimpleBakedModel.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(WeightedBakedModel.class);
        Deduplicator.TRIM_ARRAYS_CLASSES.add(Multipart.class);
        Deduplicator.BLACKLIST_CLASS.add(Object.class);
        Deduplicator.BLACKLIST_CLASS.add(String.class);
        Deduplicator.BLACKLIST_CLASS.add(Integer.class);
        Deduplicator.BLACKLIST_CLASS.add(Long.class);
        Deduplicator.BLACKLIST_CLASS.add(Byte.class);
        Deduplicator.BLACKLIST_CLASS.add(Boolean.class);
        Deduplicator.BLACKLIST_CLASS.add(Float.class);
        Deduplicator.BLACKLIST_CLASS.add(Double.class);
        Deduplicator.BLACKLIST_CLASS.add(Short.class);
        Deduplicator.BLACKLIST_CLASS.add(Class.class);
        Deduplicator.BLACKLIST_CLASS.add(Field.class);
        Deduplicator.BLACKLIST_CLASS.add(Method.class);
        Deduplicator.BLACKLIST_CLASS.add(MethodHandle.class);
        Deduplicator.BLACKLIST_CLASS.add(Vector3f.class);
        Deduplicator.BLACKLIST_CLASS.add(Vector4f.class);
        Deduplicator.BLACKLIST_CLASS.add(Matrix4f.class);
        Deduplicator.BLACKLIST_CLASS.add(org.lwjgl.util.vector.Vector3f.class);
        Deduplicator.BLACKLIST_CLASS.add(org.lwjgl.util.vector.Vector4f.class);
        Deduplicator.BLACKLIST_CLASS.add(org.lwjgl.util.vector.Matrix4f.class);
        Deduplicator.BLACKLIST_CLASS.add(Random.class);
        Deduplicator.BLACKLIST_CLASS.add(TextureAtlasSprite.class);
        Deduplicator.BLACKLIST_CLASS.add(ItemStack.class);
        Deduplicator.BLACKLIST_CLASS.add(Gson.class);
        Deduplicator.BLACKLIST_CLASS.add(GsonBuilder.class);
        Deduplicator.BLACKLIST_CLASS.add(EnumBiMap.class);
        Deduplicator.BLACKLIST_CLASS.add(ModelLoader.class);
        Deduplicator.BLACKLIST_CLASS.add(Minecraft.class);
        Deduplicator.BLACKLIST_CLASS.add(BlockModelShapes.class);
        Deduplicator.BLACKLIST_CLASS.add(BlockFaceUV.class);
        Deduplicator.BLACKLIST_CLASS.add(ModelManager.class);
        Deduplicator.BLACKLIST_CLASS.add(BlockPartRotation.class);
        Deduplicator.BLACKLIST_CLASS.add(ModelBlockAnimation.class);
        Deduplicator.BLACKLIST_CLASS.add(BufferBuilder.class);
        Deduplicator.BLACKLIST_CLASS.add(SoundHandler.class);
        Deduplicator.BLACKLIST_CLASS.add(SoundManager.class);
        Deduplicator.BLACKLIST_CLASS.add(GameSettings.class);
        Deduplicator.BLACKLIST_CLASS.add(Logger.class);
        Deduplicator.BLACKLIST_CLASS.add(Joiner.class);
        Deduplicator.BLACKLIST_CLASS.add(Tessellator.class);
        Deduplicator.BLACKLIST_CLASS.add(Cache.class);
        Deduplicator.BLACKLIST_CLASS.add(LoadingCache.class);
        Deduplicator.BLACKLIST_CLASS.add(VertexFormatElement.class);
        cSet = new HashSet<Class>();
        final String s = System.getProperty("pl.asie.foamfix.debugDeduplicatedClasses", "");
        cSetProp = !s.isEmpty();
    }
}
