// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.event;

import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import de.teamlapen.vampirism.api.entity.IVillageCaptureEntity;
import net.minecraftforge.fml.common.eventhandler.Cancelable;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import javax.annotation.Nonnull;
import net.minecraft.entity.passive.EntityVillager;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.world.IVampirismVillage;
import net.minecraftforge.fml.common.eventhandler.Event;

public abstract class VampirismVillageEvent extends Event
{
    @Nullable
    private final IVampirismVillage village;
    
    public VampirismVillageEvent(@Nullable final IVampirismVillage village) {
        this.village = village;
    }
    
    @Nullable
    public IVampirismVillage getVillage() {
        return this.village;
    }
    
    @Event.HasResult
    public static class SpawnNewVillager extends VampirismVillageEvent
    {
        @Nonnull
        private final EntityVillager seedVillager;
        @Nullable
        private EntityVillager newVillager;
        private boolean willBeConverted;
        private final IPlayableFaction<?> faction;
        
        public SpawnNewVillager(@Nonnull final IVampirismVillage village, @Nonnull final EntityVillager seedVillager, final boolean willBeConverted, final IPlayableFaction<?> faction) {
            super(village);
            this.seedVillager = seedVillager;
            this.willBeConverted = willBeConverted;
            this.faction = faction;
        }
        
        public EntityVillager getNewVillager() {
            return this.newVillager;
        }
        
        public void setNewVillager(final EntityVillager newVillager) {
            this.newVillager = newVillager;
        }
        
        @Nonnull
        public EntityVillager getSeedVillager() {
            return this.seedVillager;
        }
        
        public boolean isWillBeConverted() {
            return this.willBeConverted;
        }
        
        public void setWillBeConverted(final boolean willBeConverted) {
            this.willBeConverted = willBeConverted;
        }
        
        public IPlayableFaction<?> getFaction() {
            return this.faction;
        }
    }
    
    @Cancelable
    public static class MakeAggressive extends VampirismVillageEvent
    {
        private final EntityVillager oldVillager;
        @Nullable
        private IVillageCaptureEntity captureVillager;
        
        public MakeAggressive(@Nullable final IVampirismVillage village, @Nonnull final EntityVillager villager) {
            super(village);
            this.oldVillager = villager;
        }
        
        @Nullable
        public IVillageCaptureEntity getAggressiveVillager() {
            return this.captureVillager;
        }
        
        public EntityVillager getOldVillager() {
            return this.oldVillager;
        }
        
        public void setAgressiveVillager(@Nullable final IVillageCaptureEntity captureVillager) {
            if (captureVillager != null && !(captureVillager instanceof EntityVillager)) {
                throw new IllegalArgumentException("Aggressive villager must be a instanceof EntityVillager");
            }
            this.captureVillager = captureVillager;
        }
    }
    
    @Event.HasResult
    public static class VillagerCaptureFinish extends VampirismVillageEvent
    {
        @Nonnull
        private final List<EntityVillager> villager;
        @Nullable
        private final IPlayableFaction<?> controllingFaction;
        @Nonnull
        private final IPlayableFaction<?> capturingFaction;
        @Nonnull
        private final AxisAlignedBB affectedArea;
        
        public VillagerCaptureFinish(@Nonnull final IVampirismVillage village, @Nonnull final List<EntityVillager> villagerIn, @Nullable final IPlayableFaction<?> controllingFactionIn, @Nonnull final IPlayableFaction<?> capturingFactionIn, @Nonnull final AxisAlignedBB affectedAreaIn) {
            super(village);
            this.villager = villagerIn;
            this.controllingFaction = controllingFactionIn;
            this.capturingFaction = capturingFactionIn;
            this.affectedArea = affectedAreaIn;
        }
        
        @Nonnull
        public List<EntityVillager> getVillager() {
            return this.villager;
        }
        
        @Nullable
        public IPlayableFaction<?> getControllingFaction() {
            return this.controllingFaction;
        }
        
        @Nonnull
        public IPlayableFaction<?> getCapturingFaction() {
            return this.capturingFaction;
        }
        
        @Nonnull
        public AxisAlignedBB getAffectedArea() {
            return this.affectedArea;
        }
        
        @Nonnull
        @Override
        public IVampirismVillage getVillage() {
            return super.getVillage();
        }
    }
    
