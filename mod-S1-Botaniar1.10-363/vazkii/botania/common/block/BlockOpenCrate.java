// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.util.EnumFacing;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.core.helper.InventoryHelper;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import vazkii.botania.common.block.tile.TileOpenCrate;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.block.tile.TileCraftCrate;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.ChunkCache;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import vazkii.botania.api.state.enums.CratePattern;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.CrateVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockOpenCrate extends BlockMod implements ILexiconable, IWandable, IWandHUD
{
    public BlockOpenCrate() {
        super(Material.field_151575_d, "openCrate");
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.CRATE_VARIANT, (Comparable)CrateVariant.OPEN).func_177226_a((IProperty)BotaniaStateProps.CRATE_PATTERN, (Comparable)CratePattern.NONE));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.CRATE_VARIANT, (IProperty)BotaniaStateProps.CRATE_PATTERN });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((CrateVariant)state.func_177229_b((IProperty)BotaniaStateProps.CRATE_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= CrateVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.CRATE_VARIANT, (Comparable)CrateVariant.values()[meta]);
    }
    
    @Nonnull
    public IBlockState func_176221_a(@Nonnull IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity te = (world instanceof ChunkCache) ? ((ChunkCache)world).func_190300_a(pos, Chunk.EnumCreateEntityType.CHECK) : world.func_175625_s(pos);
        if (te instanceof TileCraftCrate) {
            final TileCraftCrate tile = (TileCraftCrate)te;
            state = state.func_177226_a((IProperty)BotaniaStateProps.CRATE_PATTERN, (Comparable)CratePattern.values()[tile.pattern + 1]);
        }
        else {
            state = state.func_177226_a((IProperty)BotaniaStateProps.CRATE_PATTERN, (Comparable)CratePattern.NONE);
        }
        return state;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> stacks) {
        for (int i = 0; i < CrateVariant.values().length; ++i) {
            stacks.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        final TileOpenCrate crate = (TileOpenCrate)world.func_175625_s(pos);
        return crate.getSignal();
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        if (!world.field_72995_K) {
            final TileSimpleInventory inv = (TileSimpleInventory)world.func_175625_s(pos);
            InventoryHelper.dropInventory(inv, world, state, pos);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return (state.func_177229_b((IProperty)BotaniaStateProps.CRATE_VARIANT) == CrateVariant.OPEN) ? new TileOpenCrate() : new TileCraftCrate();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return (world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.CRATE_VARIANT) == CrateVariant.OPEN) ? LexiconData.openCrate : LexiconData.craftCrate;
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        final TileOpenCrate crate = (TileOpenCrate)world.func_175625_s(pos);
        return crate.onWanded(world, player, stack);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileCraftCrate) {
            final TileCraftCrate craft = (TileCraftCrate)tile;
            final int width = 52;
            final int height = 52;
            final int xc = res.func_78326_a() / 2 + 20;
            final int yc = res.func_78328_b() / 2 - height / 2;
            Gui.func_73734_a(xc - 6, yc - 6, xc + width + 6, yc + height + 6, 570425344);
            Gui.func_73734_a(xc - 4, yc - 4, xc + width + 4, yc + height + 4, 570425344);
            for (int i = 0; i < 3; ++i) {
                for (int j = 0; j < 3; ++j) {
                    final int index = i * 3 + j;
                    final int xp = xc + j * 18;
                    final int yp = yc + i * 18;
                    boolean enabled = true;
                    if (craft.pattern > -1) {
                        enabled = TileCraftCrate.PATTERNS[craft.pattern][index];
                    }
                    Gui.func_73734_a(xp, yp, xp + 16, yp + 16, enabled ? 587202559 : 587137024);
                    final ItemStack item = craft.getItemHandler().getStackInSlot(index);
                    RenderHelper.func_74520_c();
                    GlStateManager.func_179091_B();
                    mc.func_175599_af().func_180450_b(item, xp, yp);
                    RenderHelper.func_74518_a();
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, 0, this.func_176223_P());
        ModelHandler.registerBlockToState(this, 1, this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.CRATE_VARIANT, (Comparable)CrateVariant.CRAFTY));
    }
}
