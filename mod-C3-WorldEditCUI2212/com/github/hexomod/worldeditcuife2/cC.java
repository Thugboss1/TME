// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;

public class cC
{
    private static final Minecraft a;
    
    public static void a() {
        cC.a.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
    
    public static void b() {
        cC.a.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187665_Y, 1.0f));
    }
    
    static {
        a = Minecraft.func_71410_x();
    }
}
