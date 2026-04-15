// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.renderer.OpenGlHelper;
import vazkii.botania.api.item.IAvatarTile;
import vazkii.botania.api.item.IAvatarWieldable;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nullable;
import vazkii.botania.client.model.ModelAvatar;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.TileAvatar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileAvatar extends TileEntitySpecialRenderer<TileAvatar>
{
    private static final float[] ROTATIONS;
    private static final ResourceLocation texture;
    private static final ModelAvatar model;
    
    public void render(@Nullable final TileAvatar avatar, final double d0, final double d1, final double d2, final float pticks, final int digProgress, final float unused) {
        if (avatar != null && (!avatar.func_145831_w().func_175668_a(avatar.func_174877_v(), false) || avatar.func_145831_w().func_180495_p(avatar.func_174877_v()).func_177230_c() != ModBlocks.avatar)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderTileAvatar.texture);
        final EnumFacing facing = (EnumFacing)((avatar != null && avatar.func_145831_w() != null) ? avatar.func_145831_w().func_180495_p(avatar.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.CARDINALS) : EnumFacing.SOUTH);
        GlStateManager.func_179109_b(0.5f, 1.6f, 0.5f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179114_b(RenderTileAvatar.ROTATIONS[Math.max(Math.min(RenderTileAvatar.ROTATIONS.length - 1, facing.func_176745_a() - 2), 0)], 0.0f, 1.0f, 0.0f);
        RenderTileAvatar.model.render();
        if (avatar == null) {
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
            GlStateManager.func_179091_B();
            GlStateManager.func_179121_F();
            return;
        }
        final ItemStack stack = avatar.getItemHandler().getStackInSlot(0);
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            float s = 0.6f;
            GlStateManager.func_179152_a(s, s, s);
            GlStateManager.func_179109_b(-0.5f, 2.0f, -0.25f);
            GlStateManager.func_179114_b(-70.0f, 1.0f, 0.0f, 0.0f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
            GlStateManager.func_179121_F();
            final IAvatarWieldable wieldable = (IAvatarWieldable)stack.func_77973_b();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(wieldable.getOverlayResource(avatar, stack));
            s = 1.01f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179152_a(s, s, s);
            GlStateManager.func_179109_b(0.0f, -0.01f, 0.0f);
            final int light = 15728880;
            final int lightmapX = light % 65536;
            final int lightmapY = light / 65536;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
            final float alpha = (float)Math.sin(ClientTickHandler.ticksInGame / 20.0) / 2.0f + 0.5f;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha + 0.183f);
            RenderTileAvatar.model.render();
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
    }
    
    static {
        ROTATIONS = new float[] { 180.0f, 0.0f, 90.0f, 270.0f };
        texture = new ResourceLocation("botania:textures/model/avatar.png");
        model = new ModelAvatar();
    }
}
