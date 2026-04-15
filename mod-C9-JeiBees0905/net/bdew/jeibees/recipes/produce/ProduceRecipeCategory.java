// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.recipes.produce;

import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.gui.IGuiItemStackGroup;
import scala.Function1;
import scala.collection.GenIterable;
import scala.collection.immutable.List$;
import scala.collection.IterableLike;
import scala.collection.TraversableLike;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.resources.I18n;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxedUnit;
import net.bdew.jeibees.gui.Slot;
import scala.collection.immutable.List;
import net.bdew.jeibees.misc.ItemStackDrawable;
import mezz.jei.api.gui.IDrawableStatic;
import net.minecraft.item.ItemStack;
import forestry.api.genetics.ISpeciesRoot;
import scala.reflect.ScalaSignature;
import mezz.jei.api.recipe.IRecipeCategory;

@ScalaSignature(bytes = "\u0006\u0001\u0005uc\u0001B\u0001\u0003\u00015\u0011Q\u0003\u0015:pIV\u001cWMU3dSB,7)\u0019;fO>\u0014\u0018P\u0003\u0002\u0004\t\u00059\u0001O]8ek\u000e,'BA\u0003\u0007\u0003\u001d\u0011XmY5qKNT!a\u0002\u0005\u0002\u000f),\u0017NY3fg*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\r\u0001aB\u0006\t\u0003\u001fQi\u0011\u0001\u0005\u0006\u0003#I\tA\u0001\\1oO*\t1#\u0001\u0003kCZ\f\u0017BA\u000b\u0011\u0005\u0019y%M[3diB\u0019q\u0003\t\u0012\u000e\u0003aQ!!\u0007\u000e\u0002\rI,7-\u001b9f\u0015\tYB$A\u0002ba&T!!\b\u0010\u0002\u0007),\u0017NC\u0001 \u0003\u0011iWM\u001f>\n\u0005\u0005B\"aD%SK\u000eL\u0007/Z\"bi\u0016<wN]=\u0011\u0005\r\"S\"\u0001\u0002\n\u0005\u0015\u0012!!\u0004)s_\u0012,8-\u001a*fG&\u0004X\r\u0003\u0005(\u0001\t\u0005\t\u0015!\u0003)\u0003\u0011\u0011xn\u001c;\u0011\u0005%zS\"\u0001\u0016\u000b\u0005-b\u0013\u0001C4f]\u0016$\u0018nY:\u000b\u0005mi#\"\u0001\u0018\u0002\u0011\u0019|'/Z:uefL!\u0001\r\u0016\u0003\u0019%\u001b\u0006/Z2jKN\u0014vn\u001c;\t\u0011I\u0002!\u0011!Q\u0001\nM\n\u0011bZ;j\u0011\u0016d\u0007/\u001a:\u0011\u0005Q*T\"\u0001\u000e\n\u0005YR\"AC%Hk&DU\r\u001c9fe\"A\u0001\b\u0001B\u0001B\u0003%\u0011(\u0001\u0003jG>t\u0007C\u0001\u001e@\u001b\u0005Y$B\u0001\u001f>\u0003\u0011IG/Z7\u000b\u0005yR\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u00015HA\u0005Ji\u0016l7\u000b^1dW\")!\t\u0001C\u0001\u0007\u00061A(\u001b8jiz\"B\u0001R#G\u000fB\u00111\u0005\u0001\u0005\u0006O\u0005\u0003\r\u0001\u000b\u0005\u0006e\u0005\u0003\ra\r\u0005\u0006q\u0005\u0003\r!\u000f\u0005\b\u0013\u0002\u0011\r\u0011\"\u0001K\u0003)\u0011\u0017mY6he>,h\u000eZ\u000b\u0002\u0017B\u0011AjT\u0007\u0002\u001b*\u0011aJG\u0001\u0004OVL\u0017B\u0001)N\u0005=IEI]1xC\ndWm\u0015;bi&\u001c\u0007B\u0002*\u0001A\u0003%1*A\u0006cC\u000e\\wM]8v]\u0012\u0004\u0003\"\u0002+\u0001\t\u0003*\u0016AB4fiVKG\rF\u0001W!\tyq+\u0003\u0002Y!\t11\u000b\u001e:j]\u001eDQA\u0017\u0001\u0005BU\u000b\u0001bZ3u)&$H.\u001a\u0005\u00069\u0002!\t%X\u0001\u000eO\u0016$()Y2lOJ|WO\u001c3\u0015\u0003-CQa\u0018\u0001\u0005B\u0001\f!bZ3u\u001b>$g*Y7f)\u0005\t\u0007C\u00012i\u001d\t\u0019g-D\u0001e\u0015\u0005)\u0017!B:dC2\f\u0017BA4e\u0003\u0019\u0001&/\u001a3fM&\u0011\u0001,\u001b\u0006\u0003O\u0012D\u0001b\u001b\u0001\t\u0006\u0004%\t\u0005\\\u0001\bO\u0016$\u0018jY8o+\u0005i\u0007C\u00018r\u001b\u0005y'B\u00019\u0007\u0003\u0011i\u0017n]2\n\u0005I|'!E%uK6\u001cF/Y2l\tJ\fw/\u00192mK\"AA\u000f\u0001E\u0001B\u0003&Q.\u0001\u0005hKRL5m\u001c8!\u0011\u00151\b\u0001\"\u0011x\u0003%\u0019X\r\u001e*fG&\u0004X\r\u0006\u0004yw\u0006\u0005\u0011Q\u0001\t\u0003GfL!A\u001f3\u0003\tUs\u0017\u000e\u001e\u0005\u0006yV\u0004\r!`\u0001\re\u0016\u001c\u0017\u000e]3MCf|W\u000f\u001e\t\u0003\u0019zL!a`'\u0003\u001b%\u0013VmY5qK2\u000b\u0017p\\;u\u0011\u0019\t\u0019!\u001ea\u0001E\u0005i!/Z2ja\u0016<&/\u00199qKJDq!a\u0002v\u0001\u0004\tI!A\u0006j]\u001e\u0014X\rZ5f]R\u001c\b\u0003BA\u0006\u0003\u001fi!!!\u0004\u000b\u0007\u0005\u001d!$\u0003\u0003\u0002\u0012\u00055!\u0001D%J]\u001e\u0014X\rZ5f]R\u001cxaBA\u000b\u0005!\u0005\u0011qC\u0001\u0016!J|G-^2f%\u0016\u001c\u0017\u000e]3DCR,wm\u001c:z!\r\u0019\u0013\u0011\u0004\u0004\u0007\u0003\tA\t!a\u0007\u0014\t\u0005e\u0011Q\u0004\t\u0004G\u0006}\u0011bAA\u0011I\n1\u0011I\\=SK\u001aDqAQA\r\t\u0003\t)\u0003\u0006\u0002\u0002\u0018!Q\u0011\u0011FA\r\u0005\u0004%\t!a\u000b\u0002\u0013%t\u0007/\u001e;TY>$XCAA\u0017!\u0011\ty#a\r\u000e\u0005\u0005E\"B\u0001(\u0007\u0013\u0011\t)$!\r\u0003\tMcw\u000e\u001e\u0005\n\u0003s\tI\u0002)A\u0005\u0003[\t!\"\u001b8qkR\u001cFn\u001c;!\u0011)\ti$!\u0007C\u0002\u0013\u0005\u0011qH\u0001\raJ|G-^2f'2|Go]\u000b\u0003\u0003\u0003\u0002b!a\u0011\u0002N\u00055RBAA#\u0015\u0011\t9%!\u0013\u0002\u0013%lW.\u001e;bE2,'bAA&I\u0006Q1m\u001c7mK\u000e$\u0018n\u001c8\n\t\u0005=\u0013Q\t\u0002\u0005\u0019&\u001cH\u000fC\u0005\u0002T\u0005e\u0001\u0015!\u0003\u0002B\u0005i\u0001O]8ek\u000e,7\u000b\\8ug\u0002B!\"a\u0016\u0002\u001a\t\u0007I\u0011AA \u00039\u0019\b/Z2jC2$\u0018p\u00157piND\u0011\"a\u0017\u0002\u001a\u0001\u0006I!!\u0011\u0002\u001fM\u0004XmY5bYRL8\u000b\\8ug\u0002\u0002")
public class ProduceRecipeCategory implements IRecipeCategory<ProduceRecipe>
{
    private final ISpeciesRoot root;
    private final ItemStack icon;
    private final IDrawableStatic background;
    private ItemStackDrawable getIcon;
    private volatile boolean bitmap$0;
    
