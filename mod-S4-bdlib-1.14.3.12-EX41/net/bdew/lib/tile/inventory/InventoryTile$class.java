// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import net.minecraftforge.items.IItemHandler;
import scala.Function1;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.util.EnumFacing;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import net.bdew.lib.capabilities.Capabilities$;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;

public abstract class InventoryTile$class
{
    public static ITextComponent getDisplayName(final InventoryTile $this) {
        return $this.net$bdew$lib$tile$inventory$InventoryTile$$super$getDisplayName();
    }
    
    public static boolean isUsableByPlayer(final InventoryTile $this, final EntityPlayer player) {
        final TileEntity func_175625_s = ((TileEntity)$this).func_145831_w().func_175625_s(((TileEntity)$this).func_174877_v());
        if (func_175625_s == null) {
            if ($this != null) {
                return false;
            }
        }
        else if (!func_175625_s.equals($this)) {
            return false;
        }
        if (player.func_174831_c(((TileEntity)$this).func_174877_v()) <= 64.0) {
            return true;
        }
        return false;
    }
    
    public static void $init$(final InventoryTile $this) {
        $this.addCachedSidedCapability(Capabilities$.MODULE$.CAP_ITEM_HANDLER(), (scala.Function1<EnumFacing, IItemHandler>)new Serializable() {
            public final SidedInvWrapper apply(final EnumFacing x$2) {
                return new SidedInvWrapper((ISidedInventory)$this, x$2);
            }
        });
    }
}
