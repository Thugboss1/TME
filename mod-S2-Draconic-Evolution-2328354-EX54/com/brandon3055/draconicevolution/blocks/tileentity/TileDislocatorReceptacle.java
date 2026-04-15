// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import java.util.function.Consumer;
import com.brandon3055.draconicevolution.client.render.effect.CrystalGLFXBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandlerClient;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandlerServer;
import javax.annotation.Nonnull;
import net.minecraft.server.MinecraftServer;
import java.util.Collections;
import net.minecraft.util.math.Vec3i;
import com.brandon3055.brandonscore.utils.FacingUtils;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.lib.Vec3D;
import java.util.Comparator;
import java.util.Collection;
import java.util.LinkedList;
import com.brandon3055.brandonscore.lib.PairKV;
import com.brandon3055.draconicevolution.blocks.Portal;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.DislocatorReceptacle;
import codechicken.lib.packet.PacketCustom;
import com.brandon3055.draconicevolution.handlers.DislocatorLinkHandler;
import net.minecraft.inventory.IInventory;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import net.minecraft.init.SoundEvents;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.handlers.DEEventHandler;
import com.brandon3055.brandonscore.utils.Teleporter;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.items.tools.Dislocator;
import java.util.HashSet;
import com.brandon3055.draconicevolution.DraconicEvolution;
import java.util.HashMap;
import java.util.ArrayList;
import com.brandon3055.brandonscore.lib.Vec3I;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandler;
import net.minecraft.util.math.BlockPos;
import java.util.Map;
import net.minecraft.entity.Entity;
import java.util.List;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.ManagedEnum;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import net.minecraftforge.fml.common.Optional;
import appeng.api.movable.IMovableTile;
import com.brandon3055.draconicevolution.api.IENetEffectTile;
import com.brandon3055.draconicevolution.api.ICrystalLink;
import com.brandon3055.draconicevolution.integration.funkylocomotion.IMovableStructure;
import com.brandon3055.draconicevolution.api.ITeleportEndPoint;
import net.minecraft.util.ITickable;
import com.brandon3055.brandonscore.blocks.TileInventoryBase;

@Optional.Interface(modid = "appliedenergistics2", iface = "appeng.api.movable.IMovableTile")
public class TileDislocatorReceptacle extends TileInventoryBase implements ITickable, ITeleportEndPoint, IMovableStructure, ICrystalLink, IENetEffectTile, IMovableTile
{
    public final ManagedBool NEW_OFFSETS;
    public final ManagedBool ACTIVE;
    public final ManagedBool CAMO;
    public final ManagedBool LT_REDSTONE;
    public final ManagedVec3I SPAWN_POS;
    public final ManagedEnum<EnumFacing.Axis> ACTIVE_AXIS;
    public final ManagedBool IS_BOUND;
    public final ManagedVec3I LINKED_CRYSTAL;
    public final ManagedByte REMOTE_CRYSTAL_TIER;
    public final ManagedByte LINKED_FLOW_RATE;
    public final ManagedVec3I CRYSTAL_LINK_POS;
    public int hiddenTime;
    public boolean igniting;
    public boolean frameMoving;
    private List<Entity> teleportQ;
    private Map<Integer, Integer> coolDownMap;
    private Map<Integer, Integer> arrivalsMap;
    private BlockPos remotePosCache;
    private int remoteDimCache;
    private int invalidLinkTime;
    protected ENetFXHandler fxHandler;
    boolean hashCached;
    int hashID;
    
