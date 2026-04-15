// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDecoration;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;

public class TileEntitySheetmetalTank extends TileEntityMultiblockPart<TileEntitySheetmetalTank> implements IEBlockInterfaces.IBlockOverlayText, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IComparatorOverride
{
    public FluidTank tank;
    private int[] oldComps;
    private int masterCompOld;
    private static final int[] size;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    
    public TileEntitySheetmetalTank() {
        super(TileEntitySheetmetalTank.size);
        this.tank = new FluidTank(512000);
        this.oldComps = new int[4];
    }
    
    @Override
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (Utils.isFluidRelatedItemStack(player.func_184586_b(EnumHand.MAIN_HAND))) {
            final TileEntitySheetmetalTank master = this.master();
            final FluidStack fs = (master != null) ? master.tank.getFluid() : this.tank.getFluid();
            String s = null;
            if (fs != null) {
                s = fs.getLocalizedName() + ": " + fs.amount + "mB";
            }
            else {
                s = I18n.func_135052_a("gui.immersiveengineering.empty", new Object[0]);
            }
            return new String[] { s };
        }
        return null;
    }
    
    @Override
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
    
    public void func_73660_a() {
        ApiUtils.checkForNeedlessTicking(this);
        if (this.field_174879_c == 4 && !this.field_145850_b.field_72995_K && this.field_145850_b.func_175687_A(this.func_174877_v()) > 0) {
            for (int i = 0; i < 6; ++i) {
                if (i != 1 && this.tank.getFluidAmount() > 0) {
                    final EnumFacing f = EnumFacing.func_82600_a(i);
                    final int outSize = Math.min(144, this.tank.getFluidAmount());
                    final FluidStack out = Utils.copyFluidStackWithAmount(this.tank.getFluid(), outSize, false);
                    final BlockPos outputPos = this.func_174877_v().func_177972_a(f);
                    final IFluidHandler output = FluidUtil.getFluidHandler(this.field_145850_b, outputPos, f.func_176734_d());
                    if (output != null) {
                        final int accepted = output.fill(out, false);
                        if (accepted > 0) {
                            final int drained = output.fill(Utils.copyFluidStackWithAmount(out, Math.min(out.amount, accepted), false), true);
                            this.tank.drain(drained, true);
                            this.markContainingBlockForUpdate(null);
                            this.updateComparatorValuesPart2();
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        nbt.func_74782_a("tank", (NBTBase)tankTag);
    }
    
    public float[] getBlockBounds() {
        if (this.field_174879_c == 9) {
            return new float[] { 0.375f, 0.0f, 0.375f, 0.625f, 1.0f, 0.625f };
        }
        if (this.field_174879_c == 0 || this.field_174879_c == 2 || this.field_174879_c == 6 || this.field_174879_c == 8) {
            return new float[] { 0.375f, 0.0f, 0.375f, 0.625f, 1.0f, 0.625f };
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
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        final TileEntitySheetmetalTank master = this.master();
        if (master != null && (this.field_174879_c == 4 || this.field_174879_c == 40)) {
            return (IFluidTank[])new FluidTank[] { master.tank };
        }
        return (IFluidTank[])new FluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resource) {
        return this.field_174879_c == 4 || this.field_174879_c == 40;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return this.field_174879_c == 4;
    }
    
    @Override
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        final TileEntitySheetmetalTank master = this.master();
        if (master != null && FluidUtil.interactWithFluidHandler(player, hand, (IFluidHandler)master.tank)) {
            this.updateMasterBlock(null, true);
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.renderAABB == null) {
            if (this.field_174879_c == 4) {
                this.renderAABB = new AxisAlignedBB(this.func_174877_v().func_177982_a(-1, 0, -1), this.func_174877_v().func_177982_a(2, 5, 2));
            }
            else {
                this.renderAABB = new AxisAlignedBB(this.func_174877_v(), this.func_174877_v());
            }
        }
        return this.renderAABB;
    }
    
    @Override
    public int getComparatorInputOverride() {
        if (this.field_174879_c == 4) {
            return 15 * this.tank.getFluidAmount() / this.tank.getCapacity();
        }
        final TileEntitySheetmetalTank master = this.master();
        if (this.offset[1] >= 1 && this.offset[1] <= 4 && master != null) {
            final FluidTank t = master.tank;
            final int layer = this.offset[1] - 1;
            final int vol = t.getCapacity() / 4;
            final int filled = t.getFluidAmount() - layer * vol;
            final int ret = Math.min(15, Math.max(0, 15 * filled / vol));
            return ret;
        }
        return 0;
    }
    
    private void updateComparatorValuesPart1() {
        final int vol = this.tank.getCapacity() / 4;
        for (int i = 0; i < 4; ++i) {
            final int filled = this.tank.getFluidAmount() - i * vol;
            this.oldComps[i] = Math.min(15, Math.max(15 * filled / vol, 0));
        }
        this.masterCompOld = 15 * this.tank.getFluidAmount() / this.tank.getCapacity();
    }
    
    private void updateComparatorValuesPart2() {
        final int vol = this.tank.getCapacity() / 6;
        if (15 * this.tank.getFluidAmount() / this.tank.getCapacity() != this.masterCompOld) {
            this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), true);
        }
        for (int i = 0; i < 4; ++i) {
            final int filled = this.tank.getFluidAmount() - i * vol;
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
        size = new int[] { 5, 3, 3 };
    }
}
