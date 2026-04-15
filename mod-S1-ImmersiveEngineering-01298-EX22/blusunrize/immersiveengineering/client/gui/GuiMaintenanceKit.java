// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.util.network.MessageMaintenanceKit;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Slot;
import blusunrize.immersiveengineering.client.gui.elements.GuiSliderIE;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonCheckbox;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerMaintenanceKit;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.nbt.NBTTagCompound;

public class GuiMaintenanceKit extends GuiIEContainerBase
{
    NBTTagCompound lastMessage;
    
    public GuiMaintenanceKit(final InventoryPlayer inventoryPlayer, final World world, final EntityEquipmentSlot slot, final ItemStack item) {
        super(new ContainerMaintenanceKit(inventoryPlayer, world, slot, item));
        this.field_146999_f = 195;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        super.func_73866_w_();
        final Slot s = this.field_147002_h.func_75139_a(0);
        if (s != null && s.func_75216_d() && s.func_75211_c().func_77973_b() instanceof IConfigurableTool) {
            final ItemStack stack = s.func_75211_c();
            final IConfigurableTool tool = (IConfigurableTool)stack.func_77973_b();
            int buttonid = 0;
            final IConfigurableTool.ToolConfig.ToolConfigBoolean[] boolArray = tool.getBooleanOptions(stack);
            if (boolArray != null) {
                for (final IConfigurableTool.ToolConfig.ToolConfigBoolean b : boolArray) {
                    this.field_146292_n.add(new GuiButtonCheckbox(buttonid++, this.field_147003_i + b.x, this.field_147009_r + b.y, tool.fomatConfigName(stack, b), b.value));
                }
            }
            final IConfigurableTool.ToolConfig.ToolConfigFloat[] floatArray = tool.getFloatOptions(stack);
            if (floatArray != null) {
                for (final IConfigurableTool.ToolConfig.ToolConfigFloat f : floatArray) {
                    this.field_146292_n.add(new GuiSliderIE(buttonid++, this.field_147003_i + f.x, this.field_147009_r + f.y, 80, tool.fomatConfigName(stack, f), f.value));
                }
            }
        }
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
        final Slot s = this.field_147002_h.func_75139_a(0);
        if (s != null && s.func_75216_d() && s.func_75211_c().func_77973_b() instanceof IConfigurableTool) {
            final ItemStack stack = s.func_75211_c();
            final IConfigurableTool tool = (IConfigurableTool)stack.func_77973_b();
            final NBTTagCompound message = new NBTTagCompound();
            final IConfigurableTool.ToolConfig.ToolConfigBoolean[] boolArray = tool.getBooleanOptions(stack);
            int iBool = 0;
            final IConfigurableTool.ToolConfig.ToolConfigFloat[] floatArray = tool.getFloatOptions(stack);
            int iFloat = 0;
            for (final GuiButton button : this.field_146292_n) {
                if (button instanceof GuiButtonCheckbox && boolArray != null) {
                    message.func_74757_a("b_" + boolArray[iBool].name, ((GuiButtonCheckbox)button).state);
                    tool.applyConfigOption(stack, boolArray[iBool++].name, ((GuiButtonCheckbox)button).state);
                }
                if (button instanceof GuiSliderIE && floatArray != null) {
                    message.func_74776_a("f_" + floatArray[iFloat].name, (float)((GuiSliderIE)button).sliderValue);
                    tool.applyConfigOption(stack, floatArray[iFloat++].name, (float)((GuiSliderIE)button).sliderValue);
                }
            }
            if (!message.equals((Object)this.lastMessage)) {
                ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageMaintenanceKit(((ContainerMaintenanceKit)this.field_147002_h).getEquipmentSlot(), message));
            }
            this.lastMessage = message;
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/maintenance_kit.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        for (int i = 0; i < ((ContainerMaintenanceKit)this.field_147002_h).internalSlots; ++i) {
            final Slot s = this.field_147002_h.func_75139_a(i);
            ClientUtils.drawSlot(this.field_147003_i + s.field_75223_e, this.field_147009_r + s.field_75221_f, 16, 16, 68);
        }
    }
}
