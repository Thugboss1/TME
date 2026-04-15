// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.package$;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import java.io.Reader;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import scala.Array$;
import net.minecraftforge.oredict.ShapedOreRecipe;
import scala.reflect.ClassTag$;
import scala.Predef;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import scala.StringContext;
import net.minecraft.item.crafting.IRecipe;
import scala.runtime.BoxedUnit;
import net.minecraftforge.fml.common.ModAPIManager;
import net.bdew.lib.Misc$;
import scala.collection.immutable.List$;
import scala.runtime.ObjectRef;
import net.minecraft.util.NonNullList;
import scala.MatchError;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import scala.Function0;
import scala.collection.Seq$;
import scala.Function1;
import scala.collection.mutable.Buffer$;
import net.minecraftforge.oredict.OreDictionary;
import scala.collection.JavaConversions$;
import scala.collection.mutable.Buffer;
import scala.collection.Iterable;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.bdew.lib.BdLib$;
import net.minecraft.item.ItemStack;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.runtime.Nothing$;
import scala.collection.Seq;
import scala.collection.Iterator;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\tEc\u0001B\u0001\u0003\u0001-\u0011ABU3dSB,Gj\\1eKJT!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\u0007\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PU3g\u0011\u0015\u0019\u0002\u0001\"\u0001\u0015\u0003\u0019a\u0014N\\5u}Q\tQ\u0003\u0005\u0002\u0017\u00015\t!\u0001C\u0003\u0019\u0001\u0011\u0005\u0011$A\u0005oK^\u0004\u0016M]:feR\t!\u0004\u0005\u0002\u00177%\u0011AD\u0001\u0002\r%\u0016\u001c\u0017\u000e]3QCJ\u001cXM\u001d\u0005\b=\u0001\u0001\r\u0011\"\u0001 \u0003-\u0019WO\u001d:DQ\u0006\u0014X*\u00199\u0016\u0003\u0001\u0002B!\t\u0014)W5\t!E\u0003\u0002$I\u0005I\u0011.\\7vi\u0006\u0014G.\u001a\u0006\u0003K9\t!bY8mY\u0016\u001cG/[8o\u0013\t9#EA\u0002NCB\u0004\"!D\u0015\n\u0005)r!\u0001B\"iCJ\u0004\"A\u0006\u0017\n\u00055\u0012!\u0001C*uC\u000e\\'+\u001a4\t\u000f=\u0002\u0001\u0019!C\u0001a\u0005y1-\u001e:s\u0007\"\f'/T1q?\u0012*\u0017\u000f\u0006\u00022iA\u0011QBM\u0005\u0003g9\u0011A!\u00168ji\"9QGLA\u0001\u0002\u0004\u0001\u0013a\u0001=%c!1q\u0007\u0001Q!\n\u0001\nAbY;se\u000eC\u0017M]'ba\u0002Bq!\u000f\u0001A\u0002\u0013\u0005!(A\bdkJ\u00148\t\\1tg6\u000b7M]8t+\u0005Y\u0004\u0003B\u0011'yq\u0002\"!\u0010!\u000f\u00055q\u0014BA \u000f\u0003\u0019\u0001&/\u001a3fM&\u0011\u0011I\u0011\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005}r\u0001b\u0002#\u0001\u0001\u0004%\t!R\u0001\u0014GV\u0014(o\u00117bgNl\u0015m\u0019:pg~#S-\u001d\u000b\u0003c\u0019Cq!N\"\u0002\u0002\u0003\u00071\b\u0003\u0004I\u0001\u0001\u0006KaO\u0001\u0011GV\u0014(o\u00117bgNl\u0015m\u0019:pg\u0002BQA\u0013\u0001\u0005\u0002-\u000bQ!\u001a:s_J$2\u0001T(R!\tiQ*\u0003\u0002O\u001d\t9aj\u001c;iS:<\u0007\"\u0002)J\u0001\u0004a\u0014aA7tO\")!+\u0013a\u0001'\u00061\u0001/\u0019:b[N\u00042!\u0004+W\u0013\t)fB\u0001\u0006=e\u0016\u0004X-\u0019;fIz\u0002\"!D,\n\u0005as!aA!os\"9!\f\u0001a\u0001\n\u0003Y\u0016\u0001\u0005:fG&\u0004Xm\u0015;bi\u0016lWM\u001c;t+\u0005a\u0006cA\u0011^?&\u0011aL\t\u0002\u0005\u0019&\u001cH\u000f\u0005\u0002\u0017A&\u0011\u0011M\u0001\u0002\u0010%\u0016\u001c\u0017\u000e]3Ti\u0006$X-\\3oi\"91\r\u0001a\u0001\n\u0003!\u0017\u0001\u0006:fG&\u0004Xm\u0015;bi\u0016lWM\u001c;t?\u0012*\u0017\u000f\u0006\u00022K\"9QGYA\u0001\u0002\u0004a\u0006BB4\u0001A\u0003&A,A\tsK\u000eL\u0007/Z*uCR,W.\u001a8ug\u0002BQ!\u001b\u0001\u0005\u0002)\f!cZ3u%\u0016\u001c\u0017\u000e]3D_6\u0004xN\\3oiR\u0011Ab\u001b\u0005\u0006Y\"\u0004\raK\u0001\u0002g\")a\u000e\u0001C\u0001_\u0006\u0001r-\u001a;SK\u0006d7\t\\1tg:\u000bW.\u001a\u000b\u0003yADQ\u0001\\7A\u0002qBQA\u001d\u0001\u0005\u0002M\fQc]1oSRL'0\u001a*fM2,7\r^3e\u0013R,W\u000eF\u0004uyz\f\t!a\u0003\u0011\u0005UTX\"\u0001<\u000b\u0005]D\u0018\u0001B5uK6T!!\u001f\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA>w\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0003~c\u0002\u0007A\"A\u0001y\u0011\u0015y\u0018\u000f1\u0001=\u0003\u0019\u0019x.\u001e:dK\"9\u00111A9A\u0002\u0005\u0015\u0011\u0001B7fi\u0006\u00042!DA\u0004\u0013\r\tIA\u0004\u0002\u0004\u0013:$\bbBA\u0007c\u0002\u0007\u0011QA\u0001\u0004G:$\bbBA\t\u0001\u0011\u0005\u00111C\u0001\re\u00164G.Z2u'R\f7m\u001b\u000b\ni\u0006U\u0011\u0011DA\u000f\u0003?Aq!a\u0006\u0002\u0010\u0001\u0007A(A\u0004dYNt\u0015-\\3\t\u000f\u0005m\u0011q\u0002a\u0001y\u00059a\r\u001c3OC6,\u0007\u0002CA\u0002\u0003\u001f\u0001\r!!\u0002\t\u0011\u00055\u0011q\u0002a\u0001\u0003\u000bAq!a\t\u0001\t\u0003\t)#\u0001\nsK\u001adWm\u0019;Ti\u0006\u001c7nR3ui\u0016\u0014Hc\u0003;\u0002(\u0005%\u0012QFA\u0019\u0003gAq!a\u0006\u0002\"\u0001\u0007A\bC\u0004\u0002,\u0005\u0005\u0002\u0019\u0001\u001f\u0002\r5,G\u000f[8e\u0011\u001d\ty#!\tA\u0002q\nQ\u0001]1sC6D\u0001\"a\u0001\u0002\"\u0001\u0007\u0011Q\u0001\u0005\t\u0003\u001b\t\t\u00031\u0001\u0002\u0006!9\u0011q\u0007\u0001\u0005\u0002\u0005e\u0012\u0001F4fi\u0006cGnQ8oGJ,G/Z*uC\u000e\\7\u000f\u0006\u0004\u0002<\u0005M\u0013Q\u000b\t\u0006\u0003{\ti\u0005\u001e\b\u0005\u0003\u007f\tIE\u0004\u0003\u0002B\u0005\u001dSBAA\"\u0015\r\t)EC\u0001\u0007yI|w\u000e\u001e \n\u0003=I1!a\u0013\u000f\u0003\u001d\u0001\u0018mY6bO\u0016LA!a\u0014\u0002R\tA\u0011\n^3sC\ndWMC\u0002\u0002L9Aa\u0001\\A\u001b\u0001\u0004Y\u0003BCA\u0007\u0003k\u0001\n\u00111\u0001\u0002\u0006!9\u0011\u0011\f\u0001\u0005\u0002\u0005m\u0013a\u00028pi:+H\u000e\\\u000b\u0005\u0003;\n\u0019\u0007\u0006\u0004\u0002`\u0005%\u0014Q\u000e\t\u0005\u0003C\n\u0019\u0007\u0004\u0001\u0005\u0011\u0005\u0015\u0014q\u000bb\u0001\u0003O\u0012\u0011\u0001V\t\u0003\u0019ZC\u0001\"a\u001b\u0002X\u0001\u0007\u0011qL\u0001\u0002m\"I\u0011qNA,\t\u0003\u0007\u0011\u0011O\u0001\u0004KJ\u0014\b\u0003B\u0007\u0002tqJ1!!\u001e\u000f\u0005!a$-\u001f8b[\u0016t\u0004bBA=\u0001\u0011\u0005\u00111P\u0001\u0011O\u0016$8i\u001c8de\u0016$Xm\u0015;bG.$R\u0001^A?\u0003\u007fBa\u0001\\A<\u0001\u0004Y\u0003BCA\u0007\u0003o\u0002\n\u00111\u0001\u0002\u0006!9\u00111\u0011\u0001\u0005\u0002\u0005\u0015\u0015a\u0006:fg>dg/\u001a*fG&\u0004XmQ8na>tWM\u001c;t)\u0011\t9)a#\u0011\u000bu\nI\t\u000b\u0007\n\u0005\u001d\u0012\u0005b\u00027\u0002\u0002\u0002\u0007\u0011Q\u0012\t\u0006\u0003{\ti\u0005\u000b\u0005\b\u0003#\u0003A\u0011AAJ\u0003=\u0019G.Z1s'R\fG/Z7f]R\u001cHCBAK\u00033\u000bi\nE\u0003\u0002>\u0005]u,C\u0002_\u0003#B\u0001\"a'\u0002\u0010\u0002\u0007\u0011QS\u0001\u0005Y&\u001cH\u000fC\u0004\u0002 \u0006=\u0005\u0019A\u0016\u0002\u0007I,7\u000fC\u0004\u0002$\u0002!\t!!*\u0002!I,7o\u001c7wK\u000e{g\u000eZ5uS>tG\u0003BAT\u0003[\u00032!DAU\u0013\r\tYK\u0004\u0002\b\u0005>|G.Z1o\u0011!\ty+!)A\u0002\u0005E\u0016\u0001B2p]\u0012\u00042AFAZ\u0013\r\t)L\u0001\u0002\n\u0007>tG-\u001b;j_:Dq!!/\u0001\t\u0003\tY,\u0001\fqe>\u001cWm]:D_:4\u0017nZ*uCR,W.\u001a8u)\r\t\u0014Q\u0018\u0005\bY\u0006]\u0006\u0019AA`!\r1\u0012\u0011Y\u0005\u0004\u0003\u0007\u0014!aD\"p]\u001aLwm\u0015;bi\u0016lWM\u001c;\t\u0013\u0005\u001d\u0007A1A\u0005\u0002\u0005%\u0017!\u0004:fG&\u0004XmQ8v]R,'/\u0006\u0002\u0002LB1\u0011QZAh\u0003\u000bi\u0011\u0001J\u0005\u0004\u0003#$#\u0001C%uKJ\fGo\u001c:\t\u0011\u0005U\u0007\u0001)A\u0005\u0003\u0017\faB]3dSB,7i\\;oi\u0016\u0014\b\u0005C\u0004\u0002Z\u0002!\t!a7\u0002\u001dI,w-[:uKJ\u0014VmY5qKR\u0019\u0011'!8\t\u0011\u0005}\u0017q\u001ba\u0001\u0003C\faA]3dSB,\u0007\u0003BAr\u0003Sl!!!:\u000b\u0007\u0005\u001dh/\u0001\u0005de\u00064G/\u001b8h\u0013\u0011\tY/!:\u0003\u000f%\u0013VmY5qK\"9\u0011q\u001e\u0001\u0005\u0002\u0005E\u0018A\u00069s_\u000e,7o\u001d*fG&\u0004Xm\u0015;bi\u0016lWM\u001c;\u0015\u0007E\n\u0019\u0010C\u0004\u0002v\u00065\b\u0019A0\u0002\u0005M$\bbBA}\u0001\u0011\u0005\u00111`\u0001$aJ|7-Z:t%\u0016\u001c\u0017\u000e]3Ti\u0006$X-\\3oiNLenU;cG>tG/\u001a=u)\r\t\u0014Q \u0005\t\u00037\u000b9\u00101\u0001\u0002\u0016\"9!\u0011\u0001\u0001\u0005\u0002\t\r\u0011a\u00069s_\u000e,7o\u001d*fG&\u0004Xm\u0015;bi\u0016lWM\u001c;t)\u0005\t\u0004b\u0002B\u0004\u0001\u0011\u0005!\u0011B\u0001\u001caJ|7-Z:t%\u0016\u001c\u0017\u000e]3Ti\u0006$X-\\3oiN\u001c\u0016MZ3\u0015\u0007E\u0012Y\u0001\u0003\u0005\u0002\u001c\n\u0015\u0001\u0019AAK\u0011\u001d\u0011y\u0001\u0001C\u0001\u0005#\t1\u0004\u001d:pG\u0016\u001c8oQ8oM&<7\u000b^1uK6,g\u000e^:TC\u001a,GcA\u0019\u0003\u0014!A!Q\u0003B\u0007\u0001\u0004\u00119\"A\u0001s!\u0019\ti$a&\u0002@\"9!1\u0004\u0001\u0005\u0002\tu\u0011\u0001\u00027pC\u0012$2!\rB\u0010\u0011!\u0011\tC!\u0007A\u0002\t\r\u0012!\u00014\u0011\t\t\u0015\"qF\u0007\u0003\u0005OQAA!\u000b\u0003,\u0005\u0011\u0011n\u001c\u0006\u0003\u0005[\tAA[1wC&!!\u0011\u0007B\u0014\u0005\u0019\u0011V-\u00193fe\"I!Q\u0007\u0001\u0012\u0002\u0013\u0005!qG\u0001\u001bO\u0016$8i\u001c8de\u0016$Xm\u0015;bG.$C-\u001a4bk2$HEM\u000b\u0003\u0005sQC!!\u0002\u0003<-\u0012!Q\b\t\u0005\u0005\u007f\u0011I%\u0004\u0002\u0003B)!!1\tB#\u0003%)hn\u00195fG.,GMC\u0002\u0003H9\t!\"\u00198o_R\fG/[8o\u0013\u0011\u0011YE!\u0011\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0005\u0003P\u0001\t\n\u0011\"\u0001\u00038\u0005qr-\u001a;BY2\u001cuN\\2sKR,7\u000b^1dWN$C-\u001a4bk2$HE\r")
public class RecipeLoader
{
    private Map<Object, StackRef> currCharMap;
    private Map<String, String> currClassMacros;
    private List<RecipeStatement> recipeStatements;
    private final Iterator<Object> recipeCounter;
    