    public TileDislocatorReceptacle() {
        this.NEW_OFFSETS = (ManagedBool)this.register("NEW_OFFSETS", (IManagedData)new ManagedBool(false)).saveToTile().finish();
        this.ACTIVE = (ManagedBool)this.register("ACTIVE", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.CAMO = (ManagedBool)this.register("CAMO", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.LT_REDSTONE = (ManagedBool)this.register("LT_REDSTONE", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.SPAWN_POS = (ManagedVec3I)this.register("SPAWN_POS", (IManagedData)new ManagedVec3I(new Vec3I(0, -999, 0))).saveToTile().syncViaTile().finish();
        this.ACTIVE_AXIS = (ManagedEnum<EnumFacing.Axis>)this.register("ACTIVE_AXIS", (IManagedData)new ManagedEnum((Enum)EnumFacing.Axis.X)).syncViaTile().saveToTile().finish();
        this.IS_BOUND = (ManagedBool)this.register("IS_BOUND", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().finish();
        this.LINKED_CRYSTAL = (ManagedVec3I)this.register("CRYSTAL_POS", (IManagedData)new ManagedVec3I(new Vec3I(0, -999, 0))).saveToTile().syncViaTile().finish();
        this.REMOTE_CRYSTAL_TIER = (ManagedByte)this.register("CRYSTAL_POS_TIER", (IManagedData)new ManagedByte(0)).saveToTile().syncViaTile().finish();
        this.LINKED_FLOW_RATE = (ManagedByte)this.register("LINKED_FLOW_RATE", (IManagedData)new ManagedByte(0)).syncViaTile().finish();
        this.CRYSTAL_LINK_POS = (ManagedVec3I)this.register("CRYSTAL_LINK_POS", (IManagedData)new ManagedVec3I(new Vec3I(0, -999, 0))).saveToTile().syncViaTile().finish();
        this.hiddenTime = 0;
        this.igniting = false;
        this.frameMoving = false;
        this.teleportQ = new ArrayList<Entity>();
        this.coolDownMap = new HashMap<Integer, Integer>();
        this.arrivalsMap = new HashMap<Integer, Integer>();
        this.remotePosCache = null;
        this.remoteDimCache = 0;
        this.invalidLinkTime = 0;
        this.hashCached = false;
        this.hashID = 0;
        this.setInventorySize(1);
        this.setShouldRefreshOnBlockChange();
        this.fxHandler = DraconicEvolution.proxy.createENetFXHandler(this);
    }
    
    public void func_73660_a() {
        super.update();
        this.updateHidden(false);
        this.updateCrystalLogic();
        if (this.field_145850_b.field_72995_K && !this.ACTIVE.value) {
            this.hiddenTime = 5;
        }
        if (!this.field_145850_b.field_72995_K && !this.NEW_OFFSETS.value && this.ACTIVE.value) {
            this.deactivate();
            this.attemptIgnition();
            this.NEW_OFFSETS.value = true;
        }
        if (this.frameMoving) {
            if (this.ACTIVE.value) {
                this.finishMove(this.field_174879_c, new HashSet<BlockPos>());
            }
            this.frameMoving = false;
            this.checkIn();
        }
        for (final Entity entity : this.teleportQ) {
            final ItemStack stack = this.func_70301_a(0);
            if (!(stack.func_77973_b() instanceof Dislocator)) {
                this.deactivate();
                return;
            }
            final Teleporter.TeleportLocation location = ((Dislocator)stack.func_77973_b()).getLocation(stack, this.field_145850_b);
            if (DEFeatures.dislocatorBound.isValid(stack) && location != null) {
                location.setYaw(entity.field_70177_z);
                location.setPitch(entity.field_70125_A);
            }
            if (location == null) {
                if (!DEFeatures.dislocatorBound.isValid(stack)) {
                    this.deactivate();
                }
                else if (entity instanceof EntityPlayer) {
                    if (DEFeatures.dislocatorBound.isPlayer(stack)) {
                        ChatHelper.translate((ICommandSender)entity, "info.de.bound_dislocator.cant_find_player", TextFormatting.RED, new Object[0]);
                    }
                    else {
                        ChatHelper.translate((ICommandSender)entity, "info.de.bound_dislocator.cant_find_target", TextFormatting.RED, new Object[0]);
                    }
                }
                this.teleportQ.clear();
                return;
            }
            DEFeatures.dislocatorBound.notifyArriving(stack, this.field_145850_b, entity);
            DESoundHandler.playSoundFromServer(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, entity.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
            location.teleport(entity);
            DESoundHandler.playSoundFromServer(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, DESoundHandler.portal, SoundCategory.PLAYERS, 0.1f, entity.field_70170_p.field_73012_v.nextFloat() * 0.1f + 0.9f, false, 32.0);
        }
        try {
            List<Integer> toRemove = new ArrayList<Integer>();
            for (final Integer key : this.coolDownMap.keySet()) {
                if (this.coolDownMap.get(key) > 0) {
                    this.coolDownMap.put(key, this.coolDownMap.get(key) - 1);
                }
                else {
                    toRemove.add(key);
                }
            }
            for (final Integer i : toRemove) {
                this.coolDownMap.remove(i);
            }
            toRemove.clear();
            toRemove = new ArrayList<Integer>();
            for (final Integer key : this.arrivalsMap.keySet()) {
                if (this.arrivalsMap.get(key) > 0) {
                    this.arrivalsMap.put(key, this.arrivalsMap.get(key) - 1);
                }
                else {
                    toRemove.add(key);
                }
            }
            for (final Integer i : toRemove) {
                this.arrivalsMap.remove(i);
            }
            toRemove.clear();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        this.teleportQ.clear();
    }
    
    private void updateCrystalLogic() {
        this.fxHandler.update();
        final boolean boundCrystals = this.ACTIVE.value && this.IS_BOUND.value && this.LINKED_CRYSTAL.vec.y != -999;
        if (this.field_145850_b.field_72995_K && boundCrystals && this.REMOTE_CRYSTAL_TIER.detectChanges()) {
            this.fxHandler.reloadConnections();
        }
        if (!this.field_145850_b.field_72995_K && boundCrystals) {
            if (DEEventHandler.serverTicks % 10 == 0) {
                final TileEntity remoteTile = (TileEntity)this.getRemoteReceptacle();
                final ICrystalLink remote = this.getRemoteCrystal();
                if (remoteTile != null && remote instanceof IENetEffectTile) {
                    final int i = remote.getLinks().indexOf(remoteTile.func_174877_v());
                    final List<Byte> rates = ((IENetEffectTile)remote).getFlowRates();
                    if (i >= 0 && i < rates.size()) {
                        this.LINKED_FLOW_RATE.value = rates.get(i);
                    }
                    else {
                        this.LINKED_FLOW_RATE.value = 0;
                    }
                }
                else {
                    this.LINKED_FLOW_RATE.value = 0;
                }
            }
            if (this.LINKED_FLOW_RATE.value != 0 && DEEventHandler.serverTicks % 100 == 0) {
                this.dataManager.forceSync((IManagedData)this.LINKED_FLOW_RATE);
            }
        }
        else if (!this.field_145850_b.field_72995_K) {
            this.LINKED_FLOW_RATE.value = 0;
        }
    }
    
    public void setHidden() {
        final boolean firstSet = this.hiddenTime == 0;
        this.hiddenTime = 30;
        if (firstSet) {
            this.updateHidden(true);
        }
    }
    
    private void updateHidden(final boolean setHidden) {
        if (this.field_145850_b.field_72995_K && this.hiddenTime > 0) {
            --this.hiddenTime;
            if (this.hiddenTime == 0 || setHidden) {
                final long time = System.nanoTime();
                for (final BlockPos checkPos : BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-1, -1, -1), this.field_174879_c.func_177982_a(1, 1, 1))) {
                    final TileEntity tile = this.field_145850_b.func_175625_s(checkPos);
                    if (tile instanceof TilePortal) {
                        final BlockPos spawn = (this.SPAWN_POS.vec.y == -999) ? this.field_174879_c : this.getSpawnPos();
                        final TilePortal tPortal = (TilePortal)tile;
                        if (!tPortal.getMasterPos().equals((Object)this.field_174879_c) || tPortal.updateTime == time) {
                            continue;
                        }
                        if (!setHidden) {
                            this.field_145850_b.func_184134_a(spawn.func_177958_n() + 0.5, spawn.func_177956_o() + 0.5, spawn.func_177952_p() + 0.5, SoundEvents.field_187625_bm, SoundCategory.BLOCKS, 2.0f, 0.5f + this.field_145850_b.field_73012_v.nextFloat() * 0.1f, false);
                        }
                        ((TilePortal)tile).propRenderUpdate(time, !setHidden);
                    }
                }
            }
        }
    }
    
    public boolean onBlockActivated(final EntityPlayer player) {
        if (this.field_145850_b.field_72995_K) {
            return !this.LT_REDSTONE.value;
        }
        InventoryUtils.handleHeldStackTransfer(0, (IInventory)this, player);
        return true;
    }
    
    public void func_70299_a(final int index, final ItemStack stack) {
        final ItemStack prev = this.func_70301_a(0);
        super.func_70299_a(index, stack);
        if (DEFeatures.dislocatorBound.isValid(prev) && !DEFeatures.dislocatorBound.isPlayer(prev)) {
            DislocatorLinkHandler.removeLink(this.field_145850_b, prev);
        }
        this.IS_BOUND.value = false;
        if (this.func_70301_a(0).func_190926_b() && this.ACTIVE.value) {
            this.deactivate();
        }
        else if (!this.func_70301_a(0).func_190926_b()) {
            this.attemptIgnition();
            this.checkIn();
        }
    }
    
    public ItemStack func_70298_a(final int index, final int count) {
        final ItemStack prev = this.func_70301_a(0);
        final ItemStack ret = super.func_70298_a(index, count);
        if (DEFeatures.dislocatorBound.isValid(prev) && !DEFeatures.dislocatorBound.isPlayer(prev)) {
            DislocatorLinkHandler.removeLink(this.field_145850_b, prev);
        }
        this.IS_BOUND.value = false;
        if (this.func_70301_a(0).func_190926_b() && this.ACTIVE.value) {
            this.deactivate();
        }
        else if (!this.func_70301_a(0).func_190926_b()) {
            this.attemptIgnition();
            this.checkIn();
        }
        return ret;
    }
    
    private void checkIn() {
        final ItemStack stack = this.func_70301_a(0);
        if (DEFeatures.dislocatorBound.isValid(stack) && !DEFeatures.dislocatorBound.isPlayer(stack)) {
            DislocatorLinkHandler.updateLink(this.field_145850_b, stack, this.field_174879_c, this.field_145850_b.field_73011_w.getDimension());
            this.IS_BOUND.value = true;
        }
        else {
            this.IS_BOUND.value = false;
        }
    }
    
    public boolean func_94041_b(final int index, final ItemStack stack) {
        return stack.func_77973_b() instanceof Dislocator;
    }
    
    public void handleEntityTeleport(final Entity entity) {
        if (this.field_145850_b.field_72995_K || this.teleportQ.contains(entity) || this.coolDownMap.containsKey(entity.func_145782_y())) {
            return;
        }
        if (this.arrivalsMap.containsKey(entity.func_145782_y())) {
            if (entity instanceof EntityPlayer && this.arrivalsMap.get(entity.func_145782_y()) < 10) {
                new PacketCustom((Object)"DEPCChannel", 1).writePos(this.field_174879_c).sendToPlayer((EntityPlayer)entity);
            }
            this.arrivalsMap.put(entity.func_145782_y(), 10);
            return;
        }
        this.coolDownMap.put(entity.func_145782_y(), 10);
        this.teleportQ.add(entity);
    }
    
    public void deactivate() {
        if (!this.field_145850_b.field_72995_K) {
            this.ACTIVE.value = false;
        }
        final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
        if (state.func_177230_c() == DEFeatures.dislocatorReceptacle) {
            this.field_145850_b.func_175656_a(this.field_174879_c, state.func_177226_a((IProperty)DislocatorReceptacle.ACTIVE, (Comparable)false));
        }
        for (final BlockPos checkPos : BlockPos.func_177980_a(this.field_174879_c.func_177982_a(-1, -1, -1), this.field_174879_c.func_177982_a(1, 1, 1))) {
            final TileEntity tile = this.field_145850_b.func_175625_s(checkPos);
            if (tile instanceof TilePortal && ((TilePortal)tile).getMasterPos().equals((Object)this.field_174879_c)) {
                this.field_145850_b.func_175698_g(tile.func_174877_v());
            }
        }
        this.updateBlock();
    }
    
    public boolean attemptIgnition() {
        this.NEW_OFFSETS.value = true;
        final ItemStack stack = this.func_70301_a(0);
        if ((!(stack.func_77973_b() instanceof Dislocator) || ((Dislocator)stack.func_77973_b()).getLocation(stack, this.field_145850_b) == null) && !DEFeatures.dislocatorBound.isValid(stack)) {
            return false;
        }
        final PairKV<EnumFacing.Axis, List<BlockPos>> portalConfiguration = this.scanConfigurations();
        if (portalConfiguration != null) {
            this.igniting = true;
            for (final BlockPos portalBlock : (List)portalConfiguration.getValue()) {
                this.field_145850_b.func_175656_a(portalBlock, DEFeatures.portal.func_176223_P().func_177226_a((IProperty)Portal.AXIS, (Comparable)portalConfiguration.getKey()));
                final TileEntity tile = this.field_145850_b.func_175625_s(portalBlock);
                if (tile instanceof TilePortal) {
                    ((TilePortal)tile).setMasterPos(this.field_174879_c);
                }
            }
            this.ACTIVE.value = true;
            this.ACTIVE_AXIS.value = (Enum)portalConfiguration.getKey();
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state.func_177230_c() == DEFeatures.dislocatorReceptacle) {
                this.field_145850_b.func_175656_a(this.field_174879_c, state.func_177226_a((IProperty)DislocatorReceptacle.ACTIVE, (Comparable)true));
            }
            this.updateBlock();
            this.igniting = false;
            if (DEFeatures.dislocatorBound.isValid(stack) && !DEFeatures.dislocatorBound.isPlayer(stack)) {
                this.updateSpawnBlock((List<BlockPos>)portalConfiguration.getValue());
                this.updateLinkBlock((List<BlockPos>)portalConfiguration.getValue());
            }
            return true;
        }
        return false;
    }
    
    private void updateSpawnBlock(final List<BlockPos> rawBlocks) {
        final Map<Integer, List<BlockPos>> levelMap = new HashMap<Integer, List<BlockPos>>();
        rawBlocks.forEach(block -> levelMap.computeIfAbsent(block.func_177956_o(), integer -> new ArrayList()).add(block));
        final LinkedList<Integer> levels = new LinkedList<Integer>(levelMap.keySet());
        levels.sort(Comparator.naturalOrder());
        final List<BlockPos> foundValid = new ArrayList<BlockPos>();
        for (final int level : levels) {
            final List<BlockPos> blocks = levelMap.get(level);
            for (final BlockPos pos : blocks) {
                if (this.field_145850_b.func_175623_d(pos.func_177984_a()) || this.field_145850_b.func_180495_p(pos.func_177984_a()).func_177230_c() == DEFeatures.portal) {
                    foundValid.add(pos);
                }
            }
            if (!foundValid.isEmpty()) {
                break;
            }
        }
        if (foundValid.isEmpty()) {
            this.SPAWN_POS.vec = new Vec3I(0, -999, 0);
            return;
        }
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxZ = Integer.MIN_VALUE;
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;
        for (final BlockPos pos2 : foundValid) {
            if (pos2.func_177958_n() > maxX) {
                maxX = pos2.func_177958_n();
            }
            if (pos2.func_177956_o() > maxY) {
                maxY = pos2.func_177956_o();
            }
            if (pos2.func_177952_p() > maxZ) {
                maxZ = pos2.func_177952_p();
            }
            if (pos2.func_177958_n() < minX) {
                minX = pos2.func_177958_n();
            }
            if (pos2.func_177956_o() < minY) {
                minY = pos2.func_177956_o();
            }
            if (pos2.func_177952_p() < minZ) {
                minZ = pos2.func_177952_p();
            }
        }
        final Vec3D center = new Vec3D(minX + (maxX - minX) / 2 + 0.5, minY + (maxY - minY) / 2 + 0.5, minZ + (maxZ - minZ) / 2 + 0.5);
        BlockPos closestPos = foundValid.get(0);
        double closest = 1.0E7;
        for (final BlockPos pos3 : foundValid) {
            final double dist = Utils.getDistanceSq(pos3.func_177958_n() + 0.5, pos3.func_177956_o() + 0.5, pos3.func_177952_p() + 0.5, center.x, center.y, center.z);
            if (dist < closest) {
                closest = dist;
                closestPos = pos3;
            }
        }
        this.setSpawnPos(closestPos);
    }
    
    private void updateLinkBlock(final List<BlockPos> rawBlocks) {
        if (rawBlocks.isEmpty()) {
            this.CRYSTAL_LINK_POS.vec = new Vec3I(0, -999, 0);
            return;
        }
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        int maxZ = Integer.MIN_VALUE;
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int minZ = Integer.MAX_VALUE;
        for (final BlockPos pos : rawBlocks) {
            if (pos.func_177958_n() > maxX) {
                maxX = pos.func_177958_n();
            }
            if (pos.func_177956_o() > maxY) {
                maxY = pos.func_177956_o();
            }
            if (pos.func_177952_p() > maxZ) {
                maxZ = pos.func_177952_p();
            }
            if (pos.func_177958_n() < minX) {
                minX = pos.func_177958_n();
            }
            if (pos.func_177956_o() < minY) {
                minY = pos.func_177956_o();
            }
            if (pos.func_177952_p() < minZ) {
                minZ = pos.func_177952_p();
            }
        }
        final Vec3D center = new Vec3D(minX + (maxX - minX) / 2 + 0.5, minY + (maxY - minY) / 2 + 0.5, minZ + (maxZ - minZ) / 2 + 0.5);
        BlockPos closestPos = rawBlocks.get(0);
        double closest = 1.0E7;
        for (final BlockPos pos2 : rawBlocks) {
            final double dist = Utils.getDistanceSq(pos2.func_177958_n() + 0.5, pos2.func_177956_o() + 0.5, pos2.func_177952_p() + 0.5, center.x, center.y, center.z);
            if (dist < closest) {
                closest = dist;
                closestPos = pos2;
            }
        }
        this.setLinkPos(closestPos);
    }
    
    private PairKV<EnumFacing.Axis, List<BlockPos>> scanConfigurations() {
        List<BlockPos> scanned = new ArrayList<BlockPos>();
        for (final BlockPos offset : FacingUtils.AROUND_X) {
            final List<BlockPos> portalBlocks = this.scanFromOrigin(this.field_174879_c.func_177971_a((Vec3i)offset), EnumFacing.Axis.X, scanned);
            if (portalBlocks != null) {
                return (PairKV<EnumFacing.Axis, List<BlockPos>>)new PairKV((Object)EnumFacing.Axis.X, (Object)portalBlocks);
            }
        }
        scanned = new ArrayList<BlockPos>();
        for (final BlockPos offset : FacingUtils.AROUND_Y) {
            final List<BlockPos> portalBlocks = this.scanFromOrigin(this.field_174879_c.func_177971_a((Vec3i)offset), EnumFacing.Axis.Y, scanned);
            if (portalBlocks != null) {
                return (PairKV<EnumFacing.Axis, List<BlockPos>>)new PairKV((Object)EnumFacing.Axis.Y, (Object)portalBlocks);
            }
        }
        scanned = new ArrayList<BlockPos>();
        for (final BlockPos offset : FacingUtils.AROUND_Z) {
            final List<BlockPos> portalBlocks = this.scanFromOrigin(this.field_174879_c.func_177971_a((Vec3i)offset), EnumFacing.Axis.Z, scanned);
            if (portalBlocks != null) {
                return (PairKV<EnumFacing.Axis, List<BlockPos>>)new PairKV((Object)EnumFacing.Axis.Z, (Object)portalBlocks);
            }
        }
        return null;
    }
    
    private List<BlockPos> scanFromOrigin(final BlockPos scanOrigin, final EnumFacing.Axis scanAxis, final List<BlockPos> alreadyScanned) {
        if (!this.field_145850_b.func_175623_d(scanOrigin) || alreadyScanned.contains(scanOrigin)) {
            return null;
        }
        final List<BlockPos> scannedBlocks = new ArrayList<BlockPos>();
        if (this.scanPortal(scanOrigin, scanOrigin, scanAxis, scannedBlocks, alreadyScanned)) {
            return scannedBlocks;
        }
        return null;
    }
    
    private boolean scanPortal(final BlockPos scanPos, final BlockPos origin, final EnumFacing.Axis scanAxis, final List<BlockPos> scanList, final List<BlockPos> blackList) {
        if (Utils.getDistanceAtoB(new Vec3D(scanPos), new Vec3D(origin)) > 100.0) {
            return false;
        }
        scanList.add(scanPos);
        for (final EnumFacing facing : FacingUtils.getFacingsAroundAxis(scanAxis)) {
            final BlockPos nextPos = scanPos.func_177972_a(facing);
            if (!scanList.contains(nextPos)) {
                if (!this.isFrame(nextPos)) {
                    if (!this.field_145850_b.func_175623_d(nextPos)) {
                        return false;
                    }
                    if (!this.scanPortal(nextPos, origin, scanAxis, scanList, blackList)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    private boolean isFrame(final BlockPos pos) {
        final IBlockState state = this.field_145850_b.func_180495_p(pos);
        return state.func_177230_c() == DEFeatures.infusedObsidian || state.func_177230_c() == DEFeatures.dislocatorReceptacle;
    }
    
    public BlockPos getArrivalPos(final String linkID) {
        if (!this.ACTIVE.value || !DEFeatures.dislocatorBound.isValid(this.func_70301_a(0)) || !DEFeatures.dislocatorBound.getLinkID(this.func_70301_a(0)).equals(linkID)) {
            return null;
        }
        return (this.SPAWN_POS.vec.y == -999) ? null : this.getSpawnPos();
    }
    
    public void entityArriving(final Entity entity) {
        final Entity rootEntity = entity.func_184208_bv();
        final PassengerHelper passengerHelper = new PassengerHelper(rootEntity);
        passengerHelper.forEach(e -> {
            final Integer n = this.arrivalsMap.put(e.func_145782_y(), 10);
        });
    }
    
    public void setSpawnPos(final BlockPos spawnPos) {
        this.SPAWN_POS.vec.set(this.field_174879_c.func_177973_b((Vec3i)spawnPos));
    }
    
    protected BlockPos getSpawnPos() {
        return this.field_174879_c.func_177973_b((Vec3i)this.SPAWN_POS.vec.getPos());
    }
    
    public void setLinkPos(final BlockPos spawnPos) {
        this.CRYSTAL_LINK_POS.vec.set(this.field_174879_c.func_177973_b((Vec3i)spawnPos));
    }
    
    protected BlockPos getLinkPos() {
        return this.field_174879_c.func_177973_b((Vec3i)this.CRYSTAL_LINK_POS.vec.getPos());
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public boolean prepareToMove() {
        return true;
    }
    
    @Optional.Method(modid = "appliedenergistics2")
    public void doneMoving() {
        this.checkIn();
    }
    
    public Iterable<BlockPos> getBlocksForFrameMove() {
        if (this.ACTIVE.value) {
            for (final BlockPos offset : FacingUtils.getAroundAxis((EnumFacing.Axis)this.ACTIVE_AXIS.value)) {
                final BlockPos next = this.field_174879_c.func_177971_a((Vec3i)offset);
                if (this.field_145850_b.func_180495_p(next).func_177230_c() == DEFeatures.portal) {
                    final HashSet<BlockPos> blocks = new HashSet<BlockPos>();
                    this.findActiveBlocksOnAxis((EnumFacing.Axis)this.ACTIVE_AXIS.value, next, blocks);
                    return blocks;
                }
            }
        }
        else {
            final PairKV<EnumFacing.Axis, List<BlockPos>> config = this.scanConfigurations();
            if (config != null) {
                final HashSet<BlockPos> blocks2 = new HashSet<BlockPos>();
                for (final BlockPos ppos : (List)config.getValue()) {
                    for (final BlockPos offset2 : FacingUtils.getAroundAxis((EnumFacing.Axis)config.getKey())) {
                        final BlockPos next2 = ppos.func_177971_a((Vec3i)offset2);
                        if (!blocks2.contains(next2)) {
                            if (this.field_145850_b.func_180495_p(next2).func_177230_c() == DEFeatures.infusedObsidian) {
                                blocks2.add(next2);
                            }
                        }
                    }
                }
                return blocks2;
            }
        }
        return (Iterable<BlockPos>)Collections.emptyList();
    }
    
    public void findActiveBlocksOnAxis(final EnumFacing.Axis axis, final BlockPos pos, final HashSet<BlockPos> blocks) {
        blocks.add(pos);
        for (final BlockPos offset : FacingUtils.getAroundAxis(axis)) {
            final BlockPos next = pos.func_177971_a((Vec3i)offset);
            if (!blocks.contains(next)) {
                final IBlockState state = this.field_145850_b.func_180495_p(next);
                if (state.func_177230_c() == DEFeatures.portal) {
                    this.findActiveBlocksOnAxis(axis, next, blocks);
                }
                else if (state.func_177230_c() == DEFeatures.infusedObsidian) {
                    blocks.add(next);
                }
            }
        }
    }
    
    public void finishMove(final BlockPos pos, final HashSet<BlockPos> blocks) {
        for (final EnumFacing facing : FacingUtils.getFacingsAroundAxis((EnumFacing.Axis)this.ACTIVE_AXIS.value)) {
            final BlockPos np = pos.func_177972_a(facing);
            if (!blocks.contains(np)) {
                final IBlockState state = this.field_145850_b.func_180495_p(np);
                if (state.func_177230_c() == DEFeatures.portal) {
                    final TileEntity tile = this.field_145850_b.func_175625_s(np);
                    if (tile instanceof TilePortal) {
                        ((TilePortal)tile).frameMoving = false;
                    }
                    blocks.add(np);
                    this.finishMove(np, blocks);
                }
            }
        }
    }
    
    protected void setCrystalPos(final BlockPos crystalPos) {
        this.LINKED_CRYSTAL.vec.set(this.field_174879_c.func_177973_b((Vec3i)crystalPos));
    }
    
    protected BlockPos getCrystalPos() {
        return this.field_174879_c.func_177973_b((Vec3i)this.LINKED_CRYSTAL.vec.getPos());
    }
    
    private TileDislocatorReceptacle getRemoteReceptacle() {
        return this.getRemoteReceptacle(false);
    }
    
    private TileDislocatorReceptacle getRemoteReceptacle(final boolean skipRemoteCheck) {
        if (!this.IS_BOUND.value || !this.ACTIVE.value) {
            return null;
        }
        if (this.invalidLinkTime > 0) {
            --this.invalidLinkTime;
            return null;
        }
        if (this.remotePosCache == null) {
            final ItemStack stack = this.func_70301_a(0);
            if (!DEFeatures.dislocatorBound.isValid(stack) || DEFeatures.dislocatorBound.isPlayer(stack)) {
                return null;
            }
            final TileEntity tile = DislocatorLinkHandler.getTargetTile(this.field_145850_b, stack);
            if (!(tile instanceof TileDislocatorReceptacle)) {
                this.invalidLinkTime = 100;
                return null;
            }
            this.remotePosCache = tile.func_174877_v();
            this.remoteDimCache = tile.func_145831_w().field_73011_w.getDimension();
        }
        final MinecraftServer server = this.field_145850_b.func_73046_m();
        if (server != null) {
            final TileEntity tile = server.func_71218_a(this.remoteDimCache).func_175625_s(this.remotePosCache);
            if (tile instanceof TileDislocatorReceptacle) {
                if (skipRemoteCheck) {
                    return (TileDislocatorReceptacle)tile;
                }
                if (((TileDislocatorReceptacle)tile).ACTIVE.value && ((TileDislocatorReceptacle)tile).getRemoteReceptacle(true) == this) {
                    return (TileDislocatorReceptacle)tile;
                }
            }
            this.remotePosCache = null;
            return null;
        }
        return null;
    }
    
    private ICrystalLink getRemoteCrystal() {
        final TileDislocatorReceptacle tile = this.getRemoteReceptacle();
        if (tile != null) {
            final MinecraftServer server = this.field_145850_b.func_73046_m();
            if (server != null && tile.LINKED_CRYSTAL.vec.y != -999) {
                final TileEntity crystal = server.func_71218_a(this.remoteDimCache).func_175625_s(tile.getCrystalPos());
                if (crystal instanceof IENetEffectTile) {
                    this.REMOTE_CRYSTAL_TIER.value = (byte)((IENetEffectTile)crystal).getTier();
                    return (ICrystalLink)crystal;
                }
                return null;
            }
        }
        return null;
    }
    
    @Nonnull
    public List<BlockPos> getLinks() {
        if (this.LINKED_CRYSTAL.vec.y != -999) {
            return Collections.singletonList(this.getCrystalPos());
        }
        return Collections.emptyList();
    }
    
    public boolean binderUsed(final EntityPlayer player, final BlockPos linkTarget, final EnumFacing sideClicked) {
        return false;
    }
    
    public boolean createLink(final ICrystalLink otherCrystal) {
        this.setCrystalPos(((TileEntity)otherCrystal).func_174877_v());
        return true;
    }
    
    public void breakLink(final BlockPos otherCrystal) {
        this.LINKED_CRYSTAL.vec = new Vec3I(0, -999, 0);
    }
    
    public int balanceMode() {
        final ICrystalLink remote = this.getRemoteCrystal();
        return (remote != null) ? remote.balanceMode() : 1;
    }
    
    public int maxLinks() {
        return 1;
    }
    
    public int maxLinkRange() {
        return 32;
    }
    
    public int getEnergyStored() {
        final ICrystalLink remote = this.getRemoteCrystal();
        return (remote != null) ? remote.getEnergyStored() : 0;
    }
    
    public int getMaxEnergyStored() {
        final ICrystalLink remote = this.getRemoteCrystal();
        return (remote != null) ? remote.getMaxEnergyStored() : 0;
    }
    
    public void modifyEnergyStored(final int energy) {
        final ICrystalLink remote = this.getRemoteCrystal();
        if (remote != null) {
            remote.modifyEnergyStored(energy);
        }
    }
    
    public Vec3D getBeamLinkPos(final BlockPos linkTo) {
        final double dist = FacingUtils.destanceInDirection(this.field_174879_c, linkTo, FacingUtils.getAxisFaces((EnumFacing.Axis)this.ACTIVE_AXIS.value)[0]);
        final Vec3D vec = Vec3D.getCenter(this.getLinkPos());
        EnumFacing facing;
        if (dist > 0.0) {
            facing = FacingUtils.getAxisFaces((EnumFacing.Axis)this.ACTIVE_AXIS.value)[0];
        }
        else {
            facing = FacingUtils.getAxisFaces((EnumFacing.Axis)this.ACTIVE_AXIS.value)[1];
        }
        vec.add(facing.func_82601_c() * 0.35, facing.func_96559_d() * 0.35, facing.func_82599_e() * 0.35);
        return vec;
    }
    
    public boolean renderBeamTermination() {
        return true;
    }
    
    public ENetFXHandler createServerFXHandler() {
        return new ENetFXHandlerServer(this);
    }
    
    @SideOnly(Side.CLIENT)
    public ENetFXHandler createClientFXHandler() {
        return new ENetFXHandlerClient(this);
    }
    
    public boolean hasStaticFX() {
        return false;
    }
    
    public CrystalGLFXBase createStaticFX() {
        return null;
    }
    
    public LinkedList<Byte> getFlowRates() {
        return new LinkedList<Byte>(Collections.singletonList(this.LINKED_FLOW_RATE.value));
    }
    
    public int getTier() {
        return this.REMOTE_CRYSTAL_TIER.value;
    }
    
    public int getIDHash() {
        if (!this.hashCached) {
            this.hashID = this.field_174879_c.hashCode();
            this.hashCached = true;
        }
        return this.hashID;
    }
    
    private static class PassengerHelper
    {
        public Entity entity;
        public LinkedList<PassengerHelper> passengers;
        
        public PassengerHelper(final Entity entity) {
            this.passengers = new LinkedList<PassengerHelper>();
            this.entity = entity;
            for (final Entity passenger : entity.func_184188_bt()) {
                this.passengers.add(new PassengerHelper(passenger));
            }
        }
        
        public void forEach(final Consumer<Entity> action) {
            action.accept(this.entity);
            this.passengers.forEach(helper -> helper.forEach(action));
        }
    }
}
