// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.dispenser;

import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.block.BlockDispenser;

public class DispenserBehaviors
{
    public static void init() {
        BlockDispenser.field_149943_a.func_82595_a((Object)ModItems.hammerelementium, (Object)new BehaviourHammer());
        BlockDispenser.field_149943_a.func_82595_a((Object)ModItems.hammermanasteel, (Object)new BehaviourHammer());
        BlockDispenser.field_149943_a.func_82595_a((Object)ModItems.hammerterrasteel, (Object)new BehaviourHammer());
        BlockDispenser.field_149943_a.func_82595_a((Object)ModItems.hammerultimate, (Object)new BehaviourHammer());
    }
}
