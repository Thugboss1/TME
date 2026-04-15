// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import net.bdew.lib.recipes.Condition;
import scala.Function1;
import scala.Function0;
import net.bdew.lib.recipes.RecipeStatement;
import net.bdew.lib.recipes.gencfg.CsCfgSection;
import net.bdew.lib.recipes.gencfg.CfgEntry;
import scala.collection.immutable.List;
import net.bdew.lib.recipes.gencfg.CfgVal;
import net.bdew.lib.recipes.gencfg.CfgSection;
import net.bdew.lib.recipes.gencfg.EntryNumList;
import net.bdew.lib.recipes.gencfg.EntryStr;
import net.bdew.lib.recipes.gencfg.EntryDouble;
import net.bdew.lib.recipes.lootlist.EntryLootList;
import net.bdew.lib.recipes.lootlist.LootListParser$class;
import scala.Product;
import scala.Tuple2;
import net.bdew.lib.recipes.gencfg.GenericConfigParser;
import net.bdew.lib.recipes.gencfg.GenericConfigParser$class;
import net.bdew.lib.recipes.ConfigStatement;
import scala.util.parsing.combinator.Parsers;
import scala.reflect.ScalaSignature;
import net.bdew.lib.recipes.lootlist.LootListParser;
import net.bdew.lib.recipes.RecipeParser;

