// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.config;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001M2A!\u0001\u0002\u0001\u0017\taa\t\\;jI6\u000bg.Y4fe*\u00111\u0001B\u0001\u0007G>tg-[4\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\t\u0001A\u0002\u0005\u0002\u000e!5\taBC\u0001\u0010\u0003\u0015\u00198-\u00197b\u0013\t\tbB\u0001\u0004B]f\u0014VM\u001a\u0005\u0006'\u0001!\t\u0001F\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003U\u0001\"A\u0006\u0001\u000e\u0003\tAQ\u0001\u0007\u0001\u0005\u0002e\t\u0001B]3h\r2,\u0018\u000eZ\u000b\u00035u!\"aG\u0016\u0011\u0005qiB\u0002\u0001\u0003\u0006=]\u0011\ra\b\u0002\u0002)F\u0011\u0001e\t\t\u0003\u001b\u0005J!A\t\b\u0003\u000f9{G\u000f[5oOB\u0011A%K\u0007\u0002K)\u0011aeJ\u0001\u0007M2,\u0018\u000eZ:\u000b\u0005!B\u0011AD7j]\u0016\u001c'/\u00194uM>\u0014x-Z\u0005\u0003U\u0015\u0012QA\u00127vS\u0012DQ\u0001L\fA\u0002m\tQA\u001a7vS\u0012DQA\f\u0001\u0005\u0002=\nA\u0001\\8bIR\t\u0001\u0007\u0005\u0002\u000ec%\u0011!G\u0004\u0002\u0005+:LG\u000f")
public class FluidManager
{
    public <T extends Fluid> T regFluid(final T fluid) {
        FluidRegistry.registerFluid((Fluid)fluid);
        return fluid;
    }
    
    public void load() {
    }
}
