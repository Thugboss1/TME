// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemSword;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemBlock;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.api.wrapper.ItemStackWrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderLiving;

public class LayerBackItem extends LayerInterface
{
    public LayerBackItem(final RenderLiving render) {
        super(render);
    }
    
    @Override
    public void render(final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final ItemStack itemstack = ItemStackWrapper.MCItem(this.npc.inventory.getRightHand());
        if (NoppesUtilServer.IsItemStackNull(itemstack) || this.npc.isAttacking()) {
            return;
        }
        final Item item = itemstack.func_77973_b();
        if (item instanceof ItemBlock) {
            return;
        }
        this.model.field_78115_e.func_78794_c(par7);
        GlStateManager.func_179137_b(0.0, 0.36, 0.14);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        if (item instanceof ItemSword) {
            GlStateManager.func_179114_b(180.0f, -1.0f, 0.0f, 0.0f);
        }
        final IBakedModel model = minecraft.func_175599_af().func_175037_a().func_178089_a(itemstack);
        final ItemTransformVec3f p_175034_1_ = model.func_177552_f().field_188037_l;
        GlStateManager.func_179152_a(p_175034_1_.field_178363_d.x + ItemCameraTransforms.field_181696_h, p_175034_1_.field_178363_d.y + ItemCameraTransforms.field_181697_i, p_175034_1_.field_178363_d.z + ItemCameraTransforms.field_181698_j);
        minecraft.func_175597_ag().func_178099_a((EntityLivingBase)this.npc, itemstack, ItemCameraTransforms.TransformType.NONE);
    }
    
    @Override
    public void rotate(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6) {
    }
}
