// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.dreamcatcher;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTBase;
import me.paulf.wings.util.NBTSerializer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntityNote;
import net.minecraft.entity.player.EntityPlayer;
import me.paulf.wings.util.CapabilityHolder;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wings")
public final class InSomniableCapability
{
    private static final CapabilityHolder<EntityPlayer, InSomniable, CapabilityHolder.State<EntityPlayer, InSomniable>> INSOMNIABLE;
    private static final CapabilityHolder<TileEntityNote, Playable, CapabilityHolder.State<TileEntityNote, Playable>> PLAYABLE;
    
    private InSomniableCapability() {
    }
    
    @Nullable
    public static InSomniable getInSomniable(final EntityPlayer player) {
        return InSomniableCapability.INSOMNIABLE.state().get(player, null);
    }
    
    @Nullable
    public static Playable getPlayable(final TileEntityNote noteblock) {
        return InSomniableCapability.PLAYABLE.state().get(noteblock, null);
    }
    
    @CapabilityInject(InSomniable.class)
    static void injectInSomniable(final Capability<InSomniable> capability) {
        InSomniableCapability.INSOMNIABLE.inject(capability);
    }
    
    @CapabilityInject(Playable.class)
    static void injectPlayable(final Capability<Playable> capability) {
        InSomniableCapability.PLAYABLE.inject(capability);
    }
    
    @SubscribeEvent
    public static void onAttachEntityCapabilities(final AttachCapabilitiesEvent<Entity> event) {
        final Entity entity = (Entity)event.getObject();
        if (entity instanceof EntityPlayer) {
            event.addCapability(new ResourceLocation("wings", "insomniable"), InSomniableCapability.INSOMNIABLE.state().providerBuilder(new InSomniable()).serializedBy((NBTSerializer<InSomniable, NBTBase>)new InSomniable.Serializer()).build());
        }
    }
    
    @SubscribeEvent
    public static void onPlayerClone(final PlayerEvent.Clone event) {
        final InSomniable oldInstance = getInSomniable(event.getOriginal());
        final InSomniable newInstance;
        if (oldInstance != null && (newInstance = getInSomniable(event.getEntityPlayer())) != null) {
            newInstance.clone(oldInstance);
        }
    }
    
    @SubscribeEvent
    public static void onAttachBlockEntityCapabilities(final AttachCapabilitiesEvent<TileEntity> event) {
        final TileEntity entity = (TileEntity)event.getObject();
        if (entity instanceof TileEntityNote) {
            event.addCapability(new ResourceLocation("wings", "playable"), InSomniableCapability.PLAYABLE.state().providerBuilder(new Playable()).serializedBy((NBTSerializer<Playable, NBTBase>)new Playable.Serializer()).build());
        }
    }
    
    static {
        INSOMNIABLE = CapabilityHolder.create();
        PLAYABLE = CapabilityHolder.create();
    }
}
