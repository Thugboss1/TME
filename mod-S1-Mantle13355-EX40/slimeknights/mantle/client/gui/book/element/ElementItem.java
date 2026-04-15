// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

import slimeknights.mantle.client.book.action.StringActionProcessor;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.math.MathHelper;
import java.util.Collection;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ElementItem extends SizedBookElement
{
    public static final int ITEM_SIZE_HARDCODED = 16;
    public static final int ITEM_SWITCH_TICKS = 90;
    public NonNullList<ItemStack> itemCycle;
    public float scale;
    public String action;
    public List<String> tooltip;
    public int renderTick;
    public int currentItem;
    
    public ElementItem(final int x, final int y, final float scale, final Item item) {
        this(x, y, scale, new ItemStack(item));
    }
    
    public ElementItem(final int x, final int y, final float scale, final Block item) {
        this(x, y, scale, new ItemStack(item));
    }
    
    public ElementItem(final int x, final int y, final float scale, final ItemStack item) {
        this(x, y, scale, new ItemStack[] { item });
    }
    
    public ElementItem(final int x, final int y, final float scale, final Collection<ItemStack> itemCycle) {
        this(x, y, scale, (ItemStack[])itemCycle.toArray(new ItemStack[itemCycle.size()]));
    }
    
    public ElementItem(final int x, final int y, final float scale, final Collection<ItemStack> itemCycle, final String action) {
        this(x, y, scale, itemCycle.toArray(new ItemStack[itemCycle.size()]), action);
    }
    
    public ElementItem(final int x, final int y, final float scale, final ItemStack... itemCycle) {
        this(x, y, scale, itemCycle, null);
    }
    
    public ElementItem(final int x, final int y, final float scale, final ItemStack[] itemCycle, final String action) {
        super(x, y, MathHelper.func_76141_d(16.0f * scale), MathHelper.func_76141_d(16.0f * scale));
        this.renderTick = 0;
        this.currentItem = 0;
        final NonNullList<ItemStack> nonNullStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(itemCycle.length, (Object)ItemStack.field_190927_a);
        for (int i = 0; i < itemCycle.length; ++i) {
            if (!itemCycle[i].func_190926_b()) {
                nonNullStacks.set(i, (Object)itemCycle[i].func_77946_l());
            }
        }
        this.itemCycle = nonNullStacks;
        this.scale = scale;
        this.action = action;
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        ++this.renderTick;
        if (this.renderTick > 90) {
            this.renderTick = 0;
            ++this.currentItem;
            if (this.currentItem >= this.itemCycle.size()) {
                this.currentItem = 0;
            }
        }
        RenderHelper.func_74520_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.x, (float)this.y, 0.0f);
        GlStateManager.func_179152_a(this.scale, this.scale, 1.0f);
        if (this.currentItem < this.itemCycle.size()) {
            this.mc.func_175599_af().func_180450_b((ItemStack)this.itemCycle.get(this.currentItem), 0, 0);
        }
        GlStateManager.func_179121_F();
        RenderHelper.func_74518_a();
    }
    
    @Override
    public void drawOverlay(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        if (this.isHovered(mouseX, mouseY) && this.currentItem < this.itemCycle.size()) {
            if (this.tooltip != null) {
                this.drawHoveringText(this.tooltip, mouseX, mouseY, fontRenderer);
            }
            else {
                this.renderToolTip(fontRenderer, (ItemStack)this.itemCycle.get(this.currentItem), mouseX, mouseY);
            }
        }
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseButton == 0 && this.isHovered(mouseX, mouseY) && this.currentItem < this.itemCycle.size()) {
            if (this.action != null) {
                StringActionProcessor.process(this.action, this.parent);
            }
            else {
                this.parent.itemClicked((ItemStack)this.itemCycle.get(this.currentItem));
            }
        }
    }
}
