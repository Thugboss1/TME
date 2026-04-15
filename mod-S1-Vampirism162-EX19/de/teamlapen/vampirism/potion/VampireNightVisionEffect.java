// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

public class VampireNightVisionEffect extends PotionEffect
{
    public VampireNightVisionEffect() {
        super(MobEffects.field_76439_r, 10000, 0, false, false);
        this.setCurativeItems((List)new ArrayList());
    }
    
    public void func_76452_a(final PotionEffect other) {
    }
    
    public boolean equals(final Object p_equals_1_) {
        return p_equals_1_ == this;
    }
    
    public String func_76453_d() {
        return "effect.vampirism.nightVision";
    }
    
    public boolean func_100011_g() {
        return true;
    }
    
    public boolean func_76455_a(final EntityLivingBase entityIn) {
        return true;
    }
    
    public void func_76457_b(final EntityLivingBase entityIn) {
    }
    
    public NBTTagCompound func_82719_a(final NBTTagCompound nbt) {
        return nbt;
    }
}
