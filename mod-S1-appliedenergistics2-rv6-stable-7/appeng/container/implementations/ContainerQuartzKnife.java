// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerDestroyItemEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import appeng.api.AEApi;
import appeng.container.slot.SlotOutput;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import appeng.container.slot.SlotRestrictedInput;
import appeng.util.inv.IAEAppEngInventory;
import appeng.tile.inventory.AppEngInternalInventory;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.items.IItemHandler;
import appeng.items.contents.QuartzKnifeObj;
import appeng.container.AEBaseContainer;

public class ContainerQuartzKnife extends AEBaseContainer
{
    private final QuartzKnifeObj toolInv;
    private final IItemHandler inSlot;
    private String myName;
    
    public ContainerQuartzKnife(final InventoryPlayer ip, final QuartzKnifeObj te) {
        super(ip, null, null);
        this.inSlot = (IItemHandler)new AppEngInternalInventory(null, 1, 1);
        this.myName = "";
        this.toolInv = te;
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.METAL_INGOTS, this.inSlot, 0, 94, 44, ip));
        this.func_75146_a(new QuartzKniveSlot(this.inSlot, 0, 134, 44, -1));
        this.lockPlayerInventorySlot(ip.field_70461_c);
        this.bindPlayerInventory(ip, 0, 102);
    }
    
    public void setName(final String value) {
        this.myName = value;
    }
    
    @Override
    public void func_75142_b() {
        final ItemStack currentItem = this.getPlayerInv().func_70448_g();
        if (currentItem != this.toolInv.getItemStack()) {
            if (!currentItem.func_190926_b()) {
                if (ItemStack.func_179545_c(this.toolInv.getItemStack(), currentItem)) {
                    this.getPlayerInv().func_70299_a(this.getPlayerInv().field_70461_c, this.toolInv.getItemStack());
                }
                else {
                    this.setValidContainer(false);
                }
            }
            else {
                this.setValidContainer(false);
            }
        }
        super.func_75142_b();
    }
    
    public void func_75134_a(final EntityPlayer par1EntityPlayer) {
        if (this.inSlot.getStackInSlot(0) != null) {
            par1EntityPlayer.func_71019_a(this.inSlot.getStackInSlot(0), false);
        }
    }
    
    private class QuartzKniveSlot extends SlotOutput
    {
        QuartzKniveSlot(final IItemHandler a, final int b, final int c, final int d, final int i) {
            super(a, b, c, d, i);
        }
        
        @Override
        public ItemStack func_75211_c() {
            final IItemHandler baseInv = this.getItemHandler();
            final ItemStack input = baseInv.getStackInSlot(0);
            if (input == ItemStack.field_190927_a) {
                return ItemStack.field_190927_a;
            }
            if (SlotRestrictedInput.isMetalIngot(input) && ContainerQuartzKnife.this.myName.length() > 0) {
                return AEApi.instance().definitions().materials().namePress().maybeStack(1).map(namePressStack -> {
                    final NBTTagCompound compound = Platform.openNbtData(namePressStack);
                    compound.func_74778_a("InscribeName", ContainerQuartzKnife.this.myName);
                    return namePressStack;
                }).orElse(ItemStack.field_190927_a);
            }
            return ItemStack.field_190927_a;
        }
        
        @Nonnull
        @Override
        public ItemStack func_75209_a(final int amount) {
            final ItemStack ret = this.func_75211_c();
            if (!ret.func_190926_b()) {
                this.makePlate();
            }
            return ret;
        }
        
        @Override
        public void func_75215_d(final ItemStack stack) {
            if (stack.func_190926_b()) {
                this.makePlate();
            }
        }
        
        private void makePlate() {
            if (Platform.isServer() && !this.getItemHandler().extractItem(0, 1, false).func_190926_b()) {
                final ItemStack item = ContainerQuartzKnife.this.toolInv.getItemStack();
                final ItemStack before = item.func_77946_l();
                item.func_77972_a(1, (EntityLivingBase)ContainerQuartzKnife.this.getPlayerInv().field_70458_d);
                if (item.func_190916_E() == 0) {
                    ContainerQuartzKnife.this.getPlayerInv().func_70299_a(ContainerQuartzKnife.this.getPlayerInv().field_70461_c, ItemStack.field_190927_a);
                    MinecraftForge.EVENT_BUS.post((Event)new PlayerDestroyItemEvent(ContainerQuartzKnife.this.getPlayerInv().field_70458_d, before, (EnumHand)null));
                }
                ContainerQuartzKnife.this.func_75142_b();
            }
        }
    }
}
