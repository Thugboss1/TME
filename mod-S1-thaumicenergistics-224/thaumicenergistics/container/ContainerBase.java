// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container;

import net.minecraft.nbt.NBTTagCompound;
import thaumicenergistics.network.packets.PacketUIAction;
import thaumicenergistics.container.slot.ThESlot;
import thaumicenergistics.container.slot.SlotArmor;
import net.minecraftforge.items.IItemHandler;
import thaumcraft.api.aspects.AspectList;
import thaumicenergistics.util.EssentiaFilter;
import net.minecraft.inventory.Slot;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketInvHeldUpdate;
import net.minecraft.entity.player.EntityPlayerMP;
import thaumicenergistics.util.ForgeUtil;
import thaumicenergistics.container.slot.SlotArcaneResult;
import thaumicenergistics.container.slot.SlotGhost;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumicenergistics.container.slot.SlotGhostEssentia;
import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public abstract class ContainerBase extends Container
{
    public EntityPlayer player;
    
    public ContainerBase(final EntityPlayer player) {
        this.player = player;
    }
    
    public void func_75142_b() {
        super.func_75142_b();
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_184996_a(final int slotID, final int dragType, final ClickType clickType, final EntityPlayer player) {
        if (slotID < 0) {
            return super.func_184996_a(slotID, dragType, clickType, player);
        }
        if (slotID >= this.field_75151_b.size()) {
            return ItemStack.field_190927_a;
        }
        final Slot slot = this.func_75139_a(slotID);
        if (slot instanceof SlotGhostEssentia && ((SlotGhostEssentia)slot).getFilter() != null) {
            final EssentiaFilter filter = ((SlotGhostEssentia)slot).getFilter();
            final ItemStack stack = player.field_71071_by.func_70445_o().func_77946_l();
            final int id = slot.getSlotIndex();
            if (stack.func_77973_b() instanceof IEssentiaContainerItem) {
                final IEssentiaContainerItem item = (IEssentiaContainerItem)stack.func_77973_b();
                if (item.getAspects(stack) != null) {
                    final AspectList aspects = item.getAspects(stack);
                    filter.setAspect(aspects.getAspects()[0], id);
                }
            }
            else {
                filter.setAspect(null, id);
            }
            return ItemStack.field_190927_a;
        }
        if (slot instanceof SlotGhost) {
            final ItemStack stack2 = player.field_71071_by.func_70445_o().func_77946_l();
            stack2.func_190920_e(1);
            slot.func_75215_d(stack2);
            return ItemStack.field_190927_a;
        }
        if (slot instanceof SlotArcaneResult && this instanceof ICraftingContainer) {
            final ItemStack held = this.player.field_71071_by.func_70445_o();
            if (ForgeUtil.isServer() && (held.func_190926_b() || slot.func_75211_c().func_77969_a(held)) && slot.func_75211_c().func_77976_d() - held.func_190916_E() >= slot.func_75211_c().func_190916_E()) {
                final int i = ((ICraftingContainer)this).tryCraft(Math.min((dragType == 1) ? slot.func_75211_c().func_77976_d() : 1, (slot.func_75211_c().func_77976_d() - held.func_190916_E()) / slot.func_75211_c().func_190916_E()));
                if (i > 0) {
                    final ItemStack toCraft = slot.func_75211_c().func_77946_l();
                    toCraft.func_190920_e(i);
                    final ItemStack newHeld = ((ICraftingContainer)this).onCraft(toCraft);
                    newHeld.func_190917_f(held.func_190916_E());
                    this.player.field_71071_by.func_70437_b(newHeld);
                    PacketHandler.sendToPlayer((EntityPlayerMP)this.player, (IMessage)new PacketInvHeldUpdate(newHeld));
                }
            }
            return ItemStack.field_190927_a;
        }
        return super.func_184996_a(slotID, dragType, clickType, player);
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return true;
    }
    
    protected void bindPlayerArmour(final EntityPlayer player, final IItemHandler inv, final int offsetX, final int offsetY) {
        this.func_75146_a((Slot)new SlotArmor(player, inv, 0, offsetX, offsetY + 8 + 54));
        this.func_75146_a((Slot)new SlotArmor(player, inv, 1, offsetX, offsetY + 8 + 36));
        this.func_75146_a((Slot)new SlotArmor(player, inv, 2, offsetX, offsetY + 8 + 18));
        this.func_75146_a((Slot)new SlotArmor(player, inv, 3, offsetX, offsetY + 8));
    }
    
    protected void bindPlayerInventory(final IItemHandler player, final int offsetX, final int offsetY) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a((Slot)new ThESlot(player, 9 * i + j + 9, offsetX + 8 + 18 * j, offsetY + 2 + 18 * i));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a((Slot)new ThESlot(player, i, offsetX + 8 + 18 * i, offsetY + 60));
        }
    }
    
    public void onAction(final EntityPlayerMP player, final PacketUIAction packet) {
    }
    
    public EssentiaFilter getEssentiaFilter() {
        return null;
    }
    
    public void setEssentiaFilter(final EssentiaFilter filter) {
        this.getEssentiaFilter().deserializeNBT(filter.serializeNBT());
    }
    
    public void handleJEITransfer(final EntityPlayer player, final NBTTagCompound tag) {
    }
}
