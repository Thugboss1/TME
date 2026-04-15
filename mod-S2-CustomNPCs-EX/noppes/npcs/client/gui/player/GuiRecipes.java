// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.player;

import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.controllers.data.RecipeCarpentry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.math.MathHelper;
import noppes.npcs.client.gui.util.GuiButtonNextPage;
import java.util.Collection;
import noppes.npcs.controllers.RecipeController;
import java.util.ArrayList;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import noppes.npcs.client.gui.util.GuiNpcButton;
import noppes.npcs.client.gui.util.GuiNpcLabel;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import noppes.npcs.client.gui.util.GuiNPCInterface;

@SideOnly(Side.CLIENT)
public class GuiRecipes extends GuiNPCInterface
{
    private static final ResourceLocation resource;
    private int page;
    private boolean npcRecipes;
    private GuiNpcLabel label;
    private GuiNpcButton left;
    private GuiNpcButton right;
    private List<IRecipe> recipes;
    
    public GuiRecipes() {
        this.page = 0;
        this.npcRecipes = true;
        this.recipes = new ArrayList<IRecipe>();
        this.ySize = 182;
        this.xSize = 256;
        this.setBackground("recipes.png");
        this.closeOnEsc = true;
        this.recipes.addAll((Collection<? extends IRecipe>)RecipeController.instance.anvilRecipes.values());
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.addLabel(new GuiNpcLabel(0, "Recipe List", this.guiLeft + 5, this.guiTop + 5));
        this.addLabel(this.label = new GuiNpcLabel(1, "", this.guiLeft + 5, this.guiTop + 168));
        this.addButton(this.left = new GuiButtonNextPage(1, this.guiLeft + 150, this.guiTop + 164, true));
        this.addButton(this.right = new GuiButtonNextPage(2, this.guiLeft + 80, this.guiTop + 164, false));
        this.updateButton();
    }
    
    private void updateButton() {
        final GuiNpcButton right = this.right;
        final GuiNpcButton right2 = this.right;
        final boolean b = this.page > 0;
        right2.field_146124_l = b;
        right.field_146125_m = b;
        final GuiNpcButton left = this.left;
        final GuiNpcButton left2 = this.left;
        final boolean b2 = this.page + 1 < MathHelper.func_76123_f(this.recipes.size() / 4.0f);
        left2.field_146124_l = b2;
        left.field_146125_m = b2;
    }
    
    @Override
    protected void func_146284_a(final GuiButton button) {
        if (!button.field_146124_l) {
            return;
        }
        if (button == this.right) {
            --this.page;
        }
        if (button == this.left) {
            ++this.page;
        }
        this.updateButton();
    }
    
    @Override
    public void func_73863_a(final int xMouse, final int yMouse, final float f) {
        super.func_73863_a(xMouse, yMouse, f);
        this.field_146297_k.field_71446_o.func_110577_a(GuiRecipes.resource);
        this.label.label = this.page + 1 + "/" + MathHelper.func_76123_f(this.recipes.size() / 4.0f);
        this.label.x = this.guiLeft + (256 - Minecraft.func_71410_x().field_71466_p.func_78256_a(this.label.label)) / 2;
        for (int i = 0; i < 4; ++i) {
            final int index = i + this.page * 4;
            if (index >= this.recipes.size()) {
                break;
            }
            final IRecipe irecipe = this.recipes.get(index);
            if (!irecipe.func_77571_b().func_190926_b()) {
                int x = this.guiLeft + 5 + i / 2 * 126;
                int y = this.guiTop + 15 + i % 2 * 76;
                this.drawItem(irecipe.func_77571_b(), x + 98, y + 28, xMouse, yMouse);
                if (irecipe instanceof RecipeCarpentry) {
                    final RecipeCarpentry recipe = (RecipeCarpentry)irecipe;
                    x += (72 - recipe.field_77576_b * 18) / 2;
                    y += (72 - recipe.field_77577_c * 18) / 2;
                    for (int j = 0; j < recipe.field_77576_b; ++j) {
                        for (int k = 0; k < recipe.field_77577_c; ++k) {
                            this.field_146297_k.field_71446_o.func_110577_a(GuiRecipes.resource);
                            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                            this.func_73729_b(x + j * 18, y + k * 18, 0, 0, 18, 18);
                            final ItemStack item = recipe.getCraftingItem(j + k * recipe.field_77576_b);
                            if (!item.func_190926_b()) {
                                this.drawItem(item, x + j * 18 + 1, y + k * 18 + 1, xMouse, yMouse);
                            }
                        }
                    }
                }
            }
        }
        for (int i = 0; i < 4; ++i) {
            final int index = i + this.page * 4;
            if (index >= this.recipes.size()) {
                break;
            }
            final IRecipe irecipe = this.recipes.get(index);
            if (irecipe instanceof RecipeCarpentry) {
                final RecipeCarpentry recipe2 = (RecipeCarpentry)irecipe;
                if (!recipe2.func_77571_b().func_190926_b()) {
                    int x2 = this.guiLeft + 5 + i / 2 * 126;
                    int y2 = this.guiTop + 15 + i % 2 * 76;
                    this.drawOverlay(recipe2.func_77571_b(), x2 + 98, y2 + 22, xMouse, yMouse);
                    x2 += (72 - recipe2.field_77576_b * 18) / 2;
                    y2 += (72 - recipe2.field_77577_c * 18) / 2;
                    for (int j = 0; j < recipe2.field_77576_b; ++j) {
                        for (int k = 0; k < recipe2.field_77577_c; ++k) {
                            final ItemStack item = recipe2.getCraftingItem(j + k * recipe2.field_77576_b);
                            if (!item.func_190926_b()) {
                                this.drawOverlay(item, x2 + j * 18 + 1, y2 + k * 18 + 1, xMouse, yMouse);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void drawItem(final ItemStack item, final int x, final int y, final int xMouse, final int yMouse) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        RenderHelper.func_74520_c();
        this.field_146296_j.field_77023_b = 100.0f;
        this.field_146296_j.func_180450_b(item, x, y);
        this.field_146296_j.func_175030_a(this.field_146289_q, item, x, y);
        this.field_146296_j.field_77023_b = 0.0f;
        RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    private void drawOverlay(final ItemStack item, final int x, final int y, final int xMouse, final int yMouse) {
        if (this.func_146978_c(x - this.guiLeft, y - this.guiTop, 16, 16, xMouse, yMouse)) {
            this.func_146285_a(item, xMouse, yMouse);
        }
    }
    
    protected boolean func_146978_c(final int p_146978_1_, final int p_146978_2_, final int p_146978_3_, final int p_146978_4_, int p_146978_5_, int p_146978_6_) {
        final int k1 = this.guiLeft;
        final int l1 = this.guiTop;
        p_146978_5_ -= k1;
        p_146978_6_ -= l1;
        return p_146978_5_ >= p_146978_1_ - 1 && p_146978_5_ < p_146978_1_ + p_146978_3_ + 1 && p_146978_6_ >= p_146978_2_ - 1 && p_146978_6_ < p_146978_2_ + p_146978_4_ + 1;
    }
    
    @Override
    public void save() {
    }
    
    static {
        resource = new ResourceLocation("customnpcs", "textures/gui/slot.png");
    }
}
