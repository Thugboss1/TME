// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.specials.Zeitheron;

import java.io.IOException;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import net.minecraft.client.gui.GuiButton;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiTextField;
import java.util.function.DoubleSupplier;
import com.zeitheron.hammercore.client.gui.GuiCentered;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyConflictContext;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.client.gui.impl.GuiCustomizeSkinHC;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.color.PlayerInterpolator;
import com.zeitheron.hammercore.utils.color.Rainbow;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import com.zeitheron.hammercore.client.HCClientOptions;
import com.zeitheron.hammercore.utils.OffthreadRunnable;
import net.minecraft.client.settings.KeyBinding;
import com.zeitheron.hammercore.client.UserModule;
import com.zeitheron.hammercore.client.PerUserModule;

@UserModule(username = "Zeitheron")
public class ZeitheronModule extends PerUserModule
{
    public static final KeyBinding openEyeColor;
    public OffthreadRunnable worker;
    
    public ZeitheronModule() {
        this.worker = null;
    }
    
    @Override
    public CTButton[] getSkinButtons() {
        final CTButton rage = CTButton.create(() -> "Rage: " + I18n.func_135052_a("options.o" + ((!HCClientOptions.getOptions().getCustomData().func_74764_b("Rage") || HCClientOptions.getOptions().getCustomData().func_74767_n("Rage")) ? "n" : "ff"), new Object[0]), () -> {
            final HCClientOptions c = HCClientOptions.getOptions();
            c.getCustomData().func_74757_a("Rage", !c.getCustomData().func_74767_n("Rage"));
            c.saveAndSendToServer();
            return;
        });
        final CTButton flight = CTButton.create(() -> "Flight: " + I18n.func_135052_a("options.o" + ((!HCClientOptions.getOptions().getCustomData().func_74764_b("Flight") || HCClientOptions.getOptions().getCustomData().func_74767_n("Flight")) ? "n" : "ff"), new Object[0]), () -> {
            final HCClientOptions c2 = HCClientOptions.getOptions();
            c2.getCustomData().func_74757_a("Flight", !c2.getCustomData().func_74767_n("Flight"));
            c2.saveAndSendToServer();
            return;
        });
        final CTButton glowyUsername = CTButton.create(() -> "Fancy Username: " + I18n.func_135052_a("options.o" + ((!HCClientOptions.getOptions().getCustomData().func_74764_b("SUsername") || HCClientOptions.getOptions().getCustomData().func_74767_n("SUsername")) ? "n" : "ff"), new Object[0]), () -> {
            final HCClientOptions c3 = HCClientOptions.getOptions();
            c3.getCustomData().func_74757_a("SUsername", !c3.getCustomData().func_74767_n("SUsername"));
            c3.saveAndSendToServer();
            return;
        });
        final CTButton smartEyes = CTButton.create(() -> "'Smart' Eyes: " + I18n.func_135052_a("options.o" + (HCClientOptions.getOptions().getCustomData().func_74767_n("SmartEyes") ? "n" : "ff"), new Object[0]), () -> {
            final HCClientOptions c4 = HCClientOptions.getOptions();
            c4.getCustomData().func_74757_a("SmartEyes", c4.getCustomData().func_74764_b("SmartEyes") && !c4.getCustomData().func_74767_n("SmartEyes"));
            c4.saveAndSendToServer();
            return;
        });
        final CTButton renderEyes = CTButton.create(() -> "Render Eyes: " + HCClientOptions.getOptions().getCustomData().func_74762_e("RenderEyes"), () -> {
            final HCClientOptions c5 = HCClientOptions.getOptions();
            c5.getCustomData().func_74768_a("RenderEyes", (c5.getCustomData().func_74762_e("RenderEyes") + 1) % 3);
            c5.saveAndSendToServer();
            return;
        });
        return new CTButton[] { rage, flight, glowyUsername, smartEyes, renderEyes };
    }
    
