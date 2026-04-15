// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import mekanism.common.network.PacketFlamethrowerData;
import mekanism.common.network.PacketScubaTankData;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.client.sound.PlayerSound;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketJetpackData;
import mekanism.client.sound.SoundHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.HashSet;
import net.minecraft.world.World;
import java.util.UUID;
import java.util.Set;

public class PlayerState
{
    private Set<UUID> activeJetpacks;
    private Set<UUID> activeGasmasks;
    private Set<UUID> activeFlamethrowers;
    private World world;
    
    public PlayerState() {
        this.activeJetpacks = new HashSet<UUID>();
        this.activeGasmasks = new HashSet<UUID>();
        this.activeFlamethrowers = new HashSet<UUID>();
    }
    
    public void clear() {
        this.activeJetpacks.clear();
        this.activeGasmasks.clear();
        this.activeFlamethrowers.clear();
        if (FMLCommonHandler.instance().getSide().isClient()) {
            SoundHandler.clearPlayerSounds();
        }
    }
    
    public void clearPlayer(final UUID uuid) {
        this.activeJetpacks.remove(uuid);
        this.activeGasmasks.remove(uuid);
        this.activeFlamethrowers.remove(uuid);
        if (FMLCommonHandler.instance().getSide().isClient()) {
            SoundHandler.clearPlayerSounds(uuid);
        }
    }
    
    public void init(final World world) {
        this.world = world;
    }
    
    public void setJetpackState(final UUID uuid, final boolean isActive, final boolean isLocal) {
        final boolean alreadyActive = this.activeJetpacks.contains(uuid);
        final boolean changed = alreadyActive != isActive;
        if (alreadyActive && !isActive) {
            this.activeJetpacks.remove(uuid);
        }
        else if (!alreadyActive && isActive) {
            this.activeJetpacks.add(uuid);
        }
        if (changed && this.world.field_72995_K) {
            if (isLocal) {
                Mekanism.packetHandler.sendToServer((IMessage)PacketJetpackData.JetpackDataMessage.UPDATE(uuid, isActive));
            }
            if (isActive && MekanismConfig.current().client.enablePlayerSounds.val()) {
                SoundHandler.startSound(this.world, uuid, PlayerSound.SoundType.JETPACK);
            }
        }
    }
    
    public boolean isJetpackOn(final EntityPlayer p) {
        return this.activeJetpacks.contains(p.func_110124_au());
    }
    
    public Set<UUID> getActiveJetpacks() {
        return this.activeJetpacks;
    }
    
    public void setActiveJetpacks(final Set<UUID> newActiveJetpacks) {
        for (final UUID activeUser : newActiveJetpacks) {
            this.setJetpackState(activeUser, true, false);
        }
    }
    
    public void setGasmaskState(final UUID uuid, final boolean isActive, final boolean isLocal) {
        final boolean alreadyActive = this.activeGasmasks.contains(uuid);
        final boolean changed = alreadyActive != isActive;
        if (alreadyActive && !isActive) {
            this.activeGasmasks.remove(uuid);
        }
        else if (!alreadyActive && isActive) {
            this.activeGasmasks.add(uuid);
        }
        if (changed && this.world.field_72995_K) {
            if (isLocal) {
                Mekanism.packetHandler.sendToServer((IMessage)PacketScubaTankData.ScubaTankDataMessage.UPDATE(uuid, isActive));
            }
            if (isActive && MekanismConfig.current().client.enablePlayerSounds.val()) {
                SoundHandler.startSound(this.world, uuid, PlayerSound.SoundType.GAS_MASK);
            }
        }
    }
    
    public boolean isGasmaskOn(final EntityPlayer p) {
        return this.activeGasmasks.contains(p.func_110124_au());
    }
    
    public Set<UUID> getActiveGasmasks() {
        return this.activeGasmasks;
    }
    
    public void setActiveGasmasks(final Set<UUID> newActiveGasmasks) {
        for (final UUID activeUser : newActiveGasmasks) {
            this.setGasmaskState(activeUser, true, false);
        }
    }
    
    public void setFlamethrowerState(final UUID uuid, final boolean isActive, final boolean isLocal) {
        this.setFlamethrowerState(uuid, isActive, isActive, isLocal);
    }
    
    public void setFlamethrowerState(final UUID uuid, final boolean hasFlameThrower, final boolean isActive, final boolean isLocal) {
        final boolean alreadyActive = this.activeFlamethrowers.contains(uuid);
        final boolean changed = alreadyActive != isActive;
        if (alreadyActive && !isActive) {
            this.activeFlamethrowers.remove(uuid);
        }
        else if (!alreadyActive && isActive) {
            this.activeFlamethrowers.add(uuid);
        }
        if (this.world.field_72995_K) {
            boolean startSound;
            if (changed) {
                if (isLocal) {
                    Mekanism.packetHandler.sendToServer((IMessage)PacketFlamethrowerData.FlamethrowerDataMessage.UPDATE(uuid, isActive));
                }
                startSound = isActive;
            }
            else {
                startSound = (!isActive && hasFlameThrower);
            }
            if (startSound && MekanismConfig.current().client.enablePlayerSounds.val()) {
                SoundHandler.startSound(this.world, uuid, PlayerSound.SoundType.FLAMETHROWER);
            }
        }
    }
    
    public boolean isFlamethrowerOn(final EntityPlayer p) {
        return this.activeFlamethrowers.contains(p.func_110124_au());
    }
    
    public Set<UUID> getActiveFlamethrowers() {
        return this.activeFlamethrowers;
    }
    
    public void setActiveFlamethrowers(final Set<UUID> newActiveFlamethrowers) {
        for (final UUID activeUser : newActiveFlamethrowers) {
            this.setFlamethrowerState(activeUser, true, false);
        }
    }
}
