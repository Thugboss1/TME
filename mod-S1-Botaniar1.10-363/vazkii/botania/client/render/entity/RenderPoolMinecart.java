// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.entity;

import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.client.core.handler.ClientTickHandler;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import vazkii.botania.client.render.tile.RenderTilePool;
import vazkii.botania.api.state.enums.PoolVariant;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.entity.RenderManager;
import vazkii.botania.common.entity.EntityPoolMinecart;
import net.minecraft.client.renderer.entity.RenderMinecart;

public class RenderPoolMinecart extends RenderMinecart<EntityPoolMinecart>
{
    public RenderPoolMinecart(final RenderManager manager) {
        super(manager);
    }
    
    protected void renderCartContents(final EntityPoolMinecart poolCart, final float partialTicks, @Nonnull final IBlockState state) {
        RenderTilePool.forceVariant = PoolVariant.DEFAULT;
        RenderTilePool.forceManaNumber = poolCart.getMana();
        TileEntityRendererDispatcher.field_147556_a.func_147546_a((Class)TilePool.class).func_192841_a((TileEntity)null, poolCart.field_70165_t, poolCart.field_70163_u, poolCart.field_70161_v, ClientTickHandler.partialTicks, -1, 0.0f);
    }
}
