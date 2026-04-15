// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.opengl.ARBShaderObjects;
import vazkii.botania.client.core.helper.ShaderHelper;
import org.lwjgl.opengl.GL11;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import vazkii.botania.common.item.ItemAstrolabe;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class AstrolabePreviewHandler
{
    @SubscribeEvent
    public static void onWorldRenderLast(final RenderWorldLastEvent event) {
        final World world = (World)Minecraft.func_71410_x().field_71441_e;
        final List<EntityPlayer> playerEntities = world.field_73010_i;
        for (final EntityPlayer player : playerEntities) {
            ItemStack currentStack = player.func_184614_ca();
            if (currentStack.func_190926_b() || !(currentStack.func_77973_b() instanceof ItemAstrolabe)) {
                currentStack = player.func_184592_cb();
            }
            if (!currentStack.func_190926_b() && currentStack.func_77973_b() instanceof ItemAstrolabe) {
                final Block block = ItemAstrolabe.getBlock(currentStack);
                if (block == Blocks.field_150350_a) {
                    continue;
                }
                renderPlayerLook(player, currentStack);
            }
        }
    }
    
    private static void renderPlayerLook(final EntityPlayer player, final ItemStack stack) {
        final List<BlockPos> coords = ItemAstrolabe.getBlocksToPlace(stack, player);
        if (ItemAstrolabe.hasBlocks(stack, player, coords)) {
            final Block block = ItemAstrolabe.getBlock(stack);
            final int meta = ItemAstrolabe.getBlockMeta(stack);
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            ShaderHelper.useShader(ShaderHelper.alpha, shader -> {
                final int alpha = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"alpha");
                ARBShaderObjects.glUniform1fARB(alpha, 0.4f);
                return;
            });
            for (final BlockPos coord : coords) {
                renderBlockAt(block, meta, coord);
            }
            ShaderHelper.releaseShader();
            GL11.glPopMatrix();
        }
    }
    
    private static void renderBlockAt(final Block block, final int meta, final BlockPos pos) {
        final IBlockState state = block.func_176203_a(meta);
        final double renderPosX = Minecraft.func_71410_x().func_175598_ae().field_78725_b;
        final double renderPosY = Minecraft.func_71410_x().func_175598_ae().field_78726_c;
        final double renderPosZ = Minecraft.func_71410_x().func_175598_ae().field_78723_d;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(-renderPosX, -renderPosY, -renderPosZ);
        GlStateManager.func_179097_i();
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final BlockRendererDispatcher brd = Minecraft.func_71410_x().func_175602_ab();
        GlStateManager.func_179109_b((float)pos.func_177958_n(), (float)pos.func_177956_o(), (float)(pos.func_177952_p() + 1));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        brd.func_175016_a(state, 1.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
    }
}
