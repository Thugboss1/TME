// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client;

import net.minecraft.client.gui.inventory.GuiInventory;
import net.ilexiconn.llibrary.server.event.SurvivalTabClickEvent;
import net.ilexiconn.llibrary.server.config.ConfigHandler;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.ilexiconn.llibrary.client.util.ClientUtils;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.ilexiconn.llibrary.client.gui.update.ModUpdateGUI;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.gui.GuiScreen;
import net.ilexiconn.llibrary.client.gui.survivaltab.PageButtonGUI;
import net.ilexiconn.llibrary.client.gui.survivaltab.SurvivalTabGUI;
import net.ilexiconn.llibrary.client.gui.survivaltab.SurvivalTab;
import net.ilexiconn.llibrary.client.gui.survivaltab.SurvivalTabHandler;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.ilexiconn.llibrary.server.snackbar.Snackbar;
import net.minecraft.client.resources.I18n;
import net.ilexiconn.llibrary.server.snackbar.SnackbarHandler;
import net.ilexiconn.llibrary.server.update.UpdateHandler;
import org.lwjgl.util.ReadableRectangle;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.util.Rectangle;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.ilexiconn.llibrary.client.model.VoxelModel;
import net.minecraft.client.model.ModelBase;
import net.ilexiconn.llibrary.client.gui.SnackbarGUI;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum ClientEventHandler
{
    INSTANCE;
    
    private SnackbarGUI snackbarGUI;
    private boolean checkedForUpdates;
    private ModelBase voxelModel;
    
    private ClientEventHandler() {
        this.voxelModel = new VoxelModel();
    }
    
    public void setOpenSnackbar(final SnackbarGUI snackbarGUI) {
        this.snackbarGUI = snackbarGUI;
    }
    
    @SubscribeEvent
    public void onInitGuiPost(final GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof GuiMainMenu) {
            int offsetX = 0;
            int offsetY = 0;
            int buttonX = event.getGui().field_146294_l / 2 - 124 + offsetX;
            int buttonY = event.getGui().field_146295_m / 4 + 48 + 48 + offsetY;
            while (true) {
                if (buttonX < 0) {
                    if (offsetY <= -48) {
                        buttonX = 0;
                        buttonY = 0;
                        break;
                    }
                    offsetX = 0;
                    offsetY -= 24;
                    buttonX = event.getGui().field_146294_l / 2 - 124 + offsetX;
                    buttonY = event.getGui().field_146295_m / 4 + 48 + 48 + offsetY;
                }
                final Rectangle rectangle = new Rectangle(buttonX, buttonY, 20, 20);
                boolean intersects = false;
                for (int i = 0; i < event.getButtonList().size(); ++i) {
                    final GuiButton button = event.getButtonList().get(i);
                    if (!intersects) {
                        intersects = rectangle.intersects((ReadableRectangle)new Rectangle(button.field_146128_h, button.field_146129_i, button.field_146120_f, button.field_146121_g));
                    }
                }
                if (!intersects) {
                    break;
                }
                buttonX -= 24;
            }
            if (!this.checkedForUpdates && !UpdateHandler.INSTANCE.getOutdatedModList().isEmpty()) {
                event.getButtonList().add(new GuiButton(ClientProxy.UPDATE_BUTTON_ID, buttonX, buttonY, 20, 20, "U"));
                this.checkedForUpdates = true;
                SnackbarHandler.INSTANCE.showSnackbar(Snackbar.create(I18n.func_135052_a("snackbar.llibrary.updates_found", new Object[0])));
            }
        }
        else if (event.getGui() instanceof GuiContainer && (LLibrary.CONFIG.areTabsAlwaysVisible() || SurvivalTabHandler.INSTANCE.getSurvivalTabList().size() > 1)) {
            final GuiContainer container = (GuiContainer)event.getGui();
            boolean flag = false;
            for (final SurvivalTab survivalTab : SurvivalTabHandler.INSTANCE.getSurvivalTabList()) {
                if (survivalTab.getContainer() != null && survivalTab.getContainer().isInstance(event.getGui())) {
                    flag = true;
                    break;
                }
            }
            if (flag) {
                int count = 2;
                for (final SurvivalTab tab : SurvivalTabHandler.INSTANCE.getSurvivalTabList()) {
                    if (tab.getPage() == SurvivalTabHandler.INSTANCE.getCurrentPage()) {
                        event.getButtonList().add(new SurvivalTabGUI(count, tab));
                    }
                    ++count;
                }
                if (count > 7) {
                    final int offsetY2 = (container.field_147000_g - 136) / 2 - 10;
                    if (LLibrary.CONFIG.areTabsLeftSide()) {
                        event.getButtonList().add(new PageButtonGUI(-1, container.field_147003_i - 82, container.field_147009_r + 136 + offsetY2, (GuiScreen)container));
                        event.getButtonList().add(new PageButtonGUI(-2, container.field_147003_i - 22, container.field_147009_r + 136 + offsetY2, (GuiScreen)container));
                    }
                    else {
                        event.getButtonList().add(new PageButtonGUI(-1, container.field_147003_i + container.field_146999_f + 2, container.field_147009_r + 136 + offsetY2, (GuiScreen)container));
                        event.getButtonList().add(new PageButtonGUI(-2, container.field_147003_i + container.field_146999_f + 62, container.field_147009_r + 136 + offsetY2, (GuiScreen)container));
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onButtonPressPre(final GuiScreenEvent.ActionPerformedEvent.Pre event) {
        if (event.getGui() instanceof GuiMainMenu && event.getButton().field_146127_k == ClientProxy.UPDATE_BUTTON_ID) {
            ClientProxy.MINECRAFT.func_147108_a((GuiScreen)new ModUpdateGUI((GuiMainMenu)event.getGui()));
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void onClientUpdate(final TickEvent.ClientTickEvent event) {
        if (this.snackbarGUI == null && !ClientProxy.SNACKBAR_LIST.isEmpty()) {
            this.setOpenSnackbar(ClientProxy.SNACKBAR_LIST.get(0));
            ClientProxy.SNACKBAR_LIST.remove(this.snackbarGUI);
        }
        if (this.snackbarGUI != null) {
            this.snackbarGUI.updateSnackbar();
        }
    }
    
    @SubscribeEvent
    public void onRenderUpdate(final TickEvent.RenderTickEvent event) {
        ClientUtils.updateLast();
    }
    
    @SubscribeEvent
    public void onRenderOverlayPost(final RenderGameOverlayEvent.Post event) {
        if (ClientProxy.MINECRAFT.field_71462_r == null && this.snackbarGUI != null && event.getType() == RenderGameOverlayEvent.ElementType.HOTBAR) {
            this.snackbarGUI.drawSnackbar();
        }
    }
    
    @SubscribeEvent
    public void onDrawScreenPost(final GuiScreenEvent.DrawScreenEvent.Post event) {
        if (this.snackbarGUI != null) {
            this.snackbarGUI.drawSnackbar();
        }
    }
    
    @SubscribeEvent
    public void onRenderPlayer(final RenderPlayerEvent.Post event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (LLibrary.CONFIG.hasPatreonEffects() && ClientProxy.PATRONS != null && (ClientProxy.MINECRAFT.field_71474_y.field_74320_O != 0 || player != ClientProxy.MINECRAFT.field_71439_g)) {
            final UUID id = player.func_146103_bH().getId();
            if (id != null && ClientProxy.PATRONS.contains(id.toString())) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(event.getX(), event.getY(), event.getZ());
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179140_f();
                GlStateManager.func_179109_b(0.0f, 1.37f, 0.0f);
                this.renderVoxel(event, 1.1f, 0.23f);
                GlStateManager.func_179132_a(true);
                GlStateManager.func_179145_e();
                GlStateManager.func_179109_b(0.0f, 0.128f, 0.0f);
                this.renderVoxel(event, 1.0f, 1.0f);
                GlStateManager.func_179121_F();
            }
        }
    }
    
    private void renderVoxel(final RenderPlayerEvent.Post event, final float scale, final float color) {
        final EntityPlayer player = event.getEntityPlayer();
        final int ticksExisted = player.field_70173_aa;
        final float partialTicks = LLibrary.PROXY.getPartialTicks();
        final float bob = MathHelper.func_76126_a((ticksExisted + partialTicks) / 15.0f) * 0.1f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179090_x();
        GlStateManager.func_179114_b(-ClientUtils.interpolateRotation(player.field_70760_ar, player.field_70761_aq, partialTicks), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179131_c(color, color, color, 1.0f);
        GlStateManager.func_179109_b(0.0f, -0.6f + bob, 0.0f);
        GlStateManager.func_179114_b((ticksExisted + partialTicks) % 360.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.75f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((ticksExisted + partialTicks) % 360.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(scale, scale, scale);
        this.voxelModel.func_78088_a((Entity)player, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179098_w();
        GlStateManager.func_179121_F();
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        ConfigHandler.INSTANCE.loadConfigForID(event.getModID());
        ConfigHandler.INSTANCE.saveConfigForID(event.getModID());
    }
    
    @SubscribeEvent
    public void onSurvivalTabClick(final SurvivalTabClickEvent event) {
        if (event.getLabel().equals("container.inventory")) {
            ClientProxy.MINECRAFT.func_147108_a((GuiScreen)new GuiInventory((EntityPlayer)ClientProxy.MINECRAFT.field_71439_g));
        }
    }
}
