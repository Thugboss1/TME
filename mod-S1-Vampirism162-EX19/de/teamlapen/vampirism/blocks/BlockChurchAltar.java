// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.core.ModItems;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;

public class BlockChurchAltar extends VampirismBlock
{
    private static final String regName = "church_altar";
    
    public BlockChurchAltar() {
        super("church_altar", Material.field_151575_d);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockChurchAltar.FACING, (Comparable)EnumFacing.NORTH));
        this.setHasFacing();
        this.func_149711_c(0.5f);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockChurchAltar.FACING)).func_176736_b();
    }
    
    @Nonnull
    public IBlockState getStateForPlacement(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, @Nonnull final EntityLivingBase placer, final EnumHand hand) {
        return super.getStateForPlacement(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer, hand).func_177226_a((IProperty)BlockChurchAltar.FACING, (Comparable)placer.func_174811_aO().func_176734_d());
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockChurchAltar.FACING, (Comparable)EnumFacing.func_176731_b(meta));
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final IFactionPlayerHandler handler = VampirismAPI.getFactionPlayerHandler(playerIn);
        final ItemStack heldItem = playerIn.func_184586_b(hand);
        if (handler.isInFaction(VReference.VAMPIRE_FACTION)) {
            playerIn.openGui((Object)VampirismMod.instance, 5, worldIn, (int)playerIn.field_70165_t, (int)playerIn.field_70163_u, (int)playerIn.field_70161_v);
            return true;
        }
        if (!heldItem.func_190926_b()) {
            if (ModItems.holy_salt_water.equals(heldItem.func_77973_b())) {
                if (worldIn.field_72995_K) {
                    return true;
                }
                final boolean enhanced = handler.isInFaction(VReference.HUNTER_FACTION) && handler.getCurrentFactionPlayer().getSkillHandler().isSkillEnabled(HunterSkills.holy_water_enhanced);
                final ItemStack newStack = new ItemStack((Item)ModItems.holy_water_bottle, heldItem.func_190916_E());
                ModItems.holy_water_bottle.setTier(newStack, enhanced ? IItemWithTier.TIER.ENHANCED : IItemWithTier.TIER.NORMAL);
                playerIn.func_184611_a(hand, newStack);
                return true;
            }
            else if (ModItems.pure_salt.equals(heldItem.func_77973_b())) {
                if (worldIn.field_72995_K) {
                    return true;
                }
                playerIn.func_184611_a(hand, new ItemStack((Item)ModItems.holy_salt, heldItem.func_190916_E()));
            }
        }
        return false;
    }
    
    @Nonnull
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockChurchAltar.FACING });
    }
}
