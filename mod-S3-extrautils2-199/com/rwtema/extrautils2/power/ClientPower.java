// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power;

import com.rwtema.extrautils2.hud.HUDHandler;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.entries.BlockEntry;
import com.rwtema.extrautils2.backend.entries.Entry;
import com.rwtema.extrautils2.backend.entries.EntryHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.GuiIngameForge;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.multiplayer.WorldClient;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Map;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.power.player.PlayerPower;
import com.rwtema.extrautils2.power.player.IPlayerPowerCreator;
import java.util.HashMap;
import net.minecraft.item.Item;
import java.util.HashSet;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.hud.IHudHandler;

@SideOnly(Side.CLIENT)
public class ClientPower implements IHudHandler
{
    private static final HashSet<Item> powerItems;
    public static HashMap<IPlayerPowerCreator, PlayerPower> powerClient;
    static float powerCreated;
    static float powerDrained;
    public static final PowerManager.IPowerReport POWER_REPORT;
    static BlockPos currentPosition;
    static float currentPositionEnergy;
    static float currentPositionEfficiency;
    
    public static void init() {
    }
    
    public static String powerStatusString() {
        return Lang.translatePrefix("Grid Power:") + " " + StringHelper.niceFormat(ClientPower.powerDrained) + " / " + StringHelper.niceFormat(ClientPower.powerCreated);
    }
    
    public static boolean isPowered() {
        return ClientPower.powerDrained <= ClientPower.powerCreated;
    }
    
    public static boolean hasNoPower() {
        return ClientPower.powerDrained == 0.0f && ClientPower.powerCreated == 0.0f;
    }
    
    @Nullable
    public static <T extends Item & IPlayerPowerCreator> PlayerPower getClient(final T item) {
        return ClientPower.powerClient.get(item);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void playerPowerManagerTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        for (final ItemStack stack : PlayerHelper.getAllPlayerItems(player)) {
            if (StackHelper.isNonNull(stack) && stack.func_77973_b() instanceof IPlayerPowerCreator) {
                final IPlayerPowerCreator creator = (IPlayerPowerCreator)stack.func_77973_b();
                PlayerPower playerPower = ClientPower.powerClient.get(creator);
                if (playerPower == null || creator.shouldOverride(playerPower, player, stack, stack == player.field_71071_by.func_70448_g())) {
                    playerPower = creator.createPower(player, stack);
                    ClientPower.powerClient.put(creator, playerPower);
                }
                else if (!playerPower.shouldSustain(stack)) {
                    continue;
                }
                playerPower.cooldown = 2;
            }
        }
        final Iterator<Map.Entry<IPlayerPowerCreator, PlayerPower>> iterator = ClientPower.powerClient.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<IPlayerPowerCreator, PlayerPower> entry = iterator.next();
            final PlayerPower playerPower3;
            final PlayerPower playerPower2 = playerPower3 = entry.getValue();
            --playerPower3.cooldown;
            if (playerPower2.cooldown < 0) {
                iterator.remove();
            }
            else {
                playerPower2.tickClient();
            }
        }
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final RayTraceResult mop = Minecraft.func_71410_x().field_71476_x;
        if (mop == null || mop.field_72313_a != RayTraceResult.Type.BLOCK) {
            ClientPower.currentPosition = null;
            ClientPower.currentPositionEnergy = Float.NaN;
        }
        else {
            if (ClientPower.currentPosition != null && !ClientPower.currentPosition.equals((Object)mop.func_178782_a())) {
                ClientPower.currentPositionEnergy = Float.NaN;
            }
            ClientPower.currentPosition = mop.func_178782_a();
            final WorldClient theWorld = Minecraft.func_71410_x().field_71441_e;
            if (theWorld != null) {
                final TileEntity tileEntity = theWorld.func_175625_s(mop.func_178782_a());
                if (tileEntity instanceof IPower) {
                    NetworkHandler.sendPacketToServer(new PacketPowerInfo(ClientPower.currentPositionEnergy, ClientPower.currentPositionEfficiency, ClientPower.currentPosition));
                }
                else {
                    ClientPower.currentPositionEnergy = Float.NaN;
                    ClientPower.currentPositionEfficiency = 1.0f;
                    ClientPower.currentPosition = null;
                }
            }
        }
    }
    
    @Override
    public void render(final GuiIngameForge hud, final ScaledResolution resolution, final float partialTicks) {
        boolean flag = ClientPower.currentPosition != null;
        final EntityPlayerSP thePlayer = Minecraft.func_71410_x().field_71439_g;
        if (!flag && thePlayer != null && StackHelper.isNonNull(thePlayer.func_184614_ca()) && ClientPower.powerItems.contains(thePlayer.func_184614_ca().func_77973_b())) {
            flag = true;
        }
        if (!flag) {
            return;
        }
        int y = resolution.func_78328_b() * 7 / 10;
        hud.func_73732_a(hud.func_175179_f(), powerStatusString(), resolution.func_78326_a() / 2, y, -1);
        if (!Float.isNaN(ClientPower.currentPositionEnergy)) {
            y += hud.func_175179_f().field_78288_b + 1;
            if (ClientPower.currentPositionEnergy == 0.0f) {
                final String text = Lang.translatePrefix("No Power Used/Generated");
                hud.func_73732_a(hud.func_175179_f(), text, resolution.func_78326_a() / 2, y, -1);
            }
            else {
                String text;
                if (ClientPower.currentPositionEnergy < 0.0f) {
                    text = Lang.translatePrefix("Power Generating:") + " " + StringHelper.niceFormat(-ClientPower.currentPositionEnergy);
                }
                else {
                    text = Lang.translatePrefix("Power Drain:") + " " + StringHelper.niceFormat(ClientPower.currentPositionEnergy);
                }
                hud.func_73732_a(hud.func_175179_f(), text, resolution.func_78326_a() / 2, y, -1);
                if (ClientPower.currentPositionEfficiency != 1.0f) {
                    y += hud.func_175179_f().field_78288_b + 1;
                    text = Lang.translate("Effective Rate:") + " " + StringHelper.niceFormat(Math.abs(-ClientPower.currentPositionEnergy * ClientPower.currentPositionEfficiency)) + " (" + StringHelper.formatPercent(1.0f - ClientPower.currentPositionEfficiency) + " " + Lang.translate("Power Loss") + ")";
                    hud.func_73732_a(hud.func_175179_f(), text, resolution.func_78326_a() / 2, y, -1);
                }
            }
        }
    }
    
    static {
        powerItems = new HashSet<Item>();
        ClientPower.powerClient = new HashMap<IPlayerPowerCreator, PlayerPower>();
        POWER_REPORT = new PowerManager.IPowerReport() {
            @Override
            public boolean isPowered() {
                return ClientPower.isPowered();
            }
            
            @Override
            public float getPowerDrain() {
                return ClientPower.powerDrained;
            }
            
            @Override
            public float getPowerCreated() {
                return ClientPower.powerCreated;
            }
        };
        ClientPower.currentPositionEfficiency = 1.0f;
        for (final Entry entry : EntryHandler.entries) {
            if (entry instanceof BlockEntry && entry.enabled) {
                for (final Class clazz : ((BlockEntry)entry).teClazzes) {
                    if (IPower.class.isAssignableFrom(clazz)) {
                        ClientPower.powerItems.add((Item)((XUBlock)entry.value).itemBlock);
                    }
                }
            }
        }
        final ClientPower handler = new ClientPower();
        MinecraftForge.EVENT_BUS.register((Object)handler);
        HUDHandler.register(handler);
    }
}
