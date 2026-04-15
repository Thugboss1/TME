// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.SoulNetworkEvent;
import WayofTime.bloodmagic.iface.IBindable;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.orb.BloodOrb;
import java.util.Iterator;
import WayofTime.bloodmagic.orb.IBloodOrb;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.registry.OrbRegistry;
import WayofTime.bloodmagic.core.data.Binding;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;
import java.util.UUID;
import WayofTime.bloodmagic.core.data.BMWorldSavedData;
import net.minecraftforge.common.DimensionManager;
import WayofTime.bloodmagic.core.data.SoulNetwork;

public class NetworkHelper
{
    public static SoulNetwork getSoulNetwork(final String uuid) {
        final World world = (World)DimensionManager.getWorld(0);
        if (world == null || world.func_175693_T() == null) {
            return new BMWorldSavedData().getNetwork(UUID.fromString(uuid));
        }
        BMWorldSavedData saveData = (BMWorldSavedData)world.func_175693_T().func_75742_a((Class)BMWorldSavedData.class, "BloodMagic-SoulNetworks");
        if (saveData == null) {
            saveData = new BMWorldSavedData();
            world.func_175693_T().func_75745_a("BloodMagic-SoulNetworks", (WorldSavedData)saveData);
        }
        return saveData.getNetwork(UUID.fromString(uuid));
    }
    
    public static SoulNetwork getSoulNetwork(final UUID uuid) {
        return getSoulNetwork(uuid.toString());
    }
    
    public static SoulNetwork getSoulNetwork(final EntityPlayer player) {
        return getSoulNetwork(PlayerHelper.getUUIDFromPlayer(player));
    }
    
    public static SoulNetwork getSoulNetwork(final Binding binding) {
        return getSoulNetwork(binding.getOwnerId());
    }
    
    public static int getCurrentMaxOrb(final SoulNetwork soulNetwork) {
        return soulNetwork.getOrbTier();
    }
    
    public static int getMaximumForTier(final int tier) {
        int ret = 0;
        if (tier > OrbRegistry.getTierMap().size() || tier < 0) {
            return ret;
        }
        for (final ItemStack orbStack : OrbRegistry.getOrbsForTier(tier)) {
            final BloodOrb orb = ((IBloodOrb)orbStack.func_77973_b()).getOrb(orbStack);
            if (orb.getCapacity() > ret) {
                ret = orb.getCapacity();
            }
        }
        return ret;
    }
    
    @Deprecated
    public static boolean syphonAndDamage(final SoulNetwork soulNetwork, final EntityPlayer user, final int toSyphon) {
        return soulNetwork.syphonAndDamage(user, toSyphon);
    }
    
    public static boolean syphonFromContainer(final ItemStack stack, final SoulTicket ticket) {
        if (!(stack.func_77973_b() instanceof IBindable)) {
            return false;
        }
        final Binding binding = ((IBindable)stack.func_77973_b()).getBinding(stack);
        if (binding == null) {
            return false;
        }
        final SoulNetwork network = getSoulNetwork(binding);
        final SoulNetworkEvent.Syphon.Item event = new SoulNetworkEvent.Syphon.Item(network, ticket, stack);
        return !MinecraftForge.EVENT_BUS.post((Event)event) && network.syphon(event.getTicket(), true) >= ticket.getAmount();
    }
    
    public static boolean canSyphonFromContainer(final ItemStack stack, final int toSyphon) {
        if (!(stack.func_77973_b() instanceof IBindable)) {
            return false;
        }
        final Binding binding = ((IBindable)stack.func_77973_b()).getBinding(stack);
        if (binding == null) {
            return false;
        }
        final SoulNetwork network = getSoulNetwork(binding);
        return network.getCurrentEssence() >= toSyphon;
    }
    
    public static void setMaxOrb(final SoulNetwork soulNetwork, final int maxOrb) {
        soulNetwork.setOrbTier(Math.max(maxOrb, soulNetwork.getOrbTier()));
    }
}
