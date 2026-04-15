// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import net.minecraft.util.ResourceLocation;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import org.lwjgl.input.Keyboard;
import mekanism.common.network.PacketLogisticalSorterGui;
import mekanism.common.util.MekanismUtils;
import net.minecraft.item.ItemStack;
import mekanism.client.gui.GuiMekanism;
import java.io.IOException;
import mekanism.common.content.transporter.TransporterFilter;
import mekanism.api.EnumColor;
import mekanism.common.network.PacketEditFilter;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketNewFilter;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import mekanism.client.gui.button.GuiColorButton;
import mekanism.client.gui.button.GuiButtonDisableableImage;
import mekanism.common.util.LangUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.common.content.transporter.TItemStackFilter;

@SideOnly(Side.CLIENT)
public class GuiTItemStackFilter extends GuiItemStackFilter<TItemStackFilter, TileEntityLogisticalSorter>
{
    private GuiTextField minField;
    private GuiTextField maxField;
    private GuiButton sizeButton;
    
    public GuiTItemStackFilter(final EntityPlayer player, final TileEntityLogisticalSorter tile, final int index) {
        super(player, tile);
        this.origFilter = (FILTER)((TileEntityLogisticalSorter)this.tileEntity).filters.get(index);
        this.filter = (FILTER)((TileEntityLogisticalSorter)this.tileEntity).filters.get(index).clone();
    }
    
    public GuiTItemStackFilter(final EntityPlayer player, final TileEntityLogisticalSorter tile) {
        super(player, tile);
        this.isNew = true;
        this.filter = (FILTER)new TItemStackFilter();
    }
    
    @Override
    protected void addButtons() {
        this.field_146292_n.add(this.saveButton = new GuiButton(0, this.field_147003_i + 47, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.save")));
        this.field_146292_n.add(this.deleteButton = new GuiButton(1, this.field_147003_i + 109, this.field_147009_r + 62, 60, 20, LangUtils.localize("gui.delete")));
        this.field_146292_n.add(this.backButton = new GuiButtonDisableableImage(2, this.field_147003_i + 5, this.field_147009_r + 5, 11, 11, 176, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.defaultButton = new GuiButtonDisableableImage(3, this.field_147003_i + 11, this.field_147009_r + 64, 11, 11, 198, 11, -11, this.getGuiLocation()));
        this.field_146292_n.add(this.colorButton = new GuiColorButton(4, this.field_147003_i + 12, this.field_147009_r + 44, 16, 16, () -> ((TItemStackFilter)this.filter).color));
        this.field_146292_n.add(this.sizeButton = new GuiButtonDisableableImage(5, this.field_147003_i + 128, this.field_147009_r + 44, 11, 11, 187, 11, -11, this.getGuiLocation()));
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.minField = new GuiTextField(2, this.field_146289_q, this.field_147003_i + 149, this.field_147009_r + 19, 20, 11)).func_146203_f(2);
        this.minField.func_146180_a("" + ((TItemStackFilter)this.filter).min);
        (this.maxField = new GuiTextField(3, this.field_146289_q, this.field_147003_i + 149, this.field_147009_r + 31, 20, 11)).func_146203_f(2);
        this.maxField.func_146180_a("" + ((TItemStackFilter)this.filter).max);
    }
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == this.saveButton.field_146127_k) {
            if (!((TItemStackFilter)this.filter).getItemStack().func_190926_b() && !this.minField.func_146179_b().isEmpty() && !this.maxField.func_146179_b().isEmpty()) {
                final int min = Integer.parseInt(this.minField.func_146179_b());
                final int max = Integer.parseInt(this.maxField.func_146179_b());
                if (max >= min && max <= 64) {
                    ((TItemStackFilter)this.filter).min = Integer.parseInt(this.minField.func_146179_b());
                    ((TItemStackFilter)this.filter).max = Integer.parseInt(this.maxField.func_146179_b());
                    if (this.isNew) {
                        Mekanism.packetHandler.sendToServer((IMessage)new PacketNewFilter.NewFilterMessage(Coord4D.get(this.tileEntity), this.filter));
                    }
                    else {
                        Mekanism.packetHandler.sendToServer((IMessage)new PacketEditFilter.EditFilterMessage(Coord4D.get(this.tileEntity), false, this.origFilter, this.filter));
                    }
                    this.sendPacketToServer(0);
                }
                else if (min > max) {
                    this.status = EnumColor.DARK_RED + "Max<min";
                    this.ticker = 20;
                }
                else {
                    this.status = EnumColor.DARK_RED + "Max>64";
                    this.ticker = 20;
                }
            }
            else if (((TItemStackFilter)this.filter).getItemStack().func_190926_b()) {
                this.status = EnumColor.DARK_RED + "No item";
                this.ticker = 20;
            }
            else if (this.minField.func_146179_b().isEmpty() || this.maxField.func_146179_b().isEmpty()) {
                this.status = EnumColor.DARK_RED + "Max/min";
                this.ticker = 20;
            }
        }
        else if (guibutton.field_146127_k == this.sizeButton.field_146127_k) {
            ((TItemStackFilter)this.filter).sizeMode = !((TItemStackFilter)this.filter).sizeMode;
        }
        else {
            this.actionPerformedTransporter(guibutton, (TransporterFilter)this.filter);
        }
    }
    
