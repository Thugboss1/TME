// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.tile;

import scala.Enumeration;
import net.minecraft.tileentity.TileEntity;
import net.bdew.lib.multiblock.data.RSMode$;
import net.bdew.lib.multiblock.data.OutputConfigRSControllable;

public abstract class RSControllableOutput$class
{
    public static boolean checkCanOutput(final RSControllableOutput $this, final OutputConfigRSControllable cfg) {
        final Enumeration.Value rsMode = cfg.rsMode();
        final Enumeration.Value always = RSMode$.MODULE$.ALWAYS();
        Label_0034: {
            if (rsMode == null) {
                if (always != null) {
                    break Label_0034;
                }
            }
            else if (!rsMode.equals(always)) {
                break Label_0034;
            }
            return true;
        }
        final Enumeration.Value rsMode2 = cfg.rsMode();
        final Enumeration.Value never = RSMode$.MODULE$.NEVER();
        Label_0068: {
            if (rsMode2 == null) {
                if (never != null) {
                    break Label_0068;
                }
            }
            else if (!rsMode2.equals(never)) {
                break Label_0068;
            }
            return false;
        }
        final boolean b = ((TileEntity)$this).func_145831_w().func_175687_A(((TileEntity)$this).func_174877_v()) > 0;
        final Enumeration.Value rsMode3 = cfg.rsMode();
        final Enumeration.Value rs_OFF = RSMode$.MODULE$.RS_OFF();
        Label_0133: {
            if (rsMode3 == null) {
                if (rs_OFF != null) {
                    break Label_0133;
                }
            }
            else if (!rsMode3.equals(rs_OFF)) {
                break Label_0133;
            }
            final boolean b2 = true;
            return b ^ b2;
        }
        final boolean b2 = false;
        return b ^ b2;
    }
    
    public static void $init$(final RSControllableOutput $this) {
    }
}
