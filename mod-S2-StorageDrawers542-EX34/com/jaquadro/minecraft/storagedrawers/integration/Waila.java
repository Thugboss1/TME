// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.integration;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.LockAttribute;
import com.jaquadro.minecraft.storagedrawers.api.storage.IFractionalDrawer;
import com.jaquadro.minecraft.storagedrawers.api.registry.IWailaTooltipHandler;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import com.jaquadro.minecraft.storagedrawers.api.storage.attribute.IProtectable;
import com.jaquadro.minecraft.storagedrawers.security.SecurityManager;
import net.minecraft.client.Minecraft;
import com.jaquadro.minecraft.storagedrawers.api.storage.EmptyDrawerAttributes;
import net.minecraft.util.EnumFacing;
import com.jaquadro.minecraft.storagedrawers.capabilities.CapabilityDrawerAttributes;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerAttributes;
import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import net.minecraft.client.resources.I18n;
import mcp.mobius.waila.api.IWailaDataProvider;
import com.jaquadro.minecraft.storagedrawers.block.BlockDrawers;
import mcp.mobius.waila.api.IWailaRegistrar;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import java.lang.reflect.Method;
import com.jaquadro.minecraft.chameleon.integration.IntegrationModule;

public class Waila extends IntegrationModule
{
    private static Class classConfigHandler;
    private static Method methInstance;
    private static Method methAddConfig;
    
    public String getModID() {
        return "waila";
    }
    
    public void init() throws Throwable {
        Waila.classConfigHandler = Class.forName("mcp.mobius.waila.api.impl.ConfigHandler");
        Waila.methInstance = Waila.classConfigHandler.getMethod("instance", (Class[])new Class[0]);
        Waila.methAddConfig = Waila.classConfigHandler.getMethod("addConfig", String.class, String.class, String.class);
        FMLInterModComms.sendMessage("waila", "register", "com.jaquadro.minecraft.storagedrawers.integration.Waila.registerProvider");
    }
    
    public void postInit() {
    }
    
    public static void registerProvider(final IWailaRegistrar registrar) {
        final WailaDrawer provider = new WailaDrawer();
        registrar.registerBodyProvider((IWailaDataProvider)provider, (Class)BlockDrawers.class);
        registrar.registerStackProvider((IWailaDataProvider)provider, (Class)BlockDrawers.class);
        try {
            final Object configHandler = Waila.methInstance.invoke(null, new Object[0]);
            Waila.methAddConfig.invoke(configHandler, "Storage Drawers", "display.content", I18n.func_135052_a("storageDrawers.waila.config.displayContents", new Object[0]), true);
            Waila.methAddConfig.invoke(configHandler, "Storage Drawers", "display.stacklimit", I18n.func_135052_a("storageDrawers.waila.config.displayStackLimit", new Object[0]), true);
            Waila.methAddConfig.invoke(configHandler, "Storage Drawers", "display.status", I18n.func_135052_a("storageDrawers.waila.config.displayStatus", new Object[0]), true);
        }
        catch (final Exception ex) {}
    }
    
    public static class WailaDrawer implements IWailaDataProvider
    {
        @Nonnull
        public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
            final NonNullList<ItemStack> drops = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            accessor.getBlock().getDrops((NonNullList)drops, (IBlockAccess)accessor.getWorld(), accessor.getPosition(), accessor.getBlockState(), 0);
            if (drops.size() == 0) {
                return ItemStack.field_190927_a;
            }
            return (ItemStack)drops.get(0);
        }
        
        public List<String> getWailaHead(@Nonnull final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
            return currenttip;
        }
        