@ScalaSignature(bytes = "\u0006\u0001\t\rc\u0001B\u0001\u0003\u00015\u0011a\u0001U1sg\u0016\u0014(BA\u0002\u0005\u0003\u0019aw.\u00193fe*\u0011QAB\u0001\u0007G>tg-[4\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\r\u0001qa\u0003\b\u0012'!\tyA#D\u0001\u0011\u0015\t\t\"#A\u0004sK\u000eL\u0007/Z:\u000b\u0005MA\u0011a\u00017jE&\u0011Q\u0003\u0005\u0002\r%\u0016\u001c\u0017\u000e]3QCJ\u001cXM\u001d\t\u0003/ii\u0011\u0001\u0007\u0006\u00033A\taaZ3oG\u001a<\u0017BA\u000e\u0019\u0005M9UM\\3sS\u000e\u001cuN\u001c4jOB\u000b'o]3s!\ti\u0002%D\u0001\u001f\u0015\ty\u0002#\u0001\u0005m_>$H.[:u\u0013\t\tcD\u0001\bM_>$H*[:u!\u0006\u00148/\u001a:\u0011\u0005\r\"S\"\u0001\u0002\n\u0005\u0015\u0012!a\u0003)beN,'\u000fS5wKN\u0004\"aI\u0014\n\u0005!\u0012!!\u0004)beN,'/\u00117mK2,7\u000fC\u0003+\u0001\u0011\u00051&\u0001\u0004=S:LGO\u0010\u000b\u0002YA\u00111\u0005\u0001\u0005\u0006]\u0001!\teL\u0001\u0010e\u0016\u001c\u0017\u000e]3Ti\u0006$X-\\3oiV\t\u0001\u0007E\u00022euj\u0011\u0001A\u0005\u0003\u0003MJ!\u0001N\u001b\u0003\u000fA\u000b'o]3sg*\u0011agN\u0001\u000bG>l'-\u001b8bi>\u0014(B\u0001\u001d:\u0003\u001d\u0001\u0018M]:j]\u001eT!AO\u001e\u0002\tU$\u0018\u000e\u001c\u0006\u0002y\u0005)1oY1mCB\u0011qBP\u0005\u0003\u007fA\u0011qBU3dSB,7\u000b^1uK6,g\u000e\u001e\u0005\u0006\u0003\u0002!\tAQ\u0001\b[V$\u0018mZ3o+\u0005\u0019\u0005cA\u00193\tB\u00111%R\u0005\u0003\r\n\u0011\u0011BU:NkR\fw-\u001a8\t\u000b!\u0003A\u0011A%\u0002\u0007\u0011t\u0017-F\u0001K!\r\t$g\u0013\t\u0003G1K!!\u0014\u0002\u0003\u0017I\u001bH*[9vS\u0012$e*\u0011\u0005\u0006\u001f\u0002!\t\u0001U\u0001\baJ|G/Z5o+\u0005\t\u0006cA\u00193%B\u00111eU\u0005\u0003)\n\u0011\u0011BU:Qe>$X-\u001b8\t\u000bY\u0003A\u0011A,\u0002\u001b\rD\u0017M],ji\"\u001cu.\u001e8u+\u0005A\u0006cA\u001933B!!lW/a\u001b\u0005Y\u0014B\u0001/<\u0005\u0019!V\u000f\u001d7feA\u0011!LX\u0005\u0003?n\u0012Aa\u00115beB\u0011!,Y\u0005\u0003En\u00121!\u00138u\u0011\u0015!\u0007\u0001\"\u0001f\u0003!\t7o]3nE2LX#\u00014\u0011\u0007E\u0012t\r\u0005\u0002$Q&\u0011\u0011N\u0001\u0002\u000b%N\f5o]3nE2L\b\"B6\u0001\t\u0003a\u0017AD8oK>\u0013X*\u00198z\tJ|\u0007o]\u000b\u0002[B\u0019\u0011G\r8\u0011\u0007=$h/D\u0001q\u0015\t\t(/A\u0005j[6,H/\u00192mK*\u00111oO\u0001\u000bG>dG.Z2uS>t\u0017BA;q\u0005\u0011a\u0015n\u001d;\u0011\ti[vO\u001f\t\u00035bL!!_\u001e\u0003\r\u0011{WO\u00197f%\u0019YX0!\u0001\u0002\b\u0019!A\u0010\u0001\u0001{\u00051a$/\u001a4j]\u0016lWM\u001c;?!\tQf0\u0003\u0002\u0000w\t9\u0001K]8ek\u000e$\bc\u0001.\u0002\u0004%\u0019\u0011QA\u001e\u0003\u0019M+'/[1mSj\f'\r\\3\u0011\u0007=\tI!C\u0002\u0002\fA\u0011\u0001b\u0015;bG.\u0014VM\u001a\u0005\b\u0003\u001f\u0001A\u0011AA\t\u0003%1G.^5e'B,7-\u0006\u0002\u0002\u0014A!\u0011GMA\u000b!\r\u0019\u0013qC\u0005\u0004\u00033\u0011!!\u0003$mk&$7\u000b]3d\u0011\u001d\ti\u0002\u0001C\u0001\u0003?\tA\"\\1zE\u0016\u0014V\r\u001d7bG\u0016,\"!!\t\u0011\tE\u0012\u00141\u0005\n\b\u0003Ki\u0018\u0011AA\u0014\r\u0015a\b\u0001AA\u0012!\r\u0019\u0013\u0011F\u0005\u0004\u0003W\u0011!A\u0003*fG&\u0004X-T8eK\"9\u0011q\u0006\u0001\u0005\u0002\u0005E\u0012\u0001C:rk\u0016,'0\u001a:\u0016\u0005\u0005M\u0002\u0003B\u00193\u0003k\u00012aIA\u001c\u0013\r\tID\u0001\u0002\u000b%N\u001c\u0016/^3fu\u0016\u0014\bbBA\u001f\u0001\u0011\u0005\u0011qH\u0001\u000bG\u0016tGO]5gk\u001e,WCAA!!\u0011\t$'a\u0011\u0011\u0007\r\n)%C\u0002\u0002H\t\u0011ABU:DK:$(/\u001b4vO\u0016Dq!a\u0013\u0001\t\u0003\ty$\u0001\tdK:$(/\u001b4vO\u0016,\u0005\u0010^3oI\"9\u0011q\n\u0001\u0005\u0002\u0005E\u0013!D7s)\u0016l\u0007/\u001a:biV\u0014X-\u0006\u0002\u0002TA!\u0011GMA+!\r\u0019\u0013qK\u0005\u0004\u00033\u0012!aD'SKF$V-\u001c9fe\u0006$XO]3\t\u000f\u0005u\u0003\u0001\"\u0001\u0002`\u0005QQN\u001d%v[&$\u0017\u000e^=\u0016\u0005\u0005\u0005\u0004\u0003B\u00193\u0003G\u00022aIA3\u0013\r\t9G\u0001\u0002\r\u001bJ+\u0017\u000fS;nS\u0012LG/\u001f\u0005\b\u0003W\u0002A\u0011AA7\u0003\u001di'OQ5p[\u0016,\"!a\u001c\u0011\tE\u0012\u0014\u0011\u000f\t\u0004G\u0005M\u0014bAA;\u0005\tIQJU3r\u0005&|W.\u001a\u0005\b\u0003s\u0002A\u0011AA>\u0003\u001di'O\u00117pG.,\"!! \u0011\tE\u0012\u0014q\u0010\t\u0004G\u0005\u0005\u0015bAAB\u0005\tIQJU3r\u00052|7m\u001b\u0005\b\u0003\u000f\u0003A\u0011AAE\u0003-iW\u000f^1uS>t'+Z9\u0016\u0005\u0005-\u0005\u0003B\u00193\u0003\u001b\u0013r!a$~\u0003\u0003\t\tJB\u0003}\u0001\u0001\ti\tE\u0002$\u0003'K1!!&\u0003\u0005MiU\u000f^1uS>t'+Z9vSJ,W.\u001a8u\u0011\u001d\tI\n\u0001C\u0001\u00037\u000b!b\u001d;NkR\fG/[8o+\t\ti\n\u0005\u00032e\u0005}\u0005cA\u0012\u0002\"&\u0019\u00111\u0015\u0002\u0003\u0015I\u001bX*\u001e;bi&|g\u000eC\u0004\u0002(\u0002!\t%!+\u0002\u0011\r4w-\u00128uef,\"!a+\u0011\tE\u0012\u0014Q\u0016\n\b\u0003_k\u0018\u0011AAY\r\u0015a\b\u0001AAW!\r9\u00121W\u0005\u0004\u0003kC\"\u0001C\"gO\u0016sGO]=\t\u000f\u0005e\u0006\u0001\"\u0001\u0002<\u000611MZ4BI\u0012,\"!!0\u0011\tE\u0012\u0014q\u0018\t\u0004/\u0005\u0005\u0017bAAb1\t11IZ4WC2Dq!a2\u0001\t\u0003\tY,\u0001\u0004dM\u001elU\u000f\u001c\u0005\b\u0003\u0017\u0004A\u0011AA^\u0003\u0019\u0019gmZ*vE\"9\u0011q\u001a\u0001\u0005\u0002\u0005m\u0016AB2gO\u0012Kg\u000fC\u0004\u0002T\u0002!\t!!6\u0002\u0017\rtG\rS1wKJ{w\u000e^\u000b\u0003\u0003/\u0004B!\r\u001a\u0002ZB\u00191%a7\n\u0007\u0005u'AA\u0006D]\u0012D\u0015M^3S_>$\bbBAq\u0001\u0011\u0005\u00131]\u0001\nG>tG-\u001b;j_:,\"!!:\u0011\tE\u0012\u0014q\u001d\t\u0004\u001f\u0005%\u0018bAAv!\tI1i\u001c8eSRLwN\u001c\u0005\b\u0003_\u0004A\u0011AAy\u0003E\u0019\b/Z2Ba&\f'/_+qOJ\fG-Z\u000b\u0003\u0003g\u0004B!\r\u001a\u0002vB\u00191%a>\n\u0007\u0005e(A\u0001\nTi\u0006\u001c7.\u00119jCJLX\u000b]4sC\u0012,\u0007bBA\u007f\u0001\u0011\u0005\u0011q`\u0001\u000egB,7\rS8oKf\u001cu.\u001c2\u0016\u0005\t\u0005\u0001\u0003B\u00193\u0005\u0007\u00012a\tB\u0003\u0013\r\u00119A\u0001\u0002\u000f'R\f7m\u001b%p]\u0016L8i\\7c\u0011\u001d\u0011Y\u0001\u0001C\u0001\u0005\u001b\tQb\u001d9fG\"{g.Z=Ee>\u0004XC\u0001B\b!\u0011\t$G!\u0005\u0011\u0007\r\u0012\u0019\"C\u0002\u0003\u0016\t\u0011ab\u0015;bG.DuN\\3z\tJ|\u0007\u000fC\u0004\u0003\u001a\u0001!\tEa\u0007\u0002\tM\u0004XmY\u000b\u0003\u0005;\u0001B!\r\u001a\u0003 I9!\u0011E?\u0002\u0002\u0005\u001da!\u0002?\u0001\u0001\t}\u0001\"\u0004B\u0013\u0001A\u0005\u0019\u0011!A\u0005\n=\u00129#A\u000btkB,'\u000f\n:fG&\u0004Xm\u0015;bi\u0016lWM\u001c;\n\u00059\"\u0002B\u0004B\u0016\u0001A\u0005\u0019\u0011!A\u0005\n\u0005%&QF\u0001\u000fgV\u0004XM\u001d\u0013dM\u001e,e\u000e\u001e:z\u0013\r\t9K\u0007\u0005\u000f\u0005c\u0001\u0001\u0013aA\u0001\u0002\u0013%\u00111\u001dB\u001a\u0003=\u0019X\u000f]3sI\r|g\u000eZ5uS>t\u0017bAAq)!q!q\u0007\u0001\u0011\u0002\u0007\u0005\t\u0011\"\u0003\u0003:\t\u0005\u0013AC:va\u0016\u0014He\u001d9fGV\u0011!1\b\t\u0005cI\u0012iDE\u0004\u0003@u\f\t!a\u0002\u0007\u000bq\u0004\u0001A!\u0010\n\u0007\teA\u0003")
public class Parser extends RecipeParser implements LootListParser, ParserHives, ParserAlleles
{
    public Parsers.Parser<ConfigStatement> configStatement() {
        return (Parsers.Parser<ConfigStatement>)ParserAlleles$class.configStatement(this);
    }
    
