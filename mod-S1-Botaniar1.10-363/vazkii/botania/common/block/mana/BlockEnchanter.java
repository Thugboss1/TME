// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.mana;

import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import java.util.Random;
import vazkii.botania.common.block.tile.TileEnchanter;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.common.block.BlockMod;

public class BlockEnchanter extends BlockMod implements IWandable, ILexiconable, IWandHUD
{
    public BlockEnchanter() {
        super(Material.field_151576_e, "enchanter");
        this.func_149711_c(3.0f);
        this.func_149752_b(5.0f);
        this.func_149715_a(1.0f);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.ENCHANTER_DIRECTION, (Comparable)EnumFacing.Axis.X));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.ENCHANTER_DIRECTION });
    }
    
    public int func_176201_c(final IBlockState state) {
        switch ((EnumFacing.Axis)state.func_177229_b((IProperty)BotaniaStateProps.ENCHANTER_DIRECTION)) {
            case Z: {
                return 1;
            }
            default: {
                return 0;
            }
        }
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ENCHANTER_DIRECTION, (Comparable)((meta == 1) ? EnumFacing.Axis.Z : EnumFacing.Axis.X));
    }
    
    public boolean registerInCreative() {
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileEnchanter();
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a(Blocks.field_150368_y);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float par7, final float par8, final float par9) {
        final TileEnchanter enchanter = (TileEnchanter)world.func_175625_s(pos);
        final ItemStack stack = player.func_184586_b(hand);
        if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.twigWand) {
            return false;
        }
        final boolean stackEnchantable = !stack.func_190926_b() && stack.func_77973_b() != Items.field_151122_aG && stack.func_77956_u() && stack.func_190916_E() == 1;
        if (enchanter.itemToEnchant.func_190926_b()) {
            if (!stackEnchantable) {
                return false;
            }
            enchanter.itemToEnchant = stack.func_77946_l();
            player.func_184611_a(hand, ItemStack.field_190927_a);
            enchanter.sync();
        }
        else if (enchanter.stage == TileEnchanter.State.IDLE) {
            ItemHandlerHelper.giveItemToPlayer(player, enchanter.itemToEnchant.func_77946_l());
            enchanter.itemToEnchant = ItemStack.field_190927_a;
            enchanter.sync();
        }
        return true;
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileEnchanter enchanter = (TileEnchanter)world.func_175625_s(pos);
        if (!enchanter.itemToEnchant.func_190926_b()) {
            world.func_72838_d((Entity)new EntityItem(world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), enchanter.itemToEnchant));
        }
        world.func_175666_e(pos, state.func_177230_c());
        super.func_180663_b(world, pos, state);
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        ((TileEnchanter)world.func_175625_s(pos)).onWanded(player, stack);
        return true;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.manaEnchanting;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        ((TileEnchanter)world.func_175625_s(pos)).renderHUD(res);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, 0, this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ENCHANTER_DIRECTION, (Comparable)EnumFacing.Axis.X));
    }
}
