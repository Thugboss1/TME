// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api.impl;

import mcp.mobius.waila.api.IWailaEntityAccessor;
import mcp.mobius.waila.network.MessageRequestEntity;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import java.util.Set;
import mcp.mobius.waila.network.MessageRequestTile;
import java.util.HashSet;
import mcp.mobius.waila.Waila;
import mcp.mobius.waila.cbcore.Layout;
import java.util.Iterator;
import net.minecraft.block.Block;
import mcp.mobius.waila.utils.WailaExceptionHandler;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.TreeMap;
import mcp.mobius.waila.api.IWailaEntityProvider;
import mcp.mobius.waila.api.IWailaDataProvider;
import java.util.List;
import java.util.Map;

public class MetaDataProvider
{
    public static int rateLimiter;
    private Map<Integer, List<IWailaDataProvider>> headBlockProviders;
    private Map<Integer, List<IWailaDataProvider>> bodyBlockProviders;
    private Map<Integer, List<IWailaDataProvider>> tailBlockProviders;
    private Map<Integer, List<IWailaEntityProvider>> headEntityProviders;
    private Map<Integer, List<IWailaEntityProvider>> bodyEntityProviders;
    private Map<Integer, List<IWailaEntityProvider>> tailEntityProviders;
    private Class prevBlock;
    private Class prevTile;
    
    public MetaDataProvider() {
        this.headBlockProviders = new TreeMap<Integer, List<IWailaDataProvider>>();
        this.bodyBlockProviders = new TreeMap<Integer, List<IWailaDataProvider>>();
        this.tailBlockProviders = new TreeMap<Integer, List<IWailaDataProvider>>();
        this.headEntityProviders = new TreeMap<Integer, List<IWailaEntityProvider>>();
        this.bodyEntityProviders = new TreeMap<Integer, List<IWailaEntityProvider>>();
        this.tailEntityProviders = new TreeMap<Integer, List<IWailaEntityProvider>>();
        this.prevBlock = null;
        this.prevTile = null;
    }
    
    public ItemStack identifyBlockHighlight(final World world, final EntityPlayer player, final RayTraceResult mop, final DataAccessorCommon accessor) {
        final Block block = accessor.getBlock();
        final int blockID = accessor.getBlockID();
        if (ModuleRegistrar.instance().hasStackProviders(block)) {
            for (final List<IWailaDataProvider> providerList : ModuleRegistrar.instance().getStackProviders(block).values()) {
                for (final IWailaDataProvider dataProvider : providerList) {
                    try {
                        final ItemStack retval = dataProvider.getWailaStack(accessor, ConfigHandler.instance());
                        if (retval != null) {
                            return retval;
                        }
                        continue;
                    }
                    catch (final Throwable e) {
                        WailaExceptionHandler.handleErr(e, dataProvider.getClass().toString(), null);
                    }
                }
            }
        }
        return null;
    }
    
    public List<String> handleBlockTextData(final ItemStack itemStack, final World world, final EntityPlayer player, final RayTraceResult mop, final DataAccessorCommon accessor, List<String> currenttip, final Layout layout) {
        final Block block = accessor.getBlock();
        if (accessor.getTileEntity() != null && accessor.isTimeElapsed(MetaDataProvider.rateLimiter) && ConfigHandler.instance().showTooltip()) {
            if (Waila.instance.serverPresent) {
                accessor.resetTimer();
                final HashSet<String> keys = new HashSet<String>();
                if (ModuleRegistrar.instance().hasNBTProviders(block) || ModuleRegistrar.instance().hasNBTProviders(accessor.getTileEntity())) {
                    Waila.NETWORK_WRAPPER.sendToServer((IMessage)new MessageRequestTile(accessor.getTileEntity(), keys));
                }
            }
            else {
                try {
                    final NBTTagCompound tag = new NBTTagCompound();
                    accessor.getTileEntity().func_189515_b(tag);
                    accessor.setNBTData(tag);
                }
                catch (final Exception e) {
                    WailaExceptionHandler.handleErr(e, this.getClass().getName(), null);
                }
            }
        }
        this.headBlockProviders.clear();
        this.bodyBlockProviders.clear();
        this.tailBlockProviders.clear();
        if (layout == Layout.HEADER && ModuleRegistrar.instance().hasHeadProviders(block)) {
            this.headBlockProviders.putAll(ModuleRegistrar.instance().getHeadProviders(block));
        }
        else if (layout == Layout.BODY && ModuleRegistrar.instance().hasBodyProviders(block)) {
            this.bodyBlockProviders.putAll(ModuleRegistrar.instance().getBodyProviders(block));
        }
        else if (layout == Layout.FOOTER && ModuleRegistrar.instance().hasTailProviders(block)) {
            this.tailBlockProviders.putAll(ModuleRegistrar.instance().getTailProviders(block));
        }
        if (layout == Layout.HEADER && ModuleRegistrar.instance().hasHeadProviders(accessor.getTileEntity())) {
            this.headBlockProviders.putAll(ModuleRegistrar.instance().getHeadProviders(accessor.getTileEntity()));
        }
        else if (layout == Layout.BODY && ModuleRegistrar.instance().hasBodyProviders(accessor.getTileEntity())) {
            this.bodyBlockProviders.putAll(ModuleRegistrar.instance().getBodyProviders(accessor.getTileEntity()));
        }
        else if (layout == Layout.FOOTER && ModuleRegistrar.instance().hasTailProviders(accessor.getTileEntity())) {
            this.tailBlockProviders.putAll(ModuleRegistrar.instance().getTailProviders(accessor.getTileEntity()));
        }
        if (layout == Layout.HEADER) {
            for (final List<IWailaDataProvider> providersList : this.headBlockProviders.values()) {
                for (final IWailaDataProvider dataProvider : providersList) {
                    try {
                        currenttip = dataProvider.getWailaHead(itemStack, currenttip, accessor, ConfigHandler.instance());
                    }
                    catch (final Throwable e2) {
                        currenttip = WailaExceptionHandler.handleErr(e2, dataProvider.getClass().toString(), currenttip);
                    }
                }
            }
        }
        if (layout == Layout.BODY) {
            for (final List<IWailaDataProvider> providersList : this.bodyBlockProviders.values()) {
                for (final IWailaDataProvider dataProvider : providersList) {
                    try {
                        currenttip = dataProvider.getWailaBody(itemStack, currenttip, accessor, ConfigHandler.instance());
                    }
                    catch (final Throwable e2) {
                        currenttip = WailaExceptionHandler.handleErr(e2, dataProvider.getClass().toString(), currenttip);
                    }
                }
            }
        }
        if (layout == Layout.FOOTER) {
            for (final List<IWailaDataProvider> providersList : this.tailBlockProviders.values()) {
                for (final IWailaDataProvider dataProvider : providersList) {
                    try {
                        currenttip = dataProvider.getWailaTail(itemStack, currenttip, accessor, ConfigHandler.instance());
                    }
                    catch (final Throwable e2) {
                        currenttip = WailaExceptionHandler.handleErr(e2, dataProvider.getClass().toString(), currenttip);
                    }
                }
            }
        }
        return currenttip;
    }
    
