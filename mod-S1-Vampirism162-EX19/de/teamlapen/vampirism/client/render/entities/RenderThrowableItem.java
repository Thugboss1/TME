// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.EntityThrowableItem;
import net.minecraft.client.renderer.entity.RenderSnowball;

@SideOnly(Side.CLIENT)
public class RenderThrowableItem extends RenderSnowball<EntityThrowableItem>
{
    public RenderThrowableItem(final RenderManager renderManagerIn, final RenderItem itemRendererIn) {
        super(renderManagerIn, Items.field_151126_ay, itemRendererIn);
    }
    
    public ItemStack getStackToRender(final EntityThrowableItem entityIn) {
        final ItemStack stack = entityIn.getItem();
        return stack.func_190926_b() ? new ItemStack(this.field_177084_a) : stack;
    }
}
