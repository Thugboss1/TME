// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.block.tile.string.TileRedStringRelay;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.util.ITickable;
import vazkii.botania.api.subtile.ISubTileSlowableContainer;
import vazkii.botania.api.wand.IWandBindable;

public class TileSpecialFlower extends TileMod implements IWandBindable, ISubTileSlowableContainer, ITickable
{
    private static final String TAG_SUBTILE_NAME = "subTileName";
    private static final String TAG_SUBTILE_CMP = "subTileCmp";
    public String subTileName;
    private SubTileEntity subTile;
    
    public TileSpecialFlower() {
        this.subTileName = "";
    }
    
    public SubTileEntity getSubTile() {
        return this.subTile;
    }
    
    public void setSubTile(final String name) {
        this.provideSubTile(this.subTileName = name);
    }
    
    public void setSubTile(final SubTileEntity tile) {
        (this.subTile = tile).setSupertile(this);
    }
    
    private void provideSubTile(final String name) {
        this.subTileName = name;
        final Class<? extends SubTileEntity> tileClass = BotaniaAPI.getSubTileMapping(name);
        try {
            final SubTileEntity tile = (SubTileEntity)tileClass.newInstance();
            this.setSubTile(tile);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void func_73660_a() {
        if (this.subTile != null) {
            this.field_145850_b.field_72984_F.func_76320_a(this.subTileName);
            final TileEntity tileBelow = this.field_145850_b.func_175625_s(this.field_174879_c.func_177977_b());
            if (tileBelow instanceof TileRedStringRelay) {
                final BlockPos coords = ((TileRedStringRelay)tileBelow).getBinding();
                if (coords != null) {
                    final BlockPos currPos = this.field_174879_c;
                    this.func_174878_a(coords);
                    this.subTile.onUpdate();
                    this.func_174878_a(currPos);
                    this.field_145850_b.field_72984_F.func_76319_b();
                    return;
                }
            }
            final boolean special = this.isOnSpecialSoil();
            if (special) {
                this.subTile.overgrowth = true;
                if (this.subTile.isOvergrowthAffected()) {
                    this.subTile.onUpdate();
                    this.subTile.overgrowthBoost = true;
                }
            }
            this.subTile.onUpdate();
            this.subTile.overgrowth = false;
            this.subTile.overgrowthBoost = false;
            this.field_145850_b.field_72984_F.func_76319_b();
        }
    }
    
    public boolean isOnSpecialSoil() {
        return this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c() == ModBlocks.enchantedSoil;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        super.writePacketNBT(cmp);
        cmp.func_74778_a("subTileName", this.subTileName);
        final NBTTagCompound subCmp = new NBTTagCompound();
        cmp.func_74782_a("subTileCmp", (NBTBase)subCmp);
        if (this.subTile != null) {
            this.subTile.writeToPacketNBTInternal(subCmp);
        }
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        super.readPacketNBT(cmp);
        this.subTileName = cmp.func_74779_i("subTileName");
        final NBTTagCompound subCmp = cmp.func_74775_l("subTileCmp");
        if (this.subTile == null || !BotaniaAPI.getSubTileStringMapping(this.subTile.getClass()).equals(this.subTileName)) {
            this.provideSubTile(this.subTileName);
        }
        if (this.subTile != null) {
            this.subTile.readFromPacketNBTInternal(subCmp);
        }
    }
    
    public LexiconEntry getEntry() {
        return (this.subTile == null) ? null : this.subTile.getEntry();
    }
    
    public boolean onWanded(final ItemStack wand, final EntityPlayer player) {
        return this.subTile != null && this.subTile.onWanded(player, wand);
    }
    
    public void onBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        if (this.subTile != null) {
            this.subTile.onBlockPlacedBy(world, pos, state, entity, stack);
        }
    }
    
    public boolean onBlockActivated(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return this.subTile != null && this.subTile.onBlockActivated(world, pos, state, player, hand, side, hitX, hitY, hitZ);
    }
    
    public void onBlockAdded(final World world, final BlockPos pos, final IBlockState state) {
        if (this.subTile != null) {
            this.subTile.onBlockAdded(world, pos, state);
        }
    }
    
    public void onBlockHarvested(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        if (this.subTile != null) {
            this.subTile.onBlockHarvested(world, pos, state, player);
        }
    }
    
    public List<ItemStack> getDrops(final List<ItemStack> list) {
        if (this.subTile != null) {
            this.subTile.getDrops(list);
        }
        return list;
    }
    
    public boolean func_145842_c(final int id, final int param) {
        if (this.subTile != null) {
            return this.subTile.receiveClientEvent(id, param);
        }
        return super.func_145842_c(id, param);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        if (this.subTile != null) {
            this.subTile.renderHUD(mc, res);
        }
    }
    
    public BlockPos getBinding() {
        if (this.subTile == null) {
            return null;
        }
        return this.subTile.getBinding();
    }
    
    @Override
    public boolean canSelect(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        return this.subTile != null && this.subTile.canSelect(player, wand, pos, side);
    }
    
    @Override
    public boolean bindTo(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        return this.subTile != null && this.subTile.bindTo(player, wand, pos, side);
    }
    
    public int getLightValue() {
        if (this.subTile == null) {
            return 0;
        }
        return this.subTile.getLightValue();
    }
    
    public int getComparatorInputOverride() {
        if (this.subTile == null) {
            return 0;
        }
        return this.subTile.getComparatorInputOverride();
    }
    
    public int getPowerLevel(final EnumFacing side) {
        if (this.subTile == null) {
            return 0;
        }
        return this.subTile.getPowerLevel(side);
    }
    
    @Override
    public int getSlowdownFactor() {
        final Block below = this.field_145850_b.func_180495_p(this.func_174877_v().func_177977_b()).func_177230_c();
        if (below == Blocks.field_150391_bh) {
            return 10;
        }
        if (below == Blocks.field_150346_d) {
            final BlockDirt.DirtType type = (BlockDirt.DirtType)this.field_145850_b.func_180495_p(this.func_174877_v().func_177977_b()).func_177229_b((IProperty)BlockDirt.field_176386_a);
            if (type == BlockDirt.DirtType.PODZOL) {
                return 5;
            }
        }
        return 0;
    }
}
