// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import vazkii.botania.common.Botania;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketCollectItem;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import vazkii.botania.common.block.ModBlocks;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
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
import net.minecraftforge.common.MinecraftForge;

public class ItemFlowerBag extends ItemMod
{
    private static final String TAG_ITEMS = "InvItems";
    
    public ItemFlowerBag() {
        super("flowerBag");
        this.func_77625_d(1);
        MinecraftForge.EVENT_BUS.register((Object)this);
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
    
    @SubscribeEvent
    public void onPickupItem(final EntityItemPickupEvent event) {
        final ItemStack entityStack = event.getItem().func_92059_d();
        if (entityStack.func_77973_b() == Item.func_150898_a(ModBlocks.flower) && entityStack.func_190916_E() > 0) {
            final int color = entityStack.func_77952_i();
            if (color > 15) {
                return;
            }
            for (int i = 0; i < event.getEntityPlayer().field_71071_by.func_70302_i_(); ++i) {
                if (i != event.getEntityPlayer().field_71071_by.field_70461_c) {
                    final ItemStack bag = event.getEntityPlayer().field_71071_by.func_70301_a(i);
                    if (!bag.func_190926_b() && bag.func_77973_b() == this) {
                        final IItemHandler bagInv = (IItemHandler)bag.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                        final ItemStack result = bagInv.insertItem(color, entityStack, false);
                        final int numPickedUp = entityStack.func_190916_E() - result.func_190916_E();
                        event.getItem().func_92058_a(result);
                        if (numPickedUp > 0) {
                            event.setCanceled(true);
                            if (!event.getItem().func_174814_R()) {
                                event.getItem().field_70170_p.func_184148_a((EntityPlayer)null, event.getEntityPlayer().field_70165_t, event.getEntityPlayer().field_70163_u, event.getEntityPlayer().field_70161_v, SoundEvents.field_187638_cR, SoundCategory.PLAYERS, 0.2f, ((event.getItem().field_70170_p.field_73012_v.nextFloat() - event.getItem().field_70170_p.field_73012_v.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                            }
                            ((EntityPlayerMP)event.getEntityPlayer()).field_71135_a.func_147359_a((Packet)new SPacketCollectItem(event.getItem().func_145782_y(), event.getEntityPlayer().func_145782_y(), numPickedUp));
                            event.getEntityPlayer().field_71070_bA.func_75142_b();
                            return;
                        }
                    }
                }
            }
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        player.openGui((Object)Botania.instance, 2, world, (int)((hand == EnumHand.OFF_HAND) ? 1 : 0), 0, 0);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xs, final float ys, final float zs) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null) {
            if (!world.field_72995_K) {
                IItemHandler tileInv = null;
                if (tile.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
                    tileInv = (IItemHandler)tile.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
                }
                else if (tile instanceof IInventory) {
                    tileInv = (IItemHandler)new InvWrapper((IInventory)tile);
                }
                if (tileInv == null) {
                    return EnumActionResult.FAIL;
                }
                final IItemHandlerModifiable bagInv = (IItemHandlerModifiable)player.func_184586_b(hand).getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                for (int i = 0; i < bagInv.getSlots(); ++i) {
                    final ItemStack flower = bagInv.getStackInSlot(i);
                    bagInv.setStackInSlot(i, ItemHandlerHelper.insertItemStacked(tileInv, flower, false));
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    private static class InvProvider implements ICapabilitySerializable<NBTBase>
    {
        private final IItemHandler inv;
        
        private InvProvider() {
            this.inv = (IItemHandler)new ItemStackHandler(16) {
                @Nonnull
                public ItemStack insertItem(final int slot, @Nonnull final ItemStack toInsert, final boolean simulate) {
                    if (!toInsert.func_190926_b() && toInsert.func_77973_b() == Item.func_150898_a(ModBlocks.flower) && toInsert.func_77952_i() == slot) {
                        return super.insertItem(slot, toInsert, simulate);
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
