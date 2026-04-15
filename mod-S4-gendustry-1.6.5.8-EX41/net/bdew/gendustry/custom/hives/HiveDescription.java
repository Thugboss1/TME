// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import net.bdew.lib.PimpVanilla$;
import net.bdew.lib.rich.RichBlockPos$;
import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.collection.Seq;
import scala.runtime.BoxesRunTime;
import scala.Predef$;
import net.bdew.gendustry.Gendustry$;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import scala.collection.mutable.StringBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import scala.Function1;
import scala.Tuple10;
import scala.Option;
import forestry.api.apiculture.hives.IHiveGen;
import forestry.api.apiculture.IHiveDrop;
import scala.collection.immutable.List;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.world.biome.Biome;
import scala.collection.immutable.Set;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import forestry.api.apiculture.hives.IHiveDescription;

@ScalaSignature(bytes = "\u0006\u0001\t-h\u0001B\u0001\u0003\u00016\u0011q\u0002S5wK\u0012+7o\u0019:jaRLwN\u001c\u0006\u0003\u0007\u0011\tQ\u0001[5wKNT!!\u0002\u0004\u0002\r\r,8\u000f^8n\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001aBF\u0011(!\tyA#D\u0001\u0011\u0015\t\t\"#\u0001\u0003mC:<'\"A\n\u0002\t)\fg/Y\u0005\u0003+A\u0011aa\u00142kK\u000e$\bCA\f \u001b\u0005A\"BA\u0002\u001a\u0015\tQ2$\u0001\u0006ba&\u001cW\u000f\u001c;ve\u0016T!\u0001H\u000f\u0002\u0007\u0005\u0004\u0018NC\u0001\u001f\u0003!1wN]3tiJL\u0018B\u0001\u0011\u0019\u0005AI\u0005*\u001b<f\t\u0016\u001c8M]5qi&|g\u000e\u0005\u0002#K5\t1EC\u0001%\u0003\u0015\u00198-\u00197b\u0013\t13EA\u0004Qe>$Wo\u0019;\u0011\u0005\tB\u0013BA\u0015$\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!Y\u0003A!f\u0001\n\u0003a\u0013AA5e+\u0005i\u0003C\u0001\u00182\u001d\t\u0011s&\u0003\u00021G\u00051\u0001K]3eK\u001aL!AM\u001a\u0003\rM#(/\u001b8h\u0015\t\u00014\u0005\u0003\u00056\u0001\tE\t\u0015!\u0003.\u0003\rIG\r\t\u0005\to\u0001\u0011)\u001a!C\u0001q\u000511\r[1oG\u0016,\u0012!\u000f\t\u0003EiJ!aO\u0012\u0003\u000b\u0019cw.\u0019;\t\u0011u\u0002!\u0011#Q\u0001\ne\nqa\u00195b]\u000e,\u0007\u0005\u0003\u0005@\u0001\tU\r\u0011\"\u0001A\u0003\u0011IX*\u001b8\u0016\u0003\u0005\u0003\"A\t\"\n\u0005\r\u001b#aA%oi\"AQ\t\u0001B\tB\u0003%\u0011)A\u0003z\u001b&t\u0007\u0005\u0003\u0005H\u0001\tU\r\u0011\"\u0001A\u0003\u0011IX*\u0019=\t\u0011%\u0003!\u0011#Q\u0001\n\u0005\u000bQ!_'bq\u0002B\u0001b\u0013\u0001\u0003\u0016\u0004%\t\u0001T\u0001\u000bm\u0006d\u0017\u000e\u001a\"j_6,W#A'\u0011\u00079r\u0005+\u0003\u0002Pg\t\u00191+\u001a;\u0011\u0005ECV\"\u0001*\u000b\u0005M#\u0016!\u00022j_6,'BA+W\u0003\u00159xN\u001d7e\u0015\t9&\"A\u0005nS:,7M]1gi&\u0011\u0011L\u0015\u0002\u0006\u0005&|W.\u001a\u0005\t7\u0002\u0011\t\u0012)A\u0005\u001b\u0006Ya/\u00197jI\nKw.\\3!\u0011!i\u0006A!f\u0001\n\u0003q\u0016\u0001\u0005<bY&$G+Z7qKJ\fG/\u001e:f+\u0005y\u0006c\u0001\u0018OAB\u0011\u0011\rZ\u0007\u0002E*\u00111mG\u0001\u0005G>\u0014X-\u0003\u0002fE\nyQI\\;n)\u0016l\u0007/\u001a:biV\u0014X\r\u0003\u0005h\u0001\tE\t\u0015!\u0003`\u0003E1\u0018\r\\5e)\u0016l\u0007/\u001a:biV\u0014X\r\t\u0005\tS\u0002\u0011)\u001a!C\u0001U\u0006ia/\u00197jI\"+X.\u001b3jif,\u0012a\u001b\t\u0004]9c\u0007CA1n\u0013\tq'M\u0001\u0007F]Vl\u0007*^7jI&$\u0018\u0010\u0003\u0005q\u0001\tE\t\u0015!\u0003l\u000391\u0018\r\\5e\u0011Vl\u0017\u000eZ5us\u0002B\u0001B\u001d\u0001\u0003\u0016\u0004%\ta]\u0001\u000bG>tG-\u001b;j_:\u001cX#\u0001;\u0011\tUl\u0018\u0011\u0001\b\u0003mnt!a\u001e>\u000e\u0003aT!!\u001f\u0007\u0002\rq\u0012xn\u001c;?\u0013\u0005!\u0013B\u0001?$\u0003\u001d\u0001\u0018mY6bO\u0016L!A`@\u0003\t1K7\u000f\u001e\u0006\u0003y\u000e\u0002B!a\u0001\u0002\u00065\t!!C\u0002\u0002\b\t\u0011!\u0003S5wKN\u0003\u0018m\u001e8D_:$\u0017\u000e^5p]\"I\u00111\u0002\u0001\u0003\u0012\u0003\u0006I\u0001^\u0001\fG>tG-\u001b;j_:\u001c\b\u0005\u0003\u0006\u0002\u0010\u0001\u0011)\u001a!C\u0001\u0003#\tQ\u0001\u001a:paN,\"!a\u0005\u0011\tUl\u0018Q\u0003\t\u0005\u0003/\tI\"D\u0001\u001a\u0013\r\tY\"\u0007\u0002\n\u0013\"Kg/\u001a#s_BD!\"a\b\u0001\u0005#\u0005\u000b\u0011BA\n\u0003\u0019!'o\u001c9tA!Q\u00111\u0005\u0001\u0003\u0016\u0004%\t!!\n\u0002\u0015M\u0004\u0018m\u001e8EK\n,x-\u0006\u0002\u0002(A\u0019!%!\u000b\n\u0007\u0005-2EA\u0004C_>dW-\u00198\t\u0015\u0005=\u0002A!E!\u0002\u0013\t9#A\u0006ta\u0006<h\u000eR3ck\u001e\u0004\u0003bBA\u001a\u0001\u0011\u0005\u0011QG\u0001\u0007y%t\u0017\u000e\u001e \u0015-\u0005]\u0012\u0011HA\u001e\u0003{\ty$!\u0011\u0002D\u0005\u0015\u0013qIA%\u0003\u0017\u00022!a\u0001\u0001\u0011\u0019Y\u0013\u0011\u0007a\u0001[!1q'!\rA\u0002eBaaPA\u0019\u0001\u0004\t\u0005BB$\u00022\u0001\u0007\u0011\t\u0003\u0004L\u0003c\u0001\r!\u0014\u0005\u0007;\u0006E\u0002\u0019A0\t\r%\f\t\u00041\u0001l\u0011\u0019\u0011\u0018\u0011\u0007a\u0001i\"A\u0011qBA\u0019\u0001\u0004\t\u0019\u0002\u0003\u0005\u0002$\u0005E\u0002\u0019AA\u0014\u0011\u001d\ty\u0005\u0001C!\u0003#\nQbZ3u\u00052|7m[*uCR,GCAA*!\u0011\t)&a\u0018\u000e\u0005\u0005]#\u0002BA-\u00037\nQa\u001d;bi\u0016T1!!\u0018W\u0003\u0015\u0011Gn\\2l\u0013\u0011\t\t'a\u0016\u0003\u0017%\u0013En\\2l'R\fG/\u001a\u0005\n\u0003K\u0002!\u0019!C!\u0003O\n!bZ3u\u0011&4XmR3o+\t\tIGE\u0003\u0002l9\t\u0019HB\u0004\u0002n\u0005=\u0004!!\u001b\u0003\u0019q\u0012XMZ5oK6,g\u000e\u001e \t\u0011\u0005E\u0004\u0001)A\u0005\u0003S\n1bZ3u\u0011&4XmR3oAA\u0019q#!\u001e\n\u0007\u0005]\u0004D\u0001\u0005J\u0011&4XmR3o\u0011!\tY\b\u0001b\u0001\n\u0003B\u0014\u0001D4fi\u001e+gn\u00115b]\u000e,\u0007bBA@\u0001\u0001\u0006I!O\u0001\u000eO\u0016$x)\u001a8DQ\u0006t7-\u001a\u0011\t\u000f\u0005\r\u0005\u0001\"\u0011\u0002\u0006\u0006Y\u0011n]$p_\u0012\u0014\u0015n\\7f)\u0011\t9#a\"\t\rM\u000b\t\t1\u0001Q\u0011\u001d\tY\t\u0001C!\u0003\u001b\u000ba\"[:H_>$\u0007*^7jI&$\u0018\u0010\u0006\u0003\u0002(\u0005=\u0005bBAI\u0003\u0013\u0003\r\u0001\\\u0001\tQVl\u0017\u000eZ5us\"9\u0011Q\u0013\u0001\u0005B\u0005]\u0015!E5t\u000f>|G\rV3na\u0016\u0014\u0018\r^;sKR!\u0011qEAM\u0011\u001d\tY*a%A\u0002\u0001\f1\u0002^3na\u0016\u0014\u0018\r^;sK\"9\u0011q\u0014\u0001\u0005B\u0005\u0005\u0016a\u00029pgR<UM\u001c\u000b\t\u0003G\u000bI+a-\u0002DB\u0019!%!*\n\u0007\u0005\u001d6E\u0001\u0003V]&$\bbB+\u0002\u001e\u0002\u0007\u00111\u0016\t\u0005\u0003[\u000by+D\u0001U\u0013\r\t\t\f\u0016\u0002\u0006/>\u0014H\u000e\u001a\u0005\t\u0003k\u000bi\n1\u0001\u00028\u0006!!/\u00198e!\u0011\tI,a0\u000e\u0005\u0005m&bAA_%\u0005!Q\u000f^5m\u0013\u0011\t\t-a/\u0003\rI\u000bg\u000eZ8n\u0011!\t)-!(A\u0002\u0005\u001d\u0017a\u00019pgB!\u0011\u0011ZAi\u001b\t\tYM\u0003\u0003\u0002N\u0006=\u0017\u0001B7bi\"T1!!0W\u0013\u0011\t\u0019.a3\u0003\u0011\tcwnY6Q_ND\u0011\"a6\u0001\u0003\u0003%\t!!7\u0002\t\r|\u0007/\u001f\u000b\u0017\u0003o\tY.!8\u0002`\u0006\u0005\u00181]As\u0003O\fI/a;\u0002n\"A1&!6\u0011\u0002\u0003\u0007Q\u0006\u0003\u00058\u0003+\u0004\n\u00111\u0001:\u0011!y\u0014Q\u001bI\u0001\u0002\u0004\t\u0005\u0002C$\u0002VB\u0005\t\u0019A!\t\u0011-\u000b)\u000e%AA\u00025C\u0001\"XAk!\u0003\u0005\ra\u0018\u0005\tS\u0006U\u0007\u0013!a\u0001W\"A!/!6\u0011\u0002\u0003\u0007A\u000f\u0003\u0006\u0002\u0010\u0005U\u0007\u0013!a\u0001\u0003'A!\"a\t\u0002VB\u0005\t\u0019AA\u0014\u0011%\t\t\u0010AI\u0001\n\u0003\t\u00190\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0005\u0005U(fA\u0017\u0002x.\u0012\u0011\u0011 \t\u0005\u0003w\u0014)!\u0004\u0002\u0002~*!\u0011q B\u0001\u0003%)hn\u00195fG.,GMC\u0002\u0003\u0004\r\n!\"\u00198o_R\fG/[8o\u0013\u0011\u00119!!@\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\rC\u0005\u0003\f\u0001\t\n\u0011\"\u0001\u0003\u000e\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012TC\u0001B\bU\rI\u0014q\u001f\u0005\n\u0005'\u0001\u0011\u0013!C\u0001\u0005+\tabY8qs\u0012\"WMZ1vYR$3'\u0006\u0002\u0003\u0018)\u001a\u0011)a>\t\u0013\tm\u0001!%A\u0005\u0002\tU\u0011AD2paf$C-\u001a4bk2$H\u0005\u000e\u0005\n\u0005?\u0001\u0011\u0013!C\u0001\u0005C\tabY8qs\u0012\"WMZ1vYR$S'\u0006\u0002\u0003$)\u001aQ*a>\t\u0013\t\u001d\u0002!%A\u0005\u0002\t%\u0012AD2paf$C-\u001a4bk2$HEN\u000b\u0003\u0005WQ3aXA|\u0011%\u0011y\u0003AI\u0001\n\u0003\u0011\t$\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001c\u0016\u0005\tM\"fA6\u0002x\"I!q\u0007\u0001\u0012\u0002\u0013\u0005!\u0011H\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00139+\t\u0011YDK\u0002u\u0003oD\u0011Ba\u0010\u0001#\u0003%\tA!\u0011\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%sU\u0011!1\t\u0016\u0005\u0003'\t9\u0010C\u0005\u0003H\u0001\t\n\u0011\"\u0001\u0003J\u0005y1m\u001c9zI\u0011,g-Y;mi\u0012\n\u0004'\u0006\u0002\u0003L)\"\u0011qEA|\u0011%\u0011y\u0005AA\u0001\n\u0003\u0012\t&A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0003\u0005'\u00022a\u0004B+\u0013\t\u0011\u0004\u0003\u0003\u0005\u0003Z\u0001\t\t\u0011\"\u0001A\u00031\u0001(o\u001c3vGR\f%/\u001b;z\u0011%\u0011i\u0006AA\u0001\n\u0003\u0011y&\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\t\t\u0005$q\r\t\u0004E\t\r\u0014b\u0001B3G\t\u0019\u0011I\\=\t\u0013\t%$1LA\u0001\u0002\u0004\t\u0015a\u0001=%c!I!Q\u000e\u0001\u0002\u0002\u0013\u0005#qN\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011!\u0011\u000f\t\u0007\u0005g\u0012IH!\u0019\u000e\u0005\tU$b\u0001B<G\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\t\tm$Q\u000f\u0002\t\u0013R,'/\u0019;pe\"I!q\u0010\u0001\u0002\u0002\u0013\u0005!\u0011Q\u0001\tG\u0006tW)];bYR!\u0011q\u0005BB\u0011)\u0011IG! \u0002\u0002\u0003\u0007!\u0011\r\u0005\n\u0005\u000f\u0003\u0011\u0011!C!\u0005\u0013\u000b\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002\u0003\"I!Q\u0012\u0001\u0002\u0002\u0013\u0005#qR\u0001\ti>\u001cFO]5oOR\u0011!1\u000b\u0005\n\u0005'\u0003\u0011\u0011!C!\u0005+\u000ba!Z9vC2\u001cH\u0003BA\u0014\u0005/C!B!\u001b\u0003\u0012\u0006\u0005\t\u0019\u0001B1\u000f%\u0011YJAA\u0001\u0012\u0003\u0011i*A\bISZ,G)Z:de&\u0004H/[8o!\u0011\t\u0019Aa(\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0005C\u001bRAa(\u0003$\u001e\u0002\"C!*\u0003,6J\u0014)Q'`WR\f\u0019\"a\n\u000285\u0011!q\u0015\u0006\u0004\u0005S\u001b\u0013a\u0002:v]RLW.Z\u0005\u0005\u0005[\u00139K\u0001\nBEN$(/Y2u\rVt7\r^5p]F\u0002\u0004\u0002CA\u001a\u0005?#\tA!-\u0015\u0005\tu\u0005B\u0003BG\u0005?\u000b\t\u0011\"\u0012\u0003\u0010\"Q!q\u0017BP\u0003\u0003%\tI!/\u0002\u000b\u0005\u0004\b\u000f\\=\u0015-\u0005]\"1\u0018B_\u0005\u007f\u0013\tMa1\u0003F\n\u001d'\u0011\u001aBf\u0005\u001bDaa\u000bB[\u0001\u0004i\u0003BB\u001c\u00036\u0002\u0007\u0011\b\u0003\u0004@\u0005k\u0003\r!\u0011\u0005\u0007\u000f\nU\u0006\u0019A!\t\r-\u0013)\f1\u0001N\u0011\u0019i&Q\u0017a\u0001?\"1\u0011N!.A\u0002-DaA\u001dB[\u0001\u0004!\b\u0002CA\b\u0005k\u0003\r!a\u0005\t\u0011\u0005\r\"Q\u0017a\u0001\u0003OA!B!5\u0003 \u0006\u0005I\u0011\u0011Bj\u0003\u001d)h.\u00199qYf$BA!6\u0003bB)!Ea6\u0003\\&\u0019!\u0011\\\u0012\u0003\r=\u0003H/[8o!=\u0011#Q\\\u0017:\u0003\u0006kul\u001b;\u0002\u0014\u0005\u001d\u0012b\u0001BpG\t9A+\u001e9mKF\u0002\u0004B\u0003Br\u0005\u001f\f\t\u00111\u0001\u00028\u0005\u0019\u0001\u0010\n\u0019\t\u0015\t\u001d(qTA\u0001\n\u0013\u0011I/A\u0006sK\u0006$'+Z:pYZ,G#\u0001\b")
public class HiveDescription implements IHiveDescription, Product, Serializable
{
    private final String id;
    private final float chance;
    private final int yMin;
    private final int yMax;
    private final Set<Biome> validBiome;
    private final Set<EnumTemperature> validTemperature;
    private final Set<EnumHumidity> validHumidity;
    private final List<HiveSpawnCondition> conditions;
    private final List<IHiveDrop> drops;
    private final boolean spawnDebug;
    private final IHiveGen getHiveGen;
    private final float getGenChance;
    
