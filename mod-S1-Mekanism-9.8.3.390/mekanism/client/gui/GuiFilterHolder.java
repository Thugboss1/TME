// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import java.util.List;
import mekanism.client.sound.SoundHandler;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import mekanism.api.TileNetworkList;
import mekanism.common.OreDictCache;
import java.io.IOException;
import org.lwjgl.input.Mouse;
import mekanism.common.content.filter.IMaterialFilter;
import mekanism.client.render.MekanismRenderer;
import mekanism.api.EnumColor;
import mekanism.common.content.filter.IItemStackFilter;
import java.util.Set;
import java.util.Iterator;
import java.util.HashSet;
import net.minecraft.item.ItemStack;
import mekanism.common.HashList;
import java.util.HashMap;
import net.minecraft.inventory.Container;
import mekanism.common.content.filter.IModIDFilter;
import mekanism.common.content.filter.IOreDictFilter;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.content.filter.IFilter;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

@SideOnly(Side.CLIENT)
public abstract class GuiFilterHolder<TILE extends TileEntityContainerBlock, FILTER extends IFilter> extends GuiMekanismTile<TILE>
{
    protected final int filterX = 56;
    protected final int filterY = 18;
    protected final int filterW = 96;
    protected final int filterH = 29;
    protected Map<IOreDictFilter, StackData> oreDictStacks;
    protected Map<IModIDFilter, StackData> modIDStacks;
    protected boolean isDragging;
    protected float scroll;
    protected int stackSwitch;
    protected int dragOffset;
    protected final int BUTTON_NEW = 0;
    
    public GuiFilterHolder(final TILE tile, final Container container) {
        super(tile, container);
        this.oreDictStacks = new HashMap<IOreDictFilter, StackData>();
        this.modIDStacks = new HashMap<IModIDFilter, StackData>();
        this.isDragging = false;
    }
    
    protected abstract HashList<FILTER> getFilters();
    
    public int getScroll() {
        return Math.max(Math.min((int)(this.scroll * 123.0f), 123), 0);
    }
    
    public int getFilterIndex() {
        if (this.needsScrollBars()) {
            final int scrollSize = this.getFilters().size() - 4;
            return (int)((scrollSize + 0.5) * this.scroll);
        }
        return 0;
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (this.stackSwitch > 0) {
            --this.stackSwitch;
        }
        if (this.stackSwitch == 0) {
            for (final Map.Entry<IOreDictFilter, StackData> entry : this.oreDictStacks.entrySet()) {
                this.setNextRenderStack(entry.getValue());
            }
            for (final Map.Entry<IModIDFilter, StackData> entry2 : this.modIDStacks.entrySet()) {
                this.setNextRenderStack(entry2.getValue());
            }
            this.stackSwitch = 20;
        }
        else {
            for (final Map.Entry<IOreDictFilter, StackData> entry : this.oreDictStacks.entrySet()) {
                final StackData data = entry.getValue();
                if (data.iterStacks != null && data.iterStacks.size() == 0) {
                    data.renderStack = ItemStack.field_190927_a;
                }
            }
            for (final Map.Entry<IModIDFilter, StackData> entry2 : this.modIDStacks.entrySet()) {
                final StackData data = entry2.getValue();
                if (data.iterStacks != null && data.iterStacks.size() == 0) {
                    data.renderStack = ItemStack.field_190927_a;
                }
            }
        }
        final Set<IOreDictFilter> oreDictFilters = new HashSet<IOreDictFilter>();
        final Set<IModIDFilter> modIDFilters = new HashSet<IModIDFilter>();
        final HashList<FILTER> filters = this.getFilters();
        for (int i = 0; i < 4; ++i) {
            final FILTER filter = filters.get(this.getFilterIndex() + i);
            if (filter instanceof IOreDictFilter) {
                oreDictFilters.add((IOreDictFilter)filter);
            }
            else if (filter instanceof IModIDFilter) {
                modIDFilters.add((IModIDFilter)filter);
            }
        }
        for (final IFilter filter2 : filters) {
            if (filter2 instanceof IOreDictFilter && !oreDictFilters.contains(filter2)) {
                this.oreDictStacks.remove(filter2);
            }
            else {
                if (!(filter2 instanceof IModIDFilter) || modIDFilters.contains(filter2)) {
                    continue;
                }
                this.modIDStacks.remove(filter2);
            }
        }
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.func_73729_b(this.field_147003_i + 154, this.field_147009_r + 18 + this.getScroll(), 232 + (this.needsScrollBars() ? 0 : 12), 0, 12, 15);
        final HashList<FILTER> filters = this.getFilters();
        for (int i = 0; i < 4; ++i) {
            final IFilter filter = filters.get(this.getFilterIndex() + i);
            if (filter != null) {
                if (filter instanceof IItemStackFilter) {
                    MekanismRenderer.color(EnumColor.INDIGO, 1.0f, 2.5f);
                }
                else if (filter instanceof IOreDictFilter) {
                    MekanismRenderer.color(EnumColor.BRIGHT_GREEN, 1.0f, 2.5f);
                }
                else if (filter instanceof IMaterialFilter) {
                    MekanismRenderer.color(EnumColor.PURPLE, 1.0f, 4.0f);
                }
                else if (filter instanceof IModIDFilter) {
                    MekanismRenderer.color(EnumColor.PINK, 1.0f, 2.5f);
                }
                final int yStart = i * 29 + 18;
                boolean mouseOver = xAxis >= 56 && xAxis <= 152 && yAxis >= yStart && yAxis <= yStart + 29;
                this.func_73729_b(this.field_147003_i + 56, this.field_147009_r + yStart, mouseOver ? 0 : 96, 166, 96, 29);
                MekanismRenderer.resetColor();
                final int arrowX = 140;
                if (this.getFilterIndex() + i > 0) {
                    mouseOver = (xAxis >= arrowX && xAxis <= arrowX + 10 && yAxis >= yStart + 14 && yAxis <= yStart + 20);
                    this.func_73729_b(this.field_147003_i + arrowX, this.field_147009_r + yStart + 14, 190, mouseOver ? 143 : 115, 11, 7);
                }
                if (this.getFilterIndex() + i < filters.size() - 1) {
                    mouseOver = (xAxis >= arrowX && xAxis <= arrowX + 10 && yAxis >= yStart + 21 && yAxis <= yStart + 27);
                    this.func_73729_b(this.field_147003_i + arrowX, this.field_147009_r + yStart + 21, 190, mouseOver ? 157 : 129, 11, 7);
                }
            }
        }
    }
    
