// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerSorter;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntitySorter;

public class GuiSorter extends GuiIEContainerBase
{
    TileEntitySorter tile;
    
    public GuiSorter(final InventoryPlayer inventoryPlayer, final TileEntitySorter tile) {
        super(new ContainerSorter(inventoryPlayer, tile));
        this.tile = tile;
        this.field_147000_g = 244;
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        for (final GuiButton button : this.field_146292_n) {
            if (button instanceof ButtonSorter && mx > button.field_146128_h && mx < button.field_146128_h + 18 && my > button.field_146129_i && my < button.field_146129_i + 18) {
                final ArrayList<String> tooltip = new ArrayList<String>();
                final int type = ((ButtonSorter)button).type;
                final String[] split = I18n.func_135052_a("desc.immersiveengineering.info.filter." + ((type == 0) ? "oreDict" : ((type == 1) ? "nbt" : "fuzzy")), new Object[0]).split("<br>");
                for (int i = 0; i < split.length; ++i) {
                    tooltip.add(((i == 0) ? TextFormatting.WHITE : TextFormatting.GRAY) + split[i]);
                }
                ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
                RenderHelper.func_74520_c();
            }
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/sorter.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        for (int side = 0; side < 6; ++side) {
            final int x = this.field_147003_i + 30 + side / 2 * 58;
            final int y = this.field_147009_r + 44 + side % 2 * 76;
            final String s = I18n.func_135052_a("desc.immersiveengineering.info.blockSide." + EnumFacing.func_82600_a(side).toString(), new Object[0]).substring(0, 1);
            GlStateManager.func_179147_l();
            ClientUtils.font().func_175065_a(s, (float)(x - ClientUtils.font().func_78256_a(s) / 2), (float)y, -1429418804, true);
        }
        ClientUtils.bindTexture("immersiveengineering:textures/gui/sorter.png");
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        for (int side = 0; side < 6; ++side) {
            for (int i = 0; i < 3; ++i) {
                final int x = this.field_147003_i + 3 + side / 2 * 58 + i * 18;
                final int y = this.field_147009_r + 3 + side % 2 * 76;
                final ButtonSorter b = new ButtonSorter(side * 3 + i, x, y, i);
                b.active = ((i == 0) ? this.tile.doOredict(side) : ((i == 1) ? this.tile.doNBT(side) : this.tile.doFuzzy(side)));
                this.field_146292_n.add(b);
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button instanceof ButtonSorter && FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            final int side = button.field_146127_k / 3;
            final int bit = button.field_146127_k % 3;
            final int mask = 1 << bit;
            this.tile.sideFilter[side] ^= mask;
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74783_a("sideConfig", this.tile.sideFilter);
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.tile, tag));
            this.func_73866_w_();
        }
    }
    
    public static class ButtonSorter extends GuiButton
    {
        int type;
        boolean active;
        
        public ButtonSorter(final int id, final int x, final int y, final int type) {
            super(id, x, y, 18, 18, "");
            this.active = false;
            this.type = type;
        }
        
        public void func_191745_a(final Minecraft mc, final int mx, final int my, final float partialTicks) {
            if (this.field_146125_m) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                this.field_146123_n = (mx >= this.field_146128_h && my >= this.field_146129_i && mx < this.field_146128_h + this.field_146120_f && my < this.field_146129_i + this.field_146121_g);
                GlStateManager.func_179147_l();
                GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                this.func_73729_b(this.field_146128_h, this.field_146129_i, 176 + this.type * 18, this.active ? 3 : 21, this.field_146120_f, this.field_146121_g);
                this.func_146119_b(mc, mx, my);
            }
        }
    }
}
