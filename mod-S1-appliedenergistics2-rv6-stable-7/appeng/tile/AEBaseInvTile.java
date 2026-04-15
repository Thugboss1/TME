// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile;

import javax.annotation.Nullable;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import appeng.util.inv.InvOperation;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTBase;
import javax.annotation.Nonnull;
import net.minecraftforge.items.IItemHandler;
import appeng.util.helpers.ItemHandlerUtil;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.wrapper.EmptyHandler;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.inv.IAEAppEngInventory;

public abstract class AEBaseInvTile extends AEBaseTile implements IAEAppEngInventory
{
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        final IItemHandler inv = this.getInternalInventory();
        if (inv != EmptyHandler.INSTANCE) {
            final NBTTagCompound opt = data.func_74775_l("inv");
            for (int x = 0; x < inv.getSlots(); ++x) {
                final NBTTagCompound item = opt.func_74775_l("item" + x);
                ItemHandlerUtil.setStackInSlot(inv, x, new ItemStack(item));
            }
        }
    }
    
    @Nonnull
    public abstract IItemHandler getInternalInventory();
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        final IItemHandler inv = this.getInternalInventory();
        if (inv != EmptyHandler.INSTANCE) {
            final NBTTagCompound opt = new NBTTagCompound();
            for (int x = 0; x < inv.getSlots(); ++x) {
                final NBTTagCompound item = new NBTTagCompound();
                final ItemStack is = inv.getStackInSlot(x);
                if (!is.func_190926_b()) {
                    is.func_77955_b(item);
                }
                opt.func_74782_a("item" + x, (NBTBase)item);
            }
            data.func_74782_a("inv", (NBTBase)opt);
        }
        return data;
    }
    
    @Override
    public void getDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
        final IItemHandler inv = this.getInternalInventory();
        for (int l = 0; l < inv.getSlots(); ++l) {
            final ItemStack is = inv.getStackInSlot(l);
            if (!is.func_190926_b()) {
                drops.add(is);
            }
        }
    }
    
    @Override
    public abstract void onChangeInventory(final IItemHandler p0, final int p1, final InvOperation p2, final ItemStack p3, final ItemStack p4);
    
    public ITextComponent func_145748_c_() {
        if (this.hasCustomInventoryName()) {
            return (ITextComponent)new TextComponentString(this.getCustomInventoryName());
        }
        return (ITextComponent)new TextComponentTranslation(this.func_145838_q().func_149739_a(), new Object[0]);
    }
    
    @Nonnull
    protected IItemHandler getItemHandlerForSide(@Nonnull final EnumFacing side) {
        return this.getInternalInventory();
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.hasCapability((Capability)capability, facing);
        }
        if (facing == null) {
            return this.getInternalInventory() != EmptyHandler.INSTANCE;
        }
        return this.getItemHandlerForSide(facing) != EmptyHandler.INSTANCE;
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)super.getCapability((Capability)capability, facing);
        }
        if (facing == null) {
            return (T)this.getInternalInventory();
        }
        return (T)this.getItemHandlerForSide(facing);
    }
}
