// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import net.minecraft.item.ItemStack;
import amerifrance.guideapi.api.impl.Page;

public class PageAlchemyArray extends Page
{
    public static final double scale = 0.2265625;
    public final ItemStack inputStack;
    public final ItemStack catalystStack;
    public final ItemStack outputStack;
    public List<ResourceLocation> arrayResources;
    
    public PageAlchemyArray(final List<ResourceLocation> arrayResources, final ItemStack inputStack, final ItemStack catalystStack, final ItemStack outputStack) {
        this.arrayResources = new ArrayList<ResourceLocation>();
        this.arrayResources = arrayResources;
        this.inputStack = inputStack;
        this.catalystStack = catalystStack;
        this.outputStack = outputStack;
    }
    
    public PageAlchemyArray(final List<ResourceLocation> resources, final ItemStack inputStack, final ItemStack catalystStack) {
        this(resources, inputStack, catalystStack, ItemStack.field_190927_a);
    }
    
    public PageAlchemyArray(final ResourceLocation resource, final ItemStack inputStack, final ItemStack catalystStack, final ItemStack outputStack) {
        this(Collections.singletonList(resource), inputStack, catalystStack, outputStack);
    }
    
    public PageAlchemyArray(final ResourceLocation resource, final ItemStack inputStack, final ItemStack catalystStack) {
        this(Collections.singletonList(resource), inputStack, catalystStack);
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRenderer) {
        final int x = guiLeft + 65;
        final int y = guiTop + 30;
        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("bloodmagicguide:textures/gui/alchemyArrayCrafting.png"));
        guiBase.func_73729_b(x, y, 0, 0, 62, 88 + (this.outputStack.func_190926_b() ? 0 : 26));
        guiBase.func_73732_a(fontRenderer, TextHelper.localize("guide.bloodmagic.page.alchemyArray", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 12, 0);
        for (final ResourceLocation arrayResource : this.arrayResources) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(arrayResource);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(x + 2), (float)(y + 28), 0.0f);
            GlStateManager.func_179139_a(0.2265625, 0.2265625, 0.2265625);
            guiBase.func_73729_b(0, 0, 0, 0, 256, 256);
            GlStateManager.func_179121_F();
        }
        final int inputX = x + 3;
        final int inputY = y + 3;
        GuiHelper.drawItemStack(this.inputStack, inputX, inputY);
        final int catalystX = x + 43;
        final int catalystY = y + 3;
        GuiHelper.drawItemStack(this.catalystStack, catalystX, catalystY);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, inputX, inputY, 15, 15)) {
            guiBase.func_146285_a(this.inputStack, mouseX, mouseY);
        }
        if (GuiHelper.isMouseBetween(mouseX, mouseY, catalystX, catalystY, 15, 15)) {
            guiBase.func_146285_a(this.catalystStack, mouseX, mouseY);
        }
        if (!this.outputStack.func_190926_b()) {
            final int outputX = x + 43;
            final int outputY = y + 95;
            GuiHelper.drawItemStack(this.outputStack, outputX, outputY);
            if (GuiHelper.isMouseBetween(mouseX, mouseY, outputX, outputY, 15, 15)) {
                guiBase.func_146285_a(this.outputStack, mouseX, mouseY);
            }
        }
    }
}
