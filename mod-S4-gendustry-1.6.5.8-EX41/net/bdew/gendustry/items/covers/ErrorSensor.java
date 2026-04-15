// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.items.covers;

import forestry.api.core.IErrorLogicSource;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001I2q!\u0001\u0002\u0011\u0002G\u0005QBA\u0006FeJ|'oU3og>\u0014(BA\u0002\u0005\u0003\u0019\u0019wN^3sg*\u0011QAB\u0001\u0006SR,Wn\u001d\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0003\u00019\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007\"B\u000b\u0001\r\u00031\u0012AA5e+\u00059\u0002C\u0001\r\u001c\u001d\ty\u0011$\u0003\u0002\u001b!\u00051\u0001K]3eK\u001aL!\u0001H\u000f\u0003\rM#(/\u001b8h\u0015\tQ\u0002\u0003C\u0003 \u0001\u0019\u0005a#\u0001\nhKR,f\u000eT8dC2L'0\u001a3OC6,\u0007\"B\u0011\u0001\r\u0003\u0011\u0013\u0001C5t\u0003\u000e$\u0018N^3\u0015\u0005\r2\u0003CA\b%\u0013\t)\u0003CA\u0004C_>dW-\u00198\t\u000b\u001d\u0002\u0003\u0019\u0001\u0015\u0002\u0005Q,\u0007CA\u00151\u001b\u0005Q#BA\u0016-\u0003\u0011\u0019wN]3\u000b\u00055r\u0013aA1qS*\tq&\u0001\u0005g_J,7\u000f\u001e:z\u0013\t\t$FA\tJ\u000bJ\u0014xN\u001d'pO&\u001c7k\\;sG\u0016\u0004")
public interface ErrorSensor
{
    String id();
    
    String getUnLocalizedName();
    
    boolean isActive(final IErrorLogicSource p0);
}
