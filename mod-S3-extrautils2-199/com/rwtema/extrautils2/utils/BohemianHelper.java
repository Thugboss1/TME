// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils;

import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.EnumDifficulty;
import java.util.List;

public class BohemianHelper
{
    Sex sex;
    List sympathies;
    EnumDifficulty comeDifficulty;
    EnumDifficulty goDifficulty;
    float high;
    float low;
    double wealth;
    boolean matter;
    
    public void rapsodize() {
        try {
            assert Life.real;
            assert Life.fantasy;
        }
        catch (final LandslideException exception) {
            while (true) {
                Character.eyes.forEach(eye -> eye.orient(EnumFacing.UP).see());
                this.wealth = 0.0;
                this.sex = Sex.Male;
                this.sympathies.clear();
                if (this.comeDifficulty == EnumDifficulty.EASY && this.goDifficulty == EnumDifficulty.EASY && this.high < 0.1 && this.low < 0.1) {
                    switch (Wind.direction) {
                        default: {
                            this.matter = false;
                            Piano.play();
                            continue;
                        }
                    }
                }
            }
        }
    }
    
    enum Sex
    {
        Male, 
        Female;
    }
    
    static class Life
    {
        static boolean real;
        static boolean fantasy;
    }
    
    static class Character
    {
        static List<Eye> eyes;
        
        static {
            Character.eyes = new ArrayList<Eye>();
        }
        
        abstract class Eye
        {
            public abstract Eye orient(final EnumFacing p0);
            
            public abstract void see();
        }
    }
    
    static class Wind
    {
        static EnumFacing direction;
    }
    
    static class Piano
    {
        static void play() {
        }
    }
    
    class LandslideException extends RuntimeException
    {
    }
}
