// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.corporea;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.item.Item;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.ParticleDigging;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.StorageVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.WorldServer;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.block.tile.corporea.TileCorporeaIndex;
import vazkii.botania.common.block.tile.corporea.TileCorporeaBase;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockCorporeaIndex extends BlockCorporeaBase implements ILexiconable
{
    public BlockCorporeaIndex() {
        super(Material.field_151573_f, "corporeaIndex");
        this.func_149711_c(5.5f);
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    @Nonnull
    public TileCorporeaBase createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCorporeaIndex();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.corporeaIndex;
    }
    
    public boolean addLandingEffects(final IBlockState state, final WorldServer world, final BlockPos blockPosition, final IBlockState iblockstate, final EntityLivingBase entity, final int numberOfParticles) {
        final float f = (float)MathHelper.func_76123_f(entity.field_70143_R - 3.0f);
        double d0 = Math.min(0.2f + f / 15.0f, 10.0f);
        if (d0 > 2.5) {
            d0 = 2.5;
        }
        final int i = (int)(150.0 * d0);
        world.func_175739_a(EnumParticleTypes.BLOCK_DUST, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, i, 0.0, 0.0, 0.0, 0.15000000596046448, new int[] { Block.func_176210_f(ModBlocks.storage.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.STORAGE_VARIANT, (Comparable)StorageVariant.ELEMENTIUM)) });
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean addDestroyEffects(final World world, final BlockPos pos, final ParticleManager effectRenderer) {
        if (world.func_180495_p(pos).func_177230_c() == this) {
            final int i = 4;
            final ParticleDigging.Factory factory = new ParticleDigging.Factory();
            for (int j = 0; j < i; ++j) {
                for (int k = 0; k < i; ++k) {
                    for (int l = 0; l < i; ++l) {
                        final double d0 = pos.func_177958_n() + (j + 0.5) / i;
                        final double d2 = pos.func_177956_o() + (k + 0.5) / i;
                        final double d3 = pos.func_177952_p() + (l + 0.5) / i;
                        effectRenderer.func_78873_a(factory.func_178902_a(-1, world, d0, d2, d3, d0 - pos.func_177958_n() - 0.5, d2 - pos.func_177956_o() - 0.5, d3 - pos.func_177952_p() - 0.5, new int[] { Block.func_176210_f(ModBlocks.storage.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.STORAGE_VARIANT, (Comparable)StorageVariant.ELEMENTIUM)) }));
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerCustomItemblock(this, "corporea_index");
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a((Block)this), 0, (Class)TileCorporeaIndex.class);
    }
}
