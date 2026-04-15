// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.api.wand.ITileBound;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.ActionResult;
import net.minecraft.entity.Entity;
import java.awt.Color;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import vazkii.botania.common.block.BlockPistonRelay;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.common.Botania;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.block.tile.TileEnchanter;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockCommandBlock;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.api.wand.IWandBindable;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.wand.ICoordBoundItem;

public class ItemTwigWand extends Item16Colors implements ICoordBoundItem
{
    private static final String TAG_COLOR1 = "color1";
    private static final String TAG_COLOR2 = "color2";
    private static final String TAG_BOUND_TILE_X = "boundTileX";
    private static final String TAG_BOUND_TILE_Y = "boundTileY";
    private static final String TAG_BOUND_TILE_Z = "boundTileZ";
    private static final String TAG_BIND_MODE = "bindMode";
    private static final BlockPos UNBOUND_POS;
    
    public ItemTwigWand() {
        super("twigWand");
        this.func_77625_d(1);
        this.func_185043_a(new ResourceLocation("botania", "bindmode"), (stack, worldIn, entityIn) -> getBindMode(stack) ? 1.0f : 0.0f);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float par8, final float par9, final float par10) {
        final ItemStack stack = player.func_184586_b(hand);
        final Block block = world.func_180495_p(pos).func_177230_c();
        final BlockPos boundPos = getBoundTile(stack);
        final TileEntity boundTile = world.func_175625_s(boundPos);
        if (player.func_70093_af()) {
            if (boundPos.func_177956_o() != -1 && !pos.equals((Object)boundPos)) {
                if (boundTile instanceof IWandBindable) {
                    if (((IWandBindable)boundTile).bindTo(player, stack, pos, side)) {
                        final Vector3 orig = new Vector3(boundPos.func_177958_n() + 0.5, boundPos.func_177956_o() + 0.5, boundPos.func_177952_p() + 0.5);
                        final Vector3 end = new Vector3(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5);
                        doParticleBeam(world, orig, end);
                        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(world, boundPos);
                        setBoundTile(stack, ItemTwigWand.UNBOUND_POS);
                    }
                    return EnumActionResult.SUCCESS;
                }
                setBoundTile(stack, ItemTwigWand.UNBOUND_POS);
            }
            if (player.func_175151_a(pos, side, stack) && (!(block instanceof BlockCommandBlock) || player.func_189808_dh()) && block.rotateBlock(world, pos, side)) {
                player.func_184609_a(hand);
                return EnumActionResult.SUCCESS;
            }
        }
        if (block == Blocks.field_150368_y && ConfigHandler.enchanterEnabled) {
            EnumFacing.Axis axis = null;
            if (TileEnchanter.canEnchanterExist(world, pos, EnumFacing.Axis.X)) {
                axis = EnumFacing.Axis.X;
            }
            else if (TileEnchanter.canEnchanterExist(world, pos, EnumFacing.Axis.Z)) {
                axis = EnumFacing.Axis.Z;
            }
            if (axis != null) {
                if (!world.field_72995_K) {
                    world.func_180501_a(pos, ModBlocks.enchanter.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.ENCHANTER_DIRECTION, (Comparable)axis), 3);
                    world.func_184133_a((EntityPlayer)null, pos, ModSounds.enchanterForm, SoundCategory.BLOCKS, 0.5f, 0.6f);
                    PlayerHelper.grantCriterion((EntityPlayerMP)player, new ResourceLocation("botania", "main/enchanter_make"), "code_triggered");
                }
                else {
                    for (int i = 0; i < 50; ++i) {
                        final float red = (float)Math.random();
                        final float green = (float)Math.random();
                        final float blue = (float)Math.random();
                        final double x = (Math.random() - 0.5) * 6.0;
                        final double y = (Math.random() - 0.5) * 6.0;
                        final double z = (Math.random() - 0.5) * 6.0;
                        final float velMul = 0.07f;
                        Botania.proxy.wispFX(pos.func_177958_n() + 0.5 + x, pos.func_177956_o() + 0.5 + y, pos.func_177952_p() + 0.5 + z, red, green, blue, (float)Math.random() * 0.15f + 0.15f, (float)(-x) * velMul, (float)(-y) * velMul, (float)(-z) * velMul);
                    }
                }
                return EnumActionResult.SUCCESS;
            }
        }
        if (block instanceof IWandable) {
            final TileEntity tile = world.func_175625_s(pos);
            final boolean bindable = tile instanceof IWandBindable;
            boolean wanded;
            if (getBindMode(stack) && bindable && player.func_70093_af() && ((IWandBindable)tile).canSelect(player, stack, pos, side)) {
                if (boundPos.equals((Object)pos)) {
                    setBoundTile(stack, ItemTwigWand.UNBOUND_POS);
                }
                else {
                    setBoundTile(stack, pos);
                }
                if (world.field_72995_K) {
                    player.func_184609_a(hand);
                    player.func_184185_a(ModSounds.ding, 0.11f, 1.0f);
                }
                wanded = true;
            }
            else {
                wanded = ((IWandable)block).onUsedByWand(player, stack, world, pos, side);
                if (wanded && world.field_72995_K) {
                    player.func_184609_a(hand);
                }
            }
            return wanded ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        if (!world.field_72995_K && ((BlockPistonRelay)ModBlocks.pistonRelay).playerPositions.containsKey(player.func_110124_au())) {
            final BlockPistonRelay.DimWithPos bindPos = ((BlockPistonRelay)ModBlocks.pistonRelay).playerPositions.get(player.func_110124_au());
            final BlockPistonRelay.DimWithPos currentPos = new BlockPistonRelay.DimWithPos(world.field_73011_w.getDimension(), pos);
            ((BlockPistonRelay)ModBlocks.pistonRelay).playerPositions.remove(player.func_110124_au());
            ((BlockPistonRelay)ModBlocks.pistonRelay).mappedPositions.put(bindPos, currentPos);
            BlockPistonRelay.WorldData.get(world).func_76185_a();
            PacketHandler.sendToNearby(world, pos, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.PARTICLE_BEAM, bindPos.blockPos.func_177958_n() + 0.5, bindPos.blockPos.func_177956_o() + 0.5, bindPos.blockPos.func_177952_p() + 0.5, new int[] { pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() }));
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.ding, SoundCategory.PLAYERS, 1.0f, 1.0f);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public static void doParticleBeam(final World world, final Vector3 orig, final Vector3 end) {
        if (!world.field_72995_K) {
            return;
        }
        final Vector3 diff = end.subtract(orig);
        final Vector3 movement = diff.normalize().multiply(0.05);
        final int iters = (int)(diff.mag() / movement.mag());
        final float huePer = 1.0f / iters;
        final float hueSum = (float)Math.random();
        Vector3 currentPos = orig;
        for (int i = 0; i < iters; ++i) {
            final float hue = i * huePer + hueSum;
            final Color color = Color.getHSBColor(hue, 1.0f, 1.0f);
            final float r = color.getRed() / 255.0f;
            final float g = color.getGreen() / 255.0f;
            final float b = color.getBlue() / 255.0f;
            Botania.proxy.setSparkleFXNoClip(true);
            Botania.proxy.sparkleFX(currentPos.x, currentPos.y, currentPos.z, r, g, b, 0.5f, 4);
            Botania.proxy.setSparkleFXNoClip(false);
            currentPos = currentPos.add(movement);
        }
    }
    
