// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.mana;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.List;
import java.util.Collections;
import net.minecraft.init.Items;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.Entity;
import net.minecraftforge.common.IShearable;
import java.util.ArrayList;
import net.minecraft.entity.EntityLiving;
import vazkii.botania.common.item.ItemGrassHorn;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.DrumVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.mana.IManaTrigger;
import vazkii.botania.common.block.BlockMod;

public class BlockForestDrum extends BlockMod implements IManaTrigger, ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockForestDrum() {
        super(Material.field_151575_d, "forestDrum");
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.DRUM_VARIANT, (Comparable)DrumVariant.WILD));
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockForestDrum.AABB;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.DRUM_VARIANT });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((DrumVariant)state.func_177229_b((IProperty)BotaniaStateProps.DRUM_VARIANT)).ordinal();
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        if (meta >= DrumVariant.values().length) {
            meta = 0;
        }
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.DRUM_VARIANT, (Comparable)DrumVariant.values()[meta]);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public int func_180651_a(final IBlockState state) {
        return state.func_177230_c().func_176201_c(state);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 3; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    @Override
    public void onBurstCollision(final IManaBurst burst, final World world, final BlockPos pos) {
        if (burst.isFake()) {
            return;
        }
        if (world.field_72995_K) {
            world.func_175688_a(EnumParticleTypes.NOTE, pos.func_177958_n() + 0.5, pos.func_177956_o() + 1.2, pos.func_177952_p() + 0.5, 0.041666666666666664, 0.0, 0.0, new int[0]);
            return;
        }
        final DrumVariant variant = (DrumVariant)world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.DRUM_VARIANT);
        if (variant == DrumVariant.WILD) {
            ItemGrassHorn.breakGrass(world, null, 0, pos);
        }
        else if (variant == DrumVariant.CANOPY) {
            ItemGrassHorn.breakGrass(world, null, 1, pos);
        }
        else {
            final int range = 10;
            final List<EntityLiving> entities = world.func_72872_a((Class)EntityLiving.class, new AxisAlignedBB(pos.func_177982_a(-range, -range, -range), pos.func_177982_a(range + 1, range + 1, range + 1)));
            final List<EntityLiving> shearables = new ArrayList<EntityLiving>();
            final ItemStack stack = new ItemStack((Block)this, 1, 1);
            for (final EntityLiving entity : entities) {
                if (entity instanceof IShearable && ((IShearable)entity).isShearable(stack, (IBlockAccess)world, new BlockPos((Entity)entity))) {
                    shearables.add(entity);
                }
                else {
                    if (!(entity instanceof EntityCow)) {
                        continue;
                    }
                    final List<EntityItem> items = world.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70165_t + entity.field_70130_N, entity.field_70163_u + entity.field_70131_O, entity.field_70161_v + entity.field_70130_N));
                    for (final EntityItem item : items) {
                        final ItemStack itemstack = item.func_92059_d();
                        if (!itemstack.func_190926_b() && itemstack.func_77973_b() == Items.field_151133_ar && !world.field_72995_K) {
                            while (itemstack.func_190916_E() > 0) {
                                final EntityItem func_70099_a;
                                final EntityItem ent = func_70099_a = entity.func_70099_a(new ItemStack(Items.field_151117_aB), 1.0f);
                                func_70099_a.field_70181_x += world.field_73012_v.nextFloat() * 0.05f;
                                final EntityItem entityItem = ent;
                                entityItem.field_70159_w += (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.1f;
                                final EntityItem entityItem2 = ent;
                                entityItem2.field_70179_y += (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.1f;
                                itemstack.func_190918_g(1);
                            }
                            item.func_70106_y();
                        }
                    }
                }
            }
            Collections.shuffle(shearables);
            int sheared = 0;
            for (final EntityLiving entity2 : shearables) {
                if (sheared > 4) {
                    break;
                }
                final List<ItemStack> stacks = ((IShearable)entity2).onSheared(stack, (IBlockAccess)world, new BlockPos((Entity)entity2), 0);
                if (stacks != null) {
                    for (final ItemStack wool : stacks) {
                        final EntityItem func_70099_a2;
                        final EntityItem ent = func_70099_a2 = entity2.func_70099_a(wool, 1.0f);
                        func_70099_a2.field_70181_x += world.field_73012_v.nextFloat() * 0.05f;
                        final EntityItem entityItem3 = ent;
                        entityItem3.field_70159_w += (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.1f;
                        final EntityItem entityItem4 = ent;
                        entityItem4.field_70179_y += (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.1f;
                    }
                }
                ++sheared;
            }
        }
        for (int i = 0; i < 10; ++i) {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187676_dE, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        final DrumVariant variant = (DrumVariant)world.func_180495_p(pos).func_177229_b((IProperty)BotaniaStateProps.DRUM_VARIANT);
        switch (variant) {
            case GATHERING: {
                return LexiconData.gatherDrum;
            }
            case CANOPY: {
                return LexiconData.canopyDrum;
            }
            default: {
                return LexiconData.forestDrum;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, DrumVariant.values().length);
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.1875, 0.0625, 0.1875, 0.8125, 0.9375, 0.8125);
    }
}