    public static List<Slot> specialtySlots() {
        return ProduceRecipeCategory$.MODULE$.specialtySlots();
    }
    
    public static List<Slot> produceSlots() {
        return ProduceRecipeCategory$.MODULE$.produceSlots();
    }
    
    public static Slot inputSlot() {
        return ProduceRecipeCategory$.MODULE$.inputSlot();
    }
    
    private ItemStackDrawable getIcon$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.getIcon = new ItemStackDrawable(this.icon);
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            monitorexit(this);
            this.icon = null;
            return this.getIcon;
        }
    }
    
    public IDrawableStatic background() {
        return this.background;
    }
    
    public String getUid() {
        return new StringBuilder().append((Object)"bdew.jeibees.produce.").append((Object)this.root.getUID()).toString();
    }
    
    public String getTitle() {
        return I18n.func_135052_a(this.getUid(), new Object[0]);
    }
    
    public IDrawableStatic getBackground() {
        return this.background();
    }
    
    public String getModName() {
        return "Forestry";
    }
    
    public ItemStackDrawable getIcon() {
        return this.bitmap$0 ? this.getIcon : this.getIcon$lzycompute();
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final ProduceRecipe recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, ProduceRecipeCategory$.MODULE$.inputSlot().isInput(), ProduceRecipeCategory$.MODULE$.inputSlot().x(), ProduceRecipeCategory$.MODULE$.inputSlot().y());
        itemStacks.set(0, recipeWrapper.input());
        ((TraversableLike)((IterableLike)recipeWrapper.produceSanitized().take(3).zip((GenIterable)ProduceRecipeCategory$.MODULE$.produceSlots(), List$.MODULE$.canBuildFrom())).zipWithIndex(List$.MODULE$.canBuildFrom())).withFilter((Function1)new ProduceRecipeCategory$$anonfun$setRecipe.ProduceRecipeCategory$$anonfun$setRecipe$1(this)).foreach((Function1)new ProduceRecipeCategory$$anonfun$setRecipe.ProduceRecipeCategory$$anonfun$setRecipe$2(this, itemStacks));
        ((TraversableLike)((IterableLike)recipeWrapper.specialtySanitized().take(3).zip((GenIterable)ProduceRecipeCategory$.MODULE$.specialtySlots(), List$.MODULE$.canBuildFrom())).zipWithIndex(List$.MODULE$.canBuildFrom())).withFilter((Function1)new ProduceRecipeCategory$$anonfun$setRecipe.ProduceRecipeCategory$$anonfun$setRecipe$3(this)).foreach((Function1)new ProduceRecipeCategory$$anonfun$setRecipe.ProduceRecipeCategory$$anonfun$setRecipe$4(this, itemStacks));
    }
    
    public ProduceRecipeCategory(final ISpeciesRoot root, final IGuiHelper guiHelper, final ItemStack icon) {
        this.root = root;
        this.icon = icon;
        this.background = guiHelper.createDrawable(new ResourceLocation("jeibees", "textures/recipes.png"), 0, 61, 162, 61);
    }
}
