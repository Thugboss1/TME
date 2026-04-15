// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.entities;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderWasp extends RenderLiving<EntityWasp>
{
    private static final ResourceLocation waspTextureLocation;
    
    public RenderWasp(final RenderManager renderManager) {
        super(renderManager, (ModelBase)new ModelWasp(), 0.5f);
    }
    
    protected void preRenderCallback(final EntityWasp entity, final float partialTickTime) {
        GL11.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
        GL11.glTranslatef(0.0f, 0.75f, 0.0f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityWasp entity) {
        return RenderWasp.waspTextureLocation;
    }
    
    static {
        waspTextureLocation = new ResourceLocation("biomesoplenty:textures/entity/wasp.png");
    }
}
