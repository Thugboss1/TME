// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import com.rwtema.extrautils2.utils.helpers.NullHelper;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.Item;
import java.util.Optional;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.network.NetworkManager;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.IItemFluidHandlerCompat;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import com.rwtema.extrautils2.gui.backend.IDynamicHandler;
import net.minecraft.util.EnumHand;
import java.util.Set;
import com.rwtema.extrautils2.backend.entries.BlockEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.IItemHandler;
import com.rwtema.extrautils2.itemhandler.InventoryHelper;
import net.minecraft.block.Block;
import javax.annotation.OverridingMethodsMustInvokeSuper;
import org.apache.commons.lang3.Validate;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import com.rwtema.extrautils2.utils.datastructures.NBTSerializable;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import com.rwtema.extrautils2.backend.IMetaProperty;
import net.minecraft.block.properties.IProperty;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.DimensionManager;
import javax.annotation.Nullable;
import net.minecraftforge.common.util.INBTSerializable;
import java.util.HashMap;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraft.tileentity.TileEntity;

public abstract class XUTile extends TileEntity
{
    XUBlock xuBlock;
    XUBlockState state;
    @Nullable
    private HashMap<String, INBTSerializable> nbtHandlers;
    
    public static boolean isLoaded(final TileEntity tile) {
        final World world;
        if (!tile.func_145837_r() && (world = tile.func_145831_w()) != null && tile.func_174877_v() != null) {
            if (DimensionManager.getWorld(world.field_73011_w.getDimension()) != world) {
                return false;
            }
            if (world.func_175667_e(tile.func_174877_v())) {
                final Chunk chunk = world.func_175726_f(tile.func_174877_v());
                if (chunk == null) {
                    return false;
                }
                if (chunk.func_177424_a(tile.func_174877_v(), Chunk.EnumCreateEntityType.CHECK) == tile) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static <T extends TileEntity> List<T> searchAABBForTiles(final World world, final AxisAlignedBB area, final Class<T> tileClazz, final boolean firstOnly, List<T> list) {
        final int x0 = (int)Math.floor(area.field_72340_a) >> 4;
        final int x2 = (int)Math.ceil(area.field_72336_d) >> 4;
        final int z0 = (int)Math.floor(area.field_72339_c) >> 4;
        final int z2 = (int)Math.ceil(area.field_72334_f) >> 4;
        if (list == null) {
            list = Lists.newArrayList();
        }
        for (int x3 = x0; x3 <= x2; ++x3) {
            for (int z3 = z0; z3 <= z2; ++z3) {
                final Chunk chunk = world.func_72964_e(x3, z3);
                for (final Map.Entry<BlockPos, TileEntity> entry : chunk.func_177434_r().entrySet()) {
                    final BlockPos pos = entry.getKey();
                    if (tileClazz == entry.getValue().getClass() && area.func_72318_a(new Vec3d(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5))) {
                        list.add((T)entry.getValue());
                        if (firstOnly) {
                            return list;
                        }
                        continue;
                    }
                }
            }
        }
        return list;
    }
    
    public static EnumFacing getSafeFacing(final int i) {
        if (i == 6) {
            return null;
        }
        return EnumFacing.values()[i];
    }
    
    public static int getSafeOrdinal(@Nullable final EnumFacing facing) {
        return (facing == null) ? 6 : facing.ordinal();
    }
    
    public final boolean equals(final Object obj) {
        return super.equals(obj);
    }
    
    public final int hashCode() {
        return super.hashCode();
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newState) {
        if (oldState.func_177230_c() != newState.func_177230_c()) {
            return true;
        }
        if (oldState == newState) {
            return false;
        }
        final Collection<IProperty<?>> newStatePropertyNames = newState.func_177227_a();
        for (final IProperty<?> prop : oldState.func_177227_a()) {
            if (prop instanceof IMetaProperty) {
                continue;
            }
            if (!newStatePropertyNames.contains(prop)) {
                return true;
            }
            if (!prop.func_177701_a().equals("facing") && !prop.func_177701_a().equals("rotation") && !oldState.func_177229_b((IProperty)prop).equals(newState.func_177229_b((IProperty)prop))) {
                return true;
            }
        }
        return false;
    }
    
    protected <T extends INBTSerializable> T registerNBT(final String key, final T t) {
        if (this.nbtHandlers == null) {
            this.nbtHandlers = new HashMap<String, INBTSerializable>();
        }
        this.nbtHandlers.put(key, t);
        return t;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        if (this.nbtHandlers != null) {
            final Map<String, INBTSerializable> nbtHandlers = this.nbtHandlers;
            NBTSerializable.loadData(compound, nbtHandlers);
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        if (this.nbtHandlers != null) {
            NBTSerializable.saveData(compound, this.nbtHandlers);
        }
        return compound;
    }
    
    public boolean isLoaded() {
        return isLoaded(this);
    }
    
    @OverridingMethodsMustInvokeSuper
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        if (StackHelper.isNonNull(stack) && stack.func_77942_o()) {
            final NBTTagCompound tagCompound = (NBTTagCompound)Validate.notNull((Object)stack.func_77978_p());
            this.loadSaveInfo(tagCompound);
        }
    }
    
    public void onNeighborBlockChange(final World worldIn, final BlockPos pos, final IBlockState state, final Block neighborBlock) {
    }
    
    public void breakBlock(final World worldIn, final BlockPos pos, final IBlockState state) {
        final Iterable<ItemStack> itemHandler = this.getDropHandler();
        if (itemHandler != null) {
            InventoryHelper.dropAll(worldIn, pos, itemHandler);
        }
    }
    
    protected Iterable<ItemStack> getDropHandler() {
        final IItemHandler itemHandler = this.getItemHandler(null);
        if (itemHandler == null) {
            return null;
        }
        return InventoryHelper.getItemHandlerIterator(itemHandler);
    }
    
    public boolean harvestBlock(final World worldIn, final EntityPlayer player, final BlockPos pos, final XUBlock xuBlock, final IBlockState state) {
        return false;
    }
    
    public void func_145836_u() {
        super.func_145836_u();
        this.xuBlock = null;
        this.state = null;
    }
    
    public XUBlockState getBlockState() {
        if (this.state == null) {
            final IBlockState blockState = this.field_145850_b.func_180495_p(this.field_174879_c);
            final XUBlock xuBlock = BlockEntry.tileToBlockMap.get(this.getClass());
            final Set<Block> xuBlocks = BlockEntry.tileToBlocksMap.get((Object)this.getClass());
            if (blockState instanceof XUBlockState && xuBlocks.contains(blockState.func_177230_c())) {
                this.state = (XUBlockState)blockState;
            }
            else {
                if (xuBlock != null) {
                    this.state = (XUBlockState)xuBlock.func_176223_P();
                    this.field_145850_b.func_184138_a(this.field_174879_c, (IBlockState)this.state, (IBlockState)this.state, 0);
                }
                this.func_145843_s();
            }
        }
        return this.state;
    }
    
    public XUBlock getXUBlock() {
        if (this.xuBlock == null) {
            this.xuBlock = (XUBlock)this.getBlockState().func_177230_c();
        }
        return this.xuBlock;
    }
    
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (this.handleFluids(worldIn, playerIn, hand, heldItem, side)) {
            return true;
        }
        if (this instanceof IDynamicHandler) {
            if (!worldIn.field_72995_K) {
                this.openGUI(playerIn);
            }
            return true;
        }
        return false;
    }
    
    public boolean handleFluids(final World worldIn, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side) {
        final IFluidHandler handler = this.getFluidHandler(side);
        if (handler == null) {
            return false;
        }
        if (FluidUtil.getFluidHandler(heldItem) != null) {
            if (worldIn.field_72995_K) {
                return true;
            }
            if (this.attemptDrain(playerIn, hand, heldItem, handler) || this.attemptFill(playerIn, hand, heldItem, handler)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean attemptFill(final EntityPlayer playerIn, final EnumHand hand, ItemStack heldItem, final IFluidHandler handler) {
        ItemStack copy = heldItem.func_77946_l();
        StackHelper.setStackSize(copy, 1);
        IItemFluidHandlerCompat container = IItemFluidHandlerCompat.getFluidHandler(copy);
        if (container == null) {
            return false;
        }
        final FluidStack drain = container.drain(1000, false);
        if (drain == null) {
            return false;
        }
        final int fill = handler.fill(drain, false);
        if (fill == 0) {
            return false;
        }
        copy = heldItem.func_77979_a(1);
        container = IItemFluidHandlerCompat.getFluidHandler(copy);
        if (container != null) {
            handler.fill(container.drain(fill, true), true);
            copy = container.getModifiedStack();
        }
        if (StackHelper.getStacksize(copy) != 0) {
            if (StackHelper.isEmpty(heldItem)) {
                heldItem = copy;
                playerIn.func_184611_a(hand, heldItem);
            }
            else if (ItemHandlerHelper.canItemStacksStack(copy, heldItem)) {
                StackHelper.increase(heldItem);
                playerIn.func_184611_a(hand, heldItem);
            }
            else {
                playerIn.field_71071_by.func_70441_a(copy);
            }
        }
        return true;
    }
    
    public boolean attemptDrain(final EntityPlayer playerIn, final EnumHand hand, ItemStack heldItem, final IFluidHandler handler) {
        ItemStack copy = heldItem.func_77946_l();
        StackHelper.setStackSize(copy, 1);
        IItemFluidHandlerCompat container = IItemFluidHandlerCompat.getFluidHandler(copy);
        if (container == null) {
            return false;
        }
        final FluidStack toDrain = handler.drain(1000, false);
        if (toDrain == null) {
            return false;
        }
        final int fill = container.fill(toDrain, false);
        if (fill == 0) {
            return false;
        }
        copy = heldItem.func_77979_a(1);
        container = IItemFluidHandlerCompat.getFluidHandler(copy);
        if (container != null) {
            container.fill(handler.drain(fill, true), true);
            copy = container.getModifiedStack();
        }
        if (StackHelper.getStacksize(copy) != 0) {
            if (StackHelper.isEmpty(heldItem)) {
                heldItem = copy;
                playerIn.func_184611_a(hand, heldItem);
            }
            else if (ItemHandlerHelper.canItemStacksStack(copy, heldItem)) {
                StackHelper.increase(heldItem);
                playerIn.func_184611_a(hand, heldItem);
            }
            else {
                playerIn.field_71071_by.func_70441_a(copy);
            }
        }
        return true;
    }
    
    public void openGUI(final EntityPlayer player) {
        this.openGUI(player, 0);
    }
    
    public void openGUI(final EntityPlayer player, final int modGuiId) {
        player.openGui((Object)ExtraUtils2.instance, modGuiId, this.field_145850_b, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p());
    }
    
    public IItemHandler getItemHandler(final EnumFacing facing) {
        return null;
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (CapabilityItemHandler.ITEM_HANDLER_CAPABILITY == capability) {
            final IItemHandler handler = this.getItemHandler(facing);
            if (handler != null) {
                return (T)handler;
            }
        }
        if (CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY == capability) {
            final IFluidHandler handler2 = this.getFluidHandler(facing);
            if (handler2 != null) {
                return (T)handler2;
            }
        }
        if (CapabilityEnergy.ENERGY == capability) {
            final IEnergyStorage handler3 = this.getEnergyHandler(facing);
            if (handler3 != null) {
                return (T)handler3;
            }
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    @Nullable
    public IFluidHandler getFluidHandler(final EnumFacing facing) {
        return null;
    }
    
    @Nullable
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return null;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return this.getCapability(capability, facing) != null;
    }
    
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
    }
    
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
    }
    
    @Nullable
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, -1, this.func_189517_E_());
    }
    
    public final void handleUpdateTag(@Nonnull final NBTTagCompound tag) {
        super.func_145839_a(tag);
        if (tag.func_150297_b("a", 7)) {
            this.handleDescriptionPacket(new XUPacketBuffer(Unpooled.wrappedBuffer(tag.func_74770_j("a"))));
        }
    }
    
    @Nonnull
    public final NBTTagCompound func_189517_E_() {
        final ByteBuf buffer = Unpooled.buffer();
        this.addToDescriptionPacket(new XUPacketBuffer(buffer));
        final int readableBytes = buffer.readableBytes();
        if (readableBytes == 0) {
            return super.func_189517_E_();
        }
        final byte[] b = new byte[readableBytes];
        buffer.readBytes(b);
        final NBTTagCompound tags = super.func_189517_E_();
        tags.func_74773_a("a", b);
        return tags;
    }
    
    public final void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        final NBTTagCompound nbtCompound = pkt.func_148857_g();
        this.handleUpdateTag(nbtCompound);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderBakedModel(final IBlockAccess world, final IVertexBuffer renderer, final BlockRendererDispatcher blockRenderer, final IBakedModel model) {
        blockRenderer.func_175019_b().func_178267_a(world, model, (IBlockState)this.getBlockState(), this.func_174877_v(), CompatClientHelper.unwrap(renderer), false);
    }
    
    public void markForUpdate() {
        if (this.field_145850_b == null || this.field_174879_c == null) {
            return;
        }
        final XUBlockState state = this.getBlockState();
        this.field_145850_b.func_184138_a(this.field_174879_c, (IBlockState)state, (IBlockState)state, 0);
    }
    
    public Optional<ItemStack> getPickBlock(final EntityPlayer player, @Nullable final RayTraceResult target) {
        final NBTTagCompound saveInfo = this.getSaveInfo();
        if (saveInfo != null) {
            final Item item = Item.func_150898_a((Block)this.getXUBlock().xuBlockState.mainBlock);
            if (item != null) {
                final ItemStack stack = new ItemStack(item, 1, this.getXUBlock().func_180651_a((IBlockState)this.state));
                stack.func_77982_d(saveInfo);
                return Optional.of(stack);
            }
        }
        return null;
    }
    
    public boolean hasComparatorLevels() {
        return false;
    }
    
    public int getComparatorLevel() {
        throw new IllegalStateException();
    }
    
    public void func_70296_d() {
        super.func_70296_d();
    }
    
    @Nullable
    public NBTTagCompound getSaveInfo() {
        return null;
    }
    
    public void loadSaveInfo(@Nonnull final NBTTagCompound tag) {
    }
    
    public NBTTagCompound saveRegisteredNBT(final NBTTagCompound tag, final String... data) {
        if (this.nbtHandlers == null) {
            throw new IllegalStateException();
        }
        for (final String key : data) {
            final NBTBase value = this.nbtHandlers.get(key).serializeNBT();
            tag.func_74782_a(key, value);
        }
        return tag;
    }
    
    public void loadRegisteredNBT(final NBTTagCompound compound, final String... data) {
        if (this.nbtHandlers == null) {
            throw new IllegalStateException();
        }
        for (final String key : data) {
            final NBTBase tag = compound.func_74781_a(key);
            if (NullHelper.nullable(tag) != null) {
                ((INBTSerializable)Validate.notNull((Object)this.nbtHandlers.get(key))).deserializeNBT(tag);
            }
        }
    }
}
