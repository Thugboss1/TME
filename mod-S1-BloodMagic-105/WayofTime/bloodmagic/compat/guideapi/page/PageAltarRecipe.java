// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import amerifrance.guideapi.api.util.GuiHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import WayofTime.bloodmagic.util.ItemStackWrapper;
import WayofTime.bloodmagic.core.registry.AltarRecipeRegistry;
import net.minecraft.item.ItemStack;
import java.util.List;
import amerifrance.guideapi.api.impl.Page;

public class PageAltarRecipe extends Page
{
    public List<ItemStack> input;
    public ItemStack output;
    public int tier;
    public int bloodRequired;
    
    public PageAltarRecipe(final AltarRecipeRegistry.AltarRecipe recipe) {
        this.input = ItemStackWrapper.toStackList(recipe.getInput());
        this.output = recipe.getOutput();
        this.tier = recipe.getMinTier().toInt();
        this.bloodRequired = recipe.getSyphon();
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRenderer) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("bloodmagicguide:textures/gui/altar.png"));
        guiBase.func_73729_b(guiLeft + 42, guiTop + 53, 0, 0, 146, 104);
        guiBase.func_73732_a(fontRenderer, TextHelper.localize("guide.bloodmagic.page.bloodAltar", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 12, 0);
        final int inputX = 40 + (guiLeft + guiBase.xSize / 7) + 1;
        final int inputY = 20 + (guiTop + guiBase.ySize / 5) - 1;
        GuiHelper.drawItemStack((ItemStack)this.input.get(0), inputX, inputY);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, inputX, inputY, 15, 15)) {
            guiBase.func_146285_a((ItemStack)this.input.get(0), mouseX, mouseY);
        }
        if (this.output.func_190926_b()) {
            this.output = new ItemStack(Blocks.field_180401_cv);
        }
        final int outputX = 100 + (guiLeft + guiBase.xSize / 7) + 1;
        final int outputY = 20 + (guiTop + guiBase.xSize / 5) - 1;
        GuiHelper.drawItemStack(this.output, outputX, outputY);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, outputX, outputY, 15, 15)) {
            guiBase.func_146285_a(this.output, outputX, outputY);
        }
        if (this.output.func_77973_b() == Item.func_150898_a(Blocks.field_180401_cv)) {
            guiBase.func_73732_a(fontRenderer, TextHelper.localize("text.furnace.error", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6, 15533885);
            guiBase.func_73732_a(fontRenderer, TextHelper.localize("bm.string.tier", new Object[0]) + ": " + String.valueOf(this.tier), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6 + 15, 0);
            guiBase.func_73732_a(fontRenderer, "LP: " + String.valueOf(this.bloodRequired), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6 + 30, 0);
        }
        guiBase.func_73732_a(fontRenderer, TextHelper.localize("guide.bloodmagic.page.tier", String.valueOf(this.tier)), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6, 0);
        guiBase.func_73732_a(fontRenderer, TextHelper.localize("guide.bloodmagic.page.lp", String.valueOf(this.bloodRequired)), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6 + 15, 0);
    }
}
