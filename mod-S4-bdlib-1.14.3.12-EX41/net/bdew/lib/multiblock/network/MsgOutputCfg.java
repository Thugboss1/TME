// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.network;

import scala.reflect.ScalaSignature;
import net.bdew.lib.network.BaseMessage;

@ScalaSignature(bytes = "\u0006\u0001\u00112Q!\u0001\u0002\u0002\u00025\u0011A\"T:h\u001fV$\b/\u001e;DM\u001eT!a\u0001\u0003\u0002\u000f9,Go^8sW*\u0011QAB\u0001\u000b[VdG/\u001b2m_\u000e\\'BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0002\u0001\u001dA\u0019q\"E\n\u000e\u0003AQ!a\u0001\u0004\n\u0005I\u0001\"a\u0003\"bg\u0016lUm]:bO\u0016t!\u0001F\u000b\u000e\u0003\tI!A\u0006\u0002\u0002\u00159+G\u000fS1oI2,'\u000fC\u0003\u0019\u0001\u0011\u0005\u0011$\u0001\u0004=S:LGO\u0010\u000b\u00025A\u0011A\u0003\u0001\u0005\b9\u0001\u0011\rQ\"\u0001\u001e\u0003\u0019yW\u000f\u001e9viV\ta\u0004\u0005\u0002 E5\t\u0001EC\u0001\"\u0003\u0015\u00198-\u00197b\u0013\t\u0019\u0003EA\u0002J]R\u0004")
public abstract class MsgOutputCfg extends BaseMessage<NetHandler$>
{
    public abstract int output();
}