    public static Option<Tuple10<String, Object, Object, Object, Set<Biome>, Set<EnumTemperature>, Set<EnumHumidity>, List<HiveSpawnCondition>, List<IHiveDrop>, Object>> unapply(final HiveDescription x$0) {
        return HiveDescription$.MODULE$.unapply(x$0);
    }
    
    public static HiveDescription apply(final String id, final float chance, final int yMin, final int yMax, final Set<Biome> validBiome, final Set<EnumTemperature> validTemperature, final Set<EnumHumidity> validHumidity, final List<HiveSpawnCondition> conditions, final List<IHiveDrop> drops, final boolean spawnDebug) {
        return HiveDescription$.MODULE$.apply(id, chance, yMin, yMax, validBiome, validTemperature, validHumidity, conditions, drops, spawnDebug);
    }
    
    public static Function1<Tuple10<String, Object, Object, Object, Set<Biome>, Set<EnumTemperature>, Set<EnumHumidity>, List<HiveSpawnCondition>, List<IHiveDrop>, Object>, HiveDescription> tupled() {
        return (Function1<Tuple10<String, Object, Object, Object, Set<Biome>, Set<EnumTemperature>, Set<EnumHumidity>, List<HiveSpawnCondition>, List<IHiveDrop>, Object>, HiveDescription>)HiveDescription$.MODULE$.tupled();
    }
    
