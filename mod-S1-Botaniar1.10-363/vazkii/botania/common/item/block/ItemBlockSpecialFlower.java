// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.api.subtile.SubTileFunctional;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.api.subtile.SubTileGenerating;
import net.minecraft.item.Item;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.api.subtile.signature.SubTileSignature;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.block.tile.TileSpecialFlower;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.Mod;
import vazkii.botania.api.lexicon.IRecipeKeyProvider;

@Mod.EventBusSubscriber(modid = "botania")
public class ItemBlockSpecialFlower extends ItemBlockMod implements IRecipeKeyProvider
{
    public ItemBlockSpecialFlower(final Block block1) {
        super(block1);
        this.func_77627_a(true);
    }
    
    public boolean placeBlockAt(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player, final World world, @Nonnull final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, @Nonnull final IBlockState newState) {
        final boolean placed = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
        if (placed) {
            final String type = getType(stack);
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof TileSpecialFlower) {
                final TileSpecialFlower tile = (TileSpecialFlower)te;
                tile.setSubTile(type);
                tile.onBlockAdded(world, pos, newState);
                tile.onBlockPlacedBy(world, pos, newState, (EntityLivingBase)player, stack);
                if (!world.field_72995_K) {
                    world.func_184138_a(pos, world.func_180495_p(pos), world.func_180495_p(pos), 8);
                }
            }
        }
        return placed;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return BotaniaAPI.getSignatureForName(getType(stack)).getUnlocalizedNameForStack(stack);
    }
    
    @Nonnull
    @Override
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return this.getUnlocalizedNameInefficiently_(par1ItemStack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(@Nonnull final ItemStack par1ItemStack, final World world, @Nonnull final List<String> stacks, @Nonnull final ITooltipFlag flag) {
        final String type = getType(par1ItemStack);
        final SubTileSignature sig = BotaniaAPI.getSignatureForName(type);
        sig.addTooltip(par1ItemStack, world, stacks);
        if (ConfigHandler.referencesEnabled) {
            final String refUnlocalized = sig.getUnlocalizedLoreTextForStack(par1ItemStack);
            final String refLocalized = I18n.func_135052_a(refUnlocalized, new Object[0]);
            if (!refLocalized.equals(refUnlocalized)) {
                stacks.add(TextFormatting.ITALIC + refLocalized);
            }
        }
    }
    
    public String getCreatorModId(final ItemStack itemStack) {
        final String mod = BotaniaAPI.subTileMods.get(getType(itemStack));
        if (mod != null) {
            return mod;
        }
        return "botania";
    }
    
    @Nonnull
    public static String getType(final ItemStack stack) {
        return stack.func_77942_o() ? ItemNBTHelper.getString(stack, "type", "") : "";
    }
    
    public static ItemStack ofType(final String type) {
        return ofType(new ItemStack(ModBlocks.specialFlower), type);
    }
    
    public static ItemStack ofType(final ItemStack stack, final String type) {
        ItemNBTHelper.setString(stack, "type", type);
        return stack;
    }
    
    @Override
    public String getKey(final ItemStack stack) {
        return "flower." + getType(stack);
    }
    
    @SubscribeEvent
    public static void onItemPickup(final EntityItemPickupEvent evt) {
        if (evt.getItem().func_92059_d().func_77973_b() == Item.func_150898_a(ModBlocks.specialFlower)) {
            final String type = getType(evt.getItem().func_92059_d());
            final Class subtile = BotaniaAPI.getSubTileMapping(type);
            if (SubTileGenerating.class.isAssignableFrom(subtile)) {
                PlayerHelper.grantCriterion((EntityPlayerMP)evt.getEntityPlayer(), new ResourceLocation("botania", "main/generating_flower"), "code_triggered");
            }
            if (SubTileFunctional.class.isAssignableFrom(subtile)) {
                PlayerHelper.grantCriterion((EntityPlayerMP)evt.getEntityPlayer(), new ResourceLocation("botania", "main/functional_flower"), "code_triggered");
            }
            if ("".equals(type)) {
                PlayerHelper.grantCriterion((EntityPlayerMP)evt.getEntityPlayer(), new ResourceLocation("botania", "challenge/null_flower"), "code_triggered");
            }
        }
    }
}