    public Parsers.Parser<Tuple2<Object, Product>> dropsEntry() {
        return (Parsers.Parser<Tuple2<Object, Product>>)LootListParser$class.dropsEntry((LootListParser)this);
    }
    
    public Parsers.Parser<EntryLootList> ceDrops() {
        return (Parsers.Parser<EntryLootList>)LootListParser$class.ceDrops((LootListParser)this);
    }
    
    public Parsers.Parser<Product> cfgValue() {
        return (Parsers.Parser<Product>)LootListParser$class.cfgValue((LootListParser)this);
    }
    
    public Parsers.Parser<Object> signedNumber() {
        return (Parsers.Parser<Object>)GenericConfigParser$class.signedNumber((GenericConfigParser)this);
    }
    
    public Parsers.Parser<EntryDouble> cvNum() {
        return (Parsers.Parser<EntryDouble>)GenericConfigParser$class.cvNum((GenericConfigParser)this);
    }
    
    public Parsers.Parser<EntryStr> cvStr() {
        return (Parsers.Parser<EntryStr>)GenericConfigParser$class.cvStr((GenericConfigParser)this);
    }
    
    public Parsers.Parser<EntryNumList> cvNumList() {
        return (Parsers.Parser<EntryNumList>)GenericConfigParser$class.cvNumList((GenericConfigParser)this);
    }
    
