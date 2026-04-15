// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.gui;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import de.teamlapen.vampirism.inventory.HunterTableContainer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiHunterTable extends GuiContainer
{
    private static final ResourceLocation altarGuiTextures;
    private final HunterTableContainer container;
    
    public GuiHunterTable(final HunterTableContainer inventorySlotsIn) {
        super((Container)inventorySlotsIn);
        this.container = inventorySlotsIn;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float var1, final int var2, final int var3) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiHunterTable.altarGuiTextures);
        final int k = (this.field_146294_l - this.field_146999_f) / 2;
        final int l = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(k, l, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void func_146979_b(final int par1, final int par2) {
        final String string = this.container.getHunterInventory().func_145818_k_() ? this.container.getHunterInventory().func_70005_c_() : I18n.func_135052_a(this.container.getHunterInventory().func_70005_c_(), new Object[0]);
        this.field_146289_q.func_78276_b(string, 8, 6, 4210752);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 94, 4210752);
        String text = null;
        if (!this.container.isLevelValid()) {
            if (!this.container.endVersion && this.container.wearingHat) {
                text = "Wood is pretty boring";
            }
            else {
                text = I18n.func_135052_a("text.vampirism.ritual_level_wrong", new Object[0]);
            }
        }
        else if (!this.container.getMissingItems().func_190926_b()) {
            final ItemStack missing = this.container.getMissingItems();
            final ITextComponent item = (ITextComponent)(missing.func_77973_b().equals(ModItems.pure_blood) ? ModItems.pure_blood.getDisplayName(missing) : new TextComponentTranslation(missing.func_77977_a() + ".name", new Object[0]));
            text = I18n.func_135052_a("text.vampirism.ritual_missing_items", new Object[] { missing.func_190916_E(), item.func_150260_c() });
        }
        if (text != null) {
            this.field_146289_q.func_78279_b(text, 8, 50, this.field_146999_f - 10, 0);
        }
    }
    
    static {
        altarGuiTextures = new ResourceLocation("vampirism", "textures/gui/hunter_table.png");
    }
}
