// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.reference;

import net.minecraft.util.ResourceLocation;
import jeresources.jei.BackgroundDrawable;

public final class Resources
{
    public static final class Gui
    {
        public static final class Jei
        {
            public static final BackgroundDrawable MOB;
            public static final BackgroundDrawable WORLD_GEN;
            public static final BackgroundDrawable DUNGEON;
            public static final BackgroundDrawable PLANT;
            public static final BackgroundDrawable ENCHANTMENT;
            public static final BackgroundDrawable VILLAGER;
            public static final ResourceLocation TABS;
            
            static {
                MOB = new BackgroundDrawable("textures/gui/mob.png", 163, 120);
                WORLD_GEN = new BackgroundDrawable("textures/gui/world_gen.png", 156, 80);
                DUNGEON = new BackgroundDrawable("textures/gui/dungeon.png", 163, 120);
                PLANT = new BackgroundDrawable("textures/gui/plant.png", 165, 120);
                ENCHANTMENT = new BackgroundDrawable("textures/gui/enchantment.png", 163, 120);
                VILLAGER = new BackgroundDrawable("textures/gui/villager.png", 163, 120);
                TABS = new ResourceLocation("jeresources", "textures/gui/tabs.png");
            }
        }
    }
    
    public static final class Vanilla
    {
        public static final ResourceLocation FONT;
        public static final ResourceLocation CHEST;
        
        static {
            FONT = new ResourceLocation("textures/font/ascii.png");
            CHEST = new ResourceLocation("textures/entity/chest/normal.png");
        }
    }
}