    public Parsers.Parser<CfgSection> ceSub() {
        return (Parsers.Parser<CfgSection>)GenericConfigParser$class.ceSub((GenericConfigParser)this);
    }
    
    public Parsers.Parser<CfgVal> ceAssign() {
        return (Parsers.Parser<CfgVal>)GenericConfigParser$class.ceAssign((GenericConfigParser)this);
    }
    
    public Parsers.Parser<Tuple2<String, List<CfgEntry>>> cfgBlock() {
        return (Parsers.Parser<Tuple2<String, List<CfgEntry>>>)GenericConfigParser$class.cfgBlock((GenericConfigParser)this);
    }
    
    public Parsers.Parser<CsCfgSection> statementCfg() {
        return (Parsers.Parser<CsCfgSection>)GenericConfigParser$class.statementCfg((GenericConfigParser)this);
    }
    
    public Parsers.Parser<RecipeStatement> recipeStatement() {
        return (Parsers.Parser<RecipeStatement>)this.mutagen().$bar((Function0)new Parser$$anonfun$recipeStatement.Parser$$anonfun$recipeStatement$1(this)).$bar((Function0)new Parser$$anonfun$recipeStatement.Parser$$anonfun$recipeStatement$2(this)).$bar((Function0)new Parser$$anonfun$recipeStatement.Parser$$anonfun$recipeStatement$3(this)).$bar((Function0)new Parser$$anonfun$recipeStatement.Parser$$anonfun$recipeStatement$4(this)).$bar((Function0)new Parser$$anonfun$recipeStatement.Parser$$anonfun$recipeStatement$5(this)).$bar((Function0)new Parser$$anonfun$recipeStatement.Parser$$anonfun$recipeStatement$6(this)).$bar((Function0)new Parser$$anonfun$recipeStatement.Parser$$anonfun$recipeStatement$7(this)).$bar((Function0)new Parser$$anonfun$recipeStatement.Parser$$anonfun$recipeStatement$8(this));
    }
    