    public RecipeParser newParser() {
        return new RecipeParser();
    }
    
    public Map<Object, StackRef> currCharMap() {
        return this.currCharMap;
    }
    
    public void currCharMap_$eq(final Map<Object, StackRef> x$1) {
        this.currCharMap = x$1;
    }
    
    public Map<String, String> currClassMacros() {
        return this.currClassMacros;
    }
    
    public void currClassMacros_$eq(final Map<String, String> x$1) {
        this.currClassMacros = x$1;
    }
    
    public Nothing$ error(final String msg, final Seq<Object> params) {
        throw new StatementError(new StringOps(Predef$.MODULE$.augmentString(msg)).format((Seq)params));
    }
    
    public List<RecipeStatement> recipeStatements() {
        return this.recipeStatements;
    }
    
    public void recipeStatements_$eq(final List<RecipeStatement> x$1) {
        this.recipeStatements = x$1;
    }
    
    public Object getRecipeComponent(final StackRef s) {
        Object o;
        if (s instanceof StackOreDict) {
            final String id = (String)(o = ((StackOreDict)s).id());
        }
        else if (s instanceof StackMacro) {
            final char ch = ((StackMacro)s).id();
            o = this.getRecipeComponent((StackRef)this.currCharMap().apply((Object)BoxesRunTime.boxToCharacter(ch)));
        }
        else {
            o = this.getConcreteStack(s, this.getConcreteStack$default$2());
        }
        return o;
    }
    