    public static Function1 curried() {
        return HiveDescription$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public float chance() {
        return this.chance;
    }
    
    public int yMin() {
        return this.yMin;
    }
    
    public int yMax() {
        return this.yMax;
    }
    
    public Set<Biome> validBiome() {
        return this.validBiome;
    }
    
    public Set<EnumTemperature> validTemperature() {
        return this.validTemperature;
    }
    
    public Set<EnumHumidity> validHumidity() {
        return this.validHumidity;
    }
    
    public List<HiveSpawnCondition> conditions() {
        return this.conditions;
    }
    
    public List<IHiveDrop> drops() {
        return this.drops;
    }
    
    public boolean spawnDebug() {
        return this.spawnDebug;
    }
    
    public IBlockState getBlockState() {
        return ((Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation("gendustry", new StringBuilder().append((Object)"BeeHive").append((Object)this.id()).toString()))).func_176223_P();
    }
    
    public IHiveGen getHiveGen() {
        return this.getHiveGen;
    }
    
    public float getGenChance() {
        return this.getGenChance;
    }
    
    public boolean isGoodBiome(final Biome biome) {
        return this.validBiome().contains((Object)biome);
    }
    
    public boolean isGoodHumidity(final EnumHumidity humidity) {
        return this.validHumidity().contains((Object)humidity);
    }
    
    public boolean isGoodTemperature(final EnumTemperature temperature) {
        return this.validTemperature().contains((Object)temperature);
    }
    
    public void postGen(final World world, final Random rand, final BlockPos pos) {
        if (this.spawnDebug()) {
            Gendustry$.MODULE$.logInfo("Spawning hive %s at %d:%s", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { this.id(), BoxesRunTime.boxToInteger(world.field_73011_w.getDimension()), pos }));
        }
    }
    
