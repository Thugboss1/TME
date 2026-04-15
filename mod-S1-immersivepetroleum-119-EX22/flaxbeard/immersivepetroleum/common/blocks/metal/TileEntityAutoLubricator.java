// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks.metal;

import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBucketWheel;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityExcavator;
import net.minecraft.util.Tuple;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.math.Vec3i;
import net.minecraft.client.renderer.GlStateManager;
import flaxbeard.immersivepetroleum.client.model.ModelLubricantPipes;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.block.Block;
import flaxbeard.immersivepetroleum.common.IPContent;
import net.minecraft.world.World;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import flaxbeard.immersivepetroleum.api.crafting.LubricatedHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.Config;
import flaxbeard.immersivepetroleum.api.crafting.LubricantHandler;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityAutoLubricator extends TileEntityIEBase implements IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IHasDummyBlocks, ITickable, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IBlockOverlayText, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.ITileDrop
{
    public boolean active;
    public int dummy;
    public EnumFacing facing;
    public FluidTank tank;
    public boolean predictablyDraining;
    int count;
    int lastTank;
    int lastTankUpdate;
    int countClient;
    
    public TileEntityAutoLubricator() {
        this.dummy = 0;
        this.facing = EnumFacing.NORTH;
        this.tank = new FluidTank(8000) {
            public boolean canFillFluidType(final FluidStack fluid) {
                return fluid != null && LubricantHandler.isValidLube(fluid.getFluid());
            }
        };
        this.predictablyDraining = false;
        this.count = 0;
        this.lastTank = 0;
        this.lastTankUpdate = 0;
        this.countClient = 0;
    }
    
    public int doSpeedup() {
        final int consumed = Config.IEConfig.Machines.preheater_consumption;
        return 0;
    }
    
    public boolean shouldRenderInPass(final int pass) {
        return pass <= 2;
    }
    
    public boolean isDummy() {
        return this.dummy > 0;
    }
    
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        this.field_145850_b.func_175656_a(pos.func_177982_a(0, 1, 0), state);
        ((TileEntityAutoLubricator)this.field_145850_b.func_175625_s(pos.func_177982_a(0, 1, 0))).dummy = 1;
        ((TileEntityAutoLubricator)this.field_145850_b.func_175625_s(pos.func_177982_a(0, 1, 0))).facing = this.facing;
    }
    
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        for (int i = 0; i <= 1; ++i) {
            if (this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0)) instanceof TileEntityAutoLubricator) {
                this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0));
            }
        }
    }
    
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.dummy = nbt.func_74762_e("dummy");
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        if (this.facing == EnumFacing.DOWN || this.facing == EnumFacing.UP) {
            this.facing = EnumFacing.NORTH;
        }
        this.active = nbt.func_74767_n("active");
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
        this.count = nbt.func_74762_e("count");
        this.predictablyDraining = nbt.func_74767_n("predictablyDraining");
        if (descPacket) {
            this.markContainingBlockForUpdate((IBlockState)null);
        }
    }
    
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("dummy", this.dummy);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("active", this.active);
        nbt.func_74768_a("count", this.count);
        nbt.func_74757_a("predictablyDraining", this.predictablyDraining);
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        nbt.func_74782_a("tank", (NBTBase)tankTag);
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(EnumFacing facing) {
        if (facing == EnumFacing.DOWN || facing == EnumFacing.UP) {
            facing = EnumFacing.NORTH;
        }
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 2;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    public void afterRotation(final EnumFacing oldDir, final EnumFacing newDir) {
        for (int i = 0; i <= 1; ++i) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy + i, 0));
            if (te instanceof TileEntityAutoLubricator) {
                ((TileEntityAutoLubricator)te).setFacing(newDir);
                te.func_70296_d();
                ((TileEntityAutoLubricator)te).markContainingBlockForUpdate((IBlockState)null);
            }
        }
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.dummy == 1 && (facing == null || facing == EnumFacing.UP)) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
            if (te instanceof TileEntityAutoLubricator) {
                return (T)((TileEntityAutoLubricator)te).tank;
            }
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (this.dummy == 1 && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
            if (te instanceof TileEntityAutoLubricator) {
                return facing == null || facing == EnumFacing.UP;
            }
        }
        return super.hasCapability((Capability)capability, facing);
    }
    
    public void func_73660_a() {
        if (this.dummy == 0) {
            if (this.tank.getFluid() != null && this.tank.getFluid().getFluid() != null && this.tank.getFluidAmount() >= LubricantHandler.getLubeAmount(this.tank.getFluid().getFluid()) && LubricantHandler.isValidLube(this.tank.getFluid().getFluid())) {
                final BlockPos target = this.field_174879_c.func_177972_a(this.facing);
                final TileEntity te = this.field_145850_b.func_175625_s(target);
                final LubricatedHandler.ILubricationHandler handler = LubricatedHandler.getHandlerForTile(te);
                if (handler != null) {
                    final TileEntity master = handler.isPlacedCorrectly(this.field_145850_b, this, this.facing);
                    if (master != null && handler.isMachineEnabled(this.field_145850_b, master)) {
                        ++this.count;
                        handler.lubricate(this.field_145850_b, this.count, master);
                        if (!this.field_145850_b.field_72995_K && this.count % 4 == 0) {
                            this.tank.drainInternal(LubricantHandler.getLubeAmount(this.tank.getFluid().getFluid()), true);
                        }
                        if (this.field_145850_b.field_72995_K) {
                            ++this.countClient;
                            if (this.countClient % 50 == 0) {
                                this.countClient = this.field_145850_b.field_73012_v.nextInt(40);
                                handler.spawnLubricantParticles(this.field_145850_b, this, this.facing, master);
                            }
                        }
                    }
                }
            }
            if (!this.field_145850_b.field_72995_K && this.lastTank != this.tank.getFluidAmount()) {
                if (this.predictablyDraining && this.tank.getFluid() != null && this.lastTank - this.tank.getFluidAmount() == LubricantHandler.getLubeAmount(this.tank.getFluid().getFluid())) {
                    this.lastTank = this.tank.getFluidAmount();
                    return;
                }
                if (Math.abs(this.lastTankUpdate - this.tank.getFluidAmount()) > 25) {
                    this.markContainingBlockForUpdate((IBlockState)null);
                    this.predictablyDraining = (this.tank.getFluid() != null && this.lastTank - this.tank.getFluidAmount() == LubricantHandler.getLubeAmount(this.tank.getFluid().getFluid()));
                    this.lastTankUpdate = this.tank.getFluidAmount();
                }
                this.lastTank = this.tank.getFluidAmount();
            }
        }
    }
    
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        final TileEntity master = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
        if (master != null && master instanceof TileEntityAutoLubricator) {
            final FluidStack f = FluidUtil.getFluidContained(heldItem);
            if (FluidUtil.interactWithFluidHandler(player, hand, (IFluidHandler)((TileEntityAutoLubricator)master).tank)) {
                ((TileEntityAutoLubricator)master).markContainingBlockForUpdate((IBlockState)null);
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        final BlockPos nullPos = this.func_174877_v();
        return new AxisAlignedBB(nullPos.func_177967_a(this.facing, -5).func_177967_a(this.facing.func_176746_e(), -5).func_177979_c(1), nullPos.func_177967_a(this.facing, 5).func_177967_a(this.facing.func_176746_e(), 5).func_177981_b(3));
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return super.func_145833_n() * Config.IEConfig.increasedTileRenderdistance;
    }
    
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (Utils.isFluidRelatedItemStack(player.func_184586_b(EnumHand.MAIN_HAND))) {
            final TileEntity master = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
            if (master != null && master instanceof TileEntityAutoLubricator) {
                final TileEntityAutoLubricator lube = (TileEntityAutoLubricator)master;
                String s = null;
                if (lube.tank.getFluid() != null) {
                    s = lube.tank.getFluid().getLocalizedName() + ": " + lube.tank.getFluidAmount() + "mB";
                }
                else {
                    s = I18n.func_135052_a("gui.immersiveengineering.empty", new Object[0]);
                }
                return new String[] { s };
            }
        }
        return null;
    }
    
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
    
    public float[] getBlockBounds() {
        if (this.dummy == 1) {
            return new float[] { 0.1875f, 0.0f, 0.1875f, 0.8125f, 1.0f, 0.8125f };
        }
        return new float[] { 0.0625f, 0.0f, 0.0625f, 0.9375f, 1.0f, 0.9375f };
    }
    
    public void readTank(final NBTTagCompound nbt) {
        this.tank.readFromNBT(nbt.func_74775_l("tank"));
    }
    
    public void writeTank(final NBTTagCompound nbt, final boolean toItem) {
        final boolean write = this.tank.getFluidAmount() > 0;
        final NBTTagCompound tankTag = this.tank.writeToNBT(new NBTTagCompound());
        if (!toItem || write) {
            nbt.func_74782_a("tank", (NBTBase)tankTag);
        }
    }
    
    public void readOnPlacement(final EntityLivingBase placer, final ItemStack stack) {
        if (stack.func_77942_o()) {
            this.readTank(stack.func_77978_p());
        }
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
    
    public static class PumpjackLubricationHandler implements LubricatedHandler.ILubricationHandler<TileEntityPumpjack>
    {
        private static Object pumpjackM;
        private static Object pumpjack;
        
        @Override
        public TileEntity isPlacedCorrectly(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing) {
            final BlockPos target = tile.func_174877_v().func_177967_a(facing, 2).func_177984_a();
            final TileEntity te = world.func_175625_s(target);
            if (te instanceof TileEntityPumpjack) {
                final TileEntityPumpjack jack = (TileEntityPumpjack)te;
                final TileEntityPumpjack master = jack.master();
                final EnumFacing f = master.mirrored ? facing : facing.func_176734_d();
                if (jack == master && jack.getFacing().func_176746_e() == f) {
                    return (TileEntity)master;
                }
            }
            return null;
        }
        
        @Override
        public boolean isMachineEnabled(final World world, final TileEntityPumpjack master) {
            return master.wasActive;
        }
        
        @Override
        public void lubricate(final World world, final int ticks, final TileEntityPumpjack master) {
            if (!world.field_72995_K) {
                if (ticks % 4 == 0) {
                    master.update(true);
                }
            }
            else {
                master.activeTicks += 0.25f;
            }
        }
        
        @Override
        public void spawnLubricantParticles(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing, final TileEntityPumpjack master) {
            final EnumFacing f = master.mirrored ? facing : facing.func_176734_d();
            final float location = world.field_73012_v.nextFloat();
            final boolean flip = f.func_176740_k() == EnumFacing.Axis.Z ^ facing.func_176743_c() == EnumFacing.AxisDirection.POSITIVE ^ !master.mirrored;
            float xO = 2.5f;
            float zO = -0.15f;
            float yO = 2.25f;
            if (location > 0.5f) {
                xO = 1.7f;
                yO = 2.9f;
                zO = -1.5f;
            }
            if (facing.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) {
                xO = -xO + 1.0f;
            }
            if (!flip) {
                zO = -zO + 1.0f;
            }
            final float x = tile.field_174879_c.func_177958_n() + ((f.func_176740_k() == EnumFacing.Axis.X) ? xO : zO);
            final float y = tile.field_174879_c.func_177956_o() + yO;
            final float z = tile.field_174879_c.func_177952_p() + ((f.func_176740_k() == EnumFacing.Axis.X) ? zO : xO);
            for (int i = 0; i < 3; ++i) {
                final float r1 = (world.field_73012_v.nextFloat() - 0.5f) * 2.0f;
                final float r2 = (world.field_73012_v.nextFloat() - 0.5f) * 2.0f;
                final float r3 = world.field_73012_v.nextFloat();
                final int n = Block.func_176210_f(IPContent.blockFluidLubricant.func_176223_P());
                world.func_175688_a(EnumParticleTypes.BLOCK_DUST, (double)x, (double)y, (double)z, (double)(r1 * 0.04f), (double)(r3 * 0.0125f), (double)(r2 * 0.025f), new int[] { n });
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void renderPipes(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing, final TileEntityPumpjack master) {
            if (PumpjackLubricationHandler.pumpjackM == null) {
                PumpjackLubricationHandler.pumpjackM = new ModelLubricantPipes.Pumpjack(true);
                PumpjackLubricationHandler.pumpjack = new ModelLubricantPipes.Pumpjack(false);
            }
            GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
            final Vec3i offset = (Vec3i)master.func_174877_v().func_177973_b((Vec3i)tile.func_174877_v());
            GlStateManager.func_179109_b((float)offset.func_177958_n(), (float)offset.func_177956_o(), (float)offset.func_177952_p());
            final EnumFacing rotation = master.facing;
            if (rotation == EnumFacing.NORTH) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, 0.0f);
            }
            else if (rotation == EnumFacing.WEST) {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
            }
            else if (rotation == EnumFacing.SOUTH) {
                GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
            }
            GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
            ClientUtils.bindTexture("immersivepetroleum:textures/blocks/lube_pipe12.png");
            if (master.mirrored) {
                ((ModelLubricantPipes.Pumpjack)PumpjackLubricationHandler.pumpjackM).func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
            else {
                ((ModelLubricantPipes.Pumpjack)PumpjackLubricationHandler.pumpjack).func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
        }
        
        @Override
        public Tuple<BlockPos, EnumFacing> getGhostBlockPosition(final World world, final TileEntityPumpjack tile) {
            if (!tile.isDummy()) {
                final BlockPos pos = tile.func_174877_v().func_177967_a(tile.mirrored ? tile.facing.func_176735_f() : tile.facing.func_176746_e(), 2);
                final EnumFacing f = tile.mirrored ? tile.facing.func_176746_e() : tile.facing.func_176735_f();
                return (Tuple<BlockPos, EnumFacing>)new Tuple((Object)pos, (Object)f);
            }
            return null;
        }
        
        @Override
        public int[] getStructureDimensions() {
            return new int[] { 4, 6, 3 };
        }
    }
    
    public static class ExcavatorLubricationHandler implements LubricatedHandler.ILubricationHandler<TileEntityExcavator>
    {
        private static Object excavator;
        private static Object excavatorM;
        
        @Override
        public TileEntity isPlacedCorrectly(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing) {
            final BlockPos initialTarget = tile.func_174877_v().func_177972_a(facing);
            final TileEntityExcavator adjacent = (TileEntityExcavator)world.func_175625_s(initialTarget);
            final EnumFacing f = adjacent.mirrored ? facing : facing.func_176734_d();
            final BlockPos target = tile.func_174877_v().func_177967_a(facing, 2).func_177967_a(f.func_176746_e(), 4).func_177984_a();
            final TileEntity te = world.func_175625_s(target);
            if (te instanceof TileEntityExcavator) {
                final TileEntityExcavator excavator = (TileEntityExcavator)te;
                final TileEntityExcavator master = (TileEntityExcavator)excavator.master();
                if (excavator == master && excavator.getFacing().func_176746_e() == f) {
                    return (TileEntity)master;
                }
            }
            return null;
        }
        
        @Override
        public boolean isMachineEnabled(final World world, final TileEntityExcavator master) {
            final BlockPos wheelPos = master.getBlockPosForPos(31);
            final TileEntity center = world.func_175625_s(wheelPos);
            if (center instanceof TileEntityBucketWheel) {
                final TileEntityBucketWheel wheel = (TileEntityBucketWheel)center;
                return wheel.active;
            }
            return false;
        }
        
        @Override
        public void lubricate(final World world, final int ticks, final TileEntityExcavator master) {
            final BlockPos wheelPos = master.getBlockPosForPos(31);
            final TileEntity center = world.func_175625_s(wheelPos);
            if (center instanceof TileEntityBucketWheel) {
                final TileEntityBucketWheel wheel = (TileEntityBucketWheel)center;
                if (!world.field_72995_K && ticks % 4 == 0) {
                    final int consumed = Config.IEConfig.Machines.excavator_consumption;
                    final int extracted = master.energyStorage.extractEnergy(consumed, true);
                    if (extracted >= consumed) {
                        master.energyStorage.extractEnergy(extracted, false);
                        final TileEntityBucketWheel tileEntityBucketWheel = wheel;
                        tileEntityBucketWheel.rotation += (float)(Config.IEConfig.Machines.excavator_speed / 4.0);
                    }
                }
                else {
                    final TileEntityBucketWheel tileEntityBucketWheel2 = wheel;
                    tileEntityBucketWheel2.rotation += (float)(Config.IEConfig.Machines.excavator_speed / 4.0);
                }
            }
        }
        
        @Override
        public void spawnLubricantParticles(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing, final TileEntityExcavator master) {
            final EnumFacing f = master.mirrored ? facing : facing.func_176734_d();
            final float location = world.field_73012_v.nextFloat();
            final boolean flip = f.func_176740_k() == EnumFacing.Axis.Z ^ facing.func_176743_c() == EnumFacing.AxisDirection.POSITIVE ^ !master.mirrored;
            float xO = 1.2f;
            float zO = -0.5f;
            float yO = 0.5f;
            if (location > 0.5f) {
                xO = 0.9f;
                yO = 0.8f;
                zO = 1.75f;
            }
            if (facing.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) {
                xO = -xO + 1.0f;
            }
            if (!flip) {
                zO = -zO + 1.0f;
            }
            final float x = tile.field_174879_c.func_177958_n() + ((f.func_176740_k() == EnumFacing.Axis.X) ? xO : zO);
            final float y = tile.field_174879_c.func_177956_o() + yO;
            final float z = tile.field_174879_c.func_177952_p() + ((f.func_176740_k() == EnumFacing.Axis.X) ? zO : xO);
            for (int i = 0; i < 3; ++i) {
                final float r1 = (world.field_73012_v.nextFloat() - 0.5f) * 2.0f;
                final float r2 = (world.field_73012_v.nextFloat() - 0.5f) * 2.0f;
                final float r3 = world.field_73012_v.nextFloat();
                final int n = Block.func_176210_f(IPContent.blockFluidLubricant.func_176223_P());
                world.func_175688_a(EnumParticleTypes.BLOCK_DUST, (double)x, (double)y, (double)z, (double)(r1 * 0.04f), (double)(r3 * 0.0125f), (double)(r2 * 0.025f), new int[] { n });
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void renderPipes(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing, final TileEntityExcavator master) {
            if (ExcavatorLubricationHandler.excavator == null) {
                ExcavatorLubricationHandler.excavatorM = new ModelLubricantPipes.Excavator(true);
                ExcavatorLubricationHandler.excavator = new ModelLubricantPipes.Excavator(false);
            }
            GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
            final Vec3i offset = (Vec3i)master.func_174877_v().func_177973_b((Vec3i)tile.func_174877_v());
            GlStateManager.func_179109_b((float)offset.func_177958_n(), (float)offset.func_177956_o(), (float)offset.func_177952_p());
            final EnumFacing rotation = master.facing;
            if (rotation == EnumFacing.NORTH) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            }
            else if (rotation == EnumFacing.WEST) {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
            }
            else if (rotation == EnumFacing.SOUTH) {
                GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(1.0f, 0.0f, -1.0f);
            }
            else if (rotation == EnumFacing.EAST) {
                GlStateManager.func_179109_b(1.0f, 0.0f, 0.0f);
            }
            GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
            ClientUtils.bindTexture("immersivepetroleum:textures/blocks/lube_pipe12.png");
            if (master.mirrored) {
                ((ModelLubricantPipes.Excavator)ExcavatorLubricationHandler.excavatorM).func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
            else {
                ((ModelLubricantPipes.Excavator)ExcavatorLubricationHandler.excavator).func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            }
        }
        
        @Override
        public Tuple<BlockPos, EnumFacing> getGhostBlockPosition(final World world, final TileEntityExcavator tile) {
            if (!tile.isDummy()) {
                final BlockPos pos = tile.func_174877_v().func_177967_a(tile.facing, 4).func_177967_a(tile.mirrored ? tile.facing.func_176735_f() : tile.facing.func_176746_e(), 2);
                final EnumFacing f = tile.mirrored ? tile.facing.func_176746_e() : tile.facing.func_176735_f();
                return (Tuple<BlockPos, EnumFacing>)new Tuple((Object)pos, (Object)f);
            }
            return null;
        }
        
        @Override
        public int[] getStructureDimensions() {
            return new int[] { 3, 6, 3 };
        }
    }
    
    public static class CrusherLubricationHandler implements LubricatedHandler.ILubricationHandler<TileEntityCrusher>
    {
        private static Object excavator;
        
        @Override
        public TileEntity isPlacedCorrectly(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing) {
            final BlockPos target = tile.func_174877_v().func_177967_a(facing, 2).func_177984_a();
            final TileEntity te = world.func_175625_s(target);
            if (te instanceof TileEntityCrusher) {
                final TileEntityCrusher excavator = (TileEntityCrusher)te;
                final TileEntityCrusher master = (TileEntityCrusher)excavator.master();
                final EnumFacing f = facing;
                if (excavator == master && excavator.getFacing().func_176734_d() == f) {
                    return (TileEntity)master;
                }
            }
            return null;
        }
        
        @Override
        public boolean isMachineEnabled(final World world, final TileEntityCrusher master) {
            return master.shouldRenderAsActive();
        }
        
        @Override
        public void lubricate(final World world, final int ticks, final TileEntityCrusher master) {
            final Iterator<TileEntityMultiblockMetal.MultiblockProcess<CrusherRecipe>> processIterator = master.processQueue.iterator();
            TileEntityMultiblockMetal.MultiblockProcess<CrusherRecipe> process = processIterator.next();
            if (!world.field_72995_K) {
                if (ticks % 4 == 0) {
                    final int consume = master.energyStorage.extractEnergy(process.energyPerTick, true);
                    if (consume >= process.energyPerTick) {
                        master.energyStorage.extractEnergy(process.energyPerTick, false);
                        if (process.processTick < process.maxTicks) {
                            final TileEntityMultiblockMetal.MultiblockProcess<CrusherRecipe> multiblockProcess = process;
                            ++multiblockProcess.processTick;
                        }
                        if (process.processTick >= process.maxTicks && master.processQueue.size() > 1) {
                            process = processIterator.next();
                            if (process.processTick < process.maxTicks) {
                                final TileEntityMultiblockMetal.MultiblockProcess<CrusherRecipe> multiblockProcess2 = process;
                                ++multiblockProcess2.processTick;
                            }
                        }
                    }
                }
            }
            else {
                master.animation_barrelRotation += 4.5f;
                master.animation_barrelRotation %= 360.0f;
            }
        }
        
        @Override
        public void spawnLubricantParticles(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing, final TileEntityCrusher master) {
            final EnumFacing f = master.mirrored ? facing : facing.func_176734_d();
            final float location = world.field_73012_v.nextFloat();
            final boolean flip = f.func_176740_k() == EnumFacing.Axis.Z ^ facing.func_176743_c() == EnumFacing.AxisDirection.POSITIVE ^ !master.mirrored;
            float xO = 2.5f;
            float zO = -0.1f;
            float yO = 1.3f;
            if (location > 0.5f) {
                xO = 1.0f;
                yO = 3.0f;
                zO = 1.65f;
            }
            if (facing.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) {
                xO = -xO + 1.0f;
            }
            if (!flip) {
                zO = -zO + 1.0f;
            }
            final float x = tile.field_174879_c.func_177958_n() + ((f.func_176740_k() == EnumFacing.Axis.X) ? xO : zO);
            final float y = tile.field_174879_c.func_177956_o() + yO;
            final float z = tile.field_174879_c.func_177952_p() + ((f.func_176740_k() == EnumFacing.Axis.X) ? zO : xO);
            for (int i = 0; i < 3; ++i) {
                final float r1 = (world.field_73012_v.nextFloat() - 0.5f) * 2.0f;
                final float r2 = (world.field_73012_v.nextFloat() - 0.5f) * 2.0f;
                final float r3 = world.field_73012_v.nextFloat();
                final int n = Block.func_176210_f(IPContent.blockFluidLubricant.func_176223_P());
                world.func_175688_a(EnumParticleTypes.BLOCK_DUST, (double)x, (double)y, (double)z, (double)(r1 * 0.04f), (double)(r3 * 0.0125f), (double)(r2 * 0.025f), new int[] { n });
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void renderPipes(final World world, final TileEntityAutoLubricator tile, final EnumFacing facing, final TileEntityCrusher master) {
            if (CrusherLubricationHandler.excavator == null) {
                CrusherLubricationHandler.excavator = new ModelLubricantPipes.Crusher(false);
            }
            GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
            final Vec3i offset = (Vec3i)master.func_174877_v().func_177973_b((Vec3i)tile.func_174877_v());
            GlStateManager.func_179109_b((float)offset.func_177958_n(), (float)offset.func_177956_o(), (float)offset.func_177952_p());
            final EnumFacing rotation = master.facing;
            if (rotation == EnumFacing.NORTH) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, 0.0f);
            }
            else if (rotation == EnumFacing.WEST) {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
            }
            else if (rotation == EnumFacing.SOUTH) {
                GlStateManager.func_179114_b(270.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
            }
            ClientUtils.bindTexture("immersivepetroleum:textures/blocks/lube_pipe12.png");
            ((ModelLubricantPipes.Crusher)CrusherLubricationHandler.excavator).func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        }
        
        @Override
        public Tuple<BlockPos, EnumFacing> getGhostBlockPosition(final World world, final TileEntityCrusher tile) {
            if (!tile.isDummy()) {
                final BlockPos pos = tile.func_174877_v().func_177967_a(tile.facing, 2);
                final EnumFacing f = tile.getFacing().func_176734_d();
                return (Tuple<BlockPos, EnumFacing>)new Tuple((Object)pos, (Object)f);
            }
            return null;
        }
        
        @Override
        public int[] getStructureDimensions() {
            return new int[] { 3, 3, 5 };
        }
    }
}
