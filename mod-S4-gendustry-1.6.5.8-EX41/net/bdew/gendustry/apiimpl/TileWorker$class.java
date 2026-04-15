// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.apiimpl;

import scala.runtime.BoxesRunTime;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.power.TileBaseProcessor;
import net.bdew.lib.data.base.DataSlotVal$;

public abstract class TileWorker$class
{
    public static float getProgress(final TileWorker $this) {
        return BoxesRunTime.unboxToFloat(DataSlotVal$.MODULE$.slot2val((DataSlotVal)((TileBaseProcessor)$this).progress()));
    }
    
    public static void $init$(final TileWorker $this) {
    }
}
