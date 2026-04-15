// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.stone;

import blusunrize.immersiveengineering.common.blocks.TileEntityMultiblockPart;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBlastFurnacePreheater;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import net.minecraftforge.items.IItemHandler;

public class TileEntityBlastFurnaceAdvanced extends TileEntityBlastFurnace
{
    private static final int[] size;
    IItemHandler inputHandler;
    IItemHandler outputHandler;
    IItemHandler slagHandler;
    
    public TileEntityBlastFurnaceAdvanced() {
        super(TileEntityBlastFurnaceAdvanced.size);
        this.inputHandler = (IItemHandler)new IEInventoryHandler(2, this, 0, new boolean[] { true, true }, new boolean[] { false, false });
        this.outputHandler = (IItemHandler)new IEInventoryHandler(1, this, 2, new boolean[] { false }, new boolean[] { true });
        this.slagHandler = (IItemHandler)new IEInventoryHandler(1, this, 3, new boolean[] { false }, new boolean[] { true });
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (!this.field_145850_b.field_72995_K && this.field_145850_b.func_82737_E() % 8L == 0L && !this.isDummy()) {
            final TileEntity inventoryFront = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177967_a(this.facing, 2).func_177982_a(0, -1, 0));
            if (!((ItemStack)this.inventory.get(2)).func_190926_b()) {
                ItemStack stack = (ItemStack)this.inventory.get(2);
                if (inventoryFront != null) {
                    stack = Utils.insertStackIntoInventory(inventoryFront, stack, this.facing.func_176734_d());
                }
                this.inventory.set(2, (Object)stack);
            }
            final TileEntity inventoryBack = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177967_a(this.facing, -2).func_177982_a(0, -1, 0));
            if (!((ItemStack)this.inventory.get(3)).func_190926_b()) {
                ItemStack stack2 = (ItemStack)this.inventory.get(3);
                if (inventoryBack != null) {
                    stack2 = Utils.insertStackIntoInventory(inventoryBack, stack2, this.facing);
                }
                this.inventory.set(3, (Object)stack2);
            }
        }
    }
    
    @Override
    public float[] getBlockBounds() {
        if (this.field_174879_c % 9 == 4 || this.field_174879_c == 1 || this.field_174879_c == 10 || this.field_174879_c == 31) {
            return new float[] { 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f };
        }
        float xMin = 0.0f;
        final float yMin = 0.0f;
        float zMin = 0.0f;
        float xMax = 1.0f;
        float yMax = 1.0f;
        float zMax = 1.0f;
        if (this.field_174879_c == 7) {
            xMin = ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.1875f : 0.0f);
            xMax = ((this.facing.func_176740_k() == EnumFacing.Axis.Z) ? 0.8125f : 1.0f);
            zMin = ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.1875f : 0.0f);
            zMax = ((this.facing.func_176740_k() == EnumFacing.Axis.X) ? 0.8125f : 1.0f);
            yMax = 0.8125f;
        }
        else {
            float indent = 1.0f;
            if (this.field_174879_c < 9) {
                indent = ((this.field_174879_c > 2 && this.field_174879_c < 6) ? 0.5f : 0.3125f);
            }
            else if (this.field_174879_c < 18) {
                indent = 0.5f;
            }
            else if (this.field_174879_c < 27) {
                indent = 0.375f;
            }
            if ((this.field_174879_c % 9 < 3 && this.facing == EnumFacing.WEST) || (this.field_174879_c % 9 > 5 && this.facing == EnumFacing.EAST) || (this.field_174879_c % 3 == 2 && this.facing == EnumFacing.SOUTH) || (this.field_174879_c % 3 == 0 && this.facing == EnumFacing.NORTH)) {
                xMin = 1.0f - indent;
            }
            if ((this.field_174879_c % 9 < 3 && this.facing == EnumFacing.EAST) || (this.field_174879_c % 9 > 5 && this.facing == EnumFacing.WEST) || (this.field_174879_c % 3 == 2 && this.facing == EnumFacing.NORTH) || (this.field_174879_c % 3 == 0 && this.facing == EnumFacing.SOUTH)) {
                xMax = indent;
            }
            if ((this.field_174879_c % 9 < 3 && this.facing == EnumFacing.SOUTH) || (this.field_174879_c % 9 > 5 && this.facing == EnumFacing.NORTH) || (this.field_174879_c % 3 == 2 && this.facing == EnumFacing.EAST) || (this.field_174879_c % 3 == 0 && this.facing == EnumFacing.WEST)) {
                zMin = 1.0f - indent;
            }
            if ((this.field_174879_c % 9 < 3 && this.facing == EnumFacing.NORTH) || (this.field_174879_c % 9 > 5 && this.facing == EnumFacing.SOUTH) || (this.field_174879_c % 3 == 2 && this.facing == EnumFacing.WEST) || (this.field_174879_c % 3 == 0 && this.facing == EnumFacing.EAST)) {
                zMax = indent;
            }
        }
        return new float[] { xMin, yMin, zMin, xMax, yMax, zMax };
    }
    
    @Override
    public ItemStack getOriginalBlock() {
        if (this.field_174879_c == 31) {
            return new ItemStack((Block)Blocks.field_150438_bZ);
        }
        return new ItemStack((Block)IEContent.blockStoneDecoration, 1, 2);
    }
    
    @Override
    protected int getProcessSpeed() {
        int i = 1;
        for (int j = 0; j < 2; ++j) {
            final EnumFacing phf = (j == 0) ? this.facing.func_176746_e() : this.facing.func_176735_f();
            final BlockPos pos = this.func_174877_v().func_177982_a(0, -1, 0).func_177967_a(phf, 2);
            final TileEntity te = Utils.getExistingTileEntity(this.field_145850_b, pos);
            if (te instanceof TileEntityBlastFurnacePreheater && ((TileEntityBlastFurnacePreheater)te).facing == phf.func_176734_d()) {
                i += ((TileEntityBlastFurnacePreheater)te).doSpeedup();
            }
        }
        return i;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if ((this.field_174879_c == 1 || this.field_174879_c == 7 || this.field_174879_c == 31) && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            final TileEntityBlastFurnaceAdvanced master = ((TileEntityMultiblockPart<TileEntityBlastFurnaceAdvanced>)this).master();
            return master != null && ((this.field_174879_c == 31 && facing == EnumFacing.UP) || (this.field_174879_c == 1 && facing == master.facing) || (this.field_174879_c == 7 && facing == master.facing.func_176734_d()));
        }
        return super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if ((this.field_174879_c != 1 && this.field_174879_c != 7 && this.field_174879_c != 31) || capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        final TileEntityBlastFurnaceAdvanced master = ((TileEntityMultiblockPart<TileEntityBlastFurnaceAdvanced>)this).master();
        if (master == null) {
            return null;
        }
        if (this.field_174879_c == 31 && facing == EnumFacing.UP) {
            return (T)master.inputHandler;
        }
        if (this.field_174879_c == 1 && facing == master.facing) {
            return (T)master.outputHandler;
        }
        if (this.field_174879_c == 7 && facing == master.facing.func_176734_d()) {
            return (T)master.slagHandler;
        }
        return null;
    }
    
    static {
        size = new int[] { 4, 3, 3 };
    }
}
