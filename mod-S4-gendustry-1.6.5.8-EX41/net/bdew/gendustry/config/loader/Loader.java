// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import net.bdew.gendustry.custom.CustomFlowerAlleles$;
import net.bdew.gendustry.custom.CustomHives$;
import scala.collection.immutable.List$;
import forestry.api.recipes.ISqueezerRecipe;
import scala.sys.package$;
import scala.MatchError;
import forestry.api.recipes.IForestryRecipe;
import forestry.api.recipes.ICentrifugeRecipe;
import scala.Some;
import java.util.Map;
import scala.None$;
import scala.Option;
import forestry.api.recipes.RecipeManagers;
import scala.collection.JavaConversions$;
import java.util.HashMap;
import scala.runtime.BoxedUnit;
import net.bdew.lib.recipes.RecipeStatement;
import net.minecraftforge.fluids.FluidRegistry;
import scala.Option$;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.bdew.gendustry.compat.ForestryHelper$;
import net.bdew.lib.recipes.Condition;
import net.bdew.gendustry.custom.CustomHoneyDrop$;
import net.bdew.gendustry.custom.CustomHoneyComb$;
import scala.Function0;
import scala.Function1;
import net.bdew.gendustry.machines.apiary.upgrades.Upgrades$;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.bdew.lib.recipes.RecipeParser;
import net.bdew.lib.recipes.gencfg.GenericConfigLoader;
import net.bdew.lib.recipes.gencfg.GenericConfigLoader$class;
import net.bdew.lib.recipes.gencfg.CfgEntry;
import net.bdew.lib.recipes.gencfg.ConfigSection;
import net.bdew.lib.recipes.ConfigStatement;
import net.bdew.lib.recipes.StackRef;
import net.bdew.lib.recipes.lootlist.LootListLoader$class;
import net.minecraft.item.ItemStack;
import scala.Tuple2;
import net.bdew.lib.recipes.lootlist.EntryLootList;
import scala.collection.immutable.List;
import net.bdew.gendustry.config.Tuning$;
import scala.reflect.ScalaSignature;
import net.bdew.lib.recipes.lootlist.LootListLoader;
import net.bdew.lib.recipes.RecipeLoader;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rc\u0001B\u0001\u0003\u00015\u0011a\u0001T8bI\u0016\u0014(BA\u0002\u0005\u0003\u0019aw.\u00193fe*\u0011QAB\u0001\u0007G>tg-[4\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\t\u0001qa\u0003\b\t\u0003\u001fQi\u0011\u0001\u0005\u0006\u0003#I\tqA]3dSB,7O\u0003\u0002\u0014\u0011\u0005\u0019A.\u001b2\n\u0005U\u0001\"\u0001\u0004*fG&\u0004X\rT8bI\u0016\u0014\bCA\f\u001b\u001b\u0005A\"BA\r\u0011\u0003\u00199WM\\2gO&\u00111\u0004\u0007\u0002\u0014\u000f\u0016tWM]5d\u0007>tg-[4M_\u0006$WM\u001d\t\u0003;\u0001j\u0011A\b\u0006\u0003?A\t\u0001\u0002\\8pi2L7\u000f^\u0005\u0003Cy\u0011a\u0002T8pi2K7\u000f\u001e'pC\u0012,'\u000fC\u0003$\u0001\u0011\u0005A%\u0001\u0004=S:LGO\u0010\u000b\u0002KA\u0011a\u0005A\u0007\u0002\u0005!9\u0001\u0006\u0001b\u0001\n\u0003I\u0013\u0001C2gON#xN]3\u0016\u0003)r!a\u000b\u0017\u000e\u0003\u0011I!!\f\u0003\u0002\rQ+h.\u001b8h\u0011\u0019y\u0003\u0001)A\u0005U\u0005I1MZ4Ti>\u0014X\r\t\u0005\bc\u0001\u0001\r\u0011\"\u00013\u0003%iW\u000f^1uS>t7/F\u00014!\r!4(P\u0007\u0002k)\u0011agN\u0001\nS6lW\u000f^1cY\u0016T!\u0001O\u001d\u0002\u0015\r|G\u000e\\3di&|gNC\u0001;\u0003\u0015\u00198-\u00197b\u0013\taTG\u0001\u0003MSN$\bC\u0001\u0014?\u0013\ty$A\u0001\u0006Sg6+H/\u0019;j_:Dq!\u0011\u0001A\u0002\u0013\u0005!)A\u0007nkR\fG/[8og~#S-\u001d\u000b\u0003\u0007\u001e\u0003\"\u0001R#\u000e\u0003eJ!AR\u001d\u0003\tUs\u0017\u000e\u001e\u0005\b\u0011\u0002\u000b\t\u00111\u00014\u0003\rAH%\r\u0005\u0007\u0015\u0002\u0001\u000b\u0015B\u001a\u0002\u00155,H/\u0019;j_:\u001c\b\u0005C\u0003M\u0001\u0011\u0005S*A\u0005oK^\u0004\u0016M]:feR\ta\n\u0005\u0002\u0010\u001f&\u0011\u0001\u000b\u0005\u0002\r%\u0016\u001c\u0017\u000e]3QCJ\u001cXM\u001d\u0005\u0006%\u0002!\taU\u0001\u001bO\u0016$8i\u001c8de\u0016$Xm\u0015;bG.tunV5mI\u000e\f'\u000f\u001a\u000b\u0004)r\u000b\u0007CA+[\u001b\u00051&BA,Y\u0003\u0011IG/Z7\u000b\u0005eS\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tYfKA\u0005Ji\u0016l7\u000b^1dW\")Q,\u0015a\u0001=\u0006\u0019!/\u001a4\u0011\u0005=y\u0016B\u00011\u0011\u0005!\u0019F/Y2l%\u00164\u0007b\u00022R!\u0003\u0005\raY\u0001\u0004G:$\bC\u0001#e\u0013\t)\u0017HA\u0002J]RDQa\u001a\u0001\u0005B!\f\u0001cZ3u\u0007>t7M]3uKN#\u0018mY6\u0015\u0007QK7\u000eC\u0003kM\u0002\u0007a,A\u0001t\u0011\u001d\u0011g\r%AA\u0002\rDQ!\u001c\u0001\u0005B9\f\u0001C]3t_24XmQ8oI&$\u0018n\u001c8\u0015\u0005=\u0014\bC\u0001#q\u0013\t\t\u0018HA\u0004C_>dW-\u00198\t\u000bMd\u0007\u0019\u0001;\u0002\t\r|g\u000e\u001a\t\u0003\u001fUL!A\u001e\t\u0003\u0013\r{g\u000eZ5uS>t\u0007\"\u0002=\u0001\t\u0003I\u0018\u0001\u0004:fg>dg/\u001a$mk&$Gc\u0001>\u0002\u0006A\u001910!\u0001\u000e\u0003qT!! @\u0002\r\u0019dW/\u001b3t\u0015\ty(\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\u0007\u0005\rAP\u0001\u0006GYVLGm\u0015;bG.DaA[<A\u0002\u0005\u001d\u0001c\u0001\u0014\u0002\n%\u0019\u00111\u0002\u0002\u0003\u0013\u0019cW/\u001b3Ta\u0016\u001c\u0007bBA\b\u0001\u0011\u0005\u0013\u0011C\u0001\u0017aJ|7-Z:t%\u0016\u001c\u0017\u000e]3Ti\u0006$X-\\3oiR\u00191)a\u0005\t\u000f)\fi\u00011\u0001\u0002\u0016A\u0019q\"a\u0006\n\u0007\u0005e\u0001CA\bSK\u000eL\u0007/Z*uCR,W.\u001a8u\u0011\u001d\ti\u0002\u0001C!\u0003?\ta\u0003\u001d:pG\u0016\u001c8oQ8oM&<7\u000b^1uK6,g\u000e\u001e\u000b\u0004\u0007\u0006\u0005\u0002b\u00026\u0002\u001c\u0001\u0007\u00111\u0005\t\u0004\u001f\u0005\u0015\u0012bAA\u0014!\ty1i\u001c8gS\u001e\u001cF/\u0019;f[\u0016tG\u000fC\u0005\u0002,\u0001\t\n\u0011\"\u0001\u0002.\u0005!s-\u001a;D_:\u001c'/\u001a;f'R\f7m\u001b(p/&dGmY1sI\u0012\"WMZ1vYR$#'\u0006\u0002\u00020)\u001a1-!\r,\u0005\u0005M\u0002\u0003BA\u001b\u0003\u007fi!!a\u000e\u000b\t\u0005e\u00121H\u0001\nk:\u001c\u0007.Z2lK\u0012T1!!\u0010:\u0003)\tgN\\8uCRLwN\\\u0005\u0005\u0003\u0003\n9DA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016\u0004")
public class Loader extends RecipeLoader implements LootListLoader
{
    private final Tuning$ cfgStore;
    private List<RsMutation> mutations;
    
    public List<Tuple2<Object, ItemStack>> resolveLootList(final EntryLootList entry) {
        return (List<Tuple2<Object, ItemStack>>)LootListLoader$class.resolveLootList((LootListLoader)this, entry);
    }
    
    public List<Tuple2<Object, ItemStack>> resolveLootList(final List<Tuple2<Object, StackRef>> list) {
        return (List<Tuple2<Object, ItemStack>>)LootListLoader$class.resolveLootList((LootListLoader)this, (List)list);
    }
    
    public void processConfigStatement(final ConfigSection section, final CfgEntry s) {
        GenericConfigLoader$class.processConfigStatement((GenericConfigLoader)this, section, s);
    }
    
    public void processConfigBlock(final ConfigSection view, final List<CfgEntry> block) {
        GenericConfigLoader$class.processConfigBlock((GenericConfigLoader)this, view, (List)block);
    }
    
    public Tuning$ cfgStore() {
        return this.cfgStore;
    }
    
    public List<RsMutation> mutations() {
        return this.mutations;
    }
    
    public void mutations_$eq(final List<RsMutation> x$1) {
        this.mutations = x$1;
    }
    
    public RecipeParser newParser() {
        return new Parser();
    }
    
    public ItemStack getConcreteStackNoWildcard(final StackRef ref, final int cnt) {
        final ItemStack resolved = this.getConcreteStack(ref, cnt);
        if (resolved.func_77952_i() == 32767) {
            resolved.func_77964_b(0);
            Gendustry$.MODULE$.logDebug("meta/damage is unset in %s, defaulting to 0", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { ref }));
        }
        return resolved;
    }
    
    public ItemStack getConcreteStack(final StackRef s, final int cnt) {
        if (s instanceof StackApiaryUpgrade) {
            final String name = ((StackApiaryUpgrade)s).name();
            if (name != null) {
                final String s2 = name;
                return (ItemStack)Upgrades$.MODULE$.map().find((Function1)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$1(this, s2)).map((Function1)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$2(this, cnt)).getOrElse((Function0)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$3(this, s2));
            }
        }
        if (s instanceof StackHoneyComb) {
            final String name2 = ((StackHoneyComb)s).name();
            if (name2 != null) {
                final String s3 = name2;
                return (ItemStack)CustomHoneyComb$.MODULE$.data().find((Function1)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$4(this, s3)).map((Function1)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$5(this, cnt)).getOrElse((Function0)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$6(this, s3));
            }
        }
        if (s instanceof StackHoneyDrop) {
            final String name3 = ((StackHoneyDrop)s).name();
            if (name3 != null) {
                final String s4 = name3;
                return (ItemStack)CustomHoneyDrop$.MODULE$.data().find((Function1)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$7(this, s4)).map((Function1)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$8(this, cnt)).getOrElse((Function0)new Loader$$anonfun$getConcreteStack.Loader$$anonfun$getConcreteStack$9(this, s4));
            }
        }
        return super.getConcreteStack(s, cnt);
    }
    
    public int getConcreteStackNoWildcard$default$2() {
        return 1;
    }
    
    public boolean resolveCondition(final Condition cond) {
        boolean b;
        if (cond instanceof CndHaveRoot) {
            final String root = ((CndHaveRoot)cond).name();
            b = ForestryHelper$.MODULE$.haveRoot(root);
        }
        else {
            b = super.resolveCondition(cond);
        }
        return b;
    }
    
    public FluidStack resolveFluid(final FluidSpec s) {
        return new FluidStack((Fluid)Option$.MODULE$.apply((Object)FluidRegistry.getFluid(s.id())).getOrElse((Function0)new Loader$$anonfun$resolveFluid.Loader$$anonfun$resolveFluid$1(this, s)), s.amount());
    }
    
    public void processRecipeStatement(final RecipeStatement s) {
        if (s instanceof RsMutagen) {
            final RsMutagen rsMutagen = (RsMutagen)s;
            final StackRef st = rsMutagen.st();
            final int mb = rsMutagen.mb();
            this.getAllConcreteStacks(st, this.getAllConcreteStacks$default$2()).foreach((Function1)new Loader$$anonfun$processRecipeStatement.Loader$$anonfun$processRecipeStatement$1(this, mb));
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else if (s instanceof RsLiquidDNA) {
            final RsLiquidDNA rsLiquidDNA = (RsLiquidDNA)s;
            final StackRef st2 = rsLiquidDNA.st();
            final int mb2 = rsLiquidDNA.mb();
            this.getAllConcreteStacks(st2, this.getAllConcreteStacks$default$2()).foreach((Function1)new Loader$$anonfun$processRecipeStatement.Loader$$anonfun$processRecipeStatement$2(this, mb2));
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
        else if (s instanceof RsProtein) {
            final RsProtein rsProtein = (RsProtein)s;
            final StackRef st3 = rsProtein.st();
            final int mb3 = rsProtein.mb();
            this.getAllConcreteStacks(st3, this.getAllConcreteStacks$default$2()).foreach((Function1)new Loader$$anonfun$processRecipeStatement.Loader$$anonfun$processRecipeStatement$3(this, mb3));
            final BoxedUnit unit3 = BoxedUnit.UNIT;
        }
        else if (s instanceof RsCentrifuge) {
            final RsCentrifuge rsCentrifuge = (RsCentrifuge)s;
            final StackRef stack = rsCentrifuge.st();
            final List out = rsCentrifuge.out();
            final int time = rsCentrifuge.time();
            final RecipeMode mode = rsCentrifuge.mode();
            Gendustry$.MODULE$.logDebug("Adding centrifuge recipe: %s => %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { stack, out }));
            final HashMap outStacks = new HashMap();
            this.resolveLootList((List<Tuple2<Object, StackRef>>)out).foreach((Function1)new Loader$$anonfun$processRecipeStatement.Loader$$anonfun$processRecipeStatement$4(this, outStacks));
            final ItemStack inStack = this.getConcreteStackNoWildcard(stack, this.getConcreteStackNoWildcard$default$2());
            final Option existingRecipeOpt = JavaConversions$.MODULE$.collectionAsScalaIterable(RecipeManagers.centrifugeManager.recipes()).find((Function1)new Loader$$anonfun.Loader$$anonfun$1(this, inStack));
            final Tuple2 tuple2 = new Tuple2((Object)mode, (Object)existingRecipeOpt);
            Label_0923: {
                if (tuple2 != null) {
                    final RecipeMode recipeMode = (RecipeMode)tuple2._1();
                    final Option option = (Option)tuple2._2();
                    if (RecipeModeNew$.MODULE$.equals(recipeMode) && None$.MODULE$.equals(option)) {
                        RecipeManagers.centrifugeManager.addRecipe(time, inStack, (Map)outStacks);
                        Gendustry$.MODULE$.logDebug("Registering new recipe", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                        final BoxedUnit unit4 = BoxedUnit.UNIT;
                        break Label_0923;
                    }
                }
                if (tuple2 != null) {
                    final RecipeMode recipeMode2 = (RecipeMode)tuple2._1();
                    final Option option2 = (Option)tuple2._2();
                    if (RecipeModeNew$.MODULE$.equals(recipeMode2) && option2 instanceof Some) {
                        Gendustry$.MODULE$.logWarn("Tried to add new centrifuge recipe for item that already had existing recipe: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { inStack }));
                        final BoxedUnit unit5 = BoxedUnit.UNIT;
                        break Label_0923;
                    }
                }
                if (tuple2 != null) {
                    final RecipeMode recipeMode3 = (RecipeMode)tuple2._1();
                    final Option option3 = (Option)tuple2._2();
                    if (RecipeModeReplace$.MODULE$.equals(recipeMode3) && None$.MODULE$.equals(option3)) {
                        Gendustry$.MODULE$.logWarn("Tried to replace centrifuge recipe for item that didn't have existing recipe: %s, adding regardless", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { inStack }));
                        RecipeManagers.centrifugeManager.addRecipe(time, inStack, (Map)outStacks);
                        final BoxedUnit unit6 = BoxedUnit.UNIT;
                        break Label_0923;
                    }
                }
                if (tuple2 != null) {
                    final RecipeMode recipeMode4 = (RecipeMode)tuple2._1();
                    final Option option4 = (Option)tuple2._2();
                    if (RecipeModeExtend$.MODULE$.equals(recipeMode4) && None$.MODULE$.equals(option4)) {
                        Gendustry$.MODULE$.logWarn("Tried to extend centrifuge recipe for item that didn't have existing recipe: %s, adding as a new recipe", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { inStack }));
                        RecipeManagers.centrifugeManager.addRecipe(time, inStack, (Map)outStacks);
                        final BoxedUnit unit7 = BoxedUnit.UNIT;
                        break Label_0923;
                    }
                }
                if (tuple2 != null) {
                    final RecipeMode recipeMode5 = (RecipeMode)tuple2._1();
                    final Option option5 = (Option)tuple2._2();
                    if (RecipeModeReplace$.MODULE$.equals(recipeMode5) && option5 instanceof Some) {
                        final ICentrifugeRecipe existingRecipe = (ICentrifugeRecipe)((Some)option5).x();
                        RecipeManagers.centrifugeManager.removeRecipe((IForestryRecipe)existingRecipe);
                        RecipeManagers.centrifugeManager.addRecipe(time, inStack, (Map)outStacks);
                        Gendustry$.MODULE$.logDebug("Replacing existing recipe", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                        final BoxedUnit unit8 = BoxedUnit.UNIT;
                        break Label_0923;
                    }
                }
                if (tuple2 != null) {
                    final RecipeMode recipeMode6 = (RecipeMode)tuple2._1();
                    final Option option6 = (Option)tuple2._2();
                    if (RecipeModeExtend$.MODULE$.equals(recipeMode6) && option6 instanceof Some) {
                        final ICentrifugeRecipe existingRecipe2 = (ICentrifugeRecipe)((Some)option6).x();
                        RecipeManagers.centrifugeManager.removeRecipe((IForestryRecipe)existingRecipe2);
                        outStacks.putAll(existingRecipe2.getAllProducts());
                        RecipeManagers.centrifugeManager.addRecipe(existingRecipe2.getProcessingTime(), inStack, (Map)outStacks);
                        Gendustry$.MODULE$.logDebug("Extending existing recipe", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                        final BoxedUnit unit9 = BoxedUnit.UNIT;
                        break Label_0923;
                    }
                }
                throw new MatchError((Object)tuple2);
            }
            Gendustry$.MODULE$.logDebug("Done %s -> %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { inStack, outStacks }));
            final BoxedUnit unit10 = BoxedUnit.UNIT;
        }
        else if (s instanceof RsSqueezer) {
            final RsSqueezer rsSqueezer = (RsSqueezer)s;
            final StackRef in = rsSqueezer.st();
            final FluidSpec fluid = rsSqueezer.fluid();
            final int time2 = rsSqueezer.time();
            final StackRef out2 = rsSqueezer.remnants();
            final int chance = rsSqueezer.chance();
            final RecipeMode mode2 = rsSqueezer.mode();
            Gendustry$.MODULE$.logDebug("Adding squeezer recipe: %s => %s + %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { in, fluid, out2 }));
            final ItemStack inStack2 = this.getConcreteStackNoWildcard(in, this.getConcreteStackNoWildcard$default$2());
            final ItemStack outStack = (out2 == null) ? ItemStack.field_190927_a : this.getConcreteStackNoWildcard(out2, this.getConcreteStackNoWildcard$default$2());
            final FluidStack outFluid = this.resolveFluid(fluid);
            final Option existingRecipeOpt2 = JavaConversions$.MODULE$.collectionAsScalaIterable(RecipeManagers.squeezerManager.recipes()).find((Function1)new Loader$$anonfun.Loader$$anonfun$2(this, inStack2));
            final Tuple2 tuple3 = new Tuple2((Object)mode2, (Object)existingRecipeOpt2);
            if (tuple3 != null && RecipeModeExtend$.MODULE$.equals(tuple3._1())) {
                throw package$.MODULE$.error("Extend mode shouldn't be used for squeezer");
            }
            Label_1561: {
                if (tuple3 != null) {
                    final RecipeMode recipeMode7 = (RecipeMode)tuple3._1();
                    final Option option7 = (Option)tuple3._2();
                    if (RecipeModeNew$.MODULE$.equals(recipeMode7) && None$.MODULE$.equals(option7)) {
                        RecipeManagers.squeezerManager.addRecipe(time2, inStack2, outFluid, outStack, chance);
                        Gendustry$.MODULE$.logDebug("Registering new recipe", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                        final BoxedUnit unit11 = BoxedUnit.UNIT;
                        break Label_1561;
                    }
                }
                if (tuple3 != null) {
                    final RecipeMode recipeMode8 = (RecipeMode)tuple3._1();
                    final Option option8 = (Option)tuple3._2();
                    if (RecipeModeNew$.MODULE$.equals(recipeMode8) && option8 instanceof Some) {
                        Gendustry$.MODULE$.logWarn("Tried to add new squeezer recipe for item that already had existing recipe: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { inStack2 }));
                        final BoxedUnit unit12 = BoxedUnit.UNIT;
                        break Label_1561;
                    }
                }
                if (tuple3 != null) {
                    final RecipeMode recipeMode9 = (RecipeMode)tuple3._1();
                    final Option option9 = (Option)tuple3._2();
                    if (RecipeModeReplace$.MODULE$.equals(recipeMode9) && None$.MODULE$.equals(option9)) {
                        Gendustry$.MODULE$.logWarn("Tried to replace squeezer recipe for item that didn't have existing recipe: %s, adding regardless", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { inStack2 }));
                        RecipeManagers.squeezerManager.addRecipe(time2, inStack2, outFluid, outStack, chance);
                        final BoxedUnit unit13 = BoxedUnit.UNIT;
                        break Label_1561;
                    }
                }
                if (tuple3 != null) {
                    final RecipeMode recipeMode10 = (RecipeMode)tuple3._1();
                    final Option option10 = (Option)tuple3._2();
                    if (RecipeModeReplace$.MODULE$.equals(recipeMode10) && option10 instanceof Some) {
                        final ISqueezerRecipe existingRecipe3 = (ISqueezerRecipe)((Some)option10).x();
                        RecipeManagers.squeezerManager.removeRecipe((IForestryRecipe)existingRecipe3);
                        RecipeManagers.squeezerManager.addRecipe(time2, inStack2, outFluid, outStack, chance);
                        Gendustry$.MODULE$.logDebug("Replacing existing recipe", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                        final BoxedUnit unit14 = BoxedUnit.UNIT;
                        break Label_1561;
                    }
                }
                throw new MatchError((Object)tuple3);
            }
            Gendustry$.MODULE$.logDebug("Done %s -> %s + %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { inStack2, outStack, outFluid }));
            final BoxedUnit unit15 = BoxedUnit.UNIT;
        }
        else if (s instanceof RsMutation) {
            this.mutations_$eq((List<RsMutation>)this.mutations().$plus$colon((Object)s, List$.MODULE$.canBuildFrom()));
            final BoxedUnit unit16 = BoxedUnit.UNIT;
        }
        else {
            super.processRecipeStatement(s);
            final BoxedUnit unit17 = BoxedUnit.UNIT;
        }
    }
    
    public void processConfigStatement(final ConfigStatement s) {
        if (s instanceof CSHiveDefinition) {
            CustomHives$.MODULE$.registerHiveDefinition((CSHiveDefinition)s);
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else if (s instanceof CSFlowerAllele) {
            CustomFlowerAlleles$.MODULE$.addDefinition((CSFlowerAllele)s);
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
        else {
            GenericConfigLoader$class.processConfigStatement((GenericConfigLoader)this, s);
            final BoxedUnit unit3 = BoxedUnit.UNIT;
        }
    }
    
    public Loader() {
        GenericConfigLoader$class.$init$((GenericConfigLoader)this);
        LootListLoader$class.$init$((LootListLoader)this);
        this.cfgStore = Tuning$.MODULE$;
        this.mutations = (List<RsMutation>)List$.MODULE$.empty();
    }
}