    @Override
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        int i = Mouse.getEventDWheel();
        if (i != 0 && this.needsScrollBars()) {
            final int j = this.getFilters().size() - 4;
            if (i > 0) {
                i = 1;
            }
            else {
                i = -1;
            }
            this.scroll -= (float)(i / (double)j);
            if (this.scroll < 0.0f) {
                this.scroll = 0.0f;
            }
            else if (this.scroll > 1.0f) {
                this.scroll = 1.0f;
            }
        }
    }
    
    @Override
    protected void func_146273_a(final int mouseX, final int mouseY, final int button, final long ticks) {
        super.func_146273_a(mouseX, mouseY, button, ticks);
        if (this.isDragging) {
            final int yAxis = mouseY - this.field_147009_r;
            this.scroll = Math.min(Math.max((yAxis - 18 - this.dragOffset) / 123.0f, 0.0f), 1.0f);
        }
    }
    
    @Override
    protected void func_146286_b(final int mouseX, final int mouseY, final int type) {
        super.func_146286_b(mouseX, mouseY, type);
        if (type == 0 && this.isDragging) {
            this.dragOffset = 0;
            this.isDragging = false;
        }
    }
    
    protected void updateStackList(final IOreDictFilter filter) {
        if (!this.oreDictStacks.containsKey(filter)) {
            this.oreDictStacks.put(filter, new StackData());
        }
        this.oreDictStacks.get(filter).iterStacks = OreDictCache.getOreDictStacks(filter.getOreDictName(), false);
        this.stackSwitch = 0;
        this.func_73876_c();
        this.oreDictStacks.get(filter).stackIndex = -1;
    }
    
    protected void updateStackList(final IModIDFilter filter) {
        if (!this.modIDStacks.containsKey(filter)) {
            this.modIDStacks.put(filter, new StackData());
        }
        this.modIDStacks.get(filter).iterStacks = OreDictCache.getModIDStacks(filter.getModID(), false);
        this.stackSwitch = 0;
        this.func_73876_c();
        this.modIDStacks.get(filter).stackIndex = -1;
    }
    
    protected void sendDataFromClick(final TileNetworkList data) {
        Mekanism.packetHandler.sendToServer((IMessage)new PacketTileEntity.TileEntityMessage(this.tileEntity, data));
        SoundHandler.playSound(SoundEvents.field_187909_gi);
    }
    
    private void setNextRenderStack(final StackData data) {
        if (data.iterStacks != null && data.iterStacks.size() > 0) {
            if (data.stackIndex == -1 || data.stackIndex == data.iterStacks.size() - 1) {
                data.stackIndex = 0;
            }
            else if (data.stackIndex < data.iterStacks.size() - 1) {
                ++data.stackIndex;
            }
            data.renderStack = data.iterStacks.get(data.stackIndex);
        }
    }
    
    protected boolean needsScrollBars() {
        return this.getFilters().size() > 4;
    }
    
    public static class StackData
    {
        public List<ItemStack> iterStacks;
        public int stackIndex;
        public ItemStack renderStack;
        
        public StackData() {
            this.renderStack = ItemStack.field_190927_a;
        }
    }
}
