// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.sound;

import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.util.SoundCategory;
import thecodex6824.thaumicaugmentation.api.TASounds;
import thecodex6824.thaumicaugmentation.api.world.TADimensions;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.util.ITickable;

public class EmptinessSoundTicker implements ITickable
{
    private static ISound LOOP;
    private static ISound AMBIENCE;
    private static int MIN_TICKS;
    private static int MAX_TICKS;
    private Minecraft mc;
    private boolean playingMusic;
    private Random rand;
    private int ticksLeftToPlaySound;
    
    public EmptinessSoundTicker(final Minecraft mcIn) {
        this.mc = mcIn;
        this.rand = new Random();
        this.ticksLeftToPlaySound = MathHelper.func_76136_a(this.rand, EmptinessSoundTicker.MIN_TICKS, EmptinessSoundTicker.MAX_TICKS);
    }
    
    private void playMusic() {
        this.mc.func_147118_V().func_147682_a(EmptinessSoundTicker.LOOP);
        this.playingMusic = true;
    }
    
    private void playSound() {
        if (!this.mc.func_147118_V().func_147692_c(EmptinessSoundTicker.AMBIENCE)) {
            this.mc.func_147118_V().func_147682_a(EmptinessSoundTicker.AMBIENCE);
        }
        this.ticksLeftToPlaySound = MathHelper.func_76136_a(this.rand, EmptinessSoundTicker.MIN_TICKS, EmptinessSoundTicker.MAX_TICKS);
    }
    
    public void func_73660_a() {
        if (this.mc.field_71441_e == null && this.playingMusic) {
            this.mc.func_147118_V().func_147683_b(EmptinessSoundTicker.LOOP);
            this.playingMusic = false;
        }
        else if (this.mc.field_71441_e != null && (!this.mc.func_71356_B() || !this.mc.func_147113_T())) {
            if (this.mc.field_71441_e.field_73011_w.getDimension() != TADimensions.EMPTINESS.func_186068_a() && this.playingMusic) {
                this.mc.func_147118_V().func_147683_b(EmptinessSoundTicker.LOOP);
                this.playingMusic = false;
            }
            else if (this.mc.field_71441_e.field_73011_w.getDimension() == TADimensions.EMPTINESS.func_186068_a()) {
                --this.ticksLeftToPlaySound;
                if (this.ticksLeftToPlaySound <= 0) {
                    this.playSound();
                }
                if (!this.playingMusic) {
                    this.playMusic();
                }
            }
        }
    }
    
    static {
        EmptinessSoundTicker.LOOP = (ISound)new PositionedSoundRecord(TASounds.EMPTINESS_MUSIC.func_187503_a(), SoundCategory.WEATHER, 1.0f, 1.0f, true, 0, ISound.AttenuationType.NONE, 0.0f, 0.0f, 0.0f);
        EmptinessSoundTicker.AMBIENCE = (ISound)new PositionedSoundRecord(TASounds.EMPTINESS_AMBIENCE.func_187503_a(), SoundCategory.AMBIENT, 1.0f, 1.0f, false, 0, ISound.AttenuationType.NONE, 0.0f, 0.0f, 0.0f);
        EmptinessSoundTicker.MIN_TICKS = 1200;
        EmptinessSoundTicker.MAX_TICKS = 3600;
    }
}
