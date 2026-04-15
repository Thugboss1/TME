// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.gadgets.client;

import net.minecraft.client.Minecraft;
import slimeknights.tconstruct.gadgets.TinkerGadgets;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import slimeknights.tconstruct.gadgets.entity.EntityThrowball;
import net.minecraft.client.renderer.entity.RenderSnowball;

public class RenderThrowball extends RenderSnowball<EntityThrowball>
{
    public static final IRenderFactory<EntityThrowball> FACTORY;
    
    public RenderThrowball(final RenderManager renderManagerIn, final Item p_i46137_2_, final RenderItem p_i46137_3_) {
        super(renderManagerIn, p_i46137_2_, p_i46137_3_);
    }
    
    @Nonnull
    public ItemStack getStackToRender(final EntityThrowball entityIn) {
        if (entityIn.type != null) {
            return new ItemStack(this.field_177084_a, 1, entityIn.type.ordinal());
        }
        return ItemStack.field_190927_a;
    }
    
    static {
        FACTORY = (IRenderFactory)new Factory();
    }
    
    private static class Factory implements IRenderFactory<EntityThrowball>
    {
        public Render<? super EntityThrowball> createRenderFor(final RenderManager manager) {
            return (Render<? super EntityThrowball>)new RenderThrowball(manager, (Item)TinkerGadgets.throwball, Minecraft.func_71410_x().func_175599_af());
        }
    }
}
