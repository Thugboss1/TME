// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.blocks;

import net.minecraft.block.Block;
import scala.Product$class;
import net.minecraft.block.material.Material;
import scala.collection.mutable.StringBuilder;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function0;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List$;
import scala.util.Random$;
import scala.collection.immutable.List;
import java.util.ArrayList;
import net.minecraft.block.state.IBlockState;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.IHiveDrop;
import scala.Function1;
import scala.Tuple5;
import scala.Option;
import net.bdew.gendustry.custom.hives.HiveDescription;
import net.minecraft.util.ResourceLocation;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.block.BaseBlock;

@ScalaSignature(bytes = "\u0006\u0001\t}a\u0001B\u0001\u0003\u0001.\u0011qAQ3f\u0011&4XM\u0003\u0002\u0004\t\u00051!\r\\8dWNT!!\u0002\u0004\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u00155A\u0011QBE\u0007\u0002\u001d)\u0011q\u0002E\u0001\u0006E2|7m\u001b\u0006\u0003#\u0019\t1\u0001\\5c\u0013\t\u0019bBA\u0005CCN,'\t\\8dWB\u0011Q\u0003G\u0007\u0002-)\tq#A\u0003tG\u0006d\u0017-\u0003\u0002\u001a-\t9\u0001K]8ek\u000e$\bCA\u000b\u001c\u0013\tabC\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001f\u0001\tU\r\u0011\"\u0001 \u0003\u0019A\u0017N^3JIV\t\u0001\u0005\u0005\u0002\"I9\u0011QCI\u0005\u0003GY\ta\u0001\u0015:fI\u00164\u0017BA\u0013'\u0005\u0019\u0019FO]5oO*\u00111E\u0006\u0005\tQ\u0001\u0011\t\u0012)A\u0005A\u00059\u0001.\u001b<f\u0013\u0012\u0004\u0003\u0002\u0003\u0016\u0001\u0005+\u0007I\u0011A\u0016\u0002\u001b5|G-\u001a7M_\u000e\fG/[8o+\u0005a\u0003CA\u00173\u001b\u0005q#BA\u00181\u0003\u0011)H/\u001b7\u000b\u0005EB\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\u0019dF\u0001\tSKN|WO]2f\u0019>\u001c\u0017\r^5p]\"AQ\u0007\u0001B\tB\u0003%A&\u0001\bn_\u0012,G\u000eT8dCRLwN\u001c\u0011\t\u0011]\u0002!Q3A\u0005\u0002a\nQaY8m_J,\u0012!\u000f\t\u0003+iJ!a\u000f\f\u0003\u0007%sG\u000f\u0003\u0005>\u0001\tE\t\u0015!\u0003:\u0003\u0019\u0019w\u000e\\8sA!Aq\b\u0001BK\u0002\u0013\u0005\u0001(\u0001\u0006mS\u001eDG\u000fT3wK2D\u0001\"\u0011\u0001\u0003\u0012\u0003\u0006I!O\u0001\fY&<\u0007\u000e\u001e'fm\u0016d\u0007\u0005\u0003\u0005D\u0001\tU\r\u0011\"\u0001E\u0003\u0011A\u0017N^3\u0016\u0003\u0015\u0003\"AR&\u000e\u0003\u001dS!\u0001S%\u0002\u000b!Lg/Z:\u000b\u0005)#\u0011AB2vgR|W.\u0003\u0002M\u000f\ny\u0001*\u001b<f\t\u0016\u001c8M]5qi&|g\u000e\u0003\u0005O\u0001\tE\t\u0015!\u0003F\u0003\u0015A\u0017N^3!\u0011\u0015\u0001\u0006\u0001\"\u0001R\u0003\u0019a\u0014N\\5u}Q1!\u000bV+W/b\u0003\"a\u0015\u0001\u000e\u0003\tAQAH(A\u0002\u0001BQAK(A\u00021BQaN(A\u0002eBQaP(A\u0002eBQaQ(A\u0002\u0015CQA\u0017\u0001\u0005\nm\u000bq!\\1lK\n+W\r\u0006\u0004]E:\u001c\bp \t\u0003;\u0002l\u0011A\u0018\u0006\u0003?B\nA!\u001b;f[&\u0011\u0011M\u0018\u0002\n\u0013R,Wn\u0015;bG.DQaY-A\u0002\u0011\fA\u0001\u001a:paB\u0011Q\r\\\u0007\u0002M*\u0011q\r[\u0001\u000bCBL7-\u001e7ukJ,'BA5k\u0003\r\t\u0007/\u001b\u0006\u0002W\u0006Aam\u001c:fgR\u0014\u00180\u0003\u0002nM\nI\u0011\nS5wK\u0012\u0013x\u000e\u001d\u0005\u0006_f\u0003\r\u0001]\u0001\u0005W&tG\r\u0005\u0002fc&\u0011!O\u001a\u0002\f\u000b:,XNQ3f)f\u0004X\rC\u0003u3\u0002\u0007Q/A\u0004jO:|'\r\\3\u0011\u0005U1\u0018BA<\u0017\u0005\u001d\u0011un\u001c7fC:DQ!_-A\u0002i\fQa^8sY\u0012\u0004\"a_?\u000e\u0003qT!!\u001f\u0019\n\u0005yd(\u0001D%CY>\u001c7.Q2dKN\u001c\bbBA\u00013\u0002\u0007\u00111A\u0001\u0004a>\u001c\b\u0003BA\u0003\u0003\u0017i!!a\u0002\u000b\u0007\u0005%a&\u0001\u0003nCRD\u0017\u0002BA\u0007\u0003\u000f\u0011\u0001B\u00117pG.\u0004vn\u001d\u0005\b\u0003#\u0001A\u0011IA\n\u0003!9W\r\u001e#s_B\u001cHCCA\u000b\u0003G\t)#a\n\u00028A)\u0011qCA\u001096\u0011\u0011\u0011\u0004\u0006\u0004_\u0005m!BAA\u000f\u0003\u0011Q\u0017M^1\n\t\u0005\u0005\u0012\u0011\u0004\u0002\n\u0003J\u0014\u0018-\u001f'jgRDa!_A\b\u0001\u0004Q\b\u0002CA\u0001\u0003\u001f\u0001\r!a\u0001\t\u0011\u0005%\u0012q\u0002a\u0001\u0003W\tQa\u001d;bi\u0016\u0004B!!\f\u000245\u0011\u0011q\u0006\u0006\u0005\u0003S\t\tD\u0003\u0002\u0010a%!\u0011QGA\u0018\u0005-I%\t\\8dWN#\u0018\r^3\t\u000f\u0005e\u0012q\u0002a\u0001s\u00059am\u001c:uk:,\u0007\"CA\u001f\u0001\u0005\u0005I\u0011AA \u0003\u0011\u0019w\u000e]=\u0015\u0017I\u000b\t%a\u0011\u0002F\u0005\u001d\u0013\u0011\n\u0005\t=\u0005m\u0002\u0013!a\u0001A!A!&a\u000f\u0011\u0002\u0003\u0007A\u0006\u0003\u00058\u0003w\u0001\n\u00111\u0001:\u0011!y\u00141\bI\u0001\u0002\u0004I\u0004\u0002C\"\u0002<A\u0005\t\u0019A#\t\u0013\u00055\u0003!%A\u0005\u0002\u0005=\u0013AD2paf$C-\u001a4bk2$H%M\u000b\u0003\u0003#R3\u0001IA*W\t\t)\u0006\u0005\u0003\u0002X\u0005\u0005TBAA-\u0015\u0011\tY&!\u0018\u0002\u0013Ut7\r[3dW\u0016$'bAA0-\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\t\u0005\r\u0014\u0011\f\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007\"CA4\u0001E\u0005I\u0011AA5\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uII*\"!a\u001b+\u00071\n\u0019\u0006C\u0005\u0002p\u0001\t\n\u0011\"\u0001\u0002r\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u001aTCAA:U\rI\u00141\u000b\u0005\n\u0003o\u0002\u0011\u0013!C\u0001\u0003c\nabY8qs\u0012\"WMZ1vYR$C\u0007C\u0005\u0002|\u0001\t\n\u0011\"\u0001\u0002~\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012*TCAA@U\r)\u00151\u000b\u0005\n\u0003\u0007\u0003\u0011\u0011!C!\u0003\u000b\u000bQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DXCAAD!\u0011\tI)a$\u000e\u0005\u0005-%\u0002BAG\u00037\tA\u0001\\1oO&\u0019Q%a#\t\u0011\u0005M\u0005!!A\u0005\u0002a\nA\u0002\u001d:pIV\u001cG/\u0011:jifD\u0011\"a&\u0001\u0003\u0003%\t!!'\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR!\u00111TAQ!\r)\u0012QT\u0005\u0004\u0003?3\"aA!os\"I\u00111UAK\u0003\u0003\u0005\r!O\u0001\u0004q\u0012\n\u0004\"CAT\u0001\u0005\u0005I\u0011IAU\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAAV!\u0019\ti+a-\u0002\u001c6\u0011\u0011q\u0016\u0006\u0004\u0003c3\u0012AC2pY2,7\r^5p]&!\u0011QWAX\u0005!IE/\u001a:bi>\u0014\b\"CA]\u0001\u0005\u0005I\u0011AA^\u0003!\u0019\u0017M\\#rk\u0006dGcA;\u0002>\"Q\u00111UA\\\u0003\u0003\u0005\r!a'\t\u0013\u0005\u0005\u0007!!A\u0005B\u0005\r\u0017\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003eB\u0011\"a2\u0001\u0003\u0003%\t%!3\u0002\r\u0015\fX/\u00197t)\r)\u00181\u001a\u0005\u000b\u0003G\u000b)-!AA\u0002\u0005mu!CAh\u0005\u0005\u0005\t\u0012AAi\u0003\u001d\u0011U-\u001a%jm\u0016\u00042aUAj\r!\t!!!A\t\u0002\u0005U7#BAj\u0003/T\u0002CCAm\u0003?\u0004C&O\u001dF%6\u0011\u00111\u001c\u0006\u0004\u0003;4\u0012a\u0002:v]RLW.Z\u0005\u0005\u0003C\fYNA\tBEN$(/Y2u\rVt7\r^5p]VBq\u0001UAj\t\u0003\t)\u000f\u0006\u0002\u0002R\"Q\u0011\u0011^Aj\u0003\u0003%)%a;\u0002\u0011Q|7\u000b\u001e:j]\u001e$\"!a\"\t\u0015\u0005=\u00181[A\u0001\n\u0003\u000b\t0A\u0003baBd\u0017\u0010F\u0006S\u0003g\f)0a>\u0002z\u0006m\bB\u0002\u0010\u0002n\u0002\u0007\u0001\u0005\u0003\u0004+\u0003[\u0004\r\u0001\f\u0005\u0007o\u00055\b\u0019A\u001d\t\r}\ni\u000f1\u0001:\u0011\u0019\u0019\u0015Q\u001ea\u0001\u000b\"Q\u0011q`Aj\u0003\u0003%\tI!\u0001\u0002\u000fUt\u0017\r\u001d9msR!!1\u0001B\b!\u0015)\"Q\u0001B\u0005\u0013\r\u00119A\u0006\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u0011U\u0011Y\u0001\t\u0017:s\u0015K1A!\u0004\u0017\u0005\u0019!V\u000f\u001d7fk!I!\u0011CA\u007f\u0003\u0003\u0005\rAU\u0001\u0004q\u0012\u0002\u0004B\u0003B\u000b\u0003'\f\t\u0011\"\u0003\u0003\u0018\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\u0011I\u0002\u0005\u0003\u0002\n\nm\u0011\u0002\u0002B\u000f\u0003\u0017\u0013aa\u00142kK\u000e$\b")
public class BeeHive extends BaseBlock implements Product, Serializable
{
    private final String hiveId;
    private final ResourceLocation modelLocation;
    private final int color;
    private final int lightLevel;
    private final HiveDescription hive;
    