        public List<String> getWailaBody(@Nonnull final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
            final TileEntityDrawers tile = (TileEntityDrawers)accessor.getTileEntity();
            IDrawerAttributes attr = tile.getCapability(CapabilityDrawerAttributes.DRAWER_ATTRIBUTES_CAPABILITY, null);
            if (attr == null) {
                attr = new EmptyDrawerAttributes();
            }
            if (SecurityManager.hasAccess(Minecraft.func_71410_x().field_71439_g.func_146103_bH(), tile)) {
                if (config.getConfig("display.content")) {
                    for (int i = 0; i < tile.getDrawerCount(); ++i) {
                        final IDrawer drawer = tile.getDrawer(i);
                        if (drawer.isEnabled()) {
                            String name = I18n.func_135052_a("storagedrawers.waila.empty", new Object[0]);
                            final ItemStack stack = drawer.getStoredItemPrototype();
                            if (!stack.func_190926_b()) {
                                String stackName = stack.func_82833_r();
                                final List<IWailaTooltipHandler> handlers = StorageDrawers.wailaRegistry.getTooltipHandlers();
                                for (int j = 0, n = handlers.size(); j < n; ++j) {
                                    stackName = handlers.get(j).transformItemName(drawer, stackName);
                                }
                                if (drawer.getStoredItemCount() == Integer.MAX_VALUE) {
                                    name = stackName + " [\u221e]";
                                }
                                else if (drawer instanceof IFractionalDrawer && ((IFractionalDrawer)drawer).getConversionRate() > 1) {
                                    name = stackName + ((i == 0) ? " [" : " [+") + ((IFractionalDrawer)drawer).getStoredItemRemainder() + "]";
                                }
                                else if (StorageDrawers.config.cache.stackRemainderWaila) {
                                    final int stacks = drawer.getStoredItemCount() / drawer.getStoredItemStackSize();
                                    final int remainder = drawer.getStoredItemCount() - stacks * drawer.getStoredItemStackSize();
                                    if (stacks > 0 && remainder > 0) {
                                        name = stackName + " [" + stacks + "x" + drawer.getStoredItemStackSize() + " + " + remainder + "]";
                                    }
                                    else if (stacks > 0) {
                                        name = stackName + " [" + stacks + "x" + drawer.getStoredItemStackSize() + "]";
                                    }
                                    else {
                                        name = stackName + " [" + remainder + "]";
                                    }
                                }
                                else {
                                    name = stackName + " [" + drawer.getStoredItemCount() + "]";
                                }
                            }
                            currenttip.add(I18n.func_135052_a("storagedrawers.waila.drawer", new Object[] { i + 1, name }));
                        }
                    }
                }
                if (config.getConfig("display.stacklimit")) {
                    if (tile.getDrawerAttributes().isUnlimitedStorage() || tile.getDrawerAttributes().isUnlimitedVending()) {
                        currenttip.add(I18n.func_135052_a("storagedrawers.waila.nolimit", new Object[0]));
                    }
                    else {
                        final int multiplier = tile.upgrades().getStorageMultiplier();
                        final int limit = tile.getEffectiveDrawerCapacity() * multiplier;
                        currenttip.add(I18n.func_135052_a("storagedrawers.waila.limit", new Object[] { limit, multiplier }));
                    }
                }
            }
            if (config.getConfig("display.status")) {
                String attrib = "";
                if (attr.isItemLocked(LockAttribute.LOCK_POPULATED)) {
                    attrib = attrib + (attrib.isEmpty() ? "" : ", ") + I18n.func_135052_a("storagedrawers.waila.locked", new Object[0]);
                }
                if (attr.isVoid()) {
                    attrib = attrib + (attrib.isEmpty() ? "" : ", ") + I18n.func_135052_a("storagedrawers.waila.void", new Object[0]);
                }
                if (tile.getOwner() != null) {
                    attrib = attrib + (attrib.isEmpty() ? "" : ", ") + I18n.func_135052_a("storagedrawers.waila.protected", new Object[0]);
                }
                if (!attrib.isEmpty()) {
                    currenttip.add(attrib);
                }
            }
            return currenttip;
        }
        
        public List<String> getWailaTail(@Nonnull final ItemStack itemStack, final List<String> currenttip, final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
            return currenttip;
        }
        
        public NBTTagCompound getNBTData(final EntityPlayerMP player, final TileEntity te, final NBTTagCompound tag, final World world, final BlockPos pos) {
            return null;
        }
    }
}
