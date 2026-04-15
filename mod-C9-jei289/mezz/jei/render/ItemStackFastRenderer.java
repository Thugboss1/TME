// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.render;

import net.minecraft.item.Item;
import net.minecraft.client.gui.FontRenderer;
import java.awt.Rectangle;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.RenderItem;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.GlStateManager;
import mezz.jei.config.Config;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import mezz.jei.util.ErrorUtil;
import mezz.jei.gui.ingredients.IIngredientListElement;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;

public class ItemStackFastRenderer extends IngredientRenderer<ItemStack>
{
    private static final ResourceLocation RES_ITEM_GLINT;
    
    public ItemStackFastRenderer(final IIngredientListElement<ItemStack> itemStackElement) {
        super(itemStackElement);
    }
    
    public void renderItemAndEffectIntoGUI() {
        try {
            this.uncheckedRenderItemAndEffectIntoGUI();
        }
        catch (final RuntimeException | LinkageError e) {
            throw ErrorUtil.createRenderIngredientException(e, this.element.getIngredient());
        }
    }
    
    private IBakedModel getBakedModel() {
        final ItemModelMesher itemModelMesher = Minecraft.func_71410_x().func_175599_af().func_175037_a();
        final ItemStack itemStack = (ItemStack)this.element.getIngredient();
        final IBakedModel bakedModel = itemModelMesher.func_178089_a(itemStack);
        return bakedModel.func_188617_f().handleItemState(bakedModel, itemStack, (World)null, (EntityLivingBase)null);
    }
    
    private void uncheckedRenderItemAndEffectIntoGUI() {
        if (Config.isEditModeEnabled()) {
            IngredientRenderer.renderEditMode((IIngredientListElement<Object>)this.element, this.area, this.padding);
            GlStateManager.func_179147_l();
        }
        final ItemStack itemStack = (ItemStack)this.element.getIngredient();
        IBakedModel bakedModel = this.getBakedModel();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(this.area.x + this.padding + 8.0f, this.area.y + this.padding + 8.0f, 150.0f);
        GlStateManager.func_179152_a(16.0f, -16.0f, 16.0f);
        bakedModel = ForgeHooksClient.handleCameraTransforms(bakedModel, ItemCameraTransforms.TransformType.GUI, false);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        final Minecraft minecraft = Minecraft.func_71410_x();
        final RenderItem renderItem = minecraft.func_175599_af();
        renderItem.func_191961_a(bakedModel, itemStack);
        if (itemStack.func_77962_s()) {
            this.renderEffect(bakedModel);
        }
        GlStateManager.func_179121_F();
    }
    
    protected void renderEffect(final IBakedModel model) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final TextureManager textureManager = minecraft.func_110434_K();
        final RenderItem renderItem = minecraft.func_175599_af();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179143_c(514);
        GlStateManager.func_179112_b(768, 1);
        textureManager.func_110577_a(ItemStackFastRenderer.RES_ITEM_GLINT);
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(8.0f, 8.0f, 8.0f);
        final float f = Minecraft.func_71386_F() % 3000L / 3000.0f / 8.0f;
        GlStateManager.func_179109_b(f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-50.0f, 0.0f, 0.0f, 1.0f);
        renderItem.func_191965_a(model, -8372020);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(8.0f, 8.0f, 8.0f);
        final float f2 = Minecraft.func_71386_F() % 4873L / 4873.0f / 8.0f;
        GlStateManager.func_179109_b(-f2, 0.0f, 0.0f);
        GlStateManager.func_179114_b(10.0f, 0.0f, 0.0f, 1.0f);
        renderItem.func_191965_a(model, -8372020);
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179132_a(true);
        textureManager.func_110577_a(TextureMap.field_110575_b);
    }
    
    public void renderOverlay() {
        final ItemStack itemStack = (ItemStack)this.element.getIngredient();
        try {
            this.renderOverlay(itemStack, this.area, this.padding);
        }
        catch (final RuntimeException | LinkageError e) {
            throw ErrorUtil.createRenderIngredientException(e, this.element.getIngredient());
        }
    }
    
    private void renderOverlay(final ItemStack itemStack, final Rectangle area, final int padding) {
        final FontRenderer font = getFontRenderer(itemStack);
        final RenderItem renderItem = Minecraft.func_71410_x().func_175599_af();
        renderItem.func_180453_a(font, itemStack, area.x + padding, area.y + padding, (String)null);
    }
    
    public static FontRenderer getFontRenderer(final ItemStack itemStack) {
        final Item item = itemStack.func_77973_b();
        FontRenderer fontRenderer = item.getFontRenderer(itemStack);
        if (fontRenderer == null) {
            fontRenderer = Minecraft.func_71410_x().field_71466_p;
        }
        return fontRenderer;
    }
    
    static {
        RES_ITEM_GLINT = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    }
}
