// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.interact;

import net.minecraftforge.fluids.capability.IFluidHandler;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001M2q!\u0001\u0002\u0011\u0002G\u0005QBA\u0007D\u0013\u001acW/\u001b3PkR\u0004X\u000f\u001e\u0006\u0003\u0007\u0011\t\u0001\"\u001b8uKJ\f7\r\u001e\u0006\u0003\u000b\u0019\t!\"\\;mi&\u0014Gn\\2l\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001A\u0004\u000b\u0011\u0005=\u0011R\"\u0001\t\u000b\u0005E1\u0011\u0001\u0002;jY\u0016L!a\u0005\t\u0003\u0019QKG.Z#yi\u0016tG-\u001a3\u0011\u0005U1R\"\u0001\u0002\n\u0005]\u0011!!D\"J\u001fV$\b/\u001e;GC\u000e,7\u000fC\u0003\u001a\u0001\u0019\u0005!$\u0001\bhKR|U\u000f\u001e9viR\u000bgn[:\u0016\u0003m\u00012\u0001\b\u0014*\u001d\ti2E\u0004\u0002\u001fC5\tqD\u0003\u0002!\u0019\u00051AH]8pizJ\u0011AI\u0001\u0006g\u000e\fG.Y\u0005\u0003I\u0015\nq\u0001]1dW\u0006<WMC\u0001#\u0013\t9\u0003F\u0001\u0003MSN$(B\u0001\u0013&!\tQ\u0013'D\u0001,\u0015\taS&\u0001\u0006dCB\f'-\u001b7jifT!AL\u0018\u0002\r\u0019dW/\u001b3t\u0015\t\u0001$\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\u0005IZ#!D%GYVLG\rS1oI2,'\u000f")
public interface CIFluidOutput extends CIOutputFaces
{
    List<IFluidHandler> getOutputTanks();
}
