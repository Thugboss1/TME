// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.part;

import thaumcraft.api.aspects.Aspect;
import appeng.api.storage.data.IItemList;
import thaumicenergistics.network.packets.PacketMEEssentiaUpdate;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.storage.IBaseMonitor;
import java.util.Iterator;
import thaumicenergistics.network.packets.PacketSettingChange;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.nbt.NBTTagCompound;
import thaumicenergistics.util.AEUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thaumicenergistics.network.PacketHandler;
import thaumicenergistics.network.packets.PacketInvHeldUpdate;
import thaumcraft.api.aspects.AspectList;
import appeng.api.storage.data.IAEStack;
import appeng.api.config.Actionable;
import thaumicenergistics.api.ThEApi;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumicenergistics.container.ActionType;
import thaumicenergistics.network.packets.PacketUIAction;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;
import appeng.api.storage.IStorageChannel;
import thaumicenergistics.api.storage.IEssentiaStorageChannel;
import appeng.api.AEApi;
import thaumicenergistics.util.ForgeUtil;
import appeng.api.config.SortDir;
import appeng.api.config.SortOrder;
import appeng.api.config.Settings;
import thaumicenergistics.integration.appeng.util.ThEConfigManager;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.util.IConfigManager;
import appeng.api.storage.IMEMonitor;
import thaumicenergistics.part.PartEssentiaTerminal;
import appeng.api.util.IConfigurableObject;
import thaumicenergistics.api.storage.IAEEssentiaStack;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import thaumicenergistics.container.ContainerBase;

public class ContainerEssentiaTerminal extends ContainerBase implements IMEMonitorHandlerReceiver<IAEEssentiaStack>, IConfigurableObject
{
    private PartEssentiaTerminal part;
    private IMEMonitor<IAEEssentiaStack> monitor;
    private IConfigManager serverConfigManager;
    private IConfigManager clientConfigManager;
    
    public ContainerEssentiaTerminal(final EntityPlayer player, final PartEssentiaTerminal part) {
        super(player);
        this.part = part;
        (this.clientConfigManager = (IConfigManager)new ThEConfigManager()).registerSetting(Settings.SORT_BY, (Enum)SortOrder.NAME);
        this.clientConfigManager.registerSetting(Settings.SORT_DIRECTION, (Enum)SortDir.ASCENDING);
        if (ForgeUtil.isServer()) {
            this.monitor = this.part.getInventory((appeng.api.storage.IStorageChannel<IAEEssentiaStack>)AEApi.instance().storage().getStorageChannel((Class)IEssentiaStorageChannel.class));
            if (this.monitor != null) {
                this.monitor.addListener((IMEMonitorHandlerReceiver)this, (Object)null);
            }
            this.serverConfigManager = part.getConfigManager();
        }
        this.bindPlayerInventory((IItemHandler)new PlayerMainInvWrapper(player.field_71071_by), 0, 30);
    }
    
