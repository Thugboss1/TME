// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import blusunrize.immersiveengineering.api.crafting.IMultiblockRecipe;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.IEDamageSources;
import blusunrize.immersiveengineering.common.EventHandler;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.Lists;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockCrusher;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import java.util.List;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.api.crafting.CrusherRecipe;

public class TileEntityCrusher extends TileEntityMultiblockMetal<TileEntityCrusher, CrusherRecipe> implements IEBlockInterfaces.ISoundTile, IEBlockInterfaces.IAdvancedSelectionBounds, IEBlockInterfaces.IAdvancedCollisionBounds
{
    public List<ItemStack> inputs;
    public int process;
    public float animation_barrelRotation;
    @SideOnly(Side.CLIENT)
    private AxisAlignedBB renderAABB;
    IItemHandler insertionHandler;
    
    public TileEntityCrusher() {
        super(MultiblockCrusher.instance, new int[] { 3, 3, 5 }, 32000, true);
        this.inputs = new ArrayList<ItemStack>();
        this.process = 0;
        this.animation_barrelRotation = 0.0f;
        this.insertionHandler = (IItemHandler)new MultiblockInventoryHandler_DirectProcessing(this).setProcessStacking(true);
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        if (!descPacket) {
            final NBTTagList invList = nbt.func_150295_c("inputs", 10);
            this.inputs.clear();
            for (int i = 0; i < invList.func_74745_c(); ++i) {
                this.inputs.add(new ItemStack(invList.func_150305_b(i)));
            }
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        if (!descPacket) {
            final NBTTagList invList = new NBTTagList();
            for (final ItemStack s : this.inputs) {
                invList.func_74742_a((NBTBase)s.func_77955_b(new NBTTagCompound()));
            }
            nbt.func_74782_a("inputs", (NBTBase)invList);
        }
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.field_145850_b.field_72995_K && !this.isDummy()) {
            final boolean active = this.shouldRenderAsActive();
            ImmersiveEngineering.proxy.handleTileSound(IESounds.crusher, this, active, 0.5f, 1.0f);
            if (active) {
                this.animation_barrelRotation += 18.0f;
                this.animation_barrelRotation %= 360.0f;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB((double)(this.func_174877_v().func_177958_n() - ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 2 : 1)), (double)this.func_174877_v().func_177956_o(), (double)(this.func_174877_v().func_177952_p() - ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? 2 : 1)), (double)(this.func_174877_v().func_177958_n() + ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 3 : 2)), (double)(this.func_174877_v().func_177956_o() + 3), (double)(this.func_174877_v().func_177952_p() + ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? 3 : 2)));
    }
    
    @Override
    public float[] getBlockBounds() {
        if (this.field_174879_c == 1 || this.field_174879_c == 3 || this.field_174879_c == 4 || this.field_174879_c == 6 || this.field_174879_c == 8 || this.field_174879_c == 11 || this.field_174879_c == 12 || this.field_174879_c == 13 || this.field_174879_c == 14 || this.field_174879_c == 24) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.5f, 1.0f };
        }
        if (this.field_174879_c == 22) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 0.75f, 1.0f };
        }
        if (this.field_174879_c == 37) {
            return new float[] { 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f };
        }
        final EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        if (this.field_174879_c > 15 && this.field_174879_c % 5 > 0 && this.field_174879_c % 5 < 4) {
            float minX = 0.0f;
            float maxX = 1.0f;
            float minZ = 0.0f;
            float maxZ = 1.0f;
            if (this.field_174879_c % 5 == 1) {
                minX = ((fw == EnumFacing.EAST) ? 0.1875f : 0.0f);
                maxX = ((fw == EnumFacing.WEST) ? 0.8125f : 1.0f);
                minZ = ((fw == EnumFacing.SOUTH) ? 0.1875f : 0.0f);
                maxZ = ((fw == EnumFacing.NORTH) ? 0.8125f : 1.0f);
            }
            else if (this.field_174879_c % 5 == 3) {
                minX = ((fw == EnumFacing.WEST) ? 0.1875f : 0.0f);
                maxX = ((fw == EnumFacing.EAST) ? 0.8125f : 1.0f);
                minZ = ((fw == EnumFacing.NORTH) ? 0.1875f : 0.0f);
                maxZ = ((fw == EnumFacing.SOUTH) ? 0.8125f : 1.0f);
            }
            if (this.field_174879_c % 15 / 5 == 0) {
                if (fl == EnumFacing.EAST) {
                    minX = 0.1875f;
                }
                if (fl == EnumFacing.WEST) {
                    maxX = 0.8125f;
                }
                if (fl == EnumFacing.SOUTH) {
                    minZ = 0.1875f;
                }
                if (fl == EnumFacing.NORTH) {
                    maxZ = 0.8125f;
                }
            }
            return new float[] { minX, 0.0f, minZ, maxX, 1.0f, maxZ };
        }
        if (this.field_174879_c == 19) {
            return new float[] { (this.facing == EnumFacing.WEST) ? 0.5f : 0.0f, 0.0f, (this.facing == EnumFacing.NORTH) ? 0.5f : 0.0f, (this.facing == EnumFacing.EAST) ? 0.5f : 1.0f, 1.0f, (this.facing == EnumFacing.SOUTH) ? 0.5f : 1.0f };
        }
        return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
    }
    
    @Override
    public List<AxisAlignedBB> getAdvancedSelectionBounds() {
        if (this.field_174879_c % 15 == 7) {
            return null;
        }
        EnumFacing fl = this.facing;
        EnumFacing fw = this.facing.func_176746_e();
        if (this.mirrored) {
            fw = fw.func_176734_d();
        }
        if (this.field_174879_c == 4) {
            final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            float minX = (fl == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.125f : 0.125f);
            float maxX = (fl == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.875f : 0.25f);
            float minZ = (fl == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.125f : 0.125f);
            float maxZ = (fl == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.875f : 0.25f);
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            minX = ((fl == EnumFacing.WEST) ? 0.625f : ((fl == EnumFacing.EAST) ? 0.125f : 0.75f));
            maxX = ((fl == EnumFacing.EAST) ? 0.375f : ((fl == EnumFacing.WEST) ? 0.875f : 0.875f));
            minZ = ((fl == EnumFacing.NORTH) ? 0.625f : ((fl == EnumFacing.SOUTH) ? 0.125f : 0.75f));
            maxZ = ((fl == EnumFacing.SOUTH) ? 0.375f : ((fl == EnumFacing.NORTH) ? 0.875f : 0.875f));
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if ((this.field_174879_c > 20 && this.field_174879_c < 24) || (this.field_174879_c > 35 && this.field_174879_c < 39)) {
            final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>(3);
            float minY = 0.5f;
            float minX2 = ((this.field_174879_c % 5 == 1 && fw == EnumFacing.EAST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.WEST)) ? 0.4375f : 0.0f;
            float maxX2 = ((this.field_174879_c % 5 == 1 && fw == EnumFacing.WEST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.EAST)) ? 0.5625f : 1.0f;
            float minZ2 = ((this.field_174879_c % 5 == 1 && fw == EnumFacing.SOUTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.NORTH)) ? 0.4375f : 0.0f;
            float maxZ2 = ((this.field_174879_c % 5 == 1 && fw == EnumFacing.NORTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.SOUTH)) ? 0.5625f : 1.0f;
            if (this.field_174879_c > 20 && this.field_174879_c < 24) {
                list.add(new AxisAlignedBB((double)minX2, 0.5, (double)minZ2, (double)maxX2, 0.75, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            else {
                minY = 0.0f;
            }
            minX2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.EAST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.WEST)) ? 0.1875f : (((this.field_174879_c % 5 == 1 && fw == EnumFacing.WEST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.EAST)) ? 0.5625f : 0.0f));
            maxX2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.WEST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.EAST)) ? 0.8125f : (((this.field_174879_c % 5 == 1 && fw == EnumFacing.EAST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.WEST)) ? 0.4375f : 1.0f));
            minZ2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.SOUTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.NORTH)) ? 0.1875f : (((this.field_174879_c % 5 == 1 && fw == EnumFacing.NORTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.SOUTH)) ? 0.5625f : 0.0f));
            maxZ2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.NORTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.SOUTH)) ? 0.8125f : (((this.field_174879_c % 5 == 1 && fw == EnumFacing.SOUTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.NORTH)) ? 0.4375f : 1.0f));
            list.add(new AxisAlignedBB((double)minX2, (double)minY, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            return list;
        }
        if ((this.field_174879_c > 15 && this.field_174879_c < 19) || (this.field_174879_c > 30 && this.field_174879_c < 34) || (this.field_174879_c > 25 && this.field_174879_c < 29) || (this.field_174879_c > 40 && this.field_174879_c < 44)) {
            if (this.field_174879_c % 15 > 9) {
                fl = fl.func_176734_d();
            }
            final List<AxisAlignedBB> list = new ArrayList<AxisAlignedBB>(3);
            float minY = 0.5f;
            float minX2 = ((this.field_174879_c % 5 == 1 && fw == EnumFacing.EAST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.WEST)) ? 0.4375f : ((fl == EnumFacing.EAST) ? 0.4375f : 0.0f);
            float maxX2 = ((this.field_174879_c % 5 == 1 && fw == EnumFacing.WEST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.EAST)) ? 0.5625f : ((fl == EnumFacing.WEST) ? 0.5625f : 1.0f);
            float minZ2 = ((this.field_174879_c % 5 == 1 && fw == EnumFacing.SOUTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.NORTH)) ? 0.4375f : ((fl == EnumFacing.SOUTH) ? 0.4375f : 0.0f);
            float maxZ2 = ((this.field_174879_c % 5 == 1 && fw == EnumFacing.NORTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.SOUTH)) ? 0.5625f : ((fl == EnumFacing.NORTH) ? 0.5625f : 1.0f);
            if ((this.field_174879_c > 15 && this.field_174879_c < 19) || (this.field_174879_c > 25 && this.field_174879_c < 29)) {
                list.add(new AxisAlignedBB((double)minX2, 0.5, (double)minZ2, (double)maxX2, 0.75, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            }
            else {
                minY = 0.0f;
            }
            if (this.field_174879_c / 15 > 9) {
                fl = fl.func_176734_d();
            }
            minX2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.EAST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.WEST)) ? 0.1875f : ((fl == EnumFacing.EAST) ? 0.1875f : ((fl == EnumFacing.WEST) ? 0.5625f : 0.0f)));
            maxX2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.WEST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.EAST)) ? 0.8125f : ((fl == EnumFacing.WEST) ? 0.8125f : ((fl == EnumFacing.EAST) ? 0.4375f : 1.0f)));
            minZ2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.SOUTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.NORTH)) ? 0.1875f : ((fl == EnumFacing.SOUTH) ? 0.1875f : ((fl == EnumFacing.NORTH) ? 0.5625f : 0.0f)));
            maxZ2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.NORTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.SOUTH)) ? 0.8125f : ((fl == EnumFacing.NORTH) ? 0.8125f : ((fl == EnumFacing.SOUTH) ? 0.4375f : 1.0f)));
            list.add(new AxisAlignedBB((double)minX2, (double)minY, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
            if (this.field_174879_c != 17 && this.field_174879_c != 32 && this.field_174879_c != 27 && this.field_174879_c != 42) {
                minX2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.EAST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.WEST)) ? 0.1875f : ((fl == EnumFacing.EAST) ? 0.4375f : ((fl == EnumFacing.WEST) ? 0.0f : 0.5625f)));
                maxX2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.WEST) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.EAST)) ? 0.8125f : ((fl == EnumFacing.WEST) ? 0.5625f : ((fl == EnumFacing.EAST) ? 1.0f : 0.4375f)));
                minZ2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.SOUTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.NORTH)) ? 0.1875f : ((fl == EnumFacing.SOUTH) ? 0.4375f : ((fl == EnumFacing.NORTH) ? 0.0f : 0.5625f)));
                maxZ2 = (((this.field_174879_c % 5 == 1 && fw == EnumFacing.NORTH) || (this.field_174879_c % 5 == 3 && fw == EnumFacing.SOUTH)) ? 0.8125f : ((fl == EnumFacing.NORTH) ? 0.5625f : ((fl == EnumFacing.SOUTH) ? 1.0f : 0.4375f)));
                list.add(new AxisAlignedBB((double)minX2, (double)minY, (double)minZ2, (double)maxX2, 1.0, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                if (this.field_174879_c % 15 % 10 == 1) {
                    fw = fw.func_176734_d();
                }
                if ((this.field_174879_c > 15 && this.field_174879_c < 19) || (this.field_174879_c > 25 && this.field_174879_c < 29)) {
                    minX2 = ((fl == EnumFacing.WEST) ? 0.5f : ((fl == EnumFacing.EAST) ? 0.25f : ((fw == EnumFacing.EAST) ? 0.5f : 0.25f)));
                    maxX2 = ((fl == EnumFacing.EAST) ? 0.5f : ((fl == EnumFacing.WEST) ? 0.75f : ((fw == EnumFacing.EAST) ? 0.75f : 0.5f)));
                    minZ2 = ((fl == EnumFacing.NORTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 0.25f : ((fw == EnumFacing.SOUTH) ? 0.5f : 0.25f)));
                    maxZ2 = ((fl == EnumFacing.SOUTH) ? 0.5f : ((fl == EnumFacing.NORTH) ? 0.75f : ((fw == EnumFacing.SOUTH) ? 0.75f : 0.5f)));
                    list.add(new AxisAlignedBB((double)minX2, 0.0, (double)minZ2, (double)maxX2, 0.5, (double)maxZ2).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
                }
            }
            return list;
        }
        if (this.field_174879_c == 1 || this.field_174879_c == 3 || this.field_174879_c == 11 || this.field_174879_c == 13) {
            final List<AxisAlignedBB> list = Lists.newArrayList((Object[])new AxisAlignedBB[] { new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.5, 1.0).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()) });
            if (this.field_174879_c % 15 > 9) {
                fl = fl.func_176734_d();
            }
            if (this.field_174879_c % 15 % 10 == 1) {
                fw = fw.func_176734_d();
            }
            final float minX = (fl == EnumFacing.WEST) ? 0.5f : ((fl == EnumFacing.EAST) ? 0.25f : ((fw == EnumFacing.EAST) ? 0.5f : 0.25f));
            final float maxX = (fl == EnumFacing.EAST) ? 0.5f : ((fl == EnumFacing.WEST) ? 0.75f : ((fw == EnumFacing.EAST) ? 0.75f : 0.5f));
            final float minZ = (fl == EnumFacing.NORTH) ? 0.5f : ((fl == EnumFacing.SOUTH) ? 0.25f : ((fw == EnumFacing.SOUTH) ? 0.5f : 0.25f));
            final float maxZ = (fl == EnumFacing.SOUTH) ? 0.5f : ((fl == EnumFacing.NORTH) ? 0.75f : ((fw == EnumFacing.SOUTH) ? 0.75f : 0.5f));
            list.add(new AxisAlignedBB((double)minX, 0.5, (double)minZ, (double)maxX, 1.0, (double)maxZ).func_72317_d((double)this.func_174877_v().func_177958_n(), (double)this.func_174877_v().func_177956_o(), (double)this.func_174877_v().func_177952_p()));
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
    public void onEntityCollision(final World world, final Entity entity) {
        final boolean bpos = this.field_174879_c == 16 || this.field_174879_c == 17 || this.field_174879_c == 18 || this.field_174879_c == 21 || this.field_174879_c == 22 || this.field_174879_c == 23 || this.field_174879_c == 26 || this.field_174879_c == 27 || this.field_174879_c == 28;
        if (bpos && !world.field_72995_K && entity != null && !entity.field_70128_L && !this.isRSDisabled()) {
            final TileEntityCrusher master = ((TileEntityMultiblockPart<TileEntityCrusher>)this).master();
            if (master == null) {
                return;
            }
            final Vec3d center = new Vec3d((Vec3i)master.func_174877_v()).func_72441_c(0.5, 0.75, 0.5);
            final AxisAlignedBB crusherInternal = new AxisAlignedBB(center.field_72450_a - 1.0625, center.field_72448_b, center.field_72449_c - 1.0625, center.field_72450_a + 1.0625, center.field_72448_b + 1.25, center.field_72449_c + 1.0625);
            if (!entity.func_174813_aQ().func_72326_a(crusherInternal)) {
                return;
            }
            if (entity instanceof EntityItem && !((EntityItem)entity).func_92059_d().func_190926_b()) {
                final ItemStack stack = ((EntityItem)entity).func_92059_d();
                if (stack.func_190926_b()) {
                    return;
                }
                final CrusherRecipe recipe = master.findRecipeForInsertion(stack);
                if (recipe == null) {
                    return;
                }
                final ItemStack displayStack = recipe.getDisplayStack(stack);
                final MultiblockProcess<CrusherRecipe> process = new MultiblockProcessInWorld<CrusherRecipe>(recipe, 0.5f, Utils.createNonNullItemStackListFromItemStack(displayStack));
                if (((TileEntityMultiblockMetal<T, CrusherRecipe>)master).addProcessToQueue(process, true, true)) {
                    ((TileEntityMultiblockMetal<T, CrusherRecipe>)master).addProcessToQueue(process, false, true);
                    stack.func_190918_g(displayStack.func_190916_E());
                    if (stack.func_190916_E() <= 0) {
                        entity.func_70106_y();
                    }
                }
            }
            else if (entity instanceof EntityLivingBase && (!(entity instanceof EntityPlayer) || !((EntityPlayer)entity).field_71075_bZ.field_75102_a)) {
                final int consumed = master.energyStorage.extractEnergy(80, true);
                if (consumed > 0) {
                    master.energyStorage.extractEnergy(consumed, false);
                    EventHandler.crusherMap.put(entity.func_110124_au(), master);
                    entity.func_70097_a(IEDamageSources.crusher, consumed / 20.0f);
                }
            }
        }
    }
    
    @Override
    public int[] getEnergyPos() {
        return new int[] { 20 };
    }
    
    @Override
    public int[] getRedstonePos() {
        return new int[] { 19 };
    }
    
    @Override
    public boolean isInWorldProcessingMachine() {
        return true;
    }
    
    @Override
    public boolean additionalCanProcessCheck(final MultiblockProcess<CrusherRecipe> process) {
        return true;
    }
    
    @Override
    public void doProcessOutput(ItemStack output) {
        final BlockPos pos = this.func_174877_v().func_177982_a(0, -1, 0).func_177967_a(this.facing, -2);
        final TileEntity inventoryTile = this.field_145850_b.func_175625_s(pos);
        if (inventoryTile != null) {
            output = Utils.insertStackIntoInventory(inventoryTile, output, this.facing);
        }
        if (!output.func_190926_b()) {
            Utils.dropStackAtPos(this.field_145850_b, pos, output, this.facing.func_176734_d());
        }
    }
    
    @Override
    public void doProcessFluidOutput(final FluidStack output) {
    }
    
    @Override
    public void onProcessFinish(final MultiblockProcess<CrusherRecipe> process) {
    }
    
    @Override
    public int getMaxProcessPerTick() {
        return 1;
    }
    
    @Override
    public int getProcessQueueMaxLength() {
        return 2048;
    }
    
    @Override
    public float getMinProcessDistance(final MultiblockProcess<CrusherRecipe> process) {
        return 0.0f;
    }
    
    @Override
    public int[] getCurrentProcessesStep() {
        final TileEntityCrusher master = ((TileEntityMultiblockPart<TileEntityCrusher>)this).master();
        if (master != this && master != null) {
            return master.getCurrentProcessesStep();
        }
        final int[] ia = new int[this.processQueue.size() > 0];
        for (int i = 0; i < ia.length; ++i) {
            ia[i] = this.processQueue.get(i).processTick;
        }
        return ia;
    }
    
    @Override
    public int[] getCurrentProcessesMax() {
        final TileEntityCrusher master = ((TileEntityMultiblockPart<TileEntityCrusher>)this).master();
        if (master != this && master != null) {
            return master.getCurrentProcessesMax();
        }
        final int[] ia = new int[this.processQueue.size() > 0];
        for (int i = 0; i < ia.length; ++i) {
            ia[i] = this.processQueue.get(i).maxTicks;
        }
        return ia;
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
        return null;
    }
    
    @Override
    public int[] getOutputTanks() {
        return null;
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
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (this.field_174879_c > 30 && this.field_174879_c < 44 && this.field_174879_c % 5 > 0 && this.field_174879_c % 5 < 4 && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return this.master() != null;
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (this.field_174879_c <= 30 || this.field_174879_c >= 44 || this.field_174879_c % 5 <= 0 || this.field_174879_c % 5 >= 4 || capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntityCrusher master = ((TileEntityMultiblockPart<TileEntityCrusher>)this).master();
        if (master != null) {
            return (T)master.insertionHandler;
        }
        return null;
    }
    
    @Override
    public CrusherRecipe findRecipeForInsertion(final ItemStack inserting) {
        return CrusherRecipe.findRecipe(inserting);
    }
    
    @Override
    protected CrusherRecipe readRecipeFromNBT(final NBTTagCompound tag) {
        return CrusherRecipe.loadFromNBT(tag);
    }
    
    @Override
    public boolean shoudlPlaySound(final String sound) {
        return this.shouldRenderAsActive();
    }
}
