// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.slabs;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.statemap.StateMap;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.Block;
import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.block.BlockSlab;

public abstract class BlockModSlab extends BlockSlab implements ILexiconable, IModelRegister
{
    private final String name;
    private final boolean doubleSlab;
    private static final PropertyEnum<DummyEnum> DUMMY;
    
    public BlockModSlab(final boolean full, final Material mat, final String name) {
        super(mat);
        this.func_149663_c(this.name = name);
        this.setRegistryName(new ResourceLocation("botania", name));
        if (!(this.doubleSlab = full)) {
            this.func_149647_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
            this.field_149783_u = true;
        }
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockModSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM).func_177226_a((IProperty)BlockModSlab.DUMMY, (Comparable)DummyEnum.SINGLETON));
        if (!this.func_176552_j()) {
            ModFluffBlocks.slabsToRegister.add((Block)this);
        }
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockModSlab.field_176554_a, this.func_176551_l() });
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        if (this.doubleSlab) {
            return this.func_176223_P();
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockModSlab.field_176554_a, (Comparable)((meta == 8) ? BlockSlab.EnumBlockHalf.TOP : BlockSlab.EnumBlockHalf.BOTTOM));
    }
    
    public int func_176201_c(final IBlockState state) {
        if (this.doubleSlab) {
            return 0;
        }
        return (state.func_177229_b((IProperty)BlockModSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) ? 8 : 0;
    }
    
    public abstract BlockSlab getFullBlock();
    
    public abstract BlockSlab getSingleBlock();
    
    @Nonnull
    public ItemStack getPickBlock(@Nonnull final IBlockState state, final RayTraceResult target, @Nonnull final World world, @Nonnull final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this.getSingleBlock());
    }
    
    @Nonnull
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return Item.func_150898_a((Block)this.getSingleBlock());
    }
    
    @Nonnull
    public ItemStack func_180643_i(@Nonnull final IBlockState par1) {
        return new ItemStack((Block)this.getSingleBlock());
    }
    
    @Nonnull
    public String func_150002_b(final int i) {
        return this.name;
    }
    
    public final boolean func_176552_j() {
        return this.doubleSlab;
    }
    
    @Nonnull
    public final IProperty func_176551_l() {
        return (IProperty)BlockModSlab.DUMMY;
    }
    
    @Nonnull
    public final Comparable<?> func_185674_a(@Nonnull final ItemStack stack) {
        return DummyEnum.SINGLETON;
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.decorativeBlocks;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        if (!this.doubleSlab) {
            ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockModSlab.DUMMY }).func_178441_a());
            ModelHandler.registerBlockToState((Block)this, 0, this.func_176223_P());
        }
        else {
            ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockModSlab.DUMMY, (IProperty)BlockSlab.field_176554_a }).func_178441_a());
        }
    }
    
    static {
        DUMMY = PropertyEnum.func_177709_a("dummy", (Class)DummyEnum.class);
    }
    
    private enum DummyEnum implements IStringSerializable
    {
        SINGLETON {
            @Nonnull
            public String func_176610_l() {
                return this.name().toLowerCase(Locale.ROOT);
            }
        };
    }
}
