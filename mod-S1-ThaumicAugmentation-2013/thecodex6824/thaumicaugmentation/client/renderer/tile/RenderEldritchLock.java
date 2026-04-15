// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.tile;

import thecodex6824.thaumicaugmentation.common.util.ITARenderHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import thecodex6824.thaumicaugmentation.client.renderer.texture.TATextures;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import thecodex6824.thaumicaugmentation.api.block.property.IEldritchLockType;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.IHorizontallyDirectionalBlock;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import thecodex6824.thaumicaugmentation.common.tile.TileEldritchLock;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderEldritchLock extends TileEntitySpecialRenderer<TileEldritchLock>
{
    public void render(final TileEldritchLock te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        Entity rv = Minecraft.func_71410_x().func_175606_aa();
        if (rv == null) {
            rv = (Entity)Minecraft.func_71410_x().field_71439_g;
        }
        final IBlockState state = te.func_145831_w().func_180495_p(te.func_174877_v());
        final EnumFacing face = (EnumFacing)state.func_177229_b((IProperty)IHorizontallyDirectionalBlock.DIRECTION);
        final IEldritchLockType.LockType type = (IEldritchLockType.LockType)(state.func_177227_a().contains(IEldritchLockType.LOCK_TYPE) ? state.func_177229_b((IProperty)IEldritchLockType.LOCK_TYPE) : IEldritchLockType.LockType.BOSS);
        final ITARenderHelper renderer = ThaumicAugmentation.proxy.getRenderHelper();
        this.func_147499_a(TATextures.ELDRITCH_CUBE);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        RenderHelper.func_74518_a();
        for (int angle = 0; angle < 4; ++angle) {
            EnumFacing lightFace = null;
            switch (angle) {
                case 0: {
                    lightFace = EnumFacing.UP;
                    break;
                }
                case 1: {
                    lightFace = face.func_176735_f();
                    break;
                }
                case 2: {
                    lightFace = EnumFacing.DOWN;
                    break;
                }
                case 3: {
                    lightFace = face.func_176746_e();
                    break;
                }
                default: {
                    lightFace = face;
                    break;
                }
            }
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b((float)(angle * 90), (float)face.func_82601_c(), (float)face.func_96559_d(), (float)face.func_82599_e());
            final int light = te.func_145831_w().func_175626_b(te.func_174877_v().func_177972_a(lightFace), 0);
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)(light % 65536), (float)(light / 65536));
            int limit = 5;
            if (te.getOpenTicks() != Integer.MIN_VALUE) {
                switch (type) {
                    case LABYRINTH: {
                        limit = Math.min(te.getOpenTicks() / 20, 5);
                        break;
                    }
                    case PRISON: {
                        limit = Math.min((te.getOpenTicks() + ((angle == 0 || angle == 2) ? 5 : 15)) / 20, 5);
                        break;
                    }
                    case LIBRARY: {
                        limit = Math.min((te.getOpenTicks() + ((angle == 0 || angle == 2) ? 15 : 5)) / 20, 5);
                        break;
                    }
                    case BOSS: {
                        limit = Math.min((te.getOpenTicks() + angle * 5) / 20, 5);
                        break;
                    }
                }
            }
            for (int i = 1; i < limit; ++i) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(0.0, 0.25 + 0.5 * i, 0.0);
                double wave = Math.sin((rv.field_70173_aa + partialTicks + i * 10.0 + angle * 20.0) / 20.0) * 0.1;
                if (i == 1 || i == 4) {
                    wave = wave / 2.0 + 0.2;
                }
                GlStateManager.func_179139_a(0.5 + wave, 0.5, 0.5 + wave);
                renderer.drawCube(-0.5, 0.5);
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179121_F();
        }
        RenderHelper.func_74519_b();
        GlStateManager.func_179121_F();
    }
}
