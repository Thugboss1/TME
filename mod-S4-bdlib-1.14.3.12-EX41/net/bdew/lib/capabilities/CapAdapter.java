// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import scala.None$;
import scala.Option;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001A3Q!\u0001\u0002\u0002\u0002-\u0011!bQ1q\u0003\u0012\f\u0007\u000f^3s\u0015\t\u0019A!\u0001\u0007dCB\f'-\u001b7ji&,7O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\u000b\u0003\u0019i\u0019\"\u0001A\u0007\u0011\u00059\tR\"A\b\u000b\u0003A\tQa]2bY\u0006L!AE\b\u0003\r\u0005s\u0017PU3g\u0011\u0015!\u0002\u0001\"\u0001\u0016\u0003\u0019a\u0014N\\5u}Q\ta\u0003E\u0002\u0018\u0001ai\u0011A\u0001\t\u00033ia\u0001\u0001B\u0003\u001c\u0001\t\u0007ADA\u0001U#\ti\u0002\u0005\u0005\u0002\u000f=%\u0011qd\u0004\u0002\b\u001d>$\b.\u001b8h!\tq\u0011%\u0003\u0002#\u001f\t\u0019\u0011I\\=\t\u000b\u0011\u0002A\u0011A\u0013\u0002\u000f\r\fgn\u0016:baR\u0019a%K\u001a\u0011\u000599\u0013B\u0001\u0015\u0010\u0005\u001d\u0011un\u001c7fC:DQAK\u0012A\u0002-\nA\u0001^5mKB\u0011A&M\u0007\u0002[)\u0011afL\u0001\u000bi&dW-\u001a8uSRL(B\u0001\u0019\t\u0003%i\u0017N\\3de\u00064G/\u0003\u00023[\tQA+\u001b7f\u000b:$\u0018\u000e^=\t\u000bQ\u001a\u0003\u0019A\u001b\u0002\tMLG-\u001a\t\u0003mej\u0011a\u000e\u0006\u0003q=\nA!\u001e;jY&\u0011!h\u000e\u0002\u000b\u000b:,XNR1dS:<\u0007\"\u0002\u0013\u0001\t\u0003aDC\u0001\u0014>\u0011\u0015q4\b1\u0001@\u0003\u0015\u0019H/Y2l!\t\u00015)D\u0001B\u0015\t\u0011u&\u0001\u0003ji\u0016l\u0017B\u0001#B\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0003G\u0001\u0011\u0005q)\u0001\u0003xe\u0006\u0004Hc\u0001%L\u0019B\u0019a\"\u0013\r\n\u0005){!AB(qi&|g\u000eC\u0003+\u000b\u0002\u00071\u0006C\u00035\u000b\u0002\u0007Q\u0007C\u0003G\u0001\u0011\u0005a\n\u0006\u0002I\u001f\")a(\u0014a\u0001\u007f\u0001")
public abstract class CapAdapter<T>
{
    public boolean canWrap(final TileEntity tile, final EnumFacing side) {
        return false;
    }
    
    public boolean canWrap(final ItemStack stack) {
        return false;
    }
    
    public Option<T> wrap(final TileEntity tile, final EnumFacing side) {
        return (Option<T>)None$.MODULE$;
    }
    
    public Option<T> wrap(final ItemStack stack) {
        return (Option<T>)None$.MODULE$;
    }
}
