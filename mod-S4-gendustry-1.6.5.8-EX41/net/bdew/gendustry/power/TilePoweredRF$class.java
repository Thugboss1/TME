// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import scala.Predef$;
import scala.runtime.RichFloat$;
import net.bdew.gendustry.compat.PowerProxy$;
import net.minecraft.util.EnumFacing;
import net.bdew.gendustry.config.Tuning$;

public abstract class TilePoweredRF$class
{
    public static float net$bdew$gendustry$power$TilePoweredRF$$ratio(final TilePoweredRF $this) {
        return Tuning$.MODULE$.getSection("Power").getFloat("RF_MJ_Ratio");
    }
    
    public static int receiveEnergy(final TilePoweredRF $this, final EnumFacing from, final int maxReceive, final boolean simulate) {
        return PowerProxy$.MODULE$.RFEnabled() ? ((int)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper($this.power().inject(maxReceive / $this.net$bdew$gendustry$power$TilePoweredRF$$ratio(), simulate) * $this.net$bdew$gendustry$power$TilePoweredRF$$ratio()))) : 0;
    }
    
    public static boolean canConnectEnergy(final TilePoweredRF $this, final EnumFacing from) {
        return PowerProxy$.MODULE$.RFEnabled();
    }
    
    public static int getEnergyStored(final TilePoweredRF $this, final EnumFacing from) {
        return (int)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper($this.power().stored() * $this.net$bdew$gendustry$power$TilePoweredRF$$ratio()));
    }
    
    public static int getMaxEnergyStored(final TilePoweredRF $this, final EnumFacing from) {
        return (int)RichFloat$.MODULE$.floor$extension(Predef$.MODULE$.floatWrapper($this.power().capacity() * $this.net$bdew$gendustry$power$TilePoweredRF$$ratio()));
    }
    
    public static void $init$(final TilePoweredRF $this) {
    }
}
