// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion.blood;

import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityLivingBase;
import java.util.Random;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.items.IBloodPotionPropertyRandomizer;
import net.minecraft.potion.Potion;
import de.teamlapen.vampirism.api.items.IBloodPotionEffect;

class BloodPotionEffect implements IBloodPotionEffect
{
    private final String id;
    private final Potion potion;
    private final boolean isBad;
    private final IBloodPotionPropertyRandomizer propertyRandomizer;
    
    BloodPotionEffect(final String id, final Potion potion, final boolean isBad, final int weight, final IBloodPotionPropertyRandomizer propertyRandomizer) {
        this.id = id;
        this.potion = potion;
        this.isBad = isBad;
        this.propertyRandomizer = propertyRandomizer;
    }
    
    @Override
    public boolean canCoexist(@Nonnull final IBloodPotionEffect other) {
        return this.isBad() != other.isBad() || !(other instanceof BloodPotionEffect) || !this.potion.equals(((BloodPotionEffect)other).potion);
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public String getLocName(final NBTTagCompound properties) {
        return UtilLib.translate(this.potion.func_76393_a());
    }
    
    @Override
    public NBTTagCompound getRandomProperties(final Random rng) {
        return this.propertyRandomizer.getRandomProperties(rng);
    }
    
    @Override
    public boolean isBad() {
        return this.isBad;
    }
    
    @Override
    public void onActivated(final EntityLivingBase hunter, final NBTTagCompound nbt, final float durationMult) {
        hunter.func_70690_d(new PotionEffect(this.potion, (int)(nbt.func_74762_e("duration") * durationMult), nbt.func_74762_e("amplifier")));
    }
    
    @Override
    public String toString() {
        return "BloodPotionEffect{potion=" + this.potion + ", isBad=" + this.isBad + '}';
    }
}
