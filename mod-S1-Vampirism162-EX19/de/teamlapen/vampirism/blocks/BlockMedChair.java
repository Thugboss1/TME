// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;

public class BlockMedChair extends VampirismBlock
{
    public static final PropertyEnum<EnumPart> PART;
    private static final String name = "med_chair";
    
    public BlockMedChair() {
        super("med_chair", Material.field_151573_f);
        this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockMedChair.PART, (Comparable)EnumPart.TOP).func_177226_a((IProperty)BlockMedChair.FACING, (Comparable)EnumFacing.NORTH);
        this.setHasFacing();
        this.func_149711_c(0.5f);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        final EnumFacing dir = (EnumFacing)state.func_177229_b((IProperty)BlockMedChair.FACING);
        BlockPos other;
        if (state.func_177229_b((IProperty)BlockMedChair.PART) == EnumPart.TOP) {
            other = pos.func_177972_a(dir);
            worldIn.func_72838_d((Entity)new EntityItem(worldIn, (double)pos.func_177958_n(), (double)(pos.func_177956_o() + 1), (double)pos.func_177952_p(), new ItemStack((Item)ModItems.item_med_chair, 1)));
        }
        else {
            other = pos.func_177972_a(dir.func_176734_d());
        }
        worldIn.func_175698_g(other);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumPart)state.func_177229_b((IProperty)BlockMedChair.PART)).getMeta() << 2 | ((EnumFacing)state.func_177229_b((IProperty)BlockMedChair.FACING)).func_176736_b();
    }
    
    public IBlockState getStateForPlacement(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        return super.getStateForPlacement(worldIn, pos, facing, hitX, hitY, hitZ, meta, placer, hand).func_177226_a((IProperty)BlockMedChair.FACING, (Comparable)placer.func_174811_aO().func_176746_e().func_176746_e()).func_177226_a((IProperty)BlockMedChair.PART, (Comparable)EnumPart.fromMeta(placer.func_70681_au().nextInt(2)));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockMedChair.PART, (Comparable)EnumPart.fromMeta(meta >> 2)).func_177226_a((IProperty)BlockMedChair.FACING, (Comparable)EnumFacing.func_176731_b(meta));
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (!stack.func_190926_b() && stack.func_77973_b().equals(ModItems.injection) && stack.func_77960_j() == 1) {
            final IFactionPlayerHandler handler = VampirismAPI.getFactionPlayerHandler(playerIn);
            final IPlayableFaction faction = handler.getCurrentFaction();
            if (handler.canJoin(faction)) {
                if (worldIn.field_72995_K) {
                    VampirismMod.proxy.renderScreenFullColor(4, 30, -1145324545);
                }
                else {
                    handler.joinFaction(VReference.HUNTER_FACTION);
                    playerIn.func_70690_d(new PotionEffect(ModPotions.poison, 200, 1));
                }
                stack.func_190918_g(1);
                if (stack.func_190926_b()) {
                    playerIn.field_71071_by.func_184437_d(stack);
                }
            }
            else if (faction != null && !worldIn.field_72995_K) {
                playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.med_chair_other_faction", new Object[] { new TextComponentTranslation(faction.getUnlocalizedName(), new Object[0]) }));
            }
        }
        else if (worldIn.field_72995_K) {
            playerIn.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.need_item_to_use", new Object[] { new TextComponentTranslation(new ItemStack((Item)ModItems.injection, 1, 1).func_77977_a() + ".name", new Object[0]) }));
        }
        return true;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockMedChair.FACING, (IProperty)BlockMedChair.PART });
    }
    
    static {
        PART = PropertyEnum.func_177709_a("part", (Class)EnumPart.class);
    }
    
    public enum EnumPart implements IStringSerializable
    {
        TOP("top", 0), 
        BOTTOM("bottom", 1);
        
        public final String name;
        public final int meta;
        
        public static EnumPart fromMeta(final int meta) {
            if (meta == 1) {
                return EnumPart.BOTTOM;
            }
            return EnumPart.TOP;
        }
        
        private EnumPart(final String name, final int meta) {
            this.name = name;
            this.meta = meta;
        }
        
        public int getMeta() {
            return this.meta;
        }
        
        public String func_176610_l() {
            return this.name;
        }
    }
}
