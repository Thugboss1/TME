// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.nbt.NBTTagCompound;
import java.util.Random;

public interface IBloodPotionPropertyRandomizer
{
    NBTTagCompound getRandomProperties(final Random p0);
    
    public static class SimpleRandomizer implements IBloodPotionPropertyRandomizer
    {
        private final int minDuration;
        private final int maxDuration;
        private final int amplifier;
        
        public SimpleRandomizer(final int minDuration, final int maxDuration, final int amplifier) {
            this.minDuration = minDuration;
            this.maxDuration = maxDuration;
            this.amplifier = amplifier;
        }
        
        @Override
        public NBTTagCompound getRandomProperties(final Random rnd) {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74768_a("duration", this.minDuration + rnd.nextInt(this.maxDuration - this.minDuration) + 1);
            nbt.func_74768_a("amplifier", this.amplifier);
            return nbt;
        }
    }
}
