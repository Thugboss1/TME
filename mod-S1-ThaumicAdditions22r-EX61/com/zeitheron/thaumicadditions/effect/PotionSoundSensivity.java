// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.effect;

import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.zeitheron.thaumicadditions.api.AttributesTAR;
import net.minecraft.entity.ai.attributes.AbstractAttributeMap;
import net.minecraft.entity.EntityLivingBase;
import java.util.UUID;

public class PotionSoundSensivity extends PotionBaseTAR
{
    public static final UUID SENS;
    
    public PotionSoundSensivity() {
        super(false, 16755200, "sonus", 0, 0);
    }
    
    public void func_111185_a(final EntityLivingBase entityLivingBaseIn, final AbstractAttributeMap attributeMapIn, final int amplifier) {
        final IAttributeInstance attr = attributeMapIn.func_111151_a(AttributesTAR.SOUND_SENSIVITY);
        float amt = 1.0f;
        if (amplifier > 20) {
            amt = 0.01f;
        }
        else {
            amt += amplifier / 8.0f;
        }
        attr.func_188479_b(PotionSoundSensivity.SENS);
        attr.func_111121_a(new AttributeModifier(PotionSoundSensivity.SENS, "Sonus Potion", (double)(amt - 1.0f), 2));
    }
    
    public void func_111187_a(final EntityLivingBase entityLivingBaseIn, final AbstractAttributeMap attributeMapIn, final int amplifier) {
        final IAttributeInstance attr = attributeMapIn.func_111151_a(AttributesTAR.SOUND_SENSIVITY);
        attr.func_188479_b(PotionSoundSensivity.SENS);
    }
    
    static {
        SENS = UUID.fromString("506ae2cb-95d7-4347-9625-5ea935930e3e");
    }
}
