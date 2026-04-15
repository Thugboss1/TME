// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import java.io.IOException;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import mekanism.common.network.PacketEditFilter;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketNewFilter;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.content.filter.IModIDFilter;

@SideOnly(Side.CLIENT)
public abstract class GuiModIDFilter<FILTER extends IModIDFilter, TILE extends TileEntityContainerBlock> extends GuiTextFilter<FILTER, TILE>
{
    protected GuiModIDFilter(final EntityPlayer player, final TILE tile) {
        super(player, tile);
    }
    
    protected abstract void updateStackList(final String p0);
    
    @Override
    protected void func_146284_a(final GuiButton guibutton) throws IOException {
        super.func_146284_a(guibutton);
        if (guibutton.field_146127_k == 0) {
            if (!this.text.func_146179_b().isEmpty()) {
                this.setText();
            }
            if (this.filter.getModID() != null && !this.filter.getModID().isEmpty()) {
                if (this.isNew) {
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketNewFilter.NewFilterMessage(Coord4D.get(this.tileEntity), this.filter));
                }
                else {
                    Mekanism.packetHandler.sendToServer((IMessage)new PacketEditFilter.EditFilterMessage(Coord4D.get(this.tileEntity), false, this.origFilter, this.filter));
                }
                this.sendPacketToServer(0);
            }
            else {
                this.status = EnumColor.DARK_RED + LangUtils.localize("gui.modIDFilter.noID");
                this.ticker = 20;
            }
        }
        else if (guibutton.field_146127_k == 1) {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketEditFilter.EditFilterMessage(Coord4D.get(this.tileEntity), true, this.origFilter, null));
            this.sendPacketToServer(0);
        }
    }
    
    @Override
    protected void setText() {
        final String name = this.text.func_146179_b();
        if (name.isEmpty()) {
            this.status = EnumColor.DARK_RED + LangUtils.localize("gui.modIDFilter.noID");
            return;
        }
        if (name.equals(this.filter.getModID())) {
            this.status = EnumColor.DARK_RED + LangUtils.localize("gui.modIDFilter.sameID");
            return;
        }
        this.updateStackList(name);
        this.filter.setModID(name);
        this.text.func_146180_a("");
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b((this.isNew ? LangUtils.localize("gui.new") : LangUtils.localize("gui.edit")) + " " + LangUtils.localize("gui.modIDFilter"), 43, 6, 4210752);
        this.field_146289_q.func_78276_b(LangUtils.localize("gui.status") + ": " + this.status, 35, 20, 52480);
        this.renderScaledText(LangUtils.localize("gui.id") + ": " + this.filter.getModID(), 35, 32, 52480, 107);
        super.func_146979_b(mouseX, mouseY);
    }
}
