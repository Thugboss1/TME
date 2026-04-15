// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import thecodex6824.thaumicaugmentation.api.event.BlockWardEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import java.util.ListIterator;
import net.minecraft.entity.Entity;
import java.util.HashSet;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.util.math.BlockPos;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorageServer;
import net.minecraft.entity.EntityLivingBase;
import thecodex6824.thaumicaugmentation.api.ward.WardHelper;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.ward.storage.CapabilityWardStorage;
import thecodex6824.thaumicaugmentation.api.ward.storage.IWardStorage;
import java.util.Map;
import thaumcraft.common.golems.tasks.TaskHandler;
import thaumcraft.api.golems.tasks.Task;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.FMLCommonHandler;
import thaumcraft.common.entities.construct.EntityArcaneBore;
import net.minecraftforge.common.util.FakePlayer;
import java.lang.reflect.Field;

public class WardEventHandlerNoCoremodFallback extends WardEventHandler
{
    private static final Field BORE_DIG_TARGET;
    
    private static void handleBoreNotCaringAboutCanceledEvents(final FakePlayer borePlayer) {
        for (final EntityArcaneBore bore : borePlayer.func_130014_f_().func_72872_a((Class)EntityArcaneBore.class, borePlayer.func_174813_aQ())) {
            try {
                WardEventHandlerNoCoremodFallback.BORE_DIG_TARGET.set(bore, bore.func_180425_c());
            }
            catch (final Exception ex) {
                FMLCommonHandler.instance().raiseException((Throwable)ex, "Failed to set Thaumcraft's EntityArcaneBore#digTarget", true);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    @Override
    public void onWorldTick(final TickEvent.WorldTickEvent event) {
        super.onWorldTick(event);
        if (!event.world.field_72995_K && event.phase == TickEvent.Phase.END) {
            final ConcurrentHashMap<Integer, Task> tasks = TaskHandler.tasks.get(event.world.field_73011_w.getDimension());
            if (tasks != null) {
                for (final Map.Entry<Integer, Task> entry : tasks.entrySet()) {
                    final Task task = entry.getValue();
                    if (task.getType() == 0 && event.world.func_175667_e(task.getPos())) {
                        final Chunk chunk = event.world.func_175726_f(task.getPos());
                        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                        if (storage == null || !storage.hasWard(task.getPos())) {
                            continue;
                        }
                        task.setPriority((byte)(-128));
                        task.setReserved(true);
                        task.setCompletion(true);
                        tasks.remove(entry.getKey());
                    }
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    @Override
    public void onBlockBreak(final BlockEvent.BreakEvent event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos)) {
            if (!WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)event.getPlayer())) {
                event.setCanceled(true);
                if (event.getPlayer() instanceof FakePlayer && event.getPlayer().func_70005_c_().equals("FakeThaumcraftBore")) {
                    handleBoreNotCaringAboutCanceledEvents((FakePlayer)event.getPlayer());
                }
            }
            else if (storage instanceof IWardStorageServer) {
                ((IWardStorageServer)storage).clearWard(pos, event.getWorld());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onBreakSpeed(final PlayerEvent.BreakSpeed event) {
        final BlockPos pos = event.getPos();
        final EntityPlayer player = event.getEntityPlayer();
        final Chunk chunk = player.func_130014_f_().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos) && !WardHelper.doesEntityHaveSpecialPermission((EntityLivingBase)player)) {
            final RayTraceResult ray = player.func_130014_f_().func_147447_a(player.func_174824_e(1.0f), player.func_70040_Z().func_186678_a(player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e()).func_178787_e(new Vec3d((Vec3i)pos)), false, false, true);
            if (ray != null) {
                WardEventHandler.sendWardParticles(event.getEntityPlayer().func_130014_f_(), pos, ray.field_178784_b);
            }
            event.setCanceled(true);
            event.setNewSpeed(0.0f);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    @Override
    public void onNeighborNotify(final BlockEvent.NeighborNotifyEvent event) {
        super.onNeighborNotify(event);
        if (event.getWorld().func_175667_e(event.getPos()) && event.getWorld().func_190526_b(event.getPos().func_177958_n() >> 4, event.getPos().func_177952_p() >> 4)) {
            final BlockPos notifier = event.getPos();
            for (final EnumFacing facing : event.getNotifiedSides()) {
                final BlockPos pos = notifier.func_177972_a(facing);
                if (event.getWorld().func_190526_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4) && !event.getWorld().func_175623_d(pos)) {
                    final Chunk chunk = event.getWorld().func_175726_f(pos);
                    final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
                    if (storage == null || !storage.hasWard(pos)) {
                        continue;
                    }
                    event.setCanceled(true);
                    if (event.getState().func_185904_a() == Material.field_151581_o) {
                        event.getWorld().func_180501_a(notifier, Blocks.field_150350_a.func_176223_P(), 2);
                        event.setCanceled(true);
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onExplosion(final ExplosionEvent.Detonate event) {
        final HashSet<BlockPos> blockers = new HashSet<BlockPos>();
        ListIterator<BlockPos> iterator = event.getAffectedBlocks().listIterator();
        while (iterator.hasNext()) {
            final BlockPos pos = iterator.next();
            final Chunk chunk = event.getWorld().func_175726_f(pos);
            final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
            if (storage != null && storage.hasWard(pos)) {
                blockers.add(pos);
                iterator.remove();
            }
        }
        iterator = event.getAffectedBlocks().listIterator();
        while (iterator.hasNext()) {
            final BlockPos pos = iterator.next();
            final RayTraceResult ray = event.getWorld().func_72933_a(event.getExplosion().getPosition(), new Vec3d((Vec3i)pos));
            if (ray != null && ray.field_72313_a == RayTraceResult.Type.BLOCK && blockers.contains(ray.func_178782_a())) {
                iterator.remove();
            }
        }
        final ListIterator<Entity> entityIterator = event.getAffectedEntities().listIterator();
        while (entityIterator.hasNext()) {
            final Entity entity = entityIterator.next();
            RayTraceResult ray2 = event.getWorld().func_72933_a(event.getExplosion().getPosition(), entity.func_174791_d());
            if (ray2 != null && ray2.field_72313_a == RayTraceResult.Type.BLOCK && blockers.contains(ray2.func_178782_a())) {
                entityIterator.remove();
            }
            else {
                ray2 = event.getWorld().func_72933_a(event.getExplosion().getPosition(), entity.func_174824_e(1.0f));
                if (ray2 == null || ray2.field_72313_a != RayTraceResult.Type.BLOCK || !blockers.contains(ray2.func_178782_a())) {
                    continue;
                }
                entityIterator.remove();
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onGrow(final BlockEvent.CropGrowEvent.Pre event) {
        final BlockPos pos = event.getPos();
        final Chunk chunk = event.getWorld().func_175726_f(pos);
        final IWardStorage storage = (IWardStorage)chunk.getCapability((Capability)CapabilityWardStorage.WARD_STORAGE, (EnumFacing)null);
        if (storage != null && storage.hasWard(pos)) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    @Override
    public void onWardBlock(final BlockWardEvent.WardedServer.Post event) {
        super.onWardBlock(event);
        final BlockPos warded = event.getPos();
        for (final EnumFacing facing : EnumFacing.values()) {
            final BlockPos pos = warded.func_177972_a(facing);
            if (event.getWorld().func_180495_p(pos).func_185904_a() == Material.field_151581_o) {
                event.getWorld().func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 2);
            }
        }
    }
    
    static {
        Field dig = null;
        try {
            dig = EntityArcaneBore.class.getDeclaredField("digTarget");
            dig.setAccessible(true);
        }
        catch (final Exception ex) {
            FMLCommonHandler.instance().raiseException((Throwable)ex, "Failed to access Thaumcraft's EntityArcaneBore#digTarget", true);
        }
        BORE_DIG_TARGET = dig;
    }
}
