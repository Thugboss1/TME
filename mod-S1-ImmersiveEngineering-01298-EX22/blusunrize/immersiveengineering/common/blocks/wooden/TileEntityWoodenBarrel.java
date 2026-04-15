// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.util.ChatUtils;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.ITextComponent;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMetalBarrel;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidTank;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityWoodenBarrel extends TileEntityIEBase implements ITickable, IEBlockInterfaces.IBlockOverlayText, IEBlockInterfaces.IConfigurableSides, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.ITileDrop, IEBlockInterfaces.IComparatorOverride
{
    public int[] sideConfig;
    public FluidTank tank;
    public static final int IGNITION_TEMPERATURE = 573;
    SidedFluidHandler[] sidedFluidHandler;
    SidedFluidHandler nullsideFluidHandler;
    
    public TileEntityWoodenBarrel() {
        this.sideConfig = new int[] { 1, 0 };
        this.tank = new FluidTank(12000);
        this.sidedFluidHandler = new SidedFluidHandler[] { new SidedFluidHandler(this, EnumFacing.DOWN), new SidedFluidHandler(this, EnumFacing.UP) };
        this.nullsideFluidHandler = new SidedFluidHandler(this, null);
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        boolean update = false;
        for (int i = 0; i < 2; ++i) {
            if (this.tank.getFluidAmount() > 0 && this.sideConfig[i] == 1) {
                final EnumFacing f = EnumFacing.func_82600_a(i);
                final int out = Math.min(40, this.tank.getFluidAmount());
                final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177972_a(f));
                if (te != null && te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, f.func_176734_d())) {
                    final IFluidHandler handler = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, f.func_176734_d());
                    final int accepted = handler.fill(Utils.copyFluidStackWithAmount(this.tank.getFluid(), out, false), false);
                    final FluidStack drained = this.tank.drain(accepted, true);
                    if (drained != null) {
                        handler.fill(drained, true);
                        update = true;
                    }
                }
            }
        }
        if (update) {
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
        }
    }
    
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (Utils.isFluidRelatedItemStack(player.func_184586_b(EnumHand.MAIN_HAND))) {
            String s = null;
            if (this.tank.getFluid() != null) {
                s = this.tank.getFluid().getLocalizedName() + ": " + this.tank.getFluidAmount() + "mB";
            }
            else {
                s = I18n.func_135052_a("gui.immersiveengineering.empty", new Object[0]);
            }
            return new String[] { s };
        }
        if (hammer && Config.IEConfig.colourblindSupport && mop.field_178784_b.func_176740_k() == EnumFacing.Axis.Y) {
            final int i = this.sideConfig[Math.min(this.sideConfig.length - 1, mop.field_178784_b.ordinal())];
            final int j = this.sideConfig[Math.min(this.sideConfig.length - 1, mop.field_178784_b.func_176734_d().ordinal())];
            return new String[] { I18n.func_135052_a("desc.immersiveengineering.info.blockSide.facing", new Object[0]) + ": " + I18n.func_135052_a("desc.immersiveengineering.info.blockSide.connectFluid." + i, new Object[0]), I18n.func_135052_a("desc.immersiveengineering.info.blockSide.opposite", new Object[0]) + ": " + I18n.func_135052_a("desc.immersiveengineering.info.blockSide.connectFluid." + j, new Object[0]) };
        }
        return null;
    }
    
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.sideConfig = nbt.func_74759_k("sideConfig");
        if (this.sideConfig == null || this.sideConfig.length < 2) {
            this.sideConfig = new int[] { -1, 0 };
        }
        this.readTank(nbt);
    }
    
    public void readTank(final NBTTagCompound nbt) {
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74783_a("sideConfig", this.sideConfig);
        this.writeTank(nbt, false);
    }
    
    public void writeTank(final NBTTagCompound nbt, final boolean toItem) {
        final boolean write = this.tank.getFluidAmount() > 0;
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        if (!toItem || write) {
            nbt.func_74782_a("tank", (NBTBase)tankTag);
        }
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && (facing == null || facing.func_176740_k() == EnumFacing.Axis.Y)) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && (facing == null || facing.func_176740_k() == EnumFacing.Axis.Y)) {
            return (T)((facing == null) ? this.nullsideFluidHandler : this.sidedFluidHandler[facing.ordinal()]);
        }
        return super.getCapability(capability, facing);
    }
    
    public boolean isFluidValid(final FluidStack fluid) {
        return fluid != null && fluid.getFluid() != null && fluid.getFluid().getTemperature(fluid) < 573 && !fluid.getFluid().isGaseous(fluid);
    }
    
    public IEEnums.SideConfig getSideConfig(final int side) {
        if (side > 1) {
            return IEEnums.SideConfig.NONE;
        }
        return IEEnums.SideConfig.values()[this.sideConfig[side] + 1];
    }
    
    public boolean toggleSide(final int side, final EntityPlayer p) {
        if (side != 0 && side != 1) {
            return false;
        }
        final int[] sideConfig = this.sideConfig;
        ++sideConfig[side];
        if (this.sideConfig[side] > 1) {
            this.sideConfig[side] = -1;
        }
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 0, 0);
        return true;
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 0) {
            this.markContainingBlockForUpdate(null);
            return true;
        }
        return false;
    }
    
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        final FluidStack f = FluidUtil.getFluidContained(heldItem);
        final boolean metal = this instanceof TileEntityMetalBarrel;
        if (f != null) {
            if (!metal && f.getFluid().isGaseous(f)) {
                ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.noGasAllowed", new Object[0]));
                return true;
            }
            if (!metal && f.getFluid().getTemperature(f) >= 573) {
                ChatUtils.sendServerNoSpamMessages(player, (ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.tooHot", new Object[0]));
                return true;
            }
        }
        if (FluidUtil.interactWithFluidHandler(player, hand, (IFluidHandler)this.tank)) {
            this.func_70296_d();
            this.markContainingBlockForUpdate(null);
            return true;
        }
        return false;
    }
    
    public ItemStack getTileDrop(final EntityPlayer player, final IBlockState state) {
        final ItemStack stack = new ItemStack(state.func_177230_c(), 1, state.func_177230_c().func_176201_c(state));
        final NBTTagCompound tag = new NBTTagCompound();
        this.writeTank(tag, true);
        if (!tag.func_82582_d()) {
            stack.func_77982_d(tag);
        }
        return stack;
    }
    
    public void readOnPlacement(final EntityLivingBase placer, final ItemStack stack) {
        if (stack.func_77942_o()) {
            this.readTank(stack.func_77978_p());
        }
    }
    
    public int getComparatorInputOverride() {
        return (int)(15.0f * (this.tank.getFluidAmount() / (float)this.tank.getCapacity()));
    }
    
    static class SidedFluidHandler implements IFluidHandler
    {
        TileEntityWoodenBarrel barrel;
        EnumFacing facing;
        
        SidedFluidHandler(final TileEntityWoodenBarrel barrel, final EnumFacing facing) {
            this.barrel = barrel;
            this.facing = facing;
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            if (resource == null || (this.facing != null && this.barrel.sideConfig[this.facing.ordinal()] != 0) || !this.barrel.isFluidValid(resource)) {
                return 0;
            }
            final int i = this.barrel.tank.fill(resource, doFill);
            if (i > 0) {
                this.barrel.func_70296_d();
                this.barrel.markContainingBlockForUpdate(null);
            }
            return i;
        }
        
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            if (resource == null) {
                return null;
            }
            return this.drain(resource.amount, doDrain);
        }
        
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            if (this.facing != null && this.barrel.sideConfig[this.facing.ordinal()] != 1) {
                return null;
            }
            final FluidStack f = this.barrel.tank.drain(maxDrain, doDrain);
            if (f != null && f.amount > 0) {
                this.barrel.func_70296_d();
                this.barrel.markContainingBlockForUpdate(null);
            }
            return f;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            return this.barrel.tank.getTankProperties();
        }
    }
}
