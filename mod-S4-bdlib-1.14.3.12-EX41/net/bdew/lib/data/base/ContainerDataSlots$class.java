// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import scala.Function1;
import net.bdew.lib.gui.NoInvContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.Packet;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;

public abstract class ContainerDataSlots$class
{
    public static void addListener(final ContainerDataSlots $this, final IContainerListener crafter) {
        $this.net$bdew$lib$data$base$ContainerDataSlots$$super$addListener(crafter);
        if (crafter instanceof EntityPlayerMP) {
            final SPacketUpdateTileEntity pkt = $this.dataSource().getDataSlotPacket();
            ((EntityPlayerMP)crafter).field_71135_a.func_147359_a((Packet)pkt);
        }
    }
    
    public static void detectAndSendChanges(final ContainerDataSlots $this) {
        $this.net$bdew$lib$data$base$ContainerDataSlots$$super$detectAndSendChanges();
        if ($this.dataSource().lastChange() >= $this.lastSentChange() + 10L || ($this.dataSource().lastChange() > $this.lastSentChange() && $this.lastSentChange() + 10L < ((TileEntity)$this.dataSource()).func_145831_w().func_82737_E())) {
            $this.lastSentChange_$eq($this.dataSource().lastChange());
            final SPacketUpdateTileEntity pkt = $this.dataSource().getDataSlotPacket();
            ((NoInvContainer)$this).players().foreach((Function1)new ContainerDataSlots$$anonfun$detectAndSendChanges.ContainerDataSlots$$anonfun$detectAndSendChanges$1($this, pkt));
        }
    }
    
    public static boolean canInteractWith(final ContainerDataSlots $this, final EntityPlayer player) {
        return $this.dataSource().isEntityInRange((Entity)player, 64.0);
    }
    
    public static void $init$(final ContainerDataSlots $this) {
        $this.lastSentChange_$eq($this.dataSource().lastChange());
    }
}
