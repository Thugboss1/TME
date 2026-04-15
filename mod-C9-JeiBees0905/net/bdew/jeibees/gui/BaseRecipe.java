// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees.gui;

import mezz.jei.api.ingredients.IIngredients;
import net.bdew.jeibees.misc.ExtendedIngredients;
import scala.collection.Seq;
import scala.collection.JavaConversions$;
import scala.Function1;
import net.minecraft.client.Minecraft;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import mezz.jei.api.recipe.IRecipeWrapper;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001dc!B\u0001\u0003\u0003\u0003Y!A\u0003\"bg\u0016\u0014VmY5qK*\u00111\u0001B\u0001\u0004OVL'BA\u0003\u0007\u0003\u001dQW-\u001b2fKNT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001\u0001\u0004\u000b\u0011\u00055\u0011R\"\u0001\b\u000b\u0005=\u0001\u0012\u0001\u00027b]\u001eT\u0011!E\u0001\u0005U\u00064\u0018-\u0003\u0002\u0014\u001d\t1qJ\u00196fGR\u0004\"!\u0006\u0010\u000e\u0003YQ!a\u0006\r\u0002\rI,7-\u001b9f\u0015\tI\"$A\u0002ba&T!a\u0007\u000f\u0002\u0007),\u0017NC\u0001\u001e\u0003\u0011iWM\u001f>\n\u0005}1\"AD%SK\u000eL\u0007/Z,sCB\u0004XM\u001d\u0005\u0006C\u0001!\tAI\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003\r\u0002\"\u0001\n\u0001\u000e\u0003\tAqA\n\u0001A\u0002\u0013%q%A\u0004xS\u0012<W\r^:\u0016\u0003!\u00022!\u000b\u00193\u001b\u0005Q#BA\u0016-\u0003%IW.\\;uC\ndWM\u0003\u0002.]\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\u000b\u0003=\nQa]2bY\u0006L!!\r\u0016\u0003\t1K7\u000f\u001e\t\u0003IMJ!\u0001\u000e\u0002\u0003\u0019I+7-\u001b9f/&$w-\u001a;\t\u000fY\u0002\u0001\u0019!C\u0005o\u0005Yq/\u001b3hKR\u001cx\fJ3r)\tAD\b\u0005\u0002:u5\ta&\u0003\u0002<]\t!QK\\5u\u0011\u001diT'!AA\u0002!\n1\u0001\u001f\u00132\u0011\u0019y\u0004\u0001)Q\u0005Q\u0005Aq/\u001b3hKR\u001c\b\u0005C\u0003B\u0001\u0011\u0005!)A\u0005bI\u0012<\u0016\u000eZ4fiR\u0011\u0001h\u0011\u0005\u0006\t\u0002\u0003\rAM\u0001\u0007o&$w-\u001a;\t\u000b\u0019\u0003A\u0011A$\u0002\u0015\u0005$GmV5eO\u0016$8\u000f\u0006\u00029\u0011\")\u0011*\u0012a\u0001\u0015\u0006)Ao\\!eIB\u00191j\u0015\u001a\u000f\u00051\u000bfBA'Q\u001b\u0005q%BA(\u000b\u0003\u0019a$o\\8u}%\tq&\u0003\u0002S]\u00059\u0001/Y2lC\u001e,\u0017B\u0001+V\u0005!IE/\u001a:bE2,'B\u0001*/\u0011\u00159\u0006\u0001\"\u0003Y\u0003\u0019IgNU3diR!\u0011\fX/c!\tI$,\u0003\u0002\\]\t9!i\\8mK\u0006t\u0007\"\u0002#W\u0001\u0004\u0011\u0004\"\u00020W\u0001\u0004y\u0016AB7pkN,\u0007\f\u0005\u0002:A&\u0011\u0011M\f\u0002\u0004\u0013:$\b\"B2W\u0001\u0004y\u0016AB7pkN,\u0017\fC\u0003f\u0001\u0011\u0005c-A\u0006iC:$G.Z\"mS\u000e\\G#B-haF\u0014\b\"\u00025e\u0001\u0004I\u0017!C7j]\u0016\u001c'/\u00194u!\tQg.D\u0001l\u0015\taW.\u0001\u0004dY&,g\u000e\u001e\u0006\u0003Q\"I!a\\6\u0003\u00135Kg.Z2sC\u001a$\b\"\u00020e\u0001\u0004y\u0006\"B2e\u0001\u0004y\u0006\"B:e\u0001\u0004y\u0016aC7pkN,')\u001e;u_:DQ!\u001e\u0001\u0005BY\f\u0011cZ3u)>|G\u000e^5q'R\u0014\u0018N\\4t)\u00159\u0018qAA\u0005!\rA8\u0010`\u0007\u0002s*\u0011!\u0010E\u0001\u0005kRLG.\u0003\u00022sB\u0019Q0!\u0001\u000f\u0005er\u0018BA@/\u0003\u0019\u0001&/\u001a3fM&!\u00111AA\u0003\u0005\u0019\u0019FO]5oO*\u0011qP\f\u0005\u0006=R\u0004\ra\u0018\u0005\u0006GR\u0004\ra\u0018\u0005\b\u0003\u001b\u0001A\u0011IA\b\u0003!!'/Y<J]\u001a|Gc\u0003\u001d\u0002\u0012\u0005M\u0011qCA\u000e\u0003;Aa\u0001[A\u0006\u0001\u0004I\u0007bBA\u000b\u0003\u0017\u0001\raX\u0001\fe\u0016\u001c\u0017\u000e]3XS\u0012$\b\u000eC\u0004\u0002\u001a\u0005-\u0001\u0019A0\u0002\u0019I,7-\u001b9f\u0011\u0016Lw\r\u001b;\t\ry\u000bY\u00011\u0001`\u0011\u0019\u0019\u00171\u0002a\u0001?\"9\u0011\u0011\u0005\u0001\u0007\u0002\u0005\r\u0012AF:fi&swM]3eS\u0016tGo]#yi\u0016tG-\u001a3\u0015\u0007a\n)\u0003\u0003\u0005\u0002(\u0005}\u0001\u0019AA\u0015\u0003-Ign\u001a:fI&,g\u000e^:\u0011\t\u0005-\u0012\u0011G\u0007\u0003\u0003[Q1!a\f\u0005\u0003\u0011i\u0017n]2\n\t\u0005M\u0012Q\u0006\u0002\u0014\u000bb$XM\u001c3fI&swM]3eS\u0016tGo\u001d\u0005\b\u0003o\u0001AQIA\u001d\u000399W\r^%oOJ,G-[3oiN$2\u0001OA\u001e\u0011!\t9#!\u000eA\u0002\u0005u\u0002\u0003BA \u0003\u0007j!!!\u0011\u000b\u0007\u0005\u001d\u0002$\u0003\u0003\u0002F\u0005\u0005#\u0001D%J]\u001e\u0014X\rZ5f]R\u001c\b")
public abstract class BaseRecipe implements IRecipeWrapper
{
    private List<RecipeWidget> widgets;
    
