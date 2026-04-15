// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.api.impl;

import java.util.Collection;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.util.BMLog;
import javax.annotation.Nonnull;
import com.google.common.collect.Sets;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import WayofTime.bloodmagic.api.IBloodMagicBlacklist;

public class BloodMagicBlacklist implements IBloodMagicBlacklist
{
    private final Set<IBlockState> teleposer;
    private final Set<ResourceLocation> teleposerEntities;
    private final Set<IBlockState> transposition;
    private final Set<IBlockState> greenGrove;
    private final Set<ResourceLocation> sacrifice;
    
    public BloodMagicBlacklist() {
        this.teleposer = Sets.newHashSet();
        this.teleposerEntities = Sets.newHashSet();
        this.transposition = Sets.newHashSet();
        this.greenGrove = Sets.newHashSet();
        this.sacrifice = Sets.newHashSet();
    }
    
    @Override
    public void addTeleposer(@Nonnull final IBlockState state) {
        if (!this.teleposer.contains(state)) {
            BMLog.API_VERBOSE.info("Blacklist: Added {} to the Teleposer blacklist.", state);
            this.teleposer.add(state);
        }
    }
    
    public void addTeleposer(@Nonnull final Block block) {
        for (final IBlockState state : block.func_176194_O().func_177619_a()) {
            this.addTeleposer(state);
        }
    }
    
    @Override
    public void addTeleposer(@Nonnull final ResourceLocation entityId) {
        if (!this.teleposerEntities.contains(entityId)) {
            BMLog.API_VERBOSE.info("Blacklist: Added {} to the Teleposer blacklist.", entityId);
            this.teleposerEntities.add(entityId);
        }
    }
    
    @Override
    public void addTransposition(@Nonnull final IBlockState state) {
        if (!this.transposition.contains(state)) {
            BMLog.API_VERBOSE.info("Blacklist: Added {} to the Transposition blacklist.", state);
            this.transposition.add(state);
        }
    }
    
    public void addTransposition(@Nonnull final Block block) {
        for (final IBlockState state : block.func_176194_O().func_177619_a()) {
            this.addTransposition(state);
        }
    }
    
    @Override
    public void addGreenGrove(@Nonnull final IBlockState state) {
        if (!this.greenGrove.contains(state)) {
            BMLog.API_VERBOSE.info("Blacklist: Added {} to the Green Grove blacklist.", state);
            this.greenGrove.add(state);
        }
    }
    
    public void addGreenGrove(@Nonnull final Block block) {
        for (final IBlockState state : block.func_176194_O().func_177619_a()) {
            this.addGreenGrove(state);
        }
    }
    
    @Override
    public void addWellOfSuffering(@Nonnull final ResourceLocation entityId) {
        if (!this.sacrifice.contains(entityId)) {
            BMLog.API_VERBOSE.info("Blacklist: Added {} to the Well of Suffering blacklist.", entityId);
            this.sacrifice.add(entityId);
        }
    }
    
    public Set<IBlockState> getTeleposer() {
        return (Set<IBlockState>)ImmutableSet.copyOf((Collection)this.teleposer);
    }
    
    public Set<ResourceLocation> getTeleposerEntities() {
        return (Set<ResourceLocation>)ImmutableSet.copyOf((Collection)this.teleposerEntities);
    }
    
    public Set<IBlockState> getTransposition() {
        return (Set<IBlockState>)ImmutableSet.copyOf((Collection)this.transposition);
    }
    
    public Set<IBlockState> getGreenGrove() {
        return (Set<IBlockState>)ImmutableSet.copyOf((Collection)this.greenGrove);
    }
    
    public Set<ResourceLocation> getSacrifice() {
        return (Set<ResourceLocation>)ImmutableSet.copyOf((Collection)this.sacrifice);
    }
}
