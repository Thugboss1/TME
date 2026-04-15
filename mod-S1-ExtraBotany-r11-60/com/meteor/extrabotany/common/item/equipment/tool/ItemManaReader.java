// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.SubTileEntity;
import net.minecraft.tileentity.TileEntity;
import com.meteor.extrabotany.common.block.tile.TileQuantumManaBuffer;
import vazkii.botania.api.subtile.SubTileFunctional;
import vazkii.botania.api.subtile.SubTileGenerating;
import vazkii.botania.common.block.tile.TileSpecialFlower;
import vazkii.botania.common.block.tile.mana.TileSpreader;
import com.meteor.extrabotany.common.block.tile.TileManaGenerator;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.meteor.extrabotany.common.block.tile.TileManaLiquefaction;
import com.meteor.extrabotany.common.block.tile.TileManaBuffer;
import vazkii.botania.common.block.tile.mana.TilePool;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemManaReader extends ItemMod
{
    public ItemManaReader() {
        super("manareader");
        this.func_77625_d(1);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te instanceof TilePool) {
            final TilePool p = (TilePool)te;
            final int mana = p.getCurrentMana();
            if (!worldIn.field_72995_K) {
                this.sendMessage(player, mana);
            }
        }
        else if (te instanceof TileManaBuffer) {
            final TileManaBuffer p2 = (TileManaBuffer)te;
            final int mana = p2.getCurrentMana();
            if (!worldIn.field_72995_K) {
                this.sendMessage(player, mana);
            }
        }
        else if (te instanceof TileManaLiquefaction) {
            final TileManaLiquefaction p3 = (TileManaLiquefaction)te;
            final int mana = p3.getCurrentMana();
            if (!worldIn.field_72995_K) {
                this.sendMessage(player, mana);
                player.func_145747_a((ITextComponent)new TextComponentTranslation("Fluided Mana:" + String.valueOf(p3.energy) + "mb", new Object[0]));
            }
        }
        else if (te instanceof TileManaGenerator) {
            final TileManaGenerator p4 = (TileManaGenerator)te;
            final int mana = p4.getCurrentMana();
            if (!worldIn.field_72995_K) {
                this.sendMessage(player, mana);
                player.func_145747_a((ITextComponent)new TextComponentTranslation("FE:" + String.valueOf(p4.energy) + "rf", new Object[0]));
            }
        }
        else if (te instanceof TileSpreader) {
            final TileSpreader p5 = (TileSpreader)te;
            final int mana = p5.getCurrentMana();
            if (!worldIn.field_72995_K) {
                this.sendMessage(player, mana);
            }
        }
        else if (te instanceof TileSpecialFlower) {
            final TileSpecialFlower f = (TileSpecialFlower)te;
            final SubTileEntity se = f.getSubTile();
            final NBTTagCompound nbt = f.func_189517_E_();
            final NBTTagCompound n = nbt.func_74775_l("subTileCmp");
            if (se instanceof SubTileGenerating) {
                final SubTileGenerating sg = (SubTileGenerating)se;
                final int mana2 = n.func_74762_e("mana");
                if (!worldIn.field_72995_K) {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation(String.valueOf(mana2) + "/" + String.valueOf(sg.getMaxMana()), new Object[0]));
                }
            }
            else if (se instanceof SubTileFunctional) {
                final SubTileFunctional sg2 = (SubTileFunctional)se;
                final int mana2 = n.func_74762_e("mana");
                if (!worldIn.field_72995_K) {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation(String.valueOf(mana2) + "/" + String.valueOf(sg2.getMaxMana()), new Object[0]));
                }
            }
        }
        else if (te instanceof TileQuantumManaBuffer) {
            final TileQuantumManaBuffer qmb = (TileQuantumManaBuffer)te;
            final int mana = qmb.getCurrentMana();
            if (!worldIn.field_72995_K) {
                this.sendMessage(player, mana);
            }
        }
        return EnumActionResult.PASS;
    }
    
    public void sendMessage(final EntityPlayer player, final int mana) {
        player.func_145747_a((ITextComponent)new TextComponentTranslation("Mana:" + String.valueOf(mana), new Object[0]));
    }
}
