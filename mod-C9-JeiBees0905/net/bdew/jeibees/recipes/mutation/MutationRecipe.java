// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.recipes.mutation;

import net.bdew.jeibees.gui.LabelCentered;
import net.bdew.jeibees.gui.LabelCentered$;
import scala.collection.immutable.StringOps;
import net.bdew.jeibees.Config$;
import net.bdew.jeibees.gui.RecipeWidget;
import scala.collection.Iterable;
import scala.runtime.BoxesRunTime;
import net.bdew.jeibees.gui.Slot;
import net.bdew.jeibees.gui.LabelHelper$;
import net.bdew.jeibees.misc.GeneticsHelper;
import com.mojang.realmsclient.gui.ChatFormatting;
import scala.Predef;
import net.bdew.jeibees.JEIBees$;
import scala.Function0;
import scala.collection.JavaConversions$;
import scala.Option$;
import scala.reflect.ClassTag;
import scala.reflect.ClassTag$;
import scala.collection.Seq;
import net.bdew.jeibees.misc.GeneticsHelper$;
import scala.Predef$;
import scala.collection.immutable.List$;
import net.bdew.jeibees.misc.ExtendedIngredients;
import scala.collection.immutable.List;
import forestry.api.genetics.IAllele;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.IMutation;
import scala.reflect.ScalaSignature;
import net.bdew.jeibees.gui.BaseRecipe;

@ScalaSignature(bytes = "\u0006\u0001)4A!\u0001\u0002\u0001\u001b\tqQ*\u001e;bi&|gNU3dSB,'BA\u0002\u0005\u0003!iW\u000f^1uS>t'BA\u0003\u0007\u0003\u001d\u0011XmY5qKNT!a\u0002\u0005\u0002\u000f),\u0017NY3fg*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\t\u0001a\u0002\u0005\u0002\u0010%5\t\u0001C\u0003\u0002\u0012\r\u0005\u0019q-^5\n\u0005M\u0001\"A\u0003\"bg\u0016\u0014VmY5qK\"A1\u0001\u0001BC\u0002\u0013\u0005Q#F\u0001\u0017!\t9b$D\u0001\u0019\u0015\tI\"$\u0001\u0005hK:,G/[2t\u0015\tYB$A\u0002ba&T\u0011!H\u0001\tM>\u0014Xm\u001d;ss&\u0011q\u0004\u0007\u0002\n\u00136+H/\u0019;j_:D\u0001\"\t\u0001\u0003\u0002\u0003\u0006IAF\u0001\n[V$\u0018\r^5p]\u0002BQa\t\u0001\u0005\u0002\u0011\na\u0001P5oSRtDCA\u0013(!\t1\u0003!D\u0001\u0003\u0011\u0015\u0019!\u00051\u0001\u0017\u0011\u001dI\u0003A1A\u0005\u0002)\nq\u0001]\u0019ti\u0006\u001c7.F\u0001,!\ta\u0013'D\u0001.\u0015\tqs&\u0001\u0003ji\u0016l'B\u0001\u0019\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u00023[\tI\u0011\n^3n'R\f7m\u001b\u0005\u0007i\u0001\u0001\u000b\u0011B\u0016\u0002\u0011A\f4\u000f^1dW\u0002BqA\u000e\u0001C\u0002\u0013\u0005!&A\u0004qeM$\u0018mY6\t\ra\u0002\u0001\u0015!\u0003,\u0003!\u0001(g\u001d;bG.\u0004\u0003b\u0002\u001e\u0001\u0005\u0004%\tAK\u0001\te\u0016\u001c8\u000b^1dW\"1A\b\u0001Q\u0001\n-\n\u0011B]3t'R\f7m\u001b\u0011\t\u000fy\u0002!\u0019!C\u0001\u007f\u0005Q!/Z:Ta\u0016\u001c\u0017.Z:\u0016\u0003\u0001\u0003\"aF!\n\u0005\tC\"aB%BY2,G.\u001a\u0005\u0007\t\u0002\u0001\u000b\u0011\u0002!\u0002\u0017I,7o\u00159fG&,7\u000f\t\u0005\b\r\u0002\u0011\r\u0011\"\u0001H\u00031\u0011X-];je\u0016lWM\u001c;t+\u0005A\u0005cA%P%:\u0011!*T\u0007\u0002\u0017*\tA*A\u0003tG\u0006d\u0017-\u0003\u0002O\u0017\u00069\u0001/Y2lC\u001e,\u0017B\u0001)R\u0005\u0011a\u0015n\u001d;\u000b\u00059[\u0005CA*Y\u001b\u0005!&BA+W\u0003\u0011a\u0017M\\4\u000b\u0003]\u000bAA[1wC&\u0011\u0011\f\u0016\u0002\u0007'R\u0014\u0018N\\4\t\rm\u0003\u0001\u0015!\u0003I\u00035\u0011X-];je\u0016lWM\u001c;tA!)Q\f\u0001C!=\u000612/\u001a;J]\u001e\u0014X\rZ5f]R\u001cX\t\u001f;f]\u0012,G\r\u0006\u0002`EB\u0011!\nY\u0005\u0003C.\u0013A!\u00168ji\")1\r\u0018a\u0001I\u0006Y\u0011N\\4sK\u0012LWM\u001c;t!\t)\u0007.D\u0001g\u0015\t9g!\u0001\u0003nSN\u001c\u0017BA5g\u0005M)\u0005\u0010^3oI\u0016$\u0017J\\4sK\u0012LWM\u001c;t\u0001")
public class MutationRecipe extends BaseRecipe
{
    private final IMutation mutation;
    private final ItemStack p1stack;
    private final ItemStack p2stack;
    private final ItemStack resStack;
    private final IAllele resSpecies;
    private final List<String> requirements;
    
