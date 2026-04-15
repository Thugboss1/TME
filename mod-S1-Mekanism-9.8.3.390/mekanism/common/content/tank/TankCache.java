// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.tank;

import mekanism.common.multiblock.SynchronizedData;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.common.util.FluidContainerUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mekanism.common.multiblock.MultiblockCache;

public class TankCache extends MultiblockCache<SynchronizedTankData>
{
    public NonNullList<ItemStack> inventory;
    public FluidStack fluid;
    public FluidContainerUtils.ContainerEditMode editMode;
    
    public TankCache() {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.editMode = FluidContainerUtils.ContainerEditMode.BOTH;
    }
    
    @Override
    public void apply(final SynchronizedTankData data) {
        data.inventory = this.inventory;
        data.fluidStored = this.fluid;
        data.editMode = this.editMode;
    }
    
    @Override
    public void sync(final SynchronizedTankData data) {
        this.inventory = data.inventory;
        this.fluid = data.fluidStored;
        this.editMode = data.editMode;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.editMode = FluidContainerUtils.ContainerEditMode.values()[nbtTags.func_74762_e("editMode")];
        final NBTTagList tagList = nbtTags.func_150295_c("Items", 10);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        for (int tagCount = 0; tagCount < tagList.func_74745_c(); ++tagCount) {
            final NBTTagCompound tagCompound = tagList.func_150305_b(tagCount);
            final byte slotID = tagCompound.func_74771_c("Slot");
            if (slotID >= 0 && slotID < 2) {
                this.inventory.set((int)slotID, (Object)new ItemStack(tagCompound));
            }
        }
        if (nbtTags.func_74764_b("cachedFluid")) {
            this.fluid = FluidStack.loadFluidStackFromNBT(nbtTags.func_74775_l("cachedFluid"));
        }
    }
    
    @Override
    public void save(final NBTTagCompound nbtTags) {
        nbtTags.func_74768_a("editMode", this.editMode.ordinal());
        final NBTTagList tagList = new NBTTagList();
        for (int slotCount = 0; slotCount < 2; ++slotCount) {
            if (!((ItemStack)this.inventory.get(slotCount)).func_190926_b()) {
                final NBTTagCompound tagCompound = new NBTTagCompound();
                tagCompound.func_74774_a("Slot", (byte)slotCount);
                ((ItemStack)this.inventory.get(slotCount)).func_77955_b(tagCompound);
                tagList.func_74742_a((NBTBase)tagCompound);
            }
        }
        nbtTags.func_74782_a("Items", (NBTBase)tagList);
        if (this.fluid != null) {
            nbtTags.func_74782_a("cachedFluid", (NBTBase)this.fluid.writeToNBT(new NBTTagCompound()));
        }
    }
}
