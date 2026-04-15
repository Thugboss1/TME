// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zuxelus.energycontrol.utils.FluidInfo;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraft.item.ItemStack;

public class CrossModBase
{
    public int getProfile() {
        return -1;
    }
    
    public ItemStack getItemStack(final String name) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack getChargedStack(final ItemStack stack) {
        return ItemStack.field_190927_a;
    }
    
    public ICapabilityProvider initCapabilities(final ItemStack stack) {
        return null;
    }
    
    public boolean isWrench(final ItemStack stack) {
        return false;
    }
    
    public boolean isElectricItem(final ItemStack stack) {
        return false;
    }
    
    public double dischargeItem(final ItemStack stack, final double needed, final int tier) {
        return 0.0;
    }
    
    public void addEuInfo(final List<String> tooltip) {
    }
    
    public NBTTagCompound getEnergyData(final TileEntity te) {
        return null;
    }
    
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        return null;
    }
    
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        return null;
    }
    
    public NBTTagCompound getInventoryData(final TileEntity te) {
        return null;
    }
    
    public int getHeat(final World world, final BlockPos pos) {
        return -1;
    }
    
    public ArrayList getHookValues(final TileEntity te) {
        return null;
    }
    
    public void registerBlocks(final RegistryEvent.Register<Block> event) {
    }
    
    public void registerItems(final RegistryEvent.Register<Item> event) {
    }
    
    public void registerModels(final ModelRegistryEvent event) {
    }
    
    public void registerTileEntities() {
    }
    
    public void loadOreInfo() {
    }
}
