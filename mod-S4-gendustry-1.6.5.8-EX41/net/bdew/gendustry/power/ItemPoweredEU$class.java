// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.minecraftforge.fml.common.Optional;
import ic2.api.item.IElectricItemManager;
import net.bdew.gendustry.compat.PowerProxy$;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.bdew.gendustry.config.Tuning$;

public abstract class ItemPoweredEU$class
{
    public static float net$bdew$gendustry$power$ItemPoweredEU$$ratio(final ItemPoweredEU $this) {
        return Tuning$.MODULE$.getSection("Power").getFloat("EU_MJ_Ratio");
    }
    
    public static ItemPoweredEUManager net$bdew$gendustry$power$ItemPoweredEU$$manager(final ItemPoweredEU $this) {
        return new ItemPoweredEUManager($this);
    }
    
    public static void useCharge(final ItemPoweredEU $this, final ItemStack stack, final int uses, final EntityLivingBase player) {
        if (PowerProxy$.MODULE$.haveIC2()) {
            $this.net$bdew$gendustry$power$ItemPoweredEU$$manager().chargeFromArmor(stack, player);
        }
        $this.net$bdew$gendustry$power$ItemPoweredEU$$super$useCharge(stack, uses, player);
    }
    
    @Optional.Method(modid = "ic2")
    public static IElectricItemManager getManager(final ItemPoweredEU $this, final ItemStack itemStack) {
        return (IElectricItemManager)$this.net$bdew$gendustry$power$ItemPoweredEU$$manager();
    }
    
    public static void $init$(final ItemPoweredEU $this) {
    }
}