    public void func_73869_a(final char c, final int i) throws IOException {
        if ((!this.minField.func_146206_l() && !this.maxField.func_146206_l()) || i == 1) {
            super.func_73869_a(c, i);
        }
        if (Character.isDigit(c) || GuiMekanism.isTextboxKey(c, i)) {
            this.minField.func_146201_a(c, i);
            this.maxField.func_146201_a(c, i);
        }
    }
    
    @Override
    protected void drawForegroundLayer(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.itemFilter.min") + ":", 128, 20, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.itemFilter.max") + ":", 128, 32, 4210752);
        String sizeModeString = LangUtils.transOnOff(((TItemStackFilter)this.filter).sizeMode);
        if (((TileEntityLogisticalSorter)this.tileEntity).singleItem && ((TItemStackFilter)this.filter).sizeMode) {
            sizeModeString = EnumColor.RED + sizeModeString + "!";
        }
        this.field_146289_q.func_78276_b(sizeModeString, 141, 46, 4210752);
        this.drawTransporterForegroundLayer(mouseX, mouseY, ((TItemStackFilter)this.filter).getItemStack());
        if (!((TItemStackFilter)this.filter).getItemStack().func_190926_b()) {
            this.renderScaledText(((TItemStackFilter)this.filter).getItemStack().func_82833_r(), 35, 41, 52480, 89);
        }
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (this.sizeButton.func_146115_a()) {
            String sizeModeTooltip = LangUtils.localize("gui.sizeMode");
            if (((TileEntityLogisticalSorter)this.tileEntity).singleItem && ((TItemStackFilter)this.filter).sizeMode) {
                sizeModeTooltip = sizeModeTooltip + " - " + LangUtils.localize("mekanism.gui.sizeModeConflict");
            }
            this.displayTooltips(MekanismUtils.splitTooltip(sizeModeTooltip, ItemStack.field_190927_a), xAxis, yAxis);
        }
    }
    
    @Override
    public void func_73876_c() {
        super.func_73876_c();
        this.minField.func_146178_a();
        this.maxField.func_146178_a();
    }
    
    @Override
    protected void drawItemStackBackground(final int xAxis, final int yAxis) {
        this.minField.func_146194_f();
        this.maxField.func_146194_f();
    }
    
    @Override
    protected void sendPacketToServer(final int guiID) {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketLogisticalSorterGui.LogisticalSorterGuiMessage(PacketLogisticalSorterGui.SorterGuiPacket.SERVER, Coord4D.get(this.tileEntity), guiID, 0, 0));
    }
    
    @Override
    protected void func_73864_a(final int mouseX, final int mouseY, final int button) throws IOException {
        super.func_73864_a(mouseX, mouseY, button);
        this.minField.func_146192_a(mouseX, mouseY, button);
        this.maxField.func_146192_a(mouseX, mouseY, button);
        if (button == 0 && this.overTypeInput(mouseX - this.field_147003_i, mouseY - this.field_147009_r)) {
            final ItemStack stack = this.field_146297_k.field_71439_g.field_71071_by.func_70445_o();
            if (!stack.func_190926_b() && !Keyboard.isKeyDown(42)) {
                ((TItemStackFilter)this.filter).setItemStack(stack.func_77946_l());
                ((TItemStackFilter)this.filter).getItemStack().func_190920_e(1);
            }
            else if (stack.func_190926_b() && Keyboard.isKeyDown(42)) {
                ((TItemStackFilter)this.filter).setItemStack(ItemStack.field_190927_a);
            }
            SoundHandler.playSound(SoundEvents.field_187909_gi);
        }
        else {
            this.transporterMouseClicked(button, (TransporterFilter)this.filter);
        }
    }
    
    @Override
    protected ResourceLocation getGuiLocation() {
        return MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiTItemStackFilter.png");
    }
}
