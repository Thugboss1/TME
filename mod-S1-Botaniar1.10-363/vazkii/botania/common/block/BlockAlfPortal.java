// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldServer;
import vazkii.botania.common.advancements.AlfPortalTrigger;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.block.tile.TileAlfPortal;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.AlfPortalState;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;

public class BlockAlfPortal extends BlockMod implements IWandable, ILexiconable
{
    public BlockAlfPortal() {
        super(Material.field_151575_d, "alfheimPortal");
        this.func_149711_c(10.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.ALFPORTAL_STATE, (Comparable)AlfPortalState.OFF));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.ALFPORTAL_STATE });
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta > AlfPortalState.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ALFPORTAL_STATE, (Comparable)AlfPortalState.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((AlfPortalState)state.func_177229_b((IProperty)BotaniaStateProps.ALFPORTAL_STATE)).ordinal();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileAlfPortal();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.alfhomancyIntro;
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        final boolean did = ((TileAlfPortal)world.func_175625_s(pos)).onWanded();
        if (!world.field_72995_K && did && player instanceof EntityPlayerMP) {
            AlfPortalTrigger.INSTANCE.trigger((EntityPlayerMP)player, (WorldServer)world, pos, stack);
        }
        return did;
    }
    
    public int getLightValue(@Nonnull final IBlockState state, final IBlockAccess world, @Nonnull final BlockPos pos) {
        if (world.func_180495_p(pos).func_177230_c() != this) {
            return world.func_180495_p(pos).getLightValue(world, pos);
        }
        return (state.func_177229_b((IProperty)BotaniaStateProps.ALFPORTAL_STATE) != AlfPortalState.OFF) ? 15 : 0;
    }
}
