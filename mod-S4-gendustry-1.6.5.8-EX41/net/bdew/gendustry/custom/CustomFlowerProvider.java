// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import forestry.api.genetics.IIndividual;
import scala.collection.mutable.StringBuilder;
import net.bdew.lib.Misc$;
import scala.collection.immutable.Set;
import java.util.Locale;
import scala.MatchError;
import net.bdew.gendustry.config.loader.FAPlantTypeCustom;
import net.minecraftforge.common.EnumPlantType;
import net.bdew.gendustry.config.loader.FAPlantTypeNormal$;
import net.bdew.gendustry.config.loader.FAPlantTypeAny$;
import forestry.api.genetics.ICheckPollinatable;
import net.minecraft.world.World;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import net.bdew.gendustry.config.loader.FAPlantType;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import forestry.api.genetics.IFlowerProvider;

@ScalaSignature(bytes = "\u0006\u0001\u0005Mg\u0001B\u0001\u0003\u0001.\u0011AcQ;ti>lg\t\\8xKJ\u0004&o\u001c<jI\u0016\u0014(BA\u0002\u0005\u0003\u0019\u0019Wo\u001d;p[*\u0011QAB\u0001\nO\u0016tG-^:uefT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M)\u0001\u0001\u0004\u000b\u001fIA\u0011QBE\u0007\u0002\u001d)\u0011q\u0002E\u0001\u0005Y\u0006twMC\u0001\u0012\u0003\u0011Q\u0017M^1\n\u0005Mq!AB(cU\u0016\u001cG\u000f\u0005\u0002\u001695\taC\u0003\u0002\u00181\u0005Aq-\u001a8fi&\u001c7O\u0003\u0002\u001a5\u0005\u0019\u0011\r]5\u000b\u0003m\t\u0001BZ8sKN$(/_\u0005\u0003;Y\u0011q\"\u0013$m_^,'\u000f\u0015:pm&$WM\u001d\t\u0003?\tj\u0011\u0001\t\u0006\u0002C\u0005)1oY1mC&\u00111\u0005\t\u0002\b!J|G-^2u!\tyR%\u0003\u0002'A\ta1+\u001a:jC2L'0\u00192mK\"A\u0001\u0006\u0001BK\u0002\u0013\u0005\u0011&\u0001\u0006gY><XM\u001d+za\u0016,\u0012A\u000b\t\u0003W9r!a\b\u0017\n\u00055\u0002\u0013A\u0002)sK\u0012,g-\u0003\u00020a\t11\u000b\u001e:j]\u001eT!!\f\u0011\t\u0011I\u0002!\u0011#Q\u0001\n)\n1B\u001a7po\u0016\u0014H+\u001f9fA!AA\u0007\u0001BK\u0002\u0013\u0005\u0011&\u0001\u0003oC6,\u0007\u0002\u0003\u001c\u0001\u0005#\u0005\u000b\u0011\u0002\u0016\u0002\u000b9\fW.\u001a\u0011\t\u0011a\u0002!Q3A\u0005\u0002e\nq\u0002\u001d7b]R$\u0016\u0010]3GS2$XM]\u000b\u0002uA\u00111\bQ\u0007\u0002y)\u0011QHP\u0001\u0007Y>\fG-\u001a:\u000b\u0005}\"\u0011AB2p]\u001aLw-\u0003\u0002By\tYa)\u0011)mC:$H+\u001f9f\u0011!\u0019\u0005A!E!\u0002\u0013Q\u0014\u0001\u00059mC:$H+\u001f9f\r&dG/\u001a:!\u0011\u0015)\u0005\u0001\"\u0001G\u0003\u0019a\u0014N\\5u}Q!q)\u0013&L!\tA\u0005!D\u0001\u0003\u0011\u0015AC\t1\u0001+\u0011\u0015!D\t1\u0001+\u0011\u0015AD\t1\u0001;\u0011\u0015i\u0005\u0001\"\u0011O\u000359W\r\u001e$m_^,'\u000fV=qKR\t!\u0006C\u0003Q\u0001\u0011\u0005\u0013+\u0001\fjg\u0006\u001b7-\u001a9uK\u0012\u0004v\u000e\u001c7j]\u0006$\u0018M\u00197f)\r\u0011VK\u0018\t\u0003?MK!\u0001\u0016\u0011\u0003\u000f\t{w\u000e\\3b]\")ak\u0014a\u0001/\u0006)qo\u001c:mIB\u0011\u0001\fX\u0007\u00023*\u0011aK\u0017\u0006\u00037\"\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005uK&!B,pe2$\u0007\"B0P\u0001\u0004\u0001\u0017\u0001\u00049pY2Lg.\u0019;bE2,\u0007CA\u000bb\u0013\t\u0011gC\u0001\nJ\u0007\",7m\u001b)pY2Lg.\u0019;bE2,\u0007\"\u00023\u0001\t\u0003r\u0015AD4fi\u0012+7o\u0019:jaRLwN\u001c\u0005\u0006M\u0002!\teZ\u0001\u000fC\u001a4Wm\u0019;Qe>$Wo\u0019;t)\u0019AG/\u001e>\u0002\u0006A\u0019\u0011\u000e\u001c8\u000e\u0003)T!a\u001b.\u0002\tU$\u0018\u000e\\\u0005\u0003[*\u00141BT8o\u001dVdG\u000eT5tiB\u0011qN]\u0007\u0002a*\u0011\u0011OW\u0001\u0005SR,W.\u0003\u0002ta\nI\u0011\n^3n'R\f7m\u001b\u0005\u0006-\u0016\u0004\ra\u0016\u0005\u0006m\u0016\u0004\ra^\u0001\u000bS:$\u0017N^5ek\u0006d\u0007CA\u000by\u0013\tIhCA\u0006J\u0013:$\u0017N^5ek\u0006d\u0007\"B>f\u0001\u0004a\u0018a\u00019pgB\u0019Q0!\u0001\u000e\u0003yT!a 6\u0002\t5\fG\u000f[\u0005\u0004\u0003\u0007q(\u0001\u0003\"m_\u000e\\\u0007k\\:\t\r\u0005\u001dQ\r1\u0001i\u0003!\u0001(o\u001c3vGR\u001c\b\"CA\u0006\u0001\u0005\u0005I\u0011AA\u0007\u0003\u0011\u0019w\u000e]=\u0015\u000f\u001d\u000by!!\u0005\u0002\u0014!A\u0001&!\u0003\u0011\u0002\u0003\u0007!\u0006\u0003\u00055\u0003\u0013\u0001\n\u00111\u0001+\u0011!A\u0014\u0011\u0002I\u0001\u0002\u0004Q\u0004\"CA\f\u0001E\u0005I\u0011AA\r\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\"!a\u0007+\u0007)\nib\u000b\u0002\u0002 A!\u0011\u0011EA\u0016\u001b\t\t\u0019C\u0003\u0003\u0002&\u0005\u001d\u0012!C;oG\",7m[3e\u0015\r\tI\u0003I\u0001\u000bC:tw\u000e^1uS>t\u0017\u0002BA\u0017\u0003G\u0011\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011%\t\t\u0004AI\u0001\n\u0003\tI\"\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001a\t\u0013\u0005U\u0002!%A\u0005\u0002\u0005]\u0012AD2paf$C-\u001a4bk2$HeM\u000b\u0003\u0003sQ3AOA\u000f\u0011%\ti\u0004AA\u0001\n\u0003\ny$A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0003\u0003\u0003\u00022!DA\"\u0013\tyc\u0002C\u0005\u0002H\u0001\t\t\u0011\"\u0001\u0002J\u0005a\u0001O]8ek\u000e$\u0018I]5usV\u0011\u00111\n\t\u0004?\u00055\u0013bAA(A\t\u0019\u0011J\u001c;\t\u0013\u0005M\u0003!!A\u0005\u0002\u0005U\u0013A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0005\u0003/\ni\u0006E\u0002 \u00033J1!a\u0017!\u0005\r\te.\u001f\u0005\u000b\u0003?\n\t&!AA\u0002\u0005-\u0013a\u0001=%c!I\u00111\r\u0001\u0002\u0002\u0013\u0005\u0013QM\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\u0011\u0011q\r\t\u0007\u0003S\ny'a\u0016\u000e\u0005\u0005-$bAA7A\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\t\u0005E\u00141\u000e\u0002\t\u0013R,'/\u0019;pe\"I\u0011Q\u000f\u0001\u0002\u0002\u0013\u0005\u0011qO\u0001\tG\u0006tW)];bYR\u0019!+!\u001f\t\u0015\u0005}\u00131OA\u0001\u0002\u0004\t9\u0006C\u0005\u0002~\u0001\t\t\u0011\"\u0011\u0002\u0000\u0005A\u0001.Y:i\u0007>$W\r\u0006\u0002\u0002L!I\u00111\u0011\u0001\u0002\u0002\u0013\u0005\u0013QQ\u0001\ti>\u001cFO]5oOR\u0011\u0011\u0011\t\u0005\n\u0003\u0013\u0003\u0011\u0011!C!\u0003\u0017\u000ba!Z9vC2\u001cHc\u0001*\u0002\u000e\"Q\u0011qLAD\u0003\u0003\u0005\r!a\u0016\b\u0013\u0005E%!!A\t\u0002\u0005M\u0015\u0001F\"vgR|WN\u00127po\u0016\u0014\bK]8wS\u0012,'\u000fE\u0002I\u0003+3\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011qS\n\u0006\u0003+\u000bI\n\n\t\t\u00037\u000b\tK\u000b\u0016;\u000f6\u0011\u0011Q\u0014\u0006\u0004\u0003?\u0003\u0013a\u0002:v]RLW.Z\u0005\u0005\u0003G\u000biJA\tBEN$(/Y2u\rVt7\r^5p]NBq!RAK\t\u0003\t9\u000b\u0006\u0002\u0002\u0014\"Q\u00111QAK\u0003\u0003%)%!\"\t\u0015\u00055\u0016QSA\u0001\n\u0003\u000by+A\u0003baBd\u0017\u0010F\u0004H\u0003c\u000b\u0019,!.\t\r!\nY\u000b1\u0001+\u0011\u0019!\u00141\u0016a\u0001U!1\u0001(a+A\u0002iB!\"!/\u0002\u0016\u0006\u0005I\u0011QA^\u0003\u001d)h.\u00199qYf$B!!0\u0002JB)q$a0\u0002D&\u0019\u0011\u0011\u0019\u0011\u0003\r=\u0003H/[8o!\u0019y\u0012Q\u0019\u0016+u%\u0019\u0011q\u0019\u0011\u0003\rQ+\b\u000f\\34\u0011%\tY-a.\u0002\u0002\u0003\u0007q)A\u0002yIAB!\"a4\u0002\u0016\u0006\u0005I\u0011BAi\u0003-\u0011X-\u00193SKN|GN^3\u0015\u00031\u0001")
public class CustomFlowerProvider implements IFlowerProvider, Product, Serializable
{
    private final String flowerType;
    private final String name;
    private final FAPlantType plantTypeFilter;
    
