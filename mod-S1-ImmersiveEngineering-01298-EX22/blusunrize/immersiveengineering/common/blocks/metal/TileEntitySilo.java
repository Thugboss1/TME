// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDecoration;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;

public class TileEntitySilo extends TileEntityMultiblockPart<TileEntitySilo> implements IEBlockInterfaces.IComparatorOverride
{
    public ItemStack identStack;
    public int storageAmount;
    static int maxStorage;
    boolean lockItem;
    private int[] oldComps;
    private int masterCompOld;
    private boolean forceUpdate;
    private static final int[] size;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    IItemHandler insertionHandler;
    
    public TileEntitySilo() {
        super(TileEntitySilo.size);
        this.identStack = ItemStack.field_190927_a;
        this.storageAmount = 0;
        this.lockItem = false;
        this.oldComps = new int[6];
        this.forceUpdate = false;
        this.insertionHandler = (IItemHandler)new SiloInventoryHandler(this);
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.field_174879_c == 4 && !this.field_145850_b.field_72995_K && !this.identStack.func_190926_b() && this.storageAmount > 0 && this.field_145850_b.func_175687_A(this.func_174877_v()) > 0 && this.field_145850_b.func_82737_E() % 8L == 0L) {
            this.updateComparatorValuesPart1();
            for (final EnumFacing f : EnumFacing.values()) {
                if (f != EnumFacing.UP) {
                    final TileEntity inventory = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(f));
                    ItemStack stack = Utils.copyStackWithAmount(this.identStack, 1);
                    stack = Utils.insertStackIntoInventory(inventory, stack, f.func_176734_d());
                    if (stack.func_190926_b()) {
                        --this.storageAmount;
                        if (this.storageAmount <= 0) {
                            this.identStack = ItemStack.field_190927_a;
                        }
                        this.func_70296_d();
                        this.markContainingBlockForUpdate(null);
                        if (this.storageAmount <= 0) {
                            break;
                        }
                    }
                }
            }
            this.updateComparatorValuesPart2();
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        if (nbt.func_74764_b("identStack")) {
            final NBTTagCompound t = nbt.func_74775_l("identStack");
            this.identStack = new ItemStack(t);
        }
        else {
            this.identStack = ItemStack.field_190927_a;
        }
        this.storageAmount = nbt.func_74762_e("storageAmount");
        this.lockItem = nbt.func_74767_n("lockItem");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        if (!this.identStack.func_190926_b()) {
            final NBTTagCompound t = this.identStack.func_77955_b(new NBTTagCompound());
            nbt.func_74782_a("identStack", (NBTBase)t);
        }
        nbt.func_74768_a("storageAmount", this.storageAmount);
        nbt.func_74757_a("lockItem", this.lockItem);
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resources) {
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
    }
    
    public float[] getBlockBounds() {
        if (this.field_174879_c == 0 || this.field_174879_c == 2 || this.field_174879_c == 6 || this.field_174879_c == 8) {
            final float xMin = ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c > 2 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 3 == 2 ^ this.facing == EnumFacing.SOUTH)) ? 0.75f : 0.0f;
            final float xMax = ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c < 3 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c % 3 == 0 ^ this.facing == EnumFacing.SOUTH)) ? 0.25f : 1.0f;
            final float zMin = ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 3 == 2 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c < 3 ^ this.facing == EnumFacing.SOUTH)) ? 0.75f : 0.0f;
            final float zMax = ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? (this.field_174879_c % 3 == 0 ^ this.facing == EnumFacing.EAST) : (this.field_174879_c > 2 ^ this.facing == EnumFacing.SOUTH)) ? 0.25f : 1.0f;
            return new float[] { xMin, 0.0f, zMin, xMax, 1.0f, zMax };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    @Override
    public ItemStack getOriginalBlock() {
        return (this.field_174879_c == 0 || this.field_174879_c == 2 || this.field_174879_c == 6 || this.field_174879_c == 8) ? new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.FENCE.getMeta()) : new ItemStack((Block)IEContent.blockSheetmetal, 1, BlockTypes_MetalsAll.IRON.getMeta());
    }
    
    @Override
    public BlockPos getOrigin() {
        return this.func_174877_v().func_177982_a(-this.offset[0], -this.offset[1], -this.offset[2]).func_177972_a(this.facing.func_176735_f()).func_177972_a(this.facing.func_176734_d());
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderAABB == null) {
            if (this.field_174879_c == 4) {
                this.renderAABB = new AxisAlignedBB(this.func_174877_v().func_177982_a(-1, 0, -1), this.func_174877_v().func_177982_a(2, 7, 2));
            }
            else {
                this.renderAABB = new AxisAlignedBB(this.func_174877_v(), this.func_174877_v());
            }
        }
        return this.renderAABB;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return ((this.field_174879_c == 4 || this.field_174879_c == 58) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if ((this.field_174879_c == 4 || this.field_174879_c == 58) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.insertionHandler;
        }
        return super.getCapability(capability, facing);
    }
    
    @Override
    public int getComparatorInputOverride() {
        if (this.field_174879_c == 4) {
            return 15 * this.storageAmount / TileEntitySilo.maxStorage;
        }
        final TileEntitySilo master = this.master();
        if (this.offset[1] >= 1 && this.offset[1] <= 6 && master != null) {
            final int layer = this.offset[1] - 1;
            final int vol = TileEntitySilo.maxStorage / 6;
            final int filled = master.storageAmount - layer * vol;
            final int ret = Math.min(15, Math.max(0, 15 * filled / vol));
            return ret;
        }
        return 0;
    }
    
    private void updateComparatorValuesPart1() {
        final int vol = TileEntitySilo.maxStorage / 6;
        for (int i = 0; i < 6; ++i) {
            final int filled = this.storageAmount - i * vol;
            this.oldComps[i] = Math.min(15, Math.max(15 * filled / vol, 0));
        }
        this.masterCompOld = 15 * this.storageAmount / TileEntitySilo.maxStorage;
    }
    
    private void updateComparatorValuesPart2() {
        final int vol = TileEntitySilo.maxStorage / 6;
        if (15 * this.storageAmount / TileEntitySilo.maxStorage != this.masterCompOld) {
            this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), true);
        }
        for (int i = 0; i < 6; ++i) {
            final int filled = this.storageAmount - i * vol;
            final int now = Math.min(15, Math.max(15 * filled / vol, 0));
            if (now != this.oldComps[i]) {
                for (int x = -1; x <= 1; ++x) {
                    for (int z = -1; z <= 1; ++z) {
                        final BlockPos pos = this.func_174877_v().func_177982_a(-this.offset[0] + x, -this.offset[1] + i + 1, -this.offset[2] + z);
                        this.field_145850_b.func_175685_c(pos, this.field_145850_b.func_180495_p(pos).func_177230_c(), true);
                    }
                }
            }
        }
    }
    
    static {
        TileEntitySilo.maxStorage = 41472;
        size = new int[] { 7, 3, 3 };
    }
    
    public static class SiloInventoryHandler implements IItemHandler
    {
        TileEntitySilo silo;
        
        public SiloInventoryHandler(final TileEntitySilo silo) {
            this.silo = silo;
        }
        
        public int getSlots() {
            return 2;
        }
        
        public ItemStack getStackInSlot(final int slot) {
            if (slot == 0) {
                return ItemStack.field_190927_a;
            }
            final int maxSize = Math.min(this.silo.storageAmount, this.silo.identStack.func_77976_d());
            return ApiUtils.copyStackWithAmount(this.silo.identStack, maxSize);
        }
        
        public ItemStack insertItem(final int slot, ItemStack stack, final boolean simulate) {
            stack = stack.func_77946_l();
            final TileEntitySilo silo = this.silo.master();
            final int space = TileEntitySilo.maxStorage - silo.storageAmount;
            if (slot != 0 || space < 1 || stack.func_190926_b() || (!silo.identStack.func_190926_b() && !ItemHandlerHelper.canItemStacksStack(silo.identStack, stack))) {
                return stack;
            }
            final int accepted = Math.min(space, stack.func_190916_E());
            if (!simulate) {
                silo.updateComparatorValuesPart1();
                final TileEntitySilo tileEntitySilo = silo;
                tileEntitySilo.storageAmount += accepted;
                if (silo.identStack.func_190926_b()) {
                    silo.identStack = stack.func_77946_l();
                }
                silo.func_70296_d();
                silo.markContainingBlockForUpdate(null);
                silo.updateComparatorValuesPart2();
            }
            stack.func_190918_g(accepted);
            if (stack.func_190916_E() < 1) {
                stack = ItemStack.field_190927_a;
            }
            return stack;
        }
        
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            final TileEntitySilo silo = this.silo.master();
            if (slot != 1 || silo.storageAmount < 1 || amount < 1 || silo.identStack.func_190926_b()) {
                return ItemStack.field_190927_a;
            }
            ItemStack out;
            if (silo.storageAmount >= amount) {
                out = Utils.copyStackWithAmount(silo.identStack, amount);
            }
            else {
                out = Utils.copyStackWithAmount(silo.identStack, silo.storageAmount);
            }
            if (!simulate) {
                silo.updateComparatorValuesPart1();
                final TileEntitySilo tileEntitySilo = silo;
                tileEntitySilo.storageAmount -= out.func_190916_E();
                if (silo.storageAmount <= 0 && !silo.lockItem) {
                    silo.identStack = ItemStack.field_190927_a;
                }
                silo.func_70296_d();
                silo.markContainingBlockForUpdate(null);
                silo.updateComparatorValuesPart2();
            }
            return out;
        }
        
        public int getSlotLimit(final int slot) {
            return 64;
        }
    }
}
