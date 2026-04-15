// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import java.util.ArrayList;
import java.util.List;
import vazkii.botania.api.lexicon.LexiconRecipeMappings;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.init.Blocks;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.util.ResourceLocation;

public class PageTerrasteel extends PageRecipe
{
    private static final ResourceLocation terrasteelOverlay;
    
    public PageTerrasteel(final String unlocalizedName) {
        super(unlocalizedName);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderRecipe(final IGuiLexiconEntry gui, final int mx, final int my) {
        final Block block1 = ModBlocks.livingrock;
        final Block block2 = Blocks.field_150368_y;
        final Block block3 = ModBlocks.terraPlate;
        GlStateManager.func_179109_b(0.0f, 0.0f, -10.0f);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8, gui.getTop() + 103, new ItemStack(block1), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 + 7, gui.getTop() + 106, new ItemStack(block2), false);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 - 6, gui.getTop() + 106, new ItemStack(block2), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8, gui.getTop() + 110, new ItemStack(block1), false);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 + 14, gui.getTop() + 110, new ItemStack(block1), false);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 - 13, gui.getTop() + 110, new ItemStack(block1), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 - 6, gui.getTop() + 114, new ItemStack(block2), false);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 + 7, gui.getTop() + 114, new ItemStack(block2), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 + 1, gui.getTop() + 117, new ItemStack(block1), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, 5.0f);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8, gui.getTop() + 102, new ItemStack(block3), false);
        GlStateManager.func_179109_b(0.0f, 0.0f, -10.0f);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8, gui.getTop() + 30, new ItemStack(ModItems.manaResource, 1, 4), false);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8, gui.getTop() + 80, new ItemStack(ModItems.manaResource, 1, 0), false);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 - 20, gui.getTop() + 86, new ItemStack(ModItems.manaResource, 1, 1), false);
        this.renderItem(gui, gui.getLeft() + gui.getWidth() / 2 - 8 + 19, gui.getTop() + 86, new ItemStack(ModItems.manaResource, 1, 2), false);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(PageTerrasteel.terrasteelOverlay);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ((GuiScreen)gui).func_73729_b(gui.getLeft(), gui.getTop(), 0, 0, gui.getWidth(), gui.getHeight());
        GlStateManager.func_179084_k();
    }
    
    @Override
    public void onPageAdded(final LexiconEntry entry, final int index) {
        LexiconRecipeMappings.map(new ItemStack(ModItems.manaResource, 1, 4), entry, index);
    }
    
    @Override
    public List<ItemStack> getDisplayedRecipes() {
        final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
        list.add(new ItemStack(ModItems.manaResource, 1, 4));
        return list;
    }
    
    static {
        terrasteelOverlay = new ResourceLocation("botania:textures/gui/terrasteelOverlay.png");
    }
}
