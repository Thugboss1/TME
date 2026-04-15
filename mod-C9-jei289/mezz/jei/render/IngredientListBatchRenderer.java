// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.render;

import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.RenderHelper;
import javax.annotation.Nullable;
import mezz.jei.input.ClickedIngredient;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.ItemModelMesher;
import mezz.jei.api.ingredients.ISlowRenderItem;
import mezz.jei.util.Log;
import mezz.jei.util.ErrorUtil;
import com.google.common.base.Preconditions;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import mezz.jei.gui.ingredients.IIngredientListElement;
import java.util.ArrayList;
import java.util.List;

public class IngredientListBatchRenderer
{
    private final List<IngredientListSlot> slots;
    private final List<ItemStackFastRenderer> renderItems2d;
    private final List<ItemStackFastRenderer> renderItems3d;
    private final List<IngredientRenderer> renderOther;
    private int blocked;
    
    public IngredientListBatchRenderer() {
        this.slots = new ArrayList<IngredientListSlot>();
        this.renderItems2d = new ArrayList<ItemStackFastRenderer>();
        this.renderItems3d = new ArrayList<ItemStackFastRenderer>();
        this.renderOther = new ArrayList<IngredientRenderer>();
        this.blocked = 0;
    }
    
    public void clear() {
        this.slots.clear();
        this.renderItems2d.clear();
        this.renderItems3d.clear();
        this.renderOther.clear();
        this.blocked = 0;
    }
    
    public int size() {
        return this.slots.size() - this.blocked;
    }
    
    public void add(final IngredientListSlot ingredientListSlot) {
        this.slots.add(ingredientListSlot);
    }
    
    public List<IngredientListSlot> getAllGuiIngredientSlots() {
        return this.slots;
    }
    
    public void set(final int startIndex, final List<IIngredientListElement> ingredientList) {
        this.renderItems2d.clear();
        this.renderItems3d.clear();
        this.renderOther.clear();
        this.blocked = 0;
        int i = startIndex;
        for (final IngredientListSlot ingredientListSlot : this.slots) {
            if (ingredientListSlot.isBlocked()) {
                ingredientListSlot.clear();
                ++this.blocked;
            }
            else {
                if (i >= ingredientList.size()) {
                    ingredientListSlot.clear();
                }
                else {
                    final IIngredientListElement<?> element = ingredientList.get(i);
                    this.set(ingredientListSlot, element);
                }
                ++i;
            }
        }
    }
    
    private <V> void set(final IngredientListSlot ingredientListSlot, final IIngredientListElement<V> element) {
        ingredientListSlot.clear();
        final V ingredient = element.getIngredient();
        if (ingredient instanceof ItemStack) {
            final IIngredientListElement<ItemStack> itemStackElement = (IIngredientListElement<ItemStack>)element;
            final ItemStack itemStack = itemStackElement.getIngredient();
            final ItemModelMesher itemModelMesher = Minecraft.func_71410_x().func_175599_af().func_175037_a();
            IBakedModel bakedModel;
            try {
                bakedModel = itemModelMesher.func_178089_a(itemStack);
                bakedModel = bakedModel.func_188617_f().handleItemState(bakedModel, itemStack, (World)null, (EntityLivingBase)null);
                Preconditions.checkNotNull((Object)bakedModel, (Object)"IBakedModel must not be null.");
            }
            catch (final Throwable throwable) {
                final String stackInfo = ErrorUtil.getItemStackInfo(itemStack);
                Log.get().error("ItemStack crashed getting IBakedModel. {}", (Object)stackInfo, (Object)throwable);
                return;
            }
            if (!bakedModel.func_188618_c() && !(itemStack.func_77973_b() instanceof ISlowRenderItem)) {
                final ItemStackFastRenderer renderer = new ItemStackFastRenderer(itemStackElement);
                ingredientListSlot.setIngredientRenderer(renderer);
                if (bakedModel.func_177556_c()) {
                    this.renderItems3d.add(renderer);
                }
                else {
                    this.renderItems2d.add(renderer);
                }
                return;
            }
        }
        final IngredientRenderer<V> renderer2 = new IngredientRenderer<V>(element);
        ingredientListSlot.setIngredientRenderer(renderer2);
        this.renderOther.add(renderer2);
    }
    
    @Nullable
    public ClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        final IngredientRenderer hovered = this.getHovered(mouseX, mouseY);
        if (hovered != null) {
            final IIngredientListElement element = hovered.getElement();
            return ClickedIngredient.create(element.getIngredient(), hovered.getArea());
        }
        return null;
    }
    
    @Nullable
    public IngredientRenderer getHovered(final int mouseX, final int mouseY) {
        for (final IngredientListSlot slot : this.slots) {
            if (slot.isMouseOver(mouseX, mouseY)) {
                return slot.getIngredientRenderer();
            }
        }
        return null;
    }
    
    public void render(final Minecraft minecraft) {
        RenderHelper.func_74520_c();
        final RenderItem renderItem = minecraft.func_175599_af();
        final TextureManager textureManager = minecraft.func_110434_K();
        final RenderItem renderItem2 = renderItem;
        renderItem2.field_77023_b += 50.0f;
        textureManager.func_110577_a(TextureMap.field_110575_b);
        textureManager.func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        GlStateManager.func_179091_B();
        GlStateManager.func_179141_d();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179145_e();
        for (final ItemStackFastRenderer slot : this.renderItems3d) {
            slot.renderItemAndEffectIntoGUI();
        }
        GlStateManager.func_179140_f();
        for (final ItemStackFastRenderer slot : this.renderItems2d) {
            slot.renderItemAndEffectIntoGUI();
        }
        GlStateManager.func_179118_c();
        GlStateManager.func_179084_k();
        GlStateManager.func_179101_C();
        GlStateManager.func_179140_f();
        textureManager.func_110577_a(TextureMap.field_110575_b);
        textureManager.func_110581_b(TextureMap.field_110575_b).func_174935_a();
        final RenderItem renderItem3 = renderItem;
        renderItem3.field_77023_b -= 50.0f;
        for (final ItemStackFastRenderer slot : this.renderItems3d) {
            slot.renderOverlay();
        }
        for (final ItemStackFastRenderer slot : this.renderItems2d) {
            slot.renderOverlay();
        }
        GlStateManager.func_179140_f();
        for (final IngredientRenderer slot2 : this.renderOther) {
            slot2.renderSlow();
        }
        RenderHelper.func_74518_a();
    }
}
