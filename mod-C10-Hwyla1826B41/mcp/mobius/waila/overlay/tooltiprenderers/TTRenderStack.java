// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.overlay.tooltiprenderers;

import net.minecraft.nbt.NBTTagCompound;
import mcp.mobius.waila.overlay.DisplayUtil;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import java.awt.Dimension;
import mcp.mobius.waila.api.IWailaCommonAccessor;
import mcp.mobius.waila.api.IWailaTooltipRenderer;

public class TTRenderStack implements IWailaTooltipRenderer
{
    @Override
    public Dimension getSize(final String[] params, final IWailaCommonAccessor accessor) {
        return new Dimension(params[0].equals("1") ? 20 : 16, 16);
    }
    
    @Override
    public void draw(final String[] params, final IWailaCommonAccessor accessor) {
        final int type = Integer.valueOf(params[0]);
        if (type == 2) {
            return;
        }
        final String name = params[1];
        final int amount = Integer.valueOf(params[2]);
        final int meta = Integer.valueOf(params[3]);
        NBTTagCompound tagCompound = null;
        try {
            tagCompound = JsonToNBT.func_180713_a(params[4]);
        }
        catch (final NBTException ex) {}
        catch (final ArrayIndexOutOfBoundsException ex2) {}
        ItemStack stack = ItemStack.field_190927_a;
        if (type == 0) {
            stack = new ItemStack((Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(name)), amount, meta);
        }
        if (type == 1) {
            stack = new ItemStack((Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(name)), amount, meta);
        }
        if (stack.func_190926_b()) {
            return;
        }
        if (tagCompound != null) {
            stack.func_77982_d(tagCompound);
        }
        RenderHelper.func_74520_c();
        DisplayUtil.renderStack(0, 0, stack);
        RenderHelper.func_74518_a();
    }
}
