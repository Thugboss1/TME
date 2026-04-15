// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier.modifiers;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.modifier.EnumModifierType;
import arcaratus.bloodarsenal.registry.Constants;
import arcaratus.bloodarsenal.modifier.Modifier;

public class ModifierBloodlust extends Modifier
{
    private double multiplier;
    
    public ModifierBloodlust() {
        super("bloodlust", Constants.Modifiers.BLOODLUST_COUNTER.length, EnumModifierType.HEAD);
        this.multiplier = 0.0;
    }
    
    @Override
    public void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot, final int level) {
        if (world.func_72820_D() % 20L == 0L && this.multiplier > 0.0 && ModifierBloodlust.random.nextInt(4) < 2) {
            this.multiplier = Math.max(this.multiplier - (0.1 + ModifierBloodlust.random.nextInt(5) / 100.0), 0.0);
        }
    }
    
    @Override
    public void hitEntity(final ItemStack itemStack, final EntityLivingBase target, final EntityLivingBase attacker, final int level) {
        this.multiplier = this.getMultiplier(this.multiplier + ModifierBloodlust.random.nextDouble() * (level + 1) / 3.0, level);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        tag.func_74780_a("multiplier", this.multiplier);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        this.multiplier = tag.func_74769_h("multiplier");
    }
    
    @Override
    public Multimap<String, AttributeModifier> getAttributeModifiers(final int level) {
        final Multimap<String, AttributeModifier> multimap = super.getAttributeModifiers(level);
        multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(Constants.Misc.ATTACK_DAMAGE_MODIFIER, "Weapon modifier", Math.floor(this.multiplier / 4.0 + 1.0) * (6.0 + 0.5 * (level + 1)) * Math.pow(1.1375, this.multiplier), 0));
        return multimap;
    }
    
    private double getMultiplier(final double multiplier, final int level) {
        double max = 0.0;
        switch (level + 1) {
            case 1: {
                max = 4.0;
                break;
            }
            case 2: {
                max = 7.0;
                break;
            }
            case 3: {
                max = 10.0;
                break;
            }
            case 4: {
                max = 12.0;
                break;
            }
            case 5: {
                max = 14.0;
                break;
            }
            case 6: {
                max = 15.0;
                break;
            }
        }
        return Math.min(multiplier, max);
    }
}
