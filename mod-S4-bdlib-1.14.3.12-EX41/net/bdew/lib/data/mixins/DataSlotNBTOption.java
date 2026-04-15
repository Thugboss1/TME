// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.mixins;

import scala.Option;
import scala.Enumeration;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.nbt.Type;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001E3q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\tECR\f7\u000b\\8u\u001d\n#v\n\u001d;j_:T!a\u0001\u0003\u0002\r5L\u00070\u001b8t\u0015\t)a!\u0001\u0003eCR\f'BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001!\u0006\u0002\u000f+M\u0011\u0001a\u0004\t\u0004!E\u0019R\"\u0001\u0002\n\u0005I\u0011!A\u0004#bi\u0006\u001cFn\u001c;PaRLwN\u001c\t\u0003)Ua\u0001\u0001B\u0003\u0017\u0001\t\u0007qCA\u0001U#\tAb\u0004\u0005\u0002\u001a95\t!DC\u0001\u001c\u0003\u0015\u00198-\u00197b\u0013\ti\"DA\u0004O_RD\u0017N\\4\u0011\u0005ey\u0012B\u0001\u0011\u001b\u0005\r\te.\u001f\u0005\u0006E\u0001!\taI\u0001\u0007I%t\u0017\u000e\u001e\u0013\u0015\u0003\u0011\u0002\"!G\u0013\n\u0005\u0019R\"\u0001B+oSRDQ\u0001\u000b\u0001\u0007\u0004%\nqA\u001c2u)f\u0004X-F\u0001+!\rYcfE\u0007\u0002Y)\u0011QFB\u0001\u0004]\n$\u0018BA\u0018-\u0005\u0011!\u0016\u0010]3\t\u000bE\u0002A\u0011\t\u001a\u0002\tM\fg/\u001a\u000b\u0004IMb\u0004\"\u0002\u001b1\u0001\u0004)\u0014!\u0001;\u0011\u0005YRT\"A\u001c\u000b\u00055B$BA\u001d\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002<o\tqaJ\u0011+UC\u001e\u001cu.\u001c9pk:$\u0007\"B\u001f1\u0001\u0004q\u0014\u0001B6j]\u0012\u0004\"aP#\u000f\u0005\u0001\u001bU\"A!\u000b\u0005\t#\u0011\u0001\u00022bg\u0016L!\u0001R!\u0002\u0015U\u0003H-\u0019;f\u0017&tG-\u0003\u0002G\u000f\n)a+\u00197vK&\u0011\u0001J\u0007\u0002\f\u000b:,X.\u001a:bi&|g\u000eC\u0003K\u0001\u0011\u00053*A\u0005m_\u0006$g+\u00197vKR\u0019Aj\u0014)\u0011\u0007ei5#\u0003\u0002O5\t1q\n\u001d;j_:DQ\u0001N%A\u0002UBQ!P%A\u0002y\u0002")
public interface DataSlotNBTOption<T>
{
    Type<T> nbtType();
    
    void save(final NBTTagCompound p0, final Enumeration.Value p1);
    
    Option<T> loadValue(final NBTTagCompound p0, final Enumeration.Value p1);
}
