// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.ilexiconn.llibrary.client.gui.survivaltab.SurvivalTabHandler;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.util.HashSet;
import java.util.ArrayList;
import net.ilexiconn.llibrary.server.snackbar.Snackbar;
import net.minecraft.entity.player.EntityPlayer;
import net.ilexiconn.llibrary.server.network.AbstractMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.google.common.util.concurrent.ListenableFuture;
import net.ilexiconn.llibrary.client.lang.LanguageHandler;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.ilexiconn.llibrary.client.render.entity.PartRenderer;
import net.ilexiconn.llibrary.server.entity.multipart.PartEntity;
import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.ilexiconn.llibrary.client.model.tabula.TabulaModelHandler;
import net.minecraftforge.common.MinecraftForge;
import net.ilexiconn.llibrary.LLibrary;
import java.util.Collection;
import java.util.Collections;
import com.google.gson.Gson;
import net.ilexiconn.llibrary.server.util.WebUtils;
import net.ilexiconn.llibrary.client.gui.survivaltab.SurvivalTab;
import net.minecraft.util.Timer;
import java.util.Set;
import net.ilexiconn.llibrary.client.gui.SnackbarGUI;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.server.ServerProxy;

@SideOnly(Side.CLIENT)
public class ClientProxy extends ServerProxy
{
    public static final Minecraft MINECRAFT;
    public static final int UPDATE_BUTTON_ID;
    public static final List<SnackbarGUI> SNACKBAR_LIST;
    public static final Set<String> PATRONS;
    public static final Timer TIMER;
    public static final SurvivalTab INVENTORY_TAB;
    
    @Override
    public void onPreInit() {
        super.onPreInit();
        final ListenableFuture<String> patronFuture = WebUtils.readURLAsync("https://gist.githubusercontent.com/Gegy/7a6d39cf7a2c1f794ffb9037e8146adc/raw/llibrary_patrons.json");
        patronFuture.addListener(() -> {
            try {
                final String result = (String)patronFuture.get();
                if (result != null) {
                    Collections.addAll((Collection<? super Object>)ClientProxy.PATRONS, (Object[])new Gson().fromJson(result, (Class)String[].class));
                }
            }
            catch (final Exception e) {
                LLibrary.LOGGER.error("Failed to load Patron list", (Throwable)e);
            }
            return;
        }, Runnable::run);
        MinecraftForge.EVENT_BUS.register((Object)ClientEventHandler.INSTANCE);
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)TabulaModelHandler.INSTANCE);
        TabulaModelHandler.INSTANCE.addDomain("llibrary");
        RenderingRegistry.registerEntityRenderingHandler((Class)PartEntity.class, (IRenderFactory)new PartRenderer.Factory());
        final Thread thread = new Thread(LanguageHandler.INSTANCE::load);
        thread.setName("LLibrary Language Download");
        thread.setDaemon(true);
        thread.start();
    }
    
    @Override
    public void onInit() {
        super.onInit();
    }
    
    @Override
    public void onPostInit() {
        super.onPostInit();
    }
    
    @Override
    public <T extends AbstractMessage<T>> void handleMessage(final T message, final MessageContext messageContext) {
        if (messageContext.side.isServer()) {
            super.handleMessage(message, messageContext);
        }
        else {
            ClientProxy.MINECRAFT.func_152344_a(() -> message.onClientReceived(ClientProxy.MINECRAFT, message, (EntityPlayer)ClientProxy.MINECRAFT.field_71439_g, messageContext));
        }
    }
    
    @Override
    public float getPartialTicks() {
        return ClientProxy.TIMER.field_194147_b;
    }
    
    @Override
    public void showSnackbar(final Snackbar snackbar) {
        ClientProxy.SNACKBAR_LIST.add(new SnackbarGUI(snackbar));
    }
    
    @Override
    public void setTPS(final float tickRate) {
        ClientProxy.TIMER.field_194149_e = 1000.0f / tickRate;
    }
    
    static {
        MINECRAFT = Minecraft.func_71410_x();
        UPDATE_BUTTON_ID = "UPDATE_BUTTON_ID".hashCode();
        SNACKBAR_LIST = new ArrayList<SnackbarGUI>();
        PATRONS = new HashSet<String>();
        TIMER = (Timer)ReflectionHelper.getPrivateValue((Class)Minecraft.class, (Object)ClientProxy.MINECRAFT, new String[] { "timer", "field_71428_T", "aa" });
        INVENTORY_TAB = SurvivalTabHandler.INSTANCE.create("container.inventory", (Class<? extends GuiContainer>)GuiInventory.class);
    }
}