    public static Option<Tuple3<String, String, FAPlantType>> unapply(final CustomFlowerProvider x$0) {
        return CustomFlowerProvider$.MODULE$.unapply(x$0);
    }
    
    public static CustomFlowerProvider apply(final String flowerType, final String name, final FAPlantType plantTypeFilter) {
        return CustomFlowerProvider$.MODULE$.apply(flowerType, name, plantTypeFilter);
    }
    
    public static Function1<Tuple3<String, String, FAPlantType>, CustomFlowerProvider> tupled() {
        return (Function1<Tuple3<String, String, FAPlantType>, CustomFlowerProvider>)CustomFlowerProvider$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<String, Function1<FAPlantType, CustomFlowerProvider>>> curried() {
        return (Function1<String, Function1<String, Function1<FAPlantType, CustomFlowerProvider>>>)CustomFlowerProvider$.MODULE$.curried();
    }
    
    public String flowerType() {
        return this.flowerType;
    }
    
    public String name() {
        return this.name;
    }
    
    public FAPlantType plantTypeFilter() {
        return this.plantTypeFilter;
    }
    
    public String getFlowerType() {
        return this.flowerType();
    }
    
    public boolean isAcceptedPollinatable(final World world, final ICheckPollinatable pollinatable) {
        final EnumPlantType plantType = pollinatable.getPlantType();
        final FAPlantType plantTypeFilter = this.plantTypeFilter();
        boolean contains;
        if (FAPlantTypeAny$.MODULE$.equals(plantTypeFilter)) {
            contains = true;
        }
        else if (FAPlantTypeNormal$.MODULE$.equals(plantTypeFilter)) {
            final EnumPlantType enumPlantType = plantType;
            final EnumPlantType nether = EnumPlantType.Nether;
            boolean b = false;
            Label_0073: {
                Label_0072: {
                    if (enumPlantType == null) {
                        if (nether != null) {
                            break Label_0072;
                        }
                    }
                    else if (!enumPlantType.equals(nether)) {
                        break Label_0072;
                    }
                    b = false;
                    break Label_0073;
                }
                b = true;
            }
            contains = b;
        }
        else {
            if (!(plantTypeFilter instanceof FAPlantTypeCustom)) {
                throw new MatchError((Object)plantTypeFilter);
            }
            final Set types = ((FAPlantTypeCustom)plantTypeFilter).kinds();
            contains = types.contains((Object)plantType.toString().toUpperCase(Locale.US));
        }
        return contains;
    }
    
    public String getDescription() {
        return Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.allele.flowers.").append((Object)this.name()).toString());
    }
    
    public NonNullList<ItemStack> affectProducts(final World world, final IIndividual individual, final BlockPos pos, final NonNullList<ItemStack> products) {
        return products;
    }
    
    public CustomFlowerProvider copy(final String flowerType, final String name, final FAPlantType plantTypeFilter) {
        return new CustomFlowerProvider(flowerType, name, plantTypeFilter);
    }
    
    public String copy$default$1() {
        return this.flowerType();
    }
    
    public String copy$default$2() {
        return this.name();
    }
    
    public FAPlantType copy$default$3() {
        return this.plantTypeFilter();
    }
    
    public String productPrefix() {
        return "CustomFlowerProvider";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> this.plantTypeFilter();
            case 1 -> this.name();
            case 0 -> this.flowerType();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CustomFlowerProvider;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CustomFlowerProvider) {
                final CustomFlowerProvider customFlowerProvider = (CustomFlowerProvider)x$1;
                final String flowerType = this.flowerType();
                final String flowerType2 = customFlowerProvider.flowerType();
                boolean b = false;
                Label_0141: {
                    Label_0140: {
                        if (flowerType == null) {
                            if (flowerType2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!flowerType.equals(flowerType2)) {
                            break Label_0140;
                        }
                        final String name = this.name();
                        final String name2 = customFlowerProvider.name();
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0140;
                        }
                        final FAPlantType plantTypeFilter = this.plantTypeFilter();
                        final FAPlantType plantTypeFilter2 = customFlowerProvider.plantTypeFilter();
                        if (plantTypeFilter == null) {
                            if (plantTypeFilter2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!plantTypeFilter.equals(plantTypeFilter2)) {
                            break Label_0140;
                        }
                        if (customFlowerProvider.canEqual(this)) {
                            b = true;
                            break Label_0141;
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
    
    public CustomFlowerProvider(final String flowerType, final String name, final FAPlantType plantTypeFilter) {
        this.flowerType = flowerType;
        this.name = name;
        this.plantTypeFilter = plantTypeFilter;
        Product$class.$init$((Product)this);
    }
}