    public HiveDescription copy(final String id, final float chance, final int yMin, final int yMax, final Set<Biome> validBiome, final Set<EnumTemperature> validTemperature, final Set<EnumHumidity> validHumidity, final List<HiveSpawnCondition> conditions, final List<IHiveDrop> drops, final boolean spawnDebug) {
        return new HiveDescription(id, chance, yMin, yMax, validBiome, validTemperature, validHumidity, conditions, drops, spawnDebug);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public float copy$default$2() {
        return this.chance();
    }
    
    public int copy$default$3() {
        return this.yMin();
    }
    
    public int copy$default$4() {
        return this.yMax();
    }
    
    public Set<Biome> copy$default$5() {
        return this.validBiome();
    }
    
    public Set<EnumTemperature> copy$default$6() {
        return this.validTemperature();
    }
    
    public Set<EnumHumidity> copy$default$7() {
        return this.validHumidity();
    }
    
    public List<HiveSpawnCondition> copy$default$8() {
        return this.conditions();
    }
    
    public List<IHiveDrop> copy$default$9() {
        return this.drops();
    }
    
    public boolean copy$default$10() {
        return this.spawnDebug();
    }
    
    public String productPrefix() {
        return "HiveDescription";
    }
    
    public int productArity() {
        return 10;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 9 -> BoxesRunTime.boxToBoolean(this.spawnDebug());
            case 8 -> this.drops();
            case 7 -> this.conditions();
            case 6 -> this.validHumidity();
            case 5 -> this.validTemperature();
            case 4 -> this.validBiome();
            case 3 -> BoxesRunTime.boxToInteger(this.yMax());
            case 2 -> BoxesRunTime.boxToInteger(this.yMin());
            case 1 -> BoxesRunTime.boxToFloat(this.chance());
            case 0 -> this.id();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HiveDescription;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.id())), Statics.floatHash(this.chance())), this.yMin()), this.yMax()), Statics.anyHash((Object)this.validBiome())), Statics.anyHash((Object)this.validTemperature())), Statics.anyHash((Object)this.validHumidity())), Statics.anyHash((Object)this.conditions())), Statics.anyHash((Object)this.drops())), this.spawnDebug() ? 1231 : 1237), 10);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HiveDescription) {
                final HiveDescription hiveDescription = (HiveDescription)x$1;
                final String id = this.id();
                final String id2 = hiveDescription.id();
                boolean b = false;
                Label_0286: {
                    Label_0285: {
                        if (id == null) {
                            if (id2 != null) {
                                break Label_0285;
                            }
                        }
                        else if (!id.equals(id2)) {
                            break Label_0285;
                        }
                        if (this.chance() == hiveDescription.chance() && this.yMin() == hiveDescription.yMin() && this.yMax() == hiveDescription.yMax()) {
                            final Set<Biome> validBiome = this.validBiome();
                            final Set<Biome> validBiome2 = hiveDescription.validBiome();
                            if (validBiome == null) {
                                if (validBiome2 != null) {
                                    break Label_0285;
                                }
                            }
                            else if (!validBiome.equals(validBiome2)) {
                                break Label_0285;
                            }
                            final Set<EnumTemperature> validTemperature = this.validTemperature();
                            final Set<EnumTemperature> validTemperature2 = hiveDescription.validTemperature();
                            if (validTemperature == null) {
                                if (validTemperature2 != null) {
                                    break Label_0285;
                                }
                            }
                            else if (!validTemperature.equals(validTemperature2)) {
                                break Label_0285;
                            }
                            final Set<EnumHumidity> validHumidity = this.validHumidity();
                            final Set<EnumHumidity> validHumidity2 = hiveDescription.validHumidity();
                            if (validHumidity == null) {
                                if (validHumidity2 != null) {
                                    break Label_0285;
                                }
                            }
                            else if (!validHumidity.equals(validHumidity2)) {
                                break Label_0285;
                            }
                            final List<HiveSpawnCondition> conditions = this.conditions();
                            final List<HiveSpawnCondition> conditions2 = hiveDescription.conditions();
                            if (conditions == null) {
                                if (conditions2 != null) {
                                    break Label_0285;
                                }
                            }
                            else if (!conditions.equals(conditions2)) {
                                break Label_0285;
                            }
                            final List<IHiveDrop> drops = this.drops();
                            final List<IHiveDrop> drops2 = hiveDescription.drops();
                            if (drops == null) {
                                if (drops2 != null) {
                                    break Label_0285;
                                }
                            }
                            else if (!drops.equals(drops2)) {
                                break Label_0285;
                            }
                            if (this.spawnDebug() == hiveDescription.spawnDebug() && hiveDescription.canEqual(this)) {
                                b = true;
                                break Label_0286;
                            }
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public HiveDescription(final String id, final float chance, final int yMin, final int yMax, final Set<Biome> validBiome, final Set<EnumTemperature> validTemperature, final Set<EnumHumidity> validHumidity, final List<HiveSpawnCondition> conditions, final List<IHiveDrop> drops, final boolean spawnDebug) {
        this.id = id;
        this.chance = chance;
        this.yMin = yMin;
        this.yMax = yMax;
        this.validBiome = validBiome;
        this.validTemperature = validTemperature;
        this.validHumidity = validHumidity;
        this.conditions = conditions;
        this.drops = drops;
        this.spawnDebug = spawnDebug;
        Product$class.$init$((Product)this);
        this.getHiveGen = (IHiveGen)new IHiveGen() {
            public boolean isValidLocation(final World world, final BlockPos pos) {
                return !HiveDescription.this.conditions().exists((Function1)new HiveDescription$$anon$1$$anonfun$isValidLocation.HiveDescription$$anon$1$$anonfun$isValidLocation$1(this, world, pos));
            }
            
            public boolean canReplace(final IBlockState blockState, final World world, final BlockPos pos) {
                return true;
            }
            
            public BlockPos getPosForHive(final World world, final int x, final int z) {
                return (BlockPos)RichBlockPos$.MODULE$.to$extension(PimpVanilla$.MODULE$.pimpBlockPos(new BlockPos(x, HiveDescription.this.yMin(), z)), new BlockPos(x, HiveDescription.this.yMax(), z)).find((Function1)new HiveDescription$$anon$1$$anonfun$getPosForHive.HiveDescription$$anon$1$$anonfun$getPosForHive$1(this, world)).orNull(Predef$.MODULE$.$conforms());
            }
        };
        this.getGenChance = chance;
    }
}
