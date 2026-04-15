// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import org.lwjgl.input.Keyboard;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.client.gui.player.GuiQuestLog;
import noppes.npcs.constants.EnumPacketServer;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import noppes.npcs.client.controllers.MusicController;
import noppes.npcs.client.renderer.RenderNPCInterface;
import noppes.npcs.CustomNpcs;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.constants.EnumPlayerPacket;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.world.World;

public class ClientTickHandler
{
    private World prevWorld;
    private boolean otherContainer;
    private int buttonPressed;
    private long buttonTime;
    private final int[] ignoreKeys;
    
    public ClientTickHandler() {
        this.otherContainer = false;
        this.buttonPressed = -1;
        this.buttonTime = 0L;
        this.ignoreKeys = new int[] { 157, 29, 54, 42, 184, 56, 220, 219 };
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71439_g != null && mc.field_71439_g.field_71070_bA instanceof ContainerPlayer) {
            if (this.otherContainer) {
                NoppesUtilPlayer.sendData(EnumPlayerPacket.CheckQuestCompletion, new Object[0]);
                this.otherContainer = false;
            }
        }
        else {
            this.otherContainer = true;
        }
        ++CustomNpcs.ticks;
        ++RenderNPCInterface.LastTextureTick;
        if (this.prevWorld != mc.field_71441_e) {
            this.prevWorld = (World)mc.field_71441_e;
            MusicController.Instance.stopMusic();
        }
    }
    
    @SubscribeEvent
    public void onKey(final InputEvent.KeyInputEvent event) {
        if (CustomNpcs.SceneButtonsEnabled) {
            if (ClientProxy.Scene1.func_151468_f()) {
                Client.sendData(EnumPacketServer.SceneStart, 1);
            }
            if (ClientProxy.Scene2.func_151468_f()) {
                Client.sendData(EnumPacketServer.SceneStart, 2);
            }
            if (ClientProxy.Scene3.func_151468_f()) {
                Client.sendData(EnumPacketServer.SceneStart, 3);
            }
            if (ClientProxy.SceneReset.func_151468_f()) {
                Client.sendData(EnumPacketServer.SceneReset, new Object[0]);
            }
        }
        final Minecraft mc = Minecraft.func_71410_x();
        if (ClientProxy.QuestLog.func_151468_f()) {
            if (mc.field_71462_r == null) {
                NoppesUtil.openGUI((EntityPlayer)mc.field_71439_g, new GuiQuestLog((EntityPlayer)mc.field_71439_g));
            }
            else if (mc.field_71462_r instanceof GuiQuestLog) {
                mc.func_71381_h();
            }
        }
        final int key = Keyboard.getEventKey();
        final long time = Keyboard.getEventNanoseconds();
        if (Keyboard.getEventKeyState()) {
            if (!this.isIgnoredKey(key)) {
                this.buttonTime = time;
                this.buttonPressed = key;
            }
        }
        else {
            if (key == this.buttonPressed && time - this.buttonTime < 500000000L && mc.field_71462_r == null) {
                final boolean isCtrlPressed = Keyboard.isKeyDown(157) || Keyboard.isKeyDown(29);
                final boolean isShiftPressed = Keyboard.isKeyDown(54) || Keyboard.isKeyDown(42);
                final boolean isAltPressed = Keyboard.isKeyDown(184) || Keyboard.isKeyDown(56);
                final boolean isMetaPressed = Keyboard.isKeyDown(220) || Keyboard.isKeyDown(219);
                NoppesUtilPlayer.sendData(EnumPlayerPacket.KeyPressed, key, isCtrlPressed, isShiftPressed, isAltPressed, isMetaPressed);
            }
            this.buttonPressed = -1;
            this.buttonTime = 0L;
        }
    }
    
    @SubscribeEvent
    public void invoke(final PlayerInteractEvent.LeftClickEmpty event) {
        if (event.getHand() != EnumHand.MAIN_HAND) {
            return;
        }
        NoppesUtilPlayer.sendData(EnumPlayerPacket.LeftClick, new Object[0]);
    }
    
    private boolean isIgnoredKey(final int key) {
        for (final int i : this.ignoreKeys) {
            if (i == key) {
                return true;
            }
        }
        return false;
    }
}
