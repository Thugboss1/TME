// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.recipes.produce;

import scala.MatchError;
import scala.collection.GenIterable;
import scala.collection.TraversableLike;
import net.bdew.jeibees.gui.RecipeWidget;
import scala.collection.Iterable;
import net.bdew.jeibees.gui.LabelHelper$;
import net.bdew.jeibees.misc.GeneticsHelper;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import scala.collection.mutable.StringBuilder;
import net.bdew.jeibees.misc.ItemHelper$;
import scala.collection.GenTraversableOnce;
import scala.Function1;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.collection.Seq;
import net.bdew.jeibees.misc.GeneticsHelper$;
import scala.Predef$;
import scala.collection.immutable.List$;
import net.bdew.jeibees.misc.ExtendedIngredients;
import scala.collection.immutable.List;
import net.minecraft.item.ItemStack;
import scala.collection.immutable.Map;
import scala.Tuple2;
import forestry.api.genetics.IAlleleSpecies;
import scala.reflect.ScalaSignature;
import net.bdew.jeibees.gui.BaseRecipe;

@ScalaSignature(bytes = "\u0006\u0001Y4A!\u0001\u0002\u0001\u001b\ti\u0001K]8ek\u000e,'+Z2ja\u0016T!a\u0001\u0003\u0002\u000fA\u0014x\u000eZ;dK*\u0011QAB\u0001\be\u0016\u001c\u0017\u000e]3t\u0015\t9\u0001\"A\u0004kK&\u0014W-Z:\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0003\u00019\u0001\"a\u0004\n\u000e\u0003AQ!!\u0005\u0004\u0002\u0007\u001d,\u0018.\u0003\u0002\u0014!\tQ!)Y:f%\u0016\u001c\u0017\u000e]3\t\u0011U\u0001!Q1A\u0005\u0002Y\tqa\u001d9fG&,7/F\u0001\u0018!\tAr$D\u0001\u001a\u0015\tQ2$\u0001\u0005hK:,G/[2t\u0015\taR$A\u0002ba&T\u0011AH\u0001\tM>\u0014Xm\u001d;ss&\u0011\u0001%\u0007\u0002\u000f\u0013\u0006cG.\u001a7f'B,7-[3t\u0011!\u0011\u0003A!A!\u0002\u00139\u0012\u0001C:qK\u000eLWm\u001d\u0011\t\u000b\u0011\u0002A\u0011A\u0013\u0002\rqJg.\u001b;?)\t1\u0003\u0006\u0005\u0002(\u00015\t!\u0001C\u0003\u0016G\u0001\u0007q\u0003\u0003\u0006+\u0001A\u0005\t1!Q\u0001\n-\n1\u0001\u001f\u00132!\u0011as&M\u0019\u000e\u00035R\u0011AL\u0001\u0006g\u000e\fG.Y\u0005\u0003a5\u0012a\u0001V;qY\u0016\u0014\u0004\u0003\u0002\u001a6q\u0001s!\u0001L\u001a\n\u0005Qj\u0013A\u0002)sK\u0012,g-\u0003\u00027o\t\u0019Q*\u00199\u000b\u0005Qj\u0003CA\u001d?\u001b\u0005Q$BA\u001e=\u0003\u0011IG/Z7\u000b\u0005uR\u0011!C7j]\u0016\u001c'/\u00194u\u0013\ty$HA\u0005Ji\u0016l7\u000b^1dWB\u0011A&Q\u0005\u0003\u00056\u0012QA\u00127pCRDqa\u0001\u0001C\u0002\u0013\u0005A)F\u00012\u0011\u00191\u0005\u0001)A\u0005c\u0005A\u0001O]8ek\u000e,\u0007\u0005C\u0004I\u0001\t\u0007I\u0011\u0001#\u0002\u0013M\u0004XmY5bYRL\bB\u0002&\u0001A\u0003%\u0011'\u0001\u0006ta\u0016\u001c\u0017.\u00197us\u0002Bq\u0001\u0014\u0001C\u0002\u0013\u0005Q*\u0001\tqe>$WoY3TC:LG/\u001b>fIV\ta\nE\u0002P)Zk\u0011\u0001\u0015\u0006\u0003#J\u000b\u0011\"[7nkR\f'\r\\3\u000b\u0005Mk\u0013AC2pY2,7\r^5p]&\u0011Q\u000b\u0015\u0002\u0005\u0019&\u001cH\u000f\u0005\u0003-_a\u0002\u0005B\u0002-\u0001A\u0003%a*A\tqe>$WoY3TC:LG/\u001b>fI\u0002BqA\u0017\u0001C\u0002\u0013\u0005Q*\u0001\nta\u0016\u001c\u0017.\u00197usN\u000bg.\u001b;ju\u0016$\u0007B\u0002/\u0001A\u0003%a*A\nta\u0016\u001c\u0017.\u00197usN\u000bg.\u001b;ju\u0016$\u0007\u0005C\u0003_\u0001\u0011\u0005q,A\u0006iCN\u0004&o\u001c3vGR\u001cX#\u00011\u0011\u00051\n\u0017B\u00012.\u0005\u001d\u0011un\u001c7fC:Dq\u0001\u001a\u0001C\u0002\u0013\u0005Q-A\u0003j]B,H/F\u00019\u0011\u00199\u0007\u0001)A\u0005q\u00051\u0011N\u001c9vi\u0002BQ!\u001b\u0001\u0005B)\fac]3u\u0013:<'/\u001a3jK:$8/\u0012=uK:$W\r\u001a\u000b\u0003W:\u0004\"\u0001\f7\n\u00055l#\u0001B+oSRDQa\u001c5A\u0002A\f1\"\u001b8he\u0016$\u0017.\u001a8ugB\u0011\u0011\u000f^\u0007\u0002e*\u00111OB\u0001\u0005[&\u001c8-\u0003\u0002ve\n\u0019R\t\u001f;f]\u0012,G-\u00138he\u0016$\u0017.\u001a8ug\u0002")
public class ProduceRecipe extends BaseRecipe
{
    private final IAlleleSpecies species;
    private final /* synthetic */ Tuple2 x$1;
    private final Map<ItemStack, Object> produce;
    private final Map<ItemStack, Object> specialty;
    private final List<Tuple2<ItemStack, Object>> produceSanitized;
    private final List<Tuple2<ItemStack, Object>> specialtySanitized;
    private final ItemStack input;
    
