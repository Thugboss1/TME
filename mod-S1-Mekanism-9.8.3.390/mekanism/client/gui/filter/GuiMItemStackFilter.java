// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import org.lwjgl.input.Keyboard;
import java.io.IOException;
import mekanism.common.content.miner.MinerFilter;
import mekanism.api.EnumColor;
import mekanism.common.network.PacketEditFilter;
import mekanism.common.network.PacketNewFilter;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.network.PacketDigitalMinerGui;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import mekanism.common.util.LangUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityDigitalMiner;
import mekanism.common.content.miner.MItemStackFilter;

@SideOnly(Side.CLIENT)
public class GuiMItemStackFilter extends GuiItemStackFilter<MItemStackFilter, TileEntityDigitalMiner>
{
    private GuiButton fuzzyButton;
    
    public GuiMItemStackFilter(final EntityPlayer player, final TileEntityDigitalMiner tile, final int index) {
        super(player, tile);
        this.origFilter = (FILTER)((TileEntityDigitalMiner)this.tileEntity).filters.get(index);
        this.filter = (FILTER)((TileEntityDigitalMiner)this.tileEntity).filters.get(index).clone();
    }
    
    public GuiMItemStackFilter(final EntityPlayer player, final TileEntityDigitalMiner tile) {
        super(player, tile);
        this.isNew = true;
        this.filter = (FILTER)new MItemStackFilter();
    }
    
    @Override
    protected void addButtons() {
        this.field_146292_n.add(this.saveButton = new GuiButton(0, this.field_147003_i + 27, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.save")));
        this.field_146292_n.add(this.deleteButton = new GuiButton(1, this.field_147003_i + 89, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.delete")));
        this.field_146292_n.add(this.backButton = new GuiButtonDisableableImage(2, this.field_147003_i + 5, this.field_147009_r + 5, 11, 11, 176, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.replaceButton = new GuiButtonDisableableImage(3, this.field_147003_i + 148, this.field_147009_r + 45, 14, 14, 199, 14, -14, this.getGuiLocation()));
        this.field_146292_n.add(this.fuzzyButton = new GuiButtonDisableableImage(4, this.field_147003_i + 15, this.field_147009_r + 45, 14, 14, 213, 14, -14, this.getGuiLocation()));
    }
    
    @Override
    protected void sendPacketToServer(final int guiID) {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketDigitalMinerGui.DigitalMinerGuiMessage(PacketDigitalMinerGui.MinerGuiPacket.SERVER, Coord4D.get(this.tileEntity), guiID, 0, 0));
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.saveButton.field_146127_k) {
            if (!((MItemStackFilter)this.filter).getItemStack().func_190926_b()) {
                if (this.isNew) {
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketNewFilter.NewFilterMessage(Coord4D.get(this.tileEntity), this.filter));
                }
                else {
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketEditFilter.EditFilterMessage(Coord4D.get(this.tileEntity), false, this.origFilter, this.filter));
                }
                this.sendPacketToServer(0);
            }
            else {
                this.status = EnumColor.DARK_RED + LangUtils.localize("gui.itemFilter.noItem");
                this.ticker = 20;
            }
        }
        else if (guibutton.field_146127_k == this.fuzzyButton.field_146127_k) {
            ((MItemStackFilter)this.filter).fuzzy = !((MItemStackFilter)this.filter).fuzzy;
        }
        else {
            this.actionPerformedMinerCommon(guibutton, (MinerFilter)this.filter);
        }
    }
    
    @Override
    protected void drawForegroundLayer(final int mouseX, final int mouseY) {
        if (!((MItemStackFilter)this.filter).getItemStack().func_190926_b()) {
            this.renderScaledText(((MItemStackFilter)this.filter).getItemStack().func_82833_r(), 35, 41, 52480, 107);
        }
        this.renderItem(((MItemStackFilter)this.filter).getItemStack(), 12, 19);
        this.renderItem(((MItemStackFilter)this.filter).replaceStack, 149, 19);
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (this.replaceButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.digitalMiner.requireReplace") + ": " + LangUtils.transYesNo(((MItemStackFilter)this.filter).requireStack), xAxis, yAxis);
        }
        else if (this.fuzzyButton.func_146115_a()) {
            this.displayTooltip(LangUtils.localize("gui.digitalMiner.fuzzyMode") + ": " + LangUtils.transYesNo(((MItemStackFilter)this.filter).fuzzy), xAxis, yAxis);
        }
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        if (button == 0) {
            final int xAxis = mouseX - this.field_147003_i;
            final int yAxis = mouseY - this.field_147009_r;
            if (this.overTypeInput(xAxis, yAxis)) {
                final ItemStack stack = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
                if (!stack.func_190926_b() && !Keyboard.isKeyDown(42)) {
                    if (stack.func_77973_b() instanceof ItemBlock && Block.func_149634_a(stack.func_77973_b()) != Blocks.field_150357_h) {
                        ((MItemStackFilter)this.filter).setItemStack(stack.func_77946_l());
                        ((MItemStackFilter)this.filter).getItemStack().func_190920_e(1);
                    }
                }
                else if (stack.func_190926_b() && Keyboard.isKeyDown(42)) {
                    ((MItemStackFilter)this.filter).setItemStack(ItemStack.field_190927_a);
                }
                SoundHandler.playSound(SoundEvents.field_187909_gi);
            }
            else {
                this.minerFilterClickCommon(xAxis, yAxis, (MinerFilter)this.filter);
            }
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiMItemStackFilter.png");
    }
}
