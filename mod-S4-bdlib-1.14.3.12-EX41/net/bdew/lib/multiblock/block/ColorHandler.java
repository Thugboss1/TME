// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.block;

import scala.Function0;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.gui.Color;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.bdew.lib.multiblock.ResourceProvider;
import scala.reflect.ScalaSignature;
import net.minecraft.client.renderer.color.IBlockColor;

@ScalaSignature(bytes = "\u0006\u0001I3A!\u0001\u0002\u0001\u001b\ta1i\u001c7pe\"\u000bg\u000e\u001a7fe*\u00111\u0001B\u0001\u0006E2|7m\u001b\u0006\u0003\u000b\u0019\t!\"\\;mi&\u0014Gn\\2l\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001A\u0004\f\u0011\u0005=!R\"\u0001\t\u000b\u0005E\u0011\u0012\u0001\u00027b]\u001eT\u0011aE\u0001\u0005U\u00064\u0018-\u0003\u0002\u0016!\t1qJ\u00196fGR\u0004\"a\u0006\u0011\u000e\u0003aQ!!\u0007\u000e\u0002\u000b\r|Gn\u001c:\u000b\u0005ma\u0012\u0001\u0003:f]\u0012,'/\u001a:\u000b\u0005uq\u0012AB2mS\u0016tGO\u0003\u0002 \u0015\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003Ca\u00111\"\u0013\"m_\u000e\\7i\u001c7pe\"A1\u0005\u0001B\u0001B\u0003%A%A\u0005sKN|WO]2fgB\u0011QEJ\u0007\u0002\t%\u0011q\u0005\u0002\u0002\u0011%\u0016\u001cx.\u001e:dKB\u0013xN^5eKJDQ!\u000b\u0001\u0005\u0002)\na\u0001P5oSRtDCA\u0016.!\ta\u0003!D\u0001\u0003\u0011\u0015\u0019\u0003\u00061\u0001%\u0011\u0015y\u0003\u0001\"\u00111\u0003=\u0019w\u000e\\8s\u001bVdG/\u001b9mS\u0016\u0014H#B\u00198\u007f\u0019\u0003\u0006C\u0001\u001a6\u001b\u0005\u0019$\"\u0001\u001b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Y\u001a$aA%oi\")\u0001H\fa\u0001s\u0005)1\u000f^1uKB\u0011!(P\u0007\u0002w)\u0011\u0001\b\u0010\u0006\u0003\u0007yI!AP\u001e\u0003\u0017%\u0013En\\2l'R\fG/\u001a\u0005\u0006\u0001:\u0002\r!Q\u0001\u0006o>\u0014H\u000e\u001a\t\u0003\u0005\u0012k\u0011a\u0011\u0006\u0003\u0001zI!!R\"\u0003\u0019%\u0013En\\2l\u0003\u000e\u001cWm]:\t\u000b\u001ds\u0003\u0019\u0001%\u0002\u0007A|7\u000f\u0005\u0002J\u001d6\t!J\u0003\u0002L\u0019\u0006!Q.\u0019;i\u0015\tie$\u0001\u0003vi&d\u0017BA(K\u0005!\u0011En\\2l!>\u001c\b\"B)/\u0001\u0004\t\u0014!\u0003;j]RLe\u000eZ3y\u0001")
public class ColorHandler implements IBlockColor
{
    private final ResourceProvider resources;
    
    public int func_186720_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int tintIndex) {
        return ((Color)this.resources.outputColors().getOrElse((Object)BoxesRunTime.boxToInteger(tintIndex), (Function0)new ColorHandler$$anonfun$colorMultiplier.ColorHandler$$anonfun$colorMultiplier$1(this))).asRGB();
    }
    
    public ColorHandler(final ResourceProvider resources) {
        this.resources = resources;
    }
}
