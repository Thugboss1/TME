// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import com.google.common.collect.ImmutableList;
import scala.MatchError;
import com.google.common.base.Optional;
import java.util.Locale;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import net.bdew.lib.gui.Texture$;
import net.bdew.lib.gui.Texture;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.common.capabilities.Capability;
import scala.Option$;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import scala.None$;
import scala.runtime.NonLocalReturnControl;
import scala.collection.mutable.StringBuilder;
import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import net.minecraftforge.fml.common.versioning.VersionParser;
import scala.Tuple2;
import scala.collection.Iterable;
import scala.math.Ordering;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import scala.collection.immutable.Iterable$;
import scala.collection.GenTraversableOnce;
import scala.Function1;
import scala.collection.Seq$;
import scala.collection.TraversableLike;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.collection.Seq;
import net.minecraft.util.text.translation.I18n;
import scala.Some;
import scala.Function0;
import scala.runtime.BoxedUnit;
import scala.collection.JavaConverters$;
import java.util.List;
import net.minecraftforge.fml.common.ModAPIManager;
import net.minecraftforge.fml.common.Loader;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraftforge.fml.common.ModContainer;
import scala.collection.mutable.Map;
import scala.Option;
import scala.util.DynamicVariable;

public final class Misc$
{
    public static final Misc$ MODULE$;
    private final DynamicVariable<Option<String>> forcedModId;
    private Map<String, ModContainer> modLookup;
    private String lineSeparator;
    private volatile byte bitmap$0;
    
    static {
        new Misc$();
    }
    
