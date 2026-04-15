// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import net.bdew.lib.multiblock.network.MsgOutputCfg;
import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\t3Q!\u0001\u0002\u0002\u00025\u0011AbT;uaV$8i\u001c8gS\u001eT!a\u0001\u0003\u0002\t\u0011\fG/\u0019\u0006\u0003\u000b\u0019\t!\"\\;mi&\u0014Gn\\2l\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001A\u0004\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\t\u000bU\u0001A\u0011\u0001\f\u0002\rqJg.\u001b;?)\u00059\u0002C\u0001\r\u0001\u001b\u0005\u0011\u0001\"\u0002\u000e\u0001\r\u0003Y\u0012AA5e+\u0005a\u0002CA\u000f!\u001d\tya$\u0003\u0002 !\u00051\u0001K]3eK\u001aL!!\t\u0012\u0003\rM#(/\u001b8h\u0015\ty\u0002\u0003C\u0003%\u0001\u0019\u0005Q%\u0001\u0003sK\u0006$GC\u0001\u0014*!\tyq%\u0003\u0002)!\t!QK\\5u\u0011\u0015Q3\u00051\u0001,\u0003\u0005!\bC\u0001\u00172\u001b\u0005i#B\u0001\u00180\u0003\rq'\r\u001e\u0006\u0003a)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005Ij#A\u0004(C)R\u000bwmQ8na>,h\u000e\u001a\u0005\u0006i\u00011\t!N\u0001\u0006oJLG/\u001a\u000b\u0003MYBQAK\u001aA\u0002-BQ\u0001\u000f\u0001\u0007\u0002e\n!\u0003[1oI2,7i\u001c8gS\u001e\u0004\u0016mY6fiR\u0011aE\u000f\u0005\u0006w]\u0002\r\u0001P\u0001\u0002[B\u0011Q\bQ\u0007\u0002})\u0011q\bB\u0001\b]\u0016$xo\u001c:l\u0013\t\teH\u0001\u0007Ng\u001e|U\u000f\u001e9vi\u000e3w\r")
public abstract class OutputConfig
{
    public abstract String id();
    
    public abstract void read(final NBTTagCompound p0);
    
    public abstract void write(final NBTTagCompound p0);
    
    public abstract void handleConfigPacket(final MsgOutputCfg p0);
}
