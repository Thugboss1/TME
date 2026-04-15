// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.sound;

import net.minecraft.client.audio.ISound;
import java.lang.ref.WeakReference;
import thecodex6824.thaumicaugmentation.common.util.ISoundHandle;

public class SoundHandleSpecialSound implements ISoundHandle
{
    protected WeakReference<MovingSoundRecord> sound;
    protected boolean fadeIn;
    
    public SoundHandleSpecialSound(final MovingSoundRecord audio) {
        this.sound = new WeakReference<MovingSoundRecord>(audio);
    }
    
    public void setAttenuationType(final ISound.AttenuationType newType) {
        final MovingSoundRecord s = this.sound.get();
        if (s != null) {
            s.setAttenuationType(newType);
        }
    }
    
    public void setFadeIn(final int fadeInTicks) {
        final MovingSoundRecord s = this.sound.get();
        if (s != null) {
            s.setFadeIn(fadeInTicks);
        }
    }
    
    @Override
    public void stop() {
        final MovingSoundRecord s = this.sound.get();
        if (s != null) {
            s.stop();
        }
    }
}
