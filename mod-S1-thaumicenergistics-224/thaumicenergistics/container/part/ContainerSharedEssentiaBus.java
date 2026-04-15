// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.part;

import appeng.api.config.Upgrades;
import java.util.Iterator;
import thaumicenergistics.container.slot.SlotGhost;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketEssentiaFilter;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.api.implementations.items.IUpgradeModule;
import net.minecraft.item.ItemStack;
import thaumicenergistics.container.slot.SlotUpgrade;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.Slot;
import thaumicenergistics.container.slot.SlotGhostEssentia;
import net.minecraft.inventory.IInventory;
import thaumicenergistics.util.EssentiaFilter;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.part.PartSharedEssentiaBus;
import thaumicenergistics.container.ContainerBase;

public abstract class ContainerSharedEssentiaBus extends ContainerBase
{
    protected PartSharedEssentiaBus part;
    
    public ContainerSharedEssentiaBus(final EntityPlayer player, final PartSharedEssentiaBus part) {
        super(player);
        this.part = part;
        this.sendFilter();
    }
    
    protected void bindContainerInventory(final EssentiaFilter filter, final IInventory inventory, final int offsetX, final int offsetY, final int rows, final int columns) {
        int i = 0;
        for (int y = 0; y < rows; ++y) {
            for (int x = 0; x < columns; ++x) {
                this.func_75146_a((Slot)new SlotGhostEssentia(filter, inventory, i, offsetX + x * 18, offsetY + y * 18, this.calculateSlotGroup(i)));
                ++i;
            }
        }
        this.recalculateSlots();
    }
    
    protected int calculateSlotGroup(final int index) {
        return 0;
    }
    
    protected void bindUpgradesInventory(final IItemHandler handler, final int offsetX, final int offsetY, final int count) {
        for (int i = 0; i < count; ++i) {
            this.func_75146_a((Slot)new SlotUpgrade(handler, i, offsetX, offsetY + 18 * i) {
                @Override
                public boolean func_75214_a(final ItemStack stack) {
                    return stack.func_77973_b() instanceof IUpgradeModule && super.func_75214_a(stack);
                }
            });
        }
    }
    
    @Override
    public void func_75142_b() {
        this.sendFilter();
        this.recalculateSlots();
        super.func_75142_b();
    }
    
    protected void sendFilter() {
        if (this.getEssentiaFilter() != null && this.player instanceof EntityPlayerMP) {
            PacketHandler.sendToPlayer((EntityPlayerMP)this.player, (IMessage)new PacketEssentiaFilter(this.getEssentiaFilter()));
        }
    }
    
    public void recalculateSlots() {
        for (final Slot slot : this.field_75151_b) {
            if (slot instanceof SlotGhost) {
                if (((SlotGhost)slot).getSlotGroup() <= this.getCapacityUpgrades()) {
                    ((SlotGhost)slot).setSlotEnabled(true);
                }
                else {
                    ((SlotGhost)slot).setSlotEnabled(false);
                }
            }
        }
    }
    
    @Override
    public EssentiaFilter getEssentiaFilter() {
        if (this.part == null) {
            return null;
        }
        return this.part.getConfig();
    }
    
    protected int getCapacityUpgrades() {
        if (this.part == null) {
            return 0;
        }
        return this.part.getInstalledUpgrades(Upgrades.CAPACITY);
    }
}