    public List<String> handleEntityTextData(final Entity entity, final World world, final EntityPlayer player, final RayTraceResult mop, final DataAccessorCommon accessor, List<String> currenttip, final Layout layout) {
        if (accessor.getEntity() != null && Waila.instance.serverPresent && accessor.isTimeElapsed(MetaDataProvider.rateLimiter)) {
            accessor.resetTimer();
            final HashSet<String> keys = new HashSet<String>();
            if (ModuleRegistrar.instance().hasNBTEntityProviders(accessor.getEntity())) {
                Waila.NETWORK_WRAPPER.sendToServer((IMessage)new MessageRequestEntity(accessor.getEntity(), keys));
            }
        }
        else if (accessor.getEntity() != null && !Waila.instance.serverPresent && accessor.isTimeElapsed(MetaDataProvider.rateLimiter)) {
            try {
                final NBTTagCompound tag = new NBTTagCompound();
                accessor.getEntity().func_189511_e(tag);
                accessor.remoteNbt = tag;
            }
            catch (final Exception e) {
                WailaExceptionHandler.handleErr(e, this.getClass().getName(), null);
            }
        }
        this.headEntityProviders.clear();
        this.bodyEntityProviders.clear();
        this.tailEntityProviders.clear();
        if (layout == Layout.HEADER && ModuleRegistrar.instance().hasHeadEntityProviders(entity)) {
            this.headEntityProviders.putAll(ModuleRegistrar.instance().getHeadEntityProviders(entity));
        }
        else if (layout == Layout.BODY && ModuleRegistrar.instance().hasBodyEntityProviders(entity)) {
            this.bodyEntityProviders.putAll(ModuleRegistrar.instance().getBodyEntityProviders(entity));
        }
        else if (layout == Layout.FOOTER && ModuleRegistrar.instance().hasTailEntityProviders(entity)) {
            this.tailEntityProviders.putAll(ModuleRegistrar.instance().getTailEntityProviders(entity));
        }
        if (layout == Layout.HEADER) {
            for (final List<IWailaEntityProvider> providersList : this.headEntityProviders.values()) {
                for (final IWailaEntityProvider dataProvider : providersList) {
                    try {
                        currenttip = dataProvider.getWailaHead(entity, currenttip, accessor, ConfigHandler.instance());
                    }
                    catch (final Throwable e2) {
                        currenttip = WailaExceptionHandler.handleErr(e2, dataProvider.getClass().toString(), currenttip);
                    }
                }
            }
        }
        if (layout == Layout.BODY) {
            for (final List<IWailaEntityProvider> providersList : this.bodyEntityProviders.values()) {
                for (final IWailaEntityProvider dataProvider : providersList) {
                    try {
                        currenttip = dataProvider.getWailaBody(entity, currenttip, accessor, ConfigHandler.instance());
                    }
                    catch (final Throwable e2) {
                        currenttip = WailaExceptionHandler.handleErr(e2, dataProvider.getClass().toString(), currenttip);
                    }
                }
            }
        }
        if (layout == Layout.FOOTER) {
            for (final List<IWailaEntityProvider> providersList : this.tailEntityProviders.values()) {
                for (final IWailaEntityProvider dataProvider : providersList) {
                    try {
                        currenttip = dataProvider.getWailaTail(entity, currenttip, accessor, ConfigHandler.instance());
                    }
                    catch (final Throwable e2) {
                        currenttip = WailaExceptionHandler.handleErr(e2, dataProvider.getClass().toString(), currenttip);
                    }
                }
            }
        }
        return currenttip;
    }
    
    static {
        MetaDataProvider.rateLimiter = 250;
    }
}
