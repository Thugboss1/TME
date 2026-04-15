// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.FluidUtil;
import com.rwtema.extrautils2.ExtraUtils2;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.EntityLivingBase;
import java.util.Optional;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraftforge.fluids.Fluid;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.text.ITextComponent;
import com.rwtema.extrautils2.network.SpecialChat;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.fluids.FluidTankSerial;
import net.minecraftforge.fluids.FluidStack;

public abstract class TileDrum extends XUTile
{
    public static int numTicksTilDisplayEmpty;
    public FluidStack prevFluid;
    boolean recentlyFilled;
    boolean recentlyDrained;
    public FluidTankSerial tanks;
    
    public TileDrum() {
        this.prevFluid = null;
        this.recentlyFilled = false;
        this.recentlyDrained = false;
        this.tanks = this.registerNBT("tank", new FluidTankSerial(this.getCapacity()) {
            @Override
            protected void onChange() {
                TileDrum.this.func_70296_d();
            }
            
            @Override
            public int fill(final FluidStack resource, final boolean doFill) {
                final boolean t2 = this.getFluid() == null;
                final int t3 = super.fill(resource, doFill);
                if (doFill) {
                    if (t2 && this.getFluid() != null && !this.getFluid().isFluidEqual(TileDrum.this.prevFluid)) {
                        TileDrum.this.prevFluid = this.getFluid().copy();
                        TileDrum.this.markForUpdate();
                    }
                    if (t3 != 0) {
                        TileDrum.this.recentlyFilled = true;
                    }
                }
                return t3;
            }
            
            @Override
            public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                if (resource == null || !resource.isFluidEqual(this.getFluid())) {
                    return null;
                }
                return this.drain(resource.amount, doDrain);
            }
            
            @Override
            public FluidStack drain(final int maxDrain, final boolean doDrain) {
                final FluidStack t = super.drain(maxDrain, doDrain);
                if (doDrain && t != null && this.getFluidAmount() == 0) {
                    TileDrum.this.recentlyDrained = true;
                    TileDrum.this.scheduleUpdate();
                }
                return t;
            }
        });
    }
    
    public static FluidStack getFluidFromItemStack(final ItemStack stack) {
        if (StackHelper.isNull(stack)) {
            return null;
        }
        final NBTTagCompound tagCompound = stack.func_77978_p();
        if (tagCompound == null || !tagCompound.func_74764_b("Fluid")) {
            return null;
        }
        final NBTTagCompound fluidNBT = tagCompound.func_74775_l("Fluid");
        return FluidStack.loadFluidStackFromNBT(fluidNBT);
    }
    
    protected abstract int getCapacity();
    
    public void ticked() {
        if (this.recentlyDrained) {
            this.recentlyDrained = false;
            if (this.recentlyFilled) {
                this.recentlyFilled = false;
                this.scheduleUpdate();
            }
            else {
                this.func_70296_d();
                this.markForUpdate();
            }
        }
    }
    
    public void scheduleUpdate() {
        this.field_145850_b.func_180497_b(this.func_174877_v(), this.func_145838_q(), TileDrum.numTicksTilDisplayEmpty, 0);
    }
    
    @Override
    public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        if (this.handleFluids(worldIn, playerIn, hand, heldItem, side)) {
            return true;
        }
        final FluidStack fluidStack = this.tanks.getFluid();
        if (fluidStack == null) {
            SpecialChat.sendChat(playerIn, (ITextComponent)Lang.chat("Drum: Empty", new Object[0]));
        }
        else {
            final Fluid fluid = fluidStack.getFluid();
            String unlocalizedName;
            if (fluid == FluidRegistry.WATER) {
                unlocalizedName = "tile.water.name";
            }
            else if (fluid == FluidRegistry.LAVA) {
                unlocalizedName = "tile.lava.name";
            }
            else {
                unlocalizedName = fluid.getUnlocalizedName(fluidStack);
            }
            SpecialChat.sendChat(playerIn, (ITextComponent)Lang.chat("Drum: %s (%s / %s)", new TextComponentTranslation(unlocalizedName, new Object[0]), StringHelper.format(this.tanks.getFluidAmount()), StringHelper.format(this.getCapacity())));
        }
        return true;
    }
    
    @Override
    public void handleDescriptionPacket(final XUPacketBuffer packet) {
        final FluidStack fluid = packet.readFluidStack();
        final FluidStack oldFluid = this.tanks.getFluid();
        if (fluid != oldFluid && (fluid == null || !fluid.isFluidEqual(oldFluid))) {
            this.markForUpdate();
        }
        this.tanks.setFluid(fluid);
    }
    
    @Override
    public boolean harvestBlock(final World worldIn, final EntityPlayer player, final BlockPos pos, final XUBlock xuBlock, final IBlockState state) {
        if (this.tanks.isEmpty()) {
            return false;
        }
        final ItemStack itemStack = this.createDropStack((XUBlockState)state);
        Block.func_180635_a(worldIn, pos, itemStack);
        return true;
    }
    
    @Override
    public Optional<ItemStack> getPickBlock(final EntityPlayer player, final RayTraceResult target) {
        return Optional.of(this.createDropStack());
    }
    
    public ItemStack createDropStack() {
        return this.createDropStack(this.getBlockState());
    }
    
    @Override
    public void onBlockPlacedBy(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack, final XUBlock xuBlock) {
        final FluidStack fluidStack = getFluidFromItemStack(stack);
        if (fluidStack != null && fluidStack.amount > this.getCapacity()) {
            fluidStack.amount = this.getCapacity();
        }
        this.tanks.setFluid(fluidStack);
    }
    
    public boolean restrictNBTCopy() {
        return true;
    }
    
    public ItemStack createDropStack(final XUBlockState blockState) {
        final int meta = blockState.dropMeta;
        final ItemStack itemStack = new ItemStack(blockState.func_177230_c(), 1, meta);
        final NBTTagCompound nbt = this.tanks.serializeNBT();
        itemStack.func_77983_a("Fluid", (NBTBase)nbt);
        return itemStack;
    }
    
    @Override
    public void addToDescriptionPacket(final XUPacketBuffer packet) {
        FluidStack fluid = this.tanks.getFluid();
        if (fluid != null) {
            fluid = fluid.copy();
            fluid.amount = 1;
        }
        packet.writeFluidStack(fluid);
    }
    
    @Nullable
    @Override
    public IFluidHandler getFluidHandler(final EnumFacing facing) {
        return (IFluidHandler)this.tanks;
    }
    
    @Override
    public boolean hasComparatorLevels() {
        return true;
    }
    
    @Override
    public int getComparatorLevel() {
        final int amount = this.tanks.getFluidAmount();
        if (amount == 0) {
            return 0;
        }
        return 1 + amount * 14 / this.tanks.getCapacity();
    }
    
    static {
        TileDrum.numTicksTilDisplayEmpty = 40;
    }
    
    public static class Tank16 extends TileDrum
    {
        @Override
        protected int getCapacity() {
            return ExtraUtils2.config.getInt("Tank16", "tank_size", 16000, 1024, Integer.MAX_VALUE, "Fluid tank size for Tank16");
        }
    }
    
    public static class Tank256 extends TileDrum
    {
        @Override
        protected int getCapacity() {
            return ExtraUtils2.config.getInt("Tank256", "tank_size", 256000, 1024, Integer.MAX_VALUE, "Fluid tank size for Tank256");
        }
    }
    
    public static class Tank4096 extends TileDrum
    {
        @Override
        protected int getCapacity() {
            return ExtraUtils2.config.getInt("Tank4096", "tank_size", 1024000, 1024, Integer.MAX_VALUE, "Fluid tank size for Tank4096");
        }
    }
    
    public static class TankInf extends TileDrum
    {
        @Override
        protected int getCapacity() {
            return 10000000;
        }
        
        @Override
        public boolean onBlockActivated(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
            if (worldIn.field_72995_K) {
                return true;
            }
            final IFluidHandler container;
            if (StackHelper.isNull(heldItem) || (container = (IFluidHandler)FluidUtil.getFluidHandler(heldItem)) == null) {
                final FluidStack fluidStack = this.tanks.getFluid();
                if (fluidStack == null) {
                    SpecialChat.sendChat(playerIn, (ITextComponent)Lang.chat("Drum: Empty", new Object[0]));
                }
                else {
                    final Fluid fluid = fluidStack.getFluid();
                    String unlocalizedName;
                    if (fluid == FluidRegistry.WATER) {
                        unlocalizedName = "tile.water.name";
                    }
                    else if (fluid == FluidRegistry.LAVA) {
                        unlocalizedName = "tile.lava.name";
                    }
                    else {
                        unlocalizedName = fluid.getUnlocalizedName(fluidStack);
                    }
                    SpecialChat.sendChat(playerIn, (ITextComponent)Lang.chat("Drum: %s (%s / %s)", new TextComponentTranslation(unlocalizedName, new Object[0]), StringHelper.format(this.getCapacity()), StringHelper.format(this.getCapacity())));
                }
                return true;
            }
            if (this.tanks.getFluidAmount() == 0) {
                if (playerIn.field_71075_bZ.field_75098_d) {
                    final FluidStack fluid2 = container.drain(Integer.MAX_VALUE, false);
                    if (fluid2 == null) {
                        return true;
                    }
                    this.tanks.setFluid(fluid2.copy());
                    this.markForUpdate();
                    this.func_70296_d();
                }
                return true;
            }
            return !this.attemptFill(playerIn, hand, heldItem, container) || true;
        }
        
        @Nullable
        @Override
        public IFluidHandler getFluidHandler(final EnumFacing facing) {
            return (IFluidHandler)new IFluidHandler() {
                public IFluidTankProperties[] getTankProperties() {
                    return TankInf.this.tanks.getTankProperties();
                }
                
                public int fill(final FluidStack resource, final boolean doFill) {
                    return 0;
                }
                
                @Nullable
                public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                    if (resource == null) {
                        return null;
                    }
                    return this.drain(resource.amount, doDrain);
                }
                
                @Nullable
                public FluidStack drain(final int maxDrain, final boolean doDrain) {
                    final FluidStack fluid = TankInf.this.tanks.getFluid();
                    if (fluid == null) {
                        return null;
                    }
                    final FluidStack copy = fluid.copy();
                    copy.amount = maxDrain;
                    return copy;
                }
            };
        }
    }
    
    public static class Tank65536 extends TileDrum
    {
        @Override
        protected int getCapacity() {
            return ExtraUtils2.config.getInt("Tank65536", "tank_size", 4096000, 1024, Integer.MAX_VALUE, "Fluid tank size for Tank65536");
        }
    }
}
