// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.forestry;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import forestry.api.lepidopterology.IAlleleButterflyCocoon;
import forestry.api.genetics.IAlleleBoolean;
import forestry.api.arboriculture.ITreeRoot;
import scala.collection.Seq;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.StringOps;
import forestry.api.genetics.IAlleleInteger;
import forestry.api.apiculture.IAlleleBeeSpecies;
import net.bdew.lib.Misc$;
import scala.collection.mutable.StringBuilder;
import forestry.api.arboriculture.IAlleleTreeSpecies;
import com.mojang.realmsclient.gui.ChatFormatting;
import scala.Predef$;
import scala.Predef;
import net.minecraft.nbt.NBTTagCompound;
import scala.Tuple3;
import scala.Option;
import forestry.api.genetics.IAllele;
import forestry.api.genetics.ISpeciesRoot;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.gendustry.api.items.IGeneSample;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u001df\u0001B\u0001\u0003\u0001.\u0011abR3oKN\u000bW\u000e\u001d7f\u0013:4wN\u0003\u0002\u0004\t\u0005Aam\u001c:fgR\u0014\u0018P\u0003\u0002\u0006\r\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001aE\u0003\u0001\u0019Qa\"\u0005\u0005\u0002\u000e%5\taB\u0003\u0002\u0010!\u0005!A.\u00198h\u0015\u0005\t\u0012\u0001\u00026bm\u0006L!a\u0005\b\u0003\r=\u0013'.Z2u!\t)\"$D\u0001\u0017\u0015\t9\u0002$A\u0003ji\u0016l7O\u0003\u0002\u001a\t\u0005\u0019\u0011\r]5\n\u0005m1\"aC%HK:,7+Y7qY\u0016\u0004\"!\b\u0011\u000e\u0003yQ\u0011aH\u0001\u0006g\u000e\fG.Y\u0005\u0003Cy\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u001eG%\u0011AE\b\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\tM\u0001\u0011)\u001a!C\u0001O\u0005!!o\\8u+\u0005A\u0003CA\u0015/\u001b\u0005Q#BA\u0016-\u0003!9WM\\3uS\u000e\u001c(BA\r.\u0015\u0005\u0019\u0011BA\u0018+\u00051I5\u000b]3dS\u0016\u001c(k\\8u\u0011!\t\u0004A!E!\u0002\u0013A\u0013!\u0002:p_R\u0004\u0003\u0002C\u001a\u0001\u0005+\u0007I\u0011\u0001\u001b\u0002\u0015\rD'o\\7pg>lW-F\u00016!\tib'\u0003\u00028=\t\u0019\u0011J\u001c;\t\u0011e\u0002!\u0011#Q\u0001\nU\n1b\u00195s_6|7o\\7fA!A1\b\u0001BK\u0002\u0013\u0005A(\u0001\u0004bY2,G.Z\u000b\u0002{A\u0011\u0011FP\u0005\u0003\u007f)\u0012q!S!mY\u0016dW\r\u0003\u0005B\u0001\tE\t\u0015!\u0003>\u0003\u001d\tG\u000e\\3mK\u0002BQa\u0011\u0001\u0005\u0002\u0011\u000ba\u0001P5oSRtD\u0003B#H\u0011&\u0003\"A\u0012\u0001\u000e\u0003\tAQA\n\"A\u0002!BQa\r\"A\u0002UBQa\u000f\"A\u0002uBQa\u0013\u0001\u0005\u00021\u000b!b\u001e:ji\u0016$vN\u0014\"U)\ti\u0005\u000b\u0005\u0002\u001e\u001d&\u0011qJ\b\u0002\u0005+:LG\u000fC\u0003R\u0015\u0002\u0007!+A\u0001u!\t\u0019\u0006,D\u0001U\u0015\t)f+A\u0002oERT!a\u0016\u0005\u0002\u00135Lg.Z2sC\u001a$\u0018BA-U\u00059q%\t\u0016+bO\u000e{W\u000e]8v]\u0012DQa\u0017\u0001\u0005\u0002q\u000b\u0001cZ3u\u0019>\u001c\u0017\r\\5{K\u0012t\u0015-\\3\u0015\u0003u\u0003\"AX1\u000f\u0005uy\u0016B\u00011\u001f\u0003\u0019\u0001&/\u001a3fM&\u0011!m\u0019\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005\u0001t\u0002F\u0001.f!\tia-\u0003\u0002h\u001d\tAqJ^3se&$W\rC\u0004j\u0001\u0005\u0005I\u0011\u00016\u0002\t\r|\u0007/\u001f\u000b\u0005\u000b.dW\u000eC\u0004'QB\u0005\t\u0019\u0001\u0015\t\u000fMB\u0007\u0013!a\u0001k!91\b\u001bI\u0001\u0002\u0004i\u0004bB8\u0001#\u0003%\t\u0001]\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005\t(F\u0001\u0015sW\u0005\u0019\bC\u0001;z\u001b\u0005)(B\u0001<x\u0003%)hn\u00195fG.,GM\u0003\u0002y=\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005i,(!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9A\u0010AI\u0001\n\u0003i\u0018AD2paf$C-\u001a4bk2$HEM\u000b\u0002}*\u0012QG\u001d\u0005\n\u0003\u0003\u0001\u0011\u0013!C\u0001\u0003\u0007\tabY8qs\u0012\"WMZ1vYR$3'\u0006\u0002\u0002\u0006)\u0012QH\u001d\u0005\n\u0003\u0013\u0001\u0011\u0011!C!\u0003\u0017\tQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DXCAA\u0007!\ri\u0011qB\u0005\u0003E:A\u0001\"a\u0005\u0001\u0003\u0003%\t\u0001N\u0001\raJ|G-^2u\u0003JLG/\u001f\u0005\n\u0003/\u0001\u0011\u0011!C\u0001\u00033\ta\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0003\u0002\u001c\u0005\u0005\u0002cA\u000f\u0002\u001e%\u0019\u0011q\u0004\u0010\u0003\u0007\u0005s\u0017\u0010C\u0005\u0002$\u0005U\u0011\u0011!a\u0001k\u0005\u0019\u0001\u0010J\u0019\t\u0013\u0005\u001d\u0002!!A\u0005B\u0005%\u0012a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u0005-\u0002CBA\u0017\u0003g\tY\"\u0004\u0002\u00020)\u0019\u0011\u0011\u0007\u0010\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u00026\u0005=\"\u0001C%uKJ\fGo\u001c:\t\u0013\u0005e\u0002!!A\u0005\u0002\u0005m\u0012\u0001C2b]\u0016\u000bX/\u00197\u0015\t\u0005u\u00121\t\t\u0004;\u0005}\u0012bAA!=\t9!i\\8mK\u0006t\u0007BCA\u0012\u0003o\t\t\u00111\u0001\u0002\u001c!I\u0011q\t\u0001\u0002\u0002\u0013\u0005\u0013\u0011J\u0001\tQ\u0006\u001c\bnQ8eKR\tQ\u0007C\u0005\u0002N\u0001\t\t\u0011\"\u0011\u0002P\u0005AAo\\*ue&tw\r\u0006\u0002\u0002\u000e!I\u00111\u000b\u0001\u0002\u0002\u0013\u0005\u0013QK\u0001\u0007KF,\u0018\r\\:\u0015\t\u0005u\u0012q\u000b\u0005\u000b\u0003G\t\t&!AA\u0002\u0005mqaBA.\u0005!\u0005\u0011QL\u0001\u000f\u000f\u0016tWmU1na2,\u0017J\u001c4p!\r1\u0015q\f\u0004\u0007\u0003\tA\t!!\u0019\u0014\u000b\u0005}\u00131\r\u0012\u0011\u0007u\t)'C\u0002\u0002hy\u0011a!\u00118z%\u00164\u0007bB\"\u0002`\u0011\u0005\u00111\u000e\u000b\u0003\u0003;B\u0001\"a\u001c\u0002`\u0011\u0005\u0011\u0011O\u0001\bMJ|WN\u0014\"U)\r)\u00151\u000f\u0005\u0007#\u00065\u0004\u0019\u0001*\t\u0011\u0005]\u0014q\fC\u0001\u0003s\n\u0011cZ3u\u0007\"\u0014x.\\8t_6,g*Y7f)\u0019\ti!a\u001f\u0002~!1a%!\u001eA\u0002!BaaMA;\u0001\u0004)\u0004BCAA\u0003?\n\t\u0011\"!\u0002\u0004\u0006)\u0011\r\u001d9msR9Q)!\"\u0002\b\u0006%\u0005B\u0002\u0014\u0002\u0000\u0001\u0007\u0001\u0006\u0003\u00044\u0003\u007f\u0002\r!\u000e\u0005\u0007w\u0005}\u0004\u0019A\u001f\t\u0015\u00055\u0015qLA\u0001\n\u0003\u000by)A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005E\u0015Q\u0014\t\u0006;\u0005M\u0015qS\u0005\u0004\u0003+s\"AB(qi&|g\u000e\u0005\u0004\u001e\u00033CS'P\u0005\u0004\u00037s\"A\u0002+va2,7\u0007C\u0005\u0002 \u0006-\u0015\u0011!a\u0001\u000b\u0006\u0019\u0001\u0010\n\u0019\t\u0015\u0005\r\u0016qLA\u0001\n\u0013\t)+A\u0006sK\u0006$'+Z:pYZ,G#\u0001\u0007")
public class GeneSampleInfo implements IGeneSample, Product, Serializable
{
    private final ISpeciesRoot root;
    private final int chromosome;
    private final IAllele allele;
    
