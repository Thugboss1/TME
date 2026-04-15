// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import scala.collection.immutable.Map;
import forestry.api.genetics.IAlleleSpecies;
import net.bdew.gendustry.api.EnumMutationSetting;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001m;Q!\u0001\u0002\t\u0002-\tQ#T;uCR\u0014xN\\(wKJ\u0014\u0018\u000eZ3t\u00136\u0004HN\u0003\u0002\u0004\t\u00059\u0011\r]5j[Bd'BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!!F'vi\u0006$(o\u001c8Pm\u0016\u0014(/\u001b3fg&k\u0007\u000f\\\n\u0004\u001bAA\u0002CA\t\u0017\u001b\u0005\u0011\"BA\n\u0015\u0003\u0011a\u0017M\\4\u000b\u0003U\tAA[1wC&\u0011qC\u0005\u0002\u0007\u001f\nTWm\u0019;\u0011\u0005eqR\"\u0001\u000e\u000b\u0005ma\u0012A\u0003:fO&\u001cHO]5fg*\u0011Q\u0004B\u0001\u0004CBL\u0017BA\u0010\u001b\u0005IIU*\u001e;biJ|gn\u0014<feJLG-Z:\t\u000b\u0005jA\u0011\u0001\u0012\u0002\rqJg.\u001b;?)\u0005Y\u0001b\u0002\u0013\u000e\u0001\u0004%\t!J\u0001\n_Z,'O]5eKN,\u0012A\n\t\u0005O9\u0002\u0004(D\u0001)\u0015\tI#&A\u0005j[6,H/\u00192mK*\u00111\u0006L\u0001\u000bG>dG.Z2uS>t'\"A\u0017\u0002\u000bM\u001c\u0017\r\\1\n\u0005=B#aA'baB\u0011\u0011'\u000e\b\u0003eMj\u0011\u0001L\u0005\u0003i1\na\u0001\u0015:fI\u00164\u0017B\u0001\u001c8\u0005\u0019\u0019FO]5oO*\u0011A\u0007\f\t\u0003sij\u0011\u0001H\u0005\u0003wq\u00111#\u00128v[6+H/\u0019;j_:\u001cV\r\u001e;j]\u001eDq!P\u0007A\u0002\u0013\u0005a(A\u0007pm\u0016\u0014(/\u001b3fg~#S-\u001d\u000b\u0003\u007f\t\u0003\"A\r!\n\u0005\u0005c#\u0001B+oSRDqa\u0011\u001f\u0002\u0002\u0003\u0007a%A\u0002yIEBa!R\u0007!B\u00131\u0013AC8wKJ\u0014\u0018\u000eZ3tA!)q)\u0004C!\u0011\u0006\u00191/\u001a;\u0015\u0007}JE\u000bC\u0003K\r\u0002\u00071*A\u0004ta\u0016\u001c\u0017.Z:\u0011\u00051\u0013V\"A'\u000b\u00059{\u0015\u0001C4f]\u0016$\u0018nY:\u000b\u0005u\u0001&\"A)\u0002\u0011\u0019|'/Z:uefL!aU'\u0003\u001d%\u000bE\u000e\\3mKN\u0003XmY5fg\")QK\u0012a\u0001q\u000591/\u001a;uS:<\u0007\"B$\u000e\t\u0003:FcA Y5\")\u0011L\u0016a\u0001a\u0005Q1\u000f]3dS\u0016\u001cX+\u001b3\t\u000bU3\u0006\u0019\u0001\u001d")
public final class MutatronOverridesImpl
{
    public static void set(final String speciesUid, final EnumMutationSetting setting) {
        MutatronOverridesImpl$.MODULE$.set(speciesUid, setting);
    }
    
    public static void set(final IAlleleSpecies species, final EnumMutationSetting setting) {
        MutatronOverridesImpl$.MODULE$.set(species, setting);
    }
    
    public static void overrides_$eq(final Map<String, EnumMutationSetting> x$1) {
        MutatronOverridesImpl$.MODULE$.overrides_$eq(x$1);
    }
    
    public static Map<String, EnumMutationSetting> overrides() {
        return MutatronOverridesImpl$.MODULE$.overrides();
    }
}
