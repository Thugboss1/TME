// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.jeibees;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Serializable;
import scala.Product;
import forestry.api.genetics.ISpeciesRoot;
import scala.collection.immutable.Map;
import java.io.File;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005uv!B\u0001\u0003\u0011\u0003I\u0011AB\"p]\u001aLwM\u0003\u0002\u0004\t\u00059!.Z5cK\u0016\u001c(BA\u0003\u0007\u0003\u0011\u0011G-Z<\u000b\u0003\u001d\t1A\\3u\u0007\u0001\u0001\"AC\u0006\u000e\u0003\t1Q\u0001\u0004\u0002\t\u00025\u0011aaQ8oM&<7CA\u0006\u000f!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fM\")Qc\u0003C\u0001-\u00051A(\u001b8jiz\"\u0012!\u0003\u0005\b1-\u0001\r\u0011\"\u0001\u001a\u0003A\u0019\bn\\<SKF,\u0018N]3nK:$8/F\u0001\u001b!\ty1$\u0003\u0002\u001d!\t9!i\\8mK\u0006t\u0007b\u0002\u0010\f\u0001\u0004%\taH\u0001\u0015g\"|wOU3rk&\u0014X-\\3oiN|F%Z9\u0015\u0005\u0001\u001a\u0003CA\b\"\u0013\t\u0011\u0003C\u0001\u0003V]&$\bb\u0002\u0013\u001e\u0003\u0003\u0005\rAG\u0001\u0004q\u0012\n\u0004B\u0002\u0014\fA\u0003&!$A\ttQ><(+Z9vSJ,W.\u001a8ug\u0002Bq\u0001K\u0006A\u0002\u0013\u0005\u0011$\u0001\u0006tQ><8+Z2sKRDqAK\u0006A\u0002\u0013\u00051&\u0001\btQ><8+Z2sKR|F%Z9\u0015\u0005\u0001b\u0003b\u0002\u0013*\u0003\u0003\u0005\rA\u0007\u0005\u0007]-\u0001\u000b\u0015\u0002\u000e\u0002\u0017MDwn^*fGJ,G\u000f\t\u0005\ba-\u0001\r\u0011\"\u0001\u001a\u00039IG-\u001a8uS\u001aLx)\u001a8p[\u0016DqAM\u0006A\u0002\u0013\u00051'\u0001\njI\u0016tG/\u001b4z\u000f\u0016tw.\\3`I\u0015\fHC\u0001\u00115\u0011\u001d!\u0013'!AA\u0002iAaAN\u0006!B\u0013Q\u0012aD5eK:$\u0018NZ=HK:|W.\u001a\u0011\t\u000faZ\u0001\u0019!C\u0001s\u0005Y!o\\8u\u0007>tg-[4t+\u0005Q\u0004\u0003B\u001eA\u00052k\u0011\u0001\u0010\u0006\u0003{y\n\u0011\"[7nkR\f'\r\\3\u000b\u0005}\u0002\u0012AC2pY2,7\r^5p]&\u0011\u0011\t\u0010\u0002\u0004\u001b\u0006\u0004\bCA\"K\u001b\u0005!%BA#G\u0003!9WM\\3uS\u000e\u001c(BA$I\u0003\r\t\u0007/\u001b\u0006\u0002\u0013\u0006Aam\u001c:fgR\u0014\u00180\u0003\u0002L\t\na\u0011j\u00159fG&,7OU8piB\u0011QJT\u0007\u0002\u0017\u0019!qj\u0003!Q\u0005)\u0011vn\u001c;D_:4\u0017nZ\n\u0005\u001d:\tF\u000b\u0005\u0002\u0010%&\u00111\u000b\u0005\u0002\b!J|G-^2u!\tyQ+\u0003\u0002W!\ta1+\u001a:jC2L'0\u00192mK\"A\u0001L\u0014BK\u0002\u0013\u0005\u0011$A\u0007tQ><X*\u001e;bi&|gn\u001d\u0005\t5:\u0013\t\u0012)A\u00055\u0005q1\u000f[8x\u001bV$\u0018\r^5p]N\u0004\u0003\u0002\u0003/O\u0005+\u0007I\u0011A\r\u0002\u0017MDwn\u001e)s_\u0012,8-\u001a\u0005\t=:\u0013\t\u0012)A\u00055\u0005a1\u000f[8x!J|G-^2fA!)QC\u0014C\u0001AR\u0019A*\u00192\t\u000ba{\u0006\u0019\u0001\u000e\t\u000bq{\u0006\u0019\u0001\u000e\t\u000f\u0011t\u0015\u0011!C\u0001K\u0006!1m\u001c9z)\raem\u001a\u0005\b1\u000e\u0004\n\u00111\u0001\u001b\u0011\u001da6\r%AA\u0002iAq!\u001b(\u0012\u0002\u0013\u0005!.\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003-T#A\u00077,\u00035\u0004\"A\\:\u000e\u0003=T!\u0001]9\u0002\u0013Ut7\r[3dW\u0016$'B\u0001:\u0011\u0003)\tgN\\8uCRLwN\\\u0005\u0003i>\u0014\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001d1h*%A\u0005\u0002)\fabY8qs\u0012\"WMZ1vYR$#\u0007C\u0004y\u001d\u0006\u0005I\u0011I=\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005Q\bcA>\u0002\u00025\tAP\u0003\u0002~}\u0006!A.\u00198h\u0015\u0005y\u0018\u0001\u00026bm\u0006L1!a\u0001}\u0005\u0019\u0019FO]5oO\"I\u0011q\u0001(\u0002\u0002\u0013\u0005\u0011\u0011B\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0003\u0003\u0017\u00012aDA\u0007\u0013\r\ty\u0001\u0005\u0002\u0004\u0013:$\b\"CA\n\u001d\u0006\u0005I\u0011AA\u000b\u00039\u0001(o\u001c3vGR,E.Z7f]R$B!a\u0006\u0002\u001eA\u0019q\"!\u0007\n\u0007\u0005m\u0001CA\u0002B]fD\u0011\u0002JA\t\u0003\u0003\u0005\r!a\u0003\t\u0013\u0005\u0005b*!A\u0005B\u0005\r\u0012a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u0005\u0015\u0002CBA\u0014\u0003S\t9\"D\u0001?\u0013\r\tYC\u0010\u0002\t\u0013R,'/\u0019;pe\"I\u0011q\u0006(\u0002\u0002\u0013\u0005\u0011\u0011G\u0001\tG\u0006tW)];bYR\u0019!$a\r\t\u0013\u0011\ni#!AA\u0002\u0005]\u0001\"CA\u001c\u001d\u0006\u0005I\u0011IA\u001d\u0003!A\u0017m\u001d5D_\u0012,GCAA\u0006\u0011%\tiDTA\u0001\n\u0003\ny$\u0001\u0005u_N#(/\u001b8h)\u0005Q\b\"CA\"\u001d\u0006\u0005I\u0011IA#\u0003\u0019)\u0017/^1mgR\u0019!$a\u0012\t\u0013\u0011\n\t%!AA\u0002\u0005]\u0001\"CA&\u0017\u0001\u0007I\u0011AA'\u0003=\u0011xn\u001c;D_:4\u0017nZ:`I\u0015\fHc\u0001\u0011\u0002P!AA%!\u0013\u0002\u0002\u0003\u0007!\bC\u0004\u0002T-\u0001\u000b\u0015\u0002\u001e\u0002\u0019I|w\u000e^\"p]\u001aLwm\u001d\u0011\t\u0013\u0005]3B1A\u0005\u0002\u0005e\u0013A\u00043jg\u0006\u0014G.\u001a3D_:4\u0017nZ\u000b\u0002\u0019\"9\u0011QL\u0006!\u0002\u0013a\u0015a\u00043jg\u0006\u0014G.\u001a3D_:4\u0017n\u001a\u0011\b\u0013\u0005\u00054\"!A\t\u0002\u0005\r\u0014A\u0003*p_R\u001cuN\u001c4jOB\u0019Q*!\u001a\u0007\u0011=[\u0011\u0011!E\u0001\u0003O\u001aR!!\u001a\u0002jQ\u0003r!a\u001b\u0002riQB*\u0004\u0002\u0002n)\u0019\u0011q\u000e\t\u0002\u000fI,h\u000e^5nK&!\u00111OA7\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|gN\r\u0005\b+\u0005\u0015D\u0011AA<)\t\t\u0019\u0007\u0003\u0006\u0002>\u0005\u0015\u0014\u0011!C#\u0003\u007fA!\"! \u0002f\u0005\u0005I\u0011QA@\u0003\u0015\t\u0007\u000f\u001d7z)\u0015a\u0015\u0011QAB\u0011\u0019A\u00161\u0010a\u00015!1A,a\u001fA\u0002iA!\"a\"\u0002f\u0005\u0005I\u0011QAE\u0003\u001d)h.\u00199qYf$B!a#\u0002\u0018B)q\"!$\u0002\u0012&\u0019\u0011q\u0012\t\u0003\r=\u0003H/[8o!\u0015y\u00111\u0013\u000e\u001b\u0013\r\t)\n\u0005\u0002\u0007)V\u0004H.\u001a\u001a\t\u0013\u0005e\u0015QQA\u0001\u0002\u0004a\u0015a\u0001=%a!Q\u0011QTA3\u0003\u0003%I!a(\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003C\u00032a_AR\u0013\r\t)\u000b \u0002\u0007\u001f\nTWm\u0019;\t\u000f\u0005%6\u0002\"\u0001\u0002,\u0006!An\\1e)\r\u0001\u0013Q\u0016\u0005\t\u0003_\u000b9\u000b1\u0001\u00022\u0006!a-\u001b7f!\u0011\t\u0019,!/\u000e\u0005\u0005U&bAA\\}\u0006\u0011\u0011n\\\u0005\u0005\u0003w\u000b)L\u0001\u0003GS2,\u0007")
public final class Config
{
    public static void load(final File file) {
        Config$.MODULE$.load(file);
    }
    
