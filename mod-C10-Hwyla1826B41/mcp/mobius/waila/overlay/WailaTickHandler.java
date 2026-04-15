// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay;

import net.minecraft.init.Blocks;
import mcp.mobius.waila.api.event.WailaTooltipEvent;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.Collection;
import net.minecraft.util.text.TextFormatting;
import mcp.mobius.waila.cbcore.Layout;
import mcp.mobius.waila.api.impl.DataAccessorCommon;
import net.minecraft.util.math.RayTraceResult;
import mcp.mobius.waila.api.impl.TipList;
import net.minecraft.client.Minecraft;
import mcp.mobius.waila.client.KeyEvent;
import org.lwjgl.input.Keyboard;
import mcp.mobius.waila.api.impl.ConfigHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import mcp.mobius.waila.api.impl.MetaDataProvider;
import com.mojang.text2speech.Narrator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "waila", value = { Side.CLIENT })
public class WailaTickHandler
{
    private static WailaTickHandler _instance;
    private static Narrator narrator;
    private static String lastNarration;
    public Tooltip tooltip;
    public MetaDataProvider handler;
    
    private WailaTickHandler() {
        this.tooltip = null;
        this.handler = new MetaDataProvider();
    }
    
    @SubscribeEvent
    public static void renderOverlay(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            OverlayRenderer.renderOverlay();
        }
    }
    
    @SubscribeEvent
    public static void tickClient(final TickEvent.ClientTickEvent event) {
        if (!ConfigHandler.instance().showTooltip()) {
            return;
        }
        if (!Keyboard.isCreated()) {
            return;
        }
        if (!Keyboard.isKeyDown(KeyEvent.key_show.func_151463_i()) && !ConfigHandler.instance().getConfig("general", "waila.cfg.showmode", false) && ConfigHandler.instance().getConfig("general", "waila.cfg.show", false)) {
            ConfigHandler.instance().setConfig("general", "waila.cfg.show", false);
        }
        final Minecraft minecraft = Minecraft.func_71410_x();
        final World world = (World)minecraft.field_71441_e;
        final EntityPlayer player = (EntityPlayer)minecraft.field_71439_g;
        if (world != null && player != null) {
            RayTracing.instance().fire();
            final RayTraceResult target = RayTracing.instance().getTarget();
            final List<String> currentTip = (List<String>)new TipList();
            final List<String> currentTipHead = (List<String>)new TipList();
            final List<String> currentTipBody = (List<String>)new TipList();
            final List<String> currentTipTail = (List<String>)new TipList();
            if (target != null && target.field_72313_a == RayTraceResult.Type.BLOCK) {
                final DataAccessorCommon accessor = DataAccessorCommon.instance;
                accessor.set(world, player, target);
                final ItemStack targetStack = RayTracing.instance().getTargetStack();
                if (!targetStack.func_190926_b()) {
                    instance().handler.handleBlockTextData(targetStack, world, player, target, accessor, currentTipHead, Layout.HEADER);
                    instance().handler.handleBlockTextData(targetStack, world, player, target, accessor, currentTipBody, Layout.BODY);
                    instance().handler.handleBlockTextData(targetStack, world, player, target, accessor, currentTipTail, Layout.FOOTER);
                    if (ConfigHandler.instance().getConfig("general", "waila.cfg.shiftblock", false) && currentTipBody.size() > 0 && !accessor.getPlayer().func_70093_af()) {
                        currentTipBody.clear();
                        currentTipBody.add(TextFormatting.ITALIC + "Press shift for more data");
                    }
                    currentTip.addAll(currentTipHead);
                    currentTip.addAll(currentTipBody);
                    currentTip.addAll(currentTipTail);
                    instance().tooltip = new Tooltip(currentTip, targetStack);
                }
            }
            else if (target != null && target.field_72313_a == RayTraceResult.Type.ENTITY) {
                final DataAccessorCommon accessor = DataAccessorCommon.instance;
                accessor.set(world, player, target);
                final Entity targetEnt = RayTracing.instance().getTargetEntity();
                if (targetEnt != null) {
                    instance().handler.handleEntityTextData(targetEnt, world, player, target, accessor, currentTipHead, Layout.HEADER);
                    instance().handler.handleEntityTextData(targetEnt, world, player, target, accessor, currentTipBody, Layout.BODY);
                    instance().handler.handleEntityTextData(targetEnt, world, player, target, accessor, currentTipTail, Layout.FOOTER);
                    if (ConfigHandler.instance().getConfig("general", "waila.cfg.shiftents", false) && currentTipBody.size() > 0 && !accessor.getPlayer().func_70093_af()) {
                        currentTipBody.clear();
                        currentTipBody.add(TextFormatting.ITALIC + "Press shift for more data");
                    }
                    currentTip.addAll(currentTipHead);
                    currentTip.addAll(currentTipBody);
                    currentTip.addAll(currentTipTail);
                    instance().tooltip = new Tooltip(currentTip, false);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onTooltip(final WailaTooltipEvent event) {
        if (!ConfigHandler.instance().showTooltip()) {
            return;
        }
        if (!getNarrator().active()) {
            return;
        }
        if (!ConfigHandler.instance().getConfig("general", "waila.cfg.tts", false)) {
            return;
        }
        if (Minecraft.func_71410_x().field_71462_r != null || Minecraft.func_71410_x().func_147113_T()) {
            return;
        }
        final String narrate = TextFormatting.func_110646_a((String)event.getCurrentTip().get(0));
        if (WailaTickHandler.lastNarration.equalsIgnoreCase(narrate)) {
            return;
        }
        if (event.getAccessor().getBlock() == Blocks.field_150350_a && event.getAccessor().getEntity() == null) {
            return;
        }
        getNarrator().clear();
        getNarrator().say(narrate);
        WailaTickHandler.lastNarration = narrate;
    }
    
    private static Narrator getNarrator() {
        return (WailaTickHandler.narrator == null) ? (WailaTickHandler.narrator = Narrator.getNarrator()) : WailaTickHandler.narrator;
    }
    
    public static WailaTickHandler instance() {
        if (WailaTickHandler._instance == null) {
            WailaTickHandler._instance = new WailaTickHandler();
        }
        return WailaTickHandler._instance;
    }
    
    static {
        WailaTickHandler.lastNarration = "";
    }
}