    public Parsers.Parser<RsMutagen> mutagen() {
        return (Parsers.Parser<RsMutagen>)this.literal("mutagen").$tilde$greater((Function0)new Parser$$anonfun$mutagen.Parser$$anonfun$mutagen$1(this)).$tilde$greater((Function0)new Parser$$anonfun$mutagen.Parser$$anonfun$mutagen$2(this)).$tilde((Function0)new Parser$$anonfun$mutagen.Parser$$anonfun$mutagen$3(this)).$up$up((Function1)new Parser$$anonfun$mutagen.Parser$$anonfun$mutagen$4(this));
    }
    
    public Parsers.Parser<RsLiquidDNA> dna() {
        return (Parsers.Parser<RsLiquidDNA>)this.literal("dna").$tilde$greater((Function0)new Parser$$anonfun$dna.Parser$$anonfun$dna$1(this)).$tilde$greater((Function0)new Parser$$anonfun$dna.Parser$$anonfun$dna$2(this)).$tilde((Function0)new Parser$$anonfun$dna.Parser$$anonfun$dna$3(this)).$up$up((Function1)new Parser$$anonfun$dna.Parser$$anonfun$dna$4(this));
    }
    
    public Parsers.Parser<RsProtein> protein() {
        return (Parsers.Parser<RsProtein>)this.literal("protein").$tilde$greater((Function0)new Parser$$anonfun$protein.Parser$$anonfun$protein$1(this)).$tilde$greater((Function0)new Parser$$anonfun$protein.Parser$$anonfun$protein$2(this)).$tilde((Function0)new Parser$$anonfun$protein.Parser$$anonfun$protein$3(this)).$up$up((Function1)new Parser$$anonfun$protein.Parser$$anonfun$protein$4(this));
    }
    
    public Parsers.Parser<Tuple2<Object, Object>> charWithCount() {
        return (Parsers.Parser<Tuple2<Object, Object>>)this.recipeChar().$tilde((Function0)new Parser$$anonfun$charWithCount.Parser$$anonfun$charWithCount$1(this)).$up$up((Function1)new Parser$$anonfun$charWithCount.Parser$$anonfun$charWithCount$2(this));
    }
    
    public Parsers.Parser<RsAssembly> assembly() {
        return (Parsers.Parser<RsAssembly>)this.literal("assembly").$tilde$greater((Function0)new Parser$$anonfun$assembly.Parser$$anonfun$assembly$1(this)).$tilde$greater((Function0)new Parser$$anonfun$assembly.Parser$$anonfun$assembly$2(this)).$tilde((Function0)new Parser$$anonfun$assembly.Parser$$anonfun$assembly$3(this)).$tilde((Function0)new Parser$$anonfun$assembly.Parser$$anonfun$assembly$4(this)).$tilde((Function0)new Parser$$anonfun$assembly.Parser$$anonfun$assembly$5(this)).$up$up((Function1)new Parser$$anonfun$assembly.Parser$$anonfun$assembly$6(this));
    }
    
