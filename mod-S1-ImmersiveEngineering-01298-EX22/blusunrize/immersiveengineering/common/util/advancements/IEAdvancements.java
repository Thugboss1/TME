// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.advancements;

import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.CriteriaTriggers;

public class IEAdvancements
{
    public static MultiblockTrigger TRIGGER_MULTIBLOCK;
    
    public static void preInit() {
        IEAdvancements.TRIGGER_MULTIBLOCK = (MultiblockTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)IEAdvancements.TRIGGER_MULTIBLOCK);
    }
    
    static {
        IEAdvancements.TRIGGER_MULTIBLOCK = new MultiblockTrigger();
    }
}
