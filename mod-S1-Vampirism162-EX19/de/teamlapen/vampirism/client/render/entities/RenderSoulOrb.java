// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.EntitySoulOrb;
import net.minecraft.client.renderer.entity.RenderSnowball;

@SideOnly(Side.CLIENT)
public class RenderSoulOrb extends RenderSnowball<EntitySoulOrb>
{
    public RenderSoulOrb(final RenderManager renderManager, final RenderItem renderItem) {
        super(renderManager, Items.field_151126_ay, renderItem);
    }
    
    public ItemStack getStackToRender(final EntitySoulOrb entityIn) {
        final ItemStack stack = entityIn.getSoulItemStack();
        return stack.func_190926_b() ? new ItemStack(this.field_177084_a) : stack;
    }
    
    public boolean shouldRender(final EntitySoulOrb livingEntity, final ICamera camera, final double camX, final double camY, final double camZ) {
        boolean flag = true;
        if (Minecraft.func_71410_x().field_71439_g != null) {
            flag = !livingEntity.func_98034_c((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
        }
        return flag && super.func_177071_a((Entity)livingEntity, camera, camX, camY, camZ);
    }
}
