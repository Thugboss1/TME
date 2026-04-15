// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import scala.runtime.BoxedUnit;
import scala.runtime.AbstractFunction0$mcV$sp;
import scala.Serializable;
import ic2.api.energy.tile.IEnergyEmitter;
import net.bdew.lib.power.DataSlotPower;
import net.bdew.lib.data.base.DataSlot;
import net.minecraft.util.EnumFacing;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.Misc$;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.fml.common.Optional;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.common.MinecraftForge;
import net.bdew.gendustry.compat.PowerProxy$;
import net.bdew.gendustry.config.Tuning$;

public abstract class TilePoweredEU$class
{
    public static float net$bdew$gendustry$power$TilePoweredEU$$ratio(final TilePoweredEU $this) {
        return Tuning$.MODULE$.getSection("Power").getFloat("EU_MJ_Ratio");
    }
    
    public static int sinkTier(final TilePoweredEU $this) {
        return Tuning$.MODULE$.getSection("Power").getSection("EU").getInt("SinkTier");
    }
    
    public static void invalidate(final TilePoweredEU $this) {
        if (PowerProxy$.MODULE$.haveIC2() && PowerProxy$.MODULE$.EUEnabled()) {
            $this.sendUnload();
        }
        $this.net$bdew$gendustry$power$TilePoweredEU$$super$invalidate();
    }
    
    public static void onChunkUnload(final TilePoweredEU $this) {
        if (PowerProxy$.MODULE$.haveIC2() && PowerProxy$.MODULE$.EUEnabled()) {
            $this.sendUnload();
        }
        $this.net$bdew$gendustry$power$TilePoweredEU$$super$onChunkUnload();
    }
    
    @Optional.Method(modid = "ic2")
    public static void sendUnload(final TilePoweredEU $this) {
        if (PowerProxy$.MODULE$.haveIC2() && $this.sentLoaded()) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent((IEnergyTile)$this));
            $this.sentLoaded_$eq(false);
        }
    }
    
    @Optional.Method(modid = "ic2")
    public static void sendLoad(final TilePoweredEU $this) {
        if (PowerProxy$.MODULE$.haveIC2() && !$this.sentLoaded()) {
            MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)$this));
            $this.sentLoaded_$eq(true);
        }
    }
    
    public static double getDemandedEnergy(final TilePoweredEU $this) {
        return BoxesRunTime.unboxToFloat(Misc$.MODULE$.clamp((Object)BoxesRunTime.boxToFloat($this.power().capacity() - $this.power().stored()), (Object)BoxesRunTime.boxToFloat(0.0f), (Object)BoxesRunTime.boxToFloat($this.power().maxReceive()), (Ordering)Ordering.Ordering$Float$.MODULE$)) * $this.net$bdew$gendustry$power$TilePoweredEU$$ratio();
    }
    
    public static int getSinkTier(final TilePoweredEU $this) {
        return $this.sinkTier();
    }
    
    public static double injectEnergy(final TilePoweredEU $this, final EnumFacing directionFrom, final double amount, final double p3) {
        final DataSlotPower power = $this.power();
        power.stored_$eq(power.stored() + (float)(amount / $this.net$bdew$gendustry$power$TilePoweredEU$$ratio()));
        $this.power().parent().dataSlotChanged((DataSlot)$this.power());
        return 0.0;
    }
    
    public static boolean acceptsEnergyFrom(final TilePoweredEU $this, final IEnergyEmitter iEnergyEmitter, final EnumFacing enumFacing) {
        return PowerProxy$.MODULE$.EUEnabled();
    }
    
    public static void $init$(final TilePoweredEU $this) {
        $this.sentLoaded_$eq(false);
        if (PowerProxy$.MODULE$.haveIC2() && PowerProxy$.MODULE$.EUEnabled()) {
            $this.serverTick().listen((Object)new Serializable() {
                public final void apply() {
                    this.apply$mcV$sp();
                }
                
                public void apply$mcV$sp() {
                    $this.sendLoad();
                }
            });
        }
    }
}
