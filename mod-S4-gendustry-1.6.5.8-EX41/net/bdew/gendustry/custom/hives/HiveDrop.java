// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import forestry.api.apiculture.BeeManager;
import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.List$;
import scala.collection.TraversableOnce;
import net.bdew.lib.helpers.NonNullHelper$;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import scala.Function1;
import scala.Tuple4;
import scala.Option;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.IAllele;
import forestry.api.apiculture.IBeeRoot;
import net.minecraft.item.ItemStack;
import scala.collection.immutable.List;
import forestry.api.apiculture.IAlleleBeeSpecies;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import forestry.api.apiculture.IHiveDrop;

@ScalaSignature(bytes = "\u0006\u0001\t=b\u0001B\u0001\u0003\u00016\u0011\u0001\u0002S5wK\u0012\u0013x\u000e\u001d\u0006\u0003\u0007\u0011\tQ\u0001[5wKNT!!\u0002\u0004\u0002\r\r,8\u000f^8n\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001aB\u0006\u0011'!\tyA#D\u0001\u0011\u0015\t\t\"#\u0001\u0003mC:<'\"A\n\u0002\t)\fg/Y\u0005\u0003+A\u0011aa\u00142kK\u000e$\bCA\f\u001f\u001b\u0005A\"BA\r\u001b\u0003)\t\u0007/[2vYR,(/\u001a\u0006\u00037q\t1!\u00199j\u0015\u0005i\u0012\u0001\u00034pe\u0016\u001cHO]=\n\u0005}A\"!C%ISZ,GI]8q!\t\tC%D\u0001#\u0015\u0005\u0019\u0013!B:dC2\f\u0017BA\u0013#\u0005\u001d\u0001&o\u001c3vGR\u0004\"!I\u0014\n\u0005!\u0012#\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u0016\u0001\u0005+\u0007I\u0011A\u0016\u0002\r\rD\u0017M\\2f+\u0005a\u0003CA\u0011.\u0013\tq#E\u0001\u0004E_V\u0014G.\u001a\u0005\ta\u0001\u0011\t\u0012)A\u0005Y\u000591\r[1oG\u0016\u0004\u0003\u0002\u0003\u001a\u0001\u0005+\u0007I\u0011A\u001a\u0002\u000fM\u0004XmY5fgV\tA\u0007\u0005\u0002\u0018k%\u0011a\u0007\u0007\u0002\u0012\u0013\u0006cG.\u001a7f\u0005\u0016,7\u000b]3dS\u0016\u001c\b\u0002\u0003\u001d\u0001\u0005#\u0005\u000b\u0011\u0002\u001b\u0002\u0011M\u0004XmY5fg\u0002B\u0001B\u000f\u0001\u0003\u0016\u0004%\taK\u0001\rS\u001etwN\u00197f'\"\f'/\u001a\u0005\ty\u0001\u0011\t\u0012)A\u0005Y\u0005i\u0011n\u001a8pE2,7\u000b[1sK\u0002B\u0001B\u0010\u0001\u0003\u0016\u0004%\taP\u0001\u000bC\u0012$\u0017\u000e^5p]\u0006dW#\u0001!\u0011\u0007\u0005KEJ\u0004\u0002C\u000f:\u00111IR\u0007\u0002\t*\u0011Q\tD\u0001\u0007yI|w\u000e\u001e \n\u0003\rJ!\u0001\u0013\u0012\u0002\u000fA\f7m[1hK&\u0011!j\u0013\u0002\u0005\u0019&\u001cHO\u0003\u0002IEA\u0011QJU\u0007\u0002\u001d*\u0011q\nU\u0001\u0005SR,WN\u0003\u0002R\u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003':\u0013\u0011\"\u0013;f[N#\u0018mY6\t\u0011U\u0003!\u0011#Q\u0001\n\u0001\u000b1\"\u00193eSRLwN\\1mA!)q\u000b\u0001C\u00011\u00061A(\u001b8jiz\"R!W.];z\u0003\"A\u0017\u0001\u000e\u0003\tAQA\u000b,A\u00021BQA\r,A\u0002QBQA\u000f,A\u00021BQA\u0010,A\u0002\u0001Cq\u0001\u0019\u0001C\u0002\u0013\u0005\u0011-A\u0004cK\u0016\u0014vn\u001c;\u0016\u0003\t\u0004\"aF2\n\u0005\u0011D\"\u0001C%CK\u0016\u0014vn\u001c;\t\r\u0019\u0004\u0001\u0015!\u0003c\u0003!\u0011W-\u001a*p_R\u0004\u0003b\u00025\u0001\u0005\u0004%\t![\u0001\u0004iBdW#\u00016\u0011\u0007\u0005ZW.\u0003\u0002mE\t)\u0011I\u001d:bsB\u0011a.]\u0007\u0002_*\u0011\u0001OG\u0001\tO\u0016tW\r^5dg&\u0011!o\u001c\u0002\b\u0013\u0006cG.\u001a7f\u0011\u0019!\b\u0001)A\u0005U\u0006!A\u000f\u001d7!\u0011\u001d1\bA1A\u0005\u0002]\f!\"\u001b8eSZLG-^1m+\u0005A\bCA\fz\u0013\tQ\bD\u0001\u0003J\u0005\u0016,\u0007B\u0002?\u0001A\u0003%\u00010A\u0006j]\u0012Lg/\u001b3vC2\u0004\u0003\"\u0002@\u0001\t\u0003z\u0018AC4fi\n+W\rV=qKR)\u00010!\u0001\u0002\u0010!9\u00111A?A\u0002\u0005\u0015\u0011!B<pe2$\u0007\u0003BA\u0004\u0003\u0017i!!!\u0003\u000b\u0007\u0005\r\u0001+\u0003\u0003\u0002\u000e\u0005%!\u0001D%CY>\u001c7.Q2dKN\u001c\bbBA\t{\u0002\u0007\u00111C\u0001\u0004a>\u001c\b\u0003BA\u000b\u0003?i!!a\u0006\u000b\t\u0005e\u00111D\u0001\u0005[\u0006$\bNC\u0002\u0002\u001eA\u000bA!\u001e;jY&!\u0011\u0011EA\f\u0005!\u0011En\\2l!>\u001c\bbBA\u0013\u0001\u0011\u0005\u0013qE\u0001\u0011O\u0016$\u0018j\u001a8pE2,7\t[1oG\u0016$r\u0001LA\u0015\u0003W\ti\u0003\u0003\u0005\u0002\u0004\u0005\r\u0002\u0019AA\u0003\u0011!\t\t\"a\tA\u0002\u0005M\u0001\u0002CA\u0018\u0003G\u0001\r!!\r\u0002\u000f\u0019|'\u000f^;oKB\u0019\u0011%a\r\n\u0007\u0005U\"EA\u0002J]RDq!!\u000f\u0001\t\u0003\nY$A\u0005hKR\u001c\u0005.\u00198dKR9A&!\u0010\u0002@\u0005\u0005\u0003\u0002CA\u0002\u0003o\u0001\r!!\u0002\t\u0011\u0005E\u0011q\u0007a\u0001\u0003'A\u0001\"a\f\u00028\u0001\u0007\u0011\u0011\u0007\u0005\b\u0003\u000b\u0002A\u0011IA$\u000359W\r^#yiJ\f\u0017\n^3ngRA\u0011\u0011JA)\u0003'\n)\u0006E\u0003\u0002L\u00055C*\u0004\u0002\u0002\u001c%!\u0011qJA\u000e\u0005-quN\u001c(vY2d\u0015n\u001d;\t\u0011\u0005\r\u00111\ta\u0001\u0003\u000bA\u0001\"!\u0005\u0002D\u0001\u0007\u00111\u0003\u0005\t\u0003_\t\u0019\u00051\u0001\u00022!I\u0011\u0011\f\u0001\u0002\u0002\u0013\u0005\u00111L\u0001\u0005G>\u0004\u0018\u0010F\u0005Z\u0003;\ny&!\u0019\u0002d!A!&a\u0016\u0011\u0002\u0003\u0007A\u0006\u0003\u00053\u0003/\u0002\n\u00111\u00015\u0011!Q\u0014q\u000bI\u0001\u0002\u0004a\u0003\u0002\u0003 \u0002XA\u0005\t\u0019\u0001!\t\u0013\u0005\u001d\u0004!%A\u0005\u0002\u0005%\u0014AD2paf$C-\u001a4bk2$H%M\u000b\u0003\u0003WR3\u0001LA7W\t\ty\u0007\u0005\u0003\u0002r\u0005mTBAA:\u0015\u0011\t)(a\u001e\u0002\u0013Ut7\r[3dW\u0016$'bAA=E\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\t\u0005u\u00141\u000f\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007\"CAA\u0001E\u0005I\u0011AAB\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\"!!\"+\u0007Q\ni\u0007C\u0005\u0002\n\u0002\t\n\u0011\"\u0001\u0002j\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u001a\u0004\"CAG\u0001E\u0005I\u0011AAH\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIQ*\"!!%+\u0007\u0001\u000bi\u0007C\u0005\u0002\u0016\u0002\t\t\u0011\"\u0011\u0002\u0018\u0006i\u0001O]8ek\u000e$\bK]3gSb,\"!!'\u0011\u0007=\tY*C\u0002\u0002\u001eB\u0011aa\u0015;sS:<\u0007\"CAQ\u0001\u0005\u0005I\u0011AAR\u00031\u0001(o\u001c3vGR\f%/\u001b;z+\t\t\t\u0004C\u0005\u0002(\u0002\t\t\u0011\"\u0001\u0002*\u0006q\u0001O]8ek\u000e$X\t\\3nK:$H\u0003BAV\u0003c\u00032!IAW\u0013\r\tyK\t\u0002\u0004\u0003:L\bBCAZ\u0003K\u000b\t\u00111\u0001\u00022\u0005\u0019\u0001\u0010J\u0019\t\u0013\u0005]\u0006!!A\u0005B\u0005e\u0016a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u0005m\u0006CBA_\u0003\u0007\fY+\u0004\u0002\u0002@*\u0019\u0011\u0011\u0019\u0012\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0002F\u0006}&\u0001C%uKJ\fGo\u001c:\t\u0013\u0005%\u0007!!A\u0005\u0002\u0005-\u0017\u0001C2b]\u0016\u000bX/\u00197\u0015\t\u00055\u00171\u001b\t\u0004C\u0005=\u0017bAAiE\t9!i\\8mK\u0006t\u0007BCAZ\u0003\u000f\f\t\u00111\u0001\u0002,\"I\u0011q\u001b\u0001\u0002\u0002\u0013\u0005\u0013\u0011\\\u0001\tQ\u0006\u001c\bnQ8eKR\u0011\u0011\u0011\u0007\u0005\n\u0003;\u0004\u0011\u0011!C!\u0003?\f\u0001\u0002^8TiJLgn\u001a\u000b\u0003\u00033C\u0011\"a9\u0001\u0003\u0003%\t%!:\u0002\r\u0015\fX/\u00197t)\u0011\ti-a:\t\u0015\u0005M\u0016\u0011]A\u0001\u0002\u0004\tYkB\u0005\u0002l\n\t\t\u0011#\u0001\u0002n\u0006A\u0001*\u001b<f\tJ|\u0007\u000fE\u0002[\u0003_4\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011\u0011_\n\u0006\u0003_\f\u0019P\n\t\n\u0003k\fY\u0010\f\u001b-\u0001fk!!a>\u000b\u0007\u0005e(%A\u0004sk:$\u0018.\\3\n\t\u0005u\u0018q\u001f\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:$\u0004bB,\u0002p\u0012\u0005!\u0011\u0001\u000b\u0003\u0003[D!\"!8\u0002p\u0006\u0005IQIAp\u0011)\u00119!a<\u0002\u0002\u0013\u0005%\u0011B\u0001\u0006CB\u0004H.\u001f\u000b\n3\n-!Q\u0002B\b\u0005#AaA\u000bB\u0003\u0001\u0004a\u0003B\u0002\u001a\u0003\u0006\u0001\u0007A\u0007\u0003\u0004;\u0005\u000b\u0001\r\u0001\f\u0005\u0007}\t\u0015\u0001\u0019\u0001!\t\u0015\tU\u0011q^A\u0001\n\u0003\u00139\"A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\te!Q\u0005\t\u0006C\tm!qD\u0005\u0004\u0005;\u0011#AB(qi&|g\u000eE\u0004\"\u0005CaC\u0007\f!\n\u0007\t\r\"E\u0001\u0004UkBdW\r\u000e\u0005\n\u0005O\u0011\u0019\"!AA\u0002e\u000b1\u0001\u001f\u00131\u0011)\u0011Y#a<\u0002\u0002\u0013%!QF\u0001\fe\u0016\fGMU3t_24X\rF\u0001\u000f\u0001")
public class HiveDrop implements IHiveDrop, Product, Serializable
{
    private final double chance;
    private final IAlleleBeeSpecies species;
    private final double ignobleShare;
    private final List<ItemStack> additional;
    private final IBeeRoot beeRoot;
    private final IAllele[] tpl;
    private final IBee individual;
    