    private List<RecipeWidget> widgets() {
        return this.widgets;
    }
    
    private void widgets_$eq(final List<RecipeWidget> x$1) {
        this.widgets = x$1;
    }
    
    public void addWidget(final RecipeWidget widget) {
        this.widgets_$eq((List<RecipeWidget>)this.widgets().$colon$plus((Object)widget, List$.MODULE$.canBuildFrom()));
    }
    
    public void addWidgets(final Iterable<RecipeWidget> toAdd) {
        this.widgets_$eq((List<RecipeWidget>)this.widgets().$plus$plus((GenTraversableOnce)toAdd, List$.MODULE$.canBuildFrom()));
    }
    
    public boolean net$bdew$jeibees$gui$BaseRecipe$$inRect(final RecipeWidget widget, final int mouseX, final int mouseY) {
        return mouseX >= widget.x() && mouseX <= widget.x() + widget.w() && mouseY >= widget.y() && mouseY <= widget.y() + widget.h();
    }
    
    public boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return this.widgets().exists((Function1)new BaseRecipe$$anonfun$handleClick.BaseRecipe$$anonfun$handleClick$1(this, mouseX, mouseY));
    }
    
    public java.util.List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return JavaConversions$.MODULE$.seqAsJavaList((Seq)((List)this.widgets().filter((Function1)new BaseRecipe$$anonfun$getTooltipStrings.BaseRecipe$$anonfun$getTooltipStrings$1(this, mouseX, mouseY))).flatMap((Function1)new BaseRecipe$$anonfun$getTooltipStrings.BaseRecipe$$anonfun$getTooltipStrings$2(this, mouseX, mouseY), List$.MODULE$.canBuildFrom()));
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.widgets().foreach((Function1)new BaseRecipe$$anonfun$drawInfo.BaseRecipe$$anonfun$drawInfo$1(this, mouseX, mouseY));
    }
    
    public abstract void setIngredientsExtended(final ExtendedIngredients p0);
    
    public final void getIngredients(final IIngredients ingredients) {
        this.setIngredientsExtended(new ExtendedIngredients(ingredients));
    }
    
    public BaseRecipe() {
        this.widgets = (List<RecipeWidget>)List$.MODULE$.empty();
    }
}
