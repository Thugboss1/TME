// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import java.util.HashMap;
import java.util.HashSet;
import net.minecraftforge.fml.client.FMLClientHandler;
import java.util.List;
import mekanism.common.network.PacketItemStack;
import java.util.Collections;
import mekanism.client.render.RenderTickHandler;
import mekanism.common.item.ItemConfigurator;
import net.minecraftforge.client.event.MouseEvent;
import mekanism.api.gas.GasStack;
import java.util.UUID;
import java.util.Iterator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.PotionEffect;
import mekanism.common.item.ItemScubaTank;
import mekanism.common.KeySync;
import net.minecraft.util.EnumParticleTypes;
import mekanism.common.network.PacketFreeRunnerData;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketPortableTeleporter;
import mekanism.common.config.MekanismConfig;
import mekanism.common.frequency.Frequency;
import net.minecraft.util.EnumHand;
import mekanism.common.item.ItemFlamethrower;
import mekanism.common.item.ItemFreeRunners;
import net.minecraft.item.ItemStack;
import mekanism.common.CommonPlayerTickHandler;
import mekanism.common.item.ItemJetpack;
import net.minecraft.inventory.EntityEquipmentSlot;
import mekanism.common.Mekanism;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import mekanism.api.IClientTicker;
import java.util.Set;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientTickHandler
{
    public static Minecraft mc;
    public static Random rand;
    public static Set<IClientTicker> tickingSet;
    public static Map<EntityPlayer, TeleportData> portableTeleports;
    public static int wheelStatus;
    public boolean initHoliday;
    public boolean shouldReset;
    
    public ClientTickHandler() {
        this.initHoliday = false;
        this.shouldReset = false;
    }
    
    public static void killDeadNetworks() {
        ClientTickHandler.tickingSet.removeIf(iClientTicker -> !iClientTicker.needsTicks());
    }
    
    public static boolean isJetpackActive(final EntityPlayer player) {
        if (player != ClientTickHandler.mc.field_71439_g) {
            return Mekanism.playerState.isJetpackOn(player);
        }
        if (!player.func_184812_l_() && !player.func_175149_v()) {
            final ItemStack chest = player.func_184582_a(EntityEquipmentSlot.CHEST);
            if (!chest.func_190926_b() && chest.func_77973_b() instanceof ItemJetpack) {
                final ItemJetpack jetpack = (ItemJetpack)chest.func_77973_b();
                if (jetpack.getGas(chest) != null) {
                    final ItemJetpack.JetpackMode mode = jetpack.getMode(chest);
                    if (mode == ItemJetpack.JetpackMode.NORMAL) {
                        return ClientTickHandler.mc.field_71462_r == null && ClientTickHandler.mc.field_71474_y.field_74314_A.func_151470_d();
                    }
                    if (mode == ItemJetpack.JetpackMode.HOVER) {
                        final boolean ascending = ClientTickHandler.mc.field_71474_y.field_74314_A.func_151470_d();
                        final boolean descending = ClientTickHandler.mc.field_71474_y.field_74311_E.func_151470_d();
                        return (ascending && !descending && ClientTickHandler.mc.field_71462_r == null) || !CommonPlayerTickHandler.isOnGround(player);
                    }
                }
            }
        }
        return false;
    }
    
    public static boolean isGasMaskOn(final EntityPlayer player) {
        if (player != ClientTickHandler.mc.field_71439_g) {
            return Mekanism.playerState.isGasmaskOn(player);
        }
        return CommonPlayerTickHandler.isGasMaskOn(player);
    }
    
    public static boolean isFreeRunnerOn(final EntityPlayer player) {
        if (player != ClientTickHandler.mc.field_71439_g) {
            return Mekanism.freeRunnerOn.contains(player.func_110124_au());
        }
        final ItemStack stack = player.func_184582_a(EntityEquipmentSlot.FEET);
        if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemFreeRunners) {
            final ItemFreeRunners freeRunners = (ItemFreeRunners)stack.func_77973_b();
            return freeRunners.getMode(stack) == ItemFreeRunners.FreeRunnerMode.NORMAL;
        }
        return false;
    }
    
    public static boolean isFlamethrowerOn(final EntityPlayer player) {
        if (player != ClientTickHandler.mc.field_71439_g) {
            return Mekanism.playerState.isFlamethrowerOn(player);
        }
        return hasFlamethrower(player) && ClientTickHandler.mc.field_71474_y.field_74313_G.func_151470_d();
    }
    
    public static boolean hasFlamethrower(final EntityPlayer player) {
        final ItemStack currentItem = player.field_71071_by.func_70448_g();
        return !currentItem.func_190926_b() && currentItem.func_77973_b() instanceof ItemFlamethrower && ((ItemFlamethrower)currentItem.func_77973_b()).getGas(currentItem) != null;
    }
    
    public static void portableTeleport(final EntityPlayer player, final EnumHand hand, final Frequency freq) {
        final int delay = MekanismConfig.current().general.portableTeleporterDelay.val();
        if (delay == 0) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketPortableTeleporter.PortableTeleporterMessage(PacketPortableTeleporter.PortableTeleporterPacketType.TELEPORT, hand, freq));
        }
        else {
            ClientTickHandler.portableTeleports.put(player, new TeleportData(hand, freq, ClientTickHandler.mc.field_71441_e.func_72820_D() + delay));
        }
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            this.tickStart();
        }
    }
    
    public void tickStart() {
        ++MekanismClient.ticksPassed;
        if (!Mekanism.proxy.isPaused()) {
            final Iterator<IClientTicker> iter = ClientTickHandler.tickingSet.iterator();
            while (iter.hasNext()) {
                final IClientTicker ticker = iter.next();
                if (ticker.needsTicks()) {
                    ticker.clientTick();
                }
                else {
                    iter.remove();
                }
            }
        }
        if (ClientTickHandler.mc.field_71441_e != null) {
            this.shouldReset = true;
        }
        else if (this.shouldReset) {
            MekanismClient.reset();
            this.shouldReset = false;
        }
        if (ClientTickHandler.mc.field_71441_e != null && ClientTickHandler.mc.field_71439_g != null && !Mekanism.proxy.isPaused()) {
            if (!this.initHoliday || MekanismClient.ticksPassed % 1200L == 0L) {
                HolidayManager.check();
                this.initHoliday = true;
            }
            final UUID playerUUID = ClientTickHandler.mc.field_71439_g.func_110124_au();
            final boolean freeRunnerOn = isFreeRunnerOn((EntityPlayer)ClientTickHandler.mc.field_71439_g);
            if (Mekanism.freeRunnerOn.contains(playerUUID) != freeRunnerOn) {
                if (freeRunnerOn && ClientTickHandler.mc.field_71462_r == null) {
                    Mekanism.freeRunnerOn.add(playerUUID);
                }
                else {
                    Mekanism.freeRunnerOn.remove(playerUUID);
                }
                Mekanism.packetHandler.sendToServer((IMessage)new PacketFreeRunnerData.FreeRunnerDataMessage(PacketFreeRunnerData.FreeRunnerPacket.UPDATE, playerUUID, freeRunnerOn));
            }
            final ItemStack bootStack = ClientTickHandler.mc.field_71439_g.func_184582_a(EntityEquipmentSlot.FEET);
            if (!bootStack.func_190926_b() && bootStack.func_77973_b() instanceof ItemFreeRunners && freeRunnerOn && !ClientTickHandler.mc.field_71439_g.func_70093_af()) {
                ClientTickHandler.mc.field_71439_g.field_70138_W = 1.002f;
            }
            else if (ClientTickHandler.mc.field_71439_g.field_70138_W == 1.002f) {
                ClientTickHandler.mc.field_71439_g.field_70138_W = 0.6f;
            }
            Mekanism.playerState.setJetpackState(playerUUID, isJetpackActive((EntityPlayer)ClientTickHandler.mc.field_71439_g), true);
            Mekanism.playerState.setGasmaskState(playerUUID, isGasMaskOn((EntityPlayer)ClientTickHandler.mc.field_71439_g), true);
            Mekanism.playerState.setFlamethrowerState(playerUUID, hasFlamethrower((EntityPlayer)ClientTickHandler.mc.field_71439_g), isFlamethrowerOn((EntityPlayer)ClientTickHandler.mc.field_71439_g), true);
            final Iterator<Map.Entry<EntityPlayer, TeleportData>> iter2 = ClientTickHandler.portableTeleports.entrySet().iterator();
            while (iter2.hasNext()) {
                final Map.Entry<EntityPlayer, TeleportData> entry = iter2.next();
                final EntityPlayer player = entry.getKey();
                for (int i = 0; i < 100; ++i) {
                    final double x = player.field_70165_t + ClientTickHandler.rand.nextDouble() - 0.5;
                    final double y = player.field_70163_u + ClientTickHandler.rand.nextDouble() * 2.0 - 2.0;
                    final double z = player.field_70161_v + ClientTickHandler.rand.nextDouble() - 0.5;
                    ClientTickHandler.mc.field_71441_e.func_175688_a(EnumParticleTypes.PORTAL, x, y, z, 0.0, 1.0, 0.0, new int[0]);
                }
                if (ClientTickHandler.mc.field_71441_e.func_72820_D() == entry.getValue().teleportTime) {
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketPortableTeleporter.PortableTeleporterMessage(PacketPortableTeleporter.PortableTeleporterPacketType.TELEPORT, entry.getValue().hand, entry.getValue().freq));
                    iter2.remove();
                }
            }
            final ItemStack chestStack = ClientTickHandler.mc.field_71439_g.func_184582_a(EntityEquipmentSlot.CHEST);
            if (!chestStack.func_190926_b() && chestStack.func_77973_b() instanceof ItemJetpack) {
                MekanismClient.updateKey(ClientTickHandler.mc.field_71474_y.field_74314_A, KeySync.ASCEND);
                MekanismClient.updateKey(ClientTickHandler.mc.field_71474_y.field_74311_E, KeySync.DESCEND);
            }
            if (!ClientTickHandler.mc.field_71439_g.func_184812_l_() && !ClientTickHandler.mc.field_71439_g.func_175149_v() && isFlamethrowerOn((EntityPlayer)ClientTickHandler.mc.field_71439_g)) {
                final ItemFlamethrower flamethrower = (ItemFlamethrower)ClientTickHandler.mc.field_71439_g.field_71071_by.func_70448_g().func_77973_b();
                flamethrower.useGas(ClientTickHandler.mc.field_71439_g.field_71071_by.func_70448_g());
            }
            if (isJetpackActive((EntityPlayer)ClientTickHandler.mc.field_71439_g)) {
                final ItemJetpack jetpack = (ItemJetpack)chestStack.func_77973_b();
                final ItemJetpack.JetpackMode mode = jetpack.getMode(chestStack);
                if (mode == ItemJetpack.JetpackMode.NORMAL) {
                    ClientTickHandler.mc.field_71439_g.field_70181_x = Math.min(ClientTickHandler.mc.field_71439_g.field_70181_x + 0.15, 0.5);
                    ClientTickHandler.mc.field_71439_g.field_70143_R = 0.0f;
                }
                else if (mode == ItemJetpack.JetpackMode.HOVER) {
                    final boolean ascending = ClientTickHandler.mc.field_71474_y.field_74314_A.func_151470_d();
                    final boolean descending = ClientTickHandler.mc.field_71474_y.field_74311_E.func_151470_d();
                    if ((!ascending && !descending) || (ascending && descending) || ClientTickHandler.mc.field_71462_r != null) {
                        if (ClientTickHandler.mc.field_71439_g.field_70181_x > 0.0) {
                            ClientTickHandler.mc.field_71439_g.field_70181_x = Math.max(ClientTickHandler.mc.field_71439_g.field_70181_x - 0.15, 0.0);
                        }
                        else if (ClientTickHandler.mc.field_71439_g.field_70181_x < 0.0 && !CommonPlayerTickHandler.isOnGround((EntityPlayer)ClientTickHandler.mc.field_71439_g)) {
                            ClientTickHandler.mc.field_71439_g.field_70181_x = Math.min(ClientTickHandler.mc.field_71439_g.field_70181_x + 0.15, 0.0);
                        }
                    }
                    else if (ascending) {
                        ClientTickHandler.mc.field_71439_g.field_70181_x = Math.min(ClientTickHandler.mc.field_71439_g.field_70181_x + 0.15, 0.2);
                    }
                    else if (!CommonPlayerTickHandler.isOnGround((EntityPlayer)ClientTickHandler.mc.field_71439_g)) {
                        ClientTickHandler.mc.field_71439_g.field_70181_x = Math.max(ClientTickHandler.mc.field_71439_g.field_70181_x - 0.15, -0.2);
                    }
                    ClientTickHandler.mc.field_71439_g.field_70143_R = 0.0f;
                }
                jetpack.useGas(chestStack);
            }
            if (isGasMaskOn((EntityPlayer)ClientTickHandler.mc.field_71439_g)) {
                final ItemScubaTank tank = (ItemScubaTank)chestStack.func_77973_b();
                final int max = 300;
                tank.useGas(chestStack);
                final GasStack received = tank.useGas(chestStack, 300 - ClientTickHandler.mc.field_71439_g.func_70086_ai());
                if (received != null) {
                    ClientTickHandler.mc.field_71439_g.func_70050_g(ClientTickHandler.mc.field_71439_g.func_70086_ai() + received.amount);
                }
                if (ClientTickHandler.mc.field_71439_g.func_70086_ai() == 300) {
                    for (final PotionEffect effect : ClientTickHandler.mc.field_71439_g.func_70651_bq()) {
                        for (int j = 0; j < 9; ++j) {
                            effect.func_76455_a((EntityLivingBase)ClientTickHandler.mc.field_71439_g);
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onMouseEvent(final MouseEvent event) {
        if (MekanismConfig.current().client.allowConfiguratorModeScroll.val() && ClientTickHandler.mc.field_71439_g != null && ClientTickHandler.mc.field_71439_g.func_70093_af()) {
            final ItemStack stack = ClientTickHandler.mc.field_71439_g.func_184614_ca();
            final int delta = event.getDwheel();
            if (stack.func_77973_b() instanceof ItemConfigurator && delta != 0) {
                final ItemConfigurator configurator = (ItemConfigurator)stack.func_77973_b();
                RenderTickHandler.modeSwitchTimer = 100;
                ClientTickHandler.wheelStatus += event.getDwheel();
                final int scaledDelta = ClientTickHandler.wheelStatus / 120;
                ClientTickHandler.wheelStatus %= 120;
                int newVal = configurator.getState(stack).ordinal() + scaledDelta % ItemConfigurator.ConfiguratorMode.values().length;
                if (newVal > 0) {
                    newVal %= ItemConfigurator.ConfiguratorMode.values().length;
                }
                else if (newVal < 0) {
                    newVal += ItemConfigurator.ConfiguratorMode.values().length;
                }
                configurator.setState(stack, ItemConfigurator.ConfiguratorMode.values()[newVal]);
                Mekanism.packetHandler.sendToServer((IMessage)new PacketItemStack.ItemStackMessage(EnumHand.MAIN_HAND, (List<Object>)Collections.singletonList(newVal)));
                event.setCanceled(true);
            }
        }
    }
    
    static {
        ClientTickHandler.mc = FMLClientHandler.instance().getClient();
        ClientTickHandler.rand = new Random();
        ClientTickHandler.tickingSet = new HashSet<IClientTicker>();
        ClientTickHandler.portableTeleports = new HashMap<EntityPlayer, TeleportData>();
        ClientTickHandler.wheelStatus = 0;
    }
    
    private static class TeleportData
    {
        private EnumHand hand;
        private Frequency freq;
        private long teleportTime;
        
        public TeleportData(final EnumHand h, final Frequency f, final long t) {
            this.hand = h;
            this.freq = f;
            this.teleportTime = t;
        }
    }
}
