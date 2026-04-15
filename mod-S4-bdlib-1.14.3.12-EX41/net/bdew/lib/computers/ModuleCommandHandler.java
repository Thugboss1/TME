// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Function0;
import scala.reflect.ClassTag;
import scala.reflect.ScalaSignature;
import net.bdew.lib.multiblock.tile.TileModule;
import net.bdew.lib.multiblock.tile.TileController;

@ScalaSignature(bytes = "\u0006\u0001\u00053A!\u0001\u0002\u0001\u0017\t!Rj\u001c3vY\u0016\u001cu.\\7b]\u0012D\u0015M\u001c3mKJT!a\u0001\u0003\u0002\u0013\r|W\u000e];uKJ\u001c(BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001!F\u0002\r[M\u0019\"\u0001A\u0007\u0011\u00079y\u0011#D\u0001\u0003\u0013\t\u0001\"A\u0001\nUS2,7i\\7nC:$\u0007*\u00198eY\u0016\u0014\bC\u0001\n\u0014\u0019\u0001!Q\u0001\u0006\u0001C\u0002U\u0011\u0011!T\t\u0003-q\u0001\"a\u0006\u000e\u000e\u0003aQ\u0011!G\u0001\u0006g\u000e\fG.Y\u0005\u00037a\u0011qAT8uQ&tw\r\u0005\u0002\u001eE5\taD\u0003\u0002 A\u0005!A/\u001b7f\u0015\t\tC!\u0001\u0006nk2$\u0018N\u00197pG.L!a\t\u0010\u0003\u0015QKG.Z'pIVdW\r\u0003\u0005&\u0001\t\r\t\u0015a\u0003'\u0003))g/\u001b3f]\u000e,G%\r\t\u0004O)bS\"\u0001\u0015\u000b\u0005%B\u0012a\u0002:fM2,7\r^\u0005\u0003W!\u0012\u0001b\u00117bgN$\u0016m\u001a\t\u0003%5\"QA\f\u0001C\u0002=\u0012\u0011\u0001V\t\u0003-A\u0002\"!H\u0019\n\u0005Ir\"A\u0004+jY\u0016\u001cuN\u001c;s_2dWM\u001d\u0005\u0006i\u0001!\t!N\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003Y\"\"a\u000e\u001d\u0011\t9\u0001A&\u0005\u0005\u0006KM\u0002\u001dA\n\u0005\u0006u\u0001!\taO\u0001\bO\u0016$8i\u001c:f)\taC\bC\u0003>s\u0001\u0007a(A\u0002dib\u00042AD \u0012\u0013\t\u0001%AA\u0006DC2d7i\u001c8uKb$\b")
public class ModuleCommandHandler<T extends TileController, M extends TileModule> extends TileCommandHandler<M>
{
    private final ClassTag<T> evidence$1;
    
    public T getCore(final CallContext<M> ctx) {
        return (T)ctx.tile().getCoreAs(this.evidence$1).getOrElse((Function0)new ModuleCommandHandler$$anonfun$getCore.ModuleCommandHandler$$anonfun$getCore$1(this));
    }
    
    public ModuleCommandHandler(final ClassTag<T> evidence$1) {
        this.evidence$1 = evidence$1;
    }
}
