// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.block.BlockRailPowered;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.entity.minecart.MinecartUpdateEvent;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.creativetab.CreativeTabs;
import vazkii.botania.common.core.BotaniaCreativeTab;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.client.render.IModelRegister;
import vazkii.botania.api.lexicon.ILexiconable;
import net.minecraft.block.BlockRailBase;

@Mod.EventBusSubscriber(modid = "botania")
public class BlockGhostRail extends BlockRailBase implements ILexiconable, IModelRegister
{
    private static final String TAG_FLOAT_TICKS = "Botania_FloatTicks";
    
    public BlockGhostRail() {
        super(true);
        this.func_149647_a((CreativeTabs)BotaniaCreativeTab.INSTANCE);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.RAIL_DIRECTION, (Comparable)BlockRailBase.EnumRailDirection.NORTH_SOUTH));
        this.setRegistryName(new ResourceLocation("botania", "ghostRail"));
        this.func_149663_c("ghostRail");
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.RAIL_DIRECTION });
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((BlockRailBase.EnumRailDirection)state.func_177229_b((IProperty)BotaniaStateProps.RAIL_DIRECTION)).func_177015_a();
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.RAIL_DIRECTION, (Comparable)BlockRailBase.EnumRailDirection.func_177016_a(meta));
    }
    
    @SubscribeEvent
    public static void onMinecartUpdate(final MinecartUpdateEvent event) {
        final BlockPos entPos = new BlockPos(event.getEntity());
        final IBlockState state = event.getEntity().field_70170_p.func_180495_p(entPos);
        final Block block = state.func_177230_c();
        final boolean air = block.isAir(state, (IBlockAccess)event.getEntity().field_70170_p, entPos);
        int floatTicks = event.getEntity().getEntityData().func_74762_e("Botania_FloatTicks");
        if (block == ModBlocks.ghostRail) {
            event.getEntity().getEntityData().func_74768_a("Botania_FloatTicks", 20);
        }
        else if (block instanceof BlockRailBase || block == ModBlocks.dreamwood) {
            event.getEntity().getEntityData().func_74768_a("Botania_FloatTicks", 0);
            if (floatTicks > 0) {
                event.getEntity().field_70170_p.func_175718_b(2003, entPos, 0);
            }
        }
        floatTicks = event.getEntity().getEntityData().func_74762_e("Botania_FloatTicks");
        if (floatTicks > 0) {
            final IBlockState stateBelow = event.getEntity().field_70170_p.func_180495_p(entPos.func_177977_b());
            final Block blockBelow = stateBelow.func_177230_c();
            final boolean airBelow = blockBelow.isAir(stateBelow, (IBlockAccess)event.getEntity().field_70170_p, entPos.func_177977_b());
            if ((air && airBelow) || (!air && !airBelow)) {
                event.getEntity().field_70145_X = true;
            }
            event.getEntity().field_70181_x = 0.2;
            final Entity entity = event.getEntity();
            entity.field_70159_w *= 1.4;
            final Entity entity2 = event.getEntity();
            entity2.field_70179_y *= 1.4;
            event.getEntity().getEntityData().func_74768_a("Botania_FloatTicks", floatTicks - 1);
            event.getEntity().field_70170_p.func_175718_b(2000, entPos, 0);
        }
        else {
            event.getEntity().field_70145_X = false;
        }
    }
    
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.ghostRail;
    }
    
    @Nonnull
    public IProperty<BlockRailBase.EnumRailDirection> func_176560_l() {
        return (IProperty<BlockRailBase.EnumRailDirection>)BlockRailPowered.field_176568_b;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelHandler.registerCustomItemblock((Block)this, "ghost_rail");
    }
}
