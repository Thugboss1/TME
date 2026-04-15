// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.nbt;

import scala.Function1;
import net.minecraft.nbt.NBTBase;
import scala.Option;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001]3Q!\u0001\u0002\u0002\u0002-\u0011QbQ8om\u0016\u0014H/\u001a3UsB,'BA\u0002\u0005\u0003\rq'\r\u001e\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0016\u00071IbeE\u0002\u0001\u001bM\u0001\"AD\t\u000e\u0003=Q\u0011\u0001E\u0001\u0006g\u000e\fG.Y\u0005\u0003%=\u0011a!\u00118z%\u00164\u0007c\u0001\u000b\u0016/5\t!!\u0003\u0002\u0017\u0005\t!A+\u001f9f!\tA\u0012\u0004\u0004\u0001\u0005\u000bi\u0001!\u0019A\u000e\u0003\u0003Q\u000b\"\u0001H\u0010\u0011\u00059i\u0012B\u0001\u0010\u0010\u0005\u001dqu\u000e\u001e5j]\u001e\u0004\"A\u0004\u0011\n\u0005\u0005z!aA!os\"A1\u0005\u0001B\u0002B\u0003-A%\u0001\u0006fm&$WM\\2fIE\u00022\u0001F\u000b&!\tAb\u0005B\u0003(\u0001\t\u00071DA\u0001S\u0011\u0015I\u0003\u0001\"\u0001+\u0003\u0019a\u0014N\\5u}Q\t1\u0006\u0006\u0002-[A!A\u0003A\f&\u0011\u0015\u0019\u0003\u0006q\u0001%\u0011\u001dy\u0003A1A\u0005\u0002A\n1\"\u001a8d_\u0012,G\rV=qKV\tA\u0005\u0003\u00043\u0001\u0001\u0006I\u0001J\u0001\rK:\u001cw\u000eZ3e)f\u0004X\r\t\u0005\bi\u0001\u0011\r\u0011\"\u00116\u0003\tIG-F\u00017!\tqq'\u0003\u00029\u001f\t\u0019\u0011J\u001c;\t\ri\u0002\u0001\u0015!\u00037\u0003\rIG\r\t\u0005\u0006y\u00011\t!P\u0001\u0007K:\u001cw\u000eZ3\u0015\u0005\u0015r\u0004\"B <\u0001\u00049\u0012!\u0001<\t\u000b\u0005\u0003a\u0011\u0001\"\u0002\r\u0011,7m\u001c3f)\t\u0019e\tE\u0002\u000f\t^I!!R\b\u0003\r=\u0003H/[8o\u0011\u0015y\u0004\t1\u0001&\u0011\u0015A\u0005\u0001\"\u0011J\u0003\u0015!xN\u0014\"U)\tQ\u0015\u000b\u0005\u0002L\u001f6\tAJ\u0003\u0002\u0004\u001b*\u0011a\nC\u0001\n[&tWm\u0019:bMRL!\u0001\u0015'\u0003\u000f9\u0013EKQ1tK\")!k\u0012a\u0001/\u0005\t\u0001\u000fC\u0003U\u0001\u0011\u0005S+A\u0003u_Z\u000bG\u000e\u0006\u0002D-\")qh\u0015a\u0001\u0015\u0002")
public abstract class ConvertedType<T, R> implements Type<T>
{
    private final Type<R> encodedType;
    private final int id;
    
    public Type<R> encodedType() {
        return this.encodedType;
    }
    
    @Override
    public int id() {
        return this.id;
    }
    
    public abstract R encode(final T p0);
    
    public abstract Option<T> decode(final R p0);
    
    @Override
    public NBTBase toNBT(final T p) {
        return this.encodedType().toNBT(this.encode(p));
    }
    
    @Override
    public Option<T> toVal(final NBTBase v) {
        return (Option<T>)this.encodedType().toVal(v).flatMap((Function1)new ConvertedType$$anonfun$toVal.ConvertedType$$anonfun$toVal$1(this));
    }
    
    public ConvertedType(final Type<R> evidence$1) {
        this.encodedType = Type$.MODULE$.apply(evidence$1);
        this.id = this.encodedType().id();
    }
}