    @Override
    public void onAction(final EntityPlayerMP player, final PacketUIAction packet) {
        final InventoryPlayer inv = player.field_71071_by;
        if (packet.action == ActionType.FILL_ESSENTIA_ITEM && packet.requestedStack instanceof IAEEssentiaStack) {
            final IAEEssentiaStack requestedStack = (IAEEssentiaStack)packet.requestedStack;
            final ItemStack toFill = inv.func_70445_o().func_77946_l();
            final ResourceLocation registryName = toFill.func_77973_b().getRegistryName();
            if (toFill.func_190926_b() || !(toFill.func_77973_b() instanceof IEssentiaContainerItem) || registryName == null) {
                return;
            }
            toFill.func_190920_e(1);
            final IEssentiaContainerItem containerItem = (IEssentiaContainerItem)toFill.func_77973_b();
            final int max = ThEApi.instance().config().essentiaContainerCapacity().getOrDefault(registryName.toString(), 0);
            if (max < 1 || (containerItem.getAspects(toFill) != null && containerItem.getAspects(toFill).size() > 0)) {
                return;
            }
            final IAEEssentiaStack stack = (IAEEssentiaStack)this.monitor.extractItems((IAEStack)requestedStack, Actionable.SIMULATE, this.part.source);
            if (stack == null || stack.getStackSize() < max) {
                return;
            }
            stack.setStackSize((long)max);
            containerItem.setAspects(toFill, new AspectList().add(stack.getAspect(), max));
            toFill.func_77964_b(1);
            boolean filledItem = false;
            if (inv.func_70445_o().func_190916_E() > 1) {
                if (inv.func_70441_a(toFill)) {
                    filledItem = true;
                    final ItemStack held = inv.func_70445_o();
                    held.func_190920_e(held.func_190916_E() - 1);
                    inv.func_70437_b(held);
                    PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(held));
                }
            }
            else {
                player.field_71071_by.func_70437_b(toFill);
                filledItem = true;
                PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(toFill));
            }
            if (filledItem) {
                this.monitor.extractItems((IAEStack)stack, Actionable.MODULATE, this.part.source);
            }
        }
        else if (packet.action == ActionType.EMPTY_ESSENTIA_ITEM) {
            final ItemStack toEmpty = inv.func_70445_o().func_77946_l();
            final ResourceLocation registryName2 = toEmpty.func_77973_b().getRegistryName();
            if (toEmpty.func_190926_b() || !(toEmpty.func_77973_b() instanceof IEssentiaContainerItem) || registryName2 == null) {
                return;
            }
            final IEssentiaContainerItem containerItem2 = (IEssentiaContainerItem)toEmpty.func_77973_b();
            final AspectList list = containerItem2.getAspects(toEmpty);
            if (list == null || list.size() < 1 || ThEApi.instance().config().essentiaContainerCapacity().getOrDefault(registryName2.toString(), 0) < 1) {
                return;
            }
            final AtomicBoolean canInsert = new AtomicBoolean(true);
            list.aspects.forEach((aspect, amount) -> {
                final IAEEssentiaStack stack2 = (IAEEssentiaStack)this.monitor.injectItems((IAEStack)AEUtil.getAEStackFromAspect(aspect, amount), Actionable.SIMULATE, this.part.source);
                if (stack2 != null && stack2.getStackSize() > 0L) {
                    canInsert.set(false);
                }
                return;
            });
            if (!canInsert.get()) {
                return;
            }
            if (toEmpty.func_190916_E() > 1) {
                toEmpty.func_190920_e(1);
                toEmpty.func_77982_d((NBTTagCompound)null);
                toEmpty.func_77964_b(0);
                if (!inv.func_70441_a(toEmpty)) {
                    return;
                }
                final ItemStack held2 = inv.func_70445_o();
                held2.func_190920_e(held2.func_190916_E() - 1);
                inv.func_70437_b(held2);
                PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(held2));
            }
            else {
                toEmpty.func_77982_d((NBTTagCompound)null);
                toEmpty.func_77964_b(0);
                inv.func_70437_b(toEmpty);
                PacketHandler.sendToPlayer(player, (IMessage)new PacketInvHeldUpdate(toEmpty));
            }
            list.aspects.forEach((aspect, amount) -> {
                final IAEEssentiaStack iaeEssentiaStack = (IAEEssentiaStack)this.monitor.injectItems((IAEStack)AEUtil.getAEStackFromAspect(aspect, amount), Actionable.MODULATE, this.part.source);
                return;
            });
        }
        super.onAction(player, packet);
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        if (ForgeUtil.isServer()) {
            for (final Settings setting : this.serverConfigManager.getSettings()) {
                final Enum server = this.serverConfigManager.getSetting(setting);
                final Enum client = this.clientConfigManager.getSetting(setting);
                if (client != server) {
                    for (final IContainerListener player : this.field_75149_d) {
                        if (player instanceof EntityPlayerMP) {
                            this.clientConfigManager.putSetting(setting, server);
                            PacketHandler.sendToPlayer((EntityPlayerMP)player, (IMessage)new PacketSettingChange(setting, server));
                        }
                    }
                }
            }
        }
    }
    
    public IConfigManager getConfigManager() {
        return ForgeUtil.isClient() ? this.clientConfigManager : this.serverConfigManager;
    }
    
    public boolean isValid(final Object o) {
        return true;
    }
    
    public void postChange(final IBaseMonitor<IAEEssentiaStack> iBaseMonitor, final Iterable<IAEEssentiaStack> iterable, final IActionSource iActionSource) {
        for (final IContainerListener c : this.field_75149_d) {
            this.sendInventory(c);
        }
    }
    
    public void onListUpdate() {
        for (final IContainerListener c : this.field_75149_d) {
            this.sendInventory(c);
        }
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (this.monitor != null) {
            this.monitor.removeListener((IMEMonitorHandlerReceiver)this);
        }
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        this.sendInventory(listener);
    }
    
    private void sendInventory(final IContainerListener listener) {
        if (ForgeUtil.isClient() || !(listener instanceof EntityPlayer) || this.monitor == null) {
            return;
        }
        final IItemList<IAEEssentiaStack> storage = (IItemList<IAEEssentiaStack>)this.monitor.getStorageList();
        final PacketMEEssentiaUpdate packet = new PacketMEEssentiaUpdate();
        for (final IAEEssentiaStack stack : storage) {
            packet.appendStack(stack);
        }
        PacketHandler.sendToPlayer((EntityPlayerMP)listener, (IMessage)packet);
    }
}
