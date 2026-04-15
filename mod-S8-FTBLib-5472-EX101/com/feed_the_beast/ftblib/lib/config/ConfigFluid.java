// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiSelectFluid;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.Fluid;

public class ConfigFluid extends ConfigValue
{
    public static final String ID = "fluid";
    private Fluid value;
    private Fluid defaultFluid;
    
    public ConfigFluid(@Nullable final Fluid fluid, @Nullable final Fluid def) {
        this.defaultFluid = def;
        this.value = ((fluid == null) ? this.getDefaultFluid() : fluid);
    }
    
    @Override
    public String getId() {
        return "fluid";
    }
    
    @Override
    public String getString() {
        this.value = this.getFluid();
        return (this.value == null) ? "null" : this.value.getName();
    }
    
    @Nullable
    public Fluid getFluid() {
        return this.value;
    }
    
    public void setFluid(@Nullable final Fluid fluid) {
        this.value = ((fluid == null) ? this.getDefaultFluid() : fluid);
    }
    
    @Nullable
    public Fluid getDefaultFluid() {
        return this.defaultFluid;
    }
    
    public void setDefaultFluid(@Nullable final Fluid fluid) {
        this.defaultFluid = fluid;
    }
    
    @Override
    public boolean getBoolean() {
        return this.value != null;
    }
    
    @Override
    public int getInt() {
        return 0;
    }
    
    @Override
    public ConfigFluid copy() {
        return new ConfigFluid(this.getFluid(), this.getDefaultFluid());
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        this.value = this.getFluid();
        if (this.value == null) {
            return (ITextComponent)new TextComponentString("null");
        }
        return (ITextComponent)new TextComponentString(this.value.getLocalizedName(new FluidStack(this.value, 1000)));
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        if (string.equals("null")) {
            if (!simulate) {
                this.setFluid(null);
            }
            return true;
        }
        this.value = FluidRegistry.getFluid(string);
        if (this.value != null) {
            if (!simulate) {
                this.setFluid(this.value);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
        new GuiSelectFluid(gui, this::getDefaultFluid, fluid -> {
            this.setFluid(fluid);
            callback.run();
        }).openGui();
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        this.value = this.getFluid();
        nbt.func_74778_a(key, (this.value == null) ? "" : this.value.getName());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        final String s = nbt.func_74779_i(key);
        this.setFluid(s.isEmpty() ? null : FluidRegistry.getFluid(s));
    }
    
    @Override
    public void writeData(final DataOut data) {
        this.defaultFluid = this.getDefaultFluid();
        data.writeString((this.defaultFluid == null) ? "" : this.defaultFluid.getName());
        this.value = this.getFluid();
        data.writeString((this.value == null) ? "" : this.value.getName());
    }
    
    @Override
    public void readData(final DataIn data) {
        String s = data.readString();
        this.setDefaultFluid(s.isEmpty() ? null : FluidRegistry.getFluid(s));
        s = data.readString();
        this.setFluid(s.isEmpty() ? null : FluidRegistry.getFluid(s));
    }
    
    @Override
    public boolean isEmpty() {
        return this.getFluid() == null;
    }
}
