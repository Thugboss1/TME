// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.item.ItemFood;

public class VampirismItemBloodFood extends ItemFood
{
    protected final int bloodAmount;
    protected final float saturation;
    private final String regName;
    
    public VampirismItemBloodFood(final String regName, final int amount, final float saturation) {
        super(0, false);
        this.regName = regName;
        this.bloodAmount = amount;
        this.saturation = saturation;
        this.func_77637_a(VampirismMod.creativeTab);
        this.setRegistryName("vampirism", regName);
        this.func_77655_b("vampirism." + regName);
    }
    
    public String getLocalizedName() {
        return UtilLib.translate(this.func_77658_a() + ".name");
    }
    
    public String getRegisteredName() {
        return this.regName;
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        stack.func_190918_g(1);
        if (entityLiving instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            VampirePlayer.get(player).drinkBlood(this.bloodAmount, this.saturation);
            worldIn.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187739_dZ, SoundCategory.PLAYERS, 0.5f, worldIn.field_73012_v.nextFloat() * 0.1f + 0.9f);
            this.func_77849_c(stack, worldIn, player);
        }
        return stack;
    }
}