    public void updateEyesSmart(final int targetColor) {
        if (this.worker != null && this.worker.isDone()) {
            this.worker = null;
        }
        if (this.worker != null) {
            return;
        }
        final HCClientOptions options = HCClientOptions.getOptions();
        if (!options.getCustomData().func_74767_n("SmartEyes")) {
            return;
        }
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        NBTTagCompound interp = null;
        if (options.customData != null && options.customData.func_150297_b("EyeColor", 10)) {
            interp = options.customData.func_74775_l("EyeColor");
        }
        final int rendered = (interp != null && interp.func_150297_b("RainbowCycle", 3)) ? Rainbow.doIt(0L, interp.func_74762_e("RainbowCycle") * 50) : PlayerInterpolator.getRendered((EntityPlayer)player, interp);
        if (rendered == targetColor) {
            return;
        }
        final int start = player.field_70173_aa;
        (this.worker = new OffthreadRunnable() {
            @Override
            public void run() {
                final NBTTagCompound nbt = HCClientOptions.getOptions().getCustomData();
                final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
                nbt.func_74782_a("EyeColor", (NBTBase)PlayerInterpolator.targetTo(nbt.func_74775_l("EyeColor"), (EntityPlayer)player, targetColor, 60));
                HCClientOptions.getOptions().saveAndSendToServer();
            }
            
            @Override
            public boolean isDone() {
                final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
                return player.field_70173_aa - start >= 60;
            }
        }).run();
    }
    
    @Override
    public void preInit() {
        GuiCustomizeSkinHC.customization = (() -> new Customization());
        HammerCore.instance.MCFBusObjects.add(this);
    }
    
