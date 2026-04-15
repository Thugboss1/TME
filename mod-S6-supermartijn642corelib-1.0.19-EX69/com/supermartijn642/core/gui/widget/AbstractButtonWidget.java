// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui.widget;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;

public abstract class AbstractButtonWidget extends Widget
{
    private final Runnable pressable;
    
    public AbstractButtonWidget(final int x, final int y, final int width, final int height, final Runnable onPress) {
        super(x, y, width, height);
        this.pressable = onPress;
    }
    
    public void onPress() {
        playClickSound();
        if (this.pressable != null) {
            this.pressable.run();
        }
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int button) {
        if (this.active && mouseX >= this.x && mouseX < this.x + this.width && mouseY >= this.y && mouseY < this.y + this.height) {
            this.onPress();
        }
    }
    
    public static void playClickSound() {
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
}
