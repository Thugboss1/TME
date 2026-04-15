// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.common.capabilities.Capability;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u00019;Q!\u0001\u0002\t\u0002-\t!BR8sO\u0016\u0004vn^3s\u0015\t\u0019A!A\u0003q_^,'O\u0003\u0002\u0006\r\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\r\u001b5\t!AB\u0003\u000f\u0005!\u0005qB\u0001\u0006G_J<W\rU8xKJ\u001c\"!\u0004\t\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\r\u0005s\u0017PU3g\u0011\u00159R\u0002\"\u0001\u0019\u0003\u0019a\u0014N\\5u}Q\t1\u0002C\u0004\u001b\u001b\u0001\u0007I\u0011A\u000e\u0002\u0007\r\u000b\u0005+F\u0001\u001d!\riBEJ\u0007\u0002=)\u0011q\u0004I\u0001\rG\u0006\u0004\u0018MY5mSRLWm\u001d\u0006\u0003C\t\naaY8n[>t'BA\u0012\t\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!!\n\u0010\u0003\u0015\r\u000b\u0007/\u00192jY&$\u0018\u0010\u0005\u0002(U5\t\u0001F\u0003\u0002*E\u00051QM\\3sOfL!a\u000b\u0015\u0003\u001d%+e.\u001a:hsN#xN]1hK\"9Q&\u0004a\u0001\n\u0003q\u0013aB\"B!~#S-\u001d\u000b\u0003_I\u0002\"!\u0005\u0019\n\u0005E\u0012\"\u0001B+oSRDqa\r\u0017\u0002\u0002\u0003\u0007A$A\u0002yIEBC\u0001L\u001bC\u0007*\u0012a'\u000f\t\u0003;]J!\u0001\u000f\u0010\u0003!\r\u000b\u0007/\u00192jY&$\u00180\u00138kK\u000e$8&\u0001\u001e\u0011\u0005m\u0002U\"\u0001\u001f\u000b\u0005ur\u0014\u0001B7fi\u0006T!a\u0010\n\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002By\t11/\u001a;uKJ\fQA^1mk\u0016\u001c\u0013A\n\u0005\u0007\u000b6\u0001\u000b\u0015\u0002\u000f\u0002\t\r\u000b\u0005\u000b\t\u0005\t\u000f6A)\u0019!C\u0001\u0011\u0006)!/\u0019;j_V\t\u0011\n\u0005\u0002\u0012\u0015&\u00111J\u0005\u0002\u0006\r2|\u0017\r\u001e\u0005\t\u001b6A\t\u0011)Q\u0005\u0013\u00061!/\u0019;j_\u0002\u0002")
public final class ForgePower
{
    public static float ratio() {
        return ForgePower$.MODULE$.ratio();
    }
    
    @CapabilityInject(IEnergyStorage.class)
    public static void CAP_$eq(final Capability<IEnergyStorage> x$1) {
        ForgePower$.MODULE$.CAP_$eq(x$1);
    }
    
    public static Capability<IEnergyStorage> CAP() {
        return ForgePower$.MODULE$.CAP();
    }
}
