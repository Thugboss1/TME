// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import lain.mods.cos.inventory.InventoryCosArmor;
import lain.mods.cos.network.packet.PacketSetSkinArmor;
import org.lwjgl.input.Mouse;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import baubles.common.container.SlotBauble;
import net.minecraft.inventory.Slot;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import lain.mods.cos.network.packet.PacketOpenCosArmorInventory;
import lain.mods.cos.network.NetworkPacket;
import lain.mods.cos.network.packet.PacketOpenNormalInventory;
import lain.mods.cos.CosmeticArmorReworked;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import lain.mods.cos.ModConfigs;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraftforge.client.event.GuiScreenEvent;

public class GuiEvents
{
    private static final boolean isBaublesLoaded;
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void guiPostAction(final GuiScreenEvent.ActionPerformedEvent.Post event) {
        if (event.getGui() instanceof GuiInventory || event.getGui() instanceof GuiCosArmorInventory) {
            final GuiContainer gui = (GuiContainer)event.getGui();
            for (final GuiButton t : event.getButtonList()) {
                switch (t.field_146127_k) {
                    case 76: {
                        t.field_146128_h = gui.field_147003_i + ModConfigs.CosArmorGuiButton_Left;
                        t.field_146129_i = gui.field_147009_r + ModConfigs.CosArmorGuiButton_Top;
                        continue;
                    }
                    case 77: {
                        t.field_146128_h = gui.field_147003_i + ModConfigs.CosArmorToggleButton_Left;
                        t.field_146129_i = gui.field_147009_r + ModConfigs.CosArmorToggleButton_Top;
                        continue;
                    }
                }
            }
            if (event.getButton().field_146127_k == 76) {
                if (gui instanceof GuiCosArmorInventory) {
                    final GuiInventory newGui = new GuiInventory((EntityPlayer)gui.field_146297_k.field_71439_g);
                    newGui.field_147048_u = ((GuiCosArmorInventory)gui).oldMouseX;
                    newGui.field_147047_v = ((GuiCosArmorInventory)gui).oldMouseY;
                    gui.field_146297_k.func_147108_a((GuiScreen)newGui);
                    CosmeticArmorReworked.network.sendToServer(new PacketOpenNormalInventory());
                }
                else {
                    CosmeticArmorReworked.network.sendToServer(new PacketOpenCosArmorInventory());
                }
            }
            else if (event.getButton().field_146127_k == 77) {
                PlayerRenderHandler.HideCosArmor = !PlayerRenderHandler.HideCosArmor;
                ((GuiCosArmorToggleButton)event.getButton()).state = (PlayerRenderHandler.HideCosArmor ? 1 : 0);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void guiPostInit(final GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof GuiInventory || event.getGui() instanceof GuiCosArmorInventory) {
            final GuiContainer gui = (GuiContainer)event.getGui();
            if (!ModConfigs.CosArmorGuiButton_Hidden) {
                event.getButtonList().add(new GuiCosArmorButton(76, gui.field_147003_i + ModConfigs.CosArmorGuiButton_Left, gui.field_147009_r + ModConfigs.CosArmorGuiButton_Top, 10, 10, (event.getGui() instanceof GuiCosArmorInventory) ? "cos.gui.buttonnormal" : "cos.gui.buttoncos"));
            }
            final GuiCosArmorToggleButton t = new GuiCosArmorToggleButton(77, gui.field_147003_i + ModConfigs.CosArmorToggleButton_Left, gui.field_147009_r + ModConfigs.CosArmorToggleButton_Top, 5, 5, "");
            t.state = (PlayerRenderHandler.HideCosArmor ? 1 : 0);
            if (!ModConfigs.CosArmorToggleButton_Hidden) {
                event.getButtonList().add(t);
            }
        }
        if (GuiEvents.isBaublesLoaded && ModConfigs.CosArmorToggleButton_Baubles) {
            try {
                if (event.getGui() instanceof GuiContainer) {
                    final GuiContainer gui = (GuiContainer)event.getGui();
                    for (final Slot slot : gui.field_147002_h.field_75151_b) {
                        if (slot instanceof SlotBauble) {
                            final int b = (int)ReflectionHelper.getPrivateValue((Class)SlotBauble.class, (Object)slot, new String[] { "baubleSlot" });
                            final GuiCosArmorToggleButton t2 = new GuiCosArmorToggleButton(84 + b, gui.field_147003_i + slot.field_75223_e - 1, gui.field_147009_r + slot.field_75221_f - 1, 5, 5, "");
                            t2.state = (CosmeticArmorReworked.invMan.getCosArmorInventoryClient(gui.field_146297_k.field_71439_g.func_110124_au()).isSkinArmor(4 + b) ? 1 : 0);
                            event.getButtonList().add(t2);
                        }
                    }
                }
            }
            catch (final Throwable t3) {}
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void guiPreMouse(final GuiScreenEvent.MouseInputEvent.Pre event) {
        if (event.getGui() instanceof GuiContainer) {
            final GuiContainer gui = (GuiContainer)event.getGui();
            final int x = Mouse.getEventX() * gui.field_146294_l / gui.field_146297_k.field_71443_c;
            final int y = gui.field_146295_m - Mouse.getEventY() * gui.field_146295_m / gui.field_146297_k.field_71440_d - 1;
            final int b = Mouse.getEventButton();
            if (Mouse.getEventButtonState()) {
                for (int k = 0; k < gui.field_146292_n.size(); ++k) {
                    if (gui.field_146292_n.get(k) instanceof GuiCosArmorToggleButton) {
                        final GuiCosArmorToggleButton t = gui.field_146292_n.get(k);
                        final int id = t.field_146127_k;
                        if (id >= 80 && id < 91 && t.func_146116_c(gui.field_146297_k, x, y)) {
                            if (b == 0) {
                                t.func_146113_a(gui.field_146297_k.func_147118_V());
                                final int i = id - 84;
                                final InventoryCosArmor inv = CosmeticArmorReworked.invMan.getCosArmorInventoryClient(gui.field_146297_k.field_71439_g.func_110124_au());
                                inv.setSkinArmor(4 + i, !inv.isSkinArmor(4 + i));
                                t.state = (inv.isSkinArmor(4 + i) ? 1 : 0);
                                CosmeticArmorReworked.network.sendToServer(new PacketSetSkinArmor((EntityPlayer)gui.field_146297_k.field_71439_g, 4 + i));
                            }
                            event.setCanceled(true);
                        }
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onConfigChangedEvent(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if ("cosmeticarmorreworked".equals(event.getModID())) {
            ModConfigs.loadConfigs(ModConfigs.getLastConfig());
        }
    }
    
    static {
        isBaublesLoaded = Loader.isModLoaded("baubles");
    }
}