    public IAlleleSpecies species() {
        return this.species;
    }
    
    public Map<ItemStack, Object> produce() {
        return this.produce;
    }
    
    public Map<ItemStack, Object> specialty() {
        return this.specialty;
    }
    
    public List<Tuple2<ItemStack, Object>> produceSanitized() {
        return this.produceSanitized;
    }
    
    public List<Tuple2<ItemStack, Object>> specialtySanitized() {
        return this.specialtySanitized;
    }
    
    public boolean hasProducts() {
        return this.produce().nonEmpty() || this.specialty().nonEmpty();
    }
    
    public ItemStack input() {
        return this.input;
    }
    
    @Override
    public void setIngredientsExtended(final ExtendedIngredients ingredients) {
        ingredients.setInputLists((scala.collection.immutable.List<scala.collection.immutable.List<Object>>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new List[] { GeneticsHelper$.MODULE$.getAllItemsFromSpecies(this.species()) })), (scala.reflect.ClassTag<Object>)ClassTag$.MODULE$.apply((Class)ItemStack.class));
        ingredients.setOutputs((scala.collection.immutable.List<Object>)((List)this.produceSanitized().map((Function1)new ProduceRecipe$$anonfun$setIngredientsExtended.ProduceRecipe$$anonfun$setIngredientsExtended$1(this), List$.MODULE$.canBuildFrom())).$plus$plus((GenTraversableOnce)this.specialtySanitized().map((Function1)new ProduceRecipe$$anonfun$setIngredientsExtended.ProduceRecipe$$anonfun$setIngredientsExtended$2(this), List$.MODULE$.canBuildFrom()), List$.MODULE$.canBuildFrom()), (scala.reflect.ClassTag<Object>)ClassTag$.MODULE$.apply((Class)ItemStack.class));
    }
    
    public ProduceRecipe(final IAlleleSpecies species) {
        this.species = species;
        final Tuple2<Map<ItemStack, Object>, Map<ItemStack, Object>> produceAndSpecialty = GeneticsHelper$.MODULE$.getProduceAndSpecialty(species);
        if (produceAndSpecialty != null) {
            final Map produce = (Map)produceAndSpecialty._1();
            final Map specialty = (Map)produceAndSpecialty._2();
            this.x$1 = new Tuple2((Object)produce, (Object)specialty);
            this.produce = (Map<ItemStack, Object>)this.x$1._1();
            this.specialty = (Map<ItemStack, Object>)this.x$1._2();
            this.produceSanitized = (List<Tuple2<ItemStack, Object>>)ItemHelper$.MODULE$.mergeStacks(ItemHelper$.MODULE$.sanitizeDrops(this.produce(), new StringBuilder().append((Object)species.getUID()).append((Object)" drops").toString())).toList().sortBy((Function1)new Serializable(this) {
                public final float apply(final Tuple2<ItemStack, Object> x$2) {
                    return -BoxesRunTime.unboxToFloat(x$2._2());
                }
            }, (Ordering)Ordering.Ordering$Float$.MODULE$);
            this.specialtySanitized = (List<Tuple2<ItemStack, Object>>)ItemHelper$.MODULE$.mergeStacks(ItemHelper$.MODULE$.sanitizeDrops(this.specialty(), new StringBuilder().append((Object)species.getUID()).append((Object)" specialty").toString())).toList().sortBy((Function1)new Serializable(this) {
                public final float apply(final Tuple2<ItemStack, Object> x$3) {
                    return -BoxesRunTime.unboxToFloat(x$3._2());
                }
            }, (Ordering)Ordering.Ordering$Float$.MODULE$);
            this.input = GeneticsHelper$.MODULE$.getItemFromSpecies(species, GeneticsHelper.GeneticsHelper$Position$.MODULE$.P1());
            this.addWidgets((Iterable<RecipeWidget>)LabelHelper$.MODULE$.multilineCentered(ProduceRecipeCategory$.MODULE$.inputSlot().x() + 9, ProduceRecipeCategory$.MODULE$.inputSlot().y() + 22, LabelHelper$.MODULE$.splitIfNeeded(species.getAlleleName(), " "), -1, LabelHelper$.MODULE$.multilineCentered$default$5(), LabelHelper$.MODULE$.multilineCentered$default$6()));
            ((TraversableLike)this.produceSanitized().take(3).zip((GenIterable)ProduceRecipeCategory$.MODULE$.produceSlots(), List$.MODULE$.canBuildFrom())).withFilter((Function1)new ProduceRecipe$$anonfun.ProduceRecipe$$anonfun$3(this)).foreach((Function1)new ProduceRecipe$$anonfun.ProduceRecipe$$anonfun$4(this));
            ((TraversableLike)this.specialtySanitized().take(3).zip((GenIterable)ProduceRecipeCategory$.MODULE$.specialtySlots(), List$.MODULE$.canBuildFrom())).withFilter((Function1)new ProduceRecipe$$anonfun.ProduceRecipe$$anonfun$5(this)).foreach((Function1)new ProduceRecipe$$anonfun.ProduceRecipe$$anonfun$6(this));
            return;
        }
        throw new MatchError((Object)produceAndSpecialty);
    }
}
