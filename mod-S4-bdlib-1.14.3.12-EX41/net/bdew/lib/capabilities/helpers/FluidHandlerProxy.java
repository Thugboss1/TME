// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.helpers;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import scala.reflect.ScalaSignature;
import net.minecraftforge.fluids.capability.IFluidHandler;

@ScalaSignature(bytes = "\u0006\u0001E3q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\tGYVLG\rS1oI2,'\u000f\u0015:pqfT!a\u0001\u0003\u0002\u000f!,G\u000e]3sg*\u0011QAB\u0001\rG\u0006\u0004\u0018MY5mSRLWm\u001d\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001qa\u0003\u0005\u0002\u0010)5\t\u0001C\u0003\u0002\u0012%\u0005!A.\u00198h\u0015\u0005\u0019\u0012\u0001\u00026bm\u0006L!!\u0006\t\u0003\r=\u0013'.Z2u!\t9b$D\u0001\u0019\u0015\tI\"$\u0001\u0006dCB\f'-\u001b7jifT!a\u0007\u000f\u0002\r\u0019dW/\u001b3t\u0015\ti\"\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\u0005}A\"!D%GYVLG\rS1oI2,'\u000fC\u0003\"\u0001\u0011\u0005!%\u0001\u0004%S:LG\u000f\n\u000b\u0002GA\u0011AeJ\u0007\u0002K)\ta%A\u0003tG\u0006d\u0017-\u0003\u0002)K\t!QK\\5u\u0011\u0015Q\u0003A\"\u0001,\u0003\u0011\u0011\u0017m]3\u0016\u0003YAQ!\f\u0001\u0005B9\n\u0011cZ3u)\u0006t7\u000e\u0015:pa\u0016\u0014H/[3t)\u0005y\u0003c\u0001\u00131e%\u0011\u0011'\n\u0002\u0006\u0003J\u0014\u0018-\u001f\t\u0003/MJ!\u0001\u000e\r\u0003)%3E.^5e)\u0006t7\u000e\u0015:pa\u0016\u0014H/[3t\u0011\u00151\u0004\u0001\"\u00118\u0003\u0015!'/Y5o)\rADH\u0010\t\u0003sij\u0011AG\u0005\u0003wi\u0011!B\u00127vS\u0012\u001cF/Y2l\u0011\u0015iT\u00071\u00019\u0003!\u0011Xm]8ve\u000e,\u0007\"B 6\u0001\u0004\u0001\u0015a\u00023p\tJ\f\u0017N\u001c\t\u0003I\u0005K!AQ\u0013\u0003\u000f\t{w\u000e\\3b]\")a\u0007\u0001C!\tR\u0019\u0001(\u0012&\t\u000b\u0019\u001b\u0005\u0019A$\u0002\u00115\f\u0007\u0010\u0012:bS:\u0004\"\u0001\n%\n\u0005%+#aA%oi\")qh\u0011a\u0001\u0001\")A\n\u0001C!\u001b\u0006!a-\u001b7m)\r9ej\u0014\u0005\u0006{-\u0003\r\u0001\u000f\u0005\u0006!.\u0003\r\u0001Q\u0001\u0007I>4\u0015\u000e\u001c7")
public interface FluidHandlerProxy extends IFluidHandler
{
    IFluidHandler base();
    
    IFluidTankProperties[] getTankProperties();
    
    FluidStack drain(final FluidStack p0, final boolean p1);
    
    FluidStack drain(final int p0, final boolean p1);
    
    int fill(final FluidStack p0, final boolean p1);
}
