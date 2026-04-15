// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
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
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.lexicon.ILexiconable;

@Mod.EventBusSubscriber(modid = "botania")
public class BlockFelPumpkin extends BlockMod implements ILexiconable
{
    private static final ResourceLocation LOOT_TABLE;
    private static final String TAG_FEL_SPAWNED = "Botania-FelSpawned";
    
    public BlockFelPumpkin() {
        super(Material.field_151572_C, "felPumpkin");
        this.func_149711_c(1.0f);
        this.func_149672_a(SoundType.field_185848_a);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.SOUTH));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.CARDINALS });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BotaniaStateProps.CARDINALS)).func_176736_b();
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.func_176731_b(meta));
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(world, pos, state);
        if (!world.field_72995_K && world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150411_aY && world.func_180495_p(pos.func_177979_c(2)).func_177230_c() == Blocks.field_150411_aY) {
            world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 2);
            world.func_180501_a(pos.func_177977_b(), Blocks.field_150350_a.func_176223_P(), 2);
            world.func_180501_a(pos.func_177979_c(2), Blocks.field_150350_a.func_176223_P(), 2);
            final EntityBlaze blaze = new EntityBlaze(world);
            blaze.func_70012_b(pos.func_177958_n() + 0.5, pos.func_177956_o() - 1.95, pos.func_177952_p() + 0.5, 0.0f, 0.0f);
            blaze.field_184659_bA = BlockFelPumpkin.LOOT_TABLE;
            blaze.func_180482_a(world.func_175649_E(pos), (IEntityLivingData)null);
            world.func_72838_d((Entity)blaze);
            world.func_175685_c(pos, Blocks.field_150350_a, false);
            world.func_175685_c(pos.func_177977_b(), Blocks.field_150350_a, false);
            world.func_175685_c(pos.func_177979_c(2), Blocks.field_150350_a, false);
        }
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        world.func_175656_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)placer.func_174811_aO().func_176734_d()));
    }
    
    @SubscribeEvent
    public static void onDrops(final LivingDropsEvent event) {
        if (event.getEntityLiving() instanceof EntityBlaze && event.getEntityLiving().getEntityData().func_74767_n("Botania-FelSpawned")) {
            if (event.getDrops().isEmpty()) {
                event.getDrops().add(new EntityItem(event.getEntityLiving().field_70170_p, event.getEntityLiving().field_70165_t, event.getEntityLiving().field_70163_u, event.getEntityLiving().field_70161_v, new ItemStack(Items.field_151065_br, 6)));
            }
            else {
                for (final EntityItem item : event.getDrops()) {
                    final ItemStack stack = item.func_92059_d();
                    if (stack.func_77973_b() == Items.field_151072_bj) {
                        item.func_92058_a(new ItemStack(Items.field_151065_br, stack.func_190916_E() * 10));
                    }
                }
            }
        }
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.gardenOfGlass;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerBlockToState(this, 0, this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.CARDINALS, (Comparable)EnumFacing.NORTH));
    }
    
    static {
        LOOT_TABLE = new ResourceLocation("botania", "fel_blaze");
    }
}
