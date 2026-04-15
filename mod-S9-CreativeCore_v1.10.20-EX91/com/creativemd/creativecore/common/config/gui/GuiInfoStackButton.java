// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.config.gui;

import com.creativemd.creativecore.common.gui.container.SubGui;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.creativecore.common.packet.PacketHandler;
import com.creativemd.creativecore.common.packet.gui.GuiLayerPacket;
import com.creativemd.creativecore.common.gui.premade.SubContainerEmpty;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.utils.stack.InfoFuel;
import com.creativemd.creativecore.common.utils.stack.InfoName;
import com.creativemd.creativecore.common.utils.stack.InfoContainOre;
import com.creativemd.creativecore.common.utils.stack.InfoOre;
import com.creativemd.creativecore.common.gui.mc.MaterialUtils;
import com.creativemd.creativecore.common.utils.stack.InfoMaterial;
import com.creativemd.creativecore.common.utils.stack.InfoItemStack;
import net.minecraft.item.Item;
import com.creativemd.creativecore.common.utils.stack.InfoItem;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import com.mojang.realmsclient.gui.ChatFormatting;
import com.creativemd.creativecore.common.utils.stack.InfoBlock;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.client.avatar.Avatar;
import com.creativemd.creativecore.client.avatar.AvatarItemStack;
import com.creativemd.creativecore.common.utils.stack.InfoStack;
import com.creativemd.creativecore.common.gui.controls.gui.GuiAvatarButton;

public class GuiInfoStackButton extends GuiAvatarButton
{
    private InfoStack info;
    
    public GuiInfoStackButton(final String name, final int x, final int y, final int width, final int height, final InfoStack info) {
        super(name, getLabelText(info), x, y, width, height, new AvatarItemStack(info.getItemStack()));
        this.info = info;
    }
    
    public void set(final InfoStack info) {
        this.info = info;
        this.avatar = new AvatarItemStack(info.getItemStack());
        this.caption = getLabelText(info);
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    public static String getLabelText(final InfoStack value) {
        if (value == null) {
            return "";
        }
        if (value instanceof InfoBlock) {
            return "Block: " + ChatFormatting.YELLOW + ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)((InfoBlock)value).block)).toString();
        }
        if (value instanceof InfoItem) {
            return "Item: " + ChatFormatting.YELLOW + ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)((InfoItem)value).item)).toString();
        }
        if (value instanceof InfoItemStack) {
            return "ItemStack";
        }
        if (value instanceof InfoMaterial) {
            return "Material: " + ChatFormatting.YELLOW + MaterialUtils.getNameOrDefault(((InfoMaterial)value).material, "unkown");
        }
        if (value instanceof InfoOre) {
            return "Ore: " + ChatFormatting.YELLOW + ((InfoOre)value).ore;
        }
        if (value instanceof InfoContainOre) {
            return "Ore (Contains): " + ChatFormatting.YELLOW + ((InfoContainOre)value).ore;
        }
        if (value instanceof InfoName) {
            return "Name (Contains): " + ChatFormatting.YELLOW + ((InfoName)value).name;
        }
        if (value instanceof InfoFuel) {
            return "All fuels";
        }
        return "no description given.";
    }
    
    @Override
    public void onClicked(final int x, final int y, final int button) {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74757_a("dialog", true);
        final SubGui gui = new SubGuiFullItemDialog(this, false);
        gui.container = new SubContainerEmpty(this.getPlayer());
        gui.gui = this.getGui().gui;
        this.getGui().gui.addLayer(gui);
        PacketHandler.sendPacketToServer(new GuiLayerPacket(nbt, gui.gui.getLayers().size() - 1, false));
        gui.onOpened();
    }
    
    public InfoStack get() {
        return this.info;
    }
}
