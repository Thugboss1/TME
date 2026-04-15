// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.gauge;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketDropperUse;
import mekanism.api.Coord4D;
import mekanism.common.Mekanism;
import org.lwjgl.input.Keyboard;
import java.util.Arrays;
import mekanism.common.base.ITankManager;
import mekanism.common.item.ItemGaugeDropper;
import mekanism.client.gui.GuiMekanismTile;
import mekanism.client.gui.element.GuiElement;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class GuiTankGauge<T, TANK> extends GuiGauge<T>
{
    protected final ITankInfoHandler<TANK> infoHandler;
    
    public GuiTankGauge(final Type type, final IGuiWrapper gui, final ResourceLocation def, final int x, final int y, final ITankInfoHandler<TANK> infoHandler) {
        super(type, gui, def, x, y);
        this.infoHandler = infoHandler;
    }
    
    @Override
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return xAxis >= this.xLocation + 1 && xAxis <= this.xLocation + this.width - 1 && yAxis >= this.yLocation + 1 && yAxis <= this.yLocation + this.height - 1;
    }
    
    @Override
    public void mouseClicked(final int xAxis, final int yAxis, int button) {
        if (this.inBounds(xAxis, yAxis)) {
            final ItemStack stack = GuiElement.mc.field_71439_g.field_71071_by.func_70445_o();
            if (this.guiObj instanceof GuiMekanismTile && !stack.func_190926_b() && stack.func_77973_b() instanceof ItemGaugeDropper) {
                final TileEntity tile = ((GuiMekanismTile)this.guiObj).getTileEntity();
                if (tile instanceof ITankManager && ((ITankManager)tile).getTanks() != null) {
                    final int index = Arrays.asList(((ITankManager)tile).getTanks()).indexOf(this.infoHandler.getTank());
                    if (index != -1) {
                        if (button == 0 && Keyboard.isKeyDown(42)) {
                            button = 2;
                        }
                        Mekanism.packetHandler.sendToServer((IMessage)new PacketDropperUse.DropperUseMessage(Coord4D.get(tile), button, index));
                    }
                }
            }
        }
    }
    
    public interface ITankInfoHandler<TANK>
    {
        TANK getTank();
    }
}