    public IMutation mutation() {
        return this.mutation;
    }
    
    public ItemStack p1stack() {
        return this.p1stack;
    }
    
    public ItemStack p2stack() {
        return this.p2stack;
    }
    
    public ItemStack resStack() {
        return this.resStack;
    }
    
    public IAllele resSpecies() {
        return this.resSpecies;
    }
    
    public List<String> requirements() {
        return this.requirements;
    }
    
    @Override
    public void setIngredientsExtended(final ExtendedIngredients ingredients) {
        ingredients.setInputLists((scala.collection.immutable.List<scala.collection.immutable.List<Object>>)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new List[] { GeneticsHelper$.MODULE$.getAllItemsFromSpecies(this.mutation().getAllele0()), GeneticsHelper$.MODULE$.getAllItemsFromSpecies(this.mutation().getAllele1()) })), (scala.reflect.ClassTag<Object>)ClassTag$.MODULE$.apply((Class)ItemStack.class));
        ingredients.setOutputs(GeneticsHelper$.MODULE$.getAllItemsFromTemplate(this.mutation().getRoot(), this.mutation().getTemplate()), (scala.reflect.ClassTag<ItemStack>)ClassTag$.MODULE$.apply((Class)ItemStack.class));
    }
    
    private final List liftedTree1$1() {
        List apply = null;
        try {
            (List)Option$.MODULE$.apply((Object)JavaConversions$.MODULE$.collectionAsScalaIterable(this.mutation().getSpecialConditions()).toList()).getOrElse((Function0)new MutationRecipe$$anonfun$liftedTree1$1.MutationRecipe$$anonfun$liftedTree1$1$1(this));
        }
        finally {
            final Throwable t;
            JEIBees$.MODULE$.logErrorException("Exception in getSpecialConditions for mutation %s + %s", t, (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.mutation().getAllele0().getUID(), this.mutation().getAllele1().getUID() }));
            apply = List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { Predef.Predef$any2stringadd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd((Object)ChatFormatting.RED), "[ERROR!]") }));
        }
        return apply;
    }
    
    public MutationRecipe(final IMutation mutation) {
        this.mutation = mutation;
        this.p1stack = GeneticsHelper$.MODULE$.getItemFromSpecies(mutation.getAllele0(), GeneticsHelper.GeneticsHelper$Position$.MODULE$.P1());
        this.p2stack = GeneticsHelper$.MODULE$.getItemFromSpecies(mutation.getAllele1(), GeneticsHelper.GeneticsHelper$Position$.MODULE$.P2());
        this.resStack = GeneticsHelper$.MODULE$.getItemFromTemplate(mutation.getRoot(), mutation.getTemplate(), GeneticsHelper.GeneticsHelper$Position$.MODULE$.RES());
        this.resSpecies = mutation.getTemplate()[mutation.getRoot().getSpeciesChromosomeType().ordinal()];
        this.requirements = (List<String>)this.liftedTree1$1();
        this.addWidgets((Iterable<RecipeWidget>)LabelHelper$.MODULE$.multilineCentered(((Slot)MutationRecipeCategory$.MODULE$.slots().apply((Object)BoxesRunTime.boxToInteger(0))).x() + 9, ((Slot)MutationRecipeCategory$.MODULE$.slots().apply((Object)BoxesRunTime.boxToInteger(0))).y() + 22, LabelHelper$.MODULE$.splitIfNeeded(mutation.getAllele0().getAlleleName(), " "), -1, LabelHelper$.MODULE$.multilineCentered$default$5(), LabelHelper$.MODULE$.multilineCentered$default$6()));
        this.addWidgets((Iterable<RecipeWidget>)LabelHelper$.MODULE$.multilineCentered(((Slot)MutationRecipeCategory$.MODULE$.slots().apply((Object)BoxesRunTime.boxToInteger(1))).x() + 9, ((Slot)MutationRecipeCategory$.MODULE$.slots().apply((Object)BoxesRunTime.boxToInteger(1))).y() + 22, LabelHelper$.MODULE$.splitIfNeeded(mutation.getAllele1().getAlleleName(), " "), -1, LabelHelper$.MODULE$.multilineCentered$default$5(), LabelHelper$.MODULE$.multilineCentered$default$6()));
        this.addWidgets((Iterable<RecipeWidget>)LabelHelper$.MODULE$.multilineCentered(((Slot)MutationRecipeCategory$.MODULE$.slots().apply((Object)BoxesRunTime.boxToInteger(2))).x() + 9, ((Slot)MutationRecipeCategory$.MODULE$.slots().apply((Object)BoxesRunTime.boxToInteger(2))).y() + 22, LabelHelper$.MODULE$.splitIfNeeded(this.resSpecies().getAlleleName(), " "), -1, LabelHelper$.MODULE$.multilineCentered$default$5(), LabelHelper$.MODULE$.multilineCentered$default$6()));
        if (!this.requirements().isEmpty() && Config$.MODULE$.showRequirements()) {
            final int x$1 = 105;
            final int x$2 = 12;
            final String x$3 = new StringOps(Predef$.MODULE$.augmentString("[%.0f%%]")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToFloat(mutation.getBaseChance()) }));
            final int x$4 = 16777215;
            final List x$5 = this.requirements();
            final boolean x$6 = LabelCentered$.MODULE$.$lessinit$greater$default$5();
            this.addWidget(new LabelCentered(x$1, x$2, x$3, x$4, x$6, (List<String>)x$5));
        }
        else {
            this.addWidget(new LabelCentered(105, 12, new StringOps(Predef$.MODULE$.augmentString("%.0f%%")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToFloat(mutation.getBaseChance()) })), 16777215, LabelCentered$.MODULE$.$lessinit$greater$default$5(), LabelCentered$.MODULE$.$lessinit$greater$default$6()));
        }
    }
}
