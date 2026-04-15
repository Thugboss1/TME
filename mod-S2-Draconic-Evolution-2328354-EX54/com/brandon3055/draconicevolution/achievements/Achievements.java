// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.achievements;

import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.advancements.Advancement;
import java.util.HashMap;

public class Achievements
{
    private static HashMap<String, Advancement> achievementsList;
    private static HashMap<String, AchievementCondition> achievementItems;
    
    public static void addAchievement(final String name, final Advancement achievement, final ItemStack stack, final String triggerCondition) {
    }
    
    public static void addAchievement(final String name, final Advancement achievement, final String triggerCondition) {
    }
    
    public static void addAchievement(final String name, final Advancement achievement) {
    }
    
    public static Advancement getAchievement(final String name) {
        return Achievements.achievementsList.get(name);
    }
    
    public static void triggerAchievement(final EntityPlayer player, final String name) {
    }
    
    public static void registerAchievementPane() {
    }
    
    @SubscribeEvent
    public void entityPickupEvent(final EntityItemPickupEvent event) {
    }
    
    @SubscribeEvent
    public void craftEvent(final PlayerEvent.ItemCraftedEvent event) {
        final ItemStack stack = event.crafting.func_77946_l();
        stack.func_190920_e(1);
        if (Achievements.achievementItems.containsKey(stack.func_77977_a()) && Achievements.achievementItems.get(stack.func_77977_a()).isCorrectCondition("craft")) {
            triggerAchievement(event.player, Achievements.achievementItems.get(stack.func_77977_a()).getName());
        }
    }
    
    @SubscribeEvent
    public void smeltEvent(final PlayerEvent.ItemSmeltedEvent event) {
        final ItemStack stack = event.smelting.func_77946_l();
        stack.func_190920_e(1);
        if (Achievements.achievementItems.containsKey(stack.func_77977_a()) && Achievements.achievementItems.get(stack.func_77977_a()).isCorrectCondition("smelt")) {
            triggerAchievement(event.player, Achievements.achievementItems.get(stack.func_77977_a()).getName());
        }
    }
    
    static {
        Achievements.achievementsList = new HashMap<String, Advancement>();
        Achievements.achievementItems = new HashMap<String, AchievementCondition>();
    }
    
    private static class AchievementCondition
    {
        private final String name;
        public final String condition;
        
        public AchievementCondition(final String name, final String condition) {
            this.name = name;
            this.condition = condition;
        }
        
        public boolean isCorrectCondition(final String s) {
            return s.contains(this.condition);
        }
        
        public String getName() {
            return this.name;
        }
    }
}