    public Parsers.Parser<List<Tuple2<Object, Product>>> oneOrManyDrops() {
        return (Parsers.Parser<List<Tuple2<Object, Product>>>)this.dropsEntry().$up$up((Function1)new Parser$$anonfun$oneOrManyDrops.Parser$$anonfun$oneOrManyDrops$1(this)).$bar((Function0)new Parser$$anonfun$oneOrManyDrops.Parser$$anonfun$oneOrManyDrops$2(this)).$bar((Function0)new Parser$$anonfun$oneOrManyDrops.Parser$$anonfun$oneOrManyDrops$3(this));
    }
    
    public Parsers.Parser<FluidSpec> fluidSpec() {
        return (Parsers.Parser<FluidSpec>)this.str().$tilde((Function0)new Parser$$anonfun$fluidSpec.Parser$$anonfun$fluidSpec$1(this)).$up$up((Function1)new Parser$$anonfun$fluidSpec.Parser$$anonfun$fluidSpec$2(this));
    }
    
    public Parsers.Parser<Product> maybeReplace() {
        return (Parsers.Parser<Product>)this.literal("REPLACE").$qmark().$up$up((Function1)new Parser$$anonfun$maybeReplace.Parser$$anonfun$maybeReplace$1(this));
    }
    
    public Parsers.Parser<RsSqueezer> squeezer() {
        return (Parsers.Parser<RsSqueezer>)this.literal("squeezer").$tilde$greater((Function0)new Parser$$anonfun$squeezer.Parser$$anonfun$squeezer$1(this)).$tilde$greater((Function0)new Parser$$anonfun$squeezer.Parser$$anonfun$squeezer$2(this)).$tilde((Function0)new Parser$$anonfun$squeezer.Parser$$anonfun$squeezer$3(this)).$tilde((Function0)new Parser$$anonfun$squeezer.Parser$$anonfun$squeezer$4(this)).$tilde((Function0)new Parser$$anonfun$squeezer.Parser$$anonfun$squeezer$5(this)).$tilde((Function0)new Parser$$anonfun$squeezer.Parser$$anonfun$squeezer$6(this)).$up$up((Function1)new Parser$$anonfun$squeezer.Parser$$anonfun$squeezer$7(this));
    }
    
    public Parsers.Parser<RsCentrifuge> centrifuge() {
        return (Parsers.Parser<RsCentrifuge>)this.literal("centrifuge").$tilde$greater((Function0)new Parser$$anonfun$centrifuge.Parser$$anonfun$centrifuge$1(this)).$tilde$greater((Function0)new Parser$$anonfun$centrifuge.Parser$$anonfun$centrifuge$2(this)).$tilde((Function0)new Parser$$anonfun$centrifuge.Parser$$anonfun$centrifuge$3(this)).$tilde((Function0)new Parser$$anonfun$centrifuge.Parser$$anonfun$centrifuge$4(this)).$tilde((Function0)new Parser$$anonfun$centrifuge.Parser$$anonfun$centrifuge$5(this)).$up$up((Function1)new Parser$$anonfun$centrifuge.Parser$$anonfun$centrifuge$6(this));
    }
    
    public Parsers.Parser<RsCentrifuge> centrifugeExtend() {
        return (Parsers.Parser<RsCentrifuge>)this.literal("centrifuge").$tilde$greater((Function0)new Parser$$anonfun$centrifugeExtend.Parser$$anonfun$centrifugeExtend$1(this)).$tilde$greater((Function0)new Parser$$anonfun$centrifugeExtend.Parser$$anonfun$centrifugeExtend$2(this)).$tilde$greater((Function0)new Parser$$anonfun$centrifugeExtend.Parser$$anonfun$centrifugeExtend$3(this)).$tilde((Function0)new Parser$$anonfun$centrifugeExtend.Parser$$anonfun$centrifugeExtend$4(this)).$up$up((Function1)new Parser$$anonfun$centrifugeExtend.Parser$$anonfun$centrifugeExtend$5(this));
    }
    
