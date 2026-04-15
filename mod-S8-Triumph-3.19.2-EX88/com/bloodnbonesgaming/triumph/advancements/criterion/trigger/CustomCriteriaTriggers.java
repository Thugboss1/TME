// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.CriteriaTriggers;

public class CustomCriteriaTriggers
{
    public static final CraftTrigger CRAFT_ITEM;
    public static final BreakBlockTrigger BREAK_BLOCK;
    public static final HarvestBlockTrigger HARVEST_BLOCK;
    public static final DestroyBlockTrigger DESTROY_BLOCK;
    public static final CompletedAdvancementTrigger COMPLETED_ADVANCEMENT;
    public static final LeftClickBlockTrigger LEFT_CLICK_BLOCK;
    public static final RightClickBlockTrigger RIGHT_CLICK_BLOCK;
    public static final GameStageTrigger GAME_STAGE;
    public static final RightClickItemTrigger RIGHT_CLICK_ITEM;
    public static final PlayerDeathTrigger PLAYER_DEATH;
    public static final TickTriggerExtended TICK;
    public static final ChangedDimensionTrigger DIMENSION_CHANGE;
    
    public static void init() {
    }
    
    static {
        CRAFT_ITEM = (CraftTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new CraftTrigger());
        BREAK_BLOCK = (BreakBlockTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new BreakBlockTrigger());
        HARVEST_BLOCK = (HarvestBlockTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new HarvestBlockTrigger());
        DESTROY_BLOCK = (DestroyBlockTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new DestroyBlockTrigger());
        COMPLETED_ADVANCEMENT = (CompletedAdvancementTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new CompletedAdvancementTrigger());
        LEFT_CLICK_BLOCK = (LeftClickBlockTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new LeftClickBlockTrigger());
        RIGHT_CLICK_BLOCK = (RightClickBlockTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new RightClickBlockTrigger());
        GAME_STAGE = (GameStageTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new GameStageTrigger());
        RIGHT_CLICK_ITEM = (RightClickItemTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new RightClickItemTrigger());
        PLAYER_DEATH = (PlayerDeathTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new PlayerDeathTrigger());
        TICK = (TickTriggerExtended)CriteriaTriggers.func_192118_a((ICriterionTrigger)new TickTriggerExtended());
        DIMENSION_CHANGE = (ChangedDimensionTrigger)CriteriaTriggers.func_192118_a((ICriterionTrigger)new ChangedDimensionTrigger());
    }
}
