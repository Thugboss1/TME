// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import de.teamlapen.vampirism.api.event.FactionEvent;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import de.teamlapen.vampirism.api.event.VampirismVillageEvent;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.entity.passive.EntityVillager;
import java.util.List;
import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.world.IVampirismVillage;

public class ModEventFactory
{
    public static boolean fireVillagerCaptureEvent(@Nonnull final IVampirismVillage village, @Nonnull final List<EntityVillager> villagerIn, @Nullable final IPlayableFaction<?> controllingFactionIn, @Nonnull final IPlayableFaction<?> capturingFactionIn, @Nonnull final AxisAlignedBB affectedArea) {
        final VampirismVillageEvent.VillagerCaptureFinish event = new VampirismVillageEvent.VillagerCaptureFinish(village, villagerIn, controllingFactionIn, capturingFactionIn, affectedArea);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event.getResult().equals((Object)Event.Result.DENY);
    }
    
    public static ResourceLocation fireSpawnCaptureEntityEvent(@Nullable final IVampirismVillage village, @Nonnull final IFaction<?> faction) {
        final VampirismVillageEvent.SpawnCaptureEntity event = new VampirismVillageEvent.SpawnCaptureEntity(village, faction);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event.getEntity();
    }
    
    public static VampirismVillageEvent.SpawnNewVillager fireSpawnNewVillagerEvent(@Nonnull final IVampirismVillage village, @Nonnull final EntityVillager seed, final boolean converted, final IPlayableFaction<?> controllingFaction) {
        final VampirismVillageEvent.SpawnNewVillager event = new VampirismVillageEvent.SpawnNewVillager(village, seed, converted, controllingFaction);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event;
    }
    
    public static void fireReplaceVillageBlockEvent(@Nullable final IVampirismVillage village, @Nonnull final World world, @Nonnull final IBlockState b, @Nonnull final BlockPos pos, @Nonnull final IPlayableFaction<?> controllingFaction) {
        final VampirismVillageEvent.ReplaceBlock event = new VampirismVillageEvent.ReplaceBlock(village, world, b, pos, controllingFaction);
        MinecraftForge.EVENT_BUS.post((Event)event);
    }
    
    public static boolean fireInitiateCaptureEvent(@Nonnull final IVampirismVillage village, @Nonnull final World world, @Nullable final IPlayableFaction<?> controllingFaction, @Nonnull final IPlayableFaction<?> capturingFaction) {
        final VampirismVillageEvent.InitiateCapture event = new VampirismVillageEvent.InitiateCapture(village, world, controllingFaction, capturingFaction);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return !event.getResult().equals((Object)Event.Result.DENY);
    }
    
    public static VampirismVillageEvent.SpawnFactionVillager fireSpawnFactionVillagerEvent(@Nullable final IVampirismVillage village, @Nonnull final EntityVillager seed, @Nonnull final IPlayableFaction<?> controllingFaction) {
        final VampirismVillageEvent.SpawnFactionVillager event = new VampirismVillageEvent.SpawnFactionVillager(village, seed, controllingFaction);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event;
    }
    
    public static void fireUpdateBoundingBoxEvent(@Nullable final IVampirismVillage village, @Nonnull final StructureBoundingBox bb) {
        final VampirismVillageEvent.UpdateBoundingBox event = new VampirismVillageEvent.UpdateBoundingBox(village, bb);
        MinecraftForge.EVENT_BUS.post((Event)event);
    }
    
    public static Event.Result fireCanJoinFactionEvent(@Nonnull final IFactionPlayerHandler playerHandler, @Nullable final IPlayableFaction<?> currentFaction, final IPlayableFaction<?> newFaction) {
        final FactionEvent.CanJoinFaction event = new FactionEvent.CanJoinFaction(playerHandler, currentFaction, newFaction);
        MinecraftForge.EVENT_BUS.post((Event)event);
        return event.getResult();
    }
    
    public static boolean fireChangeLevelOrFactionEvent(@Nonnull final IFactionPlayerHandler player, @Nullable final IPlayableFaction currentFaction, final int currentLevel, @Nullable final IPlayableFaction newFaction, final int newLevel) {
        final FactionEvent.ChangeLevelOrFaction event = new FactionEvent.ChangeLevelOrFaction(player, currentFaction, currentLevel, newFaction, newLevel);
        return MinecraftForge.EVENT_BUS.post((Event)event);
    }
}
