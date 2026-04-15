// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.agriculture;

import com.buuz135.industrial.utils.ItemStackUtils;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.FakePlayer;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemDye;
import net.minecraft.util.EnumHand;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.util.math.BlockPos;
import com.buuz135.industrial.utils.BlockUtils;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class CropEnrichMaterialInjectorTile extends WorkingAreaElectricMachine
{
    private static String NBT_POINTER;
    private ItemStackHandler inFert;
    private int pointer;
    
    public CropEnrichMaterialInjectorTile() {
        super(CropEnrichMaterialInjectorTile.class.getName().hashCode());
        this.pointer = 0;
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.inFert = new ItemStackHandler(12) {
            protected void onContentsChanged(final int slot) {
                CropEnrichMaterialInjectorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.inFert, EnumDyeColor.GREEN, "Fertilizer input", 93, 25, 4, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return CropEnrichMaterialInjectorTile.this.isValidFertilizer(stack);
            }
            
            public boolean canExtractItem(final int slot) {
                return false;
            }
        });
        this.addInventoryToStorage(this.inFert, "inFert");
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final List<BlockPos> blockPos = BlockUtils.getBlockPosInAABB(this.getWorkingArea());
        boolean needsToIncrease = true;
        if (this.pointer >= blockPos.size()) {
            this.pointer = 0;
        }
        if (this.pointer < blockPos.size()) {
            final BlockPos pos = blockPos.get(this.pointer);
            if (!this.field_145850_b.func_175623_d(pos)) {
                final ItemStack stack = this.getFirstItem();
                if (!stack.func_190926_b()) {
                    final FakePlayer player = IndustrialForegoing.getFakePlayer(this.field_145850_b);
                    if (ItemDye.applyBonemeal(stack, this.field_145850_b, pos, (EntityPlayer)player, EnumHand.MAIN_HAND)) {
                        needsToIncrease = false;
                    }
                }
            }
        }
        else {
            this.pointer = 0;
        }
        if (needsToIncrease) {
            ++this.pointer;
        }
        return 1.0f;
    }
    
    private ItemStack getFirstItem() {
        for (int i = 0; i < this.inFert.getSlots(); ++i) {
            if (!this.inFert.getStackInSlot(i).func_190926_b()) {
                return this.inFert.getStackInSlot(i);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        final NBTTagCompound tagCompound = super.func_189515_b(compound);
        tagCompound.func_74768_a(CropEnrichMaterialInjectorTile.NBT_POINTER, this.pointer);
        return tagCompound;
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        if (!compound.func_74764_b(CropEnrichMaterialInjectorTile.NBT_POINTER)) {
            this.pointer = 0;
        }
        else {
            this.pointer = compound.func_74762_e(CropEnrichMaterialInjectorTile.NBT_POINTER);
        }
    }
    
    public boolean isValidFertilizer(final ItemStack stack) {
        return stack.func_77973_b().getRegistryName().toString().equals("forestry:fertilizer_compound") || (stack.func_77973_b().equals(Items.field_151100_aR) && stack.func_77960_j() == 15) || stack.func_77973_b().equals(ItemRegistry.fertilizer) || ItemStackUtils.isStackOreDict(stack, "fertilizer");
    }
    
    static {
        CropEnrichMaterialInjectorTile.NBT_POINTER = "pointer";
    }
}
