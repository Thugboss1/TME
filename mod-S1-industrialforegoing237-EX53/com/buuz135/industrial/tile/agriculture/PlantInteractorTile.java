// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import java.util.ArrayList;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.block.IGrowable;
import net.minecraftforge.common.IPlantable;
import net.minecraft.util.math.BlockPos;
import com.buuz135.industrial.proxy.BlockRegistry;
import com.buuz135.industrial.utils.BlockUtils;
import com.buuz135.industrial.utils.ItemStackUtils;
import com.buuz135.industrial.utils.WorkUtils;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.ndrei.teslacorelib.inventory.FluidTankType;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.fluids.IFluidTank;
import java.util.List;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class PlantInteractorTile extends WorkingAreaElectricMachine
{
    public static final List<PlantInteractorTile> WORKING_TILES;
    private static String NBT_POINTER;
    private IFluidTank sludge;
    private ItemStackHandler outItems;
    private int pointer;
    private boolean hasWorked;
    
    public PlantInteractorTile() {
        super(PlantInteractorTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.sludge = this.addSimpleFluidTank(8000, "Sludge Tank", EnumDyeColor.BLACK, 50, 25, FluidTankType.OUTPUT, fluidStack -> false, fluidStack -> true);
        this.outItems = (ItemStackHandler)this.addSimpleInventory(12, "output_items", EnumDyeColor.ORANGE, "output_items", new BoundingRectangle(93, 25, 72, 54), (stack, integer) -> false, (stack, integer) -> true, false, (Integer)null);
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        if (ItemStackUtils.isInventoryFull(this.outItems)) {
            return 0.0f;
        }
        this.hasWorked = false;
        final List<BlockPos> blockPos = BlockUtils.getBlockPosInAABB(this.getWorkingArea());
        if (this.pointer >= blockPos.size() / (BlockRegistry.plantInteractorBlock.getHeight() + 1)) {
            this.pointer = 0;
        }
        if (this.pointer < blockPos.size()) {
            final BlockPos pointerPos = blockPos.get(this.pointer);
            for (int i = 0; i < BlockRegistry.plantInteractorBlock.getHeight() + 1; ++i) {
                final BlockPos tempPos = new BlockPos(pointerPos.func_177958_n(), pointerPos.func_177956_o() + i, pointerPos.func_177952_p());
                if (BlockUtils.canBlockBeBroken(this.field_145850_b, tempPos)) {
                    final IBlockState tempState = this.field_145850_b.func_180495_p(tempPos);
                    if (tempState.func_177230_c() instanceof IPlantable || tempState.func_177230_c() instanceof IGrowable) {
                        final FakePlayer player = IndustrialForegoing.getFakePlayer(this.field_145850_b, tempPos.func_177984_a());
                        player.field_71071_by.func_174888_l();
                        PlantInteractorTile.WORKING_TILES.add(this);
                        tempState.func_177230_c().func_180639_a(this.field_145850_b, tempPos, tempState, (EntityPlayer)player, EnumHand.MAIN_HAND, EnumFacing.UP, 0.0f, 0.0f, 0.0f);
                        ForgeHooks.onRightClickBlock((EntityPlayer)player, EnumHand.MAIN_HAND, tempPos, EnumFacing.UP, new Vec3d(0.0, 0.0, 0.0));
                        for (final ItemStack stack : player.field_71071_by.field_70462_a) {
                            if (!stack.func_190926_b()) {
                                ItemHandlerHelper.insertItem((IItemHandler)this.outItems, stack, false);
                                this.sludge.fill(new FluidStack((Fluid)FluidsRegistry.SLUDGE, 10 * stack.func_190916_E()), true);
                                this.hasWorked = true;
                            }
                        }
                        player.field_71071_by.func_174888_l();
                        PlantInteractorTile.WORKING_TILES.remove(this);
                    }
                }
            }
        }
        ++this.pointer;
        return this.hasWorked ? 1.0f : 0.1f;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound tagCompound = super.func_189515_b(compound);
        tagCompound.func_74768_a(PlantInteractorTile.NBT_POINTER, this.pointer);
        return tagCompound;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.pointer = compound.func_74762_e(PlantInteractorTile.NBT_POINTER);
    }
    
    public void harvestDrops(final BlockEvent.HarvestDropsEvent event) {
        for (final ItemStack stack : event.getDrops()) {
            ItemHandlerHelper.insertItem((IItemHandler)this.outItems, stack, false);
            this.sludge.fill(new FluidStack((Fluid)FluidsRegistry.SLUDGE, 10 * stack.func_190916_E()), true);
        }
        event.getDrops().clear();
        this.hasWorked = true;
    }
    
    static {
        WORKING_TILES = new ArrayList<PlantInteractorTile>();
        PlantInteractorTile.NBT_POINTER = "pointer";
    }
}