    public static RootConfig disabledConfig() {
        return Config$.MODULE$.disabledConfig();
    }
    
    public static void rootConfigs_$eq(final Map<ISpeciesRoot, RootConfig> x$1) {
        Config$.MODULE$.rootConfigs_$eq(x$1);
    }
    
    public static Map<ISpeciesRoot, RootConfig> rootConfigs() {
        return Config$.MODULE$.rootConfigs();
    }
    
    public static void identifyGenome_$eq(final boolean x$1) {
        Config$.MODULE$.identifyGenome_$eq(x$1);
    }
    
    public static boolean identifyGenome() {
        return Config$.MODULE$.identifyGenome();
    }
    
    public static void showSecret_$eq(final boolean x$1) {
        Config$.MODULE$.showSecret_$eq(x$1);
    }
    
    public static boolean showSecret() {
        return Config$.MODULE$.showSecret();
    }
    
    public static void showRequirements_$eq(final boolean x$1) {
        Config$.MODULE$.showRequirements_$eq(x$1);
    }
    
    public static boolean showRequirements() {
        return Config$.MODULE$.showRequirements();
    }
    
    public static class RootConfig implements Product, Serializable
    {
        private final boolean showMutations;
        private final boolean showProduce;
        
        public boolean showMutations() {
            return this.showMutations;
        }
        
