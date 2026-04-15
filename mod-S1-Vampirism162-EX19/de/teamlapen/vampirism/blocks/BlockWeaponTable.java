// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.player.hunter.skills.HunterSkills;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyInteger;

public class BlockWeaponTable extends VampirismBlock
{
    public static final String regName = "weapon_table";
    public static final int MAX_LAVA = 5;
    public static final int MB_PER_META = 200;
    public static final PropertyInteger LAVA;
    private static final AxisAlignedBB BOUNDING_BOX;
    
    public BlockWeaponTable() {
        super("weapon_table", Material.field_151573_f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockWeaponTable.LAVA, (Comparable)0));
        this.func_149711_c(3.0f);
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockWeaponTable.BOUNDING_BOX;
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockWeaponTable.LAVA);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack(Item.func_150898_a((Block)ModBlocks.weapon_table), 1);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockWeaponTable.LAVA, (Comparable)meta);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final int lava = (int)state.func_177229_b((IProperty)BlockWeaponTable.LAVA);
            boolean flag = false;
            final ItemStack heldItem = playerIn.func_184586_b(hand);
            if (lava < 5) {
                final IFluidHandlerItem fluidHandler = FluidUtil.getFluidHandler(heldItem);
                if (fluidHandler != null) {
                    final FluidStack missing = new FluidStack(FluidRegistry.LAVA, (5 - lava) * 200);
                    FluidStack drainable = fluidHandler.drain(missing, false);
                    if (drainable == null) {
                        missing.amount = 1000;
                        drainable = fluidHandler.drain(missing, false);
                    }
                    if (drainable != null && drainable.amount >= 200) {
                        final FluidStack drained = fluidHandler.drain(missing, true);
                        if (drained != null) {
                            final IBlockState changed = state.func_177226_a((IProperty)BlockWeaponTable.LAVA, (Comparable)Math.min(5, lava + drained.amount / 200));
                            worldIn.func_175656_a(pos, changed);
                            flag = true;
                            playerIn.func_184611_a(hand, fluidHandler.getContainer());
                        }
                    }
                }
            }
            if (!flag) {
                if (this.canUse(playerIn)) {
                    playerIn.openGui((Object)VampirismMod.instance, 6, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                }
                else {
                    playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("tile.vampirism.weapon_table.cannot_use", new Object[0]));
                }
            }
        }
        return true;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockWeaponTable.LAVA });
    }
    
    private boolean canUse(final EntityPlayer player) {
        final IPlayableFaction faction = FactionPlayerHandler.get(player).getCurrentFaction();
        return faction != null && faction.equals(VReference.HUNTER_FACTION) && faction.getPlayerCapability(player).getSkillHandler().isSkillEnabled(HunterSkills.weapon_table);
    }
    
    static {
        LAVA = PropertyInteger.func_177719_a("lava", 0, 5);
        BOUNDING_BOX = new AxisAlignedBB(0.0, 0.0, 0.0, 0.93, 0.6, 1.0);
    }
}
