// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.container;

import codechicken.nei.NEIClientConfig;
import codechicken.lib.inventory.InventoryNBT;
import codechicken.lib.util.ItemUtils;
import codechicken.nei.util.NEIClientUtils;
import net.minecraft.inventory.ClickType;
import codechicken.lib.inventory.container.SlotHandleClicks;
import net.minecraft.item.ItemPotion;
import codechicken.nei.network.NEIClientPacketHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.potion.PotionEffect;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.Potion;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.inventory.InventoryUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.entity.player.InventoryPlayer;
import codechicken.lib.inventory.container.ContainerExtended;

public class ContainerPotionCreator extends ContainerExtended
{
    public InventoryPlayer playerInv;
    public InventoryBasic potionInv;
    public IInventory potionStoreInv;
    
    public ContainerPotionCreator(final InventoryPlayer inventoryPlayer, final IInventory potionStoreInv) {
        this.playerInv = inventoryPlayer;
        this.potionInv = new InventoryBasic("Potion", true, 1);
        this.potionStoreInv = potionStoreInv;
        this.func_75146_a((Slot)new SlotPotion((IInventory)this.potionInv, 0, 25, 102));
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a((Slot)new SlotPotionStore(potionStoreInv, i, 8 + i * 18, 14));
        }
        this.bindPlayerInventory(inventoryPlayer, 8, 125);
    }
    
    public boolean doMergeStackAreas(final int slotIndex, final ItemStack stack) {
        if (slotIndex < 10) {
            return this.func_75135_a(stack, 10, 46, true);
        }
        return this.func_75135_a(stack, 0, 1, false);
    }
    
    public boolean func_75145_c(final EntityPlayer entityplayer) {
        return true;
    }
    
    public void func_75134_a(final EntityPlayer player) {
        super.func_75134_a(player);
        if (!player.field_70170_p.field_72995_K) {
            InventoryUtils.dropOnClose(player, (IInventory)this.potionInv);
        }
    }
    
    public void handleInputPacket(final PacketCustom packet) {
        final ItemStack potion = this.potionInv.func_70301_a(0);
        if (potion == null) {
            return;
        }
        final boolean add = packet.readBoolean();
        final Potion effect = Potion.func_188412_a((int)packet.readUByte());
        final NBTTagList effects = potion.func_77978_p().func_150295_c("CustomPotionEffects", 10);
        final NBTTagList newEffects = new NBTTagList();
        for (int i = 0; i < effects.func_74745_c(); ++i) {
            final NBTTagCompound tag = effects.func_150305_b(i);
            final PotionEffect e = PotionEffect.func_82722_b(tag);
            if (e.func_188419_a() != effect) {
                newEffects.func_74742_a((NBTBase)tag);
            }
        }
        if (add) {
            newEffects.func_74742_a((NBTBase)new PotionEffect(effect, packet.readInt(), (int)packet.readUByte()).func_82719_a(new NBTTagCompound()));
        }
        potion.func_77978_p().func_74782_a("CustomPotionEffects", (NBTBase)newEffects);
    }
    
    public void setPotionEffect(final Potion potion, final int duration, final int amplifier) {
        final PacketCustom packet = NEIClientPacketHandler.createContainerPacket();
        packet.writeBoolean(true);
        packet.writeByte(Potion.func_188409_a(potion));
        packet.writeInt(duration);
        packet.writeByte(amplifier);
        packet.sendToServer();
    }
    
    public void removePotionEffect(final Potion potion) {
        final PacketCustom packet = NEIClientPacketHandler.createContainerPacket();
        packet.writeBoolean(false);
        packet.writeByte(Potion.func_188409_a(potion));
        packet.sendToServer();
    }
    
    public class SlotPotion extends Slot
    {
        public SlotPotion(final IInventory inv, final int slotIndex, final int x, final int y) {
            super(inv, slotIndex, x, y);
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return stack.func_77973_b() instanceof ItemPotion;
        }
        
        public void func_75218_e() {
            super.func_75218_e();
            if (this.func_75216_d()) {
                final ItemStack stack = this.func_75211_c();
                if (!stack.func_77942_o()) {
                    stack.func_77982_d(new NBTTagCompound());
                }
                if (!stack.func_77978_p().func_74764_b("CustomPotionEffects")) {
                    stack.func_77978_p().func_74782_a("CustomPotionEffects", (NBTBase)new NBTTagList());
                }
            }
        }
    }
    
    public class SlotPotionStore extends SlotHandleClicks
    {
        public SlotPotionStore(final IInventory inv, final int slotIndex, final int x, final int y) {
            super(inv, slotIndex, x, y);
        }
        
        public ItemStack slotClick(final ContainerExtended container, final EntityPlayer player, final int button, final ClickType clickType) {
            final ItemStack held = player.field_71071_by.func_70445_o();
            if (button == 0 && clickType == ClickType.QUICK_MOVE) {
                NEIClientUtils.cheatItem(this.func_75211_c(), button, -1);
            }
            else if (button == 1) {
                this.func_75215_d(ItemStack.field_190927_a);
            }
            else if (!held.func_190926_b()) {
                if (this.func_75214_a(held)) {
                    this.func_75215_d(ItemUtils.copyStack(held, 1));
                    player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                }
            }
            else if (this.func_75216_d()) {
                player.field_71071_by.func_70437_b(this.func_75211_c());
            }
            return ItemStack.field_190927_a;
        }
        
        public boolean func_75214_a(final ItemStack stack) {
            return stack.func_77973_b() instanceof ItemPotion;
        }
    }
    
    public static class InventoryPotionStore extends InventoryNBT
    {
        public InventoryPotionStore() {
            super(9, NEIClientConfig.global.nbt.func_74775_l("potionStore"));
        }
        
        public void func_70296_d() {
            super.func_70296_d();
            NEIClientConfig.global.nbt.func_74782_a("potionStore", (NBTBase)this.tag);
            NEIClientConfig.global.saveNBT();
        }
    }
}
