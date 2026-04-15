// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.alchemyArray;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;

public class AlchemyCircleRenderer
{
    public final ResourceLocation arrayResource;
    public float offsetFromFace;
    
    public AlchemyCircleRenderer() {
        this(new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/SightSigil.png"));
    }
    
    public AlchemyCircleRenderer(final ResourceLocation arrayResource) {
        this.offsetFromFace = -0.9f;
        this.arrayResource = arrayResource;
    }
    
    public float getRotation(final float craftTime) {
        final float offset = 2.0f;
        if (craftTime >= offset) {
            final float modifier = (float)Math.pow(craftTime - offset, 1.5);
            return modifier * 1.0f;
        }
        return 0.0f;
    }
    
    public float getSecondaryRotation(final float craftTime) {
        final float offset = 50.0f;
        if (craftTime >= offset) {
            final float modifier = (float)Math.pow(craftTime - offset, 1.7);
            return modifier * 0.5f;
        }
        return 0.0f;
    }
    
    public float getSizeModifier(final float craftTime) {
        if (craftTime >= 150.0f && craftTime <= 250.0f) {
            return (200.0f - craftTime) / 50.0f;
        }
        return 1.0f;
    }
    
    public float getVerticalOffset(final float craftTime) {
        if (craftTime < 5.0f) {
            return 0.0f;
        }
        if (craftTime <= 40.0f) {
            return (float)(-0.4 * Math.pow((craftTime - 5.0f) / 35.0f, 3.0));
        }
        return -0.4f;
    }
    
    public void renderAt(final TileEntity tile, final double x, final double y, final double z, final float craftTime) {
        if (!(tile instanceof TileAlchemyArray)) {
            return;
        }
        final TileAlchemyArray tileArray = (TileAlchemyArray)tile;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder wr = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        final float rot = this.getRotation(craftTime);
        final float secondaryRot = this.getSecondaryRotation(craftTime);
        final float size = 1.0f * this.getSizeModifier(craftTime);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.arrayResource);
        GlStateManager.func_179129_p();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 1);
        GlStateManager.func_179137_b(x, y, z);
        final EnumFacing sideHit = EnumFacing.UP;
        final EnumFacing rotation = tileArray.getRotation();
        GlStateManager.func_179109_b(sideHit.func_82601_c() * this.offsetFromFace, sideHit.func_96559_d() * this.offsetFromFace, sideHit.func_82599_e() * this.offsetFromFace);
        switch (sideHit) {
            case DOWN: {
                GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
            }
            case SOUTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-1.0f, 0.0f, -1.0f);
                break;
            }
            case UP: {
                GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.5f, 0.5f, this.getVerticalOffset(craftTime));
        GlStateManager.func_179114_b(rotation.func_185119_l() + 180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(rot, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(secondaryRot, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(secondaryRot * 0.45812f, 0.0f, 0.0f, 1.0f);
        final double var31 = 0.0;
        final double var32 = 1.0;
        final double var33 = 0.0;
        final double var34 = 1.0;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        wr.func_181662_b((double)(size / 2.0f), (double)(size / 2.0f), 0.0).func_187315_a(var32, var34).func_181675_d();
        wr.func_181662_b((double)(size / 2.0f), (double)(-size / 2.0f), 0.0).func_187315_a(var32, var33).func_181675_d();
        wr.func_181662_b((double)(-size / 2.0f), (double)(-size / 2.0f), 0.0).func_187315_a(var31, var33).func_181675_d();
        wr.func_181662_b((double)(-size / 2.0f), (double)(size / 2.0f), 0.0).func_187315_a(var31, var34).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
    }
}