    public String getRealClassName(final String s) {
        return (String)(s.startsWith("$") ? this.currClassMacros().apply((Object)new StringOps(Predef$.MODULE$.augmentString(s)).stripPrefix("$")) : s);
    }
    
    public ItemStack sanitizeReflectedItem(final Object x, final String source, final int meta, final int cnt) {
        if (x instanceof ItemStack) {
            final ItemStack l = ((ItemStack)x).func_77946_l();
            l.func_190920_e(cnt);
            if (meta != 32767 && meta != l.func_77952_i()) {
                BdLib$.MODULE$.logWarn("%s requested with meta %d but specifies %d", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { source, BoxesRunTime.boxToInteger(meta), BoxesRunTime.boxToInteger(l.func_77952_i()) }));
                l.func_77964_b(meta);
            }
            return l;
        }
        if (x instanceof Item) {
            return new ItemStack((Item)x, cnt, meta);
        }
        if (x instanceof Block) {
            return new ItemStack((Block)x, cnt, meta);
        }
        throw this.error("%s is %s which cannot be translated to an ItemStack", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { source, x.getClass().getName() }));
    }
    
    public ItemStack reflectStack(final String clsName, final String fldName, final int meta, final int cnt) {
        final String realName = this.getRealClassName(clsName);
        final Object fld = Class.forName(realName).getField(fldName).get(null);
        return this.sanitizeReflectedItem(fld, new StringOps(Predef$.MODULE$.augmentString("%s.%s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { realName, fldName })), meta, cnt);
    }
    
    public ItemStack reflectStackGetter(final String clsName, final String method, final String param, final int meta, final int cnt) {
        String realName = clsName;
        String realMethod = method;
        if (realName.length() == 0 && realMethod.startsWith("$")) {
            final String[] v = (String[])Predef$.MODULE$.refArrayOps((Object[])new StringOps(Predef$.MODULE$.augmentString(this.getRealClassName(realMethod))).split('.')).reverse();
            realName = Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])v).tail()).reverse()).mkString(".");
            realMethod = (String)Predef$.MODULE$.refArrayOps((Object[])v).head();
        }
        if (realName.startsWith("$")) {
            realName = this.getRealClassName(clsName);
        }
        final Object res = Class.forName(realName).getMethod(realMethod, String.class).invoke(null, param);
        return this.sanitizeReflectedItem(res, new StringOps(Predef$.MODULE$.augmentString("%s.%s(%s)")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { realName, realMethod, param })), meta, cnt);
    }
    
    public Iterable<ItemStack> getAllConcreteStacks(final StackRef s, final int cnt) {
        if (s instanceof StackOreDict) {
            final String id = ((StackOreDict)s).id();
            final Buffer c = (Buffer)JavaConversions$.MODULE$.asScalaBuffer((java.util.List)OreDictionary.getOres(id)).map((Function1)new RecipeLoader$$anonfun.RecipeLoader$$anonfun$3(this), Buffer$.MODULE$.canBuildFrom());
            c.foreach((Function1)new RecipeLoader$$anonfun$getAllConcreteStacks.RecipeLoader$$anonfun$getAllConcreteStacks$1(this, cnt));
            return (Iterable<ItemStack>)c;
        }
        return (Iterable<ItemStack>)Seq$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new ItemStack[] { this.getConcreteStack(s, this.getConcreteStack$default$2()) }));
    }
    
    public int getAllConcreteStacks$default$2() {
        return 1;
    }
    
    public <T> T notNull(final T v, final Function0<String> err) {
        if (v == null) {
            throw this.error((String)err.apply(), (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        }
        return v;
    }
    
    public ItemStack getConcreteStack(final StackRef s, final int cnt) {
        if (!(s instanceof StackOreDict)) {
            ItemStack itemStack;
            if (s instanceof StackMacro) {
                final char ch = ((StackMacro)s).id();
                itemStack = this.getConcreteStack((StackRef)this.currCharMap().apply((Object)BoxesRunTime.boxToCharacter(ch)), cnt);
            }
            else if (s instanceof StackBlock) {
                final StackBlock stackBlock = (StackBlock)s;
                final String mod = stackBlock.mod();
                final String id = stackBlock.name();
                final int meta = stackBlock.meta();
                final Block block2;
                final Block block = block2 = this.notNull(Block.field_149771_c.func_82594_a((Object)new ResourceLocation(mod, id)), (Function0<String>)new RecipeLoader$$anonfun.RecipeLoader$$anonfun$4(this, mod, id));
                final Block field_150350_a = Blocks.field_150350_a;
                Label_0288: {
                    if (block2 == null) {
                        if (field_150350_a != null) {
                            break Label_0288;
                        }
                    }
                    else if (!block2.equals(field_150350_a)) {
                        break Label_0288;
                    }
                    throw this.error("Block name '%s:%s' resolved to Air. This probably means that it isn't registered.", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { mod, id }));
                }
                if (Item.func_150898_a(block) == null) {
                    throw this.error("The block '%s:%s' does not have a valid matching item registered and thus can't be used in net.bdew.gendustry.recipes", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { mod, id }));
                }
                itemStack = new ItemStack(block, cnt, meta);
            }
            else if (s instanceof StackItem) {
                final StackItem stackItem = (StackItem)s;
                final String mod2 = stackItem.mod();
                final String id2 = stackItem.name();
                final int meta2 = stackItem.meta();
                itemStack = new ItemStack((Item)this.notNull(Item.field_150901_e.func_82594_a((Object)new ResourceLocation(mod2, id2)), (Function0<String>)new RecipeLoader$$anonfun$getConcreteStack.RecipeLoader$$anonfun$getConcreteStack$1(this, mod2, id2)), cnt, meta2);
            }
            else if (s instanceof StackReflect) {
                final StackReflect stackReflect = (StackReflect)s;
                final String cls = stackReflect.cls();
                final String field = stackReflect.field();
                final int meta3 = stackReflect.meta();
                itemStack = this.reflectStack(cls, field, meta3, cnt);
            }
            else {
                if (!(s instanceof StackGetter)) {
                    throw new MatchError((Object)s);
                }
                final StackGetter stackGetter = (StackGetter)s;
                final String cls2 = stackGetter.cls();
                final String method = stackGetter.method();
                final String param = stackGetter.name();
                final int meta4 = stackGetter.meta();
                itemStack = this.reflectStackGetter(cls2, method, param, meta4, cnt);
            }
            return itemStack;
        }
        final String id3 = ((StackOreDict)s).id();
        final NonNullList l = OreDictionary.getOres(id3);
        if (l.size() == 0) {
            throw this.error("Concrete ItemStack requested for OD entry '%s' that is empty", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { id3 }));
        }
        final ItemStack s2 = ((ItemStack)l.get(0)).func_77946_l();
        s2.func_190920_e(cnt);
        BdLib$.MODULE$.logDebug("Concrete ItemStack for OD entry '%s' -> %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { id3, s2 }));
        return s2;
    }
    
    public int getConcreteStack$default$2() {
        return 1;
    }
    
    public Map<Object, Object> resolveRecipeComponents(final Iterable<Object> s) {
        final ObjectRef comp = ObjectRef.create((Object)Predef$.MODULE$.Map().empty());
        s.withFilter((Function1)new RecipeLoader$$anonfun$resolveRecipeComponents.RecipeLoader$$anonfun$resolveRecipeComponents$1(this, comp)).foreach((Function1)new RecipeLoader$$anonfun$resolveRecipeComponents.RecipeLoader$$anonfun$resolveRecipeComponents$2(this, comp));
        return (Map<Object, Object>)comp.elem;
    }
    
    public List<RecipeStatement> clearStatements(final List<RecipeStatement> list, final StackRef res) {
        return (List<RecipeStatement>)list.flatMap((Function1)new RecipeLoader$$anonfun$clearStatements.RecipeLoader$$anonfun$clearStatements$1(this, res), List$.MODULE$.canBuildFrom());
    }
    
    public boolean resolveCondition(final Condition cond) {
        boolean b;
        if (cond instanceof CndHaveMod) {
            final String mod = ((CndHaveMod)cond).mod();
            b = Misc$.MODULE$.haveModVersion(mod);
        }
        else if (cond instanceof CndHaveAPI) {
            final String api = ((CndHaveAPI)cond).api();
            b = ModAPIManager.INSTANCE.hasAPI(api);
        }
        else if (cond instanceof CndHaveOD) {
            final String od = ((CndHaveOD)cond).od();
            b = (OreDictionary.getOres(od).size() > 0);
        }
        else if (cond instanceof CndNOT) {
            final Condition cnd = ((CndNOT)cond).cnd();
            b = !this.resolveCondition(cnd);
        }
        else if (cond instanceof CndAND) {
            final CndAND cndAND = (CndAND)cond;
            final Condition c1 = cndAND.c1();
            final Condition c2 = cndAND.c2();
            b = (this.resolveCondition(c1) && this.resolveCondition(c2));
        }
        else {
            if (!(cond instanceof CndOR)) {
                throw this.error("Can't process %s - this is a programing bug!", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { cond }));
            }
            final CndOR cndOR = (CndOR)cond;
            final Condition c3 = cndOR.c1();
            final Condition c4 = cndOR.c2();
            b = (this.resolveCondition(c3) || this.resolveCondition(c4));
        }
        return b;
    }
    
    public void processConfigStatement(final ConfigStatement s) {
        if (s instanceof CsConditionalConfig) {
            final CsConditionalConfig csConditionalConfig = (CsConditionalConfig)s;
            final Condition cnd = csConditionalConfig.cond();
            final List thn = csConditionalConfig.thn();
            final List els = csConditionalConfig.els();
            if (this.resolveCondition(cnd)) {
                BdLib$.MODULE$.logDebug("Condition %s - TRUE", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { cnd }));
                this.processConfigStatementsSafe((List<ConfigStatement>)thn);
                final BoxedUnit boxedUnit = BoxedUnit.UNIT;
            }
            else {
                BdLib$.MODULE$.logDebug("Condition %s - FALSE", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { cnd }));
                this.processConfigStatementsSafe((List<ConfigStatement>)els);
                final BoxedUnit boxedUnit = BoxedUnit.UNIT;
            }
        }
        else if (s instanceof CsClearRecipes) {
            final StackRef res = ((CsClearRecipes)s).res();
            BdLib$.MODULE$.logDebug("Clearing net.bdew.gendustry.recipes that produce %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { res }));
            this.recipeStatements_$eq(this.clearStatements(this.recipeStatements(), res));
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else if (s instanceof CsRecipeBlock) {
            final List lst = ((CsRecipeBlock)s).list();
            this.recipeStatements_$eq((List<RecipeStatement>)this.recipeStatements().$colon$plus((Object)new RsRecipes((List<RecipeStatement>)lst), List$.MODULE$.canBuildFrom()));
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
        else {
            BdLib$.MODULE$.logError("Can't process %s - this is a programing bug!", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { s }));
            final BoxedUnit unit3 = BoxedUnit.UNIT;
        }
    }
    
    public Iterator<Object> recipeCounter() {
        return this.recipeCounter;
    }
    
    public void registerRecipe(final IRecipe recipe) {
        recipe.setRegistryName(new ResourceLocation(Misc$.MODULE$.getActiveModId(), new StringContext((Seq)Predef$.MODULE$.wrapRefArray((Object[])new String[] { "recipe", "" })).s((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.recipeCounter().next() }))));
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)recipe);
    }
    
    public void processRecipeStatement(final RecipeStatement st) {
        if (st instanceof RsCharAssign) {
            final RsCharAssign rsCharAssign = (RsCharAssign)st;
            final char c = rsCharAssign.char();
            final StackRef r = rsCharAssign.spec();
            this.currCharMap_$eq((Map<Object, StackRef>)this.currCharMap().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)BoxesRunTime.boxToCharacter(c)), (Object)r)));
            BdLib$.MODULE$.logDebug("Added %s = %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToCharacter(c), r }));
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        else if (st instanceof RsClassMacro) {
            final RsClassMacro rsClassMacro = (RsClassMacro)st;
            final String id = rsClassMacro.id();
            final String cls = rsClassMacro.cls();
            this.currClassMacros_$eq((Map<String, String>)this.currClassMacros().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)id), (Object)cls)));
            BdLib$.MODULE$.logDebug("Added def %s = %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { id, cls }));
            final BoxedUnit unit2 = BoxedUnit.UNIT;
        }
        else if (st instanceof RsRecipeShaped) {
            final RsRecipeShaped rsRecipeShaped = (RsRecipeShaped)st;
            final Seq rec = rsRecipeShaped.rec();
            final StackRef res = rsRecipeShaped.result();
            final int cnt = rsRecipeShaped.cnt();
            BdLib$.MODULE$.logDebug("Adding shaped recipe %s => %s * %d", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { rec, res, BoxesRunTime.boxToInteger(cnt) }));
            final Map comp = this.resolveRecipeComponents((Iterable<Object>)Predef$.MODULE$.wrapString(rec.mkString("")));
            final ItemStack resStack = this.getConcreteStack(res, cnt);
            if (resStack.func_77952_i() == 32767) {
                BdLib$.MODULE$.logDebug("Result meta is unset, defaulting to 0", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                resStack.func_77964_b(0);
            }
            this.registerRecipe((IRecipe)new ShapedOreRecipe(new ResourceLocation(Misc$.MODULE$.getActiveModId(), "net.bdew.gendustry.recipes"), resStack, (Object[])Misc$.MODULE$.flattenRecipe((Seq<String>)rec, (Map<Object, Object>)comp).toArray(ClassTag$.MODULE$.AnyRef())));
            BdLib$.MODULE$.logDebug("Done... result=%s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { resStack }));
            final BoxedUnit unit3 = BoxedUnit.UNIT;
        }
        else if (st instanceof RsRecipeShapeless) {
            final RsRecipeShapeless rsRecipeShapeless = (RsRecipeShapeless)st;
            final String rec2 = rsRecipeShapeless.rec();
            final StackRef res2 = rsRecipeShapeless.result();
            final int cnt2 = rsRecipeShapeless.cnt();
            BdLib$.MODULE$.logDebug("Adding shapeless recipe %s => %s * %d", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { rec2, res2, BoxesRunTime.boxToInteger(cnt2) }));
            final Map comp2 = this.resolveRecipeComponents((Iterable<Object>)Predef$.MODULE$.wrapString(rec2));
            final ItemStack resStack2 = this.getConcreteStack(res2, cnt2);
            final Object[] recTrans = (Object[])Predef$.MODULE$.charArrayOps(rec2.toCharArray()).map((Function1)new RecipeLoader$$anonfun.RecipeLoader$$anonfun$5(this, comp2), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.AnyRef()));
            if (resStack2.func_77952_i() == 32767) {
                BdLib$.MODULE$.logDebug("Result meta is unset, defaulting to 0", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                resStack2.func_77964_b(0);
            }
            this.registerRecipe((IRecipe)new ShapelessOreRecipe(new ResourceLocation(Misc$.MODULE$.getActiveModId(), "net.bdew.gendustry.recipes"), resStack2, recTrans));
            BdLib$.MODULE$.logDebug("Done... result=%s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { resStack2 }));
            final BoxedUnit unit4 = BoxedUnit.UNIT;
        }
        else if (st instanceof RsRecipeSmelting) {
            final RsRecipeSmelting rsRecipeSmelting = (RsRecipeSmelting)st;
            final StackRef in = rsRecipeSmelting.in();
            final StackRef out = rsRecipeSmelting.result();
            final int cnt3 = rsRecipeSmelting.cnt();
            final float xp = rsRecipeSmelting.xp();
            BdLib$.MODULE$.logDebug("Adding smelting recipe %s => %s * %d (%f xp)", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { in, out, BoxesRunTime.boxToInteger(cnt3), BoxesRunTime.boxToFloat(xp) }));
            final ItemStack outStack = this.getConcreteStack(out, cnt3);
            if (outStack.func_77952_i() == 32767) {
                BdLib$.MODULE$.logDebug("Result meta is unset, defaulting to 0", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
                outStack.func_77964_b(0);
            }
            this.getAllConcreteStacks(in, 1).foreach((Function1)new RecipeLoader$$anonfun$processRecipeStatement.RecipeLoader$$anonfun$processRecipeStatement$1(this, xp, outStack));
            final BoxedUnit unit5 = BoxedUnit.UNIT;
        }
        else if (st instanceof RsConditional) {
            final RsConditional rsConditional = (RsConditional)st;
            final Condition cnd = rsConditional.cond();
            final List thn = rsConditional.thn();
            final List els = rsConditional.els();
            if (this.resolveCondition(cnd)) {
                BdLib$.MODULE$.logDebug("Condition %s - TRUE", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { cnd }));
                this.processRecipeStatementsInSubcontext((List<RecipeStatement>)thn);
                final BoxedUnit boxedUnit = BoxedUnit.UNIT;
            }
            else {
                BdLib$.MODULE$.logDebug("Condition %s - FALSE", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { cnd }));
                this.processRecipeStatementsInSubcontext((List<RecipeStatement>)els);
                final BoxedUnit boxedUnit = BoxedUnit.UNIT;
            }
        }
        else if (st instanceof RsRecipes) {
            final List list = ((RsRecipes)st).list();
            this.processRecipeStatementsInSubcontext((List<RecipeStatement>)list);
            final BoxedUnit unit6 = BoxedUnit.UNIT;
        }
        else if (st instanceof RsRegOredict) {
            final RsRegOredict rsRegOredict = (RsRegOredict)st;
            final String id2 = rsRegOredict.id();
            final StackRef spec = rsRegOredict.spec();
            final boolean wildcard = rsRegOredict.wildcard();
            BdLib$.MODULE$.logDebug("Registering ore dictionary entry: %s -> %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { spec, id2 }));
            final ItemStack stack = this.getConcreteStack(spec, this.getConcreteStack$default$2());
            if (wildcard) {
                BdLib$.MODULE$.logDebug("Forcing wildcard damage (was %d)", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(stack.func_77952_i()) }));
                stack.func_77964_b(32767);
            }
            BdLib$.MODULE$.logDebug("Actual stack: %s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { stack }));
            OreDictionary.registerOre(id2, stack);
            final BoxedUnit unit7 = BoxedUnit.UNIT;
        }
        else {
            BdLib$.MODULE$.logError("Can't process %s - this is a programing bug!", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { st }));
            final BoxedUnit unit8 = BoxedUnit.UNIT;
        }
    }
    
    public void processRecipeStatementsInSubcontext(final List<RecipeStatement> list) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   net/bdew/lib/recipes/RecipeLoader.currCharMap:()Lscala/collection/immutable/Map;
        //     4: astore_2        /* oldCharMap */
        //     5: aload_0         /* this */
        //     6: invokevirtual   net/bdew/lib/recipes/RecipeLoader.currClassMacros:()Lscala/collection/immutable/Map;
        //     9: astore_3        /* oldClassMacros */
        //    10: aload_0         /* this */
        //    11: aload_1         /* list */
        //    12: invokevirtual   net/bdew/lib/recipes/RecipeLoader.processRecipeStatementsSafe:(Lscala/collection/immutable/List;)V
        //    15: aload_0         /* this */
        //    16: aload_2         /* oldCharMap */
        //    17: invokevirtual   net/bdew/lib/recipes/RecipeLoader.currCharMap_$eq:(Lscala/collection/immutable/Map;)V
        //    20: aload_0         /* this */
        //    21: aload_3         /* oldClassMacros */
        //    22: invokevirtual   net/bdew/lib/recipes/RecipeLoader.currClassMacros_$eq:(Lscala/collection/immutable/Map;)V
        //    25: return         
        //    26: astore          4
        //    28: aload_0         /* this */
        //    29: aload_2        
        //    30: invokevirtual   net/bdew/lib/recipes/RecipeLoader.currCharMap_$eq:(Lscala/collection/immutable/Map;)V
        //    33: aload_0         /* this */
        //    34: aload_3        
        //    35: invokevirtual   net/bdew/lib/recipes/RecipeLoader.currClassMacros_$eq:(Lscala/collection/immutable/Map;)V
        //    38: aload           4
        //    40: athrow         
        //    Signature:
        //  (Lscala/collection/immutable/List<Lnet/bdew/lib/recipes/RecipeStatement;>;)V
        //    StackMapTable: 00 01 FF 00 1A 00 04 07 00 02 07 02 07 07 00 7F 07 00 7F 00 01 07 03 64
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  10     15     26     41     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public void processRecipeStatements() {
        BdLib$.MODULE$.logDebug("Processing %d recipe statements", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(this.recipeStatements().size()) }));
        this.processRecipeStatementsSafe(this.recipeStatements());
        this.recipeStatements_$eq((List<RecipeStatement>)List$.MODULE$.empty());
    }
    
    public void processRecipeStatementsSafe(final List<RecipeStatement> list) {
        list.foreach((Function1)new RecipeLoader$$anonfun$processRecipeStatementsSafe.RecipeLoader$$anonfun$processRecipeStatementsSafe$1(this));
    }
    
    public void processConfigStatementsSafe(final List<ConfigStatement> r) {
        r.foreach((Function1)new RecipeLoader$$anonfun$processConfigStatementsSafe.RecipeLoader$$anonfun$processConfigStatementsSafe$1(this));
    }
    
    public void load(final Reader f) {
        BdLib$.MODULE$.logDebug("Starting parsing", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        final List r = this.newParser().doParse(f);
        BdLib$.MODULE$.logDebug("Processing %d statements", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(r.size()) }));
        this.processConfigStatementsSafe((List<ConfigStatement>)r);
        BdLib$.MODULE$.logDebug("Done", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
    }
    
    public RecipeLoader() {
        this.currCharMap = (Map<Object, StackRef>)Predef$.MODULE$.Map().empty().withDefault((Function1)new Serializable() {
            public final Nothing$ apply(final char x) {
                return RecipeLoader.this.error("Undefined recipe character '%s'", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToCharacter(x) }));
            }
        });
        this.currClassMacros = (Map<String, String>)Predef$.MODULE$.Map().empty().withDefault((Function1)new Serializable() {
            public final Nothing$ apply(final String x) {
                return RecipeLoader.this.error("Undefined class macro '%s'", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { x }));
            }
        });
        this.recipeStatements = (List<RecipeStatement>)List$.MODULE$.empty();
        this.recipeCounter = (Iterator<Object>)package$.MODULE$.Iterator().from(1);
    }
}
