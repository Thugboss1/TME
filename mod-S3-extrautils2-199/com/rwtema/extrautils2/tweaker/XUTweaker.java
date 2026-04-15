// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import java.lang.reflect.InvocationTargetException;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import crafttweaker.api.item.IIngredient;
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import com.rwtema.extrautils2.backend.MessageThrowable;
import crafttweaker.CraftTweakerAPI;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.backend.SidedCallable;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.player.IPlayer;
import net.minecraftforge.event.world.BlockEvent;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;
import java.lang.reflect.Method;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("extrautilities2.Tweaker.XUTweaker")
@ZenRegister
public class XUTweaker
{
    public static final String PACKAGE_NAME_BASE = "extrautilities2.Tweaker.";
    private static Method getIngredient;
    
    @ZenMethod
    public static void allowSurvivalFlight() {
        GenericAction.run(() -> MinecraftForge.EVENT_BUS.register((Object)new Object() {
            @SubscribeEvent
            public void tick(final TickEvent.PlayerTickEvent event) {
                event.player.field_71075_bZ.field_75101_c = true;
            }
        }), "Enabling flight for all players");
    }
    
    @ZenMethod
    public static void disableNetherPortals() {
        GenericAction.run(() -> MinecraftForge.EVENT_BUS.register((Object)new Object() {
            @SubscribeEvent
            public void tick(final BlockEvent.PortalSpawnEvent event) {
                event.setCanceled(true);
            }
        }), "Disabling nether portal creation");
    }
    
    @ZenMethod
    public static boolean isPlayerFake(final IPlayer player) {
        final Object internal = player.getInternal();
        return !(internal instanceof EntityPlayer) || !PlayerHelper.isPlayerReal((EntityPlayer)internal);
    }
    
    @ZenMethod
    public static boolean openBookScreen(final IPlayer player, final String[] pageData) {
        if (!player.getWorld().isRemote()) {
            return false;
        }
        final Object internal = player.getInternal();
        return internal instanceof EntityPlayer && new SidedCallable<Boolean>() {
            @SideOnly(Side.CLIENT)
            @Override
            public Boolean callClient() {
                final ItemStack book = new ItemStack(Items.field_151164_bB);
                final NBTTagList pages = new NBTTagList();
                for (final String s : pageData) {
                    pages.func_74742_a((NBTBase)new NBTTagString(s));
                }
                book.func_77983_a("pages", (NBTBase)pages);
                Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiScreenBook((EntityPlayer)internal, book, false));
                return true;
            }
            
            @SideOnly(Side.SERVER)
            @Override
            public Boolean callServer() {
                return false;
            }
        }.callUnchecked();
    }
    
    @ZenMethod
    public static void throwFatalException(final String message) {
        CraftTweakerAPI.logError(message);
        GenericAction.run(() -> MessageThrowable.INSTANCE.throwException("Problem", message), "Scheduling Error Screen [" + message + "]");
    }
    
    public static ItemStack createItemStack(final IItemStack stack) {
        final Object internal = stack.getInternal();
        return (internal instanceof ItemStack) ? ((ItemStack)internal).func_77946_l() : ItemStack.field_190927_a;
    }
    
    public static FluidStack createFluidStack(final ILiquidStack stack) {
        if (stack == null) {
            return null;
        }
        final Object internal = stack.getInternal();
        return (internal instanceof FluidStack) ? ((FluidStack)internal) : null;
    }
    
    public static IItemStack getIItemStack(final ItemStack input) {
        return (IItemStack)getIIngredient(input);
    }
    
    public static ILiquidStack getILiquidStack(final FluidStack input) {
        return (ILiquidStack)getIIngredient(input);
    }
    
    public static IIngredient getIIngredient(final Object input) {
        if (XUTweaker.getIngredient == null) {
            try {
                XUTweaker.getIngredient = ReflectionHelper.findMethod((Class)Class.forName("crafttweaker.api.minecraft.CraftTweakerMC"), "getIIngredient", (String)null, new Class[] { Object.class });
            }
            catch (final ClassNotFoundException | ReflectionHelper.UnableToFindMethodException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            return (IIngredient)XUTweaker.getIngredient.invoke(null, input);
        }
        catch (final IllegalAccessException | InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }
}
