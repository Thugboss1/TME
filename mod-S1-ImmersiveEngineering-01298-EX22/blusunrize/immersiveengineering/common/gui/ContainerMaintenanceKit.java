// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Iterator;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.api.tool.IUpgradeableTool;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;

public class ContainerMaintenanceKit extends ContainerItem
{
    private final IInventory inv;
    private boolean wasUsed;
    
    public ContainerMaintenanceKit(final InventoryPlayer inventoryPlayer, final World world, final EntityEquipmentSlot slot, final ItemStack item) {
        super(inventoryPlayer, world, slot, item);
        this.inv = (IInventory)new InventoryBasic("MaintenanceKit", true, 1);
        this.wasUsed = false;
        this.updateSlots();
    }
    
    private void bindPlayerInv(final InventoryPlayer inventoryPlayer) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 85 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 143));
        }
    }
    
    public int addSlots() {
        if (this.inv == null) {
            return 0;
        }
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            for (final Slot slot : this.field_75151_b) {
                if (slot instanceof IESlot.Upgrades && ItemStack.func_179545_c(((IESlot.Upgrades)slot).upgradeableTool, this.inv.func_70301_a(0))) {
                    return this.internalSlots;
                }
            }
        }
        this.field_75151_b.clear();
        this.field_75153_a.clear();
        this.func_75146_a((Slot)new IESlot.Maintenance(this, this.inv, 0, 28, 10));
        int slotCount = 1;
        final ItemStack tool = this.func_75139_a(0).func_75211_c();
        if (tool.func_77973_b() instanceof IUpgradeableTool) {
            this.wasUsed = true;
            final Slot[] slots = ((IUpgradeableTool)tool.func_77973_b()).getWorkbenchSlots(this, tool);
            if (slots != null) {
                for (final Slot s : slots) {
                    this.func_75146_a(s);
                    ++slotCount;
                }
            }
        }
        this.bindPlayerInv(this.inventoryPlayer);
        ImmersiveEngineering.proxy.reInitGui();
        return slotCount;
    }
    
    @Nonnull
    @Override
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(slot);
        if (slotObject != null && slotObject.func_75216_d()) {
            final ItemStack stackInSlot = slotObject.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (slot < this.internalSlots) {
                if (!this.func_75135_a(stackInSlot, this.internalSlots, this.internalSlots + 36, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!stackInSlot.func_190926_b()) {
                if (stackInSlot.func_77973_b() instanceof IUpgradeableTool && ((IUpgradeableTool)stackInSlot.func_77973_b()).canModify(stackInSlot)) {
                    if (!this.func_75135_a(stackInSlot, 0, 1, true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (stackInSlot.func_77973_b() instanceof IConfigurableTool && ((IConfigurableTool)stackInSlot.func_77973_b()).canConfigure(stackInSlot)) {
                    if (!this.func_75135_a(stackInSlot, 0, 1, true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (this.internalSlots > 1) {
                    boolean b = true;
                    for (int i = 1; i < this.internalSlots; ++i) {
                        final Slot s = this.field_75151_b.get(i);
                        if (s != null && s.func_75214_a(stackInSlot) && this.func_75135_a(stackInSlot, i, i + 1, true)) {
                            b = false;
                            break;
                        }
                    }
                    if (b) {
                        return ItemStack.field_190927_a;
                    }
                }
            }
            if (stackInSlot.func_190916_E() == 0) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slotObject.func_190901_a(player, stack);
        }
        return stack;
    }
    
    @Override
    public void func_75134_a(final EntityPlayer par1EntityPlayer) {
        if (this.wasUsed) {
            this.heldItem.func_77972_a(1, (EntityLivingBase)this.player);
            this.player.func_184201_a(this.equipmentSlot, this.heldItem);
        }
        super.func_75134_a(par1EntityPlayer);
        this.func_193327_a(par1EntityPlayer, this.world, this.inv);
    }
}
