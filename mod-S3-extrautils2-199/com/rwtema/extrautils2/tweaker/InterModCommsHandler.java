// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.util.ResourceLocation;
import crafttweaker.api.data.IData;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.data.DataMap;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.fml.common.LoaderState;
import net.minecraftforge.fml.common.Loader;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("extrautilities2.Tweaker.InterModCommsHandler")
public class InterModCommsHandler
{
    public static boolean checkEnqueuing() {
        if (Loader.instance().hasReachedState(LoaderState.POSTINITIALIZATION)) {
            CraftTweakerAPI.logError("IMC Message is being sent too late.");
            return false;
        }
        return true;
    }
    
    @ZenMethod
    public static boolean sendMessageString(final String mod, final String key, final String message) {
        return checkEnqueuing() && FMLInterModComms.sendMessage(mod, key, message);
    }
    
    @ZenMethod
    public static boolean sendMessageItemStack(final String mod, final String key, final IItemStack stack) {
        return checkEnqueuing() && FMLInterModComms.sendMessage(mod, key, (ItemStack)stack.getInternal());
    }
    
    @ZenMethod
    public static boolean sendMessageNBT(final String mod, final String key, final DataMap dataMap) {
        final NBTTagCompound nbtData = (NBTTagCompound)NBTConverter.from((IData)dataMap);
        return checkEnqueuing() && FMLInterModComms.sendMessage(mod, key, nbtData);
    }
    
    @ZenMethod
    public static boolean sendMessageResourceLocation(final String mod, final String key, final String resourceLocation) {
        return checkEnqueuing() && FMLInterModComms.sendMessage(mod, key, new ResourceLocation(resourceLocation));
    }
    
    @ZenMethod
    public static void sendRuntimeMessageString(final String mod, final String key, final String message) {
        FMLInterModComms.sendRuntimeMessage((Object)ExtraUtils2.instance, mod, key, message);
    }
    
    @ZenMethod
    public static void sendRuntimeMessageItemStack(final String mod, final String key, final IItemStack stack) {
        FMLInterModComms.sendRuntimeMessage((Object)ExtraUtils2.instance, mod, key, (ItemStack)stack.getInternal());
    }
    
    @ZenMethod
    public static void sendRuntimeMessageNBT(final String mod, final String key, final DataMap dataMap) {
        final NBTTagCompound nbtData = (NBTTagCompound)NBTConverter.from((IData)dataMap);
        FMLInterModComms.sendRuntimeMessage((Object)ExtraUtils2.instance, mod, key, nbtData);
    }
    
    @ZenMethod
    public static void sendRuntimeMessageResourceLocation(final String mod, final String key, final String resourceLocation) {
        FMLInterModComms.sendRuntimeMessage((Object)ExtraUtils2.instance, mod, key, new ResourceLocation(resourceLocation));
    }
}
