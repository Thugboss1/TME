// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.Misc$;
import scala.Predef$;
import scala.runtime.RichFloat$;
import net.bdew.gendustry.compat.PowerProxy$;
import net.minecraft.item.ItemStack;
import net.bdew.gendustry.config.Tuning$;

public abstract class ItemPoweredRF$class
{
    public static float net$bdew$gendustry$power$ItemPoweredRF$$ratio(final ItemPoweredRF $this) {
        return Tuning$.MODULE$.getSection("Power").getFloat("RF_MJ_Ratio");
    }
    
    public static int receiveEnergy(final ItemPoweredRF $this, final ItemStack container, final int maxReceive, final boolean simulate) {
        if (PowerProxy$.MODULE$.RFEnabled()) {
            final int charge = $this.getCharge(container);
            final int canCharge = (int)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(Misc$.MODULE$.clamp((Object)BoxesRunTime.boxToFloat($this.maxCharge() - (float)charge), (Object)BoxesRunTime.boxToFloat(0.0f), (Object)BoxesRunTime.boxToFloat(maxReceive / $this.net$bdew$gendustry$power$ItemPoweredRF$$ratio()), (Ordering)Ordering.Ordering$Float$.MODULE$))));
            if (!simulate) {
                $this.setCharge(container, charge + canCharge);
            }
            return RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(canCharge * $this.net$bdew$gendustry$power$ItemPoweredRF$$ratio()));
        }
        return 0;
    }
    
    public static int extractEnergy(final ItemPoweredRF $this, final ItemStack container, final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public static int getEnergyStored(final ItemPoweredRF $this, final ItemStack container) {
        return RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper($this.getCharge(container) * $this.net$bdew$gendustry$power$ItemPoweredRF$$ratio()));
    }
    
    public static int getMaxEnergyStored(final ItemPoweredRF $this, final ItemStack container) {
        return RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper($this.maxCharge() * $this.net$bdew$gendustry$power$ItemPoweredRF$$ratio()));
    }
    
    public static void $init$(final ItemPoweredRF $this) {
    }
}
