// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import forestry.core.climate.AbsentClimateState;
import forestry.core.climate.ClimateStateHelper;
import forestry.api.climate.IClimateState;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.inventory.IInventory;
import java.io.IOException;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.PacketBuffer;

public class PacketBufferForestry extends PacketBuffer
{
    public PacketBufferForestry(final ByteBuf wrapped) {
        super(wrapped);
    }
    
    public String readString() {
        return super.func_150789_c(1024);
    }
    
    public void writeItemStacks(final NonNullList<ItemStack> itemStacks) {
        this.func_150787_b(itemStacks.size());
        for (final ItemStack stack : itemStacks) {
            this.func_150788_a(stack);
        }
    }
    
    public NonNullList<ItemStack> readItemStacks() throws IOException {
        final int stackCount = this.func_150792_a();
        final NonNullList<ItemStack> itemStacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (int i = 0; i < stackCount; ++i) {
            itemStacks.add((Object)this.func_150791_c());
        }
        return itemStacks;
    }
    
    public void writeInventory(final IInventory inventory) {
        final int size = inventory.func_70302_i_();
        this.func_150787_b(size);
        for (int i = 0; i < size; ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            this.func_150788_a(stack);
        }
    }
    
    public void readInventory(final IInventory inventory) throws IOException {
        for (int size = this.func_150792_a(), i = 0; i < size; ++i) {
            final ItemStack stack = this.func_150791_c();
            inventory.func_70299_a(i, stack);
        }
    }
    
    public void writeFluidStack(@Nullable final FluidStack fluidStack) {
        if (fluidStack == null) {
            this.func_150787_b(-1);
        }
        else {
            this.func_150787_b(fluidStack.amount);
            this.func_180714_a(fluidStack.getFluid().getName());
        }
    }
    
    @Nullable
    public FluidStack readFluidStack() {
        final int amount = this.func_150792_a();
        if (amount <= 0) {
            return null;
        }
        final String fluidName = this.readString();
        final Fluid fluid = FluidRegistry.getFluid(fluidName);
        if (fluid == null) {
            return null;
        }
        return new FluidStack(fluid, amount);
    }
    
    public void writeEntityById(final Entity entity) {
        this.func_150787_b(entity.func_145782_y());
    }
    
    @Nullable
    public Entity readEntityById(final World world) {
        final int entityId = this.func_150792_a();
        return world.func_73045_a(entityId);
    }
    
    public <T extends Enum<T>> void writeEnum(final T enumValue, final T[] enumValues) {
        if (enumValues.length <= 256) {
            this.writeByte(enumValue.ordinal());
        }
        else {
            this.func_150787_b(enumValue.ordinal());
        }
    }
    
    public <T extends Enum<T>> T readEnum(final T[] enumValues) {
        int ordinal;
        if (enumValues.length <= 256) {
            ordinal = this.readByte();
        }
        else {
            ordinal = this.func_150792_a();
        }
        return enumValues[ordinal];
    }
    
    public void writeStreamable(@Nullable final Object object) {
        if (object != null && object instanceof IStreamable) {
            final IStreamable streamable = (IStreamable)object;
            this.writeBoolean(true);
            streamable.writeData(this);
        }
        else {
            this.writeBoolean(false);
        }
    }
    
    public void writeStreamable(@Nullable final IStreamable streamable) {
        if (streamable != null) {
            this.writeBoolean(true);
            streamable.writeData(this);
        }
        else {
            this.writeBoolean(false);
        }
    }
    
    @Nullable
    public <T extends IStreamable> T readStreamable(final IStreamableFactory<T> factory) throws IOException {
        if (this.readBoolean()) {
            return factory.create(this);
        }
        return null;
    }
    
    public <T extends IStreamable> void writeStreamables(@Nullable final List<T> streamables) {
        if (streamables == null) {
            this.func_150787_b(0);
        }
        else {
            this.func_150787_b(streamables.size());
            for (final IStreamable streamable : streamables) {
                this.writeStreamable(streamable);
            }
        }
    }
    
    public <T extends IStreamable> void readStreamables(final List<T> outputList, final IStreamableFactory<T> factory) throws IOException {
        outputList.clear();
        final int length = this.func_150792_a();
        if (length > 0) {
            for (int i = 0; i < length; ++i) {
                final T streamable = this.readStreamable(factory);
                outputList.add(streamable);
            }
        }
    }
    
    public void writeClimateState(final IClimateState climateState) {
        if (climateState.isPresent()) {
            this.writeBoolean(true);
            this.writeFloat(climateState.getTemperature());
            this.writeFloat(climateState.getHumidity());
            this.writeBoolean(climateState.isMutable());
        }
        else {
            this.writeBoolean(false);
        }
    }
    
    public IClimateState readClimateState() {
        if (this.readBoolean()) {
            return ClimateStateHelper.of(this.readFloat(), this.readFloat(), this.readBoolean());
        }
        return AbsentClimateState.INSTANCE;
    }
    
    public interface IStreamableFactory<T extends IStreamable>
    {
        T create(final PacketBufferForestry p0) throws IOException;
    }
}
