// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.tileentity.chest;

import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.datafix.IDataWalker;
import net.minecraft.util.datafix.walkers.ItemStackDataLists;
import net.minecraft.util.datafix.FixTypes;
import net.minecraft.util.datafix.DataFixer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import cpw.mods.ironchest.common.network.MessageCrystalChestSync;
import cpw.mods.ironchest.IronChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.Block;
import cpw.mods.ironchest.common.gui.chest.ContainerIronChest;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import cpw.mods.ironchest.common.blocks.chest.BlockIronChest;
import cpw.mods.ironchest.common.core.IronChestBlocks;
import net.minecraftforge.items.IItemHandler;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntityLockableLoot;

public class TileEntityIronChest extends TileEntityLockableLoot implements ITickable
{
    public NonNullList<ItemStack> chestContents;
    private NonNullList<ItemStack> topStacks;
    public float lidAngle;
    public float prevLidAngle;
    public int numPlayersUsing;
    private int ticksSinceSync;
    private EnumFacing facing;
    private boolean inventoryTouched;
    private boolean hadStuff;
    private String customName;
    private IronChestType chestType;
    private IItemHandler itemHandler;
    
    public TileEntityIronChest() {
        this(IronChestType.IRON);
    }
    
    protected TileEntityIronChest(final IronChestType type) {
        this.chestType = type;
        this.chestContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(type.size, (Object)ItemStack.field_190927_a);
        this.topStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(8, (Object)ItemStack.field_190927_a);
        this.facing = EnumFacing.NORTH;
    }
    
