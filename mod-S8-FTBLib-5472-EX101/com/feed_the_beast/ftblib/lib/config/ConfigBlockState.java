// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.google.gson.JsonElement;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.block.state.IBlockState;

public class ConfigBlockState extends ConfigValue
{
    public static final String ID = "blockstate";
    private IBlockState value;
    
    public ConfigBlockState(final IBlockState state) {
        this.value = state;
    }
    
    @Override
    public String getId() {
        return "blockstate";
    }
    
    public IBlockState getBlockState() {
        return this.value;
    }
    
    public void setBlockState(final IBlockState state) {
        this.value = state;
    }
    
    @Override
    public String getString() {
        return BlockUtils.getNameFromState(this.getBlockState());
    }
    
    @Override
    public boolean getBoolean() {
        return this.getBlockState() != BlockUtils.AIR_STATE;
    }
    
    @Override
    public int getInt() {
        return Block.func_176210_f(this.getBlockState());
    }
    
    @Override
    public ConfigBlockState copy() {
        return new ConfigBlockState(this.getBlockState());
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        this.value = this.getBlockState();
        nbt.func_74768_a(key, (this.value == BlockUtils.AIR_STATE) ? 0 : Block.func_176210_f(this.value));
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        final int id = nbt.func_74762_e(key);
        this.setBlockState((id == 0) ? BlockUtils.AIR_STATE : Block.func_176220_d(id));
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeBlockState(this.getBlockState());
    }
    
    @Override
    public void readData(final DataIn data) {
        this.setBlockState(data.readBlockState());
    }
    
    @Override
    public boolean isEmpty() {
        return this.getBlockState() == BlockUtils.AIR_STATE;
    }
    
    @Override
    public boolean setValueFromString(@Nullable final ICommandSender sender, final String string, final boolean simulate) {
        if (!simulate) {
            this.setBlockState(BlockUtils.getStateFromName(string));
        }
        return true;
    }
    
    @Override
    public void setValueFromOtherValue(final ConfigValue value) {
        if (value instanceof ConfigBlockState) {
            this.setBlockState(((ConfigBlockState)value).getBlockState());
        }
        else {
            super.setValueFromOtherValue(value);
        }
    }
    
    @Override
    public void setValueFromJson(final JsonElement json) {
        if (json.isJsonPrimitive()) {
            this.setBlockState(BlockUtils.getStateFromName(json.getAsString()));
        }
    }
}
