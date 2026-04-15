// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.init.Items;
import com.brandon3055.brandonscore.client.gui.GuiButtonAHeight;
import net.minecraft.client.gui.GuiButton;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.draconicevolution.network.PacketDislocator;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import org.lwjgl.opengl.GL11;
import net.minecraft.item.Item;
import com.brandon3055.brandonscore.handlers.HandHelper;
import com.brandon3055.draconicevolution.DEFeatures;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.GuiTextField;
import com.brandon3055.brandonscore.utils.Teleporter;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiDislocator extends GuiScreen
{
    public final int xSize = 182;
    public final int ySize = 141;
    private ItemStack dislocatorStack;
    protected List<Teleporter.TeleportLocation> locations;
    private int selected;
    private int selectionOffset;
    private int maxOffset;
    private int fuel;
    private boolean editingExisting;
    private boolean editingNew;
    private boolean showFuelLight;
    private int tick;
    private GuiTextField textBeingEdited;
    private EntityPlayer player;
    
    public GuiDislocator(final EntityPlayer player) {
        this.locations = new ArrayList<Teleporter.TeleportLocation>(0);
        this.selected = 0;
        this.selectionOffset = 0;
        this.maxOffset = 0;
        this.fuel = 0;
        this.editingExisting = false;
        this.editingNew = false;
        this.showFuelLight = true;
        this.tick = 0;
        this.player = player;
        this.dislocatorStack = HandHelper.getItem(player, (Item)DEFeatures.dislocatorAdvanced);
        if (this.dislocatorStack != null) {
            this.readDataFromItem(this.dislocatorStack);
        }
    }
    
    public void func_73863_a(final int x, final int y, final float f) {
        this.func_146276_q_();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        ResourceHelperDE.bindTexture("textures/gui/dislocator_advanced.png");
        final int posX = (this.field_146294_l - 182) / 2;
        final int posY = (this.field_146295_m - 141) / 2;
        this.func_73729_b(posX, posY, 0, 0, 182, 141);
        if (this.fuel <= 5) {
            this.func_73729_b(posX + 169, posY + 86, 40, 150, 7, 7);
        }
        if ((this.fuel <= 5 && this.showFuelLight) || (this.fuel > 5 && this.fuel < 10)) {
            this.func_73729_b(posX + 169, posY + 86, 40, 143, 7, 7);
        }
        this.drawArrows(x - posX, y - posY);
        this.drawLocations(x - posX, y - posY);
        this.drawSelectionInfo();
        this.textBeingEdited.func_146194_f();
        String colour = TextFormatting.GREEN + "";
        if (this.fuel < 10) {
            colour = TextFormatting.YELLOW + "";
        }
        if (this.fuel == 0) {
            colour = TextFormatting.DARK_RED + "";
        }
        this.field_146289_q.func_78276_b(colour + I18n.func_135052_a("info.teleporterInfFuel.txt", new Object[0]) + " " + this.fuel, posX + 115, posY + 87, 0);
        super.func_73863_a(x, y, f);
        for (int i = 0; i < Math.min(12, this.locations.size()); ++i) {
            if (GuiHelper.isInRect(17, 6 + i * 11, 80, 10, x - posX, y - posY)) {
                final List l = new ArrayList();
                l.add(I18n.func_135052_a("info.de.rightClickToTeleport.txt", new Object[0]));
                this.drawHoveringText(l, x, y, this.field_146289_q);
            }
        }
    }
    
    private void drawLocations(final int x, final int y) {
        final int posX = (this.field_146294_l - 182) / 2;
        final int posY = (this.field_146295_m - 141) / 2;
        for (int i = 0; i < Math.min(12, this.locations.size()); ++i) {
            if (GuiHelper.isInRect(17, 6 + i * 11, 80, 10, x, y)) {
                this.func_73729_b(posX + 19, posY + 5 + i * 11, 0, 188, 80, 10);
            }
            if (this.getLocationSafely(i + this.selectionOffset).getWriteProtected()) {
                if (GuiHelper.isInRect(102, 7 + i * 11, 6, 6, x, y)) {
                    this.func_73729_b(posX + 102, posY + 7 + i * 11, 26, 149, 6, 6);
                }
                else {
                    this.func_73729_b(posX + 102, posY + 7 + i * 11, 26, 143, 6, 6);
                }
            }
            else if (GuiHelper.isInRect(101, 7 + i * 11, 8, 7, x, y)) {
                this.func_73729_b(posX + 101, posY + 7 + i * 11, 32, 150, 8, 7);
            }
            else {
                this.func_73729_b(posX + 101, posY + 7 + i * 11, 32, 143, 8, 7);
            }
        }
        this.func_73729_b(posX + 19, posY + 5 + this.selected * 11, 0, 188, 80, 10);
        int yl = 0;
        for (int j = this.selectionOffset; j < this.locations.size() && j < this.selectionOffset + 12; ++j) {
            String s = this.getLocationSafely(j).getName();
            if (this.field_146289_q.func_78256_a(s) > 80) {
                int safety = 0;
                while (this.field_146289_q.func_78256_a(s) > 70) {
                    s = s.substring(0, s.length() - 1);
                    if (++safety > 200) {
                        break;
                    }
                }
                s += "...";
            }
            this.field_146289_q.func_78276_b(s, posX + 21, posY + 7 + yl * 11, 0);
            ++yl;
        }
    }
    
    private void drawArrows(final int x, final int y) {
        final int posX = (this.field_146294_l - 182) / 2;
        final int posY = (this.field_146295_m - 141) / 2;
        if (this.selectionOffset > 0) {
            final boolean highLighted = GuiHelper.isInRect(4, 4, 13, 15, x, y);
            if (highLighted) {
                this.func_73729_b(posX + 4, posY + 4, 0, 158, 13, 15);
            }
            else {
                this.func_73729_b(posX + 4, posY + 4, 0, 143, 13, 15);
            }
        }
        else {
            this.func_73729_b(posX + 4, posY + 4, 0, 173, 13, 15);
        }
        if (this.selectionOffset < this.maxOffset) {
            final boolean highLighted = GuiHelper.isInRect(4, 122, 13, 15, x, y);
            if (highLighted) {
                this.func_73729_b(posX + 4, posY + 122, 13, 158, 13, 15);
            }
            else {
                this.func_73729_b(posX + 4, posY + 122, 13, 143, 13, 15);
            }
        }
        else {
            this.func_73729_b(posX + 4, posY + 122, 13, 173, 13, 15);
        }
        final float percent = (this.locations.size() <= 12) ? 1.0f : (12.0f / this.locations.size());
        final int drawSize = (int)(percent * 99.0f);
        final int space = 99 - drawSize;
        final float location = this.selectionOffset / (float)(this.locations.size() - 12);
        final int yOffset = (int)(location * space);
        this.func_73729_b(posX + 5, posY + 21 + yOffset, 182, 0, 11, drawSize);
        this.func_73729_b(posX + 5, posY + 21 + drawSize - 1 + yOffset, 182, 98, 11, 1);
    }
    
    private void drawSelectionInfo() {
        final int posX = (this.field_146294_l - 182) / 2;
        final int posY = (this.field_146295_m - 141) / 2;
        if (this.locations.size() <= 0) {
            return;
        }
        this.field_146289_q.func_78276_b(TextFormatting.GOLD + "X: " + (int)this.getLocationSafely(this.selected + this.selectionOffset).getXCoord(), posX + 114, posY + 7, 0);
        this.field_146289_q.func_78276_b(TextFormatting.GOLD + "Y: " + (int)this.getLocationSafely(this.selected + this.selectionOffset).getYCoord(), posX + 114, posY + 16, 0);
        this.field_146289_q.func_78276_b(TextFormatting.GOLD + "Z: " + (int)this.getLocationSafely(this.selected + this.selectionOffset).getZCoord(), posX + 114, posY + 25, 0);
        this.field_146289_q.func_78276_b(TextFormatting.GOLD + "" + this.getLocationSafely(this.selected + this.selectionOffset).getDimensionName(), posX + 114, posY + 34, 0);
    }
    
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        final int posX = (this.field_146294_l - 182) / 2;
        final int posY = (this.field_146295_m - 141) / 2;
        boolean offsetChanged = false;
        boolean selectionChanged = false;
        if (this.textBeingEdited.func_146176_q()) {
            this.textBeingEdited.func_146192_a(x, y, button);
        }
        if (this.selectionOffset > 0 && GuiHelper.isInRect(3, 5, 13, 15, x - posX, y - posY)) {
            --this.selectionOffset;
            offsetChanged = true;
            if (this.selected < 11) {
                ++this.selected;
                selectionChanged = true;
            }
        }
        if (this.selectionOffset < this.maxOffset && GuiHelper.isInRect(3, 123, 13, 15, x - posX, y - posY)) {
            ++this.selectionOffset;
            offsetChanged = true;
            if (this.selected > 0) {
                --this.selected;
                selectionChanged = true;
            }
        }
        for (int i = 0; i < Math.min(12, this.locations.size()); ++i) {
            if (GuiHelper.isInRect(17, 6 + i * 11, 80, 10, x - posX, y - posY)) {
                if ((!this.getLocationSafely(i + this.selectionOffset).getWriteProtected() || !this.editingExisting) && button == 0) {
                    this.selected = i;
                    selectionChanged = true;
                }
                if ((!this.getLocationSafely(i + this.selectionOffset).getWriteProtected() || !this.editingExisting) && button == 1) {
                    if (this.locations.isEmpty()) {
                        return;
                    }
                    if (!this.player.field_71075_bZ.field_75098_d && this.fuel <= 0) {
                        this.player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterOutOfFuel.txt", new Object[0]));
                    }
                    if (this.player.field_71075_bZ.field_75098_d || this.fuel > 0) {
                        if (!this.player.field_71075_bZ.field_75098_d) {
                            --this.fuel;
                        }
                        DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(8, i + this.selectionOffset, false));
                    }
                }
            }
            if (GuiHelper.isInRect(99, 8 + i * 11, 8, 7, x - posX, y - posY)) {
                this.getLocationSafely(i + this.selectionOffset).setWriteProtected(!this.getLocationSafely(i + this.selectionOffset).getWriteProtected());
                DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(3, i + this.selectionOffset, this.getLocationSafely(i + this.selectionOffset).getWriteProtected()));
            }
        }
        if (selectionChanged) {
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(4, this.selected, false));
        }
        if (offsetChanged) {
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(5, this.selectionOffset, false));
        }
        this.updateButtons();
        super.func_73864_a(x, y, button);
    }
    
    public void func_146274_d() throws IOException {
        final int i = Mouse.getEventDWheel();
        boolean offsetChanged = false;
        boolean selectionChanged = false;
        if (i < 0 && this.selectionOffset < this.maxOffset) {
            ++this.selectionOffset;
            offsetChanged = true;
            if (this.selected > 0) {
                --this.selected;
                selectionChanged = true;
            }
            this.updateButtons();
        }
        if (i > 0 && this.selectionOffset > 0) {
            --this.selectionOffset;
            offsetChanged = true;
            if (this.selected < 11) {
                ++this.selected;
                selectionChanged = true;
            }
            this.updateButtons();
        }
        if (selectionChanged) {
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(4, this.selected, false));
        }
        if (offsetChanged) {
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(5, this.selectionOffset, false));
        }
        super.func_146274_d();
    }
    
    private void updateButtons() {
        if (this.locations.size() > 12) {
            this.maxOffset = this.locations.size() - 12;
        }
        else {
            this.maxOffset = 0;
        }
        if (this.selectionOffset > this.maxOffset) {
            this.selectionOffset = this.maxOffset;
        }
        if (this.selected > this.locations.size() || this.selected < 0) {
            this.selected = Math.max(this.locations.size() - 1, 0);
        }
        if (this.selected + this.selectionOffset + 1 > this.locations.size()) {
            this.selected = 0;
            this.selectionOffset = 0;
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(4, this.selected, false));
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(5, this.selectionOffset, false));
        }
        if (this.locations.size() == 0 || this.getLocationSafely(this.selected + this.selectionOffset).getWriteProtected()) {
            this.field_146292_n.get(0).field_146124_l = false;
            this.field_146292_n.get(1).field_146124_l = false;
            this.field_146292_n.get(2).field_146124_l = false;
        }
        else {
            this.field_146292_n.get(0).field_146124_l = true;
            this.field_146292_n.get(1).field_146124_l = true;
            this.field_146292_n.get(2).field_146124_l = true;
        }
        if (this.editingNew) {
            this.field_146292_n.get(4).field_146124_l = !this.textBeingEdited.func_146179_b().isEmpty();
            this.field_146292_n.get(4).field_146126_j = I18n.func_135052_a("button.de.commit.txt", new Object[0]);
        }
        if (this.editingExisting) {
            this.field_146292_n.get(0).field_146124_l = !this.textBeingEdited.func_146179_b().isEmpty();
            this.field_146292_n.get(0).field_146126_j = I18n.func_135052_a("button.de.commit.txt", new Object[0]);
        }
        if (this.locations.size() >= 100) {
            this.field_146292_n.get(4).field_146124_l = false;
        }
        else if (!this.editingNew) {
            this.field_146292_n.get(4).field_146124_l = true;
        }
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        final int posX = this.guiLeft();
        final int posY = this.guiTop();
        this.field_146292_n.add(new GuiButtonAHeight(0, posX + 112, posY + 45, 66, 12, I18n.func_135052_a("button.de.rename.txt", new Object[0])));
        this.field_146292_n.add(new GuiButtonAHeight(1, posX + 112, posY + 58, 66, 12, I18n.func_135052_a("button.de.setHere.txt", new Object[0])));
        this.field_146292_n.add(new GuiButtonAHeight(2, posX + 112, posY + 71, 66, 12, I18n.func_135052_a("button.de.remove.txt", new Object[0])));
        this.field_146292_n.add(new GuiButtonAHeight(3, posX + 112, posY + 99, 33, 12, I18n.func_135052_a("button.de.UP.txt", new Object[0])));
        this.field_146292_n.add(new GuiButtonAHeight(4, posX + 112, posY + 112, 66, 12, I18n.func_135052_a("button.de.addNew.txt", new Object[0])));
        this.field_146292_n.add(new GuiButtonAHeight(5, posX + 112, posY + 125, 66, 12, I18n.func_135052_a("button.de.addFuel.txt", new Object[0])));
        this.field_146292_n.add(new GuiButtonAHeight(6, posX + 182 - 63, posY - 15, 60, 15, I18n.func_135052_a("button.de.cancel.txt", new Object[0])));
        this.field_146292_n.add(new GuiButtonAHeight(7, posX + 112 + 34, posY + 99, 33, 12, I18n.func_135052_a("button.de.DOWN.txt", new Object[0])));
        this.field_146292_n.get(6).field_146125_m = false;
        (this.textBeingEdited = new GuiTextField(0, this.field_146289_q, posX + 3, posY - 14, 115, 12)).func_146193_g(-1);
        this.textBeingEdited.func_146204_h(-1);
        this.textBeingEdited.func_146185_a(true);
        this.textBeingEdited.func_146203_f(40);
        this.textBeingEdited.func_146189_e(false);
        this.updateButtons();
    }
    
    public int guiLeft() {
        return (this.field_146294_l - 182) / 2;
    }
    
    public int guiTop() {
        return (this.field_146295_m - 141) / 2;
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 0 || (button.field_146127_k == 6 && !this.editingNew)) {
            if (button.field_146127_k == 6) {
                this.editingExisting = false;
                this.field_146292_n.get(0).field_146126_j = I18n.func_135052_a("button.de.rename.txt", new Object[0]);
                this.field_146292_n.get(6).field_146125_m = false;
                this.textBeingEdited.func_146189_e(false);
                this.field_146292_n.get(0).field_146124_l = true;
                return;
            }
            if (!this.editingExisting) {
                this.editingExisting = true;
                this.textBeingEdited.func_146189_e(true);
                this.textBeingEdited.func_146180_a(this.getLocationSafely(this.selected + this.selectionOffset).getName());
                this.textBeingEdited.func_146199_i(0);
                this.textBeingEdited.func_146195_b(true);
                this.field_146292_n.get(6).field_146125_m = true;
            }
            else if (!this.textBeingEdited.func_146179_b().isEmpty()) {
                this.getLocationSafely(this.selected + this.selectionOffset).setName(this.textBeingEdited.func_146179_b());
                final Teleporter.TeleportLocation location = new Teleporter.TeleportLocation();
                location.setName(this.textBeingEdited.func_146179_b());
                DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(location, 2, this.selected + this.selectionOffset));
                this.field_146292_n.get(0).field_146126_j = I18n.func_135052_a("button.de.rename.txt", new Object[0]);
                this.editingExisting = false;
                this.textBeingEdited.func_146189_e(false);
                this.field_146292_n.get(6).field_146125_m = false;
            }
        }
        if (button.field_146127_k == 1) {
            final Teleporter.TeleportLocation location = new Teleporter.TeleportLocation(this.player.field_70165_t, this.player.field_70163_u - 1.62, this.player.field_70161_v, this.player.field_71093_bK, this.player.field_70125_A, this.player.field_70177_z, this.getLocationSafely(this.selected + this.selectionOffset).getName());
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(location, 7, this.selected + this.selectionOffset));
            this.locations.set(this.selected + this.selectionOffset, location);
        }
        if (button.field_146127_k == 2) {
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(1, this.selected + this.selectionOffset, false));
            this.locations.remove(this.selected + this.selectionOffset);
            if (this.selectionOffset > 0) {
                --this.selectionOffset;
            }
            if (this.selected >= this.locations.size()) {
                --this.selected;
            }
        }
        if (button.field_146127_k == 3 || button.field_146127_k == 7) {
            if (button.field_146127_k == 3) {
                if (this.selected > 0) {
                    final Teleporter.TeleportLocation temp = this.getLocationSafely(this.selected + this.selectionOffset);
                    this.locations.set(this.selected + this.selectionOffset, this.getLocationSafely(this.selected + this.selectionOffset - 1));
                    this.locations.set(this.selected + this.selectionOffset - 1, temp);
                    --this.selected;
                }
            }
            else if (this.selected < Math.min(11, this.locations.size() - 1)) {
                final Teleporter.TeleportLocation temp = this.getLocationSafely(this.selected + this.selectionOffset);
                this.locations.set(this.selected + this.selectionOffset, this.getLocationSafely(this.selected + this.selectionOffset + 1));
                this.locations.set(this.selected + this.selectionOffset + 1, temp);
                ++this.selected;
            }
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(10, this.selected + this.selectionOffset, button.field_146127_k == 3));
        }
        if (button.field_146127_k == 4 || (button.field_146127_k == 6 && !this.editingExisting)) {
            if (button.field_146127_k == 6) {
                this.editingNew = false;
                this.field_146292_n.get(4).field_146126_j = I18n.func_135052_a("button.de.addNew.txt", new Object[0]);
                this.field_146292_n.get(6).field_146125_m = false;
                this.field_146292_n.get(4).field_146124_l = true;
                this.textBeingEdited.func_146189_e(false);
                return;
            }
            if (!this.editingNew) {
                this.editingNew = true;
                this.textBeingEdited.func_146189_e(true);
                this.textBeingEdited.func_146180_a("" + (int)this.player.field_70165_t + " " + (int)this.player.field_70163_u + " " + (int)this.player.field_70161_v);
                this.textBeingEdited.func_146199_i(0);
                this.textBeingEdited.func_146195_b(true);
                this.field_146292_n.get(6).field_146125_m = true;
            }
            else if (!this.textBeingEdited.func_146179_b().isEmpty()) {
                this.addCurrentLocationToList(this.textBeingEdited.func_146179_b());
                this.field_146292_n.get(4).field_146126_j = I18n.func_135052_a("button.de.addNew.txt", new Object[0]);
                this.editingNew = false;
                this.textBeingEdited.func_146189_e(false);
                this.field_146292_n.get(6).field_146125_m = false;
            }
        }
        if (button.field_146127_k == 5) {
            if (this.player.field_71071_by.func_70431_c(new ItemStack(Items.field_151079_bi))) {
                if (!func_146272_n()) {
                    DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(6, 1, false));
                    this.fuel += DEConfig.dislocatorUsesPerPearl;
                }
                else {
                    DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(6, 64, false));
                    this.fuel += DEConfig.dislocatorUsesPerPearl * Math.min(64, this.numPearls());
                }
            }
            else {
                this.player.func_145747_a((ITextComponent)new TextComponentTranslation("msg.teleporterOutOfPearls.txt", new Object[0]));
            }
        }
        this.updateButtons();
    }
    
    public int numPearls() {
        int found = 0;
        for (int i = 0; i < this.player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = this.player.field_71071_by.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77969_a(new ItemStack(Items.field_151079_bi))) {
                found += stack.func_190916_E();
            }
        }
        return found;
    }
    
    public void func_73869_a(final char key, final int keyN) {
        if (this.textBeingEdited.func_146201_a(key, keyN)) {
            if (this.editingNew) {
                this.field_146292_n.get(4).field_146124_l = !this.textBeingEdited.func_146179_b().isEmpty();
                this.field_146292_n.get(4).field_146126_j = I18n.func_135052_a("button.de.commit.txt", new Object[0]);
            }
            if (this.editingExisting) {
                this.field_146292_n.get(0).field_146124_l = !this.textBeingEdited.func_146179_b().isEmpty();
                this.field_146292_n.get(0).field_146126_j = I18n.func_135052_a("button.de.commit.txt", new Object[0]);
            }
            return;
        }
        if (keyN == 28 && this.editingNew) {
            this.func_146284_a(this.field_146292_n.get(4));
        }
        if (keyN == 28 && this.editingExisting) {
            this.func_146284_a(this.field_146292_n.get(0));
        }
        if ((key == 'e' && (!this.editingExisting || !this.editingNew)) || key == '\u001b') {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            this.field_146297_k.func_71381_h();
        }
    }
    
    public void func_73876_c() {
        if (HandHelper.getItem(this.player, (Item)DEFeatures.dislocatorAdvanced) == null || this.player.field_70128_L) {
            this.field_146297_k.func_147108_a((GuiScreen)null);
            this.field_146297_k.func_71381_h();
        }
        if (this.tick % 5 == 0 && this.locations.size() > 0 && this.getLocationSafely(this.selected + this.selectionOffset).getDimensionName().equals("") && HandHelper.getItem(this.player, (Item)DEFeatures.dislocatorAdvanced) != null) {
            this.readDataFromItem(HandHelper.getItem(this.player, (Item)DEFeatures.dislocatorAdvanced));
        }
        ++this.tick;
        if (this.tick >= 10) {
            this.tick = 0;
            this.showFuelLight = !this.showFuelLight;
        }
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    private void readDataFromItem(final ItemStack teleporter) {
        this.selected = ItemNBTHelper.getShort(teleporter, "Selection", (short)0);
        this.selectionOffset = ItemNBTHelper.getInteger(teleporter, "SelectionOffset", 0);
        this.fuel = ItemNBTHelper.getInteger(teleporter, "Fuel", 0);
        this.locations.clear();
        final NBTTagCompound compound = teleporter.func_77978_p();
        if (compound == null) {
            return;
        }
        final NBTTagList list = compound.func_150295_c("Locations", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tagLocation = list.func_150305_b(i);
            final Teleporter.TeleportLocation location = new Teleporter.TeleportLocation();
            location.readFromNBT(tagLocation);
            location.setWriteProtected(tagLocation.func_74767_n("WP"));
            this.locations.add(location);
        }
    }
    
    private void addCurrentLocationToList(final String name) {
        final Teleporter.TeleportLocation currentLocation = new Teleporter.TeleportLocation(this.player.field_70165_t, this.player.field_70163_u - 1.62, this.player.field_70161_v, this.player.field_71093_bK, this.player.field_70125_A, this.player.field_70177_z, name);
        DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(currentLocation, 0));
        this.locations.add(currentLocation);
    }
    
    private Teleporter.TeleportLocation getLocationSafely(final int index) {
        if (index < this.locations.size() && index >= 0) {
            return this.locations.get(index);
        }
        return new Teleporter.TeleportLocation(0.0, 0.0, 0.0, 0, 0.0f, 0.0f, TextFormatting.DARK_RED + "[Index Error]");
    }
}
