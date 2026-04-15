// 
// Decompiled by Procyon v0.6.0
// 

package baubles.common.event;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.item.EntityItem;
import java.util.List;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import baubles.common.network.PacketHandler;
import baubles.common.network.PacketSync;
import java.util.Set;
import java.util.HashSet;
import net.minecraft.world.WorldServer;
import java.util.Arrays;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import baubles.api.cap.BaublesCapabilities;
import baubles.api.IBauble;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import baubles.api.cap.BaublesContainerProvider;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import baubles.common.Baubles;
import baubles.api.BaublesApi;
import baubles.api.cap.BaublesContainer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.item.ItemStack;
import java.util.UUID;
import java.util.HashMap;

public class EventHandlerEntity
{
    private HashMap<UUID, ItemStack[]> baublesSync;
    
    public EventHandlerEntity() {
        this.baublesSync = new HashMap<UUID, ItemStack[]>();
    }
    
    @SubscribeEvent
    public void cloneCapabilitiesEvent(final PlayerEvent.Clone event) {
        try {
            final BaublesContainer bco = (BaublesContainer)BaublesApi.getBaublesHandler(event.getOriginal());
            final NBTTagCompound nbt = bco.serializeNBT();
            final BaublesContainer bcn = (BaublesContainer)BaublesApi.getBaublesHandler(event.getEntityPlayer());
            bcn.deserializeNBT(nbt);
        }
        catch (final Exception e) {
            Baubles.log.error("Could not clone player [" + event.getOriginal().func_70005_c_() + "] baubles when changing dimensions");
        }
    }
    
    @SubscribeEvent
    public void attachCapabilitiesPlayer(final AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityPlayer) {
            event.addCapability(new ResourceLocation("baubles", "container"), (ICapabilityProvider)new BaublesContainerProvider(new BaublesContainer()));
        }
    }
    
    @SubscribeEvent
    public void playerJoin(final EntityJoinWorldEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)entity;
            this.syncSlots((EntityPlayer)player, (Collection<? extends EntityPlayer>)Collections.singletonList(player));
        }
    }
    
    @SubscribeEvent
    public void onStartTracking(final PlayerEvent.StartTracking event) {
        final Entity target = event.getTarget();
        if (target instanceof EntityPlayerMP) {
            this.syncSlots((EntityPlayer)target, Collections.singletonList(event.getEntityPlayer()));
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoggedOut(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent event) {
        this.baublesSync.remove(event.player.func_110124_au());
    }
    
    @SubscribeEvent
    public void playerTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            final EntityPlayer player = event.player;
            final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
            for (int i = 0; i < baubles.getSlots(); ++i) {
                final ItemStack stack = baubles.getStackInSlot(i);
                final IBauble bauble = (IBauble)stack.getCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null);
                if (bauble != null) {
                    bauble.onWornTick(stack, (EntityLivingBase)player);
                }
            }
            if (!player.field_70170_p.field_72995_K) {
                this.syncBaubles(player, baubles);
            }
        }
    }
    
    private void syncBaubles(final EntityPlayer player, final IBaublesItemHandler baubles) {
        ItemStack[] items = this.baublesSync.get(player.func_110124_au());
        if (items == null) {
            items = new ItemStack[baubles.getSlots()];
            Arrays.fill(items, ItemStack.field_190927_a);
            this.baublesSync.put(player.func_110124_au(), items);
        }
        if (items.length != baubles.getSlots()) {
            final ItemStack[] old = items;
            items = new ItemStack[baubles.getSlots()];
            System.arraycopy(old, 0, items, 0, Math.min(old.length, items.length));
            this.baublesSync.put(player.func_110124_au(), items);
        }
        Set<EntityPlayer> receivers = null;
        for (int i = 0; i < baubles.getSlots(); ++i) {
            final ItemStack stack = baubles.getStackInSlot(i);
            final IBauble bauble = (IBauble)stack.getCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null);
            if (baubles.isChanged(i) || (bauble != null && bauble.willAutoSync(stack, (EntityLivingBase)player) && !ItemStack.func_77989_b(stack, items[i]))) {
                if (receivers == null) {
                    receivers = new HashSet<EntityPlayer>(((WorldServer)player.field_70170_p).func_73039_n().getTrackingPlayers((Entity)player));
                    receivers.add(player);
                }
                this.syncSlot(player, i, stack, receivers);
                baubles.setChanged(i, false);
                items[i] = ((stack == null) ? ItemStack.field_190927_a : stack.func_77946_l());
            }
        }
    }
    
    private void syncSlots(final EntityPlayer player, final Collection<? extends EntityPlayer> receivers) {
        final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
        for (int i = 0; i < baubles.getSlots(); ++i) {
            this.syncSlot(player, i, baubles.getStackInSlot(i), receivers);
        }
    }
    
    private void syncSlot(final EntityPlayer player, final int slot, final ItemStack stack, final Collection<? extends EntityPlayer> receivers) {
        final PacketSync pkt = new PacketSync(player, slot, stack);
        for (final EntityPlayer receiver : receivers) {
            PacketHandler.INSTANCE.sendTo((IMessage)pkt, (EntityPlayerMP)receiver);
        }
    }
    
    @SubscribeEvent
    public void playerDeath(final PlayerDropsEvent event) {
        if (event.getEntity() instanceof EntityPlayer && !event.getEntity().field_70170_p.field_72995_K && !event.getEntity().field_70170_p.func_82736_K().func_82766_b("keepInventory")) {
            this.dropItemsAt(event.getEntityPlayer(), event.getDrops(), (Entity)event.getEntityPlayer());
        }
    }
    
    public void dropItemsAt(final EntityPlayer player, final List<EntityItem> drops, final Entity e) {
        final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler(player);
        for (int i = 0; i < baubles.getSlots(); ++i) {
            if (baubles.getStackInSlot(i) != null && !baubles.getStackInSlot(i).func_190926_b()) {
                final EntityItem ei = new EntityItem(e.field_70170_p, e.field_70165_t, e.field_70163_u + e.func_70047_e(), e.field_70161_v, baubles.getStackInSlot(i).func_77946_l());
                ei.func_174867_a(40);
                final float f1 = e.field_70170_p.field_73012_v.nextFloat() * 0.5f;
                final float f2 = e.field_70170_p.field_73012_v.nextFloat() * 3.1415927f * 2.0f;
                ei.field_70159_w = -MathHelper.func_76126_a(f2) * f1;
                ei.field_70179_y = MathHelper.func_76134_b(f2) * f1;
                ei.field_70181_x = 0.20000000298023224;
                drops.add(ei);
                baubles.setStackInSlot(i, ItemStack.field_190927_a);
            }
        }
    }
}
