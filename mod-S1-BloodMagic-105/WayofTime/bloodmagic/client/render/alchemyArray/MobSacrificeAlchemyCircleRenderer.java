// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.alchemyArray;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import WayofTime.bloodmagic.alchemyArray.AlchemyCircleRenderer;

public class MobSacrificeAlchemyCircleRenderer extends AlchemyCircleRenderer
{
    private ResourceLocation bottomArrayResource;
    private ResourceLocation mobSacrificeSwirlResource;
    
    public MobSacrificeAlchemyCircleRenderer(final ResourceLocation location) {
        super(location);
        this.bottomArrayResource = new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/MovementArray.png");
        this.mobSacrificeSwirlResource = new ResourceLocation("bloodmagic", "textures/models/mobsacrificeswirl.png");
    }
    
    public MobSacrificeAlchemyCircleRenderer() {
        this(new ResourceLocation("bloodmagic", "textures/models/AlchemyArrays/mobsacrifice.png"));
    }
    
    @Override
    public float getSizeModifier(final float craftTime) {
        if (craftTime < 40.0f) {
            return 0.0f;
        }
        if (craftTime > 40.0f && craftTime < 100.0f) {
            return (craftTime - 40.0f) / 60.0f;
        }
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
        final TileAlchemyArray tileArray = (TileAlchemyArray)tile;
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
        final double topHeightOffset = 0.0;
        final double middleHeightOffset = 0.0;
        final double bottomHeightOffset = 0.0;
        final BlockPos pos = tileArray.func_174877_v();
        final World world = tileArray.func_145831_w();
        for (int i = 1; i <= 3; ++i) {
            GlStateManager.func_179094_E();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(this.bottomArrayResource);
            this.translateAndRotateFloatingArray(tessellator, wr, size, rot, craftTime, i);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.arrayResource);
        this.renderStandardCircle(tessellator, wr, 3.0);
        GlStateManager.func_179121_F();
        float swirlSize = 3.0f;
        if (craftTime <= 40.0f) {
            swirlSize = 0.0f;
        }
        else if (craftTime <= 100.0f) {
            swirlSize = 3.0f * (craftTime - 40.0f) / 60.0f;
        }
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.mobSacrificeSwirlResource);
        GlStateManager.func_179137_b(0.0, 0.0, 0.1);
        GlStateManager.func_179114_b(rot / 3.0f, 0.0f, 0.0f, 1.0f);
        this.renderStandardCircle(tessellator, wr, swirlSize);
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
    
    private void translateAndRotateFloatingArray(final Tessellator tessellator, final BufferBuilder builder, final double size, final float rotation, final float craftTime, final int circle) {
        final double verticalOffset = 2.0;
        float primaryRotation = 0.0f;
        float secondaryRotation = 0.0f;
        if (craftTime >= 40.0f) {
            primaryRotation = (craftTime - 40.0f) * 4.0f;
            secondaryRotation = (craftTime - 40.0f) * 2.0f;
        }
        float translationOffset = 1.0f;
        if (craftTime < 80.0f) {
            translationOffset = 0.0f;
        }
        else if (craftTime < 140.0f) {
            translationOffset = (craftTime - 80.0f) / 60.0f;
        }
        switch (circle) {
            case 1: {
                GlStateManager.func_179137_b(0.0, 0.0, -verticalOffset);
                GlStateManager.func_179114_b(rotation / 200.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(rotation / 10.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179137_b(1.7 * translationOffset, 0.0, 0.0);
                break;
            }
            case 2: {
                GlStateManager.func_179137_b(0.0, 0.0, -verticalOffset);
                GlStateManager.func_179114_b(rotation / 150.0f + 120.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(120.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(-rotation / 10.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179137_b(1.2 * translationOffset, 0.0, 0.0);
                break;
            }
            case 3: {
                GlStateManager.func_179137_b(0.0, 0.0, -verticalOffset);
                GlStateManager.func_179114_b(rotation / 100.0f + 284.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(240.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(-rotation / 7.0f + 180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(2.0f * translationOffset, 0.0f, 0.0f);
                break;
            }
        }
        GlStateManager.func_179114_b(primaryRotation, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(secondaryRotation, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(secondaryRotation * 0.41831f, 0.0f, 0.0f, 1.0f);
        this.renderStandardCircle(tessellator, builder, size);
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
