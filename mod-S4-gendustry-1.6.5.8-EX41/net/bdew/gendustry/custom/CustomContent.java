// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom;

import forestry.api.genetics.IAlleleRegistry;
import scala.collection.immutable.List;
import forestry.api.apiculture.IAlleleBeeSpecies;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001m;Q!\u0001\u0002\t\u0002-\tQbQ;ti>l7i\u001c8uK:$(BA\u0002\u0005\u0003\u0019\u0019Wo\u001d;p[*\u0011QAB\u0001\nO\u0016tG-^:uefT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001A\u0011A\"D\u0007\u0002\u0005\u0019)aB\u0001E\u0001\u001f\ti1)^:u_6\u001cuN\u001c;f]R\u001c\"!\u0004\t\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\r\u0005s\u0017PU3g\u0011\u00159R\u0002\"\u0001\u0019\u0003\u0019a\u0014N\\5u}Q\t1\u0002C\u0004\u001b\u001b\t\u0007I\u0011A\u000e\u0002\u0007I,w-F\u0001\u001d!\tiB%D\u0001\u001f\u0015\ty\u0002%\u0001\u0005hK:,G/[2t\u0015\t\t#%A\u0002ba&T\u0011aI\u0001\tM>\u0014Xm\u001d;ss&\u0011QE\b\u0002\u0010\u0013\u0006cG.\u001a7f%\u0016<\u0017n\u001d;ss\"1q%\u0004Q\u0001\nq\tAA]3hA!9\u0011&\u0004a\u0001\n\u0003Q\u0013!C7z'B,7-[3t+\u0005Y\u0003c\u0001\u00172g5\tQF\u0003\u0002/_\u0005I\u0011.\\7vi\u0006\u0014G.\u001a\u0006\u0003aI\t!bY8mY\u0016\u001cG/[8o\u0013\t\u0011TF\u0001\u0003MSN$\bC\u0001\u00075\u0013\t)$A\u0001\u0006CK\u0016\u001c\u0006/Z2jKNDqaN\u0007A\u0002\u0013\u0005\u0001(A\u0007nsN\u0003XmY5fg~#S-\u001d\u000b\u0003sq\u0002\"!\u0005\u001e\n\u0005m\u0012\"\u0001B+oSRDq!\u0010\u001c\u0002\u0002\u0003\u00071&A\u0002yIEBaaP\u0007!B\u0013Y\u0013AC7z'B,7-[3tA!)\u0011)\u0004C\u0001\u0005\u0006\u0001\"/Z4jgR,'O\u0011:b]\u000eDWm\u001d\u000b\u0002s!)A)\u0004C\u0001\u0005\u0006y!/Z4jgR,'o\u00159fG&,7\u000fC\u0003G\u001b\u0011\u0005q)\u0001\tm_>\\W\u000f\u001d\"fKN\u0003XmY5fgR\u0011\u0001J\u0014\t\u0003\u00132k\u0011A\u0013\u0006\u0003\u0017\u0002\n!\"\u00199jGVdG/\u001e:f\u0013\ti%JA\tJ\u00032dW\r\\3CK\u0016\u001c\u0006/Z2jKNDQaT#A\u0002A\u000b1!^5e!\t\tFK\u0004\u0002\u0012%&\u00111KE\u0001\u0007!J,G-\u001a4\n\u0005U3&AB*ue&twM\u0003\u0002T%!)\u0001,\u0004C\u0001\u0005\u0006\t\"/Z4jgR,'/T;uCRLwN\\:\t\u000bikA\u0011\u0001\"\u0002#I,w-[:uKJ$V-\u001c9mCR,7\u000f")
public final class CustomContent
{
    public static void registerTemplates() {
        CustomContent$.MODULE$.registerTemplates();
    }
    
    public static void registerMutations() {
        CustomContent$.MODULE$.registerMutations();
    }
    
    public static IAlleleBeeSpecies lookupBeeSpecies(final String uid) {
        return CustomContent$.MODULE$.lookupBeeSpecies(uid);
    }
    
    public static void registerSpecies() {
        CustomContent$.MODULE$.registerSpecies();
    }
    
    public static void registerBranches() {
        CustomContent$.MODULE$.registerBranches();
    }
    
    public static void mySpecies_$eq(final List<BeeSpecies> x$1) {
        CustomContent$.MODULE$.mySpecies_$eq(x$1);
    }
    
    public static List<BeeSpecies> mySpecies() {
        return CustomContent$.MODULE$.mySpecies();
    }
    
    public static IAlleleRegistry reg() {
        return CustomContent$.MODULE$.reg();
    }
}