        public boolean showProduce() {
            return this.showProduce;
        }
        
        public RootConfig copy(final boolean showMutations, final boolean showProduce) {
            return new RootConfig(showMutations, showProduce);
        }
        
        public boolean copy$default$1() {
            return this.showMutations();
        }
        
        public boolean copy$default$2() {
            return this.showProduce();
        }
        
        public String productPrefix() {
            return "RootConfig";
        }
        
        public int productArity() {
            return 2;
        }
        
        public Object productElement(final int x$1) {
            return switch (x$1) {
                default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                case 1 -> BoxesRunTime.boxToBoolean(this.showProduce());
                case 0 -> BoxesRunTime.boxToBoolean(this.showMutations());
            };
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof RootConfig;
        }
        
        @Override
        public int hashCode() {
            return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, this.showMutations() ? 1231 : 1237), this.showProduce() ? 1231 : 1237), 2);
        }
        
        @Override
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        @Override
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof RootConfig) {
                    final RootConfig rootConfig = (RootConfig)x$1;
                    if (this.showMutations() == rootConfig.showMutations() && this.showProduce() == rootConfig.showProduce() && rootConfig.canEqual(this)) {
                        return true;
                    }
                }
                return false;
            }
            return true;
        }
        
        public RootConfig(final boolean showMutations, final boolean showProduce) {
            this.showMutations = showMutations;
            this.showProduce = showProduce;
            Product$class.$init$((Product)this);
        }
    }
}
