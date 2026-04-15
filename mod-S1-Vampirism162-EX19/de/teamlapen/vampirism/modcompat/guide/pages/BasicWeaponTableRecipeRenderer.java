// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide.pages;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import java.awt.Color;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.init.Items;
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
import amerifrance.guideapi.api.IRecipeRenderer;
import de.teamlapen.vampirism.api.items.IHunterWeaponRecipe;

public abstract class BasicWeaponTableRecipeRenderer<T extends IHunterWeaponRecipe> implements IRecipeRenderer
{
    private final Random rand;
    protected T recipe;
    protected List<String> tooltips;
    private long lastCycle;
    private int cycleIdx;
    
    public BasicWeaponTableRecipeRenderer(final T recipe) {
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
        Minecraft.func_71410_x().func_110434_K().func_110577_a(new ResourceLocation("vampirismguide", "textures/gui/weapon_table_recipe.png"));
        guiBase.func_73729_b(guiLeft + 42, guiTop + 43, 0, 0, 110, 75);
        guiBase.func_73732_a(fontRendererObj, ModBlocks.weapon_table.func_149732_F(), guiLeft + guiBase.xSize / 2, guiTop + 12, 0);
        guiBase.func_73732_a(fontRendererObj, "§o" + this.getRecipeName() + "§r", guiLeft + guiBase.xSize / 2, guiTop + 14 + fontRendererObj.field_78288_b, 0);
        final int outputX = 105 + (guiLeft + guiBase.xSize / 7);
        final int outputY = 34 + (guiTop + guiBase.xSize / 5);
        ItemStack stack = this.recipe.getRecipeOutput();
        if (!stack.func_190926_b() && stack.func_77952_i() == 32767) {
            final NonNullList<ItemStack> subItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            stack.func_77973_b().func_150895_a(stack.func_77973_b().func_77640_w(), (NonNullList)subItems);
            stack = (ItemStack)subItems.get(this.getRandomizedCycle(0, subItems.size()));
        }
        GuiHelper.drawItemStack(stack, outputX, outputY);
        if (GuiHelper.isMouseBetween(mouseX, mouseY, outputX, outputY, 15, 15)) {
            this.tooltips = GuiHelper.getTooltip(this.recipe.getRecipeOutput());
        }
        if (this.recipe.getRequiredLavaUnits() > 0) {
            GuiHelper.drawItemStack(new ItemStack(Items.field_151129_at), outputX - 16, outputY + 21);
        }
        int y = guiTop + 120;
        if (this.recipe.getMinHunterLevel() > 1) {
            final String level = UtilLib.translateFormatted("gui.vampirism.hunter_weapon_table.level", this.recipe.getMinHunterLevel());
            guiBase.func_73731_b(fontRendererObj, level, guiLeft + 40, y, Color.gray.getRGB());
            y += fontRendererObj.field_78288_b + 2;
        }
        if (this.recipe.getRequiredSkills().length > 0) {
            final StringBuilder skills = new StringBuilder();
            for (final ISkill skill : this.recipe.getRequiredSkills()) {
                skills.append("\n§o").append(UtilLib.translate(skill.getUnlocalizedName())).append("§r ");
            }
            final String skillText = UtilLib.translateFormatted("gui.vampirism.hunter_weapon_table.skill", skills.toString());
            fontRendererObj.func_78279_b(skillText, guiLeft + 40, y, 110, Color.gray.getRGB());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void drawExtras(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        guiBase.func_146283_a((List)this.tooltips, mouseX, mouseY);
        this.tooltips.clear();
    }
    
    @SideOnly(Side.CLIENT)
    protected void drawStack(ItemStack stack, final int index, final int stackX, final int stackY, final int mouseX, final int mouseY) {
        if (!stack.func_190926_b()) {
            if (stack.func_77952_i() == 32767) {
                final NonNullList<ItemStack> subItems = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                stack.func_77973_b().func_150895_a(stack.func_77973_b().func_77640_w(), (NonNullList)subItems);
                stack = (ItemStack)subItems.get(this.getRandomizedCycle(index, subItems.size()));
            }
            GuiHelper.drawItemStack(stack, stackX, stackY);
            if (GuiHelper.isMouseBetween(mouseX, mouseY, stackX, stackY, 15, 15)) {
                this.tooltips = GuiHelper.getTooltip(stack);
            }
        }
    }
    
    protected int getRandomizedCycle(final int index, final int max) {
        this.rand.setSeed(index);
        return (index + this.rand.nextInt(max) + this.cycleIdx) % max;
    }
    
    protected String getRecipeName() {
        return UtilLib.translate("text.shaped.crafting");
    }
}
