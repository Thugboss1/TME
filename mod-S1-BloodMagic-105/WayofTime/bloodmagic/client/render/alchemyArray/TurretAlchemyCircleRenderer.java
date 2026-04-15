// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.alchemyArray;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BufferBuilder;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffect;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffectArrowTurret;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.alchemyArray.AlchemyCircleRenderer;

public class TurretAlchemyCircleRenderer extends AlchemyCircleRenderer
{
    private ResourceLocation bottomArrayResource;
    private ResourceLocation middleArrayResource;
    
    public TurretAlchemyCircleRenderer(final ResourceLocation location) {
        super(location);
        this.bottomArrayResource = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/MovementArray.png");
        this.middleArrayResource = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/SkeletonTurret2.png");
    }
    
    public TurretAlchemyCircleRenderer() {
        this(new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/MovementArray.png"));
    }
    
    @Override
    public float getSizeModifier(final float craftTime) {
        return 1.0f;
    }
    
    @Override
    public float getRotation(final float craftTime) {
        final float offset = 50.0f;
        if (craftTime >= offset) {
            final float modifier = (craftTime - offset) * 5.0f;
            return modifier * 1.0f;
        }
        return 0.0f;
    }
    
    @Override
    public float getSecondaryRotation(final float craftTime) {
        return 0.0f;
    }
    
    @Override
    public void renderAt(final TileEntity tile, final double x, final double y, final double z, final float craftTime) {
        if (!(tile instanceof TileAlchemyArray)) {
            return;
        }
        final float f = 0.0f;
        final TileAlchemyArray tileArray = (TileAlchemyArray)tile;
        final AlchemyArrayEffect effect = tileArray.arrayEffect;
        double pitch = 0.0;
        double yaw = 0.0;
        int arrowTimer = -1;
        if (effect instanceof AlchemyArrayEffectArrowTurret) {
            final AlchemyArrayEffectArrowTurret turretEffect = (AlchemyArrayEffectArrowTurret)effect;
            pitch = (turretEffect.getPitch() - turretEffect.getLastPitch()) * f + turretEffect.getLastPitch();
            yaw = (turretEffect.getYaw() - turretEffect.getLastYaw()) * f + turretEffect.getLastYaw();
            arrowTimer = turretEffect.arrowTimer;
        }
        final double arrowAnimation = arrowTimer + f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder wr = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        final float rot = this.getRotation(craftTime);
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
        GlStateManager.func_179094_E();
        final double topHeightOffset = this.getTopHeightOffset(craftTime, arrowAnimation);
        final double middleHeightOffset = this.getMiddleHeightOffset(craftTime, arrowAnimation);
        final double bottomHeightOffset = this.getBottomHeightOffset(craftTime, arrowAnimation);
        final BlockPos pos = tileArray.func_174877_v();
        final World world = tileArray.func_145831_w();
        GlStateManager.func_179114_b((float)(yaw + 360.0f * this.getStartupPitchYawRatio(craftTime)), 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b((float)((pitch + 90.0) * this.getStartupPitchYawRatio(craftTime)), 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.bottomArrayResource);
        GlStateManager.func_179114_b(-rot, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179137_b(0.0, 0.0, -bottomHeightOffset);
        this.renderStandardCircle(tessellator, wr, size / 2.0f);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.middleArrayResource);
        GlStateManager.func_179114_b(0.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179137_b(0.0, 0.0, -middleHeightOffset);
        this.renderStandardCircle(tessellator, wr, size);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.arrayResource);
        GlStateManager.func_179114_b(rot, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179137_b(0.0, 0.0, -topHeightOffset);
        this.renderStandardCircle(tessellator, wr, size);
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
    }
    
    public float getStartupPitchYawRatio(final float craftTime) {
        if (craftTime <= 80.0f) {
            return 0.0f;
        }
        if (craftTime > 80.0f && craftTime < 140.0f) {
            return (craftTime - 80.0f) / 60.0f;
        }
        return 1.0f;
    }
    
    public double getBottomHeightOffset(final double craftTime, final double arrowAnimation) {
        if (craftTime <= 40.0) {
            return 0.0;
        }
        if (craftTime > 40.0 && craftTime < 100.0) {
            return -0.4 * (craftTime - 40.0) / 60.0;
        }
        if (craftTime >= 100.0 && craftTime < 140.0) {
            return -0.4 * (140.0 - craftTime) / 40.0;
        }
        if (arrowAnimation > 0.0 && arrowAnimation < 45.0) {
            return -0.4 * arrowAnimation / 45.0;
        }
        if (arrowAnimation >= 45.0 && arrowAnimation < 50.0) {
            return -0.4 * (50.0 - arrowAnimation) / 5.0;
        }
        return 0.0;
    }
    
    public double getMiddleHeightOffset(final double craftTime, final double arrowAnimation) {
        if (craftTime <= 40.0) {
            return 0.0;
        }
        if (craftTime > 40.0 && craftTime < 100.0) {
            return 0.1 * (craftTime - 40.0) / 60.0;
        }
        if (craftTime >= 100.0 && craftTime < 140.0) {
            return 0.1 * (140.0 - craftTime) / 40.0;
        }
        if (arrowAnimation > 0.0 && arrowAnimation < 45.0) {
            return 0.1 * arrowAnimation / 45.0;
        }
        if (arrowAnimation >= 45.0 && arrowAnimation < 50.0) {
            return 0.1 * (50.0 - arrowAnimation) / 5.0;
        }
        return 0.0;
    }
    
    public double getTopHeightOffset(final double craftTime, final double arrowAnimation) {
        if (craftTime <= 40.0) {
            return 0.0;
        }
        if (craftTime > 40.0 && craftTime < 100.0) {
            return 0.4 * (craftTime - 40.0) / 60.0;
        }
        if (craftTime >= 100.0 && craftTime < 140.0) {
            return 0.4 * (140.0 - craftTime) / 40.0;
        }
        if (arrowAnimation > 0.0 && arrowAnimation < 45.0) {
            return 0.4 * arrowAnimation / 45.0;
        }
        if (arrowAnimation >= 45.0 && arrowAnimation < 50.0) {
            return 0.4 * (50.0 - arrowAnimation) / 5.0;
        }
        return 0.0;
    }
    
    private void renderStandardCircle(final Tessellator tessellator, final BufferBuilder builder, final double size) {
        final double var31 = 0.0;
        final double var32 = 1.0;
        final double var33 = 0.0;
        final double var34 = 1.0;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        builder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        builder.func_181662_b(size / 2.0, size / 2.0, 0.0).func_187315_a(var32, var34).func_181675_d();
        builder.func_181662_b(size / 2.0, -size / 2.0, 0.0).func_187315_a(var32, var33).func_181675_d();
        builder.func_181662_b(-size / 2.0, -size / 2.0, 0.0).func_187315_a(var31, var33).func_181675_d();
        builder.func_181662_b(-size / 2.0, size / 2.0, 0.0).func_187315_a(var31, var34).func_181675_d();
        tessellator.func_78381_a();
    }
}
