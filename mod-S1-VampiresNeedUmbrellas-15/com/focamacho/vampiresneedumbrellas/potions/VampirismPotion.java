// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.potions;

import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;

public class VampirismPotion extends Potion
{
    public VampirismPotion(final String name, final boolean badEffect, final int potionColor) {
        super(badEffect, potionColor);
        this.setRegistryName("vampirism", name);
        this.func_76390_b("effect.vampirism." + name);
    }
    
    public boolean shouldRender(final PotionEffect effect) {
        return false;
    }
    
    public boolean shouldRenderHUD(final PotionEffect effect) {
        return false;
    }
    
    public boolean shouldRenderInvText(final PotionEffect effect) {
        return false;
    }
    
    public boolean func_76400_d() {
        return false;
    }
}
