// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import de.teamlapen.vampirism.client.model.ModelVillagerWithArms;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumHandSide;
import de.teamlapen.vampirism.client.render.entities.RenderHunterVillager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.hunter.EntityAggressiveVillager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerHeldItemVillager implements LayerRenderer<EntityAggressiveVillager>
{
    private final RenderHunterVillager renderer;
    
    public LayerHeldItemVillager(final RenderHunterVillager renderer) {
        this.renderer = renderer;
    }
    
    public void doRenderLayer(final EntityAggressiveVillager entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        final boolean flag = entitylivingbaseIn.func_184591_cq() == EnumHandSide.RIGHT;
        final ItemStack itemstack = flag ? entitylivingbaseIn.func_184592_cb() : entitylivingbaseIn.func_184614_ca();
        final ItemStack itemstack2 = flag ? entitylivingbaseIn.func_184614_ca() : entitylivingbaseIn.func_184592_cb();
        if (!itemstack.func_190926_b() || !itemstack2.func_190926_b()) {
            GlStateManager.func_179094_E();
            if (this.renderer.func_177087_b().field_78091_s) {
                final float f = 0.5f;
                GlStateManager.func_179109_b(0.0f, 0.625f, 0.0f);
                GlStateManager.func_179114_b(-20.0f, -1.0f, 0.0f, 0.0f);
                GlStateManager.func_179152_a(f, f, f);
            }
            this.renderHeldItem(entitylivingbaseIn, itemstack2, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND, EnumHandSide.RIGHT);
            this.renderHeldItem(entitylivingbaseIn, itemstack, ItemCameraTransforms.TransformType.THIRD_PERSON_LEFT_HAND, EnumHandSide.LEFT);
            GlStateManager.func_179121_F();
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    private void renderHeldItem(final EntityAggressiveVillager p_188358_1_, final ItemStack stack, final ItemCameraTransforms.TransformType p_188358_3_, final EnumHandSide p_188358_4_) {
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            ((ModelVillagerWithArms)this.renderer.func_177087_b()).postRenderArm(0.0625f, p_188358_4_);
            if (p_188358_1_.func_70093_af()) {
                GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            }
            GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            final boolean flag = p_188358_4_ == EnumHandSide.LEFT;
            GlStateManager.func_179109_b(flag ? -0.0925f : 0.0925f, 0.125f, -0.525f);
            Minecraft.func_71410_x().func_175597_ag().func_187462_a((EntityLivingBase)p_188358_1_, stack, p_188358_3_, flag);
            GlStateManager.func_179121_F();
        }
    }
}
