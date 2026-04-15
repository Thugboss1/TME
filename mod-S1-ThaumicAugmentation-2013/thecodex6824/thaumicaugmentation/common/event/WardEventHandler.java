// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import thecodex6824.thaumicaugmentation.api.event.BlockWardEvent;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import net.minecraftforge.event.entity.player.BonemealEvent;
import net.minecraftforge.event.entity.living.LivingDestroyBlockEvent;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraft.tileentity.TileEntity;
import java.util.EnumSet;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import thecodex6824.thaumicaugmentation.api.block.property.IWardParticles;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
import net.minecraftforge.event.world.BlockEvent;
import java.util.ConcurrentModificationException;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.NextTickListEntry;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.world.ChunkWatchEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.chunk.Chunk;
import java.util.Iterator;
import thecodex6824.thaumicaugmentation.common.network.PacketFullWardSync;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import net.minecraftforge.common.DimensionManager;
import thecodex6824.thaumicaugmentation.common.network.PacketWardUpdate;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import java.util.Map;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import thecodex6824.thaumicaugmentation.api.ward.WardSyncManager;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import thecodex6824.thaumicaugmentation.common.network.PacketParticleEffect;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WardEventHandler
{
    protected static void sendWardParticles(final World world, final BlockPos pos, final EnumFacing facing) {
        if (!world.field_72995_K) {
            TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketParticleEffect(PacketParticleEffect.ParticleEffect.WARD, new double[] { pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), facing.func_176745_a() }), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), 64.0));
        }
    }
    
    protected static boolean isPlayerInChunkRange(final WardSyncManager.DimensionalChunkPos pos, final EntityPlayerMP player) {
        return FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(pos.dim).func_184164_w().func_72694_a(player, pos.x, pos.z);
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            for (final Map.Entry<WardSyncManager.DimensionalChunkPos, WardSyncManager.WardUpdateEntry> entry : WardSyncManager.getEntries()) {
                final WardSyncManager.DimensionalChunkPos pos = entry.getKey();
                if (entry.getValue().update != null) {
                    for (final EntityPlayerMP player : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
                        if (player.field_71093_bK == pos.dim && isPlayerInChunkRange(pos, player)) {
                            byte send = 0;
                            if (entry.getValue().update.equals(player.func_110124_au())) {
                                send = 1;
                            }
                            else if (!entry.getValue().update.equals(IWardStorageServer.NIL_UUID)) {
                                send = 2;
                            }
                            TANetwork.INSTANCE.sendTo((IMessage)new PacketWardUpdate(entry.getValue().pos, send), player);
                        }
                    }
                }
                else {
                    final World world = (World)DimensionManager.getWorld(pos.dim);
                    if (world == null || !world.func_175667_e(entry.getValue().pos)) {
                        continue;
                    }
                    final Chunk chunk = world.func_72964_e(pos.x, pos.z);
                    final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                    if (!(storage instanceof IWardStorageServer)) {
                        continue;
                    }
                    for (final EntityPlayerMP player2 : FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_181057_v()) {
                        if (player2.field_71093_bK == pos.dim && isPlayerInChunkRange(pos, player2)) {
                            final NBTTagCompound sync = ((IWardStorageServer)storage).fullSyncToClient(chunk, player2.func_110124_au(), true);
                            if (sync == null) {
                                continue;
                            }
                            TANetwork.INSTANCE.sendTo((IMessage)new PacketFullWardSync(sync), player2);
                        }
                    }
                }
            }
            WardSyncManager.clearEntries();
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onTrackChunk(final ChunkWatchEvent.Watch event) {
        if (event.getChunkInstance() != null && event.getPlayer() != null) {
            final IWardStorage storage = (IWardStorage)event.getChunkInstance().getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
            if (storage instanceof IWardStorageServer) {
                final NBTTagCompound sync = ((IWardStorageServer)storage).fullSyncToClient(event.getChunkInstance(), event.getPlayer().func_110124_au());
                if (sync != null) {
                    TANetwork.INSTANCE.sendTo((IMessage)new PacketFullWardSync(sync), event.getPlayer());
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onWorldTick(final TickEvent.WorldTickEvent event) {
        if (!event.world.field_72995_K && event.phase == TickEvent.Phase.START && event.world instanceof WorldServer) {
            final WorldServer world = (WorldServer)event.world;
            try {
                final Iterator<NextTickListEntry> iterator = world.field_73064_N.iterator();
                while (iterator.hasNext()) {
                    final NextTickListEntry entry = iterator.next();
                    final Chunk chunk = (Chunk)world.func_72863_F().field_73244_f.get(ChunkPos.func_77272_a(entry.field_180282_a.func_177958_n() >> 4, entry.field_180282_a.func_177952_p() >> 4));
                    if (chunk != null) {
                        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                        if (storage == null || !storage.hasWard(entry.field_180282_a)) {
                            continue;
                        }
                        iterator.remove();
                        world.field_73065_O.remove(entry);
                    }
                }
            }
            catch (final ConcurrentModificationException ex) {}
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onBlockBreak(final BlockEvent.BreakEvent event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos)) {
            if (!WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getPlayer())) {
                event.setCanceled(true);
            }
            else if (storage instanceof IWardStorageServer) {
                ((IWardStorageServer)storage).clearWard(pos, event.getWorld());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onBlockPunch(final PlayerInteractEvent.LeftClickBlock event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null) {
            if (storage.hasWard(pos) && !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getEntityPlayer())) {
                final EntityPlayer player = event.getEntityPlayer();
                final RayTraceResult ray = player.func_130014_f_().func_147447_a(player.func_174824_e(1.0f), player.func_70040_Z().func_186678_a(player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e()).func_178787_e(new Vec3d((Vec3i)pos)), false, false, true);
                sendWardParticles(event.getEntityPlayer().func_130014_f_(), pos, ray.field_178784_b);
                event.setCanceled(true);
            }
            else if (event.getWorld().func_180495_p(pos).func_177230_c() instanceof IWardParticles && !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getEntityPlayer())) {
                final EntityPlayer player = event.getEntityPlayer();
                final IBlockState state = event.getWorld().func_180495_p(pos);
                if (((IWardParticles)state.func_177230_c()).shouldAddWardParticles(event.getWorld(), pos, state, player)) {
                    final RayTraceResult ray2 = player.func_130014_f_().func_147447_a(player.func_174824_e(1.0f), player.func_70040_Z().func_186678_a(player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e()).func_178787_e(new Vec3d((Vec3i)pos)), false, false, true);
                    sendWardParticles(event.getEntityPlayer().func_130014_f_(), pos, ray2.field_178784_b);
                    if (((IWardParticles)state.func_177230_c()).shouldCancelEventAndContinueParticles(event.getWorld(), pos, state, player)) {
                        event.setCanceled(true);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onBlockInteract(final PlayerInteractEvent.RightClickBlock event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos) && !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getEntityPlayer())) {
            event.setUseBlock(Event.Result.DENY);
        }
    }
    
    protected static void doAllTheNotifications(final World world, final BlockPos pos, final EnumSet<EnumFacing> notify) {
        for (final EnumFacing facing : notify) {
            world.func_190524_a(pos.func_177972_a(facing), world.func_180495_p(pos.func_177972_a(facing)).func_177230_c(), pos);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onNeighborNotify(final BlockEvent.NeighborNotifyEvent event) {
        if (event.getWorld().func_175667_e(event.getPos()) && event.getWorld().func_190526_b(event.getPos().func_177958_n() >> 4, event.getPos().func_177952_p() >> 4)) {
            final BlockPos notifier = event.getPos();
            final EnumSet<EnumFacing> sidesToRemove = EnumSet.noneOf(EnumFacing.class);
            for (final EnumFacing facing : event.getNotifiedSides()) {
                final BlockPos pos = notifier.func_177972_a(facing);
                if (event.getWorld().func_190526_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4) && !event.getWorld().func_175623_d(pos)) {
                    final Chunk chunk = event.getWorld().func_175726_f(pos);
                    final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                    if (storage == null || !storage.hasWard(pos)) {
                        continue;
                    }
                    event.setCanceled(true);
                    sidesToRemove.add(facing);
                }
            }
            if (!sidesToRemove.isEmpty()) {
                doAllTheNotifications(event.getWorld(), notifier, EnumSet.complementOf(sidesToRemove));
            }
            final TileEntity check = event.getWorld().func_175625_s(event.getPos());
            if (event.getWorld().func_175623_d(event.getPos()) || !WardHelper.isTileWardAllowed(check)) {
                final Chunk chunk2 = event.getWorld().func_175726_f(event.getPos());
                final IWardStorage storage2 = (IWardStorage)chunk2.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                if (storage2 instanceof IWardStorageServer && storage2.hasWard(event.getPos())) {
                    ((IWardStorageServer)storage2).clearWard(event.getPos(), event.getWorld());
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onBlockPlace(final BlockEvent.PlaceEvent event) {
        if (!(event instanceof BlockEvent.MultiPlaceEvent)) {
            final BlockPos pos = event.getPos();
            final Chunk chunk = event.getWorld().func_175726_f(pos);
            final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
            if (storage != null && storage instanceof IWardStorageServer && storage.hasWard(event.getPos())) {
                ((IWardStorageServer)storage).clearWard(event.getPos(), event.getWorld());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onBlockPlaceMulti(final BlockEvent.MultiPlaceEvent event) {
        for (final BlockSnapshot b : event.getReplacedBlockSnapshots()) {
            final BlockPos pos = b.getPos();
            final Chunk chunk = event.getWorld().func_175726_f(pos);
            final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
            if (storage != null && storage.hasWard(pos)) {
                if (!(event.getEntity() instanceof EntityPlayer) || !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getEntity())) {
                    event.setCanceled(true);
                    return;
                }
                if (!(storage instanceof IWardStorageServer)) {
                    continue;
                }
                ((IWardStorageServer)storage).clearWard(pos, event.getWorld());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onDestruction(final LivingDestroyBlockEvent event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getEntity().func_130014_f_().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos)) {
            if (!(event.getEntity() instanceof EntityPlayer) || !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getEntity())) {
                event.setCanceled(true);
            }
            else if (storage instanceof IWardStorageServer) {
                ((IWardStorageServer)storage).clearWard(pos, event.getEntity().func_130014_f_());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onBonemeal(final BonemealEvent event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos) && !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getEntityPlayer())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onHoe(final UseHoeEvent event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos) && !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getEntityPlayer())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onTrample(final BlockEvent.FarmlandTrampleEvent event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos) && (!(event.getEntity() instanceof EntityPlayer) || !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getEntity()))) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onFluidPlaceBlock(final BlockEvent.FluidPlaceBlockEvent event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos)) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onWardBlock(final BlockWardEvent.WardedServer.Post event) {
        event.getWorld().func_175646_b(event.getPos(), (TileEntity)null);
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onDewardBlock(final BlockWardEvent.DewardedServer.Post event) {
        event.getWorld().func_190524_a(event.getPos(), event.getWorld().func_180495_p(event.getPos().func_177984_a()).func_177230_c(), event.getPos().func_177984_a());
        event.getWorld().func_175684_a(event.getPos(), event.getWorld().func_180495_p(event.getPos()).func_177230_c(), event.getWorld().func_180495_p(event.getPos()).func_177230_c().func_149738_a(event.getWorld()));
        event.getWorld().func_175646_b(event.getPos(), (TileEntity)null);
    }
}
