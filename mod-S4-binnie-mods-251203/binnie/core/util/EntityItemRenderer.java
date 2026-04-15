// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityItem;

public class EntityItemRenderer
{
    private final EntityItem dummyEntityItem;
    private long lastTick;
    
    public EntityItemRenderer() {
        this.dummyEntityItem = new EntityItem((World)null);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderInWorld(final ItemStack itemStack, final World world, final double x, final double y, final double z) {
        if (!itemStack.func_190926_b() && world != null) {
            this.dummyEntityItem.field_70170_p = world;
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            this.dummyEntityItem.func_92058_a(itemStack);
            if (world.func_82737_E() != this.lastTick) {
                this.lastTick = world.func_82737_E();
                this.dummyEntityItem.func_70071_h_();
            }
            final RenderManager rendermanager = Minecraft.func_71410_x().func_175598_ae();
            rendermanager.func_188391_a((Entity)this.dummyEntityItem, 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
            GlStateManager.func_179121_F();
            this.dummyEntityItem.field_70170_p = null;
        }
    }
}
