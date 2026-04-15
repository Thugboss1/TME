// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.Botania;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.advancements.UseItemSuccessTrigger;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTBase;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.entity.EntityList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ItemSpawnerMover extends ItemMod
{
    private static final String TAG_SPAWNER = "spawner";
    private static final String TAG_SPAWN_DATA = "SpawnData";
    private static final String TAG_ID = "id";
    
    public ItemSpawnerMover() {
        super("spawnerMover");
        this.func_77625_d(1);
        this.func_185043_a(new ResourceLocation("botania", "full"), (stack, worldIn, entityIn) -> hasData(stack) ? 1.0f : 0.0f);
    }
    
    public static NBTTagCompound getSpawnerTag(final ItemStack stack) {
        final NBTTagCompound tag = stack.func_77978_p();
        if (tag != null && tag.func_74764_b("spawner")) {
            return tag.func_74775_l("spawner");
        }
        return null;
    }
    
    private static String getEntityId(final ItemStack stack) {
        NBTTagCompound tag = getSpawnerTag(stack);
        if (tag != null && tag.func_74764_b("SpawnData")) {
            tag = tag.func_74775_l("SpawnData");
            if (tag.func_74764_b("id")) {
                return EntityList.func_191302_a(new ResourceLocation(tag.func_74779_i("id")));
            }
        }
        return null;
    }
    
    public static boolean hasData(final ItemStack stack) {
        return getEntityId(stack) != null;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> infoList, final ITooltipFlag flags) {
        final String id = getEntityId(stack);
        if (id != null) {
            infoList.add(I18n.func_135052_a("entity." + id + ".name", new Object[0]));
        }
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float xOffset, final float yOffset, final float zOffset) {
        final ItemStack itemstack = player.func_184586_b(hand);
        if (getEntityId(itemstack) != null) {
            return this.placeBlock(itemstack, player, world, pos, side, xOffset, yOffset, zOffset) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
        }
        if (world.func_180495_p(pos).func_177230_c() == Blocks.field_150474_ac) {
            if (!world.field_72995_K) {
                final TileEntity te = world.func_175625_s(pos);
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74782_a("spawner", (NBTBase)new NBTTagCompound());
                te.func_189515_b(tag.func_74775_l("spawner"));
                player.func_184811_cZ().func_185145_a((Item)this, 20);
                itemstack.func_77982_d(tag);
                world.func_175698_g(pos);
                UseItemSuccessTrigger.INSTANCE.trigger((EntityPlayerMP)player, itemstack, (WorldServer)world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
                player.func_70669_a(itemstack);
            }
            else {
                for (int i = 0; i < 50; ++i) {
                    final float red = (float)Math.random();
                    final float green = (float)Math.random();
                    final float blue = (float)Math.random();
                    Botania.proxy.wispFX(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, red, green, blue, (float)Math.random() * 0.1f + 0.05f, (float)(Math.random() - 0.5) * 0.15f, (float)(Math.random() - 0.5) * 0.15f, (float)(Math.random() - 0.5) * 0.15f);
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    private boolean placeBlock(final ItemStack itemstack, final EntityPlayer player, final World world, BlockPos pos, final EnumFacing side, final float xOffset, final float yOffset, final float zOffset) {
        final IBlockState iblockstate = world.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)world, pos)) {
            pos = pos.func_177972_a(side);
        }
        if (itemstack.func_190926_b()) {
            return false;
        }
        if (!player.func_175151_a(pos, side, itemstack)) {
            return false;
        }
        if (world.func_190527_a(Blocks.field_150474_ac, pos, false, side, (Entity)null)) {
            final int meta = this.func_77647_b(itemstack.func_77960_j());
            final IBlockState iblockstate2 = Blocks.field_150474_ac.func_180642_a(world, pos, side, xOffset, yOffset, zOffset, meta, (EntityLivingBase)player);
            if (this.placeBlockAt(itemstack, player, world, pos, side, xOffset, yOffset, zOffset, iblockstate2)) {
                world.func_184133_a((EntityPlayer)null, pos, Blocks.field_150474_ac.func_185467_w().func_185841_e(), SoundCategory.BLOCKS, (Blocks.field_150474_ac.func_185467_w().func_185843_a() + 1.0f) / 2.0f, Blocks.field_150474_ac.func_185467_w().func_185847_b() * 0.8f);
                player.func_70669_a(itemstack);
                itemstack.func_190918_g(1);
                for (int i = 0; i < 100; ++i) {
                    Botania.proxy.sparkleFX(pos.func_177958_n() + Math.random(), pos.func_177956_o() + Math.random(), pos.func_177952_p() + Math.random(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.45f + 0.2f * (float)Math.random(), 6);
                }
            }
            return true;
        }
        return false;
    }
    
    private boolean placeBlockAt(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final IBlockState state) {
        if (!world.func_180501_a(pos, state, 3)) {
            return false;
        }
        final Block block = world.func_180495_p(pos).func_177230_c();
        if (block == Blocks.field_150474_ac) {
            final TileEntity te = world.func_175625_s(pos);
            NBTTagCompound tag = stack.func_77978_p();
            if (te instanceof TileEntityMobSpawner && tag.func_74764_b("spawner")) {
                tag = tag.func_74775_l("spawner");
                tag.func_74768_a("x", pos.func_177958_n());
                tag.func_74768_a("y", pos.func_177956_o());
                tag.func_74768_a("z", pos.func_177952_p());
                te.func_145839_a(tag);
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(world, pos);
            }
        }
        return true;
    }
}
