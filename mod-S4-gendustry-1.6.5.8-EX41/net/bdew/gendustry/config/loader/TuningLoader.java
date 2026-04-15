// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import java.io.Reader;
import java.io.File;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001U;Q!\u0001\u0002\t\u00025\tA\u0002V;oS:<Gj\\1eKJT!a\u0001\u0003\u0002\r1|\u0017\rZ3s\u0015\t)a!\u0001\u0004d_:4\u0017n\u001a\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u001d=i\u0011A\u0001\u0004\u0006!\tA\t!\u0005\u0002\r)Vt\u0017N\\4M_\u0006$WM]\n\u0004\u001fIQ\u0002CA\n\u0019\u001b\u0005!\"BA\u000b\u0017\u0003\u0011a\u0017M\\4\u000b\u0003]\tAA[1wC&\u0011\u0011\u0004\u0006\u0002\u0007\u001f\nTWm\u0019;\u0011\u0005mqR\"\u0001\u000f\u000b\u0005u1\u0011aA1qS&\u0011q\u0004\b\u0002\u000e\u0013\u000e{gNZ5h\u0019>\fG-\u001a:\t\u000b\u0005zA\u0011\u0001\u0012\u0002\rqJg.\u001b;?)\u0005i\u0001bB\u0002\u0010\u0005\u0004%\t\u0001J\u000b\u0002KA\u0011aBJ\u0005\u0003O\t\u0011a\u0001T8bI\u0016\u0014\bBB\u0015\u0010A\u0003%Q%A\u0004m_\u0006$WM\u001d\u0011\t\u000b-zA\u0011\u0001\u0017\u0002\u00171|\u0017\r\u001a#fY\u0006LX\r\u001a\u000b\u0002[A\u0011a&M\u0007\u0002_)\t\u0001'A\u0003tG\u0006d\u0017-\u0003\u00023_\t!QK\\5u\u0011\u0015!t\u0002\"\u0001-\u0003=aw.\u00193D_:4\u0017n\u001a$jY\u0016\u001c\b\"\u0002\u001c\u0010\t\u0003:\u0014A\u00037pC\u0012\u001cuN\u001c4jOR\u0011\u0001h\u000f\t\u0003]eJ!AO\u0018\u0003\u000f\t{w\u000e\\3b]\")A(\u000ea\u0001{\u00051!/Z1eKJ\u0004\"AP!\u000e\u0003}R!\u0001\u0011\f\u0002\u0005%|\u0017B\u0001\"@\u0005\u0019\u0011V-\u00193fe\")ag\u0004C!\tR\u0011\u0001(\u0012\u0005\u0006\r\u000e\u0003\raR\u0001\u0005M&dW\r\u0005\u0002?\u0011&\u0011\u0011j\u0010\u0002\u0005\r&dW\rC\u00037\u001f\u0011\u00053\n\u0006\u00029\u0019\")QJ\u0013a\u0001\u001d\u0006a!/Z:pkJ\u001cWMT1nKB\u0011qJ\u0015\b\u0003]AK!!U\u0018\u0002\rA\u0013X\rZ3g\u0013\t\u0019FK\u0001\u0004TiJLgn\u001a\u0006\u0003#>\u0002")
public final class TuningLoader
{
    public static boolean loadConfig(final String resourceName) {
        return TuningLoader$.MODULE$.loadConfig(resourceName);
    }
    
    public static boolean loadConfig(final File file) {
        return TuningLoader$.MODULE$.loadConfig(file);
    }
    
    public static boolean loadConfig(final Reader reader) {
        return TuningLoader$.MODULE$.loadConfig(reader);
    }
    
    public static void loadConfigFiles() {
        TuningLoader$.MODULE$.loadConfigFiles();
    }
    
    public static void loadDelayed() {
        TuningLoader$.MODULE$.loadDelayed();
    }
    
    public static Loader loader() {
        return TuningLoader$.MODULE$.loader();
    }
}