    public void setContents(final NonNullList<ItemStack> contents) {
        this.chestContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.getType().size, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < contents.size(); ++i) {
            if (i < this.chestContents.size()) {
                this.func_190576_q().set(i, contents.get(i));
            }
        }
        this.inventoryTouched = true;
    }
    
    public int func_70302_i_() {
        return this.func_190576_q().size();
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public IronChestType getType() {
        IronChestType type = IronChestType.IRON;
        if (this.func_145830_o()) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state.func_177230_c() == IronChestBlocks.ironChestBlock) {
                type = (IronChestType)state.func_177229_b((IProperty)BlockIronChest.VARIANT_PROP);
            }
        }
        return type;
    }
    
    public ItemStack func_70301_a(final int index) {
        this.func_184281_d((EntityPlayer)null);
        this.inventoryTouched = true;
        return (ItemStack)this.func_190576_q().get(index);
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        this.sortTopStacks();
    }
    
    protected void sortTopStacks() {
        if (!this.getType().isTransparent() || (this.field_145850_b != null && this.field_145850_b.field_72995_K)) {
            return;
        }
        final NonNullList<ItemStack> tempCopy = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
        boolean hasStuff = false;
        int compressedIdx = 0;
    Label_0155:
        for (int i = 0; i < this.func_70302_i_(); ++i) {
            final ItemStack itemStack = (ItemStack)this.func_190576_q().get(i);
            if (!itemStack.func_190926_b()) {
                int j = 0;
                while (j < compressedIdx) {
                    final ItemStack tempCopyStack = (ItemStack)tempCopy.get(j);
                    if (ItemStack.func_185132_d(tempCopyStack, itemStack)) {
                        if (itemStack.func_190916_E() != tempCopyStack.func_190916_E()) {
                            tempCopyStack.func_190917_f(itemStack.func_190916_E());
                        }
                        continue Label_0155;
                    }
                    else {
                        ++j;
                    }
                }
                tempCopy.set(compressedIdx, (Object)itemStack.func_77946_l());
                ++compressedIdx;
                hasStuff = true;
            }
        }
        if (!hasStuff && this.hadStuff) {
            this.hadStuff = false;
            for (int i = 0; i < this.getTopItems().size(); ++i) {
                this.getTopItems().set(i, (Object)ItemStack.field_190927_a);
            }
            if (this.field_145850_b != null) {
                final IBlockState iblockstate = this.field_145850_b.func_180495_p(this.field_174879_c);
                this.field_145850_b.func_184138_a(this.field_174879_c, iblockstate, iblockstate, 3);
            }
            return;
        }
        this.hadStuff = true;
        Collections.sort((List<Object>)tempCopy, (Comparator<? super Object>)new Comparator<ItemStack>() {
            @Override
            public int compare(final ItemStack stack1, final ItemStack stack2) {
                if (stack1.func_190926_b()) {
                    return 1;
                }
                if (stack2.func_190926_b()) {
                    return -1;
                }
                return stack2.func_190916_E() - stack1.func_190916_E();
            }
        });
        int p = 0;
        for (final ItemStack element : tempCopy) {
            if (!element.func_190926_b() && element.func_190916_E() > 0) {
                if (p == this.getTopItems().size()) {
                    break;
                }
                this.getTopItems().set(p, (Object)element);
                ++p;
            }
        }
        for (int k = p; k < this.getTopItems().size(); ++k) {
            this.getTopItems().set(k, (Object)ItemStack.field_190927_a);
        }
        if (this.field_145850_b != null) {
            final IBlockState iblockstate2 = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, iblockstate2, iblockstate2, 3);
        }
        this.sendTopStacksPacket();
    }
    
    public String func_70005_c_() {
        return this.func_145818_k_() ? this.customName : this.getType().name();
    }
    
    public boolean func_145818_k_() {
        return this.customName != null && this.customName.length() > 0;
    }
    
    public void func_190575_a(final String name) {
        this.customName = name;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.chestContents = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.func_70302_i_(), (Object)ItemStack.field_190927_a);
        if (compound.func_150297_b("CustomName", 8)) {
            this.customName = compound.func_74779_i("CustomName");
        }
        if (!this.func_184283_b(compound)) {
            ItemStackHelper.func_191283_b(compound, (NonNullList)this.chestContents);
        }
        this.facing = EnumFacing.field_82609_l[compound.func_74771_c("facing")];
        this.sortTopStacks();
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        if (!this.func_184282_c(compound)) {
            ItemStackHelper.func_191282_a(compound, (NonNullList)this.chestContents);
        }
        compound.func_74774_a("facing", (byte)this.facing.ordinal());
        if (this.func_145818_k_()) {
            compound.func_74778_a("CustomName", this.customName);
        }
        return compound;
    }
    
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer player) {
        return this.field_145850_b == null || (this.field_145850_b.func_175625_s(this.field_174879_c) == this && player.func_70092_e(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5) <= 64.0);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && this.numPlayersUsing != 0 && (this.ticksSinceSync + this.field_174879_c.func_177958_n() + this.field_174879_c.func_177956_o() + this.field_174879_c.func_177952_p()) % 200 == 0) {
            this.numPlayersUsing = 0;
            final float f = 5.0f;
            for (final EntityPlayer player : this.field_145850_b.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB((double)(this.field_174879_c.func_177958_n() - f), (double)(this.field_174879_c.func_177956_o() - f), (double)(this.field_174879_c.func_177952_p() - f), (double)(this.field_174879_c.func_177958_n() + 1 + f), (double)(this.field_174879_c.func_177956_o() + 1 + f), (double)(this.field_174879_c.func_177952_p() + 1 + f)))) {
                if (player.field_71070_bA instanceof ContainerIronChest) {
                    ++this.numPlayersUsing;
                }
            }
        }
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K && this.ticksSinceSync < 0) {
            this.field_145850_b.func_175641_c(this.field_174879_c, (Block)IronChestBlocks.ironChestBlock, 3, (this.numPlayersUsing << 3 & 0xF8) | (this.facing.ordinal() & 0x7));
        }
        if (!this.field_145850_b.field_72995_K && this.inventoryTouched) {
            this.inventoryTouched = false;
            this.sortTopStacks();
        }
        ++this.ticksSinceSync;
        this.prevLidAngle = this.lidAngle;
        final float angle = 0.1f;
        if (this.numPlayersUsing > 0 && this.lidAngle == 0.0f) {
            final double x = this.field_174879_c.func_177958_n() + 0.5;
            final double y = this.field_174879_c.func_177956_o() + 0.5;
            final double z = this.field_174879_c.func_177952_p() + 0.5;
            this.field_145850_b.func_184148_a((EntityPlayer)null, x, y, z, SoundEvents.field_187657_V, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
        }
        if ((this.numPlayersUsing == 0 && this.lidAngle > 0.0f) || (this.numPlayersUsing > 0 && this.lidAngle < 1.0f)) {
            final float currentAngle = this.lidAngle;
            if (this.numPlayersUsing > 0) {
                this.lidAngle += angle;
            }
            else {
                this.lidAngle -= angle;
            }
            if (this.lidAngle > 1.0f) {
                this.lidAngle = 1.0f;
            }
            final float maxAngle = 0.5f;
            if (this.lidAngle < maxAngle && currentAngle >= maxAngle) {
                final double x2 = this.field_174879_c.func_177958_n() + 0.5;
                final double y2 = this.field_174879_c.func_177956_o() + 0.5;
                final double z2 = this.field_174879_c.func_177952_p() + 0.5;
                this.field_145850_b.func_184148_a((EntityPlayer)null, x2, y2, z2, SoundEvents.field_187651_T, SoundCategory.BLOCKS, 0.5f, this.field_145850_b.field_73012_v.nextFloat() * 0.1f + 0.9f);
            }
            if (this.lidAngle < 0.0f) {
                this.lidAngle = 0.0f;
            }
        }
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 1) {
            this.numPlayersUsing = type;
        }
        else if (id == 2) {
            this.facing = EnumFacing.field_82609_l[type];
        }
        else if (id == 3) {
            this.facing = EnumFacing.field_82609_l[type & 0x7];
            this.numPlayersUsing = (type & 0xF8) >> 3;
        }
        return super.func_145842_c(id, type);
    }
    
    public void func_174889_b(final EntityPlayer player) {
        if (!player.func_175149_v()) {
            if (this.field_145850_b == null) {
                return;
            }
            if (this.numPlayersUsing < 0) {
                this.numPlayersUsing = 0;
            }
            ++this.numPlayersUsing;
            this.field_145850_b.func_175641_c(this.field_174879_c, (Block)IronChestBlocks.ironChestBlock, 1, this.numPlayersUsing);
            this.field_145850_b.func_175685_c(this.field_174879_c, (Block)IronChestBlocks.ironChestBlock, false);
            this.field_145850_b.func_175685_c(this.field_174879_c.func_177977_b(), (Block)IronChestBlocks.ironChestBlock, false);
        }
    }
    
    public void func_174886_c(final EntityPlayer player) {
        if (!player.func_175149_v()) {
            if (this.field_145850_b == null) {
                return;
            }
            --this.numPlayersUsing;
            this.field_145850_b.func_175641_c(this.field_174879_c, (Block)IronChestBlocks.ironChestBlock, 1, this.numPlayersUsing);
            this.field_145850_b.func_175685_c(this.field_174879_c, (Block)IronChestBlocks.ironChestBlock, false);
            this.field_145850_b.func_175685_c(this.field_174879_c.func_177977_b(), (Block)IronChestBlocks.ironChestBlock, false);
        }
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound compound = new NBTTagCompound();
        if (!this.func_184282_c(compound)) {
            ItemStackHelper.func_191282_a(compound, (NonNullList)this.chestContents);
        }
        compound.func_74774_a("facing", (byte)this.facing.ordinal());
        if (this.func_145818_k_()) {
            compound.func_74778_a("CustomName", this.customName);
        }
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, compound);
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        if (pkt.func_148853_f() == 0) {
            final NBTTagCompound compound = pkt.func_148857_g();
            this.facing = EnumFacing.field_82609_l[compound.func_74771_c("facing")];
        }
    }
    
    public NonNullList<ItemStack> buildItemStackDataList() {
        if (this.getType().isTransparent()) {
            final NonNullList<ItemStack> sortList = (NonNullList<ItemStack>)NonNullList.func_191197_a(this.getTopItems().size(), (Object)ItemStack.field_190927_a);
            int pos = 0;
            for (final ItemStack is : this.topStacks) {
                if (!is.func_190926_b()) {
                    sortList.set(pos, (Object)is);
                }
                else {
                    sortList.set(pos, (Object)ItemStack.field_190927_a);
                }
                ++pos;
            }
            return sortList;
        }
        return (NonNullList<ItemStack>)NonNullList.func_191197_a(this.getTopItems().size(), (Object)ItemStack.field_190927_a);
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return this.getType().acceptsStack(stack);
    }
    
    public void rotateAround() {
        this.setFacing(this.facing.func_176746_e());
        this.field_145850_b.func_175641_c(this.field_174879_c, (Block)IronChestBlocks.ironChestBlock, 2, this.facing.ordinal());
    }
    
    public void wasPlaced(final EntityLivingBase entityliving, final ItemStack stack) {
    }
    
    public void removeAdornments() {
    }
    
    public Container func_174876_a(final InventoryPlayer playerInventory, final EntityPlayer playerIn) {
        this.func_184281_d(playerIn);
        return new ContainerIronChest((IInventory)playerInventory, (IInventory)this, this.chestType, this.chestType.xSize, this.chestType.ySize);
    }
    
    public String func_174875_k() {
        return "IronChest:" + this.getType().name() + "_chest";
    }
    
    public boolean canRenderBreaking() {
        return true;
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound compound = super.func_189517_E_();
        if (!this.func_184282_c(compound)) {
            ItemStackHelper.func_191282_a(compound, (NonNullList)this.chestContents);
        }
        compound.func_74774_a("facing", (byte)this.facing.ordinal());
        if (this.func_145818_k_()) {
            compound.func_74778_a("CustomName", this.customName);
        }
        return compound;
    }
    
    public NonNullList<ItemStack> func_190576_q() {
        return this.chestContents;
    }
    
    public NonNullList<ItemStack> getTopItems() {
        return this.topStacks;
    }
    
    public boolean func_191420_l() {
        for (final ItemStack itemstack : this.chestContents) {
            if (!itemstack.func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    protected void sendTopStacksPacket() {
        final NonNullList<ItemStack> stacks = this.buildItemStackDataList();
        IronChest.packetHandler.sendToAllAround((IMessage)new MessageCrystalChestSync(this, stacks), new NetworkRegistry.TargetPoint(this.field_145850_b.field_73011_w.getDimension(), (double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p(), 128.0));
    }
    
    public void receiveMessageFromServer(final NonNullList<ItemStack> topStacks) {
        this.topStacks = topStacks;
    }
    
    public static void registerFixesChest(final DataFixer fixer) {
        fixer.func_188258_a(FixTypes.BLOCK_ENTITY, (IDataWalker)new ItemStackDataLists((Class)TileEntityIronChest.class, new String[] { "Items" }));
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    protected IItemHandler createUnSidedHandler() {
        return (IItemHandler)new InvWrapper((IInventory)this);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)((this.itemHandler == null) ? (this.itemHandler = this.createUnSidedHandler()) : this.itemHandler);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