    public void func_77663_a(final ItemStack par1ItemStack, final World world, final Entity par3Entity, final int par4, final boolean par5) {
        final BlockPos coords = getBoundTile(par1ItemStack);
        final TileEntity tile = world.func_175625_s(coords);
        if (tile == null || !(tile instanceof IWandBindable)) {
            setBoundTile(par1ItemStack, ItemTwigWand.UNBOUND_POS);
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (!world.field_72995_K) {
                setBindMode(stack, !getBindMode(stack));
            }
            else {
                player.func_184185_a(ModSounds.ding, 0.1f, 1.0f);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @Override
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 16; ++i) {
                stacks.add((Object)forColors(i, i));
            }
        }
    }
    
    @Nonnull
    @Override
    public String func_77667_c(final ItemStack stack) {
        return this.getUnlocalizedNameLazy(stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> list, final ITooltipFlag flags) {
        list.add(I18n.func_135052_a(getModeString(stack), new Object[0]));
    }
    
    @Nonnull
    public EnumRarity func_77613_e(final ItemStack par1ItemStack) {
        return EnumRarity.RARE;
    }
    
    public static ItemStack forColors(final int color1, final int color2) {
        final ItemStack stack = new ItemStack(ModItems.twigWand);
        ItemNBTHelper.setInt(stack, "color1", color1);
        ItemNBTHelper.setInt(stack, "color2", color2);
        return stack;
    }
    
    public static int getColor1(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "color1", 0);
    }
    
    public static int getColor2(final ItemStack stack) {
        return ItemNBTHelper.getInt(stack, "color2", 0);
    }
    
    public static void setBoundTile(final ItemStack stack, final BlockPos pos) {
        ItemNBTHelper.setInt(stack, "boundTileX", pos.func_177958_n());
        ItemNBTHelper.setInt(stack, "boundTileY", pos.func_177956_o());
        ItemNBTHelper.setInt(stack, "boundTileZ", pos.func_177952_p());
    }
    
    public static BlockPos getBoundTile(final ItemStack stack) {
        final int x = ItemNBTHelper.getInt(stack, "boundTileX", 0);
        final int y = ItemNBTHelper.getInt(stack, "boundTileY", -1);
        final int z = ItemNBTHelper.getInt(stack, "boundTileZ", 0);
        return new BlockPos(x, y, z);
    }
    
    public static boolean getBindMode(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "bindMode", true);
    }
    
    public static void setBindMode(final ItemStack stack, final boolean bindMode) {
        ItemNBTHelper.setBoolean(stack, "bindMode", bindMode);
    }
    
    public static String getModeString(final ItemStack stack) {
        return "botaniamisc.wandMode." + (getBindMode(stack) ? "bind" : "function");
    }
    
    @Override
    public BlockPos getBinding(final ItemStack stack) {
        final BlockPos bound = getBoundTile(stack);
        if (bound.func_177956_o() != -1) {
            return bound;
        }
        final RayTraceResult pos = Minecraft.func_71410_x().field_71476_x;
        if (pos != null && pos.field_72313_a == RayTraceResult.Type.BLOCK) {
            final TileEntity tile = Minecraft.func_71410_x().field_71441_e.func_175625_s(pos.func_178782_a());
            if (tile != null && tile instanceof ITileBound) {
                final BlockPos coords = ((ITileBound)tile).getBinding();
                return coords;
            }
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    static {
        UNBOUND_POS = new BlockPos(0, -1, 0);
    }
}
