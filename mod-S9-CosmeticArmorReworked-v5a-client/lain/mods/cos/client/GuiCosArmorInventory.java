// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import java.io.IOException;
import lain.mods.cos.CosmeticArmorReworked;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import lain.mods.cos.inventory.ContainerCosArmor;
import net.minecraft.client.gui.GuiButton;
import com.google.common.collect.Maps;
import lain.mods.cos.ModConfigs;
import net.minecraft.inventory.Container;
import java.util.Map;
import net.minecraft.client.gui.recipebook.GuiRecipeBook;
import net.minecraft.client.gui.GuiButtonImage;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.recipebook.IRecipeShownListener;
import net.minecraft.client.renderer.InventoryEffectRenderer;

public class GuiCosArmorInventory extends InventoryEffectRenderer implements IRecipeShownListener
{
    public static final ResourceLocation texture;
    public float oldMouseX;
    public float oldMouseY;
    private GuiButtonImage recipeBookButton;
    private final GuiRecipeBook recipeBook;
    private boolean widthTooNarrow;
    private boolean buttonClicked;
    private final Map<Integer, GuiCosArmorToggleButton> toggleButtons;
    
    public GuiCosArmorInventory(final Container container) {
        super(container);
        this.recipeBook = new GuiRecipeBook() {
            private boolean bypass = false;
            
            public boolean func_191878_b() {
                if (this.bypass) {
                    return super.func_191878_b();
                }
                return super.func_191878_b() && !ModConfigs.CosArmorDisableRecipeBook;
            }
            
            public void func_191866_a() {
                final boolean last = this.bypass;
                this.bypass = true;
                super.func_191866_a();
                this.bypass = last;
            }
        };
        this.toggleButtons = Maps.newHashMapWithExpectedSize(4);
        this.field_146291_p = true;
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 10) {
            this.recipeBook.func_193014_a(this.widthTooNarrow, ((ContainerCosArmor)this.field_147002_h).field_75181_e);
            this.recipeBook.func_191866_a();
            this.field_147003_i = this.recipeBook.func_193011_a(this.widthTooNarrow, this.field_146294_l, this.field_146999_f);
            this.recipeBookButton.func_191746_c(this.field_147003_i + 76, this.field_147009_r + 27);
            for (int i = 0; i < 4; ++i) {
                final GuiCosArmorToggleButton t = this.toggleButtons.get(i);
                if (t != null) {
                    t.field_146128_h = this.field_147003_i + 97 + 18 * i;
                    t.field_146129_i = this.field_147009_r + 61;
                }
            }
            this.buttonClicked = true;
        }
    }
    
    protected void func_146976_a(final float p_drawGuiContainerBackgroundLayer_1_, final int p_drawGuiContainerBackgroundLayer_2_, final int p_drawGuiContainerBackgroundLayer_3_) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiCosArmorInventory.texture);
        final int i = this.field_147003_i;
        final int j = this.field_147009_r;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        GuiInventory.func_147046_a(i + 51, j + 75, 30, i + 51 - this.oldMouseX, j + 75 - 50 - this.oldMouseY, (EntityLivingBase)this.field_146297_k.field_71439_g);
    }
    
    protected void func_146979_b(final int p_drawGuiContainerForegroundLayer_1_, final int p_drawGuiContainerForegroundLayer_2_) {
        this.field_146289_q.func_78276_b(I18n.func_135052_a("container.crafting", new Object[0]), 97, 8, 4210752);
    }
    
    public void func_73863_a(final int p_drawScreen_1_, final int p_drawScreen_2_, final float p_drawScreen_3_) {
        this.func_146276_q_();
        this.field_147045_u = !this.recipeBook.func_191878_b();
        if (this.recipeBook.func_191878_b() && this.widthTooNarrow) {
            this.func_146976_a(p_drawScreen_3_, p_drawScreen_1_, p_drawScreen_2_);
            this.recipeBook.func_191861_a(p_drawScreen_1_, p_drawScreen_2_, p_drawScreen_3_);
        }
        else {
            this.recipeBook.func_191861_a(p_drawScreen_1_, p_drawScreen_2_, p_drawScreen_3_);
            super.func_73863_a(p_drawScreen_1_, p_drawScreen_2_, p_drawScreen_3_);
            this.recipeBook.func_191864_a(this.field_147003_i, this.field_147009_r, false, p_drawScreen_3_);
        }
        this.func_191948_b(p_drawScreen_1_, p_drawScreen_2_);
        this.recipeBook.func_191876_c(this.field_147003_i, this.field_147009_r, p_drawScreen_1_, p_drawScreen_2_);
        this.oldMouseX = (float)p_drawScreen_1_;
        this.oldMouseY = (float)p_drawScreen_2_;
    }
    
    public GuiRecipeBook func_194310_f() {
        return this.recipeBook;
    }
    
    protected void func_184098_a(final Slot slotIn, final int slotId, final int mouseButton, final ClickType type) {
        super.func_184098_a(slotIn, slotId, mouseButton, type);
        this.recipeBook.func_191874_a(slotIn);
    }
    
    protected boolean func_193983_c(final int p_193983_1_, final int p_193983_2_, final int p_193983_3_, final int p_193983_4_) {
        final boolean flag = p_193983_1_ < p_193983_3_ || p_193983_2_ < p_193983_4_ || p_193983_1_ >= p_193983_3_ + this.field_146999_f || p_193983_2_ >= p_193983_4_ + this.field_147000_g;
        return this.recipeBook.func_193955_c(p_193983_1_, p_193983_2_, this.field_147003_i, this.field_147009_r, this.field_146999_f, this.field_147000_g) && flag;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        super.func_73866_w_();
        this.widthTooNarrow = (this.field_146294_l < 379);
        this.recipeBook.func_194303_a(this.field_146294_l, this.field_146295_m, this.field_146297_k, this.widthTooNarrow, ((ContainerCosArmor)this.field_147002_h).field_75181_e);
        this.field_147003_i = this.recipeBook.func_193011_a(this.widthTooNarrow, this.field_146294_l, this.field_146999_f);
        this.recipeBookButton = new GuiButtonImage(10, this.field_147003_i + 76, this.field_147009_r + 27, 20, 18, 178, 0, 19, GuiCosArmorInventory.field_147001_a);
        if (!ModConfigs.CosArmorDisableRecipeBook) {
            this.field_146292_n.add(this.recipeBookButton);
        }
        this.toggleButtons.clear();
        if (!ModConfigs.CosArmorToggleButton_Hidden) {
            for (int i = 0; i < 4; ++i) {
                final int j = 3 - i;
                final GuiCosArmorToggleButton t = new GuiCosArmorToggleButton(80 + j, this.field_147003_i + 97 + 18 * i, this.field_147009_r + 61, 5, 5, "");
                t.state = (CosmeticArmorReworked.invMan.getCosArmorInventoryClient(this.field_146297_k.field_71439_g.func_110124_au()).isSkinArmor(j) ? 1 : 0);
                this.field_146292_n.add(t);
                this.toggleButtons.put(i, t);
            }
        }
    }
    
    protected boolean func_146978_c(final int p_isPointInRegion_1_, final int p_isPointInRegion_2_, final int p_isPointInRegion_3_, final int p_isPointInRegion_4_, final int p_isPointInRegion_5_, final int p_isPointInRegion_6_) {
        return (!this.widthTooNarrow || !this.recipeBook.func_191878_b()) && super.func_146978_c(p_isPointInRegion_1_, p_isPointInRegion_2_, p_isPointInRegion_3_, p_isPointInRegion_4_, p_isPointInRegion_5_, p_isPointInRegion_6_);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (!this.recipeBook.func_191859_a(typedChar, keyCode)) {
            if (keyCode == CosmeticArmorReworked.keyHandler.keyOpenCosArmorInventory.func_151463_i()) {
                this.field_146297_k.field_71439_g.func_71053_j();
            }
            else {
                super.func_73869_a(typedChar, keyCode);
            }
        }
    }
    
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        if (!this.recipeBook.func_191862_a(x, y, button) && (!this.widthTooNarrow || this.recipeBook.func_191878_b())) {
            super.func_73864_a(x, y, button);
        }
    }
    
    protected void func_146286_b(final int x, final int y, final int state) {
        if (this.buttonClicked) {
            this.buttonClicked = false;
        }
        else {
            super.func_146286_b(x, y, state);
        }
    }
    
    public void func_146281_b() {
        this.recipeBook.func_191871_c();
        super.func_146281_b();
    }
    
    public void func_192043_J_() {
        this.recipeBook.func_193948_e();
    }
    
    public void func_73876_c() {
        this.recipeBook.func_193957_d();
    }
    
    static {
        texture = new ResourceLocation("cosmeticarmorreworked", "textures/gui/cosarmorinventory.png");
    }
}
