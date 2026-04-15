// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui;

import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import org.lwjgl.input.Mouse;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GuiWidgetTabs extends GuiWidget
{
    private static final ResourceLocation creativeInventoryTabs;
    private final GuiElement[] tabActive;
    private final GuiElement[] tab;
    public ResourceLocation tabsResource;
    public int yOffset;
    public int spacing;
    public int selected;
    public int highlighted;
    protected List<ItemStack> icons;
    private final GuiMultiModule parent;
    private boolean clicked;
    
    public GuiWidgetTabs(final GuiMultiModule parent, final GuiElement tabLeft, final GuiElement tabCenter, final GuiElement tabRight, final GuiElement activeLeft, final GuiElement activeCenter, final GuiElement activeRight) {
        this.tabActive = new GuiElement[3];
        this.tab = new GuiElement[3];
        this.tabsResource = GuiWidgetTabs.creativeInventoryTabs;
        this.yOffset = 4;
        this.spacing = 2;
        this.icons = Lists.newArrayList();
        this.clicked = false;
        this.parent = parent;
        this.tab[0] = tabLeft;
        this.tab[1] = tabCenter;
        this.tab[2] = tabRight;
        this.tabActive[0] = activeLeft;
        this.tabActive[1] = activeCenter;
        this.tabActive[2] = activeRight;
        this.selected = 0;
    }
    
    public void addTab(final ItemStack icon) {
        this.icons.add(icon);
    }
    
    public void clear() {
        this.selected = 0;
        this.icons.clear();
    }
    
    public void update(int mouseX, int mouseY) {
        final boolean mouseDown = Mouse.isButtonDown(0);
        mouseX -= this.xPos;
        mouseY -= this.yPos;
        this.highlighted = -1;
        if (mouseY >= 0 && mouseY <= this.tab[1].h) {
            int x = 0;
            for (int i = 0; i < this.icons.size(); ++i) {
                if (mouseX >= x && mouseX < x + this.tab[1].w) {
                    this.highlighted = i;
                    break;
                }
                x += this.tab[1].w;
                x += this.spacing;
            }
        }
        if (this.clicked) {
            if (mouseDown) {
                return;
            }
            this.clicked = false;
        }
        else if (mouseDown) {
            this.clicked = true;
            if (this.highlighted > -1) {
                this.selected = this.highlighted;
            }
        }
    }
    
    @Override
    public void draw() {
        final int y = this.yPos + this.yOffset;
        for (int i = 0; i < this.icons.size(); ++i) {
            int x = this.xPos + i * this.tab[0].w;
            if (i > 0) {
                x += i * this.spacing;
            }
            GuiElement[] toDraw;
            if (i == this.selected) {
                toDraw = this.tabActive;
            }
            else {
                toDraw = this.tab;
            }
            GuiElement actualTab;
            if (i == 0 && x == this.parent.cornerX) {
                actualTab = toDraw[0];
            }
            else if (x == this.parent.cornerX + this.parent.field_146294_l) {
                actualTab = toDraw[2];
            }
            else {
                actualTab = toDraw[1];
            }
            Minecraft.func_71410_x().func_110434_K().func_110577_a(this.tabsResource);
            actualTab.draw(x, y);
            final ItemStack icon = this.icons.get(i);
            if (icon != null) {
                RenderHelper.func_74520_c();
                this.drawItemStack(icon, x + (actualTab.w - 16) / 2, y + (actualTab.h - 16) / 2);
                RenderHelper.func_74518_a();
            }
        }
    }
    
    private void drawItemStack(final ItemStack stack, final int x, final int y) {
        final RenderItem itemRender = Minecraft.func_71410_x().func_175599_af();
        GlStateManager.func_179109_b(0.0f, 0.0f, 32.0f);
        itemRender.field_77023_b = 200.0f;
        itemRender.func_180450_b(stack, x, y);
        itemRender.field_77023_b = 0.0f;
    }
    
    static {
        creativeInventoryTabs = new ResourceLocation("textures/gui/container/creative_inventory/tabs.png");
    }
}
