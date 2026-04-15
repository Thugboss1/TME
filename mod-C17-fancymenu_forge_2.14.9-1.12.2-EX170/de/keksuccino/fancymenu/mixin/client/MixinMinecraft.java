// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import de.keksuccino.fancymenu.menu.world.LastWorldHandler;
import net.minecraft.world.WorldSettings;
import org.lwjgl.opengl.Display;
import de.keksuccino.fancymenu.mainwindow.MainWindowHandler;
import de.keksuccino.fancymenu.FancyMenu;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import java.util.Iterator;
import de.keksuccino.fancymenu.thread.MainThreadTaskExecutor;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ Minecraft.class })
public class MixinMinecraft
{
    private static boolean customWindowInit;
    
    @Inject(method = { "runTick" }, at = { @At("HEAD") })
    private void onClientTickPre(final CallbackInfo info) {
        for (final Runnable r : MainThreadTaskExecutor.getAndClearQueue(MainThreadTaskExecutor.ExecuteTiming.PRE_CLIENT_TICK)) {
            try {
                r.run();
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    @Inject(method = { "runTick" }, at = { @At("RETURN") })
    private void onClientTickPost(final CallbackInfo info) {
        for (final Runnable r : MainThreadTaskExecutor.getAndClearQueue(MainThreadTaskExecutor.ExecuteTiming.POST_CLIENT_TICK)) {
            try {
                r.run();
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    @Inject(at = { @At("HEAD") }, method = { "setInitialDisplayMode" }, cancellable = true)
    private void onSetInitialDisplayMode(final CallbackInfo info) {
        FancyMenu.updateConfig();
        if (MainWindowHandler.handleForceFullscreen()) {
            info.cancel();
        }
    }
    
    @Inject(at = { @At("HEAD") }, method = { "displayGuiScreen" }, cancellable = true)
    private void onGetWindowTitle(final CallbackInfo info) {
        if (!FancyMenu.isKonkreteLoaded()) {
            return;
        }
        try {
            if (FancyMenu.config != null && !MixinMinecraft.customWindowInit) {
                MainWindowHandler.init();
                MainWindowHandler.updateWindowIcon();
                final String title = MainWindowHandler.getCustomWindowTitle();
                Display.setTitle(title);
                MixinMinecraft.customWindowInit = true;
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    @Inject(at = { @At("HEAD") }, method = { "launchIntegratedServer" })
    private void onLaunchIntegratedServer(final String folderName, final String worldName, final WorldSettings settings, final CallbackInfo info) {
        LastWorldHandler.setLastWorld(folderName, false);
    }
    
    static {
        MixinMinecraft.customWindowInit = false;
    }
}
