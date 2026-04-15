// 
// Decompiled by Procyon v0.6.0
// 

package net.blay09.mods.tcinventoryscan.client;

import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.RenderHelper;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.entity.Entity;
import thaumcraft.api.aspects.AspectHelper;
import net.minecraftforge.fml.client.FMLClientHandler;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import thaumcraft.api.aspects.Aspect;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.client.gui.inventory.GuiContainerCreative;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.blay09.mods.tcinventoryscan.net.MessageScanSlot;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.blay09.mods.tcinventoryscan.net.MessageScanSelf;
import net.blay09.mods.tcinventoryscan.net.NetworkHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import thaumcraft.api.research.ScanningManager;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.blay09.mods.tcinventoryscan.TCInventoryScanning;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.lang.reflect.Method;
import net.minecraft.inventory.Slot;
import net.minecraft.util.SoundEvent;
import net.minecraft.item.Item;
import net.blay09.mods.tcinventoryscan.CommonProxy;

public class ClientProxy extends CommonProxy
{
    private static final int SCAN_TICKS = 25;
    private static final int SOUND_TICKS = 3;
    private static final int INVENTORY_PLAYER_X = 26;
    private static final int INVENTORY_PLAYER_Y = 8;
    private static final int INVENTORY_PLAYER_WIDTH = 52;
    private static final int INVENTORY_PLAYER_HEIGHT = 70;
    private Item thaumometer;
    private SoundEvent researchSound;
    private boolean missingMessageSent;
    private Slot mouseSlot;
    private Slot lastScannedSlot;
    private int ticksHovered;
    private Object currentScan;
    private boolean isHoveringPlayer;
    private boolean renderAspectsInGuiHasErrored;
    private Object hudHandlerInstance;
    private Method renderAspectsInGuiMethod;
    private boolean drawTagHasErrored;
    private Method drawTagMethod;
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
        this.thaumometer = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("thaumcraft", "thaumometer"));
        this.researchSound = (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)new ResourceLocation("thaumcraft", "scan"));
    }
    
    private boolean isHoldingThaumometer() {
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71439_g == null) {
            return false;
        }
        final ItemStack mouseItem = mc.field_71439_g.field_71071_by.func_70445_o();
        return !mouseItem.func_190926_b() && mouseItem.func_77973_b() == this.thaumometer;
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final EntityPlayer entityPlayer = (EntityPlayer)mc.field_71439_g;
        if (entityPlayer != null) {
            if (!TCInventoryScanning.isServerSideInstalled) {
                if (!this.missingMessageSent) {
                    entityPlayer.func_146105_b((ITextComponent)new TextComponentTranslation("tcinventoryscan:serverNotInstalled", new Object[0]), false);
                    this.missingMessageSent = true;
                }
                return;
            }
            if (this.isHoldingThaumometer()) {
                if ((this.isHoveringPlayer && this.currentScan != null) || (this.mouseSlot != null && !this.mouseSlot.func_75211_c().func_190926_b() && this.mouseSlot.func_82869_a(entityPlayer) && this.mouseSlot != this.lastScannedSlot && !(this.mouseSlot instanceof SlotCrafting))) {
                    ++this.ticksHovered;
                    if (this.currentScan == null) {
                        this.currentScan = this.mouseSlot.func_75211_c();
                    }
                    if (ScanningManager.isThingStillScannable(entityPlayer, this.currentScan)) {
                        if (this.ticksHovered > 3 && this.ticksHovered % 4 == 0) {
                            entityPlayer.field_70170_p.func_184134_a(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v, this.researchSound, SoundCategory.NEUTRAL, 0.2f, 0.45f + entityPlayer.field_70170_p.field_73012_v.nextFloat() * 0.1f, false);
                        }
                        if (this.ticksHovered >= 25) {
                            if (this.currentScan instanceof EntityPlayer) {
                                NetworkHandler.instance.sendToServer((IMessage)new MessageScanSelf());
                            }
                            else {
                                NetworkHandler.instance.sendToServer((IMessage)new MessageScanSlot(this.mouseSlot.field_75222_d));
                            }
                            this.ticksHovered = 0;
                            this.lastScannedSlot = this.mouseSlot;
                            this.currentScan = null;
                        }
                    }
                    else {
                        this.currentScan = null;
                        this.lastScannedSlot = this.mouseSlot;
                    }
                }
            }
            else {
                this.ticksHovered = 0;
                this.currentScan = null;
                this.lastScannedSlot = null;
            }
        }
    }
    
    @SubscribeEvent
    public void onTooltip(final ItemTooltipEvent event) {
        if (TCInventoryScanning.isServerSideInstalled && event.getItemStack().func_77973_b() == this.thaumometer) {
            event.getToolTip().add(TextFormatting.GOLD + I18n.func_135052_a("tcinventoryscan:thaumometerTooltip", new Object[0]));
            if (GuiScreen.func_146272_n()) {
                final String[] split;
                final String[] lines = split = I18n.func_135052_a("tcinventoryscan:thaumometerTooltipMore", new Object[0]).split("\\\\n");
                for (final String line : split) {
                    event.getToolTip().add(TextFormatting.DARK_AQUA + line);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onTooltipPostText(final RenderTooltipEvent.PostText event) {
        if (this.isHoldingThaumometer() && !GuiScreen.func_146272_n()) {
            final Minecraft mc = Minecraft.func_71410_x();
            if (mc.field_71462_r instanceof GuiContainer && !ScanningManager.isThingStillScannable((EntityPlayer)mc.field_71439_g, (Object)event.getStack())) {
                this.renderAspectsInGui((GuiContainer)mc.field_71462_r, (EntityPlayer)mc.field_71439_g, event.getStack(), 0, event.getX(), event.getY());
            }
        }
    }
    
    @SubscribeEvent
    public void onDrawScreen(final GuiScreenEvent.DrawScreenEvent.Post event) {
        if (TCInventoryScanning.isServerSideInstalled && event.getGui() instanceof GuiContainer && !(event.getGui() instanceof GuiContainerCreative)) {
            final Minecraft mc = Minecraft.func_71410_x();
            final EntityPlayer entityPlayer = (EntityPlayer)mc.field_71439_g;
            final boolean oldHoveringPlayer = this.isHoveringPlayer;
            if (!(this.isHoveringPlayer = this.isHoveringPlayer((GuiContainer)event.getGui(), event.getMouseX(), event.getMouseY()))) {
                final Slot oldMouseSlot = this.mouseSlot;
                this.mouseSlot = ((GuiContainer)event.getGui()).getSlotUnderMouse();
                if (oldMouseSlot != this.mouseSlot) {
                    this.ticksHovered = 0;
                    this.currentScan = null;
                }
            }
            if (oldHoveringPlayer != this.isHoveringPlayer) {
                this.ticksHovered = 0;
                if (this.isHoveringPlayer) {
                    this.currentScan = entityPlayer;
                    if (!ScanningManager.isThingStillScannable(entityPlayer, this.currentScan)) {
                        this.currentScan = null;
                    }
                }
            }
            final ItemStack mouseItem = entityPlayer.field_71071_by.func_70445_o();
            if (!mouseItem.func_190926_b() && mouseItem.func_77973_b() == this.thaumometer) {
                if (this.mouseSlot != null && !this.mouseSlot.func_75211_c().func_190926_b()) {
                    if (this.currentScan != null) {
                        this.renderScanningProgress(event.getGui(), event.getMouseX(), event.getMouseY(), this.ticksHovered / 25.0f);
                    }
                    event.getGui().func_146285_a(this.mouseSlot.func_75211_c(), event.getMouseX(), event.getMouseY());
                }
                else if (this.isHoveringPlayer) {
                    if (this.currentScan != null) {
                        this.renderScanningProgress(event.getGui(), event.getMouseX(), event.getMouseY(), this.ticksHovered / 25.0f);
                    }
                    if (!ScanningManager.isThingStillScannable(entityPlayer, (Object)entityPlayer)) {
                        this.renderPlayerAspects(event.getGui(), event.getMouseX(), event.getMouseY());
                    }
                }
            }
        }
    }
    
    private void renderAspectsInGui(final GuiContainer guiContainer, final EntityPlayer player, final ItemStack itemStack, final int d, final int x, final int y) {
        if (this.renderAspectsInGuiHasErrored) {
            return;
        }
        if (this.hudHandlerInstance == null) {
            try {
                final Class renderEventHandler = Class.forName("thaumcraft.client.lib.events.RenderEventHandler");
                final Object instance = renderEventHandler.getField("INSTANCE").get(null);
                this.hudHandlerInstance = renderEventHandler.getField("hudHandler").get(instance);
                final Class hudHandler = Class.forName("thaumcraft.client.lib.events.HudHandler");
                this.renderAspectsInGuiMethod = hudHandler.getMethod("renderAspectsInGui", GuiContainer.class, EntityPlayer.class, ItemStack.class, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            }
            catch (final ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException e) {
                this.renderAspectsInGuiHasErrored = true;
                e.printStackTrace();
                return;
            }
        }
        try {
            this.renderAspectsInGuiMethod.invoke(this.hudHandlerInstance, guiContainer, player, itemStack, d, x, y);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            this.renderAspectsInGuiHasErrored = true;
            e.printStackTrace();
        }
    }
    
    private void drawTag(final int x, final int y, final Aspect aspect, final float amount, final int bonus, final double zLevel) {
        if (this.drawTagHasErrored) {
            return;
        }
        if (this.drawTagMethod == null) {
            try {
                final Class utilsFX = Class.forName("thaumcraft.client.lib.UtilsFX");
                this.drawTagMethod = utilsFX.getMethod("drawTag", Integer.TYPE, Integer.TYPE, Aspect.class, Float.TYPE, Integer.TYPE, Double.TYPE);
            }
            catch (final ClassNotFoundException | NoSuchMethodException e) {
                this.drawTagHasErrored = true;
                e.printStackTrace();
                return;
            }
        }
        try {
            this.drawTagMethod.invoke(null, x, y, aspect, amount, bonus, zLevel);
        }
        catch (final IllegalAccessException | InvocationTargetException e) {
            this.drawTagHasErrored = true;
            e.printStackTrace();
        }
    }
    
    private void renderPlayerAspects(final GuiScreen gui, final int mouseX, final int mouseY) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPushAttrib(1048575);
        GlStateManager.func_179140_f();
        int x = mouseX + 17;
        final int y = mouseY + 7 - 33;
        final EntityPlayer entityPlayer = (EntityPlayer)FMLClientHandler.instance().getClientPlayerEntity();
        final AspectList aspectList = AspectHelper.getEntityAspects((Entity)entityPlayer);
        if (aspectList != null && aspectList.size() > 0) {
            GlStateManager.func_179097_i();
            final Aspect[] aspectsSortedByAmount;
            final Aspect[] sortedAspects = aspectsSortedByAmount = aspectList.getAspectsSortedByAmount();
            for (final Aspect aspect : aspectsSortedByAmount) {
                if (aspect != null) {
                    this.drawTag(x, y, aspect, (float)aspectList.getAmount(aspect), 0, gui.field_73735_i);
                    x += 18;
                }
            }
            GlStateManager.func_179145_e();
            GlStateManager.func_179126_j();
        }
        GL11.glPopAttrib();
        GlStateManager.func_179121_F();
    }
    
    private void renderScanningProgress(final GuiScreen gui, final int mouseX, final int mouseY, final float progress) {
        final StringBuilder sb = new StringBuilder("§6");
        sb.append(I18n.func_135052_a("tcinventoryscan:scanning", new Object[0]));
        if (progress >= 0.75f) {
            sb.append("...");
        }
        else if (progress >= 0.5f) {
            sb.append("..");
        }
        else if (progress >= 0.25f) {
            sb.append(".");
        }
        GL11.glDisable(32826);
        RenderHelper.func_74518_a();
        GL11.glDisable(2896);
        GL11.glDisable(2929);
        final float oldZLevel = gui.field_73735_i;
        gui.field_73735_i = 300.0f;
        Minecraft.func_71410_x().field_71466_p.func_175063_a(sb.toString(), (float)mouseX, (float)(mouseY - 30), -1);
        gui.field_73735_i = oldZLevel;
        GL11.glEnable(2896);
        GL11.glEnable(2929);
        RenderHelper.func_74519_b();
        GL11.glEnable(32826);
    }
    
    private boolean isHoveringPlayer(final GuiContainer gui, final int mouseX, final int mouseY) {
        return gui instanceof GuiInventory && mouseX >= gui.field_147003_i + 26 && mouseX < gui.field_147003_i + 26 + 52 && mouseY >= gui.field_147009_r + 8 && mouseY < gui.field_147009_r + 8 + 70;
    }
}