    private Map modLookup$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                final ArrayList mods = new ArrayList();
                final HashMap nameLookup = new HashMap();
                nameLookup.putAll(Loader.instance().getIndexedModList());
                ModAPIManager.INSTANCE.injectAPIModContainers((List)mods, (java.util.Map)nameLookup);
                this.modLookup = (Map<String, ModContainer>)JavaConverters$.MODULE$.mapAsScalaMapConverter((java.util.Map)nameLookup).asScala();
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.modLookup;
        }
    }
    
    private String lineSeparator$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.lineSeparator = System.getProperty("line.separator");
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.lineSeparator;
        }
    }
    
    private DynamicVariable<Option<String>> forcedModId() {
        return this.forcedModId;
    }
    
    public <R> R withModId(final String s, final Function0<R> f) {
        return (R)this.forcedModId().withValue((Object)new Some((Object)s), (Function0)f);
    }
    
    public String getActiveModId() {
        return (String)((Option)this.forcedModId().value()).orElse((Function0)new Misc$$anonfun$getActiveModId.Misc$$anonfun$getActiveModId$1()).getOrElse((Function0)new Misc$$anonfun$getActiveModId.Misc$$anonfun$getActiveModId$2());
    }
    
    public String toLocal(final String s) {
        return I18n.func_74838_a(s);
    }
    
    public String toLocalF(final String s, final Seq<Object> params) {
        return new StringOps(Predef$.MODULE$.augmentString(I18n.func_74838_a(s))).format((Seq)params);
    }
    
    public boolean hasLocal(final String s) {
        return I18n.func_94522_b(s);
    }
    
    public Seq<Object> flattenRecipe(final Seq<String> pattern, final scala.collection.immutable.Map<Object, Object> items) {
        return (Seq<Object>)((TraversableLike)pattern.map((Function1)new Misc$$anonfun$flattenRecipe.Misc$$anonfun$flattenRecipe$1(), Seq$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)items.flatMap((Function1)new Misc$$anonfun$flattenRecipe.Misc$$anonfun$flattenRecipe$2(), Iterable$.MODULE$.canBuildFrom()), Seq$.MODULE$.canBuildFrom());
    }
    
    public void wrapTag(final String n, final Function1<NBTTagCompound, Object> f, final NBTTagCompound t) {
        final NBTTagCompound p = t.func_74775_l(n);
        f.apply((Object)p);
        t.func_74782_a(n, (NBTBase)p);
    }
    
    public <T> T min(final Seq<T> values, final Ordering<T> evidence$1) {
        return (T)values.min((Ordering)evidence$1);
    }
    
    public <T> T max(final Seq<T> values, final Ordering<T> evidence$2) {
        return (T)values.max((Ordering)evidence$2);
    }
    
    public <T> T clamp(final T value, final T min, final T max, final Ordering<T> o) {
        return o.gt((Object)value, (Object)max) ? max : (o.lt((Object)value, (Object)min) ? min : value);
    }
    
    public <T> Iterable<T> iterSome(final Seq<T> list, final Iterable<Object> indexes) {
        return (Iterable<T>)indexes.map((Function1)new Misc$$anonfun$iterSome.Misc$$anonfun$iterSome$1((Seq)list), scala.collection.Iterable$.MODULE$.canBuildFrom());
    }
    
    public <T> Iterable<Tuple2<Object, T>> iterSomeEnum(final Seq<T> list, final Iterable<Object> indexes) {
        return (Iterable<Tuple2<Object, T>>)indexes.map((Function1)new Misc$$anonfun$iterSomeEnum.Misc$$anonfun$iterSomeEnum$1((Seq)list), scala.collection.Iterable$.MODULE$.canBuildFrom());
    }
    
    public <T> Iterable<T> filterType(final Iterable<?> from, final Class<T> cls) {
        return (Iterable<T>)from.filter((Function1)new Misc$$anonfun$filterType.Misc$$anonfun$filterType$1((Class)cls));
    }
    
    private Map<String, ModContainer> modLookup() {
        return (Map<String, ModContainer>)(((byte)(this.bitmap$0 & 0x1) == 0) ? this.modLookup$lzycompute() : this.modLookup);
    }
    
    public boolean haveModVersion(final String modId) {
        final ArtifactVersion spec = VersionParser.parseVersionReference(modId);
        return this.modLookup().contains((Object)spec.getLabel()) && spec.containsVersion(((ModContainer)this.modLookup().apply((Object)spec.getLabel())).getProcessedVersion());
    }
    
    public Option<String> getModVersion(final String modId) {
        return (Option<String>)this.modLookup().get((Object)modId).map((Function1)new Misc$$anonfun$getModVersion.Misc$$anonfun$getModVersion$1());
    }
    
    public String getModVersionString(final String modId) {
        final Object o = new Object();
        String string;
        try {
            final ModContainer cont = (ModContainer)this.modLookup().getOrElse((Object)modId, (Function0)new Misc$$anonfun.Misc$$anonfun$1(o));
            string = new StringBuilder().append((Object)cont.getModId()).append((Object)" ").append((Object)cont.getVersion()).toString();
        }
        catch (final NonLocalReturnControl nonLocalReturnControl) {
            if (nonLocalReturnControl.key() != o) {
                throw nonLocalReturnControl;
            }
            string = (String)nonLocalReturnControl.value();
        }
        return string;
    }
    
    public <T> Option<T> asInstanceOpt(final Object v, final Class<T> cls) {
        return (Option<T>)(cls.isInstance(v) ? new Some(v) : None$.MODULE$);
    }
    
    public <T> Option<T> asInstanceOpt(final Class<T> cls, final Object v) {
        return (Option<T>)(cls.isInstance(v) ? new Some(v) : None$.MODULE$);
    }
    
    public <T> Option<T> getNeighbourTile(final TileEntity origin, final EnumFacing dir, final Class<T> cls) {
        return (Option<T>)Option$.MODULE$.apply((Object)origin.func_145831_w().func_175625_s(origin.func_174877_v().func_177972_a(dir))).flatMap((Function1)new Misc$$anonfun$getNeighbourTile.Misc$$anonfun$getNeighbourTile$1((Class)cls));
    }
    
    public <T> Option<T> getNeighbourTileCapability(final TileEntity origin, final EnumFacing dir, final Capability<T> cap) {
        return (Option<T>)Option$.MODULE$.apply((Object)origin.func_145831_w().func_175625_s(origin.func_174877_v().func_177972_a(dir))).flatMap((Function1)new Misc$$anonfun$getNeighbourTileCapability.Misc$$anonfun$getNeighbourTileCapability$1(dir, (Capability)cap));
    }
    
    public <T> boolean neighbourTileHasCapability(final TileEntity origin, final EnumFacing dir, final Capability<T> cap) {
        return Option$.MODULE$.apply((Object)origin.func_145831_w().func_175625_s(origin.func_174877_v().func_177972_a(dir))).exists((Function1)new Misc$$anonfun$neighbourTileHasCapability.Misc$$anonfun$neighbourTileHasCapability$1(dir, (Capability)cap));
    }
    
    public <T> T applyMutator(final Function1<T, BoxedUnit> f, final T init) {
        f.apply((Object)init);
        return init;
    }
    
    public <T> T applyMutator(final T init, final Function1<T, BoxedUnit> f) {
        f.apply((Object)init);
        return init;
    }
    
    public <T> T nextInSeq(final Seq<T> seq, final T elem) {
        final int pos = seq.indexOf((Object)elem);
        return (T)((pos < 0 || pos == seq.size() - 1) ? seq.head() : seq.apply(pos + 1));
    }
    
    public <T> T prevInSeq(final Seq<T> seq, final T elem) {
        final int pos = seq.indexOf((Object)elem);
        return (T)((pos <= 0) ? seq.last() : seq.apply(pos - 1));
    }
    
    public Texture getFluidIcon(final FluidStack fs) {
        return (fs == null || fs.getFluid() == null || fs.getFluid().getStill(fs) == null) ? Texture$.MODULE$.apply(Texture$.MODULE$.BLOCKS(), Client$.MODULE$.missingIcon()) : Texture$.MODULE$.apply(Texture$.MODULE$.BLOCKS(), Client$.MODULE$.textureMapBlocks().func_110572_b(fs.getFluid().getStill(fs).toString()));
    }
    
    public Texture getFluidIcon(final Fluid f) {
        return (f == null || f.getStill() == null) ? Texture$.MODULE$.apply(Texture$.MODULE$.BLOCKS(), Client$.MODULE$.missingIcon()) : Texture$.MODULE$.apply(Texture$.MODULE$.BLOCKS(), Client$.MODULE$.textureMapBlocks().func_110572_b(f.getStill().toString()));
    }
    
    public int getFluidColor(final FluidStack fs) {
        return (fs == null || fs.getFluid() == null) ? 16777215 : fs.getFluid().getColor(fs);
    }
    
    public int getFluidColor(final Fluid f) {
        return (f == null) ? 16777215 : this.getFluidColor(new FluidStack(f, 1));
    }
    
    public String lineSeparator() {
        return ((byte)(this.bitmap$0 & 0x2) == 0) ? this.lineSeparator$lzycompute() : this.lineSeparator;
    }
    
    public <T extends AutoCloseable, R> R withAutoClose(final T o, final Function1<T, R> f) {
        try {
            final Object res = f.apply((Object)o);
            if (o != null) {
                o.close();
            }
            return (R)res;
        }
        finally {
            if (o != null) {
                try {
                    o.close();
                }
                finally {
                    final Throwable t;
                    final Throwable t2;
                    t.addSuppressed(t2);
                }
            }
        }
    }
    
    public ResourceLocation iconName(final String domain, final String name, final Seq<String> path) {
        return new ResourceLocation(domain, path.isEmpty() ? name.toLowerCase(Locale.US) : new StringOps(Predef$.MODULE$.augmentString("%s/%s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { name, path.mkString("/") })).toLowerCase(Locale.US));
    }
    
    public <T> Optional<T> toOptional(final Option<T> o) {
        Optional optional;
        if (o instanceof Some) {
            final Object v = ((Some)o).x();
            optional = Optional.of(v);
        }
        else {
            if (!None$.MODULE$.equals(o)) {
                throw new MatchError((Object)o);
            }
            optional = Optional.absent();
        }
        return (Optional<T>)optional;
    }
    
    public <V> ImmutableList<V> jImmutable(final Iterable<V> i) {
        return (ImmutableList<V>)ImmutableList.copyOf((java.lang.Iterable)JavaConverters$.MODULE$.asJavaIterableConverter((Iterable)i).asJava());
    }
    
    private Misc$() {
        MODULE$ = this;
        this.forcedModId = (DynamicVariable<Option<String>>)new DynamicVariable((Object)None$.MODULE$);
    }
}