    public Parsers.Parser<MReqTemperature> mrTemperature() {
        return (Parsers.Parser<MReqTemperature>)this.literal("Req").$tilde$greater((Function0)new Parser$$anonfun$mrTemperature.Parser$$anonfun$mrTemperature$1(this)).$tilde$greater((Function0)new Parser$$anonfun$mrTemperature.Parser$$anonfun$mrTemperature$2(this)).$up$up((Function1)MReqTemperature$.MODULE$);
    }
    
    public Parsers.Parser<MReqHumidity> mrHumidity() {
        return (Parsers.Parser<MReqHumidity>)this.literal("Req").$tilde$greater((Function0)new Parser$$anonfun$mrHumidity.Parser$$anonfun$mrHumidity$1(this)).$tilde$greater((Function0)new Parser$$anonfun$mrHumidity.Parser$$anonfun$mrHumidity$2(this)).$up$up((Function1)MReqHumidity$.MODULE$);
    }
    
    public Parsers.Parser<MReqBiome> mrBiome() {
        return (Parsers.Parser<MReqBiome>)this.literal("Req").$tilde$greater((Function0)new Parser$$anonfun$mrBiome.Parser$$anonfun$mrBiome$1(this)).$tilde$greater((Function0)new Parser$$anonfun$mrBiome.Parser$$anonfun$mrBiome$2(this)).$up$up((Function1)MReqBiome$.MODULE$);
    }
    
    public Parsers.Parser<MReqBlock> mrBlock() {
        return (Parsers.Parser<MReqBlock>)this.literal("Req").$tilde$greater((Function0)new Parser$$anonfun$mrBlock.Parser$$anonfun$mrBlock$1(this)).$tilde$greater((Function0)new Parser$$anonfun$mrBlock.Parser$$anonfun$mrBlock$2(this)).$up$up((Function1)MReqBlock$.MODULE$);
    }
    
    public Parsers.Parser<Product> mutationReq() {
        return (Parsers.Parser<Product>)this.mrTemperature().$bar((Function0)new Parser$$anonfun$mutationReq.Parser$$anonfun$mutationReq$1(this)).$bar((Function0)new Parser$$anonfun$mutationReq.Parser$$anonfun$mutationReq$2(this)).$bar((Function0)new Parser$$anonfun$mutationReq.Parser$$anonfun$mutationReq$3(this));
    }
    
    public Parsers.Parser<RsMutation> stMutation() {
        return (Parsers.Parser<RsMutation>)this.literal("secret").$qmark().$tilde((Function0)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$1(this)).$tilde((Function0)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$2(this)).$tilde((Function0)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$3(this)).$tilde((Function0)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$4(this)).$tilde((Function0)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$5(this)).$tilde((Function0)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$6(this)).$tilde((Function0)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$7(this)).$tilde((Function0)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$8(this)).$up$up((Function1)new Parser$$anonfun$stMutation.Parser$$anonfun$stMutation$9(this));
    }
    
    public Parsers.Parser<Product> cfgEntry() {
        return (Parsers.Parser<Product>)this.cfgAdd().$bar((Function0)new Parser$$anonfun$cfgEntry.Parser$$anonfun$cfgEntry$1(this)).$bar((Function0)new Parser$$anonfun$cfgEntry.Parser$$anonfun$cfgEntry$2(this)).$bar((Function0)new Parser$$anonfun$cfgEntry.Parser$$anonfun$cfgEntry$3(this)).$bar((Function0)new Parser$$anonfun$cfgEntry.Parser$$anonfun$cfgEntry$4(this));
    }
    
    public Parsers.Parser<CfgVal> cfgAdd() {
        return (Parsers.Parser<CfgVal>)this.ident().$tilde((Function0)new Parser$$anonfun$cfgAdd.Parser$$anonfun$cfgAdd$1(this)).$up$up((Function1)new Parser$$anonfun$cfgAdd.Parser$$anonfun$cfgAdd$2(this));
    }
    
