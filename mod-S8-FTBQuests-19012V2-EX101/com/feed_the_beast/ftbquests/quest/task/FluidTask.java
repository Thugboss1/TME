// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Objects;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.config.ConfigNBT;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigFluid;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraftforge.fluids.FluidStack;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fluids.FluidRegistry;
import com.feed_the_beast.ftbquests.quest.Quest;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.util.ResourceLocation;

public class FluidTask extends Task
{
    public static final ResourceLocation TANK_TEXTURE;
    public Fluid fluid;
    public NBTTagCompound fluidNBT;
    public int amount;
    
    public FluidTask(final Quest quest) {
        super(quest);
        this.fluid = FluidRegistry.WATER;
        this.fluidNBT = null;
        this.amount = 1000;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.FLUID;
    }
    
    @Override
    public long getMaxProgress() {
        return this.amount;
    }
    
    @Override
    public String getMaxProgressString() {
        return getVolumeString(this.amount);
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        nbt.func_74778_a("fluid", this.fluid.getName());
        if (this.amount != 1000) {
            nbt.func_74768_a("amount", this.amount);
        }
        if (this.fluidNBT != null) {
            nbt.func_74782_a("nbt", (NBTBase)this.fluidNBT);
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.fluid = FluidRegistry.getFluid(nbt.func_74779_i("fluid"));
        if (this.fluid == null) {
            this.fluid = FluidRegistry.WATER;
        }
        this.fluidNBT = (NBTTagCompound)nbt.func_74781_a("nbt");
        this.amount = (nbt.func_74764_b("amount") ? ((int)Math.min(2147483647L, nbt.func_74763_f("amount"))) : 1000);
        if (this.amount < 1) {
            this.amount = 1;
        }
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeString(this.fluid.getName());
        data.writeNBT(this.fluidNBT);
        data.writeVarInt(this.amount);
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.fluid = FluidRegistry.getFluid(data.readString());
        if (this.fluid == null) {
            this.fluid = FluidRegistry.WATER;
        }
        this.fluidNBT = data.readNBT();
        this.amount = data.readVarInt();
    }
    
    public FluidStack createFluidStack(final int amount) {
        return new FluidStack(this.fluid, amount, this.fluidNBT);
    }
    
    public static String getVolumeString(final int a) {
        final StringBuilder builder = new StringBuilder();
        if (a >= 1000) {
            if (a % 1000 != 0L) {
                builder.append(a / 1000.0);
            }
            else {
                builder.append(a / 1000);
            }
        }
        else {
            builder.append(a % 1000);
        }
        builder.append(' ');
        if (a < 1000) {
            builder.append('m');
        }
        builder.append('B');
        return builder.toString();
    }
    
    @Override
    public Icon getAltIcon() {
        final FluidStack fluidStack = this.createFluidStack(1000);
        return Icon.getIcon(fluidStack.getFluid().getStill(fluidStack).toString()).withTint(Color4I.rgb(fluidStack.getFluid().getColor(fluidStack))).combineWith(Icon.getIcon(FluidTask.TANK_TEXTURE.toString()));
    }
    
    @Override
    public String getAltTitle() {
        return getVolumeString(this.amount) + " of " + this.createFluidStack(1000).getLocalizedName();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.add("fluid", (ConfigValue)new ConfigFluid(FluidRegistry.WATER, FluidRegistry.WATER) {
            public Fluid getFluid() {
                return FluidTask.this.fluid;
            }
            
            public void setFluid(final Fluid v) {
                FluidTask.this.fluid = v;
            }
        }, (ConfigValue)new ConfigFluid(FluidRegistry.WATER, FluidRegistry.WATER));
        config.add("fluid_nbt", (ConfigValue)new ConfigNBT(null) {
            @Nullable
            public NBTTagCompound getNBT() {
                return FluidTask.this.fluidNBT;
            }
            
            public void setNBT(@Nullable final NBTTagCompound v) {
                FluidTask.this.fluidNBT = v;
            }
        }, (ConfigValue)new ConfigNBT((NBTTagCompound)null));
        config.addInt("amount", () -> this.amount, v -> this.amount = v, 1000, 1, Integer.MAX_VALUE);
    }
    
    @Override
    public boolean canInsertItem() {
        return true;
    }
    
    @Override
    public void drawScreen(@Nullable final TaskData data) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        final Minecraft mc = Minecraft.func_71410_x();
        mc.func_110434_K().func_110577_a(FluidTask.TANK_TEXTURE);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        double x = -0.5;
        double y = -0.5;
        double w = 1.0;
        double h = 1.0;
        double z = 0.0;
        buffer.func_181662_b(x, y + h, z).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + w, y + h, z).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + w, y, z).func_187315_a(1.0, 0.0).func_181675_d();
        buffer.func_181662_b(x, y, z).func_187315_a(0.0, 0.0).func_181675_d();
        tessellator.func_78381_a();
        final double r = (data == null) ? 0.0 : (data.progress / (double)data.task.getMaxProgress());
        if (r > 0.0) {
            x += 0.0078125;
            w -= 0.015625;
            h = r * 30.0 / 32.0;
            y = 0.03125 + (1.0 - r) * 30.0 / 32.0 - 0.5;
            y -= 0.0078125;
            h += 0.015625;
            z = 0.003;
            final FluidStack stack = this.createFluidStack(1000);
            final TextureAtlasSprite sprite = mc.func_147117_R().func_110572_b(stack.getFluid().getStill(stack).toString());
            final int color = stack.getFluid().getColor(stack);
            final int alpha = color >> 24 & 0xFF;
            final int red = color >> 16 & 0xFF;
            final int green = color >> 8 & 0xFF;
            final int blue = color & 0xFF;
            final double u0 = sprite.func_94209_e();
            final double v0 = sprite.func_94206_g() + (sprite.func_94210_h() - sprite.func_94206_g()) * (1.0 - r);
            final double u2 = sprite.func_94212_f();
            final double v2 = sprite.func_94210_h();
            mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
            mc.func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
            buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            buffer.func_181662_b(x, y + h, z).func_187315_a(u0, v2).func_181669_b(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x + w, y + h, z).func_187315_a(u2, v2).func_181669_b(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x + w, y, z).func_187315_a(u2, v0).func_181669_b(red, green, blue, alpha).func_181675_d();
            buffer.func_181662_b(x, y, z).func_187315_a(u0, v0).func_181669_b(red, green, blue, alpha).func_181675_d();
            tessellator.func_78381_a();
            mc.func_110434_K().func_110581_b(TextureMap.field_110575_b).func_174935_a();
        }
    }
    
    @Nullable
    @Override
    public Object getIngredient() {
        return this.createFluidStack(1000);
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    static {
        TANK_TEXTURE = new ResourceLocation("ftbquests", "textures/tasks/tank.png");
    }
    
    public enum ItemDestroyingInventory implements IItemHandler
    {
        INSTANCE;
        
        public int getSlots() {
            return 1;
        }
        
        public ItemStack getStackInSlot(final int slot) {
            return ItemStack.field_190927_a;
        }
        
        public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
            return ItemStack.field_190927_a;
        }
        
        public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
            return ItemStack.field_190927_a;
        }
        
        public int getSlotLimit(final int slot) {
            return 64;
        }
    }
    
    public static class Data extends TaskData<FluidTask> implements IFluidHandler, IFluidTankProperties
    {
        private IFluidTankProperties[] properties;
        
        private Data(final FluidTask t, final QuestData data) {
            super(t, data);
        }
        
        @Override
        public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
            return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY;
        }
        
        @Nullable
        @Override
        public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
            return (T)((capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) ? this : null);
        }
        
        @Override
        public String getProgressString() {
            return FluidTask.getVolumeString((int)this.progress);
        }
        
        public IFluidTankProperties[] getTankProperties() {
            if (this.properties == null) {
                (this.properties = new IFluidTankProperties[1])[0] = (IFluidTankProperties)this;
            }
            return this.properties;
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            if (resource.amount > 0 && !this.isComplete() && ((FluidTask)this.task).fluid == resource.getFluid() && Objects.equals(((FluidTask)this.task).fluidNBT, resource.tag) && ((FluidTask)this.task).quest.canStartTasks(this.data)) {
                final int add = (int)Math.min(resource.amount, ((FluidTask)this.task).amount - this.progress);
                if (add > 0) {
                    if (doFill && !this.data.getFile().isClient()) {
                        this.addProgress(add);
                    }
                    return add;
                }
            }
            return 0;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            return null;
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            return null;
        }
        
        @Override
        public ItemStack insertItem(final ItemStack stack, final boolean singleItem, final boolean simulate, @Nullable final EntityPlayer player) {
            if (this.isComplete()) {
                return stack;
            }
            final IFluidHandlerItem handlerItem = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
            if (handlerItem == null) {
                return stack;
            }
            final FluidStack toDrain = ((FluidTask)this.task).createFluidStack(1000);
            final FluidStack drainedFluid = handlerItem.drain(toDrain, false);
            if (drainedFluid == null || drainedFluid.amount <= 0) {
                return stack;
            }
            IItemHandler inv = (player == null) ? null : ((IItemHandler)player.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null));
            if (inv == null) {
                inv = (IItemHandler)ItemDestroyingInventory.INSTANCE;
            }
            final ItemStack stack2 = stack.func_77946_l();
            FluidActionResult result = FluidUtil.tryFillContainerAndStow(stack2, (IFluidHandler)this, inv, Integer.MAX_VALUE, player, !simulate);
            if (!result.isSuccess()) {
                result = FluidUtil.tryEmptyContainerAndStow(stack2, (IFluidHandler)this, inv, Integer.MAX_VALUE, player, !simulate);
            }
            if (result.isSuccess()) {
                return (player == null) ? ItemStack.field_190927_a : result.getResult();
            }
            return stack;
        }
        
        @Override
        public int getSlotLimit(final int slot) {
            return 1;
        }
        
        @Nullable
        public FluidStack getContents() {
            return ((FluidTask)this.task).createFluidStack((int)this.progress);
        }
        
        public int getCapacity() {
            return ((FluidTask)this.task).amount;
        }
        
        public boolean canFill() {
            return true;
        }
        
        public boolean canDrain() {
            return false;
        }
        
        public boolean canFillFluidType(final FluidStack fluidStack) {
            return ((FluidTask)this.task).fluid == fluidStack.getFluid() && Objects.equals(((FluidTask)this.task).fluidNBT, fluidStack.tag);
        }
        
        public boolean canDrainFluidType(final FluidStack fluidStack) {
            return false;
        }
    }
}