    @Override
    public void init() {
        ClientRegistry.registerKeyBinding(ZeitheronModule.openEyeColor);
        ZeitheronModule.openEyeColor.setKeyConflictContext((IKeyConflictContext)KeyConflictContext.IN_GAME);
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent cte) {
        if (cte.phase != TickEvent.Phase.END) {
            return;
        }
        if (ZeitheronModule.openEyeColor.func_151470_d()) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new Customization());
        }
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        if (player != null && player.field_70173_aa % 20 == 0) {
            if (player.func_71024_bL().func_75116_a() <= 18) {
                this.updateEyesSmart(16734720);
            }
            else if (player.field_70173_aa - Math.max(PacketZeitheronAttack.lastAttackTime, PacketZeitheronHurt.lastHurtTime) < 400) {
                this.updateEyesSmart(16719360);
            }
            else if (player.func_110143_aJ() < 10.0f) {
                this.updateEyesSmart(16766976);
            }
            else {
                this.updateEyesSmart(65340);
            }
        }
    }
    
    static {
        openEyeColor = new KeyBinding("Eye changing GUI", 40, "key.categories.gameplay");
    }
    
    private static class Customization extends GuiCentered
    {
        public int currentColor;
        public int targetColor;
        public int timeInt;
        public DoubleSupplier progress;
        public GuiTextField time;
        public GuiTextField targetColorTF;
        List<String> tooltip;
        
        public Customization() {
            this.tooltip = new ArrayList<String>();
            this.refresh();
        }
        
        public void refresh() {
            final NBTTagCompound nbt = HCClientOptions.getOptions().getCustomData();
            final NBTTagCompound eyecol = nbt.func_74775_l("EyeColor");
            this.timeInt = eyecol.func_74762_e("Time");
            this.progress = (() -> {
                final long ctime = Minecraft.func_71410_x().field_71439_g.field_70170_p.func_82737_E();
                final long stime = eyecol.func_74763_f("TimeStart");
                final int time = eyecol.func_74762_e("Time");
                final long ttime = stime + time;
                return (time == 0) ? 1.0 : ((ctime > ttime) ? 0.0 : ((ctime < stime) ? 1.0 : ((ttime - ctime) / (double)time)));
            });
            this.targetColor = eyecol.func_74762_e("New");
            this.currentColor = eyecol.func_74762_e("Old");
        }
        
        @Override
        public void func_73866_w_() {
            this.xSize = 180.0;
            this.ySize = 200.0;
            super.func_73866_w_();
            this.time = new GuiTextField(0, this.field_146289_q, (int)this.guiLeft, (int)this.guiTop + 90, (int)this.xSize, 20);
            final NBTTagCompound nbt = HCClientOptions.getOptions().getCustomData();
            final NBTTagCompound eyecol = nbt.func_74775_l("EyeColor");
            this.time.func_146180_a(eyecol.func_74762_e("Time") + "");
            this.targetColorTF = new GuiTextField(1, this.field_146289_q, (int)this.guiLeft, (int)this.guiTop + 120, (int)this.xSize, 20);
            this.func_189646_b(new GuiButton(0, (int)this.guiLeft, (int)this.guiTop + 150, (int)this.xSize, 20, "Start interpolation!"));
        }
        
        @Override
        protected void drawGuiContainerBackgroundLayer(final float partialTicks, final int mouseX, final int mouseY) {
            this.func_146276_q_();
            RenderUtil.drawGradientRect(this.guiLeft, this.guiTop, 40.0, 40.0, 0xFF000000 | this.currentColor, 0xFF000000 | this.currentColor);
            RenderUtil.drawGradientRect(this.guiLeft + this.xSize - 40.0, this.guiTop, 40.0, 40.0, 0xFF000000 | this.targetColor, 0xFF000000 | this.targetColor);
            final double progress = 1.0 - this.progress.getAsDouble();
            RenderUtil.drawGradientRect(this.guiLeft + 48.0, this.guiTop, this.xSize - 96.0, 40.0, -12303292, -12303292);
            final int interpRGB = ColorHelper.interpolate(0xFF000000 | this.currentColor, 0xFF000000 | this.targetColor, (float)progress);
            RenderUtil.drawGradientRect(this.guiLeft + 50.0, this.guiTop + 2.0, (this.xSize - 100.0) * progress, 36.0, interpRGB, interpRGB);
            this.time.func_146194_f();
            this.targetColorTF.func_146194_f();
            this.tooltip.clear();
            if (mouseX >= this.time.field_146209_f && mouseX < this.time.field_146209_f + this.time.field_146218_h && mouseY >= this.time.field_146210_g && mouseY < this.time.field_146210_g + this.time.field_146219_i) {
                this.tooltip.add("Time (Int)");
            }
            if (mouseX >= this.targetColorTF.field_146209_f && mouseX < this.targetColorTF.field_146209_f + this.targetColorTF.field_146218_h && mouseY >= this.targetColorTF.field_146210_g && mouseY < this.targetColorTF.field_146210_g + this.targetColorTF.field_146219_i) {
                this.tooltip.add("New Target Color (Hex Int or Color)");
            }
            this.func_146283_a((List)this.tooltip, mouseX, mouseY);
            GlStateManager.func_179140_f();
        }
        
        protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
            if (!this.time.func_146192_a(mouseX, mouseY, mouseButton) && !this.targetColorTF.func_146192_a(mouseX, mouseY, mouseButton)) {
                super.func_73864_a(mouseX, mouseY, mouseButton);
            }
        }
        
        protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
            final String ot = this.time.func_146179_b();
            final boolean timeTyped = this.time.func_146201_a(typedChar, keyCode);
            if (timeTyped && !this.time.func_146179_b().isEmpty()) {
                try {
                    Integer.parseInt(this.time.func_146179_b());
                }
                catch (final Throwable err) {
                    this.time.func_146180_a(ot);
                }
            }
            if (!timeTyped && !this.targetColorTF.func_146201_a(typedChar, keyCode)) {
                super.func_73869_a(typedChar, keyCode);
            }
        }
        
        protected void func_146284_a(final GuiButton button) throws IOException {
            if (button.field_146127_k == 0) {
                final NBTTagCompound nbt = HCClientOptions.getOptions().getCustomData();
                nbt.func_74782_a("EyeColor", (NBTBase)PlayerInterpolator.targetTo(nbt.func_74775_l("EyeColor"), (EntityPlayer)this.field_146297_k.field_71439_g, ColorHelper.getColorByName(this.targetColorTF.func_146179_b()), Integer.parseInt(this.time.func_146179_b())));
                HCClientOptions.getOptions().saveAndSendToServer();
                this.refresh();
            }
        }
    }
}
