// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer.blocks;

import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.world.IBlockAccess;
import noppes.npcs.blocks.BlockNpcDoorInterface;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDoor;
import noppes.npcs.CustomItems;
import noppes.npcs.blocks.tiles.TileDoor;
import net.minecraft.tileentity.TileEntity;
import java.util.Random;

public class BlockDoorRenderer extends BlockRendererInterface
{
    private static Random random;
    
    public void func_192841_a(final TileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final TileDoor tile = (TileDoor)te;
        final IBlockState original = CustomItems.scriptedDoor.func_176203_a(tile.func_145832_p());
        BlockPos lowerPos = tile.func_174877_v();
        if (original.func_177229_b((IProperty)BlockDoor.field_176523_O) == BlockDoor.EnumDoorHalf.UPPER) {
            lowerPos = tile.func_174877_v().func_177977_b();
        }
        final BlockPos upperPos = lowerPos.func_177984_a();
        final TileDoor lowerTile = (TileDoor)this.func_178459_a().func_175625_s(lowerPos);
        final TileDoor upperTile = (TileDoor)this.func_178459_a().func_175625_s(upperPos);
        if (lowerTile == null || upperTile == null) {
            return;
        }
        final IBlockState lowerState = CustomItems.scriptedDoor.func_176203_a(lowerTile.func_145832_p());
        final IBlockState upperState = CustomItems.scriptedDoor.func_176203_a(upperTile.func_145832_p());
        final int meta = BlockNpcDoorInterface.func_176515_e((IBlockAccess)this.func_178459_a(), tile.func_174877_v());
        Block b = lowerTile.blockModel;
        if (this.overrideModel()) {
            b = CustomItems.scriptedDoor;
        }
        IBlockState state = b.func_176203_a(meta);
        state = state.func_177226_a((IProperty)BlockDoor.field_176523_O, original.func_177229_b((IProperty)BlockDoor.field_176523_O));
        state = state.func_177226_a((IProperty)BlockDoor.field_176520_a, lowerState.func_177229_b((IProperty)BlockDoor.field_176520_a));
        state = state.func_177226_a((IProperty)BlockDoor.field_176519_b, lowerState.func_177229_b((IProperty)BlockDoor.field_176519_b));
        state = state.func_177226_a((IProperty)BlockDoor.field_176521_M, upperState.func_177229_b((IProperty)BlockDoor.field_176521_M));
        state = state.func_177226_a((IProperty)BlockDoor.field_176522_N, upperState.func_177229_b((IProperty)BlockDoor.field_176522_N));
        GlStateManager.func_179094_E();
        RenderHelper.func_74519_b();
        GlStateManager.func_179141_d();
        GlStateManager.func_179084_k();
        GlStateManager.func_179137_b(x + 0.5, y, z + 0.5);
        GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        this.renderBlock(tile, b, state);
        GlStateManager.func_179118_c();
        GlStateManager.func_179121_F();
    }
    
    private void renderBlock(final TileDoor tile, final Block b, final IBlockState state) {
        this.func_147499_a(TextureMap.field_110575_b);
        GlStateManager.func_179109_b(-0.5f, 0.0f, 0.5f);
        final BlockRendererDispatcher dispatcher = Minecraft.func_71410_x().func_175602_ab();
        final IBakedModel ibakedmodel = dispatcher.func_175023_a().func_178125_b(state);
        if (ibakedmodel == null) {
            dispatcher.func_175016_a(state, 1.0f);
        }
        else {
            dispatcher.func_175019_b().func_178266_a(ibakedmodel, state, 1.0f, true);
        }
    }
    
    private boolean overrideModel() {
        final ItemStack held = Minecraft.func_71410_x().field_71439_g.func_184614_ca();
        return held != null && (held.func_77973_b() == CustomItems.wand || held.func_77973_b() == CustomItems.scripter || held.func_77973_b() == CustomItems.scriptedDoorTool);
    }
    
    static {
        BlockDoorRenderer.random = new Random();
    }
}
