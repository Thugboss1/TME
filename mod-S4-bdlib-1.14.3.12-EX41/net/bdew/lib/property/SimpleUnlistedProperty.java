// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.property;

import scala.None$;
import scala.Option$;
import net.minecraftforge.common.property.IExtendedBlockState;
import scala.Option;
import net.minecraft.block.state.IBlockState;
import scala.reflect.ScalaSignature;
import net.minecraftforge.common.property.IUnlistedProperty;

@ScalaSignature(bytes = "\u0006\u0001%4A!\u0001\u0002\u0001\u0017\t12+[7qY\u0016,f\u000e\\5ti\u0016$\u0007K]8qKJ$\u0018P\u0003\u0002\u0004\t\u0005A\u0001O]8qKJ$\u0018P\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\u000b\u0003\u0019\u0001\u001a2\u0001A\u0007\u0016!\tq1#D\u0001\u0010\u0015\t\u0001\u0012#\u0001\u0003mC:<'\"\u0001\n\u0002\t)\fg/Y\u0005\u0003)=\u0011aa\u00142kK\u000e$\bc\u0001\f\u001d=5\tqC\u0003\u0002\u00041)\u0011\u0011DG\u0001\u0007G>lWn\u001c8\u000b\u0005mA\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0003;]\u0011\u0011#S+oY&\u001cH/\u001a3Qe>\u0004XM\u001d;z!\ty\u0002\u0005\u0004\u0001\u0005\u000b\u0005\u0002!\u0019\u0001\u0012\u0003\u0003Q\u000b\"aI\u0015\u0011\u0005\u0011:S\"A\u0013\u000b\u0003\u0019\nQa]2bY\u0006L!\u0001K\u0013\u0003\u000f9{G\u000f[5oOB\u0011AEK\u0005\u0003W\u0015\u00121!\u00118z\u0011!i\u0003A!b\u0001\n\u0003q\u0013\u0001\u00028b[\u0016,\u0012a\f\t\u0003aMr!\u0001J\u0019\n\u0005I*\u0013A\u0002)sK\u0012,g-\u0003\u00025k\t11\u000b\u001e:j]\u001eT!AM\u0013\t\u0011]\u0002!\u0011!Q\u0001\n=\nQA\\1nK\u0002B\u0001\"\u000f\u0001\u0003\u0002\u0003\u0006IAO\u0001\u0004G2\u001c\bc\u0001\u0019<=%\u0011A(\u000e\u0002\u0006\u00072\f7o\u001d\u0005\u0006}\u0001!\taP\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0007\u0001\u00135\tE\u0002B\u0001yi\u0011A\u0001\u0005\u0006[u\u0002\ra\f\u0005\u0006su\u0002\rA\u000f\u0005\u0006\u000b\u0002!\tER\u0001\bO\u0016$H+\u001f9f)\u0005Q\u0004\"\u0002%\u0001\t\u0003J\u0015aB4fi:\u000bW.\u001a\u000b\u0002_!)1\n\u0001C!\u0019\u0006ia/\u00197vKR{7\u000b\u001e:j]\u001e$\"!T(\u0011\u00059q\u0015B\u0001\u001b\u0010\u0011\u0015\u0001&\n1\u0001\u001f\u0003\u00151\u0018\r\\;f\u0011\u0015\u0011\u0006\u0001\"\u0011T\u0003\u001dI7OV1mS\u0012$\"\u0001V,\u0011\u0005\u0011*\u0016B\u0001,&\u0005\u001d\u0011un\u001c7fC:DQ\u0001U)A\u0002yAQ!\u0017\u0001\u0005\u0002i\u000b1aZ3u)\tYf\fE\u0002%9zI!!X\u0013\u0003\r=\u0003H/[8o\u0011\u0015y\u0006\f1\u0001a\u0003\u0015\u0019H/\u0019;f!\t\tw-D\u0001c\u0015\ty6M\u0003\u0002eK\u0006)!\r\\8dW*\u0011a\rC\u0001\n[&tWm\u0019:bMRL!\u0001\u001b2\u0003\u0017%\u0013En\\2l'R\fG/\u001a")
public class SimpleUnlistedProperty<T> implements IUnlistedProperty<T>
{
    private final String name;
    private final Class<T> cls;
    
    public String name() {
        return this.name;
    }
    
    public Class<T> getType() {
        return this.cls;
    }
    
    public String getName() {
        return this.name();
    }
    
    public String valueToString(final T value) {
        return value.toString();
    }
    
    public boolean isValid(final T value) {
        return true;
    }
    
    public Option<T> get(final IBlockState state) {
        Object module$;
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState ebs = (IExtendedBlockState)state;
            module$ = (ebs.getUnlistedNames().contains(this) ? Option$.MODULE$.apply(ebs.getValue((IUnlistedProperty)this)) : None$.MODULE$);
        }
        else {
            module$ = None$.MODULE$;
        }
        return (Option<T>)module$;
    }
    
    public SimpleUnlistedProperty(final String name, final Class<T> cls) {
        this.name = name;
        this.cls = cls;
    }
}