    public static Option<Tuple4<Object, IAlleleBeeSpecies, Object, List<ItemStack>>> unapply(final HiveDrop x$0) {
        return HiveDrop$.MODULE$.unapply(x$0);
    }
    
    public static HiveDrop apply(final double chance, final IAlleleBeeSpecies species, final double ignobleShare, final List<ItemStack> additional) {
        return HiveDrop$.MODULE$.apply(chance, species, ignobleShare, additional);
    }
    
    public static Function1<Tuple4<Object, IAlleleBeeSpecies, Object, List<ItemStack>>, HiveDrop> tupled() {
        return (Function1<Tuple4<Object, IAlleleBeeSpecies, Object, List<ItemStack>>, HiveDrop>)HiveDrop$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<IAlleleBeeSpecies, Function1<Object, Function1<List<ItemStack>, HiveDrop>>>> curried() {
        return (Function1<Object, Function1<IAlleleBeeSpecies, Function1<Object, Function1<List<ItemStack>, HiveDrop>>>>)HiveDrop$.MODULE$.curried();
    }
    
    public double chance() {
        return this.chance;
    }
    
    public IAlleleBeeSpecies species() {
        return this.species;
    }
    
    public double ignobleShare() {
        return this.ignobleShare;
    }
    
    public List<ItemStack> additional() {
        return this.additional;
    }
    
    public IBeeRoot beeRoot() {
        return this.beeRoot;
    }
    
    public IAllele[] tpl() {
        return this.tpl;
    }
    
    public IBee individual() {
        return this.individual;
    }
    
    public IBee getBeeType(final IBlockAccess world, final BlockPos pos) {
        return this.individual();
    }
    
    public double getIgnobleChance(final IBlockAccess world, final BlockPos pos, final int fortune) {
        return this.ignobleShare();
    }
    
    public double getChance(final IBlockAccess world, final BlockPos pos, final int fortune) {
        return this.chance();
    }
    
    public NonNullList<ItemStack> getExtraItems(final IBlockAccess world, final BlockPos pos, final int fortune) {
        return (NonNullList<ItemStack>)NonNullHelper$.MODULE$.toNonNullList((TraversableOnce)this.additional().map((Function1)new HiveDrop$$anonfun$getExtraItems.HiveDrop$$anonfun$getExtraItems$1(this), List$.MODULE$.canBuildFrom()));
    }
    
    public HiveDrop copy(final double chance, final IAlleleBeeSpecies species, final double ignobleShare, final List<ItemStack> additional) {
        return new HiveDrop(chance, species, ignobleShare, additional);
    }
    
    public double copy$default$1() {
        return this.chance();
    }
    
    public IAlleleBeeSpecies copy$default$2() {
        return this.species();
    }
    
    public double copy$default$3() {
        return this.ignobleShare();
    }
    
    public List<ItemStack> copy$default$4() {
        return this.additional();
    }
    
    public String productPrefix() {
        return "HiveDrop";
    }
    
    public int productArity() {
        return 4;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 3 -> this.additional();
            case 2 -> BoxesRunTime.boxToDouble(this.ignobleShare());
            case 1 -> this.species();
            case 0 -> BoxesRunTime.boxToDouble(this.chance());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HiveDrop;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.doubleHash(this.chance())), Statics.anyHash((Object)this.species())), Statics.doubleHash(this.ignobleShare())), Statics.anyHash((Object)this.additional())), 4);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof HiveDrop) {
                final HiveDrop hiveDrop = (HiveDrop)x$1;
                boolean b = false;
                Label_0135: {
                    Label_0134: {
                        if (this.chance() == hiveDrop.chance()) {
                            final IAlleleBeeSpecies species = this.species();
                            final IAlleleBeeSpecies species2 = hiveDrop.species();
                            if (species == null) {
                                if (species2 != null) {
                                    break Label_0134;
                                }
                            }
                            else if (!species.equals(species2)) {
                                break Label_0134;
                            }
                            if (this.ignobleShare() == hiveDrop.ignobleShare()) {
                                final List<ItemStack> additional = this.additional();
                                final List<ItemStack> additional2 = hiveDrop.additional();
                                if (additional == null) {
                                    if (additional2 != null) {
                                        break Label_0134;
                                    }
                                }
                                else if (!additional.equals(additional2)) {
                                    break Label_0134;
                                }
                                if (hiveDrop.canEqual(this)) {
                                    b = true;
                                    break Label_0135;
                                }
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
    
    public HiveDrop(final double chance, final IAlleleBeeSpecies species, final double ignobleShare, final List<ItemStack> additional) {
        this.chance = chance;
        this.species = species;
        this.ignobleShare = ignobleShare;
        this.additional = additional;
        Product$class.$init$((Product)this);
        this.beeRoot = BeeManager.beeRoot;
        this.tpl = this.beeRoot().getTemplate(species.getUID());
        this.individual = this.beeRoot().templateAsIndividual(this.tpl());
    }
}