    public static Option<Tuple5<String, ResourceLocation, Object, Object, HiveDescription>> unapply(final BeeHive x$0) {
        return BeeHive$.MODULE$.unapply(x$0);
    }
    
    public static BeeHive apply(final String hiveId, final ResourceLocation modelLocation, final int color, final int lightLevel, final HiveDescription hive) {
        return BeeHive$.MODULE$.apply(hiveId, modelLocation, color, lightLevel, hive);
    }
    
    public static Function1<Tuple5<String, ResourceLocation, Object, Object, HiveDescription>, BeeHive> tupled() {
        return (Function1<Tuple5<String, ResourceLocation, Object, Object, HiveDescription>, BeeHive>)BeeHive$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<ResourceLocation, Function1<Object, Function1<Object, Function1<HiveDescription, BeeHive>>>>> curried() {
        return (Function1<String, Function1<ResourceLocation, Function1<Object, Function1<Object, Function1<HiveDescription, BeeHive>>>>>)BeeHive$.MODULE$.curried();
    }
    
    public String hiveId() {
        return this.hiveId;
    }
    
    public ResourceLocation modelLocation() {
        return this.modelLocation;
    }
    
    public int color() {
        return this.color;
    }
    
    public int lightLevel() {
        return this.lightLevel;
    }
    
    public HiveDescription hive() {
        return this.hive;
    }
    
    public ItemStack net$bdew$gendustry$blocks$BeeHive$$makeBee(final IHiveDrop drop, final EnumBeeType kind, final boolean ignoble, final IBlockAccess world, final BlockPos pos) {
        final IBee bee = drop.getBeeType(world, pos);
        if (ignoble) {
            bee.setIsNatural(false);
        }
        return BeeManager.beeRoot.getMemberStack((IIndividual)bee, (ISpeciesType)kind);
    }
    
    public ArrayList<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final ArrayList ret = new ArrayList();
        if (this.hive().drops().isEmpty()) {
            return ret;
        }
        final List dropList = (List)Random$.MODULE$.shuffle((TraversableOnce)this.hive().drops(), List$.MODULE$.canBuildFrom());
        dropList.find((Function1)new BeeHive$$anonfun$getDrops.BeeHive$$anonfun$getDrops$1(this, world, pos, fortune)).orElse((Function0)new BeeHive$$anonfun$getDrops.BeeHive$$anonfun$getDrops$2(this, world, pos, fortune, dropList)).map((Function1)new BeeHive$$anonfun$getDrops.BeeHive$$anonfun$getDrops$3(this, world, pos, fortune, ret));
        ((List)dropList.filter((Function1)new BeeHive$$anonfun$getDrops.BeeHive$$anonfun$getDrops$4(this, world, pos, fortune))).map((Function1)new BeeHive$$anonfun$getDrops.BeeHive$$anonfun$getDrops$5(this, world, pos, ret), List$.MODULE$.canBuildFrom());
        ((List)dropList.filter((Function1)new BeeHive$$anonfun$getDrops.BeeHive$$anonfun$getDrops$6(this, world, pos, fortune))).map((Function1)new BeeHive$$anonfun$getDrops.BeeHive$$anonfun$getDrops$7(this, world, pos, fortune, ret), List$.MODULE$.canBuildFrom());
        return ret;
    }
    
