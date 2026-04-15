// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide.pages;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import java.awt.Color;
import de.teamlapen.lib.lib.util.UtilLib;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronRecipe;
import amerifrance.guideapi.api.impl.Page;

public class AlchemicalCauldronRecipePage extends Page
{
    protected final IAlchemicalCauldronRecipe recipe;
    private final Random rand;
    protected List<String> tooltips;
    private long lastCycle;
    private int cycleIdx;
    
    public AlchemicalCauldronRecipePage(final IAlchemicalCauldronRecipe recipe) {
        this.rand = new Random();
        this.tooltips = Lists.newArrayList();
        this.lastCycle = -1L;
        this.cycleIdx = 0;
        this.recipe = recipe;
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        final Minecraft mc = Minecraft.func_71410_x();
        final long time = mc.field_71441_e.func_82737_E();
        if (this.lastCycle < 0L || this.lastCycle < time - 20L) {
            if (this.lastCycle > 0L) {
                ++this.cycleIdx;
                this.cycleIdx = Math.max(0, this.cycleIdx);
            }
            this.lastCycle = mc.field_71441_e.func_82737_E();
        }
        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("vampirismguide", "textures/gui/alchemical_cauldron_recipe.png"));
        guiBase.func_73729_b(guiLeft + 32, guiTop + 43, 0, 0, 110, 75);
        guiBase.func_73732_a(fontRendererObj, ModBlocks.alchemical_cauldron.func_149732_F(), guiLeft + guiBase.xSize / 2, guiTop + 12, 0);
        guiBase.func_73732_a(fontRendererObj, "§o" + this.getRecipeName() + "§r", guiLeft + guiBase.xSize / 2, guiTop + 14 + fontRendererObj.field_78288_b, 0);
        final int outputX = 95 + (guiLeft + guiBase.xSize / 7);
        final int outputY = 34 + (guiTop + guiBase.ySize / 5);
        final int in1X = 23 + (guiLeft + guiBase.xSize / 7);
        final int in1Y = 22 + (guiTop + guiBase.ySize / 5);
        final int in2X = 53 + (guiLeft + guiBase.xSize / 7);
        final int in2Y = 22 + (guiTop + guiBase.ySize / 5);
        ItemStack stack = this.recipe.getOutput();
        if (stack.func_77952_i() == 32767) {
            final NonNullList<ItemStack> subItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            stack.func_77973_b().func_150895_a(stack.func_77973_b().func_77640_w(), (NonNullList)subItems);
            stack = (ItemStack)subItems.get(this.getRandomizedCycle(0, subItems.size()));
        }
        GuiHelper.drawItemStack(stack, outputX, outputY);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, outputX, outputY, 15, 15)) {
            this.tooltips = GuiHelper.getTooltip(this.recipe.getOutput());
        }
        ItemStack input = this.recipe.getIngredient();
        if (!input.func_190926_b()) {
            if (input.func_77952_i() == 32767) {
                final NonNullList<ItemStack> subItems2 = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                input.func_77973_b().func_150895_a(input.func_77973_b().func_77640_w(), (NonNullList)subItems2);
                input = (ItemStack)subItems2.get(this.getRandomizedCycle(0, subItems2.size()));
            }
            GuiHelper.drawItemStack(input, in2X, in2Y);
            if (GuiHelper.isMouseBetween(mouseX, mouseY, in2X, in2Y, 15, 15)) {
                this.tooltips = GuiHelper.getTooltip(input);
            }
        }
        ItemStack liquid = this.recipe.getDescriptiveFluidStack();
        if (!liquid.func_190926_b() && liquid.func_77952_i() == 32767) {
            final NonNullList<ItemStack> subItems3 = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            liquid.func_77973_b().func_150895_a(liquid.func_77973_b().func_77640_w(), (NonNullList)subItems3);
            liquid = (ItemStack)subItems3.get(this.getRandomizedCycle(0, subItems3.size()));
        }
        GuiHelper.drawItemStack(liquid, in1X, in1Y);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, in1X, in1Y, 15, 15)) {
            this.tooltips = GuiHelper.getTooltip(liquid);
        }
        int y = guiTop + 120;
        if (this.recipe.getRequiredLevel() > 1) {
            final String level = UtilLib.translateFormatted("gui.vampirism.hunter_weapon_table.level", this.recipe.getRequiredLevel());
            guiBase.func_73731_b(fontRendererObj, level, guiLeft + 50, y, Color.gray.getRGB());
            y += fontRendererObj.field_78288_b + 2;
        }
        if (this.recipe.getRequiredSkills().length > 0) {
            final StringBuilder skills = new StringBuilder();
            for (final ISkill skill : this.recipe.getRequiredSkills()) {
                skills.append("\n§o").append(UtilLib.translate(skill.getUnlocalizedName())).append("§r ");
            }
            final String skillText = UtilLib.translateFormatted("gui.vampirism.hunter_weapon_table.skill", skills.toString());
            fontRendererObj.func_78279_b(skillText, guiLeft + 50, y, 100, Color.gray.getRGB());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void drawExtras(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        guiBase.func_146283_a((List)this.tooltips, mouseX, mouseY);
        this.tooltips.clear();
    }
    
    protected int getRandomizedCycle(final int index, final int max) {
        this.rand.setSeed(index);
        return (index + this.rand.nextInt(max) + this.cycleIdx) % max;
    }
    
    protected String getRecipeName() {
        return UtilLib.translate("text.shaped.crafting");
    }
}
