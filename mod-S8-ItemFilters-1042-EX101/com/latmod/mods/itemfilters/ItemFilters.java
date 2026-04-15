// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters;

import com.latmod.mods.itemfilters.filters.FilterBase;
import com.latmod.mods.itemfilters.net.ItemFiltersNetHandler;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import com.latmod.mods.itemfilters.api.IPaintable;
import com.latmod.mods.itemfilters.filters.AlwaysTrueItemFilter;
import javax.annotation.Nullable;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.latmod.mods.itemfilters.api.IItemFilter;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "itemfilters", name = "Item Filters", version = "1.0.4.2", dependencies = "after:forestry", acceptedMinecraftVersions = "[1.12.2]")
public class ItemFilters
{
    public static final String MOD_ID = "itemfilters";
    public static final String MOD_NAME = "Item Filters";
    public static final String VERSION = "1.0.4.2";
    @Mod.Instance("itemfilters")
    public static ItemFilters INSTANCE;
    @SidedProxy(serverSide = "com.latmod.mods.itemfilters.ItemFiltersCommon", clientSide = "com.latmod.mods.itemfilters.client.ItemFiltersClient")
    public static ItemFiltersCommon PROXY;
    
    @Mod.EventHandler
    public void onPreInit(final FMLPreInitializationEvent event) {
        CapabilityManager.INSTANCE.register((Class)IItemFilter.class, (Capability.IStorage)new Capability.IStorage<IItemFilter>() {
            @Nullable
            public NBTBase writeNBT(final Capability<IItemFilter> capability, final IItemFilter instance, final EnumFacing side) {
                return (instance instanceof INBTSerializable) ? ((INBTSerializable)instance).serializeNBT() : null;
            }
            
            public void readNBT(final Capability<IItemFilter> capability, final IItemFilter instance, final EnumFacing side, final NBTBase nbt) {
                if (nbt != null && instance instanceof INBTSerializable) {
                    ((INBTSerializable)instance).deserializeNBT(nbt);
                }
            }
        }, () -> AlwaysTrueItemFilter.INSTANCE);
        CapabilityManager.INSTANCE.register((Class)IPaintable.class, (Capability.IStorage)new Capability.IStorage<IPaintable>() {
            @Nullable
            public NBTBase writeNBT(final Capability<IPaintable> capability, final IPaintable instance, final EnumFacing side) {
                return (instance instanceof INBTSerializable) ? ((INBTSerializable)instance).serializeNBT() : null;
            }
            
            public void readNBT(final Capability<IPaintable> capability, final IPaintable instance, final EnumFacing side, final NBTBase nbt) {
                if (nbt != null && instance instanceof INBTSerializable) {
                    ((INBTSerializable)instance).deserializeNBT(nbt);
                }
            }
        }, () -> new IPaintable() {
            @Override
            public void paint(final IBlockState paint, final EnumFacing facing, final boolean all) {
            }
            
            @Override
            public IBlockState getPaint() {
                return Blocks.field_150350_a.func_176223_P();
            }
        });
        ItemFiltersNetHandler.init();
        FilterBase.register();
    }
}
