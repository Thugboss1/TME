// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import vazkii.botania.api.mana.IManaItem;
import baubles.api.cap.BaublesCapabilities;
import vazkii.botania.common.item.relic.ItemOdinRing;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraft.util.EnumActionResult;
import vazkii.botania.common.Botania;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ItemBaubleBox extends ItemMod
{
    private static final String TAG_ITEMS = "InvItems";
    
    public ItemBaubleBox() {
        super("baubleBox");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ICapabilityProvider initCapabilities(final ItemStack stack, final NBTTagCompound oldCapNbt) {
        return (ICapabilityProvider)new InvProvider();
    }
    
    public void func_77663_a(final ItemStack stack, final World world, final Entity entity, final int slot, final boolean selected) {
        if (stack.func_77978_p() != null && stack.func_77978_p().func_74764_b("InvItems")) {
            final NBTTagList oldData = stack.func_77978_p().func_150295_c("InvItems", 10);
            final IItemHandler newInv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
            CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.readNBT((Object)newInv, (EnumFacing)null, (NBTBase)oldData);
            stack.func_77978_p().func_82580_o("InvItems");
            if (stack.func_77978_p().func_186856_d() == 0) {
                stack.func_77982_d((NBTTagCompound)null);
            }
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.openGui((Object)Botania.instance, 3, world, (int)((hand == EnumHand.OFF_HAND) ? 1 : 0), 0, 0);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    private static class InvProvider implements ICapabilitySerializable<NBTBase>
    {
        private final IItemHandler inv;
        
        private InvProvider() {
            this.inv = (IItemHandler)new ItemStackHandler(24) {
                @Nonnull
                public ItemStack insertItem(final int slot, @Nonnull final ItemStack toInsert, final boolean simulate) {
                    if (!toInsert.func_190926_b()) {
                        if (toInsert.func_77973_b() instanceof ItemOdinRing) {
                            return toInsert;
                        }
                        final boolean isBauble = toInsert.hasCapability(BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null);
                        if (toInsert.func_77973_b() instanceof IManaItem || isBauble) {
                            return super.insertItem(slot, toInsert, simulate);
                        }
                    }
                    return toInsert;
                }
            };
        }
        
        public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        }
        
        public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
            if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
                return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)this.inv);
            }
            return null;
        }
        
        public NBTBase serializeNBT() {
            return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.writeNBT((Object)this.inv, (EnumFacing)null);
        }
        
        public void deserializeNBT(final NBTBase nbt) {
            CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.readNBT((Object)this.inv, (EnumFacing)null, nbt);
        }
    }
}
