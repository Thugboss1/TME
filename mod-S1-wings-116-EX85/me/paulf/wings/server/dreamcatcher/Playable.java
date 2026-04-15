// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.dreamcatcher;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import me.paulf.wings.util.NBTSerializer;
import java.util.function.Consumer;
import java.util.UUID;

public final class Playable
{
    private State state;
    
    public Playable() {
        this(AbsentState.INSTANCE);
    }
    
    private Playable(final State state) {
        this.state = state;
    }
    
    public void setPlayer(final UUID player) {
        this.state = new PresentState(player);
    }
    
    public void ifPlayerPresent(final Consumer<UUID> consumer) {
        this.state.ifPresent(consumer);
    }
    
    private static final class AbsentState implements State
    {
        private static final State INSTANCE;
        
        @Override
        public void ifPresent(final Consumer<UUID> consumer) {
        }
        
        static {
            INSTANCE = new AbsentState();
        }
    }
    
    private static final class PresentState implements State
    {
        private final UUID player;
        
        private PresentState(final UUID player) {
            this.player = player;
        }
        
        @Override
        public void ifPresent(final Consumer<UUID> consumer) {
            consumer.accept(this.player);
        }
    }
    
    public static final class Serializer implements NBTSerializer<Playable, NBTTagCompound>
    {
        private static final String PLAYER_UUID = "PlayerUUID";
        
        @Override
        public NBTTagCompound serialize(final Playable instance) {
            final NBTTagCompound compound = new NBTTagCompound();
            instance.ifPlayerPresent(playerId -> compound.func_186854_a("PlayerUUID", playerId));
            return compound;
        }
        
        @Override
        public Playable deserialize(final NBTTagCompound compound) {
            final Playable playable = new Playable();
            if (compound.func_186855_b("PlayerUUID")) {
                playable.setPlayer(compound.func_186857_a("PlayerUUID"));
            }
            return playable;
        }
    }
    
    private interface State
    {
        void ifPresent(final Consumer<UUID> p0);
    }
}
