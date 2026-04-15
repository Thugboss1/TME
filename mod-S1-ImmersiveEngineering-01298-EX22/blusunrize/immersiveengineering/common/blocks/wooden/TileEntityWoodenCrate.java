// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.IEApi;
import java.util.Iterator;
import net.minecraft.world.storage.loot.LootTable;
import java.util.List;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.Random;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nullable;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.nbt.NBTBase;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.world.storage.loot.ILootContainer;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityWoodenCrate extends TileEntityIEBase implements IIEInventory, IEBlockInterfaces.IGuiTile, IEBlockInterfaces.ITileDrop, IEBlockInterfaces.IComparatorOverride, ILootContainer
{
    NonNullList<ItemStack> inventory;
    public ResourceLocation lootTable;
    public String name;
    private NBTTagList enchantments;
    IItemHandler insertionHandler;
    
    public TileEntityWoodenCrate() {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(27, (Object)ItemStack.field_190927_a);
        this.insertionHandler = (IItemHandler)new IEInventoryHandler(27, this);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        if (nbt.func_74764_b("name")) {
            this.name = nbt.func_74779_i("name");
        }
        if (nbt.func_74764_b("enchantments")) {
            this.enchantments = nbt.func_150295_c("enchantments", 10);
        }
        if (!descPacket) {
            if (nbt.func_150297_b("lootTable", 8)) {
                this.lootTable = new ResourceLocation(nbt.func_74779_i("lootTable"));
            }
            else {
                this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 27);
            }
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        if (this.name != null) {
            nbt.func_74778_a("name", this.name);
        }
        if (this.enchantments != null && this.enchantments.func_74745_c() > 0) {
            nbt.func_74782_a("enchantments", (NBTBase)this.enchantments);
        }
        if (!descPacket) {
            if (this.lootTable != null) {
                nbt.func_74778_a("lootTable", this.lootTable.toString());
            }
            else {
                this.writeInv(nbt, false);
            }
        }
    }
    
    public void writeInv(final NBTTagCompound nbt, final boolean toItem) {
        boolean write = false;
        final NBTTagList invList = new NBTTagList();
        for (int i = 0; i < this.inventory.size(); ++i) {
            if (!((ItemStack)this.inventory.get(i)).func_190926_b()) {
                if (toItem) {
                    write = true;
                }
                final NBTTagCompound itemTag = new NBTTagCompound();
                itemTag.func_74774_a("Slot", (byte)i);
                ((ItemStack)this.inventory.get(i)).func_77955_b(itemTag);
                invList.func_74742_a((NBTBase)itemTag);
            }
        }
        if (!toItem || write) {
            nbt.func_74782_a("inventory", (NBTBase)invList);
        }
    }
    
    @Nullable
    public ITextComponent func_145748_c_() {
        return (ITextComponent)((this.name != null) ? new TextComponentString(this.name) : new TextComponentTranslation((this.func_145832_p() == 0) ? "tile.immersiveengineering.wooden_device0.crate.name" : "tile.immersiveengineering.wooden_device0.reinforced_crate.name", new Object[0]));
    }
    
    @Override
    public boolean canOpenGui() {
        return true;
    }
    
    @Override
    public int getGuiID() {
        return 3;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return this;
    }
    
    @Override
    public void onGuiOpened(final EntityPlayer player, final boolean clientside) {
        if (this.lootTable != null && !clientside) {
            final LootTable loottable = this.field_145850_b.func_184146_ak().func_186521_a(this.lootTable);
            this.lootTable = null;
            final LootContext.Builder contextBuilder = new LootContext.Builder((WorldServer)this.field_145850_b);
            if (player != null) {
                contextBuilder.func_186469_a(player.func_184817_da()).func_186470_a(player);
            }
            final LootContext context = contextBuilder.func_186471_a();
            final Random rand = new Random();
            final List<ItemStack> list = loottable.func_186462_a(rand, context);
            final List<Integer> listSlots = Lists.newArrayList();
            for (int i = 0; i < this.inventory.size(); ++i) {
                if (((ItemStack)this.inventory.get(i)).func_190926_b()) {
                    listSlots.add(i);
                }
            }
            Collections.shuffle(listSlots, rand);
            if (listSlots.isEmpty()) {
                return;
            }
            Utils.shuffleLootItems(list, listSlots.size(), rand);
            for (final ItemStack itemstack : list) {
                final int slot = listSlots.remove(listSlots.size() - 1);
                this.inventory.set(slot, (Object)itemstack);
            }
            this.func_70296_d();
        }
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return IEApi.isAllowedInCrate(stack);
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
    }
    
    @Override
    public ItemStack getTileDrop(final EntityPlayer player, final IBlockState state) {
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        final NBTTagCompound tag = new NBTTagCompound();
        this.writeInv(tag, true);
        if (!tag.func_82582_d()) {
            stack.func_77982_d(tag);
        }
        if (this.name != null) {
            stack.func_151001_c(this.name);
        }
        if (this.enchantments != null && this.enchantments.func_74745_c() > 0) {
            ItemNBTHelper.getTag(stack).func_74782_a("ench", (NBTBase)this.enchantments);
        }
        return stack;
    }
    
    @Override
    public void readOnPlacement(final EntityLivingBase placer, final ItemStack stack) {
        if (stack.func_77942_o()) {
            this.readCustomNBT(stack.func_77978_p(), false);
            if (stack.func_82837_s()) {
                this.name = stack.func_82833_r();
            }
            this.enchantments = stack.func_77986_q();
        }
    }
    
    @Override
    public boolean preventInventoryDrop() {
        return true;
    }
    
    @Override
    public int getComparatorInputOverride() {
        return Utils.calcRedstoneFromInventory(this);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.insertionHandler;
        }
        return super.getCapability(capability, facing);
    }
    
    public ResourceLocation func_184276_b() {
        return this.lootTable;
    }
}