    public BeeHive copy(final String hiveId, final ResourceLocation modelLocation, final int color, final int lightLevel, final HiveDescription hive) {
        return new BeeHive(hiveId, modelLocation, color, lightLevel, hive);
    }
    
    public String copy$default$1() {
        return this.hiveId();
    }
    
    public ResourceLocation copy$default$2() {
        return this.modelLocation();
    }
    
    public int copy$default$3() {
        return this.color();
    }
    
    public int copy$default$4() {
        return this.lightLevel();
    }
    
    public HiveDescription copy$default$5() {
        return this.hive();
    }
    
    public String productPrefix() {
        return "BeeHive";
    }
    
    public int productArity() {
        return 5;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 4 -> this.hive();
            case 3 -> BoxesRunTime.boxToInteger(this.lightLevel());
            case 2 -> BoxesRunTime.boxToInteger(this.color());
            case 1 -> this.modelLocation();
            case 0 -> this.hiveId();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof BeeHive;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.hiveId())), Statics.anyHash((Object)this.modelLocation())), this.color()), this.lightLevel()), Statics.anyHash((Object)this.hive())), 5);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof BeeHive) {
                final BeeHive beeHive = (BeeHive)x$1;
                final String hiveId = this.hiveId();
                final String hiveId2 = beeHive.hiveId();
                boolean b = false;
                Label_0165: {
                    Label_0164: {
                        if (hiveId == null) {
                            if (hiveId2 != null) {
                                break Label_0164;
                            }
                        }
                        else if (!hiveId.equals(hiveId2)) {
                            break Label_0164;
                        }
                        final ResourceLocation modelLocation = this.modelLocation();
                        final ResourceLocation modelLocation2 = beeHive.modelLocation();
                        if (modelLocation == null) {
                            if (modelLocation2 != null) {
                                break Label_0164;
                            }
                        }
                        else if (!modelLocation.equals(modelLocation2)) {
                            break Label_0164;
                        }
                        if (this.color() == beeHive.color() && this.lightLevel() == beeHive.lightLevel()) {
                            final HiveDescription hive = this.hive();
                            final HiveDescription hive2 = beeHive.hive();
                            if (hive == null) {
                                if (hive2 != null) {
                                    break Label_0164;
                                }
                            }
                            else if (!hive.equals(hive2)) {
                                break Label_0164;
                            }
                            if (beeHive.canEqual(this)) {
                                b = true;
                                break Label_0165;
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
    
    public BeeHive(final String hiveId, final ResourceLocation modelLocation, final int color, final int lightLevel, final HiveDescription hive) {
        this.hiveId = hiveId;
        this.modelLocation = modelLocation;
        this.color = color;
        this.lightLevel = lightLevel;
        this.hive = hive;
        super(new StringBuilder().append((Object)"BeeHive").append((Object)hiveId).toString(), (Material)MaterialBeehive$.MODULE$);
        Product$class.$init$((Product)this);
        this.func_149711_c(1.0f);
        this.setHarvestLevel("scoop", 0);
        ((Block)this).field_149784_t = lightLevel;
    }
}