    public static Option<Tuple3<ISpeciesRoot, Object, IAllele>> unapply(final GeneSampleInfo x$0) {
        return GeneSampleInfo$.MODULE$.unapply(x$0);
    }
    
    public static GeneSampleInfo apply(final ISpeciesRoot root, final int chromosome, final IAllele allele) {
        return GeneSampleInfo$.MODULE$.apply(root, chromosome, allele);
    }
    
    public static String getChromosomeName(final ISpeciesRoot root, final int chromosome) {
        return GeneSampleInfo$.MODULE$.getChromosomeName(root, chromosome);
    }
    
    public static GeneSampleInfo fromNBT(final NBTTagCompound t) {
        return GeneSampleInfo$.MODULE$.fromNBT(t);
    }
    
    @Override
    public ISpeciesRoot root() {
        return this.root;
    }
    
    @Override
    public int chromosome() {
        return this.chromosome;
    }
    
    @Override
    public IAllele allele() {
        return this.allele;
    }
    
    public void writeToNBT(final NBTTagCompound t) {
        t.func_74778_a("species", this.root().getUID());
        t.func_74768_a("chromosome", this.chromosome());
        t.func_74778_a("allele", this.allele().getUID());
    }
    
    @Override
    public String getLocalizedName() {
        final String chr = GeneSampleInfo$.MODULE$.getChromosomeName(this.root(), this.chromosome());
        final IAllele allele = this.allele();
        String s;
        if (allele == null) {
            s = Predef.Predef$any2stringadd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd((Object)ChatFormatting.RED), "*** ERROR ***");
        }
        else if (allele instanceof IAlleleTreeSpecies) {
            final IAlleleTreeSpecies alleleTreeSpecies = (IAlleleTreeSpecies)allele;
            final String k = new StringBuilder().append((Object)"for.trees.custom.treealyzer.sapling.").append((Object)alleleTreeSpecies.getUnlocalizedName().replace("trees.species.", "")).toString();
            s = (Misc$.MODULE$.hasLocal(k) ? Misc$.MODULE$.toLocal(k) : alleleTreeSpecies.getAlleleName());
        }
        else if (allele instanceof IAlleleBeeSpecies) {
            final IAlleleBeeSpecies alleleBeeSpecies = (IAlleleBeeSpecies)allele;
            final String i = new StringBuilder().append((Object)"for.bees.custom.beealyzer.drone.").append((Object)alleleBeeSpecies.getUnlocalizedName().replace("bees.species.", "")).toString();
            s = (Misc$.MODULE$.hasLocal(i) ? Misc$.MODULE$.toLocal(i) : alleleBeeSpecies.getAlleleName());
        }
        else if (allele instanceof IAlleleInteger) {
            final IAlleleInteger alleleInteger = (IAlleleInteger)allele;
            final String s2 = chr;
            String s3;
            if ("GIRTH".equals(s2)) {
                s3 = new StringOps(Predef$.MODULE$.augmentString("%d x %d")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(alleleInteger.getValue()), BoxesRunTime.boxToInteger(alleleInteger.getValue()) }));
            }
            else if ("FERTILITY".equals(s2) && !(this.root() instanceof ITreeRoot)) {
                s3 = BoxesRunTime.boxToInteger(alleleInteger.getValue()).toString();
            }
            else if ("CARBONIZATION".equals(s2)) {
                s3 = BoxesRunTime.boxToInteger(alleleInteger.getValue()).toString();
            }
            else if ("COMBUSTIBILITY".equals(s2)) {
                s3 = BoxesRunTime.boxToInteger(alleleInteger.getValue()).toString();
            }
            else if ("METABOLISM".equals(s2)) {
                s3 = BoxesRunTime.boxToInteger(alleleInteger.getValue()).toString();
            }
            else {
                s3 = alleleInteger.getAlleleName();
            }
            s = s3;
        }
        else if (allele instanceof IAlleleBoolean) {
            s = (((IAlleleBoolean)allele).getValue() ? Misc$.MODULE$.toLocal("gendustry.allele.true") : Misc$.MODULE$.toLocal("gendustry.allele.false"));
        }
        else if (allele instanceof IAlleleButterflyCocoon) {
            s = ((IAlleleButterflyCocoon)allele).getCocoonName();
        }
        else {
            s = allele.getAlleleName();
        }
        final String s4;
        final String str = s4 = s;
        final String s5 = "";
        Label_0609: {
            if (s4 == null) {
                if (s5 != null) {
                    break Label_0609;
                }
            }
            else if (!s4.equals(s5)) {
                break Label_0609;
            }
            return new StringOps(Predef$.MODULE$.augmentString("%s: %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.chromosome.").append((Object)chr).toString()), this.allele().getUID() }));
        }
        if (str.startsWith("for.")) {
            return new StringOps(Predef$.MODULE$.augmentString("%s: %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.chromosome.").append((Object)chr).toString()), str.replace("for.", "") }));
        }
        return new StringOps(Predef$.MODULE$.augmentString("%s: %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"gendustry.chromosome.").append((Object)chr).toString()), str }));
    }
    
    public GeneSampleInfo copy(final ISpeciesRoot root, final int chromosome, final IAllele allele) {
        return new GeneSampleInfo(root, chromosome, allele);
    }
    
    public ISpeciesRoot copy$default$1() {
        return this.root();
    }
    
    public int copy$default$2() {
        return this.chromosome();
    }
    
    public IAllele copy$default$3() {
        return this.allele();
    }
    
    public String productPrefix() {
        return "GeneSampleInfo";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> this.allele();
            case 1 -> BoxesRunTime.boxToInteger(this.chromosome());
            case 0 -> this.root();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof GeneSampleInfo;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.root())), this.chromosome()), Statics.anyHash((Object)this.allele())), 3);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof GeneSampleInfo) {
                final GeneSampleInfo geneSampleInfo = (GeneSampleInfo)x$1;
                final ISpeciesRoot root = this.root();
                final ISpeciesRoot root2 = geneSampleInfo.root();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (root == null) {
                            if (root2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!root.equals(root2)) {
                            break Label_0120;
                        }
                        if (this.chromosome() == geneSampleInfo.chromosome()) {
                            final IAllele allele = this.allele();
                            final IAllele allele2 = geneSampleInfo.allele();
                            if (allele == null) {
                                if (allele2 != null) {
                                    break Label_0120;
                                }
                            }
                            else if (!allele.equals(allele2)) {
                                break Label_0120;
                            }
                            if (geneSampleInfo.canEqual(this)) {
                                b = true;
                                break Label_0121;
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
    
    public GeneSampleInfo(final ISpeciesRoot root, final int chromosome, final IAllele allele) {
        this.root = root;
        this.chromosome = chromosome;
        this.allele = allele;
        Product$class.$init$((Product)this);
    }
}
