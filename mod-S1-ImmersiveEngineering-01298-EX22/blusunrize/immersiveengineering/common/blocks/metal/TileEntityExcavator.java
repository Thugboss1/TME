// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.RayTraceResult;
import com.google.common.collect.Lists;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import java.util.List;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.ArrayList;
import net.minecraft.world.IBlockAccess;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.common.util.FakePlayerUtil;
import net.minecraft.world.WorldServer;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.nbt.NBTBase;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockExcavator;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;

public class TileEntityExcavator extends TileEntityMultiblockMetal<TileEntityExcavator, IMultiblockRecipe> implements IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds
{
    public boolean active;
    
    public TileEntityExcavator() {
        super(MultiblockExcavator.instance, new int[] { 3, 6, 3 }, 64000, true);
        this.active = false;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
    }
    
    @Override
    public int getComparatorInputOverride() {
        if (!this.isRedstonePos()) {
            return 0;
        }
        final BlockPos wheelPos = this.getBlockPosForPos(31);
        if (!this.field_145850_b.func_175667_e(wheelPos) || !(this.field_145850_b.func_175625_s(wheelPos) instanceof TileEntityBucketWheel)) {
            return 0;
        }
        final ExcavatorHandler.MineralWorldInfo info = ExcavatorHandler.getMineralWorldInfo(this.field_145850_b, wheelPos.func_177958_n() >> 4, wheelPos.func_177952_p() >> 4);
        if (info == null) {
            return 0;
        }
        final float remain = (ExcavatorHandler.mineralVeinCapacity - info.depletion) / (float)ExcavatorHandler.mineralVeinCapacity;
        return MathHelper.func_76141_d(Math.max(remain, 0.0f) * 15.0f);
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.isDummy()) {
            return;
        }
        final BlockPos wheelPos = this.getBlockPosForPos(31);
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_175667_e(wheelPos)) {
            final TileEntity center = this.field_145850_b.func_175625_s(wheelPos);
            if (center instanceof TileEntityBucketWheel) {
                float rot = 0.0f;
                int target = -1;
                final TileEntityBucketWheel wheel = (TileEntityBucketWheel)center;
                final EnumFacing fRot = this.facing.func_176735_f();
                if (wheel.facing == fRot) {
                    if (this.active != wheel.active) {
                        this.field_145850_b.func_175641_c(wheel.func_174877_v(), wheel.func_145838_q(), 0, (int)(this.active ? 1 : 0));
                    }
                    rot = wheel.rotation;
                    if (rot % 45.0f > 40.0f) {
                        target = Math.round(rot / 360.0f * 8.0f) % 8;
                    }
                }
                if (wheel.facing != fRot || wheel.mirrored != this.mirrored) {
                    for (int h = -3; h <= 3; ++h) {
                        for (int w = -3; w <= 3; ++w) {
                            final TileEntity te = this.field_145850_b.func_175625_s(wheelPos.func_177982_a(0, h, 0).func_177967_a(this.facing, w));
                            if (te instanceof TileEntityBucketWheel) {
                                ((TileEntityBucketWheel)te).facing = fRot;
                                ((TileEntityBucketWheel)te).mirrored = this.mirrored;
                                te.func_70296_d();
                                ((TileEntityBucketWheel)te).markContainingBlockForUpdate(null);
                                this.field_145850_b.func_175641_c(te.func_174877_v(), te.func_145838_q(), 255, 0);
                            }
                        }
                    }
                }
                if (!this.isRSDisabled()) {
                    final ExcavatorHandler.MineralMix mineral = ExcavatorHandler.getRandomMineral(this.field_145850_b, wheelPos.func_177958_n() >> 4, wheelPos.func_177952_p() >> 4);
                    final int consumed = Config.IEConfig.Machines.excavator_consumption;
                    final int extracted = this.energyStorage.extractEnergy(consumed, true);
                    if (extracted >= consumed) {
                        this.energyStorage.extractEnergy(consumed, false);
                        this.active = true;
                        if (target >= 0) {
                            final int targetDown = (target + 4) % 8;
                            final NBTTagCompound packet = new NBTTagCompound();
                            if (((ItemStack)wheel.digStacks.get(targetDown)).func_190926_b()) {
                                final ItemStack blocking = this.digBlocksInTheWay(wheel);
                                final BlockPos lowGroundPos = wheelPos.func_177982_a(0, -5, 0);
                                if (!blocking.func_190926_b()) {
                                    wheel.digStacks.set(targetDown, (Object)blocking);
                                    wheel.func_70296_d();
                                    this.markContainingBlockForUpdate(null);
                                }
                                else if (mineral != null) {
                                    final ItemStack ore = mineral.getRandomOre(Utils.RAND);
                                    final float configChance = Utils.RAND.nextFloat();
                                    final float failChance = Utils.RAND.nextFloat();
                                    if (!ore.func_190926_b() && configChance > Config.IEConfig.Machines.excavator_fail_chance && failChance > mineral.failChance) {
                                        wheel.digStacks.set(targetDown, (Object)ore);
                                        wheel.func_70296_d();
                                        this.markContainingBlockForUpdate(null);
                                    }
                                    ExcavatorHandler.depleteMinerals(this.field_145850_b, wheelPos.func_177958_n() >> 4, wheelPos.func_177952_p() >> 4);
                                }
                                if (!((ItemStack)wheel.digStacks.get(targetDown)).func_190926_b()) {
                                    packet.func_74768_a("fill", targetDown);
                                    packet.func_74782_a("fillStack", (NBTBase)((ItemStack)wheel.digStacks.get(targetDown)).func_77955_b(new NBTTagCompound()));
                                }
                            }
                            if (!((ItemStack)wheel.digStacks.get(target)).func_190926_b()) {
                                this.doProcessOutput(((ItemStack)wheel.digStacks.get(target)).func_77946_l());
                                final Block b = Block.func_149634_a(((ItemStack)wheel.digStacks.get(target)).func_77973_b());
                                if (b != null && b != Blocks.field_150350_a) {
                                    wheel.particleStack = ((ItemStack)wheel.digStacks.get(target)).func_77946_l();
                                }
                                wheel.digStacks.set(target, (Object)ItemStack.field_190927_a);
                                wheel.func_70296_d();
                                this.markContainingBlockForUpdate(null);
                                packet.func_74768_a("empty", target);
                            }
                            if (!packet.func_82582_d()) {
                                ImmersiveEngineering.packetHandler.sendToAll((IMessage)new MessageTileSync(wheel, packet));
                            }
                        }
                    }
                    else if (this.active) {
                        this.active = false;
                    }
                }
                else if (this.active) {
                    this.active = false;
                }
            }
        }
    }
    
    ItemStack digBlocksInTheWay(final TileEntityBucketWheel wheel) {
        final BlockPos pos = wheel.func_174877_v().func_177982_a(0, -4, 0);
        ItemStack s = this.digBlock(pos);
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177967_a(this.facing, -1));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177967_a(this.facing, -2));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177967_a(this.facing, 1));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177967_a(this.facing, 2));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177967_a(this.facing, -1).func_177972_a(this.facing.func_176746_e()));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177967_a(this.facing, -1).func_177972_a(this.facing.func_176735_f()));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177972_a(this.facing.func_176746_e()));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177972_a(this.facing.func_176735_f()));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177967_a(this.facing, 1).func_177972_a(this.facing.func_176746_e()));
        if (!s.func_190926_b()) {
            return s;
        }
        s = this.digBlock(pos.func_177967_a(this.facing, 1).func_177972_a(this.facing.func_176735_f()));
        if (!s.func_190926_b()) {
            return s;
        }
        return ItemStack.field_190927_a;
    }
    
    ItemStack digBlock(final BlockPos pos) {
        if (!(this.field_145850_b instanceof WorldServer)) {
            return ItemStack.field_190927_a;
        }
        final FakePlayer fakePlayer = FakePlayerUtil.getFakePlayer(this.field_145850_b);
        final IBlockState blockstate = this.field_145850_b.func_180495_p(pos);
        final Block block = blockstate.func_177230_c();
        if (block != null && !this.field_145850_b.func_175623_d(pos) && blockstate.func_185903_a((EntityPlayer)fakePlayer, this.field_145850_b, pos) != 0.0f) {
            if (!block.canHarvestBlock((IBlockAccess)this.field_145850_b, pos, (EntityPlayer)fakePlayer)) {
                return ItemStack.field_190927_a;
            }
            block.func_176208_a(this.field_145850_b, pos, blockstate, (EntityPlayer)fakePlayer);
            if (block.removedByPlayer(blockstate, this.field_145850_b, pos, (EntityPlayer)fakePlayer, true)) {
                block.func_176206_d(this.field_145850_b, pos, blockstate);
                if (block.canSilkHarvest(this.field_145850_b, pos, blockstate, (EntityPlayer)fakePlayer)) {
                    final ArrayList<ItemStack> items = new ArrayList<ItemStack>();
                    final Item bitem = Item.func_150898_a(block);
                    if (bitem == Items.field_190931_a) {
                        return ItemStack.field_190927_a;
                    }
                    final ItemStack itemstack = new ItemStack(bitem, 1, block.func_176201_c(blockstate));
                    if (!itemstack.func_190926_b()) {
                        items.add(itemstack);
                    }
                    ForgeEventFactory.fireBlockHarvesting((List)items, this.field_145850_b, pos, blockstate, 0, 1.0f, true, (EntityPlayer)fakePlayer);
                    for (int i = 0; i < items.size(); ++i) {
                        if (i != 0) {
                            final EntityItem ei = new EntityItem(this.field_145850_b, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, items.get(i).func_77946_l());
                            this.field_145850_b.func_72838_d((Entity)ei);
                        }
                    }
                    this.field_145850_b.func_175718_b(2001, pos, Block.func_176210_f(blockstate));
                    if (items.size() > 0) {
                        return items.get(0);
                    }
                }
                else {
                    block.func_180657_a(this.field_145850_b, (EntityPlayer)fakePlayer, pos, blockstate, this.field_145850_b.func_175625_s(pos), ItemStack.field_190927_a);
                    this.field_145850_b.func_175718_b(2001, pos, Block.func_176210_f(blockstate));
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public float[] getBlockBounds() {
        final EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        if (this.field_174879_c == 45) {
            return new float[] { (fl == EnumFacing.EAST) ? 0.5f : 0.0f, 0.0f, (fl == EnumFacing.SOUTH) ? 0.5f : 0.0f, (fl == EnumFacing.WEST) ? 0.5f : 1.0f, 0.5f, (fl == EnumFacing.NORTH) ? 0.5f : 1.0f };
        }
        if (this.field_174879_c == 48) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f };
        }
        if (this.field_174879_c == 51) {
            return new float[] { (fl == EnumFacing.WEST) ? 0.5f : 0.0f, 0.0f, (fl == EnumFacing.NORTH) ? 0.5f : 0.0f, (fl == EnumFacing.EAST) ? 0.5f : 1.0f, 0.5f, (fl == EnumFacing.SOUTH) ? 0.5f : 1.0f };
        }
        if (this.field_174879_c == 47) {
            return new float[] { (fl == EnumFacing.EAST) ? 0.5f : ((fl == EnumFacing.WEST) ? 0.375f : 0.0f), 0.0f, (fl == EnumFacing.SOUTH) ? 0.5f : ((fl == EnumFacing.NORTH) ? 0.375f : 0.0f), (fl == EnumFacing.WEST) ? 0.5f : ((fl == EnumFacing.EAST) ? 0.625f : 1.0f), 1.0f, (fl == EnumFacing.NORTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 0.625f : 1.0f) };
        }
        if (this.field_174879_c == 50) {
            return new float[] { (fw == EnumFacing.EAST) ? 0.875f : 0.0f, 0.0f, (fw == EnumFacing.SOUTH) ? 0.875f : 0.0f, (fw == EnumFacing.WEST) ? 0.125f : 1.0f, 1.0f, (fw == EnumFacing.NORTH) ? 0.125f : 1.0f };
        }
        if (this.field_174879_c == 53) {
            return new float[] { (fl == EnumFacing.WEST) ? 0.5f : ((fl == EnumFacing.EAST) ? 0.375f : 0.0f), 0.0f, (fl == EnumFacing.NORTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 0.375f : 0.0f), (fl == EnumFacing.EAST) ? 0.5f : ((fl == EnumFacing.WEST) ? 0.625f : 1.0f), 1.0f, (fl == EnumFacing.SOUTH) ? 0.5f : ((fl == EnumFacing.NORTH) ? 0.625f : 1.0f) };
        }
        if (this.field_174879_c == 5 || this.field_174879_c == 23 || this.field_174879_c == 41) {
            return new float[] { (fw == EnumFacing.WEST) ? 0.5f : 0.0f, 0.0f, (fw == EnumFacing.NORTH) ? 0.5f : 0.0f, (fw == EnumFacing.EAST) ? 0.5f : 1.0f, 1.0f, (fw == EnumFacing.SOUTH) ? 0.5f : 1.0f };
        }
        if (this.field_174879_c == 9 || this.field_174879_c == 12 || this.field_174879_c == 15) {
            return new float[] { (fw == EnumFacing.EAST) ? 0.5f : 0.0f, 0.0f, (fw == EnumFacing.SOUTH) ? 0.5f : 0.0f, (fw == EnumFacing.WEST) ? 0.5f : 1.0f, 1.0f, (fw == EnumFacing.NORTH) ? 0.5f : 1.0f };
        }
        if (this.field_174879_c == 11 || this.field_174879_c == 14 || this.field_174879_c == 17) {
            return new float[] { (fw == EnumFacing.WEST) ? 0.5f : 0.0f, 0.0f, (fw == EnumFacing.NORTH) ? 0.5f : 0.0f, (fw == EnumFacing.EAST) ? 0.5f : 1.0f, 1.0f, (fw == EnumFacing.SOUTH) ? 0.5f : 1.0f };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        final EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        if (this.field_174879_c == 5 || this.field_174879_c == 23 || this.field_174879_c == 41) {
            final List list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((fw == EnumFacing.WEST) ? 0.5 : 0.0, 0.0, (fw == EnumFacing.NORTH) ? 0.5 : 0.0, (fw == EnumFacing.EAST) ? 0.5 : 1.0, 1.0, (fw == EnumFacing.SOUTH) ? 0.5 : 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            list.add(new AxisAlignedBB((fw == EnumFacing.EAST) ? 0.5 : ((fw == EnumFacing.WEST) ? 0.0 : 0.25), 0.25, (fw == EnumFacing.SOUTH) ? 0.5 : ((fw == EnumFacing.NORTH) ? 0.0 : 0.25), (fw == EnumFacing.WEST) ? 0.5 : ((fw == EnumFacing.EAST) ? 1.0 : 0.75), 0.75, (fw == EnumFacing.NORTH) ? 0.5 : ((fw == EnumFacing.SOUTH) ? 1.0 : 0.75)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 9 || this.field_174879_c == 12 || this.field_174879_c == 15) {
            final List list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((fw == EnumFacing.EAST) ? 0.5 : 0.0, 0.0, (fw == EnumFacing.SOUTH) ? 0.5 : 0.0, (fw == EnumFacing.WEST) ? 0.5 : 1.0, 1.0, (fw == EnumFacing.NORTH) ? 0.5 : 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (this.field_174879_c == 9) {
                list.add(new AxisAlignedBB((fw == EnumFacing.WEST || fl == EnumFacing.EAST) ? 0.5 : 0.0, 0.5, (fw == EnumFacing.NORTH || fl == EnumFacing.SOUTH) ? 0.5 : 0.0, (fw == EnumFacing.EAST || fl == EnumFacing.WEST) ? 0.5 : 1.0, 1.0, (fw == EnumFacing.SOUTH || fl == EnumFacing.NORTH) ? 0.5 : 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            else if (this.field_174879_c == 12) {
                list.add(new AxisAlignedBB((fw == EnumFacing.WEST) ? 0.5 : 0.0, 0.5, (fw == EnumFacing.NORTH) ? 0.5 : 0.0, (fw == EnumFacing.EAST) ? 0.5 : 1.0, 1.0, (fw == EnumFacing.SOUTH) ? 0.5 : 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            else {
                list.add(new AxisAlignedBB((fw == EnumFacing.WEST || fl == EnumFacing.WEST) ? 0.5 : 0.0, 0.5, (fw == EnumFacing.NORTH || fl == EnumFacing.NORTH) ? 0.5 : 0.0, (fw == EnumFacing.EAST || fl == EnumFacing.EAST) ? 0.5 : 1.0, 1.0, (fw == EnumFacing.SOUTH || fl == EnumFacing.SOUTH) ? 0.5 : 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            return list;
        }
        if (this.field_174879_c == 47) {
            final List list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((fl == EnumFacing.EAST) ? 0.5 : ((fl == EnumFacing.WEST) ? 0.375 : 0.0), 0.0, (fl == EnumFacing.SOUTH) ? 0.5 : ((fl == EnumFacing.NORTH) ? 0.375 : 0.0), (fl == EnumFacing.WEST) ? 0.5 : ((fl == EnumFacing.EAST) ? 0.625 : 1.0), 1.0, (fl == EnumFacing.NORTH) ? 0.5 : ((fl == EnumFacing.SOUTH) ? 0.625 : 1.0)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            list.add(new AxisAlignedBB((fl == EnumFacing.EAST) ? 0.625 : ((fw == EnumFacing.EAST) ? 0.875 : 0.0), 0.0, (fl == EnumFacing.SOUTH) ? 0.625 : ((fw == EnumFacing.SOUTH) ? 0.875 : 0.0), (fl == EnumFacing.WEST) ? 0.375 : ((fw == EnumFacing.WEST) ? 0.125 : 1.0), 1.0, (fl == EnumFacing.NORTH) ? 0.375 : ((fw == EnumFacing.NORTH) ? 0.125 : 1.0)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if (this.field_174879_c == 53) {
            final List list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB((fl == EnumFacing.WEST) ? 0.5 : ((fl == EnumFacing.EAST) ? 0.375 : 0.0), 0.0, (fl == EnumFacing.NORTH) ? 0.5 : ((fl == EnumFacing.SOUTH) ? 0.375 : 0.0), (fl == EnumFacing.EAST) ? 0.5 : ((fl == EnumFacing.WEST) ? 0.625 : 1.0), 1.0, (fl == EnumFacing.SOUTH) ? 0.5 : ((fl == EnumFacing.NORTH) ? 0.625 : 1.0)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            list.add(new AxisAlignedBB((fl == EnumFacing.WEST) ? 0.625 : ((fw == EnumFacing.EAST) ? 0.875 : 0.0), 0.0, (fl == EnumFacing.NORTH) ? 0.625 : ((fw == EnumFacing.SOUTH) ? 0.875 : 0.0), (fl == EnumFacing.EAST) ? 0.375 : ((fw == EnumFacing.WEST) ? 0.125 : 1.0), 1.0, (fl == EnumFacing.SOUTH) ? 0.375 : ((fw == EnumFacing.NORTH) ? 0.125 : 1.0)).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        return null;
    }
    
    @Override
    public boolean isOverrideBox(final AxisAlignedBB box, final EntityPlayer player, final RayTraceResult mop, final ArrayList<AxisAlignedBB> list) {
        return false;
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedColisionBounds() {
        return this.getAdvancedSelectionBounds();
    }
    
    @Override
    public int[] getEnergyPos() {
        return new int[] { 5, 23, 41 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 18 };
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return false;
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<IMultiblockRecipe> process) {
        return false;
    }
    
    @Override
    public void doProcessOutput(ItemStack output) {
        final BlockPos pos = this.func_174877_v().func_177967_a(this.facing, -1);
        final TileEntity inventoryTile = this.field_145850_b.func_175625_s(pos);
        if (inventoryTile != null) {
            output = Utils.insertStackIntoInventory(inventoryTile, output, this.facing.func_176734_d());
        }
        if (!output.func_190926_b()) {
            Utils.dropStackAtPos(this.field_145850_b, pos, output, this.facing);
        }
    }
    
    @Override
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    @Override
    public void onProcessFinish(final MultiblockProcess<IMultiblockRecipe> process) {
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 0;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 0;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<IMultiblockRecipe> process) {
        return 0.0f;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return null;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return false;
    }
    
    @Override
    public int getSlotLimit(final int slot) {
        return 0;
    }
    
    @Override
    public int[] getOutputSlots() {
        return new int[0];
    }
    
    @Override
    public int[] getOutputTanks() {
        return new int[0];
    }
    
    @Override
    public IFluidTank[] getInternalTanks() {
        return null;
    }
    
    @Override
    protected IFluidTank[] getAccessibleFluidTanks(final EnumFacing side) {
        return new IFluidTank[0];
    }
    
    @Override
    protected boolean canFillTankFrom(final int iTank, final EnumFacing side, final FluidStack resources) {
        return false;
    }
    
    @Override
    protected boolean canDrainTankFrom(final int iTank, final EnumFacing side) {
        return false;
    }
    
    @Override
    public void doGraphicalUpdates(final int slot) {
        this.func_70296_d();
        this.markContainingBlockForUpdate(null);
    }
    
    @Override
    public IMultiblockRecipe findRecipeForInsertion(final ItemStack inserting) {
        return null;
    }
    
    @Override
    protected IMultiblockRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return null;
    }
    
    @Override
    public void disassemble() {
        super.disassemble();
        final BlockPos wheelPos = this.getBlockPosForPos(31);
        final TileEntity center = this.field_145850_b.func_175625_s(wheelPos);
        if (center instanceof TileEntityBucketWheel) {
            this.field_145850_b.func_175641_c(center.func_174877_v(), center.func_145838_q(), 0, 0);
        }
    }
}
