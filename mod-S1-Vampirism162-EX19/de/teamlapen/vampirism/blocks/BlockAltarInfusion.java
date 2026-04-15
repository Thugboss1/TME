// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.inventory.IInventory;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumBlockRenderType;
import de.teamlapen.vampirism.tileentity.TileAltarInfusion;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;

public class BlockAltarInfusion extends VampirismBlockContainer
{
    private static final String name = "altar_infusion";
    
    public BlockAltarInfusion() {
        super("altar_infusion", Material.field_151576_e);
        this.func_149711_c(5.0f);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        this.dropItems(worldIn, pos);
        super.func_180663_b(worldIn, pos, state);
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileAltarInfusion();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing faing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        final TileAltarInfusion te = (TileAltarInfusion)worldIn.func_175625_s(pos);
        if (worldIn.field_72995_K) {
            return true;
        }
        final int result = te.canActivate(playerIn, true);
        if (heldItem.func_190926_b()) {
            VampirismMod.log.d("AltarInfusion", "Trying to activate. Result: %s", result);
            if (result == 1) {
                te.startRitual(playerIn);
                return true;
            }
        }
        else if (!heldItem.func_190926_b() || result == -4) {
            if (te.getCurrentPhase() != TileAltarInfusion.PHASE.NOT_RUNNING) {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.ritual_still_running", new Object[0]));
                return true;
            }
            playerIn.openGui((Object)VampirismMod.instance, 2, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
            return true;
        }
        return true;
    }
    
    private void dropItems(final World world, final BlockPos pos) {
        final Random rand = new Random();
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof IInventory)) {
            return;
        }
        final IInventory inventory = (IInventory)tileEntity;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack item = inventory.func_70301_a(i);
            if (!item.func_190926_b()) {
                final float rx = rand.nextFloat() * 0.8f + 0.1f;
                final float ry = rand.nextFloat() * 0.8f + 0.1f;
                final float rz = rand.nextFloat() * 0.8f + 0.1f;
                final EntityItem entityItem = new EntityItem(world, (double)(pos.func_177958_n() + rx), (double)(pos.func_177956_o() + ry), (double)(pos.func_177952_p() + rz), item.func_77946_l());
                if (item.func_77942_o()) {
                    entityItem.func_92059_d().func_77982_d(item.func_77978_p().func_74737_b());
                }
                final float factor = 0.05f;
                entityItem.field_70159_w = rand.nextGaussian() * factor;
                entityItem.field_70181_x = rand.nextGaussian() * factor + 0.20000000298023224;
                entityItem.field_70179_y = rand.nextGaussian() * factor;
                world.func_72838_d((Entity)entityItem);
                inventory.func_70299_a(i, ItemStack.field_190927_a);
            }
        }
    }
}
