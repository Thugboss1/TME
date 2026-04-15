// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.nbt.NBTBase;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import java.util.Iterator;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerFluidSorter;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityFluidSorter;

public class GuiFluidSorter extends GuiIEContainerBase
{
    public TileEntityFluidSorter tile;
    InventoryPlayer playerInventory;
    
    public GuiFluidSorter(final InventoryPlayer inventoryPlayer, final TileEntityFluidSorter tile) {
        super(new ContainerFluidSorter(inventoryPlayer, tile));
        this.tile = tile;
        this.playerInventory = inventoryPlayer;
        this.field_147000_g = 244;
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        for (final GuiButton button : this.field_146292_n) {
            if (button instanceof GuiSorter.ButtonSorter && mx > button.field_146128_h && mx < button.field_146128_h + 18 && my > button.field_146129_i && my < button.field_146129_i + 18) {
                final int type = ((GuiSorter.ButtonSorter)button).type;
                final String[] split = I18n.func_135052_a("desc.immersiveengineering.info.filter.nbt", new Object[0]).split("<br>");
                for (int i = 0; i < split.length; ++i) {
                    tooltip.add(((i == 0) ? TextFormatting.WHITE : TextFormatting.GRAY) + split[i]);
                }
            }
        }
        for (int side = 0; side < 6; ++side) {
            for (int j = 0; j < 8; ++j) {
                if (this.tile.filters[side][j] != null) {
                    final int x = this.field_147003_i + 4 + side / 2 * 58 + ((j < 3) ? (j * 18) : ((j > 4) ? ((j - 5) * 18) : ((j == 3) ? 0 : 36)));
                    final int y = this.field_147009_r + 22 + side % 2 * 76 + ((j < 3) ? 0 : ((j > 4) ? 36 : 18));
                    if (mx > x && mx < x + 16 && my > y && my < y + 16) {
                        ClientUtils.addFluidTooltip(this.tile.filters[side][j], tooltip, 0);
                    }
                }
            }
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        for (int side = 0; side < 6; ++side) {
            for (int i = 0; i < 8; ++i) {
                final int x = this.field_147003_i + 4 + side / 2 * 58 + ((i < 3) ? (i * 18) : ((i > 4) ? ((i - 5) * 18) : ((i == 3) ? 0 : 36)));
                final int y = this.field_147009_r + 22 + side % 2 * 76 + ((i < 3) ? 0 : ((i > 4) ? 36 : 18));
                if (mouseX > x && mouseX < x + 16 && mouseY > y && mouseY < y + 16) {
                    final FluidStack fs = FluidUtil.getFluidContained(this.playerInventory.func_70445_o());
                    this.setFluidInSlot(side, i, fs);
                }
            }
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/sorter.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        for (int side = 0; side < 6; ++side) {
            ClientUtils.bindAtlas();
            for (int i = 0; i < 8; ++i) {
                if (this.tile.filters[side][i] != null) {
                    final TextureAtlasSprite sprite = ClientUtils.getSprite(this.tile.filters[side][i].getFluid().getStill(this.tile.filters[side][i]));
                    if (sprite != null) {
                        final int x = this.field_147003_i + 4 + side / 2 * 58 + ((i < 3) ? (i * 18) : ((i > 4) ? ((i - 5) * 18) : ((i == 3) ? 0 : 36)));
                        final int y = this.field_147009_r + 22 + side % 2 * 76 + ((i < 3) ? 0 : ((i > 4) ? 36 : 18));
                        final int col = this.tile.filters[side][i].getFluid().getColor(this.tile.filters[side][i]);
                        GlStateManager.func_179131_c((col >> 16 & 0xFF) / 255.0f, (col >> 8 & 0xFF) / 255.0f, (col & 0xFF) / 255.0f, 1.0f);
                        ClientUtils.drawTexturedRect((float)x, (float)y, 16.0f, 16.0f, sprite.func_94209_e(), sprite.func_94212_f(), sprite.func_94206_g(), sprite.func_94210_h());
                    }
                }
            }
            final int x2 = this.field_147003_i + 30 + side / 2 * 58;
            final int y2 = this.field_147009_r + 44 + side % 2 * 76;
            final String s = I18n.func_135052_a("desc.immersiveengineering.info.blockSide." + EnumFacing.func_82600_a(side).toString(), new Object[0]).substring(0, 1);
            GlStateManager.func_179147_l();
            ClientUtils.font().func_175065_a(s, (float)(x2 - ClientUtils.font().func_78256_a(s) / 2), (float)y2, -1429418804, true);
        }
        ClientUtils.bindTexture("immersiveengineering:textures/gui/sorter.png");
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        for (int side = 0; side < 6; ++side) {
            final int x = this.field_147003_i + 21 + side / 2 * 58;
            final int y = this.field_147009_r + 3 + side % 2 * 76;
            final GuiSorter.ButtonSorter b = new GuiSorter.ButtonSorter(side, x, y, 1);
            b.active = this.tile.doNBT(side);
            this.field_146292_n.add(b);
        }
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button instanceof GuiSorter.ButtonSorter && FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            final int side = button.field_146127_k;
            this.tile.sortWithNBT[side] = (byte)((this.tile.sortWithNBT[side] != 1) ? 1 : 0);
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74773_a("sideConfig", this.tile.sortWithNBT);
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.tile, tag));
            this.func_73866_w_();
        }
    }
    
    public void setFluidInSlot(final int side, final int slot, final FluidStack fluid) {
        this.tile.filters[side][slot] = fluid;
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("filter_side", side);
        tag.func_74768_a("filter_slot", slot);
        if (fluid != null) {
            tag.func_74782_a("filter", (NBTBase)fluid.writeToNBT(new NBTTagCompound()));
        }
        ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.tile, tag));
    }
}
