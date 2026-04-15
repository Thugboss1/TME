// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import net.minecraftforge.event.world.WorldEvent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.event.entity.player.PlayerSleepInBedEvent;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.special.EntityDraculaHalloween;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.VampirismMod;
import java.util.Calendar;
import de.teamlapen.vampirism.config.Configs;
import java.util.ArrayList;
import java.util.UUID;
import java.util.List;

public class HalloweenSpecial
{
    private static boolean enabled;
    private static int render_overlay;
    private List<UUID> blacklist;
    private int tickTimer;
    
    public HalloweenSpecial() {
        this.blacklist = new ArrayList<UUID>();
        this.tickTimer = 0;
    }
    
    public static boolean isEnabled() {
        return HalloweenSpecial.enabled;
    }
    
    public static boolean shouldEnable() {
        if (Configs.disable_halloween_special) {
            return false;
        }
        final int day = Calendar.getInstance().get(5);
        final int month = Calendar.getInstance().get(2);
        return day == 31 && month == 9;
    }
    
    public static void enable() {
        HalloweenSpecial.enabled = true;
        VampirismMod.log.i("Halloween", "It's Halloween", new Object[0]);
    }
    
    public static boolean shouldRenderOverlay() {
        return HalloweenSpecial.render_overlay > 0;
    }
    
    public static void triggerOverlay(final EntityPlayer target) {
        HalloweenSpecial.render_overlay = 150;
        VampLib.proxy.getParticleHandler().spawnParticle(target.func_130014_f_(), ModParticles.HALLOWEEN, target.field_70165_t, target.field_70163_u, target.field_70161_v, new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        if (HalloweenSpecial.render_overlay > 0) {
            --HalloweenSpecial.render_overlay;
        }
        else if (Minecraft.func_71410_x().field_71441_e != null) {
            final int time = (int)Minecraft.func_71410_x().field_71441_e.func_72820_D();
            if (time > 13000 && time < 13100) {
                triggerOverlay((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
            }
        }
    }
    
    @SubscribeEvent
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        if (HalloweenSpecial.enabled) {
            ++this.tickTimer;
            if (this.tickTimer % 200 == 99) {
                for (final EntityPlayerMP p : FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_184103_al().func_181057_v()) {
                    final UUID u = p.func_110124_au();
                    if (!this.blacklist.contains(u)) {
                        final EntityDraculaHalloween draculaHalloween = new EntityDraculaHalloween(p.func_130014_f_());
                        draculaHalloween.setOwnerId(u);
                        draculaHalloween.makeHide(200 + p.func_70681_au().nextInt(1000));
                        p.func_130014_f_().func_72838_d((Entity)draculaHalloween);
                        this.blacklist.add(u);
                    }
                }
                this.tickTimer = 0;
            }
        }
    }
    
    @SubscribeEvent
    public void onSleepInBed(final PlayerSleepInBedEvent event) {
        if (HalloweenSpecial.enabled) {
            event.setResult(EntityPlayer.SleepResult.NOT_POSSIBLE_NOW);
            event.getEntityPlayer().func_146105_b((ITextComponent)new TextComponentString("You cannot sleep on Halloween!"), false);
        }
    }
    
    @SubscribeEvent
    public void onWorldUnload(final WorldEvent.Unload event) {
        this.blacklist.clear();
    }
    
    static {
        HalloweenSpecial.enabled = false;
    }
}
