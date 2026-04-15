// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.gui;

import net.minecraft.inventory.Slot;
import WayofTime.bloodmagic.tile.TileAlchemyTable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.inventory.Container;
import WayofTime.bloodmagic.tile.container.ContainerAlchemyTable;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiAlchemyTable extends GuiContainer
{
    public IInventory tileTable;
    
    public GuiAlchemyTable(final InventoryPlayer playerInventory, final IInventory tileTable) {
        super((Container)new ContainerAlchemyTable(playerInventory, tileTable));
        this.tileTable = tileTable;
        this.field_146999_f = 176;
        this.field_147000_g = 205;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(TextHelper.localize("tile.bloodmagic.alchemyTable.name", new Object[0]), 8, 5, 4210752);
        this.field_146289_q.func_78276_b(TextHelper.localize("container.inventory", new Object[0]), 8, 111, 4210752);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final ResourceLocation soulForgeGuiTextures = new ResourceLocation("bloodmagic:textures/gui/alchemyTable.png");
        this.field_146297_k.func_110434_K().func_110577_a(soulForgeGuiTextures);
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        final int l = this.getCookProgressScaled(90);
        this.func_73729_b(i + 115, j + 14 + 90 - l, 176, 90 - l, 18, l);
        for (int slotId = 0; slotId < 6; ++slotId) {
            if (!((TileAlchemyTable)this.tileTable).isInputSlotAccessible(slotId)) {
                final Slot slot = this.field_147002_h.func_75139_a(slotId);
                this.func_73729_b(i + slot.field_75223_e, j + slot.field_75221_f, 195, 1, 16, 16);
            }
        }
    }
    
    public int getCookProgressScaled(final int scale) {
        final double progress = ((TileAlchemyTable)this.tileTable).getProgressForGui();
        return (int)(progress * scale);
    }
}
