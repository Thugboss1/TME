// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurretGun;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurret;

public class ContainerTurret extends ContainerIEBase<TileEntityTurret>
{
    public ContainerTurret(final InventoryPlayer inventoryPlayer, final TileEntityTurret tile) {
        super(inventoryPlayer, tile);
        this.tile = (T)tile;
        if (tile instanceof TileEntityTurretGun) {
            this.func_75146_a((Slot)new IESlot.Bullet((IItemHandler)tile.getCapability((net.minecraftforge.common.capabilities.Capability<IItemHandler>)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, null), 0, 134, 13, 64) {
                @Override
                public boolean func_75214_a(final ItemStack itemStack) {
                    if (!super.func_75214_a(itemStack)) {
                        return false;
                    }
                    final String key = ItemNBTHelper.getString(itemStack, "bullet");
                    final BulletHandler.IBullet bullet = BulletHandler.getBullet(key);
                    return bullet != null && bullet.isValidForTurret();
                }
            });
            this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 1, 134, 49));
            this.slotCount = 2;
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 109 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 167));
        }
    }
}
