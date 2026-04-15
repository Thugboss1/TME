// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.guideapi.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import WayofTime.bloodmagic.core.registry.OrbRegistry;
import amerifrance.guideapi.api.util.GuiHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import WayofTime.bloodmagic.recipe.TartaricForgeRecipe;
import java.util.Random;
import net.minecraft.item.ItemStack;
import java.util.List;
import amerifrance.guideapi.api.impl.Page;

public class PageTartaricForgeRecipe extends Page
{
    public List<Object> input;
    public ItemStack output;
    public int tier;
    public double minimumWill;
    public double drainedWill;
    private int cycleIdx;
    private Random rand;
    
    public PageTartaricForgeRecipe(final TartaricForgeRecipe recipe) {
        this.cycleIdx = 0;
        this.rand = new Random();
        this.input = recipe.getInput();
        this.output = recipe.getRecipeOutput();
        this.tier = 0;
        this.minimumWill = recipe.getMinimumSouls();
        this.drainedWill = recipe.getSoulsDrained();
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRenderer) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("bloodmagicguide:textures/gui/soulForge.png"));
        guiBase.func_73729_b(guiLeft + 42, guiTop + 53, 0, 0, 146, 104);
        guiBase.func_73732_a(fontRenderer, TextHelper.localize("guide.bloodmagic.page.soulForge", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 12, 0);
        for (int y = 0; y < 2; ++y) {
            for (int x = 0; x < 2; ++x) {
                final int stackX = (x + 1) * 20 + (guiLeft + guiBase.xSize / 7) + 1;
                final int stackY = (y + 1) * 20 + (guiTop + guiBase.ySize / 5) - 1;
                final Object component = (this.input.size() > y * 2 + x) ? this.input.get(y * 2 + x) : null;
                if (component != null) {
                    if (component instanceof ItemStack) {
                        final ItemStack input = (ItemStack)component;
                        if (input.func_77952_i() == 32767) {
                            input.func_77964_b(0);
                        }
                        GuiHelper.drawItemStack((ItemStack)component, stackX, stackY);
                        if (GuiHelper.isMouseBetween(mouseX, mouseY, stackX, stackY, 15, 15)) {
                            guiBase.func_146285_a((ItemStack)component, mouseX, mouseY);
                        }
                    }
                    else if (component instanceof Integer) {
                        final List<ItemStack> list = OrbRegistry.getOrbsDownToTier((int)component);
                        if (!list.isEmpty()) {
                            final ItemStack stack = list.get(this.getRandomizedCycle(x + y * 2, list.size()));
                            GuiHelper.drawItemStack(stack, stackX, stackY);
                            if (GuiHelper.isMouseBetween(mouseX, mouseY, stackX, stackY, 15, 15)) {
                                guiBase.func_146285_a(stack, mouseX, mouseY);
                            }
                        }
                    }
                    else {
                        final List<ItemStack> list = (List<ItemStack>)component;
                        if (!list.isEmpty()) {
                            final ItemStack stack = list.get(this.getRandomizedCycle(x + y * 2, list.size()));
                            GuiHelper.drawItemStack(stack, stackX, stackY);
                            if (GuiHelper.isMouseBetween(mouseX, mouseY, stackX, stackY, 15, 15)) {
                                guiBase.func_146285_a(stack, mouseX, mouseY);
                            }
                        }
                    }
                }
            }
        }
        if (this.output == null) {
            this.output = new ItemStack(Blocks.field_180401_cv);
        }
        final int outputX = 100 + (guiLeft + guiBase.xSize / 7) + 1;
        final int outputY = 20 + (guiTop + guiBase.xSize / 5) + 10;
        GuiHelper.drawItemStack(this.output, outputX, outputY);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, outputX, outputY, 15, 15)) {
            guiBase.func_146285_a(this.output, outputX, outputY);
        }
        if (this.output.func_77973_b() == Item.func_150898_a(Blocks.field_180401_cv)) {
            guiBase.func_73732_a(fontRenderer, TextHelper.localize("text.furnace.error", new Object[0]), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6, 15533885);
            guiBase.func_73732_a(fontRenderer, TextHelper.localize("bm.string.tier", new Object[0]) + ": " + String.valueOf(this.tier), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6 + 15, 0);
        }
        guiBase.func_73732_a(fontRenderer, TextHelper.localize("guide.bloodmagic.page.minimumWill", String.valueOf(this.minimumWill)), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6 - 15, 0);
        guiBase.func_73732_a(fontRenderer, TextHelper.localize("guide.bloodmagic.page.drainedWill", String.valueOf(this.drainedWill)), guiLeft + guiBase.xSize / 2, guiTop + 4 * guiBase.ySize / 6, 0);
    }
    
    protected int getRandomizedCycle(final int index, final int max) {
        this.rand.setSeed(index);
        return (index + this.rand.nextInt(max) + this.cycleIdx) % max;
    }
}
