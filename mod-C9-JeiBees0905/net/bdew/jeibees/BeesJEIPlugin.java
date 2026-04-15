// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees;

import scala.collection.immutable.List$;
import scala.collection.Seq;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.ISubtypeRegistry;
import scala.runtime.BoxedUnit;
import scala.Predef$;
import scala.Function1;
import scala.collection.Iterable$;
import java.util.Collection;
import forestry.api.genetics.AlleleManager;
import scala.collection.JavaConversions$;
import scala.collection.TraversableOnce;
import forestry.api.genetics.ISpeciesRoot;
import scala.collection.immutable.Map;
import net.minecraft.util.ResourceLocation;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
@ScalaSignature(bytes = "\u0006\u0001I4A!\u0001\u0002\u0001\u0013\ti!)Z3t\u0015\u0016K\u0005\u000b\\;hS:T!a\u0001\u0003\u0002\u000f),\u0017NY3fg*\u0011QAB\u0001\u0005E\u0012,wOC\u0001\b\u0003\rqW\r^\u0002\u0001'\r\u0001!B\u0005\t\u0003\u0017Ai\u0011\u0001\u0004\u0006\u0003\u001b9\tA\u0001\\1oO*\tq\"\u0001\u0003kCZ\f\u0017BA\t\r\u0005\u0019y%M[3diB\u00111CG\u0007\u0002))\u0011QCF\u0001\u0004CBL'BA\f\u0019\u0003\rQW-\u001b\u0006\u00023\u0005!Q.\u001a>{\u0013\tYBC\u0001\u0006J\u001b>$\u0007\u000b\\;hS:DQ!\b\u0001\u0005\u0002y\ta\u0001P5oSRtD#A\u0010\u0011\u0005\u0001\u0002Q\"\u0001\u0002\t\u000f\t\u0002!\u0019!C\u0001G\u0005iq-\u001a8fi&\u001c7/\u0013;f[N,\u0012\u0001\n\t\u0004K1rS\"\u0001\u0014\u000b\u0005\u001dB\u0013!C5n[V$\u0018M\u00197f\u0015\tI#&\u0001\u0006d_2dWm\u0019;j_:T\u0011aK\u0001\u0006g\u000e\fG.Y\u0005\u0003[\u0019\u0012A\u0001T5tiB\u0011q\u0006N\u0007\u0002a)\u0011\u0011GM\u0001\u0005kRLGN\u0003\u00024\r\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003kA\u0012\u0001CU3t_V\u00148-\u001a'pG\u0006$\u0018n\u001c8\t\r]\u0002\u0001\u0015!\u0003%\u000399WM\\3uS\u000e\u001c\u0018\n^3ng\u0002BQ!\u000f\u0001\u0005Bi\nAC]3hSN$XM]%uK6\u001cVO\u0019;za\u0016\u001cHCA\u001e@!\taT(D\u0001+\u0013\tq$F\u0001\u0003V]&$\b\"\u0002!9\u0001\u0004\t\u0015aD:vERL\b/\u001a*fO&\u001cHO]=\u0011\u0005M\u0011\u0015BA\"\u0015\u0005AI5+\u001e2usB,'+Z4jgR\u0014\u0018\u0010\u0003\u0005F\u0001!\u0015\r\u0011\"\u0001G\u0003\u001d\u0019wN\u001c4jON,\u0012a\u0012\t\u0005K!S5+\u0003\u0002JM\t\u0019Q*\u00199\u0011\u0005-\u000bV\"\u0001'\u000b\u00055s\u0015\u0001C4f]\u0016$\u0018nY:\u000b\u0005Uy%\"\u0001)\u0002\u0011\u0019|'/Z:uefL!A\u0015'\u0003\u0019%\u001b\u0006/Z2jKN\u0014vn\u001c;\u0011\u0005Q;fB\u0001\u0011V\u0013\t1&!\u0001\u0004D_:4\u0017nZ\u0005\u00031f\u0013!BU8pi\u000e{gNZ5h\u0015\t1&\u0001\u0003\u0005\\\u0001!\u0005\t\u0015)\u0003H\u0003!\u0019wN\u001c4jON\u0004\u0003\"B/\u0001\t\u0003r\u0016A\u0005:fO&\u001cH/\u001a:DCR,wm\u001c:jKN$\"aO0\t\u000b\u0001d\u0006\u0019A1\u0002\u0011I,w-[:uef\u0004\"AY3\u000e\u0003\rT!\u0001\u001a\u000b\u0002\rI,7-\u001b9f\u0013\t17MA\u000eJ%\u0016\u001c\u0017\u000e]3DCR,wm\u001c:z%\u0016<\u0017n\u001d;sCRLwN\u001c\u0005\u0006Q\u0002!\t%[\u0001\te\u0016<\u0017n\u001d;feR\u00111H\u001b\u0005\u0006A\u001e\u0004\ra\u001b\t\u0003'1L!!\u001c\u000b\u0003\u0019%ku\u000e\u001a*fO&\u001cHO]=)\u0005\u0001y\u0007CA\nq\u0013\t\tHCA\u0005K\u000b&\u0003F.^4j]\u0002")
public class BeesJEIPlugin implements IModPlugin
{
    private final List<ResourceLocation> geneticsItems;
    private Map<ISpeciesRoot, Config.RootConfig> configs;
    private volatile boolean bitmap$0;
    