    public static class SpawnCaptureEntity extends VampirismVillageEvent
    {
        @Nonnull
        private final IFaction<?> faction;
        private ResourceLocation entity;
        
        public SpawnCaptureEntity(@Nullable final IVampirismVillage village, @Nonnull final IFaction<?> f) {
            super(village);
            this.faction = f;
        }
        
        @Nonnull
        public IFaction<?> getFaction() {
            return this.faction;
        }
        
        public void setEntity(final ResourceLocation entity) {
            this.entity = entity;
        }
        
        @Nullable
        public ResourceLocation getEntity() {
            return this.entity;
        }
    }
    
    public static class SpawnFactionVillager extends VampirismVillageEvent
    {
        @Nonnull
        private final IPlayableFaction<?> faction;
        @Nonnull
        private final EntityVillager seed;
        private EntityVillager newVillager;
        private boolean poisonousBlood;
        
        public SpawnFactionVillager(@Nullable final IVampirismVillage village, @Nonnull final EntityVillager seed, @Nonnull final IPlayableFaction<?> faction) {
            super(village);
            this.faction = faction;
            this.seed = seed;
        }
        
        @Nonnull
        public IPlayableFaction<?> getFaction() {
            return this.faction;
        }
        
        @Nonnull
        public EntityVillager getSeed() {
            return this.seed;
        }
        
        @Nullable
        public EntityVillager getVillager() {
            return this.newVillager;
        }
        
        public void setVillager(final EntityVillager villager) {
            this.newVillager = villager;
        }
        
        public boolean hasPoisonousBlood() {
            return this.poisonousBlood;
        }
        
        public void setPoisonousBlood(final boolean poisonous) {
            this.poisonousBlood = poisonous;
        }
    }
    
    public static class ReplaceBlock extends VampirismVillageEvent
    {
        @Nonnull
        private final World world;
        @Nonnull
        private final IBlockState state;
        @Nonnull
        private final IPlayableFaction<?> faction;
        @Nonnull
        private final BlockPos pos;
        
        public ReplaceBlock(@Nullable final IVampirismVillage village, @Nonnull final World world, @Nonnull final IBlockState b, @Nonnull final BlockPos pos, @Nonnull final IPlayableFaction<?> controllingFaction) {
            super(village);
            this.world = world;
            this.state = b;
            this.faction = controllingFaction;
            this.pos = pos;
        }
        
        @Nonnull
        public World getWorld() {
            return this.world;
        }
        
        @Nonnull
        public IBlockState getState() {
            return this.state;
        }
        
        @Nonnull
        public IPlayableFaction<?> getFaction() {
            return this.faction;
        }
        
        @Nonnull
        public BlockPos getBlockPos() {
            return this.pos;
        }
    }
    
    @Event.HasResult
    public static class InitiateCapture extends VampirismVillageEvent
    {
        @Nonnull
        private final World world;
        @Nullable
        private final IPlayableFaction<?> controllingFaction;
        @Nonnull
        private final IPlayableFaction<?> capturingFaction;
        
        public InitiateCapture(@Nonnull final IVampirismVillage village, @Nonnull final World world, @Nullable final IPlayableFaction<?> controllingFaction, @Nonnull final IPlayableFaction<?> capturingFaction) {
            super(village);
            this.world = world;
            this.controllingFaction = controllingFaction;
            this.capturingFaction = capturingFaction;
        }
        
        @Nonnull
        public World getWorld() {
            return this.world;
        }
        
        @Nullable
        public IPlayableFaction<?> getControllingFaction() {
            return this.controllingFaction;
        }
        
        @Nonnull
        public IPlayableFaction<?> getCapturingFaction() {
            return this.capturingFaction;
        }
        
        @Nonnull
        @Override
        public IVampirismVillage getVillage() {
            return super.getVillage();
        }
    }
    
    public static class UpdateBoundingBox extends VampirismVillageEvent
    {
        @Nonnull
        private final StructureBoundingBox bb;
        
        public UpdateBoundingBox(@Nullable final IVampirismVillage village, @Nonnull final StructureBoundingBox bb) {
            super(village);
            this.bb = bb;
        }
        
        @Nonnull
        public StructureBoundingBox getBoundingBox() {
            return this.bb;
        }
    }
}
