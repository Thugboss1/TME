// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tileentity;

import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import de.teamlapen.vampirism.core.ModFluids;
import java.util.Iterator;
import net.minecraft.world.IBlockAccess;
import de.teamlapen.lib.lib.inventory.InventoryHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.general.BloodConversionRegistry;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.ITickable;
import de.teamlapen.lib.lib.tile.InventoryTileEntity;

public class TileGrinder extends InventoryTileEntity implements ITickable
{
    private int cooldownPull;
    private int cooldownProcess;
    private IItemHandler itemHandler;
    
    private static boolean canProcess(final ItemStack stack) {
        return BloodConversionRegistry.getImpureBloodValue(stack) > 0;
    }
    
    protected static List<EntityItem> getCaptureItems(final World worldIn, final BlockPos pos) {
        final int posX = pos.func_177958_n();
        final int posY = pos.func_177956_o();
        final int posZ = pos.func_177952_p();
        return worldIn.func_175647_a((Class)EntityItem.class, new AxisAlignedBB((double)posX, posY + 0.5, (double)posZ, posX + 1.0, posY + 1.5, posZ + 1.0), EntitySelectors.field_94557_a);
    }
    
    public TileGrinder() {
        super(new InventorySlot[] { new InventorySlot(TileGrinder::canProcess, 80, 34) });
        this.cooldownPull = 0;
        this.cooldownProcess = 0;
        this.itemHandler = (IItemHandler)new InvWrapper((IInventory)this);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if ((facing == null || facing != EnumFacing.DOWN) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this.itemHandler;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public String func_70005_c_() {
        return "tile.vampirism.blood_grinder.name";
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return ((facing == null || facing != EnumFacing.DOWN) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) || super.hasCapability((Capability)capability, facing);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound tagCompound) {
        super.func_145839_a(tagCompound);
        this.cooldownPull = tagCompound.func_74762_e("cooldown_pull");
        this.cooldownProcess = tagCompound.func_74762_e("cooldown_process");
    }
    
    public void func_73660_a() {
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            --this.cooldownPull;
            if (this.cooldownPull <= 0) {
                this.cooldownPull = 10;
                this.updatePull();
            }
            --this.cooldownProcess;
            if (this.cooldownProcess <= 0) {
                this.cooldownProcess = 10;
                this.updateProcess();
            }
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        compound.func_74768_a("cooldown_pull", this.cooldownPull);
        compound.func_74768_a("cooldown_process", this.cooldownProcess);
        return super.func_189515_b(compound);
    }
    
    private boolean pullItems() {
        final IItemHandler handler = InventoryHelper.tryGetItemHandler((IBlockAccess)this.field_145850_b, this.field_174879_c.func_177984_a(), EnumFacing.DOWN);
        if (handler != null) {
            for (int i = 0; i < handler.getSlots(); ++i) {
                ItemStack extracted = handler.extractItem(i, 1, true);
                if (!extracted.func_190926_b()) {
                    for (int j = 0; j < this.itemHandler.getSlots(); ++j) {
                        final ItemStack simulated = this.itemHandler.insertItem(j, extracted, true);
                        if (simulated.func_190926_b()) {
                            extracted = handler.extractItem(i, 1, false);
                            this.itemHandler.insertItem(j, extracted, false);
                            return true;
                        }
                    }
                }
            }
        }
        for (final EntityItem entityItem : getCaptureItems(this.field_145850_b, this.field_174879_c)) {
            final ItemStack stack = entityItem.func_92059_d();
            for (int k = 0; k < this.itemHandler.getSlots(); ++k) {
                ItemStack stack2 = this.itemHandler.insertItem(k, stack, true);
                if (stack2.func_190926_b()) {
                    stack2 = this.itemHandler.insertItem(k, stack, false);
                    if (stack2.func_190916_E() < stack.func_190916_E()) {
                        entityItem.func_70106_y();
                    }
                    else {
                        entityItem.func_92058_a(stack2);
                    }
                    return true;
                }
            }
        }
        return false;
    }
    
    private void updateProcess() {
        if (!this.func_191420_l()) {
            for (int i = 0; i < this.itemHandler.getSlots(); ++i) {
                final ItemStack stack = this.itemHandler.extractItem(i, 1, true);
                final int blood = BloodConversionRegistry.getImpureBloodValue(stack);
                if (blood > 0) {
                    final FluidStack fluid = new FluidStack(ModFluids.impure_blood, blood);
                    final IFluidHandler handler = FluidUtil.getFluidHandler(this.func_145831_w(), this.field_174879_c.func_177977_b(), EnumFacing.UP);
                    if (handler != null) {
                        final int filled = handler.fill(fluid, false);
                        if (filled >= 0.9f * blood) {
                            final ItemStack extractedStack = this.itemHandler.extractItem(i, 1, false);
                            handler.fill(fluid, true);
                            this.cooldownProcess = MathHelper.func_76125_a(20 * filled / 100, 20, 100);
                        }
                    }
                }
            }
        }
    }
    
    private boolean updatePull() {
        if (!this.isFull()) {
            final boolean flag = this.pullItems();
            if (flag) {
                this.cooldownPull = 20;
            }
            return flag;
        }
        return false;
    }
}