    private Map configs$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.configs = (Map<ISpeciesRoot, Config.RootConfig>)((TraversableOnce)JavaConversions$.MODULE$.collectionAsScalaIterable((Collection)AlleleManager.alleleRegistry.getSpeciesRoot().values()).map((Function1)new BeesJEIPlugin$$anonfun$configs.BeesJEIPlugin$$anonfun$configs$1(this), Iterable$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.configs;
        }
    }
    
    public List<ResourceLocation> geneticsItems() {
        return this.geneticsItems;
    }
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
        this.geneticsItems().foreach((Function1)new BeesJEIPlugin$$anonfun$registerItemSubtypes.BeesJEIPlugin$$anonfun$registerItemSubtypes$1(this, subtypeRegistry));
    }
    
    public Map<ISpeciesRoot, Config.RootConfig> configs() {
        return (Map<ISpeciesRoot, Config.RootConfig>)(this.bitmap$0 ? this.configs : this.configs$lzycompute());
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        final IGuiHelper guiHelper = registry.getJeiHelpers().getGuiHelper();
        this.configs().withFilter((Function1)new BeesJEIPlugin$$anonfun$registerCategories.BeesJEIPlugin$$anonfun$registerCategories$1(this)).foreach((Function1)new BeesJEIPlugin$$anonfun$registerCategories.BeesJEIPlugin$$anonfun$registerCategories$2(this, registry, guiHelper));
    }
    
    public void register(final IModRegistry registry) {
        JEIBees$.MODULE$.logInfo("JEI Plugin initializing", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        this.configs().withFilter((Function1)new BeesJEIPlugin$$anonfun$register.BeesJEIPlugin$$anonfun$register$1(this)).foreach((Function1)new BeesJEIPlugin$$anonfun$register.BeesJEIPlugin$$anonfun$register$2(this, registry));
    }
    
    public BeesJEIPlugin() {
        this.geneticsItems = (List<ResourceLocation>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new ResourceLocation[] { new ResourceLocation("forestry", "bee_larvae_ge"), new ResourceLocation("forestry", "sapling"), new ResourceLocation("forestry", "pollen_fertile"), new ResourceLocation("forestry", "butterfly_ge"), new ResourceLocation("forestry", "caterpillar_ge"), new ResourceLocation("forestry", "cocoon"), new ResourceLocation("forestry", "serum_ge") }));
    }
}
