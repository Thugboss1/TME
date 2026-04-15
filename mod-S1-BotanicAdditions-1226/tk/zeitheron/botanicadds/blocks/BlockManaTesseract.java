// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks;

import tk.zeitheron.botanicadds.init.LexiconBA;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import com.zeitheron.hammercore.net.IPacket;
import tk.zeitheron.botanicadds.utils.ILastManaAknowledgedTile;
import tk.zeitheron.botanicadds.net.PacketSendLKMana;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.material.Material;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.wand.IWandHUD;
import tk.zeitheron.botanicadds.blocks.tiles.TileManaTesseract;
import com.zeitheron.hammercore.internal.blocks.base.BlockTileHC;

public class BlockManaTesseract extends BlockTileHC<TileManaTesseract> implements IWandHUD, IWandable, ILexiconable
{
    public BlockManaTesseract() {
        super(Material.field_151576_e, (Class)TileManaTesseract.class, "mana_tesseract");
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_190948_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77942_o()) {
            tooltip.add("Channel: " + Integer.toString(stack.func_77978_p().func_74762_e("Channel"), 36));
        }
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        TileManaTesseract tess = (TileManaTesseract)WorldUtil.cast((Object)worldIn.func_175625_s(pos), (Class)TileManaTesseract.class);
        if (tess == null) {
            worldIn.func_175690_a(pos, (TileEntity)(tess = new TileManaTesseract()));
        }
        tess.setOwner(placer.func_110124_au());
        tess.setLink((stack.func_77942_o() ? stack.func_77978_p() : new NBTTagCompound()).func_74762_e("Channel"));
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        final TileManaTesseract t = (TileManaTesseract)WorldUtil.cast((Object)world.func_175625_s(pos), (Class)TileManaTesseract.class);
        if (t != null) {
            t.renderHUD(mc, res);
        }
    }
    
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        final TileManaTesseract t = (TileManaTesseract)WorldUtil.cast((Object)world.func_175625_s(pos), (Class)TileManaTesseract.class);
        if (t != null && player instanceof EntityPlayerMP && player.func_70613_aW()) {
            HCNet.INSTANCE.sendTo((IPacket)new PacketSendLKMana(t), (EntityPlayerMP)player);
        }
        world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.ding, SoundCategory.PLAYERS, 0.11f, 1.0f);
        return true;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconBA.mana_tesseract;
    }
}
