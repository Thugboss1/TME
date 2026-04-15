// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core;

import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.potion.Potion;

public class IC2Potion extends Potion
{
    public static IC2Potion radiation;
    private final List<ItemStack> curativeItems;
    
    public static void init() {
        IC2Potion.radiation.func_76390_b("ic2.potion.radiation");
        IC2Potion.radiation.func_76399_b(6, 0);
        IC2Potion.radiation.func_76404_a(0.25);
    }
    
    public IC2Potion(final String name, final boolean badEffect, final int liquidColor, final ItemStack... curativeItems) {
        super(badEffect, liquidColor);
        this.curativeItems = Arrays.asList(curativeItems);
        ForgeRegistries.POTIONS.register(this.setRegistryName(name));
    }
    
    public void func_76394_a(final EntityLivingBase entity, final int amplifier) {
        if (this == IC2Potion.radiation) {
            entity.func_70097_a((DamageSource)IC2DamageSource.radiation, amplifier / 100 + 0.5f);
        }
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        if (this == IC2Potion.radiation) {
            final int rate = 25 >> amplifier;
            return rate <= 0 || duration % rate == 0;
        }
        return false;
    }
    
    public void applyTo(final EntityLivingBase entity, final int duration, final int amplifier) {
        final PotionEffect effect = new PotionEffect((Potion)IC2Potion.radiation, duration, amplifier);
        effect.setCurativeItems((List)this.curativeItems);
        entity.func_70690_d(effect);
    }
}
