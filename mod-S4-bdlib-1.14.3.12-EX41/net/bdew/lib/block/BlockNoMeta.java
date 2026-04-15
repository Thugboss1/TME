// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.minecraft.block.state.IBlockState;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u000192q!\u0001\u0002\u0011\u0002\u0007\u00051BA\u0006CY>\u001c7NT8NKR\f'BA\u0002\u0005\u0003\u0015\u0011Gn\\2l\u0015\t)a!A\u0002mS\nT!a\u0002\u0005\u0002\t\t$Wm\u001e\u0006\u0002\u0013\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001\u0001\u0004\t\u0003\u001b9i\u0011AA\u0005\u0003\u001f\t\u0011\u0011BQ1tK\ncwnY6\t\u000bE\u0001A\u0011\u0001\n\u0002\r\u0011Jg.\u001b;%)\u0005\u0019\u0002C\u0001\u000b\u0018\u001b\u0005)\"\"\u0001\f\u0002\u000bM\u001c\u0017\r\\1\n\u0005a)\"\u0001B+oSRDQA\u0007\u0001\u0005Bm\t\u0001cZ3u\u001b\u0016$\u0018M\u0012:p[N#\u0018\r^3\u0015\u0005qy\u0002C\u0001\u000b\u001e\u0013\tqRCA\u0002J]RDQ\u0001I\rA\u0002\u0005\nQa\u001d;bi\u0016\u0004\"AI\u0014\u000e\u0003\rR!\u0001\t\u0013\u000b\u0005\r)#B\u0001\u0014\t\u0003%i\u0017N\\3de\u00064G/\u0003\u0002)G\tY\u0011J\u00117pG.\u001cF/\u0019;f\u0011\u0015Q\u0003\u0001\"\u0011,\u0003A9W\r^*uCR,gI]8n\u001b\u0016$\u0018\r\u0006\u0002\"Y!)Q&\u000ba\u00019\u0005!Q.\u001a;b\u0001")
public interface BlockNoMeta
{
    int getMetaFromState(final IBlockState p0);
    
    IBlockState getStateFromMeta(final int p0);
}
