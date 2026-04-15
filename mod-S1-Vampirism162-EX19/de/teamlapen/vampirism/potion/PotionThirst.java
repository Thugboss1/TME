// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion;

import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.VReference;

public class PotionThirst extends VampirismPotion
{
    public PotionThirst(final String name, final boolean badEffect, final int potionColor) {
        super(name, badEffect, potionColor);
        this.setIconIndex(0, 0);
        this.func_111184_a(VReference.bloodExhaustion, "f6d9889e-dfdc-11e5-b86d-9a79f06e9478", 0.5, 1);
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return true;
    }
    
    public void func_76394_a(final EntityLivingBase entity, final int amplifier) {
        if (entity instanceof EntityPlayer) {
            VampirePlayer.get((EntityPlayer)entity).addExhaustion(0.005f * (amplifier + 1));
        }
    }
}