    public Parsers.Parser<CfgVal> cfgMul() {
        return (Parsers.Parser<CfgVal>)this.ident().$tilde((Function0)new Parser$$anonfun$cfgMul.Parser$$anonfun$cfgMul$1(this)).$up$up((Function1)new Parser$$anonfun$cfgMul.Parser$$anonfun$cfgMul$2(this));
    }
    
    public Parsers.Parser<CfgVal> cfgSub() {
        return (Parsers.Parser<CfgVal>)this.ident().$tilde((Function0)new Parser$$anonfun$cfgSub.Parser$$anonfun$cfgSub$1(this)).$up$up((Function1)new Parser$$anonfun$cfgSub.Parser$$anonfun$cfgSub$2(this));
    }
    
    public Parsers.Parser<CfgVal> cfgDiv() {
        return (Parsers.Parser<CfgVal>)this.ident().$tilde((Function0)new Parser$$anonfun$cfgDiv.Parser$$anonfun$cfgDiv$1(this)).$up$up((Function1)new Parser$$anonfun$cfgDiv.Parser$$anonfun$cfgDiv$2(this));
    }
    
    public Parsers.Parser<CndHaveRoot> cndHaveRoot() {
        return (Parsers.Parser<CndHaveRoot>)this.literal("HaveForestryModule").$tilde$greater((Function0)new Parser$$anonfun$cndHaveRoot.Parser$$anonfun$cndHaveRoot$1(this)).$up$up((Function1)CndHaveRoot$.MODULE$);
    }
    
    public Parsers.Parser<Condition> condition() {
        return (Parsers.Parser<Condition>)this.cndHaveRoot().$bar((Function0)new Parser$$anonfun$condition.Parser$$anonfun$condition$1(this));
    }
    
    public Parsers.Parser<StackApiaryUpgrade> specApiaryUpgrade() {
        return (Parsers.Parser<StackApiaryUpgrade>)this.literal("ApiaryUpgrade").$tilde$greater((Function0)new Parser$$anonfun$specApiaryUpgrade.Parser$$anonfun$specApiaryUpgrade$1(this)).$tilde$greater((Function0)new Parser$$anonfun$specApiaryUpgrade.Parser$$anonfun$specApiaryUpgrade$2(this)).$up$up((Function1)StackApiaryUpgrade$.MODULE$);
    }
    
    public Parsers.Parser<StackHoneyComb> specHoneyComb() {
        return (Parsers.Parser<StackHoneyComb>)this.literal("HoneyComb").$tilde$greater((Function0)new Parser$$anonfun$specHoneyComb.Parser$$anonfun$specHoneyComb$1(this)).$tilde$greater((Function0)new Parser$$anonfun$specHoneyComb.Parser$$anonfun$specHoneyComb$2(this)).$up$up((Function1)StackHoneyComb$.MODULE$);
    }
    
    public Parsers.Parser<StackHoneyDrop> specHoneyDrop() {
        return (Parsers.Parser<StackHoneyDrop>)this.literal("HoneyDrop").$tilde$greater((Function0)new Parser$$anonfun$specHoneyDrop.Parser$$anonfun$specHoneyDrop$1(this)).$tilde$greater((Function0)new Parser$$anonfun$specHoneyDrop.Parser$$anonfun$specHoneyDrop$2(this)).$up$up((Function1)StackHoneyDrop$.MODULE$);
    }
    
    public Parsers.Parser<Product> spec() {
        return (Parsers.Parser<Product>)this.specApiaryUpgrade().$bar((Function0)new Parser$$anonfun$spec.Parser$$anonfun$spec$1(this)).$bar((Function0)new Parser$$anonfun$spec.Parser$$anonfun$spec$2(this)).$bar((Function0)new Parser$$anonfun$spec.Parser$$anonfun$spec$3(this));
    }
    
    public Parser() {
        GenericConfigParser$class.$init$((GenericConfigParser)this);
        LootListParser$class.$init$((LootListParser)this);
        ParserHives$class.$init$(this);
        ParserAlleles$class.$init$(this);
    }
}
